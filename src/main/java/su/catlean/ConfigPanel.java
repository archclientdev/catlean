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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil22;
import su.catlean.FileUtil;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.FjNNFc;
import su.catlean.ServiceConfig;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil89;
import su.catlean.LambdaFn19;
import su.catlean.GuiUtil22;
import su.catlean.ReflectionInterop;
import su.catlean.WidgetConfig;
import su.catlean.GuiPanel;
import su.catlean.Easing;
import su.catlean.EnumHolder144;
import su.catlean.ColorPalette;

public final class ConfigPanel
extends GuiPanel {
    @NotNull
    public static final ConfigPanel P;
    @NotNull
    private static final List h;
    private static float U;
    @NotNull
    private static FjNNFc u;
    @Nullable
    private static ReflectionUtil89 d;
    @NotNull
    private static final ReflectionUtil84 D;
    @Nullable
    private static GuiUtil22 z;
    @NotNull
    private static final Icon G;
    @NotNull
    private static final Icon b;
    @NotNull
    private static final ClickGuiState v;
    private static final long a;
    private static final String[] g;
    private static final String[] i;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] q;
    private static final Map s;

    private ConfigPanel(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ a;
        long l12 = l11 ^ 0x7E4EB82ADE0EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long cfr_ignored_0 = 0x3600D31F00E2426BL ^ l11;
        long cfr_ignoredFixall = 0x2017AC52FF4A9764L ^ l11;
        super("config-panel", (short)n10, n11, n12, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
    }

    @Nullable
    public final GuiUtil22 o() {
        return z;
    }

    public final void T(@Nullable GuiUtil22 q92) {
        z = q92;
    }

    @Override
    public void y(long l10) {
        Object object;
        Iterator iterator2;
        long l11;
        block3: {
            long l12 = l10;
            long l13 = l12 ^ 0x5C16EA15A870L;
            long l14 = l12 ^ 0xD07DB2EA67DL;
            l11 = l12 ^ 0x52A233770061L;
            h.clear();
            iterator2 = FileUtil.S.H().T(l13).iterator();
            while (iterator2.hasNext()) {
                object = (ServiceConfig)iterator2.next();
                h.add(new ReflectionUtil89(((ServiceConfig)object).b(), 0.0f, 0.0f, FjNNFc.MODULES, (int)ConfigPanel.d("n", (int)5732, (long)(0xC94E5391C44D73BL ^ l10)), l11, null));
                if (l10 > 0L) {
                    if (l10 > 0L) continue;
                }
                break block3;
            }
            iterator2 = FileUtil.S.A().h(l14).iterator();
        }
        while (iterator2.hasNext()) {
            object = (WidgetConfig)iterator2.next();
            h.add(new ReflectionUtil89(((WidgetConfig)object).X(), 0.0f, 0.0f, FjNNFc.WIDGETS, (int)ConfigPanel.d("n", (int)5732, (long)(0xC94E5391C44D73BL ^ l10)), l11, null));
            if (l10 >= 0L) continue;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void X(@NotNull DrawContext context, int mouseX, long a, int mouseY) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [15[TRYBLOCK]], but top level block is 25[SWITCH]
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

    private final void U(long l10, DrawContext drawContext) {
        Object object;
        float f10;
        float f11;
        CallSite callSite;
        DrawContext drawContext2;
        LambdaFn10 fc2;
        Object object2;
        long l11;
        block9: {
            block10: {
                Color color;
                CallSite callSite2;
                float f12;
                float f13;
                long l12;
                long l13;
                block8: {
                    block7: {
                        long l14 = l10 = a ^ l10;
                        long l15 = l14 ^ 0x2814E806901BL;
                        int n10 = (int)(l15 >>> 32);
                        int n11 = (int)(l15 << 32 >>> 48);
                        int n12 = (int)(l15 << 48 >>> 48);
                        l13 = l14 ^ 0x5140CBE34CFBL;
                        l11 = l14 ^ 0x71124A15E9F6L;
                        l12 = l14 ^ 0x66623B165AB8L;
                        long l16 = l14 ^ 0x1474BDBE97F8L;
                        int n13 = (int)(l16 >>> 48);
                        int n14 = (int)(l16 << 16 >>> 32);
                        int n15 = (int)(l16 << 48 >>> 48);
                        boolean bl2 = false;
                        f13 = 16.0f;
                        f12 = 3.5f;
                        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)ConfigPanel.b("n", (int)3524, (long)(0x66041563FD554B9AL ^ l10))));
                        float f14 = this.h() + f12;
                        float f15 = this.R() + f13;
                        float f16 = this.K() - 7.0f;
                        char c10 = (char)n11;
                        Color color2 = ColorPalette.I.r().darker();
                        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)ConfigPanel.b("n", (int)7653, (long)(0x4022A75BC364DBB5L ^ l10))));
                        ReflectionUtil02.M(matrix3x2fStack, f14, f15, f16, 13.0f, WatermarkWidget.0f, n10, 0.0f, 0.0f, c10, 1.0f, color2, ColorPalette.I.E(), 0.0f, 0.0f, (short)n12, 0.0f, (int)ConfigPanel.d("n", (int)13077, (long)(0x20E3A4A13B6DDC37L ^ l10)), null);
                        CallSite callSite3 = ReflectionInterop.a("A", (long)-2335179861021710035L, (long)l10);
                        Matrix3x2fStack matrix3x2fStack2 = drawContext.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)ConfigPanel.b("n", (int)3524, (long)(0x66041563FD554B9AL ^ l10))));
                        object2 = new Color[]{new Color((int)ConfigPanel.d("n", (int)28973, (long)(0x2A47DD6B5C639E09L ^ l10)), true)};
                        RenderUtil.E.r(matrix3x2fStack2, (short)n13, this.h() + (this.K() - 7.0f) * 0.5f + f12, this.R() + WatermarkWidget.0f + f13, n14, 0.5f, n15, 9.0f, (Color[])object2);
                        callSite2 = callSite3;
                        try {
                            fc2 = ReflectionUtil61.D(l12);
                            drawContext2 = drawContext;
                            callSite = ConfigPanel.b("n", (int)31121, (long)(0xD7C7CD791F1BFCAL ^ l10));
                            f11 = this.h() + (this.K() - 7.0f) * 0.25f + f12;
                            f10 = this.R() + 5.0f + f13;
                            if (u == FjNNFc.MODULES) break block7;
                            Color color3 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)ConfigPanel.b("n", (int)9858, (long)(0x4C7A0B9F843FE0DFL ^ l10))));
                            color = RenderUtil.E.e(l13, color3, 0.5f);
                            break block8;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    color = Color.WHITE;
                }
                object2 = color;
                try {
                    try {
                        Intrinsics.checkNotNull(object2);
                        if (l10 >= 0L) {
                            object = object2;
                            if (callSite2 == null) break block9;
                            fc2.R(drawContext2, (String)((Object)callSite), f11, f10, l11, (Color)object);
                            fc2 = ReflectionUtil61.D(l12);
                            drawContext2 = drawContext;
                            callSite = ConfigPanel.b("n", (int)21558, (long)(0x1EEE3C7C351E1264L ^ l10));
                            f11 = this.h() + (this.K() - 7.0f) * 0.75f + f12;
                            f10 = this.R() + 5.0f + f13;
                        }
                        if (u == FjNNFc.WIDGETS) break block10;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Color color4 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color4, (String)((Object)ConfigPanel.b("n", (int)29823, (long)(0x729D97489735322BL ^ l10))));
                    object = RenderUtil.E.e(l13, color4, 0.5f);
                    break block9;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            object = Color.WHITE;
        }
        object2 = object;
        Intrinsics.checkNotNull(object2);
        fc2.R(drawContext2, (String)((Object)callSite), f11, f10, l11, (Color)object2);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void T(float mX, float mY, int button, long a) {
        block112: {
            block110: {
                block109: {
                    block111: {
                        block108: {
                            block106: {
                                block105: {
                                    block107: {
                                        block104: {
                                            block102: {
                                                block101: {
                                                    block103: {
                                                        block100: {
                                                            block96: {
                                                                block99: {
                                                                    block97: {
                                                                        block86: {
                                                                            block84: {
                                                                                block95: {
                                                                                    block93: {
                                                                                        block92: {
                                                                                            block94: {
                                                                                                block91: {
                                                                                                    block89: {
                                                                                                        block88: {
                                                                                                            block90: {
                                                                                                                block87: {
                                                                                                                    block85: {
                                                                                                                        block82: {
                                                                                                                            block81: {
                                                                                                                                block83: {
                                                                                                                                    EnumHolder135 = a;
                                                                                                                                    var6_5 = EnumHolder135 ^ 39988949651389L;
                                                                                                                                    var8_6 = EnumHolder135 ^ 42284725340169L;
                                                                                                                                    Proxy = EnumHolder135 ^ 66301529639515L;
                                                                                                                                    var10_7 = (int)(Proxy >>> 48);
                                                                                                                                    var11_8 = (int)(Proxy << 16 >>> 32);
                                                                                                                                    var12_9 = (int)(Proxy << 48 >>> 48);
                                                                                                                                    var13_10 = EnumHolder135 ^ 110122753049191L;
                                                                                                                                    var15_11 = EnumHolder135 ^ 24282717103211L;
                                                                                                                                    var17_12 = EnumHolder135 ^ 0L;
                                                                                                                                    var19_13 = EnumHolder135 ^ 99986912715143L;
                                                                                                                                    var21_14 = EnumHolder135 ^ 65934358180361L;
                                                                                                                                    ShaderManager = ReflectionInterop.a("A", (long)-4244432976754461790L, (long)a);
                                                                                                                                    super.T(mX, mY, button, var17_12);
                                                                                                                                    var23_15 = ShaderManager;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    if (var23_15 == null || (Internal36 = this.D()) == null) break block81;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                }
                                                                                                                                                EnumHolder136 = Internal36.H(var8_6, mX, mY, button);
                                                                                                                                                if (var23_15 == null) break block82;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                            if (!EnumHolder136) break block83;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                        EnumHolder136 = true;
                                                                                                                                        break block82;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                EnumHolder136 = false;
                                                                                                                                break block82;
                                                                                                                            }
                                                                                                                            EnumHolder136 = false;
                                                                                                                        }
                                                                                                                        if (EnumHolder136) {
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (a >= 0L) {
                                                                                                                                ItemUtil10 = ConfigPanel.z;
                                                                                                                                if (ItemUtil10 != null) {
                                                                                                                                    ItemUtil10.E(mX, mY, var6_5, button);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v10) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (a >= 0L && button != 1) break block84;
                                                                                                                                if (ConfigPanel.d == null) break block85;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v11) {
                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                            }
                                                                                                                            v12 = ConfigPanel.d;
                                                                                                                            Intrinsics.checkNotNull(v12);
                                                                                                                            v13 = v12.z();
                                                                                                                            v14 = ConfigPanel.d;
                                                                                                                            Intrinsics.checkNotNull(v14);
                                                                                                                            v15 = new GuiUtil22(EnumHolder144.Config, mX, mY, v13, v14.S(), var15_11);
                                                                                                                            break block86;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v16) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var24_16 = this.h();
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            cfr_temp_0 = mX - (this.h() + this.K());
                                                                                                                            v17 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                            v18 = var23_15;
                                                                                                                            if (a > 0L) {
                                                                                                                                if (v18 == null) break block87;
                                                                                                                                if (v17 > 0) break block88;
                                                                                                                            }
                                                                                                                            ** GOTO lbl111
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v19) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        v17 = var24_16 == mX ? 0 : (var24_16 < mX ? -1 : 1);
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v20) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v18 = var23_15;
lbl111:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v18 == null) break block89;
                                                                                                                        if (v17 > 0) break block90;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v21) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    v17 = (float)true;
                                                                                                                    break block89;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v22) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                            }
                                                                                                            v17 = (float)false;
                                                                                                            break block89;
                                                                                                        }
                                                                                                        v17 = (float)false;
                                                                                                    }
                                                                                                    if (v17 == false) break block95;
                                                                                                    var24_16 = this.R();
                                                                                                    try {
                                                                                                        try {
                                                                                                            cfr_tempFixall = mY - (this.R() + this.t());
                                                                                                            v23 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                                            v24 = var23_15;
                                                                                                            if (a >= 0L) {
                                                                                                                if (v24 == null) break block91;
                                                                                                                if (v23 > 0) break block92;
                                                                                                            }
                                                                                                            ** GOTO lbl156
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v25) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                        v23 = var24_16 == mY ? 0 : (var24_16 < mY ? -1 : 1);
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v26) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        v24 = var23_15;
lbl156:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (v24 == null) break block93;
                                                                                                        if (v23 > 0) break block94;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v27) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    v23 = (float)true;
                                                                                                    break block93;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v28) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                            }
                                                                                            v23 = (float)false;
                                                                                            break block93;
                                                                                        }
                                                                                        v23 = (float)false;
                                                                                    }
                                                                                    try {
                                                                                        if (v23 == false) break block95;
                                                                                        v15 = new GuiUtil22(EnumHolder144.Window, mX, mY, var13_10, null, ConfigPanel.u, (int)ConfigPanel.d("n", (int)4279, (long)(4814992657158432016L ^ a)), null);
                                                                                        break block86;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v29) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                }
                                                                                v15 = null;
                                                                                break block86;
                                                                            }
                                                                            v15 = null;
                                                                        }
                                                                        try {
                                                                            block98: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                ConfigPanel.z = v15;
                                                                                                if (button != 0 || ConfigPanel.d == null) break block96;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v30) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            v31 = ConfigPanel.D;
                                                                                            if (var23_15 == null) break block97;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v32) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        if (a <= 0L) break block97;
                                                                                        if (v31.C((int)ConfigPanel.d("n", (int)19518, (long)(6734012898545318302L ^ a)), var21_14)) break block98;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v33) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    v34 = ConfigPanel.d;
                                                                                    Intrinsics.checkNotNull(v34);
                                                                                    v35 = ConfigPanel.d;
                                                                                    Intrinsics.checkNotNull(v35);
                                                                                    LambdaFn19.j((char)var10_7, var11_8, var12_9, v34.z(), v35.S());
                                                                                    ReflectionUtil22.x.V().S(var19_13);
                                                                                    if (var23_15 != null) break block99;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v36) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            v31 = ConfigPanel.D;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v37) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                    }
                                                                    v31.a();
                                                                }
                                                                return;
                                                            }
                                                            var24_16 = this.R() + (float)ConfigPanel.d("n", (int)32390, (long)(5528669376532286264L ^ a));
                                                            try {
                                                                try {
                                                                    cfr_temp_2 = mY - (this.R() + (float)ConfigPanel.d("n", (int)25731, (long)(6686096528489845034L ^ a)));
                                                                    v38 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                    v39 = var23_15;
                                                                    if (a > 0L) {
                                                                        if (v39 == null) break block100;
                                                                        if (v38 > 0) break block101;
                                                                    }
                                                                    ** GOTO lbl264
                                                                }
                                                                catch (NoWhenBranchMatchedException v40) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                v38 = var24_16 == mY ? 0 : (var24_16 < mY ? -1 : 1);
                                                            }
                                                            catch (NoWhenBranchMatchedException v41) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                v39 = var23_15;
lbl264:
                                                                // WatermarkWidget sources

                                                                if (v39 == null) break block102;
                                                                if (v38 > 0) break block103;
                                                            }
                                                            catch (NoWhenBranchMatchedException v42) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            v38 = (float)true;
                                                            break block102;
                                                        }
                                                        catch (NoWhenBranchMatchedException v43) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    v38 = (float)false;
                                                    break block102;
                                                }
                                                v38 = (float)false;
                                            }
                                            if (v38 == false) break block112;
                                            var24_16 = this.h() + 3.5f;
                                            try {
                                                try {
                                                    cfr_temp_3 = mX - (this.h() + 3.5f + (this.K() - 7.0f) * 0.5f);
                                                    v44 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                    v45 = var23_15;
                                                    if (a >= 0L) {
                                                        if (v45 == null) break block104;
                                                        if (v44 > 0) break block105;
                                                    }
                                                    ** GOTO lbl309
                                                }
                                                catch (NoWhenBranchMatchedException v46) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v44 = var24_16 == mX ? 0 : (var24_16 < mX ? -1 : 1);
                                            }
                                            catch (NoWhenBranchMatchedException v47) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            try {
                                                v45 = var23_15;
lbl309:
                                                // WatermarkWidget sources

                                                if (v45 == null) break block106;
                                                if (v44 > 0) break block107;
                                            }
                                            catch (NoWhenBranchMatchedException v48) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v44 = (float)true;
                                            break block106;
                                        }
                                        catch (NoWhenBranchMatchedException v49) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    v44 = (float)false;
                                    break block106;
                                }
                                v44 = (float)false;
                            }
                            try {
                                if (a >= 0L) {
                                    if (v44 != false) {
                                        ConfigPanel.u = FjNNFc.MODULES;
                                    }
                                }
                                ** GOTO lbl343
                            }
                            catch (NoWhenBranchMatchedException v50) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var24_16 = this.h() + 3.5f + (this.K() - 7.0f) * 0.5f;
                            try {
                                try {
                                    cfr_temp_4 = mX - (this.h() + 3.5f + (this.K() - 7.0f));
                                    v44 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
lbl343:
                                    // WatermarkWidget sources

                                    v51 = var23_15;
                                    if (a >= 0L) {
                                        if (v51 == null) break block108;
                                        if (v44 > 0) break block109;
                                    }
                                    ** GOTO lbl363
                                }
                                catch (NoWhenBranchMatchedException v52) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                v44 = var24_16 == mX ? 0 : (var24_16 < mX ? -1 : 1);
                            }
                            catch (NoWhenBranchMatchedException v53) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            try {
                                v51 = var23_15;
lbl363:
                                // WatermarkWidget sources

                                if (v51 == null) break block110;
                                if (v44 > 0) break block111;
                            }
                            catch (NoWhenBranchMatchedException v54) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v44 = (float)true;
                            break block110;
                        }
                        catch (NoWhenBranchMatchedException v55) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    v44 = (float)false;
                    break block110;
                }
                v44 = (float)false;
            }
            try {
                if (v44 != false) {
                    ConfigPanel.u = FjNNFc.WIDGETS;
                }
            }
            catch (NoWhenBranchMatchedException v56) {
                throw new NoWhenBranchMatchedException();
            }
        }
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
                            ConfigPanel.a = KeyCombiner.a(-211856932171114643L, 1854752890698864727L, MethodHandles.lookup().lookupClass()).a(155768537048530L);
                            EnumHolder135 = var27 = ConfigPanel.a ^ 74544819409427L;
                            Proxy = EnumHolder135 ^ 140522478037698L;
                            var29Fixall = Proxy >>> 8;
                            var31_2 = (int)(Proxy << 56 >>> 56);
                            var32_3 = EnumHolder135 ^ 38789263120765L;
                            ShaderManager = EnumHolder135 ^ 94015029854239L;
                            var34_4 = (int)(ShaderManager >>> 48);
                            var35_5 = (int)(ShaderManager << 16 >>> 48);
                            var36_6 = (int)(ShaderManager << 32 >>> 32);
                            var37_7 = EnumHolder135 ^ 29796152090027L;
                            ConfigPanel.j = new HashMap<K, V>(13);
                            var18_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Internal36 = SecretKeyFactory.getInstance("DES");
                            ReflectionUtil156 = new byte[8];
                            EnumHolder136 = ReflectionUtil156;
                            ReflectionUtil156[0] = (byte)(var27 >>> 56);
                            for (var19_9 = 1; var19_9 < 8; ++var19_9) {
                                EnumHolder136 = EnumHolder136;
                                EnumHolder136[var19_9] = (byte)(var27 << var19_9 * 8 >>> 56);
                            }
                            var18_8.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                            var25_10 = new String[16];
                            var23_11 = 0;
                            var22_12 = "\u00d7\u00af*WatermarkWidget\u0091\u00bc\u00a2B\u0010RiU\u00a4\u000e\u00ad\u00bb \u001c\u00d6\u0016\u00a5M\u00b4$\u00b0\u0093\u009d\u00c9\u00c8\\\u0094\u00c0CK\u00b5\u00b4D\u00abT\u0098=(\u000b\u00d1B\u001f\u0085D\u00d3\u0010B\u00bb_i\\\u0018~\u00d0D\u001f\u00d4\u00ac\u00eb\u0096fX\u0010o\u00a9\u008a\u00962\u00ba5\u00d8\u00042\u00c3cQS\u00c0\u0001 %&c\u0080k\u00ef\u00d1@\u00fb\u00d3\u00d0Pk/\u009a\u00b8g\u00cc}j\u00af\u00fa\u00c7\u0083\u00ed\u0092C\u009c-\u00e9i\u0017\u0010\u0010F\u0086\u001d\u00bf\t\u001dU\u0083\u0089A\u00fe|\u00b4b\u00f9 \u0005\u0094os\u00a0\u00f6\u00a5(\u00f8\u00d5\u0084\u0011\u00ad\u00e6v\u00f1\u00bbZ\u00b5b#cR\u00d1\u0003\u00ff\u00e8<\u00d7\u0092\u0005\u00070\u00b6\u00be\u0091\u0014\u00ab\u00cb\u00aeL\u00f9\u00ffq.\u0088d\u0005\u008e\u0099_\f\u00ab!\u00ff%a@\u0015A\u001fZB\u0084'\u00b7\u00a8Rx&g}\u0090\u00bf\u00d6\u0099b}\u0080\u00ed\u00a3 \u00e2\u0014U$~X\u00f0!Y3\u009d\u00cb+\u0014\u0087\u00dc\u000b\u0002\u0019tV\u0011\u00c4\u00c1<\u0005>\u00c6\u0005\u00e2\u008f\u00c2\u0010\u009bP\u00d4\u00de\u0081A'\u00de\u00ec\u00f4\u0006\u00cc\u00b8\u0003B\t\u0010q\u00fa\u0092\u008d\u008d\u00a3\u00b7\u00a6~\u00a3\u00ef\u0083\u0096\u0080)\u0092(\u00d7E.\u00c8\u00e8\u00da\u0092\u0089]~\u0002ct=\u0005>\u008d7\u00c2\u00f8h\u00b8/8\u00d9\u000b\u00ba\u0088T\u0001J\u00aa\u00ea\u00aa`\u0087u\u00begg\u0010hBG/d[\u000e\u00c5\u0097T\u00b3\u00d4\u0081\u0094\u001a\u001b \u0017_l\u00df\u00f4>\u00a5\u00ea1Y\u00a3Fk\u00e3\u00ef[y\u0000\u008aJx \u00e7\u0091\u0005\u00e5Y\u0091\u00ad\u00a5\u00d8z";
                            var24_13 = "\u00d7\u00af*WatermarkWidget\u0091\u00bc\u00a2B\u0010RiU\u00a4\u000e\u00ad\u00bb \u001c\u00d6\u0016\u00a5M\u00b4$\u00b0\u0093\u009d\u00c9\u00c8\\\u0094\u00c0CK\u00b5\u00b4D\u00abT\u0098=(\u000b\u00d1B\u001f\u0085D\u00d3\u0010B\u00bb_i\\\u0018~\u00d0D\u001f\u00d4\u00ac\u00eb\u0096fX\u0010o\u00a9\u008a\u00962\u00ba5\u00d8\u00042\u00c3cQS\u00c0\u0001 %&c\u0080k\u00ef\u00d1@\u00fb\u00d3\u00d0Pk/\u009a\u00b8g\u00cc}j\u00af\u00fa\u00c7\u0083\u00ed\u0092C\u009c-\u00e9i\u0017\u0010\u0010F\u0086\u001d\u00bf\t\u001dU\u0083\u0089A\u00fe|\u00b4b\u00f9 \u0005\u0094os\u00a0\u00f6\u00a5(\u00f8\u00d5\u0084\u0011\u00ad\u00e6v\u00f1\u00bbZ\u00b5b#cR\u00d1\u0003\u00ff\u00e8<\u00d7\u0092\u0005\u00070\u00b6\u00be\u0091\u0014\u00ab\u00cb\u00aeL\u00f9\u00ffq.\u0088d\u0005\u008e\u0099_\f\u00ab!\u00ff%a@\u0015A\u001fZB\u0084'\u00b7\u00a8Rx&g}\u0090\u00bf\u00d6\u0099b}\u0080\u00ed\u00a3 \u00e2\u0014U$~X\u00f0!Y3\u009d\u00cb+\u0014\u0087\u00dc\u000b\u0002\u0019tV\u0011\u00c4\u00c1<\u0005>\u00c6\u0005\u00e2\u008f\u00c2\u0010\u009bP\u00d4\u00de\u0081A'\u00de\u00ec\u00f4\u0006\u00cc\u00b8\u0003B\t\u0010q\u00fa\u0092\u008d\u008d\u00a3\u00b7\u00a6~\u00a3\u00ef\u0083\u0096\u0080)\u0092(\u00d7E.\u00c8\u00e8\u00da\u0092\u0089]~\u0002ct=\u0005>\u008d7\u00c2\u00f8h\u00b8/8\u00d9\u000b\u00ba\u0088T\u0001J\u00aa\u00ea\u00aa`\u0087u\u00begg\u0010hBG/d[\u000e\u00c5\u0097T\u00b3\u00d4\u0081\u0094\u001a\u001b \u0017_l\u00df\u00f4>\u00a5\u00ea1Y\u00a3Fk\u00e3\u00ef[y\u0000\u008aJx \u00e7\u0091\u0005\u00e5Y\u0091\u00ad\u00a5\u00d8z".length();
                            var21_14 = 16;
                            var20_15 = -1;
lbl32:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var20_15;
                                ReflectionUtil157 = var22_12.substring(EnumHolder137, EnumHolder137 + var21_14);
                                RenderUtil08 = -1;
                                break block20;
                                break;
                            }
lbl37:
                            // 1 sources

                            while (true) {
                                var25_10[var23_11++] = ConfigPanel.b(var26_16).intern();
                                if ((var20_15 += var21_14) < var24_13) {
                                    var21_14 = var22_12.charAt(var20_15);
                                    ** continue;
                                }
                                var22_12 = "\u0001\u001b2\u0018oi\u00e1\u00b4+y\u00f4\u00b0\u00d3;&\u00fd q\u00bd!\u00b6\u00a1\u0011p\u00cd\u00afu\u0019\u00d6/\u0097\u0084O\u00a7\r\u00b9\u00be7:\u00a2+\u001c\u0010r;l\u001b7\u00ad";
                                var24_13 = "\u0001\u001b2\u0018oi\u00e1\u00b4+y\u00f4\u00b0\u00d3;&\u00fd q\u00bd!\u00b6\u00a1\u0011p\u00cd\u00afu\u0019\u00d6/\u0097\u0084O\u00a7\r\u00b9\u00be7:\u00a2+\u001c\u0010r;l\u001b7\u00ad".length();
                                var21_14 = 16;
                                var20_15 = -1;
lbl46:
                                // WatermarkWidget sources

                                while (true) {
                                    ItemUtil10 = ++var20_15;
                                    ReflectionUtil157 = var22_12.substring(ItemUtil10, ItemUtil10 + var21_14);
                                    RenderUtil08 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl51:
                            // 1 sources

                            while (true) {
                                var25_10[var23_11++] = ConfigPanel.b(var26_16).intern();
                                if ((var20_15 += var21_14) < var24_13) {
                                    var21_14 = var22_12.charAt(var20_15);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_16 = var18_8.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                        switch (RenderUtil08) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl63:
                            // 1 sources

                            ** continue;
                        }
                    }
                    ConfigPanel.g = var25_10;
                    ConfigPanel.i = new String[16];
                    ConfigPanel.s = new HashMap<K, V>(13);
                    var7_17 = Cipher.getInstance("DES/CBC/NoPadding");
                    v10 = SecretKeyFactory.getInstance("DES");
                    v11 = new byte[8];
                    v12 = v11;
                    v11[0] = (byte)(var27 >>> 56);
                    for (var8_18 = 1; var8_18 < 8; ++var8_18) {
                        v12 = v12;
                        v12[var8_18] = (byte)(var27 << var8_18 * 8 >>> 56);
                    }
                    var7_17.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                    var13_19 = new long[20];
                    var10_20 = 0;
                    var11_21 = "h\u0006\u0005\u008bHE\u001cP<\u00f89\u008c\u0097\u00d8\u000e8cO\u00f5i\u0090'\u00818:\u00e8\u00eb\u00ee\u0006\u009a;\b\u00bb\u00fc%!\u00e1\u0089\u00b6J\u00b3!(\u00d6$s#\u0005X\u0092\u00fc\u0089*,?\u0080\u0080z\u00f1P)\u0014J\u00e1\u00ff\u00b1\u00b9ng\u00c1R\u00a4\u0082\u00a2Hn*Z\u00fe\u00ee\u0002\u0095\u00af\u001e\u0094\u00f9\u0004:\u0018\u00da\u00b9\u00ad\u0096>\u00c9\n\u00b3y\u00fa\u00a1_\u00e83\u00bc-\u00f7a\u00c4\u00e3\u00e8\u00df}\u00d9\u00c4xvS\u00e7\u00b4iQuhgo\u00c7\u00d4\u00a5j\u00d3\u001bb\u0011]\u0086\u00e3R\u008d \u0088\u0083i{\u00d3";
                    var12_22 = "h\u0006\u0005\u008bHE\u001cP<\u00f89\u008c\u0097\u00d8\u000e8cO\u00f5i\u0090'\u00818:\u00e8\u00eb\u00ee\u0006\u009a;\b\u00bb\u00fc%!\u00e1\u0089\u00b6J\u00b3!(\u00d6$s#\u0005X\u0092\u00fc\u0089*,?\u0080\u0080z\u00f1P)\u0014J\u00e1\u00ff\u00b1\u00b9ng\u00c1R\u00a4\u0082\u00a2Hn*Z\u00fe\u00ee\u0002\u0095\u00af\u001e\u0094\u00f9\u0004:\u0018\u00da\u00b9\u00ad\u0096>\u00c9\n\u00b3y\u00fa\u00a1_\u00e83\u00bc-\u00f7a\u00c4\u00e3\u00e8\u00df}\u00d9\u00c4xvS\u00e7\u00b4iQuhgo\u00c7\u00d4\u00a5j\u00d3\u001bb\u0011]\u0086\u00e3R\u008d \u0088\u0083i{\u00d3".length();
                    var9_23 = 0;
                    while (true) {
                        var14_24 = var11_21.substring(var9_23, var9_23 += 8).getBytes("ISO-8859-1");
                        v13 = var13_19;
                        v14 = var10_20++;
                        v15 = ((long)var14_24[0] & 255L) << 56 | ((long)var14_24[1] & 255L) << 48 | ((long)var14_24[WatermarkWidget] & 255L) << 40 | ((long)var14_24[3] & 255L) << 32 | ((long)var14_24[4] & 255L) << 24 | ((long)var14_24[5] & 255L) << 16 | ((long)var14_24[6] & 255L) << 8 | (long)var14_24[7] & 255L;
                        v16 = -1;
                        break block22;
                        break;
                    }
lbl90:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_23 < var12_22) ** continue;
                        var11_21 = "\u00fc\u0090\u008ck\u0014\u0097\u001cb\u00b0\u00f8\u00c8\u00f4\u00d4\u0093\u0086\u00a4";
                        var12_22 = "\u00fc\u0090\u008ck\u0014\u0097\u001cb\u00b0\u00f8\u00c8\u00f4\u00d4\u0093\u0086\u00a4".length();
                        var9_23 = 0;
                        while (true) {
                            var14_24 = var11_21.substring(var9_23, var9_23 += 8).getBytes("ISO-8859-1");
                            v13 = var13_19;
                            v14 = var10_20++;
                            v15 = ((long)var14_24[0] & 255L) << 56 | ((long)var14_24[1] & 255L) << 48 | ((long)var14_24[WatermarkWidget] & 255L) << 40 | ((long)var14_24[3] & 255L) << 32 | ((long)var14_24[4] & 255L) << 24 | ((long)var14_24[5] & 255L) << 16 | ((long)var14_24[6] & 255L) << 8 | (long)var14_24[7] & 255L;
                            v16 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl103:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_23 < var12_22) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_25 = v15;
                var17_26 = var7_17.doFinal(new byte[]{(byte)(var15_25 >>> 56), (byte)(var15_25 >>> 48), (byte)(var15_25 >>> 40), (byte)(var15_25 >>> 32), (byte)(var15_25 >>> 24), (byte)(var15_25 >>> 16), (byte)(var15_25 >>> 8), (byte)var15_25});
                v17 = ((long)var17_26[0] & 255L) << 56 | ((long)var17_26[1] & 255L) << 48 | ((long)var17_26[WatermarkWidget] & 255L) << 40 | ((long)var17_26[3] & 255L) << 32 | ((long)var17_26[4] & 255L) << 24 | ((long)var17_26[5] & 255L) << 16 | ((long)var17_26[6] & 255L) << 8 | (long)var17_26[7] & 255L;
                switch (v16) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl116:
                    // 1 sources

                    ** continue;
                }
            }
            ConfigPanel.m = var13_19;
            ConfigPanel.q = new Integer[20];
            var2_27 = Cipher.getInstance("DES/CBC/NoPadding");
            v18 = SecretKeyFactory.getInstance("DES");
            v19 = new byte[8];
            v20 = v19;
            v19[0] = (byte)(var27 >>> 56);
            for (var3_28 = 1; var3_28 < 8; ++var3_28) {
                v20 = v20;
                v20[var3_28] = (byte)(var27 << var3_28 * 8 >>> 56);
            }
            break block24;
lbl130:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_27.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
        var4_30 = -7607720816691699857L;
        var6_31 = var2_27.doFinal(new byte[]{(byte)(var4_30 >>> 56), (byte)(var4_30 >>> 48), (byte)(var4_30 >>> 40), (byte)(var4_30 >>> 32), (byte)(var4_30 >>> 24), (byte)(var4_30 >>> 16), (byte)(var4_30 >>> 8), (byte)var4_30});
        ** while (true)
        var0_29 = ((long)var6_31[0] & 255L) << 56 | ((long)var6_31[1] & 255L) << 48 | ((long)var6_31[WatermarkWidget] & 255L) << 40 | ((long)var6_31[3] & 255L) << 32 | ((long)var6_31[4] & 255L) << 24 | ((long)var6_31[5] & 255L) << 16 | ((long)var6_31[6] & 255L) << 8 | (long)var6_31[7] & 255L;
        ConfigPanel.P = new ConfigPanel(var29Fixall, (byte)var31_2);
        ConfigPanel.h = new ArrayList<E>();
        ConfigPanel.U = 40.0f;
        ConfigPanel.u = FjNNFc.MODULES;
        ConfigPanel.D = new ReflectionUtil84();
        8105162504502357224L ^ var27;
        6933307846977541867L ^ var27;
        3700367689855553882L ^ var27;
        ConfigPanel.G = new Icon("panels/modules-config", var32_3, 28, 28);
        8433908318956916043L ^ var27;
        3700367689855553882L ^ var27;
        3700367689855553882L ^ var27;
        ConfigPanel.b = new Icon("panels/hud-config", var32_3, 28, 28);
        ConfigPanel.v = new ClickGuiState(Easing.OUT_QUINT, var0_29, (short)var34_4, (short)var35_5, var36_6);
        ConfigPanel.P.y(var37_7);
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x193F;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ConfigPanel", exception);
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
            ConfigPanel.i[n11] = ConfigPanel.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ConfigPanel.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ConfigPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x304D;
        if (q[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ConfigPanel", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ConfigPanel.q[n11] = n12;
        }
        return q[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ConfigPanel.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ConfigPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ConfigPanel.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ConfigPanel.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

