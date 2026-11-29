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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil12;
import su.catlean.ModuleElement;
import su.catlean.ReflectionUtil22;
import su.catlean.Comparator02;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.Selector;
import su.catlean.GuiHost;
import su.catlean.ReflectionUtil80;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Rectangle;
import su.catlean.Category;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ConfigParser;
import su.catlean.ColorPalette;

public final class GuiRenderer {
    @NotNull
    private final ReflectionUtil80 v;
    private int Y;
    private int m;
    private int N;
    private int S;
    private int F;
    private float B;
    private float U;
    @NotNull
    private Selector o;
    @NotNull
    private Selector n;
    private int K;
    @NotNull
    private final ArrayList a;
    @NotNull
    private final ArrayList P;
    @NotNull
    private final ClickGuiState p;
    @NotNull
    private final ClickGuiState t;
    @NotNull
    private final ClickGuiState e;
    @Nullable
    private ModuleElement f;
    private boolean s;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;
    private static final long[] k;
    private static final Long[] l;
    private static final Map q;

    /*
     * Unable AutoArmor fully structure code
     */
    public GuiRenderer(@NotNull ReflectionUtil80 category, int offset, long a) {
        block17: {
            EnumHolder135 = a = GuiRenderer.b ^ a;
            Proxy = EnumHolder135 ^ 100353954026906L;
            var5_4 = (int)(Proxy >>> 48);
            var6_5 = (int)(Proxy << 16 >>> 48);
            var7_6 = (int)(Proxy << 32 >>> 32);
            ShaderManager = EnumHolder135 ^ 23162495002899L;
            var8_7 = ShaderManager >>> 8;
            var10_8 = (int)(ShaderManager << 56 >>> 56);
            Internal36 = EnumHolder135 ^ 98038761737189L;
            var11_9 = (int)(Internal36 >>> 48);
            var12_10 = (int)(Internal36 << 16 >>> 48);
            var13_11 = (int)(Internal36 << 32 >>> 32);
            var14_12 = EnumHolder135 ^ 62104637653604L;
            Intrinsics.checkNotNullParameter(category, (String)GuiRenderer.a("c", (int)1304, (long)(8514456914798570174L ^ a)));
            super();
            this.v = category;
            this.Y = offset;
            this.m = (int)((float)Mc.H((short)var5_4, (short)var6_5, var7_6).getWindow().getScaledWidth() / WatermarkWidget.0f + (float)(this.Y - WatermarkWidget) * 125.0f);
            this.N = (int)GuiRenderer.b("q", (int)23192, (long)(6818541135098271561L ^ a));
            this.S = this.m;
            this.F = this.N;
            this.B = 120.0f;
            this.U = 350.0f;
            this.K = -1;
            this.a = new ArrayList<E>();
            this.P = new ArrayList<E>();
            this.p = new ClickGuiState(Easing.OUT_QUINT, (long)GuiRenderer.c("j", (int)5489, (long)(4674355848333941371L ^ a)), (short)var11_9, (short)var12_10, var13_11);
            this.t = new ClickGuiState(Easing.OUT_EXPO, (long)GuiRenderer.c("j", (int)29865, (long)(8111149092997675938L ^ a)), (short)var11_9, (short)var12_10, var13_11);
            this.e = new ClickGuiState(Easing.OUT_QUINT, (long)GuiRenderer.c("j", (int)9752, (long)(3922323331006064912L ^ a)), (short)var11_9, (short)var12_10, var13_11);
            this.s = true;
            var16_13 = 0;
            var17_14 = ConfigParser.w.r();
            var18_15 = false;
            var17_14 = CollectionsKt.sortedWith(var17_14, new Comparator02());
            var18_15 = false;
            for (T var20_17 : var17_14) {
                block18: {
                    var21_18 = (ModuleBase)var20_17;
                    var22_19 = false;
                    if (a < 0L) break block18;
                    ReflectionUtil156 = (int)this.v.T().contains(var21_18.X());
                    if (a < 0L) ** GOTO lbl63
                    if (ReflectionUtil156 != 0) {
                        this.P.add(new ModuleElement(this, var21_18, var14_12, (float)this.m + 3.0f, (float)this.N + 45.0f + (float)(GuiRenderer.b("q", (int)15134, (long)(8949673940837709506L ^ a)) * var16_13)));
                        ++var16_13;
                    }
                }
                if (a > 0L) continue;
            }
            try {
                ReflectionUtil156 = this.v.T().size();
lbl63:
                // WatermarkWidget sources

                EnumHolder136 = WatermarkWidget;
                if (a > 0L) {
                    if (ReflectionUtil156 == EnumHolder136) {
                        this.a.add(new Selector(0.0f, 54.0f, (Category)this.v.T().get(0), var8_7, null, (int)GuiRenderer.b("q", (int)8119, (long)(7228544969972290147L ^ a)), null, (byte)var10_8));
                        this.a.add(new Selector(56.0f, 54.0f, (Category)this.v.T().get(1), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                    }
                }
                ** GOTO lbl79
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
            try {
                ReflectionUtil156 = this.v.T().size();
                EnumHolder136 = 3;
lbl79:
                // WatermarkWidget sources

                if (a >= 0L) {
                    if (ReflectionUtil156 == EnumHolder136) {
                        this.a.add(new Selector(0.0f, 35.5f, (Category)this.v.T().get(0), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                        this.a.add(new Selector(37.5f, 35.5f, (Category)this.v.T().get(1), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                        this.a.add(new Selector(74.5f, 35.5f, (Category)this.v.T().get(WatermarkWidget), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                    }
                }
                ** GOTO lbl98
            }
            catch (NumberFormatException ReflectionUtil157) {
                throw new NumberFormatException();
            }
            try {
                RenderUtil08 = this;
                if (a <= 0L) break block17;
                ReflectionUtil156 = RenderUtil08.v.T().size();
                EnumHolder136 = 4;
lbl98:
                // WatermarkWidget sources

                if (ReflectionUtil156 == EnumHolder136) {
                    this.a.add(new Selector(0.0f, 27.0f, (Category)this.v.T().get(0), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                    this.a.add(new Selector(28.0f, 27.0f, (Category)this.v.T().get(1), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                    this.a.add(new Selector(56.0f, 27.0f, (Category)this.v.T().get(WatermarkWidget), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                    this.a.add(new Selector(83.0f, 27.0f, (Category)this.v.T().get(3), var8_7, null, (int)GuiRenderer.b("q", (int)6631, (long)(4618680882713465905L ^ a)), null, (byte)var10_8));
                }
            }
            catch (NumberFormatException ItemUtil10) {
                throw new NumberFormatException();
            }
            v10 = this.a.get(0);
            Intrinsics.checkNotNullExpressionValue(v10, (String)GuiRenderer.a("c", (int)32340, (long)(5684987868820804091L ^ a)));
            this.o = (Selector)v10;
            RenderUtil08 = this;
        }
        RenderUtil08.n = this.o;
    }

    @NotNull
    public final ReflectionUtil80 T() {
        return this.v;
    }

    public final int P() {
        return this.Y;
    }

    public final void F(int n10) {
        this.Y = n10;
    }

    public final int j() {
        return this.m;
    }

    public final void h(int n10) {
        this.m = n10;
    }

    public final int c() {
        return this.N;
    }

    public final void t(int n10) {
        this.N = n10;
    }

    public final int q() {
        return this.S;
    }

    public final void M(int n10) {
        this.S = n10;
    }

    public final int u() {
        return this.F;
    }

    public final void L(int n10) {
        this.F = n10;
    }

    public final float B() {
        return this.B;
    }

    public final void q(float f10) {
        this.B = f10;
    }

    public final float b() {
        return this.U;
    }

    public final void v(float f10) {
        this.U = f10;
    }

    @NotNull
    public final Selector D() {
        return this.o;
    }

    public final void k(char a10, @NotNull Selector gq2, int a11, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(gq2, (String)((Object)GuiRenderer.a("c", (int)15806, (long)(0x533EEA3365989411L ^ l10))));
        this.o = gq2;
    }

    @NotNull
    public final ArrayList F() {
        return this.a;
    }

    @NotNull
    public final ArrayList m() {
        return this.P;
    }

    @Nullable
    public final ModuleElement a() {
        return this.f;
    }

    public final void D(@Nullable ModuleElement ba2) {
        this.f = ba2;
    }

    public final boolean W() {
        return this.s;
    }

    public final void a(boolean bl2) {
        this.s = bl2;
    }

    public final void T(char a10, int a11, @NotNull DrawContext context, int mouseX, int mouseY, int a12) {
        Object object;
        long l10;
        long l11;
        long l12;
        int n10;
        int n11;
        block20: {
            int n12;
            block21: {
                GuiRenderer c_2;
                long l13;
                block18: {
                    block19: {
                        Color[] colorArray;
                        int n13;
                        Color[] colorArray2;
                        DrawContext drawContext;
                        LambdaFn10 fc2;
                        CallSite callSite;
                        int n14;
                        int n15;
                        int n16;
                        long l14;
                        long l15;
                        long l16;
                        long l17;
                        long l18;
                        long l19;
                        block16: {
                            block17: {
                                int n17;
                                int n18;
                                int n19;
                                long l20;
                                long l21;
                                block14: {
                                    GuiRenderer c_3;
                                    block15: {
                                        long l22 = l19 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
                                        long l23 = l22 ^ 0x1D4DC0B445DAL;
                                        n12 = (int)(l23 >>> 48);
                                        n11 = (int)(l23 << 16 >>> 48);
                                        n10 = (int)(l23 << 32 >>> 32);
                                        l21 = l22 ^ 0x5B642EDD2BB1L;
                                        l18 = l22 ^ 0x174868D4E618L;
                                        l12 = l22 ^ 0x4929701F92F4L;
                                        long l24 = l22 ^ 0x7BA1E123C2D6L;
                                        int n20 = (int)(l24 >>> 48);
                                        int n21 = (int)(l24 << 16 >>> 48);
                                        int n22 = (int)(l24 << 32 >>> 32);
                                        l17 = l22 ^ 0x475E80BFB846L;
                                        l13 = l22 ^ 0x40793559F93L;
                                        l11 = l22 ^ 0x2D9AD21057DBL;
                                        l16 = l22 ^ 0x4712D30637FAL;
                                        l15 = l22 ^ 0x49739625F7EBL;
                                        l14 = l22 ^ 0x258B97A7239AL;
                                        l20 = l22 ^ 0x14161CAA4096L;
                                        long l25 = l22 ^ 0x485DA936F7D6L;
                                        n19 = (int)(l25 >>> 32);
                                        n18 = (int)(l25 << 32 >>> 48);
                                        n17 = (int)(l25 << 48 >>> 48);
                                        long l26 = l22 ^ 0x60BFE1FAF899L;
                                        n16 = (int)(l26 >>> 48);
                                        n15 = (int)(l26 << 16 >>> 32);
                                        n14 = (int)(l26 << 48 >>> 48);
                                        l10 = l22 ^ 0x2C77C0D71551L;
                                        CallSite callSite2 = ReflectionInterop.a("A", (long)-5665090159185833423L, (long)l19);
                                        Intrinsics.checkNotNullParameter(context, (String)((Object)GuiRenderer.a("c", (int)11805, (long)(0x6C29DA63DDD896FDL ^ l19))));
                                        ReflectionUtil61.K((char)n12, (char)n11, n10).j(50.0f);
                                        ReflectionUtil61.C(l10).j(50.0f);
                                        callSite = callSite2;
                                        try {
                                            try {
                                                c_3 = this;
                                                if (callSite != false) break block14;
                                                if (!c_3.s) break block15;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            this.m = Mc.H((short)n20, (short)n21, n22).getWindow().getScaledWidth() / WatermarkWidget + (this.Y - WatermarkWidget) * GuiRenderer.b("q", (int)32707, (long)(0x7E8F132EE159255AL ^ l19));
                                            this.N = (int)GuiRenderer.b("q", (int)23547, (long)(0x4D8127D4B397016FL ^ l19));
                                            this.S = this.m;
                                            this.F = this.N;
                                            this.s = false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    this.m = MathKt.roundToInt(this.f(this.m, this.S, 13.0f, l20));
                                    c_3 = this;
                                }
                                c_3.N = MathKt.roundToInt(this.f(this.N, this.F, 13.0f, l20));
                                Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiRenderer.a("c", (int)7356, (long)(0x473CF7C78BD92458L ^ l19))));
                                float f10 = this.m;
                                float f11 = this.N;
                                Color color = ColorPalette.I.F().brighter();
                                Intrinsics.checkNotNullExpressionValue(color, (String)((Object)GuiRenderer.a("c", (int)16836, (long)(0xBF931F08A7F922L ^ l19))));
                                ReflectionUtil02.O(matrix3x2fStack, f10, f11, this.B, 25.0f, 7.0f, WatermarkWidget.0f, 0.0f, 1.0f, color, ColorPalette.I.E(), 0.0f, 0.0f, 7.0f, l21);
                                Matrix3x2fStack matrix3x2fStack2 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)GuiRenderer.a("c", (int)4977, (long)(0x53B6A0BC9EC4AB90L ^ l19))));
                                ReflectionUtil02.O(matrix3x2fStack2, this.m, (float)this.N + 24.0f, this.B, this.EnumHolder96.a() - 24.0f, 0.0f, WatermarkWidget.0f, 0.0f, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 7.0f, 7.0f, 0.0f, l21);
                                fc2 = ReflectionUtil61.b(n19, n18, (short)n17);
                                drawContext = context;
                                colorArray2 = this.v.r();
                                try {
                                    n13 = ((CharSequence)colorArray2).length();
                                    if (callSite != false) break block16;
                                    if (n13 <= 0) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n13 = 1;
                                break block16;
                            }
                            n13 = 0;
                        }
                        if (n13 != 0) {
                            char c10 = colorArray2.charAt(0);
                            DrawContext drawContext2 = drawContext;
                            LambdaFn10 fc3 = fc2;
                            boolean bl2 = false;
                            char c11 = Character.toUpperCase(c10);
                            fc2 = fc3;
                            drawContext = drawContext2;
                            c10 = c11;
                            Color[] colorArray3 = colorArray2;
                            int n23 = 1;
                            String string = colorArray3.substring(n23);
                            Intrinsics.checkNotNullExpressionValue(string, (String)((Object)GuiRenderer.a("c", (int)17183, (long)(0x5A27FBC2A74DFBF4L ^ l19))));
                            colorArray3 = string;
                            colorArray = c10 + (String)colorArray3;
                        } else {
                            colorArray = colorArray2;
                        }
                        fc2.x(drawContext, (String)colorArray, (float)this.m + this.B / WatermarkWidget.0f, (float)this.N + 5.0f, (int)GuiRenderer.b("q", (int)4440, (long)(0x145CFB9AB86D4BC6L ^ l19)), l15);
                        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiRenderer.a("c", (int)4977, (long)(0x53B6A0BC9EC4AB90L ^ l19))));
                        colorArray2 = new Color[1];
                        try {
                            try {
                                try {
                                    colorArray2[0] = RenderUtil.E.e(l14, ColorPalette.I.E(), 0.3f);
                                    RenderUtil.E.r(matrix3x2fStack, (short)n16, this.m, (float)this.N + 41.0f, n15, this.B, n14, 1.0f, colorArray2);
                                    this.t.j(1.0f, l16);
                                    RenderUtil.E.h(context, l18, new Rectangle((float)this.m + 1.0f, this.N, (float)this.m + this.B, (float)this.N + this.EnumHolder96.a()));
                                    c_2 = this;
                                    if (callSite != false) break block18;
                                    if (c_2.f != null) break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                this.v(l17, mouseX, mouseY, context, this.p.X());
                                object = callSite;
                                if (a10 < '\u0000') break block20;
                                if (object == 0) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ReflectionInterop.a("A", (Object)new int[4], (long)-5682518423632907624L, (long)l19);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    c_2 = this;
                }
                c_2.a(l13, mouseX, mouseY, context);
            }
            object = (char)n12;
        }
        ReflectionUtil61.K(object, (char)n11, n10).d(l11);
        ReflectionUtil61.C(l10).d(l11);
        RenderUtil.E.a(l12, context);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void a(long var1Fixall, int var3_2, int var4_3, DrawContext var5_4) {
        block25: {
            block26: {
                EnumHolder135 = var1Fixall = GuiRenderer.b ^ var1Fixall;
                var6_5 = EnumHolder135 ^ 72190570154425L;
                Proxy = EnumHolder135 ^ 30748727327641L;
                var8_6 = (int)(Proxy >>> 48);
                var9_7 = (int)(Proxy << 16 >>> 48);
                var10_8 = (int)(Proxy << 32 >>> 32);
                var11_9 = EnumHolder135 ^ 61768349315002L;
                var13_10 = EnumHolder135 ^ 137512506391572L;
                var15_11 = EnumHolder135 ^ 38695137402329L;
                var17_12 = EnumHolder135 ^ 101124654839344L;
                ShaderManager = EnumHolder135 ^ 32538584618804L;
                var19_13 = ShaderManager >>> 16;
                var21_14 = (int)(ShaderManager << 48 >>> 48);
                Internal36 = ReflectionInterop.a("A", (long)-3498191259910930060L, (long)var1Fixall);
                this.e.j(1.0f, var6_5);
                ReflectionUtil156 = ReflectionUtil61.K((char)var8_6, (char)var9_7, var10_8);
                EnumHolder136 = var5_4.getMatrices();
                Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)GuiRenderer.a("c", (int)4977, (long)(6032191297228953043L ^ var1Fixall)));
                EnumHolder137 = this.f;
                Intrinsics.checkNotNull(EnumHolder137);
                LambdaFn10.X(ReflectionUtil156, EnumHolder136, EnumHolder137.x().g(), (float)this.m + 8.0f + 40.0f * ((float)true - this.e.a()), (float)this.N + (float)GuiRenderer.b("q", (int)29116, (long)(3483205860701295981L ^ var1Fixall)), ColorPalette.I.M(), false, 0, (int)GuiRenderer.b("q", (int)6595, (long)(8183539093588294934L ^ var1Fixall)), var13_10, null);
                var22_15 = Internal36;
                var23_16 = 0.0f;
                try {
                    try {
                        try {
                            try {
                                if (var22_15 == false) break block25;
                                ReflectionUtil157 = this.f;
                                if (ReflectionUtil157 == null) break block25;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                            ItemUtil10 /* !! */  = ReflectionUtil157.R(var17_12);
                            if (var22_15 == false) break block26;
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil157 = ItemUtil10 /* !! */ ;
                        if (ItemUtil10 /* !! */  == null) break block25;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                    ItemUtil10 /* !! */  = (Iterable)ReflectionUtil157;
                }
                catch (NumberFormatException v12) {
                    throw new NumberFormatException();
                }
            }
            var24_17 = ItemUtil10 /* !! */ ;
            var25_18 = false;
            for (T var27_20 : var24_17) {
                block29: {
                    block30: {
                        block31: {
                            block27: {
                                block28: {
                                    var28_21 = (GuiComponent)var27_20;
                                    var29_22 = false;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var22_15 == false) break block25;
                                                            v13 = var28_21;
                                                            if (var22_15 == false) break block27;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (var1Fixall <= 0L) break block27;
                                                        if (v13.t().s() != null) {
                                                        }
                                                        ** GOTO lbl123
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v16 = var28_21.t().s();
                                                    v17 = v16;
                                                    Intrinsics.checkNotNull(v16);
                                                    if (var1Fixall <= 0L || var22_15 == false) break block28;
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                                v19 /* !! */  = (CallSite)v17.C();
                                                if (var1Fixall <= 0L) break block29;
                                                if (v19 /* !! */  == false) break block30;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw new NumberFormatException();
                                            }
                                            if (var1Fixall < 0L) break block31;
                                            v13 = var28_21;
                                            if (var22_15 == false) break block27;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                        v22 = v13.t().s();
                                        v17 = v22;
                                        Intrinsics.checkNotNull(v22);
                                    }
                                    catch (NumberFormatException v23) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (v17.V() == EnumHolder108.BOOLS) break block30;
lbl123:
                                    // WatermarkWidget sources

                                    var28_21.T((float)this.m + 5.0f);
                                    var28_21.K((float)this.N + 47.0f + var23_16);
                                    v13 = var28_21;
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                            }
                            v13.v(var5_4, var19_13, (char)var21_14, var3_2, var4_3, this.CatleanPacket.a());
                        }
                        var23_16 += var28_21.l() + WatermarkWidget.0f;
                    }
                    v19 /* !! */  = var22_15;
                }
                if (v19 /* !! */  != false) continue;
                break;
            }
            if (var1Fixall > 0L) {
                // empty if block
            }
        }
        v25 = GuiHost.v.j();
        v26 = var5_4.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v26, (String)GuiRenderer.a("c", (int)4977, (long)(6032191297228953043L ^ var1Fixall)));
        Icon.J(v25, (Matrix3x2f)v26, (double)((float)this.m + this.B) - 15.0, (double)this.N + 26.0, 0.0f, 0.0f, RenderUtil.E.e(var15_11, ColorPalette.I.M(), this.e.a()), null, 0.0f, var11_9, (int)GuiRenderer.b("q", (int)28037, (long)(8271522427753154905L ^ var1Fixall)), null);
        this.p.j(49.0f + var23_16, var6_5);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void v(long var1Fixall, int var3_2, int var4_3, DrawContext var5_4, boolean var6_5) {
        block60: {
            block54: {
                block55: {
                    block49: {
                        EnumHolder135 = var1Fixall = GuiRenderer.b ^ var1Fixall;
                        var7_6 = EnumHolder135 ^ 3235161075308L;
                        Proxy = EnumHolder135 ^ 97505103715404L;
                        var9_7 = (int)(Proxy >>> 48);
                        var10_8 = (int)(Proxy << 16 >>> 48);
                        var11_9 = (int)(Proxy << 32 >>> 32);
                        var12_10 = EnumHolder135 ^ 86865994941653L;
                        ShaderManager = EnumHolder135 ^ 27746996889324L;
                        var14_11 = (int)(ShaderManager >>> 32);
                        var15_12 = (int)(ShaderManager << 32 >>> 48);
                        var16_13 = (int)(ShaderManager << 48 >>> 48);
                        var17_14 = EnumHolder135 ^ 70622079606529L;
                        var19_15 = EnumHolder135 ^ 88475823397879L;
                        Internal36 = ReflectionInterop.a("A", (long)-1682465218383829343L, (long)var1Fixall);
                        this.e.j(0.0f, var7_6);
                        var22_16 = this.a;
                        var23_18 = false;
                        var21_20 = Internal36;
                        for (Object var25_23 : var22_16) {
                            block52: {
                                block53: {
                                    block51: {
                                        block50: {
                                            var26_24 = (Selector)var25_23;
                                            var27_26 = false;
                                            try {
                                                try {
                                                    if (var21_20 == false) break block49;
                                                    ReflectionUtil156 = var26_24.r();
                                                    if (!Intrinsics.areEqual(var26_24, this.o)) break block50;
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder137 = 1.0f;
                                                break block51;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        EnumHolder137 = 0.0f;
                                    }
                                    try {
                                        ReflectionUtil156.j(EnumHolder137, var7_6);
                                        if (var1Fixall <= 0L || !((double)var26_24.r().a() > 0.001)) ** GOTO lbl55
                                        RenderUtil08 = var5_4.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiRenderer.a("c", (int)4977, (long)(6032260949029876230L ^ var1Fixall)));
                                        ReflectionUtil02.M(RenderUtil08, (float)this.m + var26_24.g() + 5.0f, (float)this.N + 27.0f, var26_24.p(), 11.5f, WatermarkWidget.0f, var14_11, WatermarkWidget.0f * var26_24.r().a(), 0.05f * var26_24.r().a(), (char)var15_12, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var16_13, 0.0f, (int)GuiRenderer.b("q", (int)23265, (long)(4528158658678905324L ^ var1Fixall)), null);
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
lbl55:
                                    // WatermarkWidget sources

                                    var28_28 = RenderUtil.E.c(var12_10, ColorPalette.I.N(), ColorPalette.I.M(), var26_24.r().a());
                                    v10 = ReflectionUtil61.K((char)var9_7, (char)var10_8, var11_9);
                                    v11 /* !! */  = var5_4;
                                    var29_29 = var26_24.v().f();
                                    try {
                                        v12 = ((CharSequence)var29_29).length();
                                        if (var21_20 == false) break block52;
                                        if (v12 <= 0) break block53;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                    v12 = 1;
                                    break block52;
                                }
                                v12 = 0;
                            }
                            if (v12 != 0) {
                                var30_32 = var29_29.charAt(0);
                                var31_36 /* !! */  = v11 /* !! */ ;
                                var32_38 = v10;
                                var33_40 = false;
                                var34_42 = Character.toUpperCase(var30_32);
                                v10 = var32_38;
                                v11 /* !! */  = var31_36 /* !! */ ;
                                var30_32 = var34_42;
                                var33_39 = var29_29;
                                var35_43 = 1;
                                v14 = var33_39.substring(var35_43);
                                Intrinsics.checkNotNullExpressionValue(v14, (String)GuiRenderer.a("c", (int)27311, (long)(1919652645709024220L ^ var1Fixall)));
                                var33_39 = v14;
                                v15 = var30_32 + var33_39;
                            } else {
                                v15 = var29_29;
                            }
                            v10.R(v11 /* !! */ , v15, (float)this.m + var26_24.g() + 5.0f + (float)MathKt.roundToInt(var26_24.p() / 0.2f) / 10.0f, (float)this.N + 31.5f, var17_14, (Color)var28_28);
                            if (var21_20 != false) continue;
                            break;
                        }
                        if (var1Fixall > 0L) {
                            // empty if block
                        }
                    }
                    var22_17 = 0.0f;
                    var23_19 = 0.0f;
                    var24_22 = 0.0f;
                    var25_23 = this.P;
                    var26_25 = false;
                    var27_27 = var25_23;
                    var28_28 = new ArrayList<E>();
                    var29_30 = false;
                    var30_33 = var27_27.iterator();
                    while (var30_33.hasNext()) {
                        block56: {
                            block59: {
                                block57: {
                                    block58: {
                                        var31_36 /* !! */  = var30_33.next();
                                        var32_38 = (ModuleElement)var31_36 /* !! */ ;
                                        var33_41 = false;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var1Fixall < 0L) break block54;
                                                            v16 = Intrinsics.areEqual(var32_38.x().X(), this.o.v());
                                                            if (var21_20 == false) break block55;
                                                            if (var21_20 == false) break block56;
                                                        }
                                                        catch (NumberFormatException v17) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v16) break block57;
                                                    }
                                                    catch (NumberFormatException v18) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v19 = Intrinsics.areEqual(var32_38.x().X(), this.n.v());
                                                    v20 = var21_20;
                                                    if (var1Fixall >= 0L) {
                                                        if (v20 == false) break block58;
                                                    }
                                                    ** GOTO lbl159
                                                }
                                                catch (NumberFormatException v21) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v19 == 0) break block59;
                                            }
                                            catch (NumberFormatException v22) {
                                                throw new NumberFormatException();
                                            }
                                            cfr_temp_0 = this.CatleanPacket.a() - 1.0f;
                                            v19 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                        }
                                        catch (NumberFormatException v23) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        v20 = var21_20;
lbl159:
                                        // WatermarkWidget sources

                                        if (v20 == false) break block56;
                                        if (v19 >= 0) break block59;
                                    }
                                    catch (NumberFormatException v24) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v19 = 1;
                                break block56;
                            }
                            v19 = 0;
                        }
                        if (v19 == false) continue;
                        var28_28.add(var31_36 /* !! */ );
                        if (var21_20 != false) continue;
                        break;
                    }
                    var25_23 = (List)var28_28;
                    if (var1Fixall <= 0L) break block54;
                    v16 = false;
                }
                var26_25 = v16;
            }
            var27_27 = var25_23.iterator();
            block36: while (var27_27.hasNext()) {
                var28_28 = var27_27.next();
lbl188:
                // WatermarkWidget sources

                while (true) {
                    block67: {
                        block68: {
                            block64: {
                                block65: {
                                    block66: {
                                        block63: {
                                            block61: {
                                                block62: {
                                                    var29_31 = (ModuleElement)var28_28;
                                                    var30_35 = false;
                                                    try {
                                                        try {
                                                            try {
                                                                v25 /* !! */  = var21_20;
                                                                if (var1Fixall > 0L) {
                                                                    if (v25 /* !! */  == false) break block60;
                                                                    v25 /* !! */  = (CallSite)Intrinsics.areEqual(var29_31.x().X(), this.o.v());
                                                                }
                                                                if (var21_20 == false) break block61;
                                                            }
                                                            catch (NumberFormatException v26) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v25 /* !! */  == false) break block62;
                                                        }
                                                        catch (NumberFormatException v27) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v28 = (float)this.m - (float)this.K * (this.B * (1.0f - this.CatleanPacket.a()));
                                                        break block63;
                                                    }
                                                    catch (NumberFormatException v29) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v25 /* !! */  = (CallSite)this.m;
                                            }
                                            v28 = (float)v25 /* !! */  + (float)this.K * (this.B * this.CatleanPacket.a());
                                        }
                                        var31_37 = v28;
                                        try {
                                            try {
                                                var29_31.c(var31_37 + 3.0f);
                                                v30 = var29_31;
                                                v31 /* !! */  = var21_20;
                                                if (var1Fixall < 0L) break block64;
                                                if (v31 /* !! */  == false) break block65;
                                                if (Intrinsics.areEqual(v30.x().X(), this.o.v())) {
                                                }
                                                ** GOTO lbl259
                                            }
                                            catch (NumberFormatException v32) {
                                                throw new NumberFormatException();
                                            }
                                            var29_31.b((float)this.N + 44.0f + var22_17);
                                            v33 = var22_17;
                                            v34 = var29_31.b() + WatermarkWidget.0f;
                                            if (var21_20 == false) break block66;
                                        }
                                        catch (NumberFormatException v35) {
                                            throw new NumberFormatException();
                                        }
                                        var22_17 = v33 + v34;
                                        try {
                                            v33 = var24_22;
                                            v34 = var29_31.O() != false ? 31.0f : 17.0f;
                                        }
                                        catch (NumberFormatException v36) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var24_22 = v33 + (v34 + WatermarkWidget.0f);
                                    try {
                                        v37 = var21_20;
                                        if (var1Fixall <= 0L) break block67;
                                        if (v37 != false) break block68;
lbl259:
                                        // WatermarkWidget sources

                                        v30 = var29_31;
                                    }
                                    catch (NumberFormatException v38) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v31 /* !! */  = (CallSite)this.N;
                            }
                            v30.b((float)v31 /* !! */  + 44.0f + var23_19);
                            var23_19 += var29_31.b() + WatermarkWidget.0f;
                        }
                        var29_31.Z(var5_4, var3_2, var4_3, var19_15, this.CatleanPacket.a(), var6_5);
                        v37 = var21_20;
                    }
                    if (v37 != false) continue block36;
                    break;
                }
                break;
            }
            this.p.j(45.0f + var24_22, var7_6);
            ** while (var1Fixall < 0L)
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void I(char a, short a, int a, @NotNull Selector selector) {
        block13: {
            block14: {
                block12: {
                    block10: {
                        block11: {
                            var5_5 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ GuiRenderer.b;
                            var7_6 = var5_5 ^ 77513248189012L;
                            EnumHolder135 = ReflectionInterop.a("A", (long)5696485701699272970L, (long)var5_5);
                            Intrinsics.checkNotNullParameter(selector, (String)GuiRenderer.a("c", (int)6396, (long)(5936251337683426851L ^ var5_5)));
                            this.n = this.o;
                            this.o = selector;
                            var9_7 = EnumHolder135;
                            try {
                                Proxy = this;
                                cfr_temp_0 = this.n.g() - this.o.g();
                                ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                if (var9_7 == false) break block10;
                                if (ShaderManager <= 0) break block11;
                            }
                            catch (NumberFormatException Internal36) {
                                throw new NumberFormatException();
                            }
                            ShaderManager = (float)true;
                            break block10;
                        }
                        ShaderManager = -1;
                    }
                    try {
                        try {
                            Proxy.K = (int)ShaderManager;
                            ReflectionUtil156 = var9_7;
                            if (a < '\u0000') ** GOTO lbl48
                            if (ReflectionUtil156 == false) break block12;
                            if (this.K == 1) {
                            }
                            ** GOTO lbl49
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil22.x.H().S(var7_6);
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (a <= 0) break block13;
                    ReflectionUtil156 = var9_7;
lbl48:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 != false) break block14;
lbl49:
                    // WatermarkWidget sources

                    ReflectionUtil22.LambdaFn27.a().S(var7_6);
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
            }
            this.t.V(0.0f);
            this.t.T(this.CatleanPacket.a());
        }
    }

    /*
     * Exception decompiling
     */
    public final void M(double mouseX, double mouseY, long a, int button) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [81[DOLOOP]], but top level block is 91[SIMPLE_IF_TAKEN]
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

    public final void x(long a10, double mouseX, double mouseY, int button) {
        block16: {
            Iterable iterable;
            CallSite callSite;
            block17: {
                ModuleElement ba2;
                long l10;
                block15: {
                    l10 = (a10 = b ^ a10) ^ 0x3665EF178B9BL;
                    callSite = ReflectionInterop.a("A", (long)8275505088493305055L, (long)a10);
                    try {
                        try {
                            ba2 = this.f;
                            if (callSite == false) break block15;
                            if (ba2 == null) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ba2 = this.f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    Object object;
                    try {
                        try {
                            object = ba2;
                            if (ba2 == null) break block16;
                            iterable = ((ModuleElement)object).R(l10);
                            if (callSite == false) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = iterable;
                        if (iterable == null) break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    iterable = (Iterable)object;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            List list = iterable;
            boolean bl2 = false;
            block12: for (Object t10 : list) {
                GuiComponent a_2 = (GuiComponent)t10;
                boolean bl3 = false;
                try {
                    a_2.x(mouseX, mouseY, button);
                    do {
                        CallSite callSite2 = callSite;
                        if (a10 >= 0L) {
                            if (callSite2 == false) break block16;
                            callSite2 = callSite;
                        }
                        if (callSite2 != false) continue block12;
                    } while (a10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    public final void O(int key, char a10, int a11, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x347B616860BBL;
        Iterable iterable = this.P;
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)-619634196767884959L, (long)l10);
        block2: while (iterator2.hasNext()) {
            Object t10 = iterator2.next();
            ModuleElement ba2 = (ModuleElement)t10;
            boolean bl3 = false;
            try {
                ba2.b(l11, key);
                do {
                    CallSite callSite2 = callSite;
                    if (a11 >= 0) {
                        if (callSite2 == false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (a11 <= 0);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final void W(char c10, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x600617282B5FL;
        Iterable iterable = this.P;
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)27781491076391730L, (long)a10);
        block2: while (iterator2.hasNext()) {
            Object t10 = iterator2.next();
            ModuleElement ba2 = (ModuleElement)t10;
            boolean bl3 = false;
            try {
                ba2.i(l10, c10);
                do {
                    CallSite callSite2 = callSite;
                    if (a10 >= 0L) {
                        if (callSite2 != false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (a10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final boolean W(char a10, double mouseX, double mouseY, double verticalAmount, double horizontalAmmount, long a11) {
        boolean bl2;
        block7: {
            long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ b;
            long l11 = l10 ^ 0x2C67CF468C9L;
            boolean bl3 = false;
            CallSite callSite = ReflectionInterop.a("A", (long)-1305484656791679311L, (long)l10);
            Iterable iterable = this.P;
            boolean bl4 = false;
            for (Object t10 : iterable) {
                CallSite callSite2;
                block5: {
                    block6: {
                        ModuleElement ba2 = (ModuleElement)t10;
                        boolean bl5 = false;
                        try {
                            try {
                                callSite2 = callSite;
                                if (a11 <= 0L) break block5;
                                if (callSite2 != false) break block6;
                                bl2 = ba2.T(l11, mouseX, mouseY, verticalAmount);
                                if (callSite != false) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl3 = true;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 == false) continue;
                break;
            }
            bl2 = bl3;
        }
        return bl2;
    }

    public final void j(double verticalAmount, double horizontalAmmount) {
        this.F += (int)(verticalAmount * (double)10.0f);
        this.S += (int)(horizontalAmmount * (double)10.0f);
    }

    private final float f(float f10, float f11, float f12, long l10) {
        float f13;
        l10 = b ^ l10;
        try {
            f13 = ReflectionUtil12.a.z() > 5 ? 1.0f / (float)ReflectionUtil12.a.z() : 0.016f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        float f14 = Math.clamp(f13 * f12, 0.0f, 1.0f);
        return (1.0f - f14) * f10 + f14 * f11;
    }

    public final void L(long l10) {
        block13: {
            Iterable iterable;
            CallSite callSite;
            block14: {
                long l11 = (l10 = b ^ l10) ^ 0x264C5DF078FDL;
                callSite = ReflectionInterop.a("A", (long)-9083771934596406593L, (long)l10);
                try {
                    Object object;
                    try {
                        try {
                            try {
                                if (callSite != false) break block13;
                                object = this.f;
                                if (object == null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            iterable = ((ModuleElement)object).R(l11);
                            if (callSite != false) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = iterable;
                        if (iterable == null) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    iterable = (Iterable)object;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            List list = iterable;
            boolean bl2 = false;
            block10: for (Object t10 : list) {
                GuiComponent a_2 = (GuiComponent)t10;
                boolean bl3 = false;
                try {
                    a_2.e();
                    do {
                        CallSite callSite2 = callSite;
                        if (l10 > 0L) {
                            if (callSite2 != false) break block13;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) continue block10;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
        this.s = true;
    }

    private final float Z(long l10, float f10) {
        float f11;
        block6: {
            int n10;
            block4: {
                block5: {
                    l10 = b ^ l10;
                    CallSite callSite = ReflectionInterop.a("A", (long)-6607989458135586228L, (long)l10);
                    try {
                        try {
                            n10 = Float.isNaN(f10);
                            if (callSite == false) break block4;
                            if (n10 == 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f11 = 1.0f;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = MathKt.roundToInt((float)MathKt.roundToInt(f10 * 100.0f) / 100.0f * 10.0f);
            }
            f11 = (float)n10 / 10.0f;
        }
        return f11;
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
                                GuiRenderer.b = KeyCombiner.a(8036601263314764753L, 7402667807065427725L, MethodHandles.lookup().lookupClass()).a(129138785683084L);
                                GuiRenderer.g = new HashMap<K, V>(13);
                                var22 = GuiRenderer.b ^ 19948560704482L;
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
                                var31_3 = new String[10];
                                var29_4 = 0;
                                var28_5 = "*O`DS\u0087\u0006p\u00eb\u00f3\u0017\u008az\u00afo\u0005$\fy\u000f\u0002\u00b5\u00cd\u0013 ,\u00e3\u009dE\u00c6\u00d71<\\\n\u00dd\u00fe\u009f^\u00b0/\u00a0\u0012\u00809%\u00fb\u0002A\u00a8\u008aY\u00af\u00c0\u0011\u00db\t\u0010\u00f6\u00a2\u00eb\u00f2+e\u00bf\u0085\u0016\u0080\u001d5)sm\u0096 `m(\u00cf\b\u0017\u00c9\u00b8\u0098\u0082G\u00176X\u00e3I!s`\u00ba+\u00d0\u00d7\u00e1!\u001e\u0085\u00a4\u0091\u001a\u0086\r \u00eb\u00e3\u0089(\u0085w\u00e3\u00dbPa\u000b6\u00d2\u0002\u00a2\u00ccr\u00caR\u009b\u009b\u00d1\u001f;\u00ae[\u0094\u0089\u00e9\u0001\u00d7\u00f0\u0010\u000f\u001d\u009f\u009f\u008e\u0086|z\u00c3i\u0083q\u00fb\u00c8zd \u00a7S,w\u00c5\u00e5g\u00893\u0092,\u00c8b\u00cc=\u0016uG\u00dap\u00dec\u0097\u001d\u008e\u007f\u009a\u00fa\u00abH\u00c9\u00e6 ?\u0098\u00a9S\u000b\u001e\u00be\u0010\u0003\u00a1\u00ef\u00d8\u00e10\u000fxM\u0010\u00e0\u00d2ko\u00fe\u0002\u000f\u008aC\u00aby\u001djA";
                                var30_6 = "*O`DS\u0087\u0006p\u00eb\u00f3\u0017\u008az\u00afo\u0005$\fy\u000f\u0002\u00b5\u00cd\u0013 ,\u00e3\u009dE\u00c6\u00d71<\\\n\u00dd\u00fe\u009f^\u00b0/\u00a0\u0012\u00809%\u00fb\u0002A\u00a8\u008aY\u00af\u00c0\u0011\u00db\t\u0010\u00f6\u00a2\u00eb\u00f2+e\u00bf\u0085\u0016\u0080\u001d5)sm\u0096 `m(\u00cf\b\u0017\u00c9\u00b8\u0098\u0082G\u00176X\u00e3I!s`\u00ba+\u00d0\u00d7\u00e1!\u001e\u0085\u00a4\u0091\u001a\u0086\r \u00eb\u00e3\u0089(\u0085w\u00e3\u00dbPa\u000b6\u00d2\u0002\u00a2\u00ccr\u00caR\u009b\u009b\u00d1\u001f;\u00ae[\u0094\u0089\u00e9\u0001\u00d7\u00f0\u0010\u000f\u001d\u009f\u009f\u008e\u0086|z\u00c3i\u0083q\u00fb\u00c8zd \u00a7S,w\u00c5\u00e5g\u00893\u0092,\u00c8b\u00cc=\u0016uG\u00dap\u00dec\u0097\u001d\u008e\u007f\u009a\u00fa\u00abH\u00c9\u00e6 ?\u0098\u00a9S\u000b\u001e\u00be\u0010\u0003\u00a1\u00ef\u00d8\u00e10\u000fxM\u0010\u00e0\u00d2ko\u00fe\u0002\u000f\u008aC\u00aby\u001djA".length();
                                var27_7 = 24;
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
                                    var31_3[var29_4++] = GuiRenderer.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "N\u00e6\u0096N\u00b1\u00d2\u009cc\u00e6\u00dbh\u00cd\u001c\u009a*\u00f0\u00a7\u009cp\u00ed\u0012\u009e\u00c9\u00ca\u00d3H\u0091\u00fc\u00f9\u00d9 \u0087 \u009a\u00bd\u009e&\u001f\u00a8Y\u00e2^\u00b1\u000ff\u0017$\b(\u008da\u000e\bcBS\u00c1V0\"\u009c\u00a6\u00fem\u0091";
                                    var30_6 = "N\u00e6\u0096N\u00b1\u00d2\u009cc\u00e6\u00dbh\u00cd\u001c\u009a*\u00f0\u00a7\u009cp\u00ed\u0012\u009e\u00c9\u00ca\u00d3H\u0091\u00fc\u00f9\u00d9 \u0087 \u009a\u00bd\u009e&\u001f\u00a8Y\u00e2^\u00b1\u000ff\u0017$\b(\u008da\u000e\bcBS\u00c1V0\"\u009c\u00a6\u00fem\u0091".length();
                                    var27_7 = 32;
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
                                    var31_3[var29_4++] = GuiRenderer.a(var32_9).intern();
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
                        GuiRenderer.c = var31_3;
                        GuiRenderer.d = new String[10];
                        GuiRenderer.j = new HashMap<K, V>(13);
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
                        var17_12 = new long[15];
                        var14_13 = 0;
                        var15_14 = "\u0007\u00c8\u00a3\u0098\u0088\u00bf\u0016M\u00ee\u00d0d\u00a1<\u00dd\u00c9\u00ac\u0082\u00b6\u00af%Z\u00b6\u00bf\u0081x\u00a4\"\u00acZ/i\u0099\n\u00bf\u00bc\u00a3\u0092\u0085~\u0087\u00b0BM\u001e\u0007\u00c6aNf\u00fc\u008a\u00f4\u00da\u00f0Tk\u0088\u00fe\\.\u00eb~3\u0082:\nFRkj\u0098\u00133\u00f7O\u00d6\f\u00b8\u00957lO\u00d9\u00be\u00ce]\u009cK\u00c2&d0\u008f\u00af\u0091\u0087\u00dbU\u00eaH\u00e0\u00d5y\u00c4";
                        var16_15 = "\u0007\u00c8\u00a3\u0098\u0088\u00bf\u0016M\u00ee\u00d0d\u00a1<\u00dd\u00c9\u00ac\u0082\u00b6\u00af%Z\u00b6\u00bf\u0081x\u00a4\"\u00acZ/i\u0099\n\u00bf\u00bc\u00a3\u0092\u0085~\u0087\u00b0BM\u001e\u0007\u00c6aNf\u00fc\u008a\u00f4\u00da\u00f0Tk\u0088\u00fe\\.\u00eb~3\u0082:\nFRkj\u0098\u00133\u00f7O\u00d6\f\u00b8\u00957lO\u00d9\u00be\u00ce]\u009cK\u00c2&d0\u008f\u00af\u0091\u0087\u00dbU\u00eaH\u00e0\u00d5y\u00c4".length();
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
                            var15_14 = "Q\u008f\u00cd\u00c4\u0081\u00ce\"[W\u00b0VJ\u000be\u008b\u000e";
                            var16_15 = "Q\u008f\u00cd\u00c4\u0081\u00ce\"[W\u00b0VJ\u000be\u008b\u000e".length();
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
                GuiRenderer.h = var17_12;
                GuiRenderer.i = new Integer[15];
                GuiRenderer.q = new HashMap<K, V>(13);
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
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = "`\u00ae\u00d7\u0080\\o\u0081\u008c\u00c0\u00bf\n\u0004X\u0085FK\u00d5\u00abaI\u00ed[\u0013[";
                var5_25 = "`\u00ae\u00d7\u0080\\o\u0081\u008c\u00c0\u00bf\n\u0004X\u0085FK\u00d5\u00abaI\u00ed[\u0013[".length();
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
        GuiRenderer.k = var6_22;
        GuiRenderer.l = new Long[3];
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x8ED;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiRenderer", exception);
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
            GuiRenderer.d[n11] = GuiRenderer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiRenderer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6A91;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiRenderer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiRenderer.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiRenderer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2849;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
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
                throw new RuntimeException("su/catlean/GuiRenderer", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiRenderer.l[n11] = l13;
        }
        return l[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiRenderer.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiRenderer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiRenderer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiRenderer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

