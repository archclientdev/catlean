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
import java.util.Collection;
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
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;

public final class GuiUtil19
extends Screen {
    private final float W;
    private final float L;
    @NotNull
    private Easing N;
    private long m;
    private boolean M;
    private boolean S;
    private int i;
    @NotNull
    private final Color s;
    @NotNull
    private final Color j;
    @NotNull
    private final Color Q;
    @NotNull
    private final Color K;
    @NotNull
    private final Color X;
    @NotNull
    private final Color R;
    @NotNull
    private final Color t;
    private long o;
    @NotNull
    private final List z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    public GuiUtil19(long l10) {
        l10 = a ^ l10;
        super(Text.Flight((String)((Object)GuiUtil19.a("k", (int)31277, (long)(0xDB20F61A38BC5A3L ^ l10)))));
        this.W = 210.0f;
        this.L = 8.0f;
        this.N = Easing.LINEAR;
        this.m = h;
        this.M = true;
        this.S = true;
        this.i = (int)GuiUtil19.b("o", (int)24900, (long)(0x208CBFB5CDCAF284L ^ l10));
        this.s = new Color((int)GuiUtil19.b("o", (int)5515, (long)(0x560E2E34F8048649L ^ l10)));
        this.j = new Color((int)GuiUtil19.b("o", (int)8338, (long)(0x1541458BA7353353L ^ l10)));
        this.Q = new Color(-1);
        this.K = new Color((int)GuiUtil19.b("o", (int)20705, (long)(0x6A51DB8EBE554335L ^ l10)));
        this.X = new Color((int)GuiUtil19.b("o", (int)28753, (long)(0x4F99ECFD4D96E381L ^ l10)));
        this.R = new Color((int)GuiUtil19.b("o", (int)529, (long)(0x13A33231319111D7L ^ l10)));
        this.t = new Color((int)GuiUtil19.b("o", (int)17860, (long)(0x17D194B2BDACD601L ^ l10)));
        this.z = CollectionsKt.toList(Easing.U());
    }

    @NotNull
    public final Easing t() {
        return this.N;
    }

    public final long C() {
        return this.m;
    }

    public final void T(long l10) {
        this.m = l10;
    }

    public final boolean A() {
        return this.M;
    }

    public final void P(boolean bl2) {
        this.M = bl2;
    }

    public final boolean i() {
        return this.S;
    }

    public final void d(boolean bl2) {
        this.S = bl2;
    }

    public final int T() {
        return this.i;
    }

    public final void K(int n10) {
        this.i = n10;
    }

    @NotNull
    public final Color E() {
        return this.s;
    }

    @NotNull
    public final Color J() {
        return this.j;
    }

    @NotNull
    public final Color y() {
        return this.Q;
    }

    @NotNull
    public final Color p() {
        return this.K;
    }

    @NotNull
    public final Color f() {
        return this.X;
    }

    @NotNull
    public final Color q() {
        return this.R;
    }

    @NotNull
    public final Color r() {
        return this.t;
    }

    protected void applyBlur(@NotNull DrawContext context) {
        long l10 = a ^ 0x6DBABB2EAAF1L;
        long cfr_ignored_0 = 0x6E5E541FB8AFE308L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void renderBackground(@NotNull DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        long l10 = a ^ 0x6403C1E9D2FL;
        long cfr_ignored_0 = 0x6E5E3FE53F9FD4D6L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        float f10;
        float f11;
        float f12;
        float f13;
        long l10;
        long l11;
        long l12;
        block18: {
            int n10;
            String string;
            int n11;
            int n12;
            int n13;
            long l13;
            int n14;
            int n15;
            int n16;
            long l14;
            block16: {
                block17: {
                    long l15 = l12 = a ^ 0x41C57CA1AD8DL;
                    l11 = l15 ^ 0x632410B63E18L;
                    l14 = l15 ^ 0x5F96530F4F08L;
                    long l16 = l15 ^ 0x67DF8CAEF116L;
                    n16 = (int)(l16 >>> 48);
                    n15 = (int)(l16 << 16 >>> 48);
                    n14 = (int)(l16 << 32 >>> 32);
                    l10 = l15 ^ 0x7D2B73E7F2F8L;
                    l13 = l15 ^ 0xED70ADF0619L;
                    long l17 = l15 ^ 0x7CC18C77CB59L;
                    n13 = (int)(l17 >>> 48);
                    n12 = (int)(l17 << 16 >>> 32);
                    n11 = (int)(l17 << 48 >>> 48);
                    long cfr_ignored_0 = 0x4A2190BA160C8A2AL ^ l12;
                    Intrinsics.checkNotNullParameter(context, "context");
                    string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                    try {
                        try {
                            this.o = Mc.Z();
                            n10 = this.M;
                            if (string == null) break block16;
                            if (n10 != 0) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        this.o = Math.min(this.o, this.m);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = Mc.H((short)n16, (short)n15, n14).getWindow().getScaledWidth();
            }
            f13 = n10;
            f12 = Mc.H((short)n16, (short)n15, n14).getWindow().getScaledHeight();
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            long cfr_ignoredFixall = 0x7ED6585FB2A8AC8CL ^ l12;
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
            Matrix3x2fStack matrix3x2fStack2 = matrix3x2fStack;
            Color[] colorArray = new Color[]{this.s};
            RenderUtil.E.r(matrix3x2fStack2, (short)n13, 0.0f, 0.0f, n12, f13, n11, f12, colorArray);
            colorArray = new Color[]{this.j};
            RenderUtil.E.r(matrix3x2fStack2, (short)n13, 0.0f, 0.0f, n12, this.W, n11, f12, colorArray);
            long cfr_ignored_2 = 0x4E70BA4C03F2DB01L ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "EASING DEBUG", this.L, this.L, this.Q);
            long cfr_ignored_3 = 0x30F499707845C229L ^ l12;
            float f14 = this.L + (float)18;
            long cfr_ignored_4 = 0x474BABBB2059C3F8L ^ l12;
            long cfr_ignored_5 = 0x582401AECDF4E3ACL ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "duration: " + this.m + "ms", this.L, f14, this.K);
            long cfr_ignored_6 = 0x7EB748A52AA7B743L ^ l12;
            long cfr_ignored_7 = 0x30A72A49596DAAF9L ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "loop: " + this.M, this.L, f14 += (float)14, this.K);
            long cfr_ignored_8 = 0x7EB748A52AA7B743L ^ l12;
            long cfr_ignored_9 = 0x616C6053381CAD92L ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "pingPong: " + this.S, this.L, f14 += (float)14, this.K);
            long cfr_ignored_10 = 0x7EB748A52AA7B743L ^ l12;
            long cfr_ignored_11 = 0x5017F5AB77EFD04L ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "samples: " + this.i, this.L, f14 += (float)14, this.K);
            long cfr_ignored_12 = 0x30F499707845C229L ^ l12;
            long cfr_ignored_13 = 0x5A590DB5E26508CAL ^ l12;
            ReflectionUtil61.D(l13).o(l14, context, "Easings:", this.L, f14 += (float)18, this.Q);
            long cfr_ignored_14 = 0x7EB748A52AA7B743L ^ l12;
            f14 += (float)14;
            float f15 = 14.0f;
            Iterator iterator2 = ((Iterable)this.z).iterator();
            int n17 = 0;
            while (iterator2.hasNext()) {
                Color color;
                float f16;
                float f17;
                String string2;
                DrawContext drawContext;
                LambdaFn10 fc2;
                float f18;
                boolean bl2;
                Easing sa2;
                block19: {
                    boolean bl3;
                    int n18 = n17++;
                    sa2 = (Easing)((Object)iterator2.next());
                    try {
                        bl3 = sa2 == this.N;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = bl3;
                    f18 = f14 + (float)n18 * f15;
                    try {
                        try {
                            f11 = f18 + f15;
                            f10 = f12 - this.L;
                            if (string == null) break block18;
                            if (f11 > f10) break;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Color[] colorArray2 = new Color[]{this.X};
                    RenderUtil.E.r(matrix3x2fStack2, (short)n13, WatermarkWidget.0f, f18 - 1.0f, n12, this.W - 4.0f, n11, f15, colorArray2);
                }
                try {
                    fc2 = ReflectionUtil61.D(l13);
                    drawContext = context;
                    string2 = sa2.name();
                    f17 = this.L;
                    f16 = f18;
                    color = bl2 ? this.Q : this.K;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Color color2 = color;
                float f19 = f16;
                float f20 = f17;
                String string3 = string2;
                DrawContext drawContext2 = drawContext;
                fc2.o(l14, drawContext2, string3, f20, f19, color2);
                if (string != null) continue;
            }
            f11 = this.W;
            f10 = this.L;
        }
        float f21 = f11 + f10;
        float f22 = f13 - f21 - this.L;
        float f23 = f12 - this.L - this.L;
        float f24 = f23 * 0.62f;
        float f25 = f23 - f24 - this.L;
        try {
            this.s(context, f21, this.L, f22, l11, f24);
            this.V(context, f21, l10, this.L + f24 + this.L, f22, f25);
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-9053111704135426479L, (long)l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    private final void s(DrawContext var1Fixall, float var2_2, float var3_3, float var4_4, long var5_5, float var7_6) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [11[DOLOOP], 10[DOLOOP]], but top level block is WatermarkWidget[TRYBLOCK]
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

    private final void V(DrawContext drawContext, float f10, long l10, float f11, float f12, float f13) {
        double d10;
        double d11;
        float f14;
        float f15;
        float f16;
        Matrix3x2fStack matrix3x2fStack;
        int n10;
        int n11;
        int n12;
        long l11;
        long l12;
        block14: {
            double d12;
            double d13;
            block15: {
                block16: {
                    double d14;
                    CallSite callSite;
                    block13: {
                        double d15;
                        block12: {
                            long l13;
                            long l14;
                            block10: {
                                block11: {
                                    long l15 = l10 = a ^ l10;
                                    long l16 = l15 ^ 0x682C074D87B6L;
                                    int n13 = (int)(l16 >>> 32);
                                    int n14 = (int)(l16 << 32 >>> 40);
                                    int n15 = (int)(l16 << 56 >>> 56);
                                    l12 = l15 ^ 0x57EDA09C93B2L;
                                    l11 = l15 ^ 0x6ACF94CDAA3L;
                                    long l17 = l15 ^ 0x74BA7FE417E3L;
                                    n12 = (int)(l17 >>> 48);
                                    n11 = (int)(l17 << 16 >>> 32);
                                    n10 = (int)(l17 << 48 >>> 48);
                                    Matrix3x2fStack matrix3x2fStack2 = drawContext.getMatrices();
                                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)GuiUtil19.a("k", (int)16538, (long)(0x28FE813587C39D9FL ^ l10))));
                                    matrix3x2fStack = matrix3x2fStack2;
                                    CallSite callSite2 = ReflectionInterop.a("A", (long)6828266233649511377L, (long)l10);
                                    Color[] colorArray = new Color[]{new Color((int)GuiUtil19.b("o", (int)4495, (long)(0x1CE3F7F790CF60D1L ^ l10)))};
                                    RenderUtil.E.r(matrix3x2fStack, (short)n12, f10, f11, n11, f12, n10, f13, colorArray);
                                    callSite = callSite2;
                                    ReflectionUtil61.D(l11).o(l12, drawContext, (String)((Object)GuiUtil19.a("k", (int)20040, (long)(0x61261A5AF04F1344L ^ l10))), f10 + this.L, f11 + this.L, this.Q);
                                    f16 = f10 + this.L;
                                    f15 = f11 + f13 / (float)WatermarkWidget;
                                    f14 = f12 - this.L * (float)WatermarkWidget;
                                    try {
                                        try {
                                            RenderUtil.M(n13, RenderUtil.E, n14, matrix3x2fStack, f16, (byte)n15, f15, f16 + f14, f15, new Color((int)GuiUtil19.b("o", (int)30315, (long)(0xF946F089C7F8736L ^ l10))), null, (int)GuiUtil19.b("o", (int)24294, (long)(0x17835CEB55472FBCL ^ l10)), null);
                                            l14 = this.m;
                                            l13 = 0L;
                                            if (callSite == null) break block10;
                                            if (l14 > l13) break block11;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        d15 = 1.0;
                                        break block12;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                l14 = this.o;
                                l13 = this.m;
                            }
                            d15 = (double)(l14 % l13) / (double)this.m;
                        }
                        d14 = d15;
                        try {
                            if (this.S) break block13;
                            d11 = d14;
                            break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    d10 = d14 * WatermarkWidget.0;
                    try {
                        try {
                            d13 = d10;
                            d12 = 1.0;
                            if (callSite == null) break block15;
                            if (!(d13 <= d12)) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d11 = d10;
                        break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d13 = WatermarkWidget.0;
                d12 = d10;
            }
            d11 = d13 - d12;
        }
        double d16 = d11;
        d10 = this.m(((Number)this.N.B().invoke(d16)).doubleValue());
        float f17 = f16 + (float)(d10 * (double)f14);
        Color[] colorArray = new Color[]{new Color((int)GuiUtil19.b("o", (int)28257, (long)(0x979FFEF9DFD9F34L ^ l10)))};
        RenderUtil.E.r(matrix3x2fStack, (short)n12, f17 - 1.0f, f15 - 1.0f, n11, WatermarkWidget.0f, n10, WatermarkWidget.0f, colorArray);
        ReflectionUtil61.D(l11).o(l12, drawContext, (String)((Object)GuiUtil19.a("k", (int)31709, (long)(0x380772152D5BA6C8L ^ l10))) + this.C(d16) + (String)((Object)GuiUtil19.a("k", (int)31713, (long)(0x4A077CDE5193A6EBL ^ l10))) + this.C(d10), f10 + this.L, f11 + f13 - this.L - (float)GuiUtil19.b("o", (int)30908, (long)(0x1090B9E486DF09E0L ^ l10)), this.K);
    }

    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        int n10;
        block28: {
            block27: {
                int n11;
                int n12;
                block31: {
                    block30: {
                        block32: {
                            int n13;
                            block29: {
                                int n14;
                                int n15;
                                int n16;
                                int n17;
                                String string;
                                block25: {
                                    block24: {
                                        block26: {
                                            int n18;
                                            block23: {
                                                long l10 = a ^ 0x73C8149F21EBL;
                                                long cfr_ignored_0 = 0xE54CBFCDC6795C7L ^ l10;
                                                Intrinsics.checkNotNullParameter(click, "click");
                                                int n19 = (int)click.x();
                                                string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                                                n17 = (int)click.y();
                                                long cfr_ignored_3 = 0xCC020B58C910501L ^ l10;
                                                cfr_ignored_3 = 0x2770D5D22A8587B9L ^ l10;
                                                cfr_ignored_3 = 0x30F4AB7D107B4E4FL ^ l10;
                                                n16 = (int)this.L + 18 + 56 + 18;
                                                long cfr_ignored_4 = 0x7EDA9AC672536A7CL ^ l10;
                                                n15 = 14;
                                                try {
                                                    try {
                                                        try {
                                                            int n18 = 0;
                                                            n18 = n19;
                                                            if (string == null) break block23;
                                                            if (n14 > n18) break block24;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        n14 = n19;
                                                        if (string == null) break block25;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n18 = (int)this.W;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (n14 >= n18) break block26;
                                                n14 = 1;
                                                break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        n14 = 0;
                                        break block25;
                                    }
                                    n14 = 0;
                                }
                                try {
                                    try {
                                        if (n14 == 0) break block27;
                                        n10 = n17;
                                        if (string == null) break block28;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n10 < n16) break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n12 = (n17 - n16) / n15;
                                try {
                                    try {
                                        try {
                                            int n13 = 0;
                                            n13 = n12;
                                            if (string == null) break block29;
                                            if (n11 > n13) break block30;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n11 = n12;
                                        if (string == null) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n13 = ((Collection)this.z).size();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (n11 >= n13) break block32;
                                n11 = 1;
                                break block31;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n11 = 0;
                        break block31;
                    }
                    n11 = 0;
                }
                try {
                    if (n11 != 0) {
                        this.N = (Easing)((Object)this.z.get(n12));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = super.mouseClicked(click, doubled);
        }
        return n10 != 0;
    }

    private final double m(double d10) {
        return d10;
    }

    private final String C(double d10) {
        return String.valueOf((double)MathKt.roundToInt(d10 * 1000.0) / 1000.0);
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
                            GuiUtil19.a = KeyCombiner.a(3942072890943617694L, 7753576020105595436L, MethodHandles.lookup().lookupClass()).a(342954656616L);
                            GuiUtil19.d = new HashMap<K, V>(13);
                            var16 = GuiUtil19.a ^ 54678624058840L;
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
                            var25_3 = new String[20];
                            var23_4 = 0;
                            var22_5 = "\u0092\u0099g\u008c\u00c2\u0014\u00dd\u00ffx\u00e8=\u00c2\u00a0\u00dd=Z\u0018^\u00f0\u00b2\u00fb\u001dAc\u0003\u00fd\u001b\u00e3\u00f8\u00e5\t\u00b6\u0098\u00aao\u00d9\u0007knA\u00de \u00d3\u00c9\u0017wF\u0013\u00ee\u00f8\u00a2\u00e4\u0092L\u009f\u0094\u00fe{0\u00ab\u0091\u00eeUC\u00ecxM\u00d5WE\u00dct\u00edi\u0018?\u00dd\u000f\fAz\u0091rG*\u00f0\u0011_\u001c!q@\u00fb\u00ba\"Fs\u0097\u00d2\u0010\u0003~\u00c7gr\u009a\u00d0!\u00cfLmg#\u00ce\u00e1:\u0010\u00c4v\u009e2I>(- *\u00cb\u00e1x\u009b\u00c0i\u0010\u0091\u00dd\u0087\u00be\u00c1L\u0093\u00f2{,D1\u00e0\u00fe\u00050\u0018\t\u00d60K\u00f2\u00e5X\u00bb\u00a0\u00cb\u00bc\u00c7F\u008e\u00eb\u00e3\u00efvKg\u001e)\u00f5\u00cd\u0018\u00ccxU\u00da\u00e7n\rd8\u0090`c\\}\u0082\u00d6\u00db\u008d\u0091\u00c0\u00c3\u00ce\u00e8O !\u00bbl\u00a9\u00bb\u007f\u00dc\u00a0\u00a6c\b\u0097\u00f5\u0002\r\u00b7\u00a0\u00b1%c\fO+q\u00c2j\u00b8\u0002e\u00e9;\u00d0\u0010~OBFSTR\u00ec\u0014~\u0091\u000f\u000evm\u00bds\u0085\u00ce\u00ed\u0018\u00eb\u0005\u00f1#i\u0089\u0096{8?`6\u009e\u00d1n)Z\u007f|\u00e7\u00ec\u00db|r >\u0099\u00d6\u0014(\u0089\u00cah\u00e5D\u00a4\u0098\u00a5M\u0006\u0091\u0089\u00c5R\u00d2\u001b\u00b3E\u00c6\u00b0Q\u00b8\u00cc\u0010\u000f\u00d9\f q|\u00cbXp-\u00c2\u008c\u0019\u009c\u00c9\u00f7\u0088\u00da\u0080\u00d1\u009c\u00da9\u00b2\u00d8\u00b1\u00e5U\u00cc\u00fa\u00fe\u00f1V\u00c2\u00b4\u00c7\u0010TN\u00cc8\u000b31W[\u0014\u00bb\u00b0\u00c1b\u00ac\u00a3\u0010*\u009bl]`5fm\u00f5u\u001a\u0002\u00bb\u00cc\u00b5U\u0010\u0000OF\u0007\u00e1\u00c0\u0006\u00ff\u00e1\u0016\f\u0003\u00a8O\u00d99\u0010\u00ad\u00e8\u0000\u00b8\u000f\u0092\u00ea\u00b8Mt|\u001ff\u0082,\u00f0";
                            var24_6 = "\u0092\u0099g\u008c\u00c2\u0014\u00dd\u00ffx\u00e8=\u00c2\u00a0\u00dd=Z\u0018^\u00f0\u00b2\u00fb\u001dAc\u0003\u00fd\u001b\u00e3\u00f8\u00e5\t\u00b6\u0098\u00aao\u00d9\u0007knA\u00de \u00d3\u00c9\u0017wF\u0013\u00ee\u00f8\u00a2\u00e4\u0092L\u009f\u0094\u00fe{0\u00ab\u0091\u00eeUC\u00ecxM\u00d5WE\u00dct\u00edi\u0018?\u00dd\u000f\fAz\u0091rG*\u00f0\u0011_\u001c!q@\u00fb\u00ba\"Fs\u0097\u00d2\u0010\u0003~\u00c7gr\u009a\u00d0!\u00cfLmg#\u00ce\u00e1:\u0010\u00c4v\u009e2I>(- *\u00cb\u00e1x\u009b\u00c0i\u0010\u0091\u00dd\u0087\u00be\u00c1L\u0093\u00f2{,D1\u00e0\u00fe\u00050\u0018\t\u00d60K\u00f2\u00e5X\u00bb\u00a0\u00cb\u00bc\u00c7F\u008e\u00eb\u00e3\u00efvKg\u001e)\u00f5\u00cd\u0018\u00ccxU\u00da\u00e7n\rd8\u0090`c\\}\u0082\u00d6\u00db\u008d\u0091\u00c0\u00c3\u00ce\u00e8O !\u00bbl\u00a9\u00bb\u007f\u00dc\u00a0\u00a6c\b\u0097\u00f5\u0002\r\u00b7\u00a0\u00b1%c\fO+q\u00c2j\u00b8\u0002e\u00e9;\u00d0\u0010~OBFSTR\u00ec\u0014~\u0091\u000f\u000evm\u00bds\u0085\u00ce\u00ed\u0018\u00eb\u0005\u00f1#i\u0089\u0096{8?`6\u009e\u00d1n)Z\u007f|\u00e7\u00ec\u00db|r >\u0099\u00d6\u0014(\u0089\u00cah\u00e5D\u00a4\u0098\u00a5M\u0006\u0091\u0089\u00c5R\u00d2\u001b\u00b3E\u00c6\u00b0Q\u00b8\u00cc\u0010\u000f\u00d9\f q|\u00cbXp-\u00c2\u008c\u0019\u009c\u00c9\u00f7\u0088\u00da\u0080\u00d1\u009c\u00da9\u00b2\u00d8\u00b1\u00e5U\u00cc\u00fa\u00fe\u00f1V\u00c2\u00b4\u00c7\u0010TN\u00cc8\u000b31W[\u0014\u00bb\u00b0\u00c1b\u00ac\u00a3\u0010*\u009bl]`5fm\u00f5u\u001a\u0002\u00bb\u00cc\u00b5U\u0010\u0000OF\u0007\u00e1\u00c0\u0006\u00ff\u00e1\u0016\f\u0003\u00a8O\u00d99\u0010\u00ad\u00e8\u0000\u00b8\u000f\u0092\u00ea\u00b8Mt|\u001ff\u0082,\u00f0".length();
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
                                var25_3[var23_4++] = GuiUtil19.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "j;;\u0000\t\u00c4_\u00885\u00c4\u0081\u0081hg\\]\u0010\u00da\u0017\u00aa8~\u0006\"U\u00106\u00b1\fZ\u0086\u00d2\u00f2";
                                var24_6 = "j;;\u0000\t\u00c4_\u00885\u00c4\u0081\u0081hg\\]\u0010\u00da\u0017\u00aa8~\u0006\"U\u00106\u00b1\fZ\u0086\u00d2\u00f2".length();
                                var21_7 = 16;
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
                                var25_3[var23_4++] = GuiUtil19.a(var26_9).intern();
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
                    GuiUtil19.b = var25_3;
                    GuiUtil19.c = new String[20];
                    GuiUtil19.g = new HashMap<K, V>(13);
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
                    var11_12 = new long[26];
                    var8_13 = 0;
                    var9_14 = "\u00df\u00bcu.Bd\u00e1\u001e;\u00c6/\u00ae\u0011\u00da9\u00cc\u00d5K\u00f6\u00c0'|\u00ccg\u0010\u00ad\u0016\u00de\u00f3c\u0097\u00f9&\u00b6\u0083\u00bb\u0094\u00c5\u00b6\u008fCXL\u0080)w\u0090U\u009aPE\u00c5\u00efN\u0012\u0006;o\u00f1\u0006\u00edP\u00f1IW\u0093_1\u00ef\u00a3Ce\u00c5.`\u00e7V\u00ad\u0089\u001e\u00e1\u0001Vs]\u00a1|\u00b5\u00f3\u00f2*\u00ae~\u0014\u0080:\u0091B\u00c9\u009cc\u001f\u0018\b\u001eIO\u0017\u00b6XH\u000f$\u0081\u00c9\u00bc\u00f2\u0002\u00b2\u00c4E\u00b5\u00f4U\u009c\u00f4\u00a5\u0087\u00fe-6\u00c7-\u00d8\u00a4\u00f0\u009e\u00bf\u00a6\u00bfp\u0094C\u0005\u0010\u00fd\u000f\u00c6\u009b\r\u00da`\u00bd\u00fe\u00e5\u00d9e7\u00ce~|\u00ab\u00e3'_( \u0092\u0089\u0016\u00fc\u00d6\u00f1f\u00c7vys\u00b1Y\u00ecC\u00b26z\u0098L\u00b0%q\u000f\u001a";
                    var10_15 = "\u00df\u00bcu.Bd\u00e1\u001e;\u00c6/\u00ae\u0011\u00da9\u00cc\u00d5K\u00f6\u00c0'|\u00ccg\u0010\u00ad\u0016\u00de\u00f3c\u0097\u00f9&\u00b6\u0083\u00bb\u0094\u00c5\u00b6\u008fCXL\u0080)w\u0090U\u009aPE\u00c5\u00efN\u0012\u0006;o\u00f1\u0006\u00edP\u00f1IW\u0093_1\u00ef\u00a3Ce\u00c5.`\u00e7V\u00ad\u0089\u001e\u00e1\u0001Vs]\u00a1|\u00b5\u00f3\u00f2*\u00ae~\u0014\u0080:\u0091B\u00c9\u009cc\u001f\u0018\b\u001eIO\u0017\u00b6XH\u000f$\u0081\u00c9\u00bc\u00f2\u0002\u00b2\u00c4E\u00b5\u00f4U\u009c\u00f4\u00a5\u0087\u00fe-6\u00c7-\u00d8\u00a4\u00f0\u009e\u00bf\u00a6\u00bfp\u0094C\u0005\u0010\u00fd\u000f\u00c6\u009b\r\u00da`\u00bd\u00fe\u00e5\u00d9e7\u00ce~|\u00ab\u00e3'_( \u0092\u0089\u0016\u00fc\u00d6\u00f1f\u00c7vys\u00b1Y\u00ecC\u00b26z\u0098L\u00b0%q\u000f\u001a".length();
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
                        var9_14 = "\u00fc<\u0010O\u00dc\u00cf\u0094PX\u00cd*i\u00b0T\u00b9\u00de";
                        var10_15 = "\u00fc<\u0010O\u00dc\u00cf\u0094PX\u00cd*i\u00b0T\u00b9\u00de".length();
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
            GuiUtil19.e = var11_12;
            GuiUtil19.f = new Integer[26];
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
        var2_22 = 940518878741957542L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil19.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x272;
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
                throw new RuntimeException("su/catlean/GuiUtil19", exception);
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
            GuiUtil19.c[n11] = GuiUtil19.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil19.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E20;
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
                throw new RuntimeException("su/catlean/GuiUtil19", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil19.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil19.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil19.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

