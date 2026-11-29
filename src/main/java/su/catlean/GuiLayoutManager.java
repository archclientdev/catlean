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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.GuiUtil23;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiLayoutManager
extends GuiComponent {
    @NotNull
    private final SettingBase C;
    private boolean B;
    private boolean R;
    private boolean U;
    private boolean y;
    @NotNull
    private final ClickGuiState k;
    @NotNull
    private final ClickGuiState i;
    @NotNull
    private final ClickGuiState L;
    @NotNull
    private final ArrayList p;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] j;
    private static final Integer[] l;
    private static final Map m;
    private static final long[] n;
    private static final Long[] o;
    private static final Map q;

    public GuiLayoutManager(@NotNull SettingBase setting, short a10, long a11) {
        long l10;
        long l11 = l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        long l12 = l11 ^ 0x5C55D51878C7L;
        long l13 = l11 ^ 0x78062F584734L;
        long l14 = l11 ^ 0x19DED58A12ACL;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiLayoutManager.a("b", (int)22207, (long)(0x675F5D8F86C546F6L ^ l10))));
        super(l12, setting);
        this.C = setting;
        this.k = new ClickGuiState(Easing.OUT_QUINT, (long)GuiLayoutManager.c("t", (int)32484, (long)(0x192F24269BCFE8A6L ^ l10)), (short)n10, (short)n11, n12);
        this.i = new ClickGuiState(Easing.OUT_QUINT, (long)GuiLayoutManager.c("t", (int)424, (long)(0x612E5E23B22E97EBL ^ l10)), (short)n10, (short)n11, n12);
        this.L = new ClickGuiState(Easing.OUT_QUINT, (long)GuiLayoutManager.c("t", (int)424, (long)(0x612E5E23B22E97EBL ^ l10)), (short)n10, (short)n11, n12);
        this.p = new ArrayList();
        int n13 = 4;
        int n14 = 0;
        while (n14 < n13) {
            int n15 = n14++;
            boolean bl2 = false;
            this.p.add(new GuiUtil23(this.t(), this.i(), this.R(), l13, n15));
            if (a11 <= 0L) break;
            if (a10 >= 0) continue;
            break;
        }
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.C;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [27[TRYBLOCK]], but top level block is 30[SWITCH]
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

    private final void U(int n10, short s10, int n11, Matrix3x2fStack matrix3x2fStack, int n12, int n13) {
        block3: {
            int n14;
            float[] fArray;
            float f10;
            float f11;
            long l10;
            block2: {
                long l11;
                long l12 = l11 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ a;
                long l13 = l12 ^ 0x680325D08690L;
                int n15 = (int)(l13 >>> 32);
                int n16 = (int)(l13 << 32 >>> 48);
                int n17 = (int)(l13 << 48 >>> 48);
                l10 = l12 ^ 0x115706355A70L;
                f11 = this.i() + this.L() - 48.0f + WatermarkWidget.0f;
                CallSite callSite = ReflectionInterop.a("A", (long)-3983809716204745285L, (long)l11);
                f10 = this.R() + 10.0f + WatermarkWidget.0f;
                fArray = new float[3];
                try {
                    Color.RGBtoHSB(((Color)this.t().B()).getRed(), ((Color)this.t().B()).getGreen(), ((Color)this.t().B()).getBlue(), fArray);
                    float f12 = f11 - 4.0f + (float)GuiLayoutManager.b("e", (int)12501, (long)(0x1350DDFD4911E7DEL ^ l11)) * fArray[1];
                    float f13 = f10 - 4.0f + (float)GuiLayoutManager.b("e", (int)21791, (long)(0x78932145475A821FL ^ l11)) * (1.0f - fArray[WatermarkWidget]);
                    char c10 = (char)n16;
                    Color color = (Color)this.t().B();
                    Color color2 = Color.BLACK;
                    Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)GuiLayoutManager.a("b", (int)10666, (long)(0x38A9733727B54E08L ^ l11))));
                    ReflectionUtil02.M(matrix3x2fStack, f12, f13, 7.0f, 7.0f, WatermarkWidget.5f, n15, 1.5f, 1.0f, c10, 1.0f, color, color2, 0.0f, 0.0f, (short)n17, 0.0f, (int)GuiLayoutManager.b("e", (int)3867, (long)(0x3FCE8E8118685818L ^ l11)), null);
                    n14 = this.R;
                    if (callSite != null) break block2;
                    if (n14 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n14 = n12;
            }
            float f14 = Math.clamp(((float)n14 - f11) / 40.0f, 0.0f, 1.0f);
            float f15 = Math.clamp(1.0f - ((float)n13 - f10) / 40.0f, 0.0f, 1.0f);
            this.t().v(RenderUtil.E.e(l10, new Color(Color.HSBtoRGB(fArray[0], f14, f15)), (float)((Color)this.t().B()).getAlpha() / 255.0f));
        }
    }

    private final void F(byte by2, int n10, Matrix3x2fStack matrix3x2fStack, int n11, int n12) {
        long l10;
        long l11 = l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ a;
        long l12 = l11 ^ 0xC827A92A480L;
        int n13 = (int)(l12 >>> 32);
        int n14 = (int)(l12 << 32 >>> 48);
        int n15 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x75D659777860L;
        float f10 = this.R() + 11.0f;
        ReflectionUtil02.M(matrix3x2fStack, this.i() + 58.0f, f10 - 4.0f + (float)GuiLayoutManager.b("e", (int)15142, (long)(0x1C673AF79EA0CE3BL ^ l10)) * (1.0f - (float)((Color)this.t().B()).getAlpha() / 255.0f), 7.0f, 7.0f, WatermarkWidget.5f, n13, 1.0f, 1.0f, (char)n14, 1.0f, (Color)this.t().B(), RenderUtil.E.e(l13, (Color)this.t().B(), 1.0f), 0.0f, 0.0f, (short)n15, 0.0f, (int)GuiLayoutManager.b("e", (int)3867, (long)(0x3FCEEA00472A7A08L ^ l10)), null);
        if (this.U) {
            float f11 = Math.clamp(1.0f - ((float)n11 - f10) / 39.0f, 0.0f, 1.0f);
            this.t().v(RenderUtil.E.e(l13, (Color)this.t().B(), f11));
        }
    }

    private final void t(Matrix3x2fStack matrix3x2fStack, int n10, long l10) {
        block3: {
            int n11;
            float[] fArray;
            float f10;
            long l11;
            block2: {
                long l12 = l10 = a ^ l10;
                long l13 = l12 ^ 0x4CA0CB9C834BL;
                int n12 = (int)(l13 >>> 32);
                int n13 = (int)(l13 << 32 >>> 48);
                int n14 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x35F4E8795FABL;
                f10 = this.i();
                CallSite callSite = ReflectionInterop.a("A", (long)-3644099806649792416L, (long)l10);
                fArray = new float[3];
                Color.RGBtoHSB(((Color)this.t().B()).getRed(), ((Color)this.t().B()).getGreen(), ((Color)this.t().B()).getBlue(), fArray);
                ReflectionUtil02.M(matrix3x2fStack, f10 - 3.5f + (float)GuiLayoutManager.b("e", (int)15725, (long)(0x7D5680F90AAAEFBAL ^ l10)) * fArray[0], this.R() + 52.0f, 7.0f, 7.0f, WatermarkWidget.5f, n12, 1.0f, 1.0f, (char)n13, 1.0f, new Color(Color.HSBtoRGB(fArray[0], 1.0f, 1.0f)), new Color(Color.HSBtoRGB(fArray[0], 1.0f, 1.0f)), 0.0f, 0.0f, (short)n14, 0.0f, (int)GuiLayoutManager.b("e", (int)12824, (long)(0x43AE9E9F0C4C60CAL ^ l10)), null);
                CallSite callSite2 = callSite;
                try {
                    n11 = this.y;
                    if (callSite2 != null) break block2;
                    if (n11 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n11 = n10;
            }
            float f11 = Math.clamp(((float)n11 - f10) / 107.0f, 0.0f, 1.0f);
            this.t().v(RenderUtil.E.e(l11, new Color(Color.HSBtoRGB(f11, fArray[1], fArray[WatermarkWidget])), (float)((Color)this.t().B()).getAlpha() / 255.0f));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block173: {
            block211: {
                block210: {
                    block212: {
                        block209: {
                            block207: {
                                block206: {
                                    block208: {
                                        block205: {
                                            block204: {
                                                block194: {
                                                    block201: {
                                                        block200: {
                                                            block202: {
                                                                block199: {
                                                                    block197: {
                                                                        block196: {
                                                                            block198: {
                                                                                block195: {
                                                                                    block184: {
                                                                                        block191: {
                                                                                            block190: {
                                                                                                block192: {
                                                                                                    block189: {
                                                                                                        block187: {
                                                                                                            block186: {
                                                                                                                block188: {
                                                                                                                    block185: {
                                                                                                                        block174: {
                                                                                                                            block181: {
                                                                                                                                block180: {
                                                                                                                                    block182: {
                                                                                                                                        block179: {
                                                                                                                                            block177: {
                                                                                                                                                block176: {
                                                                                                                                                    block178: {
                                                                                                                                                        block175: {
                                                                                                                                                            block163: {
                                                                                                                                                                block170: {
                                                                                                                                                                    block169: {
                                                                                                                                                                        block171: {
                                                                                                                                                                            block168: {
                                                                                                                                                                                block166: {
                                                                                                                                                                                    block165: {
                                                                                                                                                                                        block167: {
                                                                                                                                                                                            block164: {
                                                                                                                                                                                                block160: {
                                                                                                                                                                                                    block161: {
                                                                                                                                                                                                        block162: {
                                                                                                                                                                                                            block158: {
                                                                                                                                                                                                                block157: {
                                                                                                                                                                                                                    block159: {
                                                                                                                                                                                                                        block156: {
                                                                                                                                                                                                                            block154: {
                                                                                                                                                                                                                                block153: {
                                                                                                                                                                                                                                    block155: {
                                                                                                                                                                                                                                        block152: {
                                                                                                                                                                                                                                            EnumHolder135 = a;
                                                                                                                                                                                                                                            var8_5 = EnumHolder135 ^ 48482585459289L;
                                                                                                                                                                                                                                            var10_6 = EnumHolder135 ^ 136875400157844L;
                                                                                                                                                                                                                                            var13_7 = this.p;
                                                                                                                                                                                                                                            var14_9 = false;
                                                                                                                                                                                                                                            var15_10 = var13_7.iterator();
                                                                                                                                                                                                                                            var12_11 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                                                                                                                                                                                                            block130: while (var15_10.hasNext()) {
                                                                                                                                                                                                                                                var16_12 = var15_10.next();
                                                                                                                                                                                                                                                var17_13 = (GuiUtil23)var16_12;
                                                                                                                                                                                                                                                var18_14 = false;
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    var17_13.n((int)mouseX, (int)mouseY, var8_5);
                                                                                                                                                                                                                                                    do {
                                                                                                                                                                                                                                                        Proxy = var12_11;
                                                                                                                                                                                                                                                        if (a > 0L) {
                                                                                                                                                                                                                                                            if (Proxy != null) break block130;
                                                                                                                                                                                                                                                            Proxy = var12_11;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        if (Proxy == null) continue block130;
                                                                                                                                                                                                                                                    } while (a <= 0L);
                                                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                catch (NumberFormatException ShaderManager) {
                                                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            var13_8 = this.i();
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    cfr_temp_0 = mouseX - (double)(this.i() + this.L());
                                                                                                                                                                                                                                                    Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                                    ReflectionUtil156 = var12_11;
                                                                                                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                                                                                                        if (ReflectionUtil156 != null) break block152;
                                                                                                                                                                                                                                                        if (Internal36 > 0) break block153;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    ** GOTO lbl54
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                cfr_tempFixall = (double)var13_8 - mouseX;
                                                                                                                                                                                                                                                Internal36 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                ReflectionUtil156 = var12_11;
lbl54:
                                                                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                                                                if (ReflectionUtil156 != null) break block154;
                                                                                                                                                                                                                                                if (Internal36 > 0) break block155;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            Internal36 = (double)true;
                                                                                                                                                                                                                                            break block154;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    Internal36 = (double)false;
                                                                                                                                                                                                                                    break block154;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                Internal36 = (double)false;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            if (Internal36 == false) break block160;
                                                                                                                                                                                                                            var13_8 = this.R();
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    cfr_temp_2 = mouseY - (double)(this.R() + 8.0f);
                                                                                                                                                                                                                                    ItemUtil10 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                    v10 = var12_11;
                                                                                                                                                                                                                                    if (a > 0L) {
                                                                                                                                                                                                                                        if (v10 != null) break block156;
                                                                                                                                                                                                                                        if (ItemUtil10 > 0) break block157;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    ** GOTO lbl100
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                cfr_temp_3 = (double)var13_8 - mouseY;
                                                                                                                                                                                                                                ItemUtil10 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v12) {
                                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                v10 = var12_11;
lbl100:
                                                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                                                if (v10 != null) break block158;
                                                                                                                                                                                                                                if (ItemUtil10 > 0) break block159;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v13) {
                                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ItemUtil10 = 1;
                                                                                                                                                                                                                            break block158;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v14) {
                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    ItemUtil10 = 0;
                                                                                                                                                                                                                    break block158;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                ItemUtil10 = 0;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (a > 0L) {
                                                                                                                                                                                                                        if (ItemUtil10 == 0) break block160;
                                                                                                                                                                                                                        v15 = this;
                                                                                                                                                                                                                        v16 = this.B;
                                                                                                                                                                                                                        if (var12_11 != null) break block161;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    ** GOTO lbl151
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v17) {
                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (v16) break block162;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v18) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v16 = true;
                                                                                                                                                                                                            break block161;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v16 = false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v15.B = v16;
                                                                                                                                                                                                    this.U = false;
                                                                                                                                                                                                    this.y = false;
                                                                                                                                                                                                    this.R = false;
                                                                                                                                                                                                    return;
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    ItemUtil10 = this.B;
lbl151:
                                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                                    v19 = var12_11;
                                                                                                                                                                                                    if (a < 0L) ** GOTO lbl273
                                                                                                                                                                                                    if (v19 != null) break block163;
                                                                                                                                                                                                    if (ItemUtil10 != 0) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl263
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v20) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                var13_8 = this.i() + 57.0f;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        cfr_temp_4 = mouseX - (double)(this.i() + 68.0f);
                                                                                                                                                                                                        v21 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                                                                                                                                                        v22 = var12_11;
                                                                                                                                                                                                        if (a > 0L) {
                                                                                                                                                                                                            if (v22 != null) break block164;
                                                                                                                                                                                                            if (v21 > 0) break block165;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        ** GOTO lbl187
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v23) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    cfr_temp_5 = (double)var13_8 - mouseX;
                                                                                                                                                                                                    v21 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v24) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    v22 = var12_11;
lbl187:
                                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                                    if (v22 != null) break block166;
                                                                                                                                                                                                    if (v21 > 0) break block167;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v25) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                v21 = (double)true;
                                                                                                                                                                                                break block166;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v26) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v21 = (double)false;
                                                                                                                                                                                        break block166;
                                                                                                                                                                                    }
                                                                                                                                                                                    v21 = (double)false;
                                                                                                                                                                                }
                                                                                                                                                                                if (v21 == false) ** GOTO lbl263
                                                                                                                                                                                var13_8 = this.R() + 11.0f;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        cfr_temp_6 = mouseY - (double)(this.R() + 50.0f);
                                                                                                                                                                                        ItemUtil10 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                                                                                                                                                        v27 = var12_11;
                                                                                                                                                                                        if (a >= 0L) {
                                                                                                                                                                                            if (v27 != null) break block168;
                                                                                                                                                                                            if (ItemUtil10 > 0) break block169;
                                                                                                                                                                                        }
                                                                                                                                                                                        ** GOTO lbl233
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v28) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                    cfr_temp_7 = (double)var13_8 - mouseY;
                                                                                                                                                                                    ItemUtil10 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v29) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v27 = var12_11;
lbl233:
                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                    if (v27 != null) break block170;
                                                                                                                                                                                    if (ItemUtil10 > 0) break block171;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v30) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                ItemUtil10 = 1;
                                                                                                                                                                                break block170;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v31) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        ItemUtil10 = 0;
                                                                                                                                                                        break block170;
                                                                                                                                                                    }
                                                                                                                                                                    ItemUtil10 = 0;
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    block172: {
                                                                                                                                                                        try {
                                                                                                                                                                            if (a <= 0L) break block163;
                                                                                                                                                                            if (ItemUtil10 == 0) break block172;
                                                                                                                                                                            this.U = true;
                                                                                                                                                                            if (var12_11 == null) break block173;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v32) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    ItemUtil10 = this.B;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v33) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                v19 = var12_11;
lbl273:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (a <= 0L) ** GOTO lbl394
                                                                                                                                                                if (v19 != null) break block174;
                                                                                                                                                                if (ItemUtil10 != 0) {
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl384
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v34) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            var13_8 = this.i();
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    cfr_temp_8 = mouseX - (double)(this.i() + 108.0f);
                                                                                                                                                                    v35 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                                                                                                                                                                    v36 = var12_11;
                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                        if (v36 != null) break block175;
                                                                                                                                                                        if (v35 > 0) break block176;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl308
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v37) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                cfr_temp_9 = (double)var13_8 - mouseX;
                                                                                                                                                                v35 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 < 0.0 ? -1 : 1);
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v38) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v36 = var12_11;
lbl308:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (v36 != null) break block177;
                                                                                                                                                                if (v35 > 0) break block178;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v39) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            v35 = (double)true;
                                                                                                                                                            break block177;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v40) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v35 = (double)false;
                                                                                                                                                    break block177;
                                                                                                                                                }
                                                                                                                                                v35 = (double)false;
                                                                                                                                            }
                                                                                                                                            if (v35 == false) ** GOTO lbl384
                                                                                                                                            var13_8 = this.R() + 53.0f;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    cfr_temp_10 = mouseY - (double)(this.R() + 58.0f);
                                                                                                                                                    ItemUtil10 = cfr_temp_10 == 0.0 ? 0 : (cfr_temp_10 < 0.0 ? -1 : 1);
                                                                                                                                                    v41 = var12_11;
                                                                                                                                                    if (a > 0L) {
                                                                                                                                                        if (v41 != null) break block179;
                                                                                                                                                        if (ItemUtil10 > 0) break block180;
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl354
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v42) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                cfr_temp_11 = (double)var13_8 - mouseY;
                                                                                                                                                ItemUtil10 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 < 0.0 ? -1 : 1);
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v43) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v41 = var12_11;
lbl354:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                if (v41 != null) break block181;
                                                                                                                                                if (ItemUtil10 > 0) break block182;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v44) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            ItemUtil10 = 1;
                                                                                                                                            break block181;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v45) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    ItemUtil10 = 0;
                                                                                                                                    break block181;
                                                                                                                                }
                                                                                                                                ItemUtil10 = 0;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                block183: {
                                                                                                                                    try {
                                                                                                                                        if (a <= 0L) break block174;
                                                                                                                                        if (ItemUtil10 == 0) break block183;
                                                                                                                                        this.y = true;
                                                                                                                                        if (var12_11 == null) break block173;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v46) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                ItemUtil10 = this.B;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v47) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            v19 = var12_11;
lbl394:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (a < 0L) ** GOTO lbl515
                                                                                                                            if (v19 != null) break block184;
                                                                                                                            if (ItemUtil10 != 0) {
                                                                                                                            }
                                                                                                                            ** GOTO lbl505
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v48) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        var13_8 = this.i() + this.L() - 48.0f;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                cfr_temp_12 = mouseX - (double)(this.i() + this.L() - 8.0f);
                                                                                                                                v49 = cfr_temp_12 == 0.0 ? 0 : (cfr_temp_12 < 0.0 ? -1 : 1);
                                                                                                                                v50 = var12_11;
                                                                                                                                if (a >= 0L) {
                                                                                                                                    if (v50 != null) break block185;
                                                                                                                                    if (v49 > 0) break block186;
                                                                                                                                }
                                                                                                                                ** GOTO lbl429
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v51) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            cfr_temp_13 = (double)var13_8 - mouseX;
                                                                                                                            v49 = cfr_temp_13 == 0.0 ? 0 : (cfr_temp_13 < 0.0 ? -1 : 1);
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v52) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v50 = var12_11;
lbl429:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (v50 != null) break block187;
                                                                                                                            if (v49 > 0) break block188;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v53) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v49 = (double)true;
                                                                                                                        break block187;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v54) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                v49 = (double)false;
                                                                                                                break block187;
                                                                                                            }
                                                                                                            v49 = (double)false;
                                                                                                        }
                                                                                                        if (v49 == false) ** GOTO lbl505
                                                                                                        var13_8 = this.R() + 11.0f;
                                                                                                        try {
                                                                                                            try {
                                                                                                                cfr_temp_14 = mouseY - (double)(this.R() + 51.0f);
                                                                                                                ItemUtil10 = cfr_temp_14 == 0.0 ? 0 : (cfr_temp_14 < 0.0 ? -1 : 1);
                                                                                                                v55 = var12_11;
                                                                                                                if (a > 0L) {
                                                                                                                    if (v55 != null) break block189;
                                                                                                                    if (ItemUtil10 > 0) break block190;
                                                                                                                }
                                                                                                                ** GOTO lbl475
                                                                                                            }
                                                                                                            catch (NumberFormatException v56) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            cfr_temp_15 = (double)var13_8 - mouseY;
                                                                                                            ItemUtil10 = cfr_temp_15 == 0.0 ? 0 : (cfr_temp_15 < 0.0 ? -1 : 1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v57) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v55 = var12_11;
lbl475:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (v55 != null) break block191;
                                                                                                            if (ItemUtil10 > 0) break block192;
                                                                                                        }
                                                                                                        catch (NumberFormatException v58) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        ItemUtil10 = 1;
                                                                                                        break block191;
                                                                                                    }
                                                                                                    catch (NumberFormatException v59) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                ItemUtil10 = 0;
                                                                                                break block191;
                                                                                            }
                                                                                            ItemUtil10 = 0;
                                                                                        }
                                                                                        try {
                                                                                            block193: {
                                                                                                try {
                                                                                                    if (a <= 0L) break block184;
                                                                                                    if (ItemUtil10 == 0) break block193;
                                                                                                    this.R = true;
                                                                                                    if (var12_11 == null) break block173;
                                                                                                }
                                                                                                catch (NumberFormatException v60) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            ItemUtil10 = (int)this.B;
                                                                                        }
                                                                                        catch (NumberFormatException v61) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        v19 = var12_11;
lbl515:
                                                                                        // WatermarkWidget sources

                                                                                        if (a < 0L) ** GOTO lbl636
                                                                                        if (v19 != null) break block194;
                                                                                        if (ItemUtil10 != 0) {
                                                                                        }
                                                                                        ** GOTO lbl626
                                                                                    }
                                                                                    catch (NumberFormatException v62) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var13_8 = this.i();
                                                                                    try {
                                                                                        try {
                                                                                            cfr_temp_16 = mouseX - (double)(this.i() + 25.0f);
                                                                                            v63 = cfr_temp_16 == 0.0 ? 0 : (cfr_temp_16 < 0.0 ? -1 : 1);
                                                                                            v64 = var12_11;
                                                                                            if (a >= 0L) {
                                                                                                if (v64 != null) break block195;
                                                                                                if (v63 > 0) break block196;
                                                                                            }
                                                                                            ** GOTO lbl550
                                                                                        }
                                                                                        catch (NumberFormatException v65) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        cfr_temp_17 = (double)var13_8 - mouseX;
                                                                                        v63 = cfr_temp_17 == 0.0 ? 0 : (cfr_temp_17 < 0.0 ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v66) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v64 = var12_11;
lbl550:
                                                                                        // WatermarkWidget sources

                                                                                        if (v64 != null) break block197;
                                                                                        if (v63 > 0) break block198;
                                                                                    }
                                                                                    catch (NumberFormatException v67) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v63 = (double)true;
                                                                                    break block197;
                                                                                }
                                                                                catch (NumberFormatException v68) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v63 = (double)false;
                                                                            break block197;
                                                                        }
                                                                        v63 = (double)false;
                                                                    }
                                                                    if (v63 == false) ** GOTO lbl626
                                                                    var13_8 = this.R() + 24.0f;
                                                                    try {
                                                                        try {
                                                                            cfr_temp_18 = mouseY - (double)(this.R() + 34.0f);
                                                                            ItemUtil10 = cfr_temp_18 == 0.0 ? 0 : (cfr_temp_18 < 0.0 ? -1 : 1);
                                                                            v69 = var12_11;
                                                                            if (a >= 0L) {
                                                                                if (v69 != null) break block199;
                                                                                if (ItemUtil10 > 0) break block200;
                                                                            }
                                                                            ** GOTO lbl596
                                                                        }
                                                                        catch (NumberFormatException v70) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        cfr_temp_19 = (double)var13_8 - mouseY;
                                                                        ItemUtil10 = cfr_temp_19 == 0.0 ? 0 : (cfr_temp_19 < 0.0 ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v71) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v69 = var12_11;
lbl596:
                                                                        // WatermarkWidget sources

                                                                        if (v69 != null) break block201;
                                                                        if (ItemUtil10 > 0) break block202;
                                                                    }
                                                                    catch (NumberFormatException v72) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ItemUtil10 = 1;
                                                                    break block201;
                                                                }
                                                                catch (NumberFormatException v73) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ItemUtil10 = 0;
                                                            break block201;
                                                        }
                                                        ItemUtil10 = 0;
                                                    }
                                                    try {
                                                        block203: {
                                                            try {
                                                                if (a < 0L) break block194;
                                                                if (ItemUtil10 == 0) break block203;
                                                                ColorPalette.I.o((Color)this.t().B(), var10_6);
                                                                if (var12_11 == null) break block173;
                                                            }
                                                            catch (NumberFormatException v74) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ItemUtil10 = (int)this.B;
                                                    }
                                                    catch (NumberFormatException v75) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    v19 = var12_11;
lbl636:
                                                    // WatermarkWidget sources

                                                    if (a >= 0L) {
                                                        if (v19 != null) break block204;
                                                        if (ItemUtil10 == 0) break block173;
                                                    }
                                                    ** GOTO lbl652
                                                }
                                                catch (NumberFormatException v76) {
                                                    throw new NumberFormatException();
                                                }
                                                var13_8 = this.i();
                                                cfr_temp_20 = mouseX - (double)(this.i() + 25.0f);
                                                ItemUtil10 = cfr_temp_20 == 0.0 ? 0 : (cfr_temp_20 < 0.0 ? -1 : 1);
                                            }
                                            try {
                                                try {
                                                    v19 = var12_11;
lbl652:
                                                    // WatermarkWidget sources

                                                    if (a > 0L) {
                                                        if (v19 != null) break block205;
                                                        if (ItemUtil10 > 0) break block206;
                                                    }
                                                    ** GOTO lbl672
                                                }
                                                catch (NumberFormatException v77) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_21 = (double)var13_8 - mouseX;
                                                ItemUtil10 = cfr_temp_21 == 0.0 ? 0 : (cfr_temp_21 < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v78) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v19 = var12_11;
lbl672:
                                                // WatermarkWidget sources

                                                if (v19 != null) break block207;
                                                if (ItemUtil10 > 0) break block208;
                                            }
                                            catch (NumberFormatException v79) {
                                                throw new NumberFormatException();
                                            }
                                            ItemUtil10 = 1;
                                            break block207;
                                        }
                                        catch (NumberFormatException v80) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ItemUtil10 = 0;
                                    break block207;
                                }
                                ItemUtil10 = 0;
                            }
                            if (ItemUtil10 == 0) break block173;
                            var13_8 = this.R() + 38.0f;
                            try {
                                try {
                                    cfr_temp_22 = mouseY - (double)(this.R() + 47.0f);
                                    v81 = cfr_temp_22 == 0.0 ? 0 : (cfr_temp_22 < 0.0 ? -1 : 1);
                                    v82 = var12_11;
                                    if (a > 0L) {
                                        if (v82 != null) break block209;
                                        if (v81 > 0) break block210;
                                    }
                                    ** GOTO lbl718
                                }
                                catch (NumberFormatException v83) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_23 = (double)var13_8 - mouseY;
                                v81 = cfr_temp_23 == 0.0 ? 0 : (cfr_temp_23 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException v84) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v82 = var12_11;
lbl718:
                                // WatermarkWidget sources

                                if (v82 != null) break block211;
                                if (v81 > 0) break block212;
                            }
                            catch (NumberFormatException v85) {
                                throw new NumberFormatException();
                            }
                            v81 = (double)true;
                            break block211;
                        }
                        catch (NumberFormatException v86) {
                            throw new NumberFormatException();
                        }
                    }
                    v81 = (double)false;
                    break block211;
                }
                v81 = (double)false;
            }
            try {
                if (v81 != false) {
                    this.t().v(ColorPalette.I.i());
                }
            }
            catch (NumberFormatException v87) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
        this.R = false;
        this.y = false;
        this.U = false;
    }

    @Override
    public void Z(long a10, int key) {
        long l10 = a10 ^ 0x57A4E54E7EB3L;
        Iterable iterable = this.p;
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-8481531946897666234L, (long)a10);
        block2: for (Object t10 : iterable) {
            GuiUtil23 ra2 = (GuiUtil23)t10;
            boolean bl3 = false;
            try {
                ra2.i(key, l10);
                do {
                    CallSite callSite2 = callSite;
                    if (a10 >= 0L) {
                        if (callSite2 != null) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (a10 <= 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void G(long a10, char c10) {
        long l10 = a10 ^ 0x1480196B78BL;
        int n10 = (int)(l10 >>> 56);
        long l11 = l10 << 8 >>> 8;
        Iterable iterable = this.p;
        CallSite callSite = ReflectionInterop.a("A", (long)7748041593640611467L, (long)a10);
        boolean bl2 = false;
        block2: for (Object t10 : iterable) {
            GuiUtil23 ra2 = (GuiUtil23)t10;
            boolean bl3 = false;
            try {
                ra2.R(c10, (byte)n10, l11);
                do {
                    CallSite callSite2 = callSite;
                    if (a10 >= 0L) {
                        if (callSite2 != null) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (a10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        boolean bl2;
        block13: {
            boolean bl3;
            CallSite callSite;
            int n10;
            long l10;
            block9: {
                block10: {
                    long l11 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
                    long l12 = l11 ^ 0x31D35DC38CF6L;
                    l10 = l12 >>> 32;
                    n10 = (int)(l12 << 32 >>> 32);
                    callSite = ReflectionInterop.a("A", (long)8904724550171983518L, (long)l11);
                    try {
                        try {
                            bl3 = this.B;
                            if (callSite != null) break block9;
                            if (bl3) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return false;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl3 = false;
            }
            boolean bl4 = bl3;
            Iterable iterable = this.p;
            boolean bl5 = false;
            for (Object t10 : iterable) {
                CallSite callSite2;
                block11: {
                    block12: {
                        GuiUtil23 ra2 = (GuiUtil23)t10;
                        boolean bl6 = false;
                        try {
                            try {
                                callSite2 = callSite;
                                if (a12 <= 0) break block11;
                                if (callSite2 != null) break block12;
                                bl2 = ra2.J(l10, n10, mouseX, mouseY, verticalAmount);
                                if (callSite != null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl4 = true;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 == null) continue;
                break;
            }
            bl2 = bl4;
        }
        return bl2;
    }

    @Override
    public void e() {
        this.R = false;
        this.y = false;
        this.U = false;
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
                                GuiLayoutManager.a = KeyCombiner.a(-3347163723278004826L, 4305899716838865770L, MethodHandles.lookup().lookupClass()).a(63231507538996L);
                                GuiLayoutManager.h = new HashMap<K, V>(13);
                                var22 = GuiLayoutManager.a ^ 88763868806669L;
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
                                var31_3 = new String[9];
                                var29_4 = 0;
                                var28_5 = "\u00b2K\u00a8<\t\u0012_wX\u00a3h\u00d4\u00e5\u00ffOB X\u00a1[3\u001c\u0010\u00acG\u00a8A\u0017\u00fe{\u00a9\u001fW\u00c0\u00ae\u0007[}H\u007f\u009d\n[9,\u00d7>D\u00d2\u0010-\u0088\u0017\u00b3\u00e8W\t\u00cb\u00b6P\u009c\u00d5$\r\u009c8 \u008f\u0005\u00ad\u00b8\u0000\u0091\u00c2\"y\u008a/\u0099\u00d5!\u008b`\u00cb\n\u008b\u00019A\u0002\u0098V\u00b2\u008e\fW\f\u00be\u00e7 v\u00058\u0000\u0004\u0002\u00dd\u00d5\u00db:\u00af]\u0003\u0014\u008d\u0014\u00bc\u00d1)yZ\u0097\r\u00bf\u00deJ.i\u00c8(\u00d5B\u0010\u008dH\u00b3\u0011\u00c1C\u007f\u00c9\u0084Y\u0086\u0012A\u00c8\u00cb\u00d5\u0010\u001dk;\u0081%U\u00c2x\u00ab52\u00f4\u0000\u00b8A\u00eb";
                                var30_6 = "\u00b2K\u00a8<\t\u0012_wX\u00a3h\u00d4\u00e5\u00ffOB X\u00a1[3\u001c\u0010\u00acG\u00a8A\u0017\u00fe{\u00a9\u001fW\u00c0\u00ae\u0007[}H\u007f\u009d\n[9,\u00d7>D\u00d2\u0010-\u0088\u0017\u00b3\u00e8W\t\u00cb\u00b6P\u009c\u00d5$\r\u009c8 \u008f\u0005\u00ad\u00b8\u0000\u0091\u00c2\"y\u008a/\u0099\u00d5!\u008b`\u00cb\n\u008b\u00019A\u0002\u0098V\u00b2\u008e\fW\f\u00be\u00e7 v\u00058\u0000\u0004\u0002\u00dd\u00d5\u00db:\u00af]\u0003\u0014\u008d\u0014\u00bc\u00d1)yZ\u0097\r\u00bf\u00deJ.i\u00c8(\u00d5B\u0010\u008dH\u00b3\u0011\u00c1C\u007f\u00c9\u0084Y\u0086\u0012A\u00c8\u00cb\u00d5\u0010\u001dk;\u0081%U\u00c2x\u00ab52\u00f4\u0000\u00b8A\u00eb".length();
                                var27_7 = 16;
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
                                    var31_3[var29_4++] = GuiLayoutManager.b(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\"\u000ew\u0019&}\u00f6\u00eba\u009fe \u0085\u00f0\u00ce|\u00dbR\u001b\u0093\u00c2\u00c3\u00cf\u00b5\u0010\u0082\u00f3\u0010\u00883\u00a7k\u00c4c<\u00afY\u00d7%JO";
                                    var30_6 = "\"\u000ew\u0019&}\u00f6\u00eba\u009fe \u0085\u00f0\u00ce|\u00dbR\u001b\u0093\u00c2\u00c3\u00cf\u00b5\u0010\u0082\u00f3\u0010\u00883\u00a7k\u00c4c<\u00afY\u00d7%JO".length();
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
                                    var31_3[var29_4++] = GuiLayoutManager.b(var32_9).intern();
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
                        GuiLayoutManager.c = var31_3;
                        GuiLayoutManager.g = new String[9];
                        GuiLayoutManager.m = new HashMap<K, V>(13);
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
                        var17_12 = new long[11];
                        var14_13 = 0;
                        var15_14 = "\u0098\u00eb\u009c\u00d4^\u00ef\u00abg\u0083\u00d9\u00cf\u00a22\u00d3FP\u00a7=X\u00d0+\u00dc\u00c6BC;h~.\u00faa\n#\u00a9\t\u00b8\u00b5mk|B\u00b3l\u00cb3\u00a5c\u009a\u00fb[\u00e4\u0096\u0084vT\u00f7\u00d54-o\u00b8\u00b7\u000b\u008c\u0000h5\u00f5V~F\u0010";
                        var16_15 = "\u0098\u00eb\u009c\u00d4^\u00ef\u00abg\u0083\u00d9\u00cf\u00a22\u00d3FP\u00a7=X\u00d0+\u00dc\u00c6BC;h~.\u00faa\n#\u00a9\t\u00b8\u00b5mk|B\u00b3l\u00cb3\u00a5c\u009a\u00fb[\u00e4\u0096\u0084vT\u00f7\u00d54-o\u00b8\u00b7\u000b\u008c\u0000h5\u00f5V~F\u0010".length();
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
                            var15_14 = "m\u00e0\t\u00b2\u00be\u0012\u00feIT\u0005\u00cavc\u00cc\u00cd\u00cf";
                            var16_15 = "m\u00e0\t\u00b2\u00be\u0012\u00feIT\u0005\u00cavc\u00cc\u00cd\u00cf".length();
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
                GuiLayoutManager.j = var17_12;
                GuiLayoutManager.l = new Integer[11];
                GuiLayoutManager.q = new HashMap<K, V>(13);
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
                var4_24 = "\u00a9\u00f0\u00f1\u001d-\u0017\u008fU\u00f7\u0099\u00ef&6\u0084\u00848";
                var5_25 = "\u00a9\u00f0\u00f1\u001d-\u0017\u008fU\u00f7\u0099\u00ef&6\u0084\u00848".length();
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
        GuiLayoutManager.n = var6_22;
        GuiLayoutManager.o = new Long[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E45;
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
                throw new RuntimeException("su/catlean/GuiLayoutManager", exception);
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
            GuiLayoutManager.g[n11] = GuiLayoutManager.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiLayoutManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiLayoutManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1EEC;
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
                throw new RuntimeException("su/catlean/GuiLayoutManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiLayoutManager.l[n11] = n12;
        }
        return l[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiLayoutManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiLayoutManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2848;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = n[n11];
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
                throw new RuntimeException("su/catlean/GuiLayoutManager", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiLayoutManager.o[n11] = l13;
        }
        return o[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiLayoutManager.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiLayoutManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiLayoutManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiLayoutManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiLayoutManager.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

