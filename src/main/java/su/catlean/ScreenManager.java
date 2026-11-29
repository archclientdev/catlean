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
import su.catlean.ClickGuiState;
import su.catlean.RenderUtil;
import su.catlean.GuiUtil18;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil91;
import su.catlean.ThemeConfig;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class ScreenManager {
    @NotNull
    private String S;
    @NotNull
    private final ThemeConfig A;
    private float T;
    private float G;
    @NotNull
    private Color P;
    private boolean X;
    private boolean Y;
    private boolean D;
    private boolean N;
    private float r;
    private float n;
    @NotNull
    private final ClickGuiState b;
    @NotNull
    private final ClickGuiState f;
    @NotNull
    private final ClickGuiState i;
    @NotNull
    private final ArrayList B;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map j;
    private static final long[] k;
    private static final Long[] l;
    private static final Map m;

    public ScreenManager(@NotNull String id2, @NotNull ThemeConfig theme, float x10, float y10, long a10, @NotNull Color setting) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x5E6C1F2D90C1L;
        long l12 = l10 ^ 0x5393AF0966C6L;
        long l13 = l10 ^ 0x1C09A86EEC64L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ScreenManager.a("i", (int)179, (long)(0x6C1FCE94C5F1DEE9L ^ a10))));
        Intrinsics.checkNotNullParameter(theme, (String)((Object)ScreenManager.a("i", (int)9045, (long)(0x447AFA88CB61FD0EL ^ a10))));
        Intrinsics.checkNotNullParameter(setting, (String)((Object)ScreenManager.a("i", (int)7683, (long)(0x561025529F4CC05DL ^ a10))));
        this.S = id2;
        this.A = theme;
        CallSite callSite = ReflectionInterop.a("A", (long)-4514363579700063448L, (long)a10);
        this.T = x10;
        this.G = y10;
        this.P = setting;
        this.r = 116.0f;
        this.n = 14.0f;
        this.b = new ClickGuiState(Easing.OUT_QUINT, (long)ScreenManager.c("g", (int)30795, (long)(0x1749DE6E559F30D6L ^ a10)), (short)n10, (short)n11, n12);
        this.f = new ClickGuiState(Easing.OUT_QUINT, (long)ScreenManager.c("g", (int)19000, (long)(0x11838E3F5BE402A4L ^ a10)), (short)n10, (short)n11, n12);
        this.i = new ClickGuiState(Easing.OUT_QUINT, (long)ScreenManager.c("g", (int)19000, (long)(0x11838E3F5BE402A4L ^ a10)), (short)n10, (short)n11, n12);
        this.B = new ArrayList();
        int n13 = 4;
        int n14 = 0;
        block2: while (n14 < n13) {
            int n15 = n14++;
            boolean bl2 = false;
            try {
                this.B.add(new GuiUtil18(new ReflectionUtil91(this, l12), l11, this.T, this.G, n15));
                do {
                    CallSite callSite2 = callSite;
                    if (a10 >= 0L) {
                        if (callSite2 == null) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (a10 <= 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @NotNull
    public final String e() {
        return this.S;
    }

    public final void M(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)ScreenManager.a("i", (int)18737, (long)(0x33CBAC548ABA421DL ^ a10))));
        this.S = string;
    }

    @NotNull
    public final ThemeConfig N() {
        return this.A;
    }

    public final float r() {
        return this.T;
    }

    public final void u(float f10) {
        this.T = f10;
    }

    public final float l() {
        return this.G;
    }

    public final void L(float f10) {
        this.G = f10;
    }

    @NotNull
    public final Color a() {
        return this.P;
    }

    public final void U(char a10, int a11, char a12, @NotNull Color color) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ScreenManager.a("i", (int)2425, (long)(0x44562AC6C0A2133FL ^ l10))));
        this.P = color;
    }

    public final float p() {
        return this.r;
    }

    public final void t(float f10) {
        this.r = f10;
    }

    public final float n() {
        return this.n;
    }

    public final void K(float f10) {
        this.n = f10;
    }

    /*
     * Exception decompiling
     */
    public final void W(@NotNull DrawContext context, int mouseX, int mouseY, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [26[TRYBLOCK]], but top level block is 31[SWITCH]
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

    private final void t(long l10, Matrix3x2fStack matrix3x2fStack, int n10, int n11) {
        block3: {
            int n12;
            float[] fArray;
            float f10;
            float f11;
            long l11;
            block2: {
                long l12 = l10 = a ^ l10;
                long l13 = l12 ^ 0x435DECD147A0L;
                int n13 = (int)(l13 >>> 32);
                int n14 = (int)(l13 << 32 >>> 48);
                int n15 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x3A09CF349B40L;
                f11 = this.T + this.r - 48.0f + WatermarkWidget.0f;
                CallSite callSite = ReflectionInterop.a("A", (long)670676233088113471L, (long)l10);
                f10 = this.G + 10.0f + WatermarkWidget.0f;
                fArray = new float[3];
                Color.RGBtoHSB(this.P.getRed(), this.P.getGreen(), this.P.getBlue(), fArray);
                float f12 = f11 - 4.0f + (float)ScreenManager.b("o", (int)14049, (long)(0x36B37A33D51491DCL ^ l10)) * fArray[1];
                float f13 = f10 - 4.0f + (float)ScreenManager.b("o", (int)21163, (long)(0x43FF986C50C1F59EL ^ l10)) * (1.0f - fArray[WatermarkWidget]);
                char c10 = (char)n14;
                Color color = Color.BLACK;
                Intrinsics.checkNotNullExpressionValue(color, (String)((Object)ScreenManager.a("i", (int)26855, (long)(0x6F9A42D74E1CFEACL ^ l10))));
                ReflectionUtil02.M(matrix3x2fStack, f12, f13, 7.0f, 7.0f, WatermarkWidget.5f, n13, 1.5f, 1.0f, c10, 1.0f, this.P, color, 0.0f, 0.0f, (short)n15, 0.0f, (int)ScreenManager.b("o", (int)24748, (long)(0x170753A46C0C4790L ^ l10)), null);
                CallSite callSite2 = callSite;
                try {
                    n12 = this.Y;
                    if (callSite2 == null) break block2;
                    if (n12 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n12 = n10;
            }
            float f14 = Math.clamp(((float)n12 - f11) / 40.0f, 0.0f, 1.0f);
            float f15 = Math.clamp(1.0f - ((float)n11 - f10) / 40.0f, 0.0f, 1.0f);
            this.P = RenderUtil.E.e(l11, new Color(Color.HSBtoRGB(fArray[0], f14, f15)), (float)this.P.getAlpha() / 255.0f);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void j(long l10, Matrix3x2fStack matrix3x2fStack, int n10) {
        block5: {
            float f10;
            long l11;
            block4: {
                long l12 = l10 = a ^ l10;
                long l13 = l12 ^ 0x6E74A332D045L;
                int n11 = (int)(l13 >>> 32);
                int n12 = (int)(l13 << 32 >>> 48);
                int n13 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x172080D70CA5L;
                CallSite callSite = ReflectionInterop.a("A", (long)-7013347814082081574L, (long)l10);
                f10 = this.G + 11.0f;
                ReflectionUtil02.M(matrix3x2fStack, this.T + 58.0f, f10 - 4.0f + (float)ScreenManager.b("o", (int)10837, (long)(0x291FD856F2951A8AL ^ l10)) * (1.0f - (float)this.P.getAlpha() / 255.0f), 7.0f, 7.0f, WatermarkWidget.5f, n11, 1.0f, 1.0f, (char)n12, 1.0f, this.P, RenderUtil.E.e(l11, this.P, 1.0f), 0.0f, 0.0f, (short)n13, 0.0f, (int)ScreenManager.b("o", (int)31871, (long)(0x40A96728D3334CAEL ^ l10)), null);
                CallSite callSite2 = callSite;
                try {
                    ScreenManager uu2;
                    try {
                        uu2 = this;
                        if (callSite2 == null) break block4;
                        if (!uu2.D) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    uu2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            uu2.P = RenderUtil.E.e(l11, this.P, Math.clamp(1.0f - ((float)n10 - f10) / 39.0f, 0.0f, 1.0f));
        }
    }

    private final void Q(int n10, short s10, Matrix3x2fStack matrix3x2fStack, short s11, int n11) {
        block3: {
            int n12;
            float[] fArray;
            float f10;
            long l10;
            block2: {
                long l11;
                long l12 = l11 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ a;
                long l13 = l12 ^ 0x5B692DA79DAAL;
                int n13 = (int)(l13 >>> 32);
                int n14 = (int)(l13 << 32 >>> 48);
                int n15 = (int)(l13 << 48 >>> 48);
                l10 = l12 ^ 0x223D0E42414AL;
                f10 = this.T;
                fArray = new float[3];
                CallSite callSite = ReflectionInterop.a("A", (long)-3223275168739278539L, (long)l11);
                try {
                    Color.RGBtoHSB(this.P.getRed(), this.P.getGreen(), this.P.getBlue(), fArray);
                    ReflectionUtil02.M(matrix3x2fStack, f10 - 3.5f + (float)ScreenManager.b("o", (int)9414, (long)(0x2A054A254635D9F5L ^ l11)) * fArray[0], this.G + 52.0f, 7.0f, 7.0f, WatermarkWidget.5f, n13, 1.0f, 1.0f, (char)n14, 1.0f, new Color(Color.HSBtoRGB(fArray[0], 1.0f, 1.0f)), new Color(Color.HSBtoRGB(fArray[0], 1.0f, 1.0f)), 0.0f, 0.0f, (short)n15, 0.0f, (int)ScreenManager.b("o", (int)31871, (long)(0x40A952355DA60141L ^ l11)), null);
                    n12 = this.N;
                    if (callSite == null) break block2;
                    if (n12 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n12 = n11;
            }
            float f11 = Math.clamp(((float)n12 - f10) / 107.0f, 0.0f, 1.0f);
            this.P = RenderUtil.E.e(l10, new Color(Color.HSBtoRGB(f11, fArray[1], fArray[WatermarkWidget])), (float)this.P.getAlpha() / 255.0f);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void T(double mouseX, double mouseY, long a, int button) {
        block175: {
            block213: {
                block212: {
                    block214: {
                        block211: {
                            block209: {
                                block208: {
                                    block210: {
                                        block207: {
                                            block206: {
                                                block196: {
                                                    block203: {
                                                        block202: {
                                                            block204: {
                                                                block201: {
                                                                    block199: {
                                                                        block198: {
                                                                            block200: {
                                                                                block197: {
                                                                                    block186: {
                                                                                        block193: {
                                                                                            block192: {
                                                                                                block194: {
                                                                                                    block191: {
                                                                                                        block189: {
                                                                                                            block188: {
                                                                                                                block190: {
                                                                                                                    block187: {
                                                                                                                        block176: {
                                                                                                                            block183: {
                                                                                                                                block182: {
                                                                                                                                    block184: {
                                                                                                                                        block181: {
                                                                                                                                            block179: {
                                                                                                                                                block178: {
                                                                                                                                                    block180: {
                                                                                                                                                        block177: {
                                                                                                                                                            block165: {
                                                                                                                                                                block172: {
                                                                                                                                                                    block171: {
                                                                                                                                                                        block173: {
                                                                                                                                                                            block170: {
                                                                                                                                                                                block168: {
                                                                                                                                                                                    block167: {
                                                                                                                                                                                        block169: {
                                                                                                                                                                                            block166: {
                                                                                                                                                                                                block163: {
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
                                                                                                                                                                                                                                                    EnumHolder135 = a = ScreenManager.a ^ a;
                                                                                                                                                                                                                                                    var8_5 = EnumHolder135 ^ 88199421779555L;
                                                                                                                                                                                                                                                    var10_6 = EnumHolder135 ^ 12860779574131L;
                                                                                                                                                                                                                                                    var13_7 = this.T;
                                                                                                                                                                                                                                                    var12_14 = ReflectionInterop.a("A", (long)663128083495426882L, (long)a);
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                            cfr_temp_0 = mouseX - (double)(this.T + this.r);
                                                                                                                                                                                                                                                            Proxy = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                                            if (var12_14 == null) break block152;
                                                                                                                                                                                                                                                            if (Proxy > 0) break block153;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        catch (NumberFormatException ShaderManager) {
                                                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        cfr_tempFixall = (double)var13_7 - mouseX;
                                                                                                                                                                                                                                                        Proxy = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    catch (NumberFormatException Internal36) {
                                                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        if (var12_14 == null) break block154;
                                                                                                                                                                                                                                                        if (Proxy > 0) break block155;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    Proxy = (double)true;
                                                                                                                                                                                                                                                    break block154;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            Proxy = (double)false;
                                                                                                                                                                                                                                            break block154;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        Proxy = (double)false;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    if (Proxy == false) break block160;
                                                                                                                                                                                                                                    var13_7 = this.G;
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            cfr_temp_2 = mouseY - (double)(this.G + 8.0f);
                                                                                                                                                                                                                                            EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                            ReflectionUtil157 = var12_14;
                                                                                                                                                                                                                                            if (a >= 0L) {
                                                                                                                                                                                                                                                if (ReflectionUtil157 == null) break block156;
                                                                                                                                                                                                                                                if (EnumHolder137 > 0) break block157;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            ** GOTO lbl74
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        cfr_temp_3 = (double)var13_7 - mouseY;
                                                                                                                                                                                                                                        EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        ReflectionUtil157 = var12_14;
lbl74:
                                                                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                                                                        if (ReflectionUtil157 == null) break block158;
                                                                                                                                                                                                                                        if (EnumHolder137 > 0) break block159;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    EnumHolder137 = (double)true;
                                                                                                                                                                                                                                    break block158;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            EnumHolder137 = (double)false;
                                                                                                                                                                                                                            break block158;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        EnumHolder137 = (double)false;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            if (EnumHolder137 == false) break block160;
                                                                                                                                                                                                                            v12 = this;
                                                                                                                                                                                                                            v13 = this.X;
                                                                                                                                                                                                                            if (var12_14 == null) break block161;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v14) {
                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        if (v13) break block162;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v15) {
                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    v13 = true;
                                                                                                                                                                                                                    break block161;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v13 = false;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v12.X = v13;
                                                                                                                                                                                                            this.D = false;
                                                                                                                                                                                                            this.N = false;
                                                                                                                                                                                                            this.Y = false;
                                                                                                                                                                                                            return;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                v16 = this;
                                                                                                                                                                                                                if (var12_14 == null) break block163;
                                                                                                                                                                                                                if (v16.X) break block164;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v17) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            return;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v16 = this;
                                                                                                                                                                                                }
                                                                                                                                                                                                var13_8 = v16.B;
                                                                                                                                                                                                var14_15 = false;
                                                                                                                                                                                                block134: for (T var16_17 : var13_8) {
                                                                                                                                                                                                    var17_18 = (GuiUtil18)var16_17;
                                                                                                                                                                                                    var18_19 = false;
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        var17_18.g(var10_6, (int)mouseX, (int)mouseY);
                                                                                                                                                                                                        while (a >= 0L && var12_14 != null) {
                                                                                                                                                                                                            if (var12_14 != null) continue block134;
                                                                                                                                                                                                            if (a < 0L) continue;
                                                                                                                                                                                                            break block134;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        break;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    v20 = this.X;
                                                                                                                                                                                                    v21 = var12_14;
                                                                                                                                                                                                    if (a <= 0L) ** GOTO lbl281
                                                                                                                                                                                                    if (v21 == null) break block165;
                                                                                                                                                                                                    if (v20 != 0) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl271
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v22) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                var13_9 = this.T + 57.0f;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        cfr_temp_4 = mouseX - (double)(this.T + 68.0f);
                                                                                                                                                                                                        v23 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                                                                                                                                                        v24 = var12_14;
                                                                                                                                                                                                        if (a >= 0L) {
                                                                                                                                                                                                            if (v24 == null) break block166;
                                                                                                                                                                                                            if (v23 > 0) break block167;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        ** GOTO lbl195
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v25) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    cfr_temp_5 = (double)var13_9 - mouseX;
                                                                                                                                                                                                    v23 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v26) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    v24 = var12_14;
lbl195:
                                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                                    if (v24 == null) break block168;
                                                                                                                                                                                                    if (v23 > 0) break block169;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v27) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                v23 = (double)true;
                                                                                                                                                                                                break block168;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v28) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v23 = (double)false;
                                                                                                                                                                                        break block168;
                                                                                                                                                                                    }
                                                                                                                                                                                    v23 = (double)false;
                                                                                                                                                                                }
                                                                                                                                                                                if (v23 == false) ** GOTO lbl271
                                                                                                                                                                                var13_9 = this.G + 11.0f;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        cfr_temp_6 = mouseY - (double)(this.G + 50.0f);
                                                                                                                                                                                        v20 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                                                                                                                                                        v29 = var12_14;
                                                                                                                                                                                        if (a >= 0L) {
                                                                                                                                                                                            if (v29 == null) break block170;
                                                                                                                                                                                            if (v20 > 0) break block171;
                                                                                                                                                                                        }
                                                                                                                                                                                        ** GOTO lbl241
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v30) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                    cfr_temp_7 = (double)var13_9 - mouseY;
                                                                                                                                                                                    v20 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v31) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v29 = var12_14;
lbl241:
                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                    if (v29 == null) break block172;
                                                                                                                                                                                    if (v20 > 0) break block173;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v32) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                v20 = 1;
                                                                                                                                                                                break block172;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v33) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v20 = 0;
                                                                                                                                                                        break block172;
                                                                                                                                                                    }
                                                                                                                                                                    v20 = 0;
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    block174: {
                                                                                                                                                                        try {
                                                                                                                                                                            if (a < 0L) break block165;
                                                                                                                                                                            if (v20 == 0) break block174;
                                                                                                                                                                            this.D = true;
                                                                                                                                                                            if (var12_14 != null) break block175;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v34) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v20 = this.X;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v35) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                v21 = var12_14;
lbl281:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (a < 0L) ** GOTO lbl402
                                                                                                                                                                if (v21 == null) break block176;
                                                                                                                                                                if (v20 != 0) {
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl392
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v36) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            var13_10 = this.T;
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    cfr_temp_8 = mouseX - (double)(this.T + 108.0f);
                                                                                                                                                                    v37 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                                                                                                                                                                    v38 = var12_14;
                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                        if (v38 == null) break block177;
                                                                                                                                                                        if (v37 > 0) break block178;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl316
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v39) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                cfr_temp_9 = (double)var13_10 - mouseX;
                                                                                                                                                                v37 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 < 0.0 ? -1 : 1);
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v40) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v38 = var12_14;
lbl316:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (v38 == null) break block179;
                                                                                                                                                                if (v37 > 0) break block180;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v41) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            v37 = (double)true;
                                                                                                                                                            break block179;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v42) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v37 = (double)false;
                                                                                                                                                    break block179;
                                                                                                                                                }
                                                                                                                                                v37 = (double)false;
                                                                                                                                            }
                                                                                                                                            if (v37 == false) ** GOTO lbl392
                                                                                                                                            var13_10 = this.G + 53.0f;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    cfr_temp_10 = mouseY - (double)(this.G + 58.0f);
                                                                                                                                                    v20 = cfr_temp_10 == 0.0 ? 0 : (cfr_temp_10 < 0.0 ? -1 : 1);
                                                                                                                                                    v43 = var12_14;
                                                                                                                                                    if (a > 0L) {
                                                                                                                                                        if (v43 == null) break block181;
                                                                                                                                                        if (v20 > 0) break block182;
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl362
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v44) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                cfr_temp_11 = (double)var13_10 - mouseY;
                                                                                                                                                v20 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 < 0.0 ? -1 : 1);
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v45) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v43 = var12_14;
lbl362:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                if (v43 == null) break block183;
                                                                                                                                                if (v20 > 0) break block184;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v46) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            v20 = 1;
                                                                                                                                            break block183;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v47) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v20 = 0;
                                                                                                                                    break block183;
                                                                                                                                }
                                                                                                                                v20 = 0;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                block185: {
                                                                                                                                    try {
                                                                                                                                        if (a <= 0L) break block176;
                                                                                                                                        if (v20 == 0) break block185;
                                                                                                                                        this.N = true;
                                                                                                                                        if (var12_14 != null) break block175;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v48) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v20 = this.X;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v49) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            v21 = var12_14;
lbl402:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (a < 0L) ** GOTO lbl523
                                                                                                                            if (v21 == null) break block186;
                                                                                                                            if (v20 != 0) {
                                                                                                                            }
                                                                                                                            ** GOTO lbl513
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v50) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        var13_11 = this.T + this.r - 48.0f;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                cfr_temp_12 = mouseX - (double)(this.T + this.r - 8.0f);
                                                                                                                                v51 = cfr_temp_12 == 0.0 ? 0 : (cfr_temp_12 < 0.0 ? -1 : 1);
                                                                                                                                v52 = var12_14;
                                                                                                                                if (a >= 0L) {
                                                                                                                                    if (v52 == null) break block187;
                                                                                                                                    if (v51 > 0) break block188;
                                                                                                                                }
                                                                                                                                ** GOTO lbl437
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v53) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            cfr_temp_13 = (double)var13_11 - mouseX;
                                                                                                                            v51 = cfr_temp_13 == 0.0 ? 0 : (cfr_temp_13 < 0.0 ? -1 : 1);
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v54) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v52 = var12_14;
lbl437:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (v52 == null) break block189;
                                                                                                                            if (v51 > 0) break block190;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v55) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v51 = (double)true;
                                                                                                                        break block189;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v56) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                v51 = (double)false;
                                                                                                                break block189;
                                                                                                            }
                                                                                                            v51 = (double)false;
                                                                                                        }
                                                                                                        if (v51 == false) ** GOTO lbl513
                                                                                                        var13_11 = this.G + 11.0f;
                                                                                                        try {
                                                                                                            try {
                                                                                                                cfr_temp_14 = mouseY - (double)(this.G + 51.0f);
                                                                                                                v20 = cfr_temp_14 == 0.0 ? 0 : (cfr_temp_14 < 0.0 ? -1 : 1);
                                                                                                                v57 = var12_14;
                                                                                                                if (a > 0L) {
                                                                                                                    if (v57 == null) break block191;
                                                                                                                    if (v20 > 0) break block192;
                                                                                                                }
                                                                                                                ** GOTO lbl483
                                                                                                            }
                                                                                                            catch (NumberFormatException v58) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            cfr_temp_15 = (double)var13_11 - mouseY;
                                                                                                            v20 = cfr_temp_15 == 0.0 ? 0 : (cfr_temp_15 < 0.0 ? -1 : 1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v59) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v57 = var12_14;
lbl483:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (v57 == null) break block193;
                                                                                                            if (v20 > 0) break block194;
                                                                                                        }
                                                                                                        catch (NumberFormatException v60) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v20 = 1;
                                                                                                        break block193;
                                                                                                    }
                                                                                                    catch (NumberFormatException v61) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                v20 = 0;
                                                                                                break block193;
                                                                                            }
                                                                                            v20 = 0;
                                                                                        }
                                                                                        try {
                                                                                            block195: {
                                                                                                try {
                                                                                                    if (a < 0L) break block186;
                                                                                                    if (v20 == 0) break block195;
                                                                                                    this.Y = true;
                                                                                                    if (var12_14 != null) break block175;
                                                                                                }
                                                                                                catch (NumberFormatException v62) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            v20 = this.X;
                                                                                        }
                                                                                        catch (NumberFormatException v63) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        v21 = var12_14;
lbl523:
                                                                                        // WatermarkWidget sources

                                                                                        if (v21 == null) break block196;
                                                                                        if (v20 != 0) {
                                                                                        }
                                                                                        ** GOTO lbl633
                                                                                    }
                                                                                    catch (NumberFormatException v64) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var13_12 = this.T;
                                                                                    try {
                                                                                        try {
                                                                                            cfr_temp_16 = mouseX - (double)(this.T + 25.0f);
                                                                                            v65 = cfr_temp_16 == 0.0 ? 0 : (cfr_temp_16 < 0.0 ? -1 : 1);
                                                                                            v66 = var12_14;
                                                                                            if (a > 0L) {
                                                                                                if (v66 == null) break block197;
                                                                                                if (v65 > 0) break block198;
                                                                                            }
                                                                                            ** GOTO lbl557
                                                                                        }
                                                                                        catch (NumberFormatException v67) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        cfr_temp_17 = (double)var13_12 - mouseX;
                                                                                        v65 = cfr_temp_17 == 0.0 ? 0 : (cfr_temp_17 < 0.0 ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v68) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v66 = var12_14;
lbl557:
                                                                                        // WatermarkWidget sources

                                                                                        if (v66 == null) break block199;
                                                                                        if (v65 > 0) break block200;
                                                                                    }
                                                                                    catch (NumberFormatException v69) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v65 = (double)true;
                                                                                    break block199;
                                                                                }
                                                                                catch (NumberFormatException v70) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v65 = (double)false;
                                                                            break block199;
                                                                        }
                                                                        v65 = (double)false;
                                                                    }
                                                                    if (v65 == false) ** GOTO lbl633
                                                                    var13_12 = this.G + 24.0f;
                                                                    try {
                                                                        try {
                                                                            cfr_temp_18 = mouseY - (double)(this.G + 34.0f);
                                                                            v71 = cfr_temp_18 == 0.0 ? 0 : (cfr_temp_18 < 0.0 ? -1 : 1);
                                                                            v72 = var12_14;
                                                                            if (a > 0L) {
                                                                                if (v72 == null) break block201;
                                                                                if (v71 > 0) break block202;
                                                                            }
                                                                            ** GOTO lbl603
                                                                        }
                                                                        catch (NumberFormatException v73) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        cfr_temp_19 = (double)var13_12 - mouseY;
                                                                        v71 = cfr_temp_19 == 0.0 ? 0 : (cfr_temp_19 < 0.0 ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v74) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v72 = var12_14;
lbl603:
                                                                        // WatermarkWidget sources

                                                                        if (v72 == null) break block203;
                                                                        if (v71 > 0) break block204;
                                                                    }
                                                                    catch (NumberFormatException v75) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v71 = (double)true;
                                                                    break block203;
                                                                }
                                                                catch (NumberFormatException v76) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v71 = (double)false;
                                                            break block203;
                                                        }
                                                        v71 = (double)false;
                                                    }
                                                    try {
                                                        try {
                                                            block205: {
                                                                try {
                                                                    if (v71 == false) break block205;
                                                                    ColorPalette.I.o(this.P, var8_5);
                                                                    if (var12_14 != null) break block175;
                                                                }
                                                                catch (NumberFormatException v77) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v78 = this;
                                                            if (var12_14 == null) break block206;
                                                        }
                                                        catch (NumberFormatException v79) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v20 = v78.X;
                                                    }
                                                    catch (NumberFormatException v80) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                if (v20 == 0) break block175;
                                                v78 = this;
                                            }
                                            var13_13 = v78.T;
                                            try {
                                                try {
                                                    cfr_temp_20 = mouseX - (double)(this.T + 25.0f);
                                                    v81 = cfr_temp_20 == 0.0 ? 0 : (cfr_temp_20 < 0.0 ? -1 : 1);
                                                    v82 = var12_14;
                                                    if (a >= 0L) {
                                                        if (v82 == null) break block207;
                                                        if (v81 > 0) break block208;
                                                    }
                                                    ** GOTO lbl677
                                                }
                                                catch (NumberFormatException v83) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_21 = (double)var13_13 - mouseX;
                                                v81 = cfr_temp_21 == 0.0 ? 0 : (cfr_temp_21 < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v84) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v82 = var12_14;
lbl677:
                                                // WatermarkWidget sources

                                                if (v82 == null) break block209;
                                                if (v81 > 0) break block210;
                                            }
                                            catch (NumberFormatException v85) {
                                                throw new NumberFormatException();
                                            }
                                            v81 = (double)true;
                                            break block209;
                                        }
                                        catch (NumberFormatException v86) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v81 = (double)false;
                                    break block209;
                                }
                                v81 = (double)false;
                            }
                            if (v81 == false) break block175;
                            var13_13 = this.G + 38.0f;
                            try {
                                try {
                                    cfr_temp_22 = mouseY - (double)(this.G + 47.0f);
                                    v87 = cfr_temp_22 == 0.0 ? 0 : (cfr_temp_22 < 0.0 ? -1 : 1);
                                    v88 = var12_14;
                                    if (a >= 0L) {
                                        if (v88 == null) break block211;
                                        if (v87 > 0) break block212;
                                    }
                                    ** GOTO lbl723
                                }
                                catch (NumberFormatException v89) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_23 = (double)var13_13 - mouseY;
                                v87 = cfr_temp_23 == 0.0 ? 0 : (cfr_temp_23 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException v90) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v88 = var12_14;
lbl723:
                                // WatermarkWidget sources

                                if (v88 == null) break block213;
                                if (v87 > 0) break block214;
                            }
                            catch (NumberFormatException v91) {
                                throw new NumberFormatException();
                            }
                            v87 = (double)true;
                            break block213;
                        }
                        catch (NumberFormatException v92) {
                            throw new NumberFormatException();
                        }
                    }
                    v87 = (double)false;
                    break block213;
                }
                v87 = (double)false;
            }
            try {
                if (v87 != false) {
                    this.P = ColorPalette.I.i();
                }
            }
            catch (NumberFormatException v93) {
                throw new NumberFormatException();
            }
        }
    }

    public final void P() {
        this.Y = false;
        this.N = false;
        this.D = false;
    }

    public final void P(int key, long a10) {
        block10: {
            ScreenManager uu2;
            CallSite callSite;
            long l10;
            block9: {
                l10 = (a10 = a ^ a10) ^ 0x43FDD19BD2CAL;
                callSite = ReflectionInterop.a("A", (long)-416107760335951800L, (long)a10);
                try {
                    try {
                        uu2 = this;
                        if (callSite == null) break block9;
                        if (!uu2.X) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    uu2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Iterable iterable = uu2.B;
            boolean bl2 = false;
            block6: for (Object t10 : iterable) {
                GuiUtil18 hk2 = (GuiUtil18)t10;
                boolean bl3 = false;
                try {
                    hk2.G(l10, key);
                    do {
                        CallSite callSite2 = callSite;
                        if (a10 > 0L) {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block6;
                    } while (a10 < 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    public final void q(char c10, short a10, int a11, char a12) {
        block10: {
            ScreenManager uu2;
            CallSite callSite;
            long l10;
            block9: {
                long l11 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                l10 = l11 ^ 0x1469698CCF0AL;
                callSite = ReflectionInterop.a("A", (long)7344472128484734877L, (long)l11);
                try {
                    try {
                        uu2 = this;
                        if (callSite == null) break block9;
                        if (!uu2.X) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    uu2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Iterable iterable = uu2.B;
            boolean bl2 = false;
            block6: for (Object t10 : iterable) {
                GuiUtil18 hk2 = (GuiUtil18)t10;
                boolean bl3 = false;
                try {
                    hk2.A(c10, l10);
                    do {
                        CallSite callSite2 = callSite;
                        if (a12 > '\u0000') {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block6;
                    } while (a11 <= 0);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    public final void O(double mouseX, double mouseY, short a10, short a11, int a12, double verticalAmount) {
        block10: {
            ScreenManager uu2;
            CallSite callSite;
            long l10;
            block9: {
                long l11 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
                l10 = l11 ^ 0x669E3C6704AAL;
                callSite = ReflectionInterop.a("A", (long)-2240591427147959658L, (long)l11);
                try {
                    try {
                        uu2 = this;
                        if (callSite == null) break block9;
                        if (!uu2.X) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    uu2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Iterable iterable = uu2.B;
            boolean bl2 = false;
            block6: for (Object t10 : iterable) {
                GuiUtil18 hk2 = (GuiUtil18)t10;
                boolean bl3 = false;
                try {
                    hk2.Y(mouseX, l10, mouseY, verticalAmount);
                    do {
                        CallSite callSite2 = callSite;
                        if (a11 > 0) {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block6;
                    } while (a11 < 0);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final void h(long var1Fixall, ThemeConfig var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 24[SWITCH]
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
                                ScreenManager.a = KeyCombiner.a(5859586359609830339L, 984841467731825278L, MethodHandles.lookup().lookupClass()).a(169962003566858L);
                                ScreenManager.e = new HashMap<K, V>(13);
                                var22 = ScreenManager.a ^ 54180876854737L;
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
                                var31_3 = new String[26];
                                var29_4 = 0;
                                var28_5 = "9\u001a\u009c\u0010\u00f2\u0000\u00fc5\u00cdXK\u00de\u00a3\u00cd\u000b\u00aa\u001baK\u00e8\u0088\u00edH\u0083\u00ee(\u008a\u0016\u0087O\u0017\u009d(\"&\u00b2v\u00e1wF~5\u001e\u00e9\u00a0\f\u00f79oI\u00baNf\u00d7\u001bO/\u00c6A\u007f\u00ce\u00fc~\u00a6jA&$\u00bd+(&\u00f7\u0018\u0011\u0004\u00e5$\u0000H\u00a7\u0099\u00d0\u00e1I1\bH1\u00f9\u00cb\u00ab\u00a3\u0092\u00b7\u0091W6 Yx\u00d3\u00e9\u00cc\u0094M\u00ad\u00a5~\u00d1\u00d5\u007f\u00e5\u00a3\u00b1\u00e3\u00fa\u00cb\u00d68\u00fcrNe\u00e6\u00be#\u00ae\u00a5o\u0011 \u00d5\u008bq\u0003\u0096\t\u00e5\u00ae\u00c3e\u00d5X\u00a5k\u0082>\u00d2\u00c4\u00cb\u00f5\u00f7\u0095%\u0019\u00c6\u00c70\u00f7V\u0002\u00a3\u0000 L\u0088\u00dc:\u0098T3\u001bjj)\"Ake\u00b7\"\u0094|\u00eb~*\u0094u\u009a\u00ed5\u008b\u0012v\u00f8\u0083\u0010S\u009b\u0099\u00a4\u00dbRU\u00a0\u00d5jF\u0004\u00b1\u00ae\u0093\u00d6\u0010\u00fb\u00a3@\u00c9\u00e9\u0002\u0088\u00a9\u0082\u0095\u00dd\u00e55o.\u00ec\u0018w\u00c90b\u0005Z]q=!\u0010\u0086\u00e3\u0005\u007f;\u0014\t*_\u00edV\nA0\u00c7\u00b5\u00a9\u00d0\u00bc\u0095I\u00ed\u0017\u00dfw\u00fep\u001c\u00df\u0010\u00c5\u00f6|\rf\u00e0\u00eb\u00f9vkb\u00f2t/\u00fb\u008f#\u00b4Z\u00dc\u00d7\u00d8F\u00db\u0004\u00ca\u000f\u009bA\u00fbm'\u0010\u008b\u00bf\u00ea\u00fb\u00af\u00a7\u00d8\u0090Zy\r\u00e1\u00a3Z\u00f3\u00d8 \u00f0.\u00be\u00d2\u00d0\u009f\u00f3;?{\u00b4'\u00c7=\u0095\u00860\u00ce\u00c2\u00dd\u00a0\u0085\ri\u00d1\u00d8Dk{\u0005\u008a\u00c9\u0010/&\u00b9x\b\u00bf\u008f\u00c7_$\u0098\u0096xU,\u00be\u0010\u00bf\u00f5\u001b\u001cY\u00ea\u00eb_\u00af\u0080U\u00ea\u0014~\u008b\u00f2\u0010j0O\u00841vH\u00c8\u001a\u00e5Z\u00b3?\u00f7\u0013\u0091\u0010\u00f2\u009a\u00e5[V\u0083[X(\u00e2\u00c4\u0081\u0089\u0011D \u0010(\u00f4K\u0007\u00c0\u0080\u008b&\u008fk\u00ca\u00f7'\u00e4+C\u0010\u00df\u008fBW\u00eb\u00af\u0014\u00de,\u00f0\u0092vZ\u009a?\u00ba\u0010\u00acq\u00f3b)\u00fer\u009fT\u000b\u00e4\u00b4N\u00d7\r\u00fb\u0010\u00ddKh\u0005le\u00e2\u00a4\u0095\r\OBFSTR\u00fb\u00d1\u0010\r\u00107\u00e4\u00a9\u00d2\u00a6\u00a6\u0098\AntiResourcePack\u00d9\u00d9\u001e\u00f0Q\u0090\n\u0010\u00ae@^x\u00d8\u00e2\u0006x\u0086\u0005n\u0006\u00b3Z_\u00f9\u0010#\u0017\u0018\u000b+T\u0085C\u0081\u0083\u00cadX\u0005\u00e5o\u00101\u0091,\u001d?j\u0089}o\u00e0\"\u00fe\u008cP\OBFSTR";
                                var30_6 = "9\u001a\u009c\u0010\u00f2\u0000\u00fc5\u00cdXK\u00de\u00a3\u00cd\u000b\u00aa\u001baK\u00e8\u0088\u00edH\u0083\u00ee(\u008a\u0016\u0087O\u0017\u009d(\"&\u00b2v\u00e1wF~5\u001e\u00e9\u00a0\f\u00f79oI\u00baNf\u00d7\u001bO/\u00c6A\u007f\u00ce\u00fc~\u00a6jA&$\u00bd+(&\u00f7\u0018\u0011\u0004\u00e5$\u0000H\u00a7\u0099\u00d0\u00e1I1\bH1\u00f9\u00cb\u00ab\u00a3\u0092\u00b7\u0091W6 Yx\u00d3\u00e9\u00cc\u0094M\u00ad\u00a5~\u00d1\u00d5\u007f\u00e5\u00a3\u00b1\u00e3\u00fa\u00cb\u00d68\u00fcrNe\u00e6\u00be#\u00ae\u00a5o\u0011 \u00d5\u008bq\u0003\u0096\t\u00e5\u00ae\u00c3e\u00d5X\u00a5k\u0082>\u00d2\u00c4\u00cb\u00f5\u00f7\u0095%\u0019\u00c6\u00c70\u00f7V\u0002\u00a3\u0000 L\u0088\u00dc:\u0098T3\u001bjj)\"Ake\u00b7\"\u0094|\u00eb~*\u0094u\u009a\u00ed5\u008b\u0012v\u00f8\u0083\u0010S\u009b\u0099\u00a4\u00dbRU\u00a0\u00d5jF\u0004\u00b1\u00ae\u0093\u00d6\u0010\u00fb\u00a3@\u00c9\u00e9\u0002\u0088\u00a9\u0082\u0095\u00dd\u00e55o.\u00ec\u0018w\u00c90b\u0005Z]q=!\u0010\u0086\u00e3\u0005\u007f;\u0014\t*_\u00edV\nA0\u00c7\u00b5\u00a9\u00d0\u00bc\u0095I\u00ed\u0017\u00dfw\u00fep\u001c\u00df\u0010\u00c5\u00f6|\rf\u00e0\u00eb\u00f9vkb\u00f2t/\u00fb\u008f#\u00b4Z\u00dc\u00d7\u00d8F\u00db\u0004\u00ca\u000f\u009bA\u00fbm'\u0010\u008b\u00bf\u00ea\u00fb\u00af\u00a7\u00d8\u0090Zy\r\u00e1\u00a3Z\u00f3\u00d8 \u00f0.\u00be\u00d2\u00d0\u009f\u00f3;?{\u00b4'\u00c7=\u0095\u00860\u00ce\u00c2\u00dd\u00a0\u0085\ri\u00d1\u00d8Dk{\u0005\u008a\u00c9\u0010/&\u00b9x\b\u00bf\u008f\u00c7_$\u0098\u0096xU,\u00be\u0010\u00bf\u00f5\u001b\u001cY\u00ea\u00eb_\u00af\u0080U\u00ea\u0014~\u008b\u00f2\u0010j0O\u00841vH\u00c8\u001a\u00e5Z\u00b3?\u00f7\u0013\u0091\u0010\u00f2\u009a\u00e5[V\u0083[X(\u00e2\u00c4\u0081\u0089\u0011D \u0010(\u00f4K\u0007\u00c0\u0080\u008b&\u008fk\u00ca\u00f7'\u00e4+C\u0010\u00df\u008fBW\u00eb\u00af\u0014\u00de,\u00f0\u0092vZ\u009a?\u00ba\u0010\u00acq\u00f3b)\u00fer\u009fT\u000b\u00e4\u00b4N\u00d7\r\u00fb\u0010\u00ddKh\u0005le\u00e2\u00a4\u0095\r\OBFSTR\u00fb\u00d1\u0010\r\u00107\u00e4\u00a9\u00d2\u00a6\u00a6\u0098\AntiResourcePack\u00d9\u00d9\u001e\u00f0Q\u0090\n\u0010\u00ae@^x\u00d8\u00e2\u0006x\u0086\u0005n\u0006\u00b3Z_\u00f9\u0010#\u0017\u0018\u000b+T\u0085C\u0081\u0083\u00cadX\u0005\u00e5o\u00101\u0091,\u001d?j\u0089}o\u00e0\"\u00fe\u008cP\OBFSTR".length();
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
                                    var31_3[var29_4++] = ScreenManager.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "K\u00a8\u0086f\u0099\u00c9zW_\u0011\u00fd\u00b3\u0083{G~\u00d9o\u00faD@j%\u0088$\u0011\u00d5\u000f\u0097\u0090\u00a5\u00e1 \u00a8$\u008b\u0004)\u00beD2dd\"\u00a8\u00b4K\u00f2.,1\u00c9CSN\u00fe\u007f\u0093\u0099B\u000f\u00e8y\u0085\u00f0";
                                    var30_6 = "K\u00a8\u0086f\u0099\u00c9zW_\u0011\u00fd\u00b3\u0083{G~\u00d9o\u00faD@j%\u0088$\u0011\u00d5\u000f\u0097\u0090\u00a5\u00e1 \u00a8$\u008b\u0004)\u00beD2dd\"\u00a8\u00b4K\u00f2.,1\u00c9CSN\u00fe\u007f\u0093\u0099B\u000f\u00e8y\u0085\u00f0".length();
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
                                    var31_3[var29_4++] = ScreenManager.a(var32_9).intern();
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
                        ScreenManager.c = var31_3;
                        ScreenManager.d = new String[26];
                        ScreenManager.j = new HashMap<K, V>(13);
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
                        var17_12 = new long[10];
                        var14_13 = 0;
                        var15_14 = "\u00c4\u00c8l\u0087\u00d3%RU\u0015m\u000b\u000b\u00e5\u00b9q\u00dd\u0015\u00ae\u00edJ\u00d3P\u001b\u0018\u00c2dx\u0004\u00b0O\u001a\u001co\u00dc\u00b2\u00ac\u00f8\u00ea\u00d8\u0007\u00ee\u0088DV\u00d5\u0092\u00ec\u0013|\u00cb\u00f7m\u00122\u00f9\u001d\u009a/c\u00bc\u00e6\u0016*\u00b7";
                        var16_15 = "\u00c4\u00c8l\u0087\u00d3%RU\u0015m\u000b\u000b\u00e5\u00b9q\u00dd\u0015\u00ae\u00edJ\u00d3P\u001b\u0018\u00c2dx\u0004\u00b0O\u001a\u001co\u00dc\u00b2\u00ac\u00f8\u00ea\u00d8\u0007\u00ee\u0088DV\u00d5\u0092\u00ec\u0013|\u00cb\u00f7m\u00122\u00f9\u001d\u009a/c\u00bc\u00e6\u0016*\u00b7".length();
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
                            var15_14 = "\u00b0\u0089a\u00c3\u00cb\u00ff\u0091\u008f\u00f2\u00fc\u0011L2\u0012\u0096\u0018";
                            var16_15 = "\u00b0\u0089a\u00c3\u00cb\u00ff\u0091\u008f\u00f2\u00fc\u0011L2\u0012\u0096\u0018".length();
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
                ScreenManager.g = var17_12;
                ScreenManager.h = new Integer[10];
                ScreenManager.m = new HashMap<K, V>(13);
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
                var4_24 = "/Z\u0007\u009b-o\u00bc\u0095\u00baF!\u0081\u00e2\u00ce0\u00a4";
                var5_25 = "/Z\u0007\u009b-o\u00bc\u0095\u00baF!\u0081\u00e2\u00ce0\u00a4".length();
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
        ScreenManager.k = var6_22;
        ScreenManager.l = new Long[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1E8E;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ScreenManager", exception);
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
            ScreenManager.d[n11] = ScreenManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ScreenManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ScreenManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2FE9;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/ScreenManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ScreenManager.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ScreenManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ScreenManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x85E;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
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
                throw new RuntimeException("su/catlean/ScreenManager", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ScreenManager.l[n11] = l13;
        }
        return l[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = ScreenManager.c(n10, l10);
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
            throw new RuntimeException("su/catlean/ScreenManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ScreenManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ScreenManager.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

