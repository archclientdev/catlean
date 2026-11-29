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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ReflectionUtil02;
import su.catlean.PanelScreen;
import su.catlean.GuiUtil14;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Internal22;
import su.catlean.ReflectionUtil103;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class LambdaFn05
extends GuiUtil14 {
    @NotNull
    public static final Internal22 L;
    @NotNull
    private final String T;
    private float c;
    @NotNull
    private ReflectionUtil103 M;
    @NotNull
    private final Function1 d;
    @NotNull
    private String E;
    @Nullable
    private static LambdaFn05 g;
    private static final long a;
    private static final String[] b;
    private static final String[] e;
    private static final Map f;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;
    private static final long k;

    public LambdaFn05(@NotNull String name, float width, @NotNull ReflectionUtil103 suggestions, long a10, @NotNull Function1 onChange) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)LambdaFn05.a("q", (int)31179, (long)(0x635137F3FBA2514DL ^ a10))));
        Intrinsics.checkNotNullParameter(suggestions, (String)((Object)LambdaFn05.a("q", (int)1898, (long)(0x61F8B634BBA4AFEEL ^ a10))));
        Intrinsics.checkNotNullParameter(onChange, (String)((Object)LambdaFn05.a("q", (int)28522, (long)(0x3A51F8363084C7EAL ^ a10))));
        this.T = name;
        this.c = width;
        this.M = suggestions;
        this.d = onChange;
        this.E = "";
    }

    public LambdaFn05(int n10, char c10, String string, float f10, ReflectionUtil103 pl2, char c11, Function1 function1, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x26BF90E5144FL;
        long l13 = l11 ^ 0x58DD49E59FEFL;
        if ((n11 & 4) != 0) {
            pl2 = new ReflectionUtil103(CollectionsKt.emptyList(), l13);
        }
        this(string, f10, pl2, l12, function1);
    }

    @NotNull
    public final String k() {
        return this.T;
    }

    public final float e() {
        return this.c;
    }

    public final void y(float f10) {
        this.c = f10;
    }

    @NotNull
    public final ReflectionUtil103 d() {
        return this.M;
    }

    public final void u(long a10, @NotNull ReflectionUtil103 pl2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pl2, (String)((Object)LambdaFn05.a("q", (int)17370, (long)(0x1A1AF3B05AB85653L ^ a10))));
        this.M = pl2;
    }

    @NotNull
    public final String f() {
        return this.E;
    }

    public final void H(short a10, @NotNull String value, short a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(value, (String)((Object)LambdaFn05.a("q", (int)4106, (long)(0x962BB774E1245C3L ^ l10))));
        this.E = value;
        this.d.invoke(this);
    }

    /*
     * Could not resolve type clashes
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block103: {
            block99: {
                block102: {
                    block98: {
                        block97: {
                            block96: {
                                block95: {
                                    block94: {
                                        block93: {
                                            block91: {
                                                block92: {
                                                    block89: {
                                                        block90: {
                                                            block88: {
                                                                block87: {
                                                                    block86: {
                                                                        block78: {
                                                                            block81: {
                                                                                block80: {
                                                                                    block82: {
                                                                                        block79: {
                                                                                            block76: {
                                                                                                block75: {
                                                                                                    block77: {
                                                                                                        block74: {
                                                                                                            EnumHolder135 = a;
                                                                                                            Proxy = EnumHolder135 ^ 9475175282101L;
                                                                                                            var8_7 = (int)(Proxy >>> 32);
                                                                                                            var9_8 = (int)(Proxy << 32 >>> 48);
                                                                                                            var10_9 = (int)(Proxy << 48 >>> 48);
                                                                                                            var11_10 = EnumHolder135 ^ 26017145320967L;
                                                                                                            var13_11 = EnumHolder135 ^ 125113463810389L;
                                                                                                            var15_12 = EnumHolder135 ^ 89716471336024L;
                                                                                                            var17_13 = EnumHolder135 ^ 77965725810454L;
                                                                                                            var19_14 = EnumHolder135 ^ 2034772985235L;
                                                                                                            ShaderManager = EnumHolder135 ^ 58266764505686L;
                                                                                                            var21_15 = (int)(ShaderManager >>> 48);
                                                                                                            var22_16 = (int)(ShaderManager << 16 >>> 32);
                                                                                                            var23_17 = (int)(ShaderManager << 48 >>> 48);
                                                                                                            Internal36 = ReflectionInterop.a("A", (long)-4961191644404559348L, (long)a);
                                                                                                            Intrinsics.checkNotNullParameter(context, (String)LambdaFn05.a("q", (int)3939, (long)(2462801869976563096L ^ a)));
                                                                                                            var34_18 = Internal36;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    ReflectionUtil156 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                                                                                    if (var34_18 == null) break block74;
                                                                                                                    if (ReflectionUtil156 > 0) break block75;
                                                                                                                }
                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                cfr_temp_0 = mouseX - (x + (this.c - 88.0f));
                                                                                                                ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var34_18 == null) break block76;
                                                                                                                if (ReflectionUtil156 > 0) break block77;
                                                                                                            }
                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            ReflectionUtil156 = (float)true;
                                                                                                            break block76;
                                                                                                        }
                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    ReflectionUtil156 = (float)false;
                                                                                                    break block76;
                                                                                                }
                                                                                                ReflectionUtil156 = (float)false;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (a > 0L) {
                                                                                                            if (ReflectionUtil156 == false) break block78;
                                                                                                            ReflectionUtil156 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                                                                        }
                                                                                                        ItemUtil10 = var34_18;
                                                                                                        if (a >= 0L) {
                                                                                                            if (ItemUtil10 == null) break block79;
                                                                                                        }
                                                                                                        ** GOTO lbl92
                                                                                                    }
                                                                                                    catch (NumberFormatException v10) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (ReflectionUtil156 > 0) break block80;
                                                                                                }
                                                                                                catch (NumberFormatException v11) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                cfr_tempFixall = mouseY - (y + 13.0f);
                                                                                                ReflectionUtil156 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                            }
                                                                                            catch (NumberFormatException v12) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                ItemUtil10 = var34_18;
lbl92:
                                                                                                // WatermarkWidget sources

                                                                                                if (ItemUtil10 == null) break block81;
                                                                                                if (ReflectionUtil156 > 0) break block82;
                                                                                            }
                                                                                            catch (NumberFormatException v13) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            ReflectionUtil156 = (float)true;
                                                                                            break block81;
                                                                                        }
                                                                                        catch (NumberFormatException v14) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    ReflectionUtil156 = (float)false;
                                                                                    break block81;
                                                                                }
                                                                                ReflectionUtil156 = (float)false;
                                                                            }
                                                                            if (ReflectionUtil156 != false) {
                                                                                block85: {
                                                                                    block83: {
                                                                                        block84: {
                                                                                            var36_19 /* !! */  = (Color[])PanelScreen.w.Y();
                                                                                            var37_20 = false;
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            v15 = var36_19 /* !! */ ;
                                                                                                            if (var34_18 == null) break block83;
                                                                                                            if (!(v15 instanceof Collection)) break block84;
                                                                                                        }
                                                                                                        catch (NumberFormatException v16) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v15 = (Collection)var36_19 /* !! */ ;
                                                                                                        if (var34_18 == null) break block83;
                                                                                                    }
                                                                                                    catch (NumberFormatException v17) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (!v15.isEmpty()) break block84;
                                                                                                }
                                                                                                catch (NumberFormatException v18) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v19 = 1;
                                                                                                break block85;
                                                                                            }
                                                                                            catch (NumberFormatException v20) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        v15 = var36_19 /* !! */ ;
                                                                                    }
                                                                                    for (T var39_24 : v15) {
                                                                                        var40_25 = (GuiPanel)var39_24;
                                                                                        v21 = var41_26 = false;
                                                                                        while (!(var40_25.D() == null)) {
                                                                                            v21 = false;
                                                                                            if (a <= 0L || var34_18 == null) continue;
                                                                                            break block85;
                                                                                        }
                                                                                    }
                                                                                    v19 = 1;
                                                                                }
                                                                                try {
                                                                                    if (a < 0L) break block86;
                                                                                    if (v19 == 0) break block78;
                                                                                    v19 = 1;
                                                                                    break block86;
                                                                                }
                                                                                catch (NumberFormatException v22) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                        }
                                                                        v19 = 0;
                                                                    }
                                                                    var35_27 = v19;
                                                                    try {
                                                                        if (a >= 0L && var35_27 != 0) {
                                                                            PanelScreen.w.p(this);
                                                                        }
                                                                    }
                                                                    catch (NumberFormatException v23) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    try {
                                                                        v24 = context.getMatrices();
                                                                        v25 = v24;
                                                                        Intrinsics.checkNotNullExpressionValue(v24, (String)LambdaFn05.a("q", (int)232, (long)(3475204881214988817L ^ a)));
                                                                        v26 = x;
                                                                        v27 = y;
                                                                        v28 = this.c - 88.0f;
                                                                        v29 = 13.0f;
                                                                        v30 = WatermarkWidget.0f;
                                                                        v31 = var35_27 != 0 ? WatermarkWidget.0f : 0.0f;
                                                                    }
                                                                    catch (NumberFormatException v32) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v33 = ColorPalette.I.r().darker();
                                                                    Intrinsics.checkNotNullExpressionValue(v33, (String)LambdaFn05.a("q", (int)17905, (long)(7070479538458830606L ^ a)));
                                                                    var24_28 = null;
                                                                    var25_29 = LambdaFn05.b("u", (int)29616, (long)(6279070151652047795L ^ a));
                                                                    var26_31 = 0.0f;
                                                                    var27_32 = 0.0f;
                                                                    var28_34 = 0.0f;
                                                                    var29_36 = ColorPalette.I.E();
                                                                    var30_37 = v33;
                                                                    var31_38 = 1.0f;
                                                                    var32_39 = 0.0f;
                                                                    var33_40 = v31;
                                                                    ReflectionUtil02.M(v25, v26, v27, v28, v29, v30, var8_7, var33_40, var32_39, (char)var9_8, var31_38, var30_37, var29_36, var28_34, var27_32, (short)var10_9, var26_31, (int)var25_29, var24_28);
                                                                    v34 = context.getMatrices();
                                                                    Intrinsics.checkNotNullExpressionValue(v34, (String)LambdaFn05.a("q", (int)24500, (long)(844157132961267014L ^ a)));
                                                                    var36_19 /* !! */  = new Color[]{new Color((int)LambdaFn05.b("u", (int)11506, (long)(2003771588716963056L ^ a)), true)};
                                                                    RenderUtil.E.r(v34, (short)var21_15, x + 30.0f, y + WatermarkWidget.0f, var22_16, 0.5f, var23_17, 9.0f, var36_19 /* !! */ );
                                                                    v35 = ReflectionUtil61.D(var17_13);
                                                                    v36 = Color.WHITE;
                                                                    Intrinsics.checkNotNullExpressionValue(v36, (String)LambdaFn05.a("q", (int)2103, (long)(9117102973129419467L ^ a)));
                                                                    v35.R(context, this.T, x + 14.0f, y + 5.5f, var15_12, v36);
                                                                    var36_19 /* !! */  = this.M.c(this.f(), var19_14);
                                                                    var37_21 = (CharSequence)var36_19 /* !! */ ;
                                                                    try {
                                                                        v37 = var37_21;
                                                                        if (a < 0L || var34_18 == null) break block87;
                                                                        if (v37 == null) break block88;
                                                                    }
                                                                    catch (NumberFormatException v38) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v37 = var37_21;
                                                                }
                                                                try {
                                                                    v39 = v37.length();
                                                                    if (var34_18 == null) break block89;
                                                                    if (v39 != 0) break block90;
                                                                }
                                                                catch (NumberFormatException v40) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v39 = 1;
                                                            break block89;
                                                        }
                                                        v39 = 0;
                                                    }
                                                    try {
                                                        if (v39 == 0) {
                                                            v41 = ReflectionUtil61.D(var17_13);
                                                            v42 = Color.WHITE;
                                                            Intrinsics.checkNotNullExpressionValue(v42, (String)LambdaFn05.a("q", (int)27040, (long)(5668703977150155605L ^ a)));
                                                            v41.o(var11_10, context, (String)var36_19 /* !! */ , x + 38.0f, y, RenderUtil.E.e(var13_11, v42, 0.5f));
                                                        }
                                                    }
                                                    catch (NumberFormatException v43) {
                                                        throw new NumberFormatException();
                                                    }
                                                    try {
                                                        try {
                                                            v44 = this;
                                                            if (var34_18 == null) break block91;
                                                            if (v44.f().length() <= LambdaFn05.b("u", (int)20933, (long)(8764773896220301765L ^ a))) break block92;
                                                        }
                                                        catch (NumberFormatException v45) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v46 = this.f().substring(this.f().length() - LambdaFn05.b("u", (int)24184, (long)(3360824305687451257L ^ a)), this.f().length() - 1);
                                                        v47 = v46;
                                                        Intrinsics.checkNotNullExpressionValue(v46, (String)LambdaFn05.a("q", (int)1901, (long)(8753702261793383838L ^ a)));
                                                        break block93;
                                                    }
                                                    catch (NumberFormatException v48) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v44 = this;
                                            }
                                            v47 = v44.f();
                                        }
                                        var37_21 = v47;
                                        try {
                                            try {
                                                v49 = Intrinsics.areEqual(LambdaFn05.g, this);
                                                v50 = var34_18;
                                                if (a > 0L) {
                                                    if (v50 == null) break block94;
                                                    if (v49 == 0) break block95;
                                                }
                                                ** GOTO lbl302
                                            }
                                            catch (NumberFormatException v51) {
                                                throw new NumberFormatException();
                                            }
                                            cfr_temp_2 = Mc.Z() % (long)LambdaFn05.b("u", (int)12531, (long)(2988179603484326132L ^ a)) - LambdaFn05.k;
                                            v49 = cfr_temp_2 == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
                                        }
                                        catch (NumberFormatException v52) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        v50 = var34_18;
lbl302:
                                        // WatermarkWidget sources

                                        if (v50 == null) break block96;
                                        if (v49 <= 0) break block95;
                                    }
                                    catch (NumberFormatException v53) {
                                        throw new NumberFormatException();
                                    }
                                    v49 = 1;
                                    break block96;
                                }
                                v49 = 0;
                            }
                            var38_23 = v49;
                            try {
                                try {
                                    try {
                                        v54 = ReflectionUtil61.D(var17_13);
                                        v55 = context;
                                        v56 = var35_27;
                                        if (a < 0L || var34_18 == null) break block97;
                                        if (v56 != 0) break block98;
                                    }
                                    catch (NumberFormatException v57) {
                                        throw new NumberFormatException();
                                    }
                                    v58 = this.T;
                                    if (var34_18 == null) break block99;
                                }
                                catch (NumberFormatException v59) {
                                    throw new NumberFormatException();
                                }
                                v56 = (int)StringsKt.contains$default((CharSequence)v58, (CharSequence)LambdaFn05.a("q", (int)16079, (long)(8014421712610450487L ^ a)), false, WatermarkWidget, null);
                            }
                            catch (NumberFormatException v60) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block100: {
                                block101: {
                                    try {
                                        try {
                                            if (a < 0L) break block100;
                                            if (v56 != 0) break block101;
                                            v61 = this.T;
                                            if (a < 0L || var34_18 == null) break block102;
                                        }
                                        catch (NumberFormatException v62) {
                                            throw new NumberFormatException();
                                        }
                                        if (!StringsKt.contains$default(v61, (CharSequence)LambdaFn05.a("q", (int)3621, (long)(6593782997225073874L ^ a)), false, WatermarkWidget, null)) break block98;
                                    }
                                    catch (NumberFormatException v63) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v56 = 10492;
                            }
                            v58 = LambdaFn05.a("q", (int)v56, (long)(2970571280041724417L ^ a));
                            break block99;
                        }
                        catch (NumberFormatException v64) {
                            throw new NumberFormatException();
                        }
                    }
                    v61 = var37_21;
                }
                try {
                    v65 = var38_23 != 0 ? "|" : "";
                }
                catch (NumberFormatException v66) {
                    throw new NumberFormatException();
                }
                v58 = (String)v61 + v65;
            }
            v67 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v67, (String)LambdaFn05.a("q", (int)27040, (long)(5668703977150155605L ^ a)));
            var24_28 = v67;
            var25_30 = y + 0.5f;
            var26_31 = x + 38.0f;
            var27_33 = v58;
            var28_35 = v55;
            try {
                v54.o(var11_10, var28_35, (String)var27_33, var26_31, var25_30, var24_28);
                v68 = var34_18;
                if (a >= 0L) {
                    if (v68 != null) break block103;
                    v68 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)v68, (long)-4905273385123481513L, (long)a);
            }
            catch (NumberFormatException v69) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        return false;
    }

    @Nullable
    public final Unit S(long l10) {
        Unit unit;
        block3: {
            block2: {
                String string;
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x30E5627BE21BL;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 48);
                int n12 = (int)(l12 << 32 >>> 32);
                long l13 = l11 ^ 0x3AB2561C3D38L;
                CallSite callSite = ReflectionInterop.a("A", (long)4867675516910873255L, (long)l10);
                try {
                    if (callSite == null || (string = this.M.c(this.f(), l13)) == null) break block2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                String string2 = string;
                boolean bl2 = false;
                this.H((short)n10, string2, (short)n11, n12);
                unit = Unit.INSTANCE;
                break block3;
            }
            unit = null;
        }
        return unit;
    }

    public static final LambdaFn05 x() {
        return g;
    }

    public static final void a(LambdaFn05 dj2) {
        g = dj2;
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
                            LambdaFn05.a = KeyCombiner.a(-8946464307545058770L, 6006166041397965461L, MethodHandles.lookup().lookupClass()).a(123119087699717L);
                            LambdaFn05.f = new HashMap<K, V>(13);
                            var16 = LambdaFn05.a ^ 96906889671452L;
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
                            var25_3 = new String[15];
                            var23_4 = 0;
                            var22_5 = "\u00e6\u00d4\u00af=\u00ber\u00ea\u0085;\u00e9\u0089\u00bb\u0093_\u00bc\u0081\u0018\u00ff\u00bc\u00ea,'\u00c6\u00c1i\u0018\u00a1\u00dc\u00b1\u00f9\u00dc\u00e4-\u00ef\u00e5<\u00025\u00a3\u00ea\u0093\u0018\u00beU\u001a\u00d9W|\u00e5\u0089\u0014{\u00e3-v/}\u0016\u00e0\u00ea\u0019E\u00f6j\u00d7m\u0018\u00ed`\u00df\u001b\u0007\u00b6\u0012#\u00a7yx\u00c0\u00feG\u00fd\u00a1cUg\u00b8\u00e8DY\u0000\u0010v\u00efwvP\u00ea\u001a\u00b6i\u0085\u008c7G/$\u0088\u00187\u00db\u00e7\u00a3.\u00a8\u00d74\u0096\u0014\b\u0083\u0001\u00dd,{\u00a9\u00e7\u0016N\u0088\u00ace|\u0010\u000b\u00fd\u0002H1\u00a6\u00ff|&\u00ae\u0091\u00b8\u0087h\u0012\u00ab\u0010\u00cf%\u00a2\u00d2d\u00e5\u00e4q~u\u00ad\u00deM\u00d0\u0094N }\u0088\u00eb\u00f1\u00ba\u00006q\u00a6\u0086\u000f\u00c6\u00bexg\u00cc\r\u00cd\u00f7<\u00ac\u0012\u00fb\u008b\u00c1\u00d5\u000e\u00aaY\u00c8\u008e\u00bd\u0010\u00cf\u0007zI\u00e2Il\u00dc\u00dc\u0011\u00a7I\u00b1\u008a\u00d4\u008b\u0010\u001a\u00f3:\u0000\u00f7\u00c8\u0019r\u00cb#\u00125N\u00a2e\u00da\u0010\u00d4k}\u009a\u0090\u00d9\u00d1\u00e7\t\u00917tq\u00ed\u0011\u00bd\u0018?\u00c9c\u00a9\u00da\u00dc\u00c4\u00fe\u0084]\u008a\u00f6i;t\u0087\u0002\u00ab\u00a2\u00ed\u00e9\u0095R\u0083";
                            var24_6 = "\u00e6\u00d4\u00af=\u00ber\u00ea\u0085;\u00e9\u0089\u00bb\u0093_\u00bc\u0081\u0018\u00ff\u00bc\u00ea,'\u00c6\u00c1i\u0018\u00a1\u00dc\u00b1\u00f9\u00dc\u00e4-\u00ef\u00e5<\u00025\u00a3\u00ea\u0093\u0018\u00beU\u001a\u00d9W|\u00e5\u0089\u0014{\u00e3-v/}\u0016\u00e0\u00ea\u0019E\u00f6j\u00d7m\u0018\u00ed`\u00df\u001b\u0007\u00b6\u0012#\u00a7yx\u00c0\u00feG\u00fd\u00a1cUg\u00b8\u00e8DY\u0000\u0010v\u00efwvP\u00ea\u001a\u00b6i\u0085\u008c7G/$\u0088\u00187\u00db\u00e7\u00a3.\u00a8\u00d74\u0096\u0014\b\u0083\u0001\u00dd,{\u00a9\u00e7\u0016N\u0088\u00ace|\u0010\u000b\u00fd\u0002H1\u00a6\u00ff|&\u00ae\u0091\u00b8\u0087h\u0012\u00ab\u0010\u00cf%\u00a2\u00d2d\u00e5\u00e4q~u\u00ad\u00deM\u00d0\u0094N }\u0088\u00eb\u00f1\u00ba\u00006q\u00a6\u0086\u000f\u00c6\u00bexg\u00cc\r\u00cd\u00f7<\u00ac\u0012\u00fb\u008b\u00c1\u00d5\u000e\u00aaY\u00c8\u008e\u00bd\u0010\u00cf\u0007zI\u00e2Il\u00dc\u00dc\u0011\u00a7I\u00b1\u008a\u00d4\u008b\u0010\u001a\u00f3:\u0000\u00f7\u00c8\u0019r\u00cb#\u00125N\u00a2e\u00da\u0010\u00d4k}\u009a\u0090\u00d9\u00d1\u00e7\t\u00917tq\u00ed\u0011\u00bd\u0018?\u00c9c\u00a9\u00da\u00dc\u00c4\u00fe\u0084]\u008a\u00f6i;t\u0087\u0002\u00ab\u00a2\u00ed\u00e9\u0095R\u0083".length();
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
                                var25_3[var23_4++] = LambdaFn05.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00ee\u00af\u00e6\u00b8\u0080L\u00d8\u007f\u008d\u00c8xb1\u001cl\u00e8\u0018o\u001a\u008c\u001f\u0000\u00a8\u008b7W-\u00af\u00acv\u0000ko_9\u00dba\u00143U(";
                                var24_6 = "\u00ee\u00af\u00e6\u00b8\u0080L\u00d8\u007f\u008d\u00c8xb1\u001cl\u00e8\u0018o\u001a\u008c\u001f\u0000\u00a8\u008b7W-\u00af\u00acv\u0000ko_9\u00dba\u00143U(".length();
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
                                var25_3[var23_4++] = LambdaFn05.a(var26_9).intern();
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
                    LambdaFn05.b = var25_3;
                    LambdaFn05.e = new String[15];
                    LambdaFn05.j = new HashMap<K, V>(13);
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
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "\u0013\u0011\u00d2\u00c26\u00ad\u00e8\u00d8\u0005.\f\u00d96~n`b\u00b91\u00bc\u000fpm.";
                    var10_15 = "\u0013\u0011\u00d2\u00c26\u00ad\u00e8\u00d8\u0005.\f\u00d96~n`b\u00b91\u00bc\u000fpm.".length();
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
                        var9_14 = "\u00fd\u00f8&D\u00a5\u0084\u008b\u00b9\u0019\u00d7X\u009c\u00b3\u00e0\u00ef\b";
                        var10_15 = "\u00fd\u00f8&D\u00a5\u0084\u008b\u00b9\u0019\u00d7X\u009c\u00b3\u00e0\u00ef\b".length();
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
            LambdaFn05.h = var11_12;
            LambdaFn05.i = new Integer[5];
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
        var2_22 = 4446605607924994075L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn05.k = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        LambdaFn05.L = new Internal22(null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5831;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn05", exception);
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
            LambdaFn05.e[n11] = LambdaFn05.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn05.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x32C3;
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
                throw new RuntimeException("su/catlean/LambdaFn05", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn05.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn05.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn05.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn05.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

