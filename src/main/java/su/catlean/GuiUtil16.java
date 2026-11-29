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
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.ReflectionUtil22;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.FjNNFc;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn19;
import su.catlean.ReflectionInterop;
import su.catlean.ConfigPanel;
import su.catlean.GuiUtil25;
import su.catlean.ColorPalette;

public final class GuiUtil16
implements GuiUtil25 {
    @NotNull
    private FjNNFc t;
    @NotNull
    private String d;
    private boolean T;
    private boolean v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public GuiUtil16(short a10, int a11, short a12, @NotNull FjNNFc type) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter((Object)type, (String)((Object)GuiUtil16.a("e", (int)5344, (long)(0x6C9217ABB09F9E20L ^ l10))));
        this.t = type;
        this.d = "";
    }

    @NotNull
    public final FjNNFc N() {
        return this.t;
    }

    public final void C(int a10, short a11, @NotNull FjNNFc hh2, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter((Object)hh2, (String)((Object)GuiUtil16.a("e", (int)32161, (long)(0x39768B9229054ED1L ^ l10))));
        this.t = hh2;
    }

    @NotNull
    public final String q() {
        return this.d;
    }

    public final void t(long a10, int a11, @NotNull String string) {
        long l10 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(string, (String)((Object)GuiUtil16.a("e", (int)13474, (long)(0x33C7233E9335032DL ^ l10))));
        this.d = string;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void A(@NotNull DrawContext context, float x, float y, float mouseX, float mouseY, long a) {
        block72: {
            block73: {
                block74: {
                    block71: {
                        block66: {
                            block69: {
                                block68: {
                                    block70: {
                                        block67: {
                                            block64: {
                                                block63: {
                                                    block65: {
                                                        block62: {
                                                            block60: {
                                                                block61: {
                                                                    block58: {
                                                                        block57: {
                                                                            block59: {
                                                                                block56: {
                                                                                    block54: {
                                                                                        block53: {
                                                                                            block55: {
                                                                                                block52: {
                                                                                                    EnumHolder135 = a;
                                                                                                    Proxy = EnumHolder135 ^ 122597894190800L;
                                                                                                    var8_7 = (int)(Proxy >>> 32);
                                                                                                    var9_8 = (int)(Proxy << 32 >>> 48);
                                                                                                    var10_9 = (int)(Proxy << 48 >>> 48);
                                                                                                    var11_10 = EnumHolder135 ^ 123931301148002L;
                                                                                                    var13_11 = EnumHolder135 ^ 25102608181808L;
                                                                                                    var15_12 = EnumHolder135 ^ 37341938728051L;
                                                                                                    ShaderManager = EnumHolder135 ^ 92225268019507L;
                                                                                                    var17_13 = (int)(ShaderManager >>> 48);
                                                                                                    var18_14 = (int)(ShaderManager << 16 >>> 32);
                                                                                                    var19_15 = (int)(ShaderManager << 48 >>> 48);
                                                                                                    Internal36 = ReflectionInterop.a("A", (long)-5090050690318872602L, (long)a);
                                                                                                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil16.a("e", (int)27081, (long)(5999167724941611899L ^ a)));
                                                                                                    var25_16 = Internal36;
                                                                                                    var26_17 = x + 43.0f;
                                                                                                    try {
                                                                                                        try {
                                                                                                            cfr_temp_0 = mouseX - (x + 77.0f);
                                                                                                            ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                            if (var25_16 == null) break block52;
                                                                                                            if (ReflectionUtil156 > 0) break block53;
                                                                                                        }
                                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        ReflectionUtil156 = var26_17 == mouseX ? 0 : (var26_17 < mouseX ? -1 : 1);
                                                                                                    }
                                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (var25_16 == null) break block54;
                                                                                                        if (ReflectionUtil156 > 0) break block55;
                                                                                                    }
                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    ReflectionUtil156 = (float)true;
                                                                                                    break block54;
                                                                                                }
                                                                                                catch (NumberFormatException RenderUtil08) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            ReflectionUtil156 = (float)false;
                                                                                            break block54;
                                                                                        }
                                                                                        ReflectionUtil156 = (float)false;
                                                                                    }
                                                                                    if (ReflectionUtil156 == false) break block61;
                                                                                    var26_17 = y + 25.0f;
                                                                                    try {
                                                                                        try {
                                                                                            cfr_tempFixall = mouseY - (y + 38.0f);
                                                                                            ItemUtil10 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                            v10 = var25_16;
                                                                                            if (a >= 0L) {
                                                                                                if (v10 == null) break block56;
                                                                                                if (ItemUtil10 > 0) break block57;
                                                                                            }
                                                                                            ** GOTO lbl85
                                                                                        }
                                                                                        catch (NumberFormatException v11) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ItemUtil10 = var26_17 == mouseY ? 0 : (var26_17 < mouseY ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v12) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v10 = var25_16;
lbl85:
                                                                                        // WatermarkWidget sources

                                                                                        if (v10 == null) break block58;
                                                                                        if (ItemUtil10 > 0) break block59;
                                                                                    }
                                                                                    catch (NumberFormatException v13) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ItemUtil10 = 1;
                                                                                    break block58;
                                                                                }
                                                                                catch (NumberFormatException v14) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ItemUtil10 = 0;
                                                                            break block58;
                                                                        }
                                                                        ItemUtil10 = 0;
                                                                    }
                                                                    try {
                                                                        if (a < 0L) break block60;
                                                                        if (ItemUtil10 == 0) break block61;
                                                                        ItemUtil10 = 1;
                                                                        break block60;
                                                                    }
                                                                    catch (NumberFormatException v15) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                ItemUtil10 = 0;
                                                            }
                                                            try {
                                                                try {
                                                                    this.T = ItemUtil10;
                                                                    v16 = this;
                                                                    v17 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                                    v18 = var25_16;
                                                                    if (a >= 0L) {
                                                                        if (v18 == null) break block62;
                                                                        if (v17 > 0) break block63;
                                                                    }
                                                                    ** GOTO lbl142
                                                                }
                                                                catch (NumberFormatException v19) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_temp_2 = mouseX - (x + 120.0f);
                                                                v17 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                v18 = var25_16;
lbl142:
                                                                // WatermarkWidget sources

                                                                if (v18 == null) break block64;
                                                                if (v17 > 0) break block65;
                                                            }
                                                            catch (NumberFormatException v21) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v17 = (float)true;
                                                            break block64;
                                                        }
                                                        catch (NumberFormatException v22) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v17 = (float)false;
                                                    break block64;
                                                }
                                                v17 = (float)false;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (a >= 0L) {
                                                            if (v17 == false) break block66;
                                                            v17 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                        }
                                                        v23 = var25_16;
                                                        if (a > 0L) {
                                                            if (v23 == null) break block67;
                                                        }
                                                        ** GOTO lbl193
                                                    }
                                                    catch (NumberFormatException v24) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v17 > 0) break block68;
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_3 = mouseY - (y + 46.0f);
                                                v17 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                            }
                                            catch (NumberFormatException v26) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v23 = var25_16;
lbl193:
                                                // WatermarkWidget sources

                                                if (v23 == null) break block69;
                                                if (v17 > 0) break block70;
                                            }
                                            catch (NumberFormatException v27) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = (float)true;
                                            break block69;
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v17 = (float)false;
                                    break block69;
                                }
                                v17 = (float)false;
                            }
                            try {
                                if (a < 0L) break block71;
                                if (v17 == false) break block66;
                                v17 = (float)true;
                                break block71;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                        }
                        v17 = (float)false;
                    }
                    try {
                        try {
                            v16.v = v17;
                            v30 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v30, (String)GuiUtil16.a("e", (int)20623, (long)(7139186998068816442L ^ a)));
                            ReflectionUtil02.M(v30, x, y, 120.0f, 46.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiUtil16.b("o", (int)7708, (long)(5734605837354323132L ^ a)), null);
                            v31 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v31, (String)GuiUtil16.a("e", (int)29653, (long)(8451517484226611553L ^ a)));
                            ReflectionUtil02.M(v31, x + 43.0f, y + 25.0f, 34.0f, 13.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiUtil16.b("o", (int)32362, (long)(5375465666075995343L ^ a)), null);
                            v32 = ReflectionUtil61.D(var15_12);
                            v33 = context;
                            v34 /* !! */  = this.d;
                            if (a >= 0L) {
                                if (var25_16 == null) break block72;
                                v34 /* !! */  = v34 /* !! */ ;
                            }
                            v35 = StringsKt.isBlank(v34 /* !! */ );
                            if (a <= 0L) break block73;
                            if (v35 == 0) break block74;
                        }
                        catch (NumberFormatException v36) {
                            throw new NumberFormatException();
                        }
                        v37 = GuiUtil16.a("e", (int)9896, (long)(3784694212927052819L ^ a));
                        break block72;
                    }
                    catch (NumberFormatException v38) {
                        throw new NumberFormatException();
                    }
                }
                v35 = 31831;
            }
            v37 = GuiUtil16.a("e", (int)v35, (long)(2656161171512231654L ^ a));
        }
        v39 = x + (float)GuiUtil16.b("o", (int)9795, (long)(1874448752814453984L ^ a));
        v40 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v40, (String)GuiUtil16.a("e", (int)10290, (long)(1541601232983609985L ^ a)));
        var20_19 = v40;
        var21_20 = y + 26.0f;
        var22_21 = v39;
        var23_22 = v37;
        var24_23 = v33;
        v32.o(var11_10, var24_23, (String)var23_22, var22_21, var21_20, var20_19);
        v41 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v41, (String)GuiUtil16.a("e", (int)29653, (long)(8451517484226611553L ^ a)));
        ReflectionUtil02.M(v41, x + 5.0f, y + 5.0f, 110.0f, 13.0f, 3.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiUtil16.b("o", (int)32362, (long)(5375465666075995343L ^ a)), null);
        v42 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v42, (String)GuiUtil16.a("e", (int)29653, (long)(8451517484226611553L ^ a)));
        var26_18 = new Color[1];
        try {
            var26_18[0] = new Color((int)GuiUtil16.b("o", (int)25149, (long)(3105241614520561820L ^ a)), true);
            RenderUtil.E.r(v42, (short)var17_13, x + 33.0f, y + 8.0f, var18_14, 0.5f, var19_15, 7.0f, var26_18);
            v43 = ReflectionUtil61.D(var15_12);
            v44 = GuiUtil16.a("e", (int)16494, (long)(2942776174235269844L ^ a));
            v45 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v45, (String)GuiUtil16.a("e", (int)26650, (long)(3788638203387712170L ^ a)));
            v43.o(var11_10, context, (String)v44, x + 8.0f, y + 6.0f, v45);
            v46 = ReflectionUtil61.D(var15_12);
            v47 = context;
            v48 = this.d;
            v49 = System.currentTimeMillis() % (long)GuiUtil16.b("o", (int)16228, (long)(2757361039715823040L ^ a)) > GuiUtil16.i ? "" : "|";
        }
        catch (NumberFormatException v50) {
            throw new NumberFormatException();
        }
        v51 = v48 + v49;
        v52 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v52, (String)GuiUtil16.a("e", (int)26650, (long)(3788638203387712170L ^ a)));
        var20_19 = RenderUtil.E.e(var13_11, v52, 0.8f);
        var21_20 = y + 6.0f;
        var22_21 = x + 37.0f;
        var23_22 = v51;
        var24_23 = v47;
        try {
            v46.o(var11_10, var24_23, (String)var23_22, var22_21, var21_20, var20_19);
            if (a >= 0L && var25_16 == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-5149425514983490766L, (long)a);
            }
        }
        catch (NumberFormatException v53) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void C(long a10, char chr) {
        block5: {
            block4: {
                CallSite callSite = ReflectionInterop.a("A", (long)678820881340727249L, (long)a10);
                try {
                    GuiUtil16 ed2;
                    try {
                        ed2 = this;
                        if (callSite == null) break block4;
                        if (ed2.d.length() >= GuiUtil16.b("o", (int)28493, (long)(0x2C9F88F81B2A8DD8L ^ a10))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ed2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ed2.d = this.d + chr;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void x(int key, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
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
    public boolean H(long a10, float x10, float y10, int button) {
        boolean bl2;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    block9: {
                        long l10 = a10 ^ 0x715764DE4C9BL;
                        callSite = ReflectionInterop.a("A", (long)5553387797023308715L, (long)a10);
                        try {
                            try {
                                bl2 = this.T;
                                if (callSite == null) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.l(l10);
                            return true;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = this.v;
                }
                try {
                    try {
                        if (callSite == null) break block10;
                        if (bl2) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ConfigPanel.P.K(null);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private final void l(long l10) {
        boolean bl2;
        long l11;
        long l12;
        long l13;
        block5: {
            block6: {
                long l14 = l10 = a ^ l10;
                l13 = l14 ^ 0x192623B47FC4L;
                l12 = l14 ^ 0x731EF88090D9L;
                l11 = l14 ^ 0x12884E1185ADL;
                CallSite callSite = ReflectionInterop.a("A", (long)8378550582179398396L, (long)l10);
                try {
                    bl2 = StringsKt.isBlank(this.d);
                    if (callSite == null) break block5;
                    if (bl2) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block5;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                LambdaFn19.A(this.d, this.t, l13);
                ReflectionUtil22.x.f().S(l12);
                ConfigPanel.P.y(l11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        ConfigPanel.P.K(null);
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
                            GuiUtil16.a = KeyCombiner.a(4553080226625712610L, 1260657020504223531L, MethodHandles.lookup().lookupClass()).a(33179678007522L);
                            GuiUtil16.e = new HashMap<K, V>(13);
                            var16 = GuiUtil16.a ^ 41301298299980L;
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
                            var25_3 = new String[11];
                            var23_4 = 0;
                            var22_5 = "G\u0088\u0098\u00db\u0098\u00d5u\u00b0\u00f9\u0005\u00f5\u00ab\u0005\u00d0U?\u0010\u00a3\u0010\u00f4\u00bb&\u00f5J)LegitStrafe\u00d7g\u00d1S\u001aB\u0010\u00bdI|f\u00f3h\u00a8\u0014,\u00ed\u00a6-\u00e2#4+\u0010\u00d5\u0016\u0004\u0017QH\u00b1\u00cc\u000b\u001f\u00a9\u001c\u001b\u000e \u00ec\u0010\u008bcu\u00b4\u00eeDg\u0098\u00ba_r\u00a6@\u00f4\f\u00ee\u0010\u00c9\u0007\u00f1g\u00bc\u0002\u008e\u00c8\u00c2\u00cdD\u00f1\u0000\u00d0y\u0015\u0018\u00c2%\u0088\u0012jg\u00e8\u00e5\u00abO\u0096:\f\u000f\u0015>\u0017\u00e2\u00f1+\u00dbC\\^\u0018\u00b0_\u00b4\u00ddz\u00b3\u00c30\u0088<\to5\u00a5-\u0096H\u00c3\u001a\u008fg!\u0093\u0090\u0010\u00fd\u008a\u00fbn\u00c1}\f\u0091\u00e7\u00831\u00aem?\u00b8\u00c6";
                            var24_6 = "G\u0088\u0098\u00db\u0098\u00d5u\u00b0\u00f9\u0005\u00f5\u00ab\u0005\u00d0U?\u0010\u00a3\u0010\u00f4\u00bb&\u00f5J)LegitStrafe\u00d7g\u00d1S\u001aB\u0010\u00bdI|f\u00f3h\u00a8\u0014,\u00ed\u00a6-\u00e2#4+\u0010\u00d5\u0016\u0004\u0017QH\u00b1\u00cc\u000b\u001f\u00a9\u001c\u001b\u000e \u00ec\u0010\u008bcu\u00b4\u00eeDg\u0098\u00ba_r\u00a6@\u00f4\f\u00ee\u0010\u00c9\u0007\u00f1g\u00bc\u0002\u008e\u00c8\u00c2\u00cdD\u00f1\u0000\u00d0y\u0015\u0018\u00c2%\u0088\u0012jg\u00e8\u00e5\u00abO\u0096:\f\u000f\u0015>\u0017\u00e2\u00f1+\u00dbC\\^\u0018\u00b0_\u00b4\u00ddz\u00b3\u00c30\u0088<\to5\u00a5-\u0096H\u00c3\u001a\u008fg!\u0093\u0090\u0010\u00fd\u008a\u00fbn\u00c1}\f\u0091\u00e7\u00831\u00aem?\u00b8\u00c6".length();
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
                                var25_3[var23_4++] = GuiUtil16.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u007f\u0006N\u00ab:\u00ae\u00ac\u00d7W\u008ae2\u00f0\u008bR\u00af\u0010\u001bG\u0007\u0016\u00cd\u00bd/\u00a4\u009c\u00d2f\u00c6\u0084v\u00ca0";
                                var24_6 = "\u007f\u0006N\u00ab:\u00ae\u00ac\u00d7W\u008ae2\u00f0\u008bR\u00af\u0010\u001bG\u0007\u0016\u00cd\u00bd/\u00a4\u009c\u00d2f\u00c6\u0084v\u00ca0".length();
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
                                var25_3[var23_4++] = GuiUtil16.a(var26_9).intern();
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
                    GuiUtil16.b = var25_3;
                    GuiUtil16.c = new String[11];
                    GuiUtil16.h = new HashMap<K, V>(13);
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
                    var9_14 = ",.\u00d5\u001d>ru\u00f76P\u00da\u0016\n\u009b\u001e#D\u00e3\u00ceh\u00d2J\u00d8\u0010\u00de\u00b8\u00c1\u0081\u00b2l\u008e\u0007";
                    var10_15 = ",.\u00d5\u001d>ru\u00f76P\u00da\u0016\n\u009b\u001e#D\u00e3\u00ceh\u00d2J\u00d8\u0010\u00de\u00b8\u00c1\u0081\u00b2l\u008e\u0007".length();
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
                        var9_14 = "\u00d5\u0011`aR\u00c6Q>\u009e\u00d6W`\u0092\u00bf\u00f5\u00aa";
                        var10_15 = "\u00d5\u0011`aR\u00c6Q>\u009e\u00d6W`\u0092\u00bf\u00f5\u00aa".length();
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
            GuiUtil16.f = var11_12;
            GuiUtil16.g = new Integer[6];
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
        var2_22 = -4333465255895617206L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil16.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4316;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/GuiUtil16", exception);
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
            GuiUtil16.c[n11] = GuiUtil16.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil16.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6B05;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil16", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil16.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil16.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil16.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil16.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

