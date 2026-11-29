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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ReflectionUtil02;
import su.catlean.PanelScreen;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ReflectionInterop;
import su.catlean.GuiUtil25;
import su.catlean.ColorPalette;

public abstract class GuiPanel {
    @NotNull
    private String n;
    private float p;
    private float J;
    private float o;
    private float k;
    private float S;
    private float f;
    @Nullable
    private GuiUtil25 Z;
    private float V;
    private float l;
    private boolean r;
    private boolean C;
    private boolean A;
    private boolean e;
    private static int[] I;
    private static final long c;
    private static final String[] y;
    private static final String[] L;
    private static final Map Q;
    private static final long[] CrystalDamageCalc;
    private static final Integer[] ReflectionUtil17;
    private static final Map ItemMacroSerializer;

    public GuiPanel(@NotNull String name, float x10, int a10, float y10, float width, char a11, float height, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        Intrinsics.checkNotNullParameter(name, (String)((Object)GuiPanel.a("m", (int)6946, (long)(0x67D85F4B10C22324L ^ l10))));
        this.n = name;
        this.p = x10;
        this.J = y10;
        this.o = width;
        this.k = height;
        this.S = this.o;
        this.f = this.k;
    }

    public GuiPanel(String string, short s10, int n10, int n11, float f10, float f11, float f12, float f13, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x3D0A2582EA21L;
        int n13 = (int)(l11 >>> 32);
        int n14 = (int)(l11 << 32 >>> 48);
        int n15 = (int)(l11 << 48 >>> 48);
        if ((n12 & WatermarkWidget) != 0) {
            f10 = 50.0f;
        }
        if ((n12 & 4) != 0) {
            f11 = 50.0f;
        }
        if ((n12 & GuiPanel.c("t", (int)23345, (long)(0x74D6EDEBD9BA0538L ^ l10))) != 0) {
            f12 = 230.0f;
        }
        if ((n12 & GuiPanel.c("t", (int)28738, (long)(0x534AB5044C87AE4FL ^ l10))) != 0) {
            f13 = 180.0f;
        }
        this(string, f10, n13, f11, f12, (char)n14, f13, (short)n15);
    }

    @NotNull
    public final String L() {
        return this.n;
    }

    public final void k(long a10, @NotNull String string) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)GuiPanel.a("m", (int)12542, (long)(0x63BE939341BA3B04L ^ a10))));
        this.n = string;
    }

    public final float h() {
        return this.p;
    }

    public final void u(float f10) {
        this.p = f10;
    }

    public final float R() {
        return this.J;
    }

    public final void P(float f10) {
        this.J = f10;
    }

    public final float K() {
        return this.o;
    }

    public final void H(float f10) {
        this.o = f10;
    }

    public final float t() {
        return this.k;
    }

    public final void z(float f10) {
        this.k = f10;
    }

    @Nullable
    public final GuiUtil25 D() {
        return this.Z;
    }

    public final void K(@Nullable GuiUtil25 xp2) {
        this.Z = xp2;
    }

    public final void J() {
        this.e = true;
    }

    public abstract void y(long var1);

    /*
     * Unable AutoArmor fully structure code
     */
    public void X(@NotNull DrawContext context, int mouseX, long a, int mouseY) {
        block31: {
            block32: {
                block30: {
                    block28: {
                        block29: {
                            block26: {
                                block27: {
                                    block24: {
                                        block25: {
                                            EnumHolder135 = a;
                                            var6_5 = EnumHolder135 ^ 73059779542708L;
                                            Proxy = EnumHolder135 ^ 10880538568662L;
                                            var8_6 = (int)(Proxy >>> 32);
                                            var9_7 = (int)(Proxy << 32 >>> 48);
                                            var10_8 = (int)(Proxy << 48 >>> 48);
                                            var11_9 = EnumHolder135 ^ 30870463285848L;
                                            var13_10 = EnumHolder135 ^ 88939925970491L;
                                            var15_11 = EnumHolder135 ^ 78698861702517L;
                                            var17_12 = EnumHolder135 ^ 108220070779313L;
                                            ShaderManager = ReflectionInterop.a("A", (long)-6260627126385467374L, (long)a);
                                            Intrinsics.checkNotNullParameter(context, (String)GuiPanel.a("m", (int)32720, (long)(1365474060551988104L ^ a)));
                                            var19_13 = ShaderManager;
                                            try {
                                                try {
                                                    Internal36 = this.e;
                                                    if (var19_13 != null) break block24;
                                                    if (!Internal36) break block25;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                this.y(var17_12);
                                                this.e = false;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        EnumHolder137 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)GuiPanel.a("m", (int)27047, (long)(2478550263746180601L ^ a)));
                                        ReflectionUtil02.M(EnumHolder137, this.p, this.J, this.o, this.k, 5.0f, var8_6, 1.0f, 0.0f, (char)var9_7, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_8, 0.0f, (int)GuiPanel.c("t", (int)10373, (long)(5637840740903315746L ^ a)), null);
                                        RenderUtil.E.h(context, var6_5, new Rectangle(this.p + (float)WatermarkWidget, this.J + (float)GuiPanel.c("t", (int)25141, (long)(801696163076514718L ^ a)), this.p + this.o - (float)WatermarkWidget, this.J + this.k));
                                        ReflectionUtil157 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)GuiPanel.a("m", (int)10648, (long)(5533684027012347329L ^ a)));
                                        ReflectionUtil02.M(ReflectionUtil157, this.p + (float)true, this.J + (float)GuiPanel.c("t", (int)19657, (long)(715285105045376367L ^ a)), this.o - (float)WatermarkWidget, this.k - 14.0f, 5.0f, var8_6, 1.0f, 0.1f, (char)var9_7, 0.5f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_8, 0.0f, (int)GuiPanel.c("t", (int)20439, (long)(462739065442537083L ^ a)), null);
                                        RenderUtil.E.a(var11_9, context);
                                        RenderUtil08 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiPanel.a("m", (int)10648, (long)(5533684027012347329L ^ a)));
                                        ReflectionUtil02.M(RenderUtil08, this.p + this.o - (float)GuiPanel.c("t", (int)2681, (long)(3788810866497342417L ^ a)), this.J + (float)3, 8.0f, 8.0f, 4.0f, var8_6, 0.0f, 0.1f, (char)var9_7, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_8, 0.0f, (int)GuiPanel.c("t", (int)20439, (long)(462739065442537083L ^ a)), null);
                                        ItemUtil10 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)GuiPanel.a("m", (int)10648, (long)(5533684027012347329L ^ a)));
                                        ReflectionUtil02.M(ItemUtil10, this.p + this.o - (float)GuiPanel.c("t", (int)7210, (long)(2252125632190799239L ^ a)), this.J + (float)3, 8.0f, 8.0f, 4.0f, var8_6, 0.0f, 0.1f, (char)var9_7, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_8, 0.0f, (int)GuiPanel.c("t", (int)20439, (long)(462739065442537083L ^ a)), null);
                                        v10 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v10, (String)GuiPanel.a("m", (int)10648, (long)(5533684027012347329L ^ a)));
                                        ReflectionUtil02.M(v10, this.p + this.o - (float)GuiPanel.c("t", (int)2120, (long)(6314008845494700513L ^ a)), this.J + (float)3, 8.0f, 8.0f, 4.0f, var8_6, 0.0f, 0.1f, (char)var9_7, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_8, 0.0f, (int)GuiPanel.c("t", (int)20439, (long)(462739065442537083L ^ a)), null);
                                        ReflectionUtil61.D(var15_11).R(context, this.n, this.p + this.o / (float)WatermarkWidget, this.J + 6.0f, var13_10, ColorPalette.I.r());
                                        Internal36 = this.r;
                                    }
                                    try {
                                        try {
                                            v11 = var19_13;
                                            if (a > 0L) {
                                                if (v11 != null) break block26;
                                                if (!Internal36) break block27;
                                            }
                                            ** GOTO lbl81
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        this.p = (float)mouseX - this.V;
                                        this.J = (float)mouseY - this.l;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                }
                                Internal36 = this.C;
                            }
                            try {
                                try {
                                    v11 = var19_13;
lbl81:
                                    // WatermarkWidget sources

                                    if (v11 != null) break block28;
                                    if (!Internal36) break block29;
                                }
                                catch (NumberFormatException v14) {
                                    throw new NumberFormatException();
                                }
                                this.o = Math.max(this.S, (float)mouseX - this.V);
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            v16 = this;
                            if (var19_13 != null) break block30;
                            Internal36 = v16.A;
                        }
                        catch (NumberFormatException v17) {
                            throw new NumberFormatException();
                        }
                    }
                    if (!Internal36) break block32;
                    v16 = this;
                }
                v16.k = Math.max(this.f, (float)mouseY - this.l);
            }
            try {
                v18 = var19_13;
                if (a >= 0L) {
                    if (v18 == null) break block31;
                    v18 = new int[5];
                }
                ReflectionInterop.a("A", (Object)v18, (long)-6228488578626786764L, (long)a);
            }
            catch (NumberFormatException v19) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public void T(float mX, float mY, int button, long a) {
        block122: {
            block121: {
                block120: {
                    block119: {
                        block118: {
                            block117: {
                                block115: {
                                    block114: {
                                        block116: {
                                            block113: {
                                                block111: {
                                                    block110: {
                                                        block112: {
                                                            block109: {
                                                                block108: {
                                                                    block107: {
                                                                        block105: {
                                                                            block104: {
                                                                                block106: {
                                                                                    block103: {
                                                                                        block101: {
                                                                                            block100: {
                                                                                                block102: {
                                                                                                    block99: {
                                                                                                        block98: {
                                                                                                            block97: {
                                                                                                                block95: {
                                                                                                                    block94: {
                                                                                                                        block96: {
                                                                                                                            block93: {
                                                                                                                                block91: {
                                                                                                                                    block90: {
                                                                                                                                        block92: {
                                                                                                                                            block89: {
                                                                                                                                                var7_5 = this.p;
                                                                                                                                                var6_6 = ReflectionInterop.a("A", (long)-4296555238883209904L, (long)a);
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        cfr_temp_0 = mX - (this.p + this.o);
                                                                                                                                                        EnumHolder135 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                        Proxy = var6_6;
                                                                                                                                                        if (a > 0L) {
                                                                                                                                                            if (Proxy != null) break block89;
                                                                                                                                                            if (EnumHolder135 > 0) break block90;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl27
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException ShaderManager) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    EnumHolder135 = var7_5 == mX ? 0 : (var7_5 < mX ? -1 : 1);
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException Internal36) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    Proxy = var6_6;
lbl27:
                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                    if (Proxy != null) break block91;
                                                                                                                                                    if (EnumHolder135 > 0) break block92;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                EnumHolder135 = (float)true;
                                                                                                                                                break block91;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        EnumHolder135 = (float)false;
                                                                                                                                        break block91;
                                                                                                                                    }
                                                                                                                                    EnumHolder135 = (float)false;
                                                                                                                                }
                                                                                                                                if (EnumHolder135 == false) break block97;
                                                                                                                                var7_5 = this.J;
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        cfr_tempFixall = mY - (this.J + (float)GuiPanel.c("t", (int)27234, (long)(4524478787794060943L ^ a)));
                                                                                                                                        EnumHolder137 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                                                                        ReflectionUtil157 = var6_6;
                                                                                                                                        if (a >= 0L) {
                                                                                                                                            if (ReflectionUtil157 != null) break block93;
                                                                                                                                            if (EnumHolder137 > 0) break block94;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl72
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    EnumHolder137 = var7_5 == mY ? 0 : (var7_5 < mY ? -1 : 1);
                                                                                                                                }
                                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    ReflectionUtil157 = var6_6;
lbl72:
                                                                                                                                    // WatermarkWidget sources

                                                                                                                                    if (ReflectionUtil157 != null) break block95;
                                                                                                                                    if (EnumHolder137 > 0) break block96;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v10) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                EnumHolder137 = (float)true;
                                                                                                                                break block95;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        EnumHolder137 = (float)false;
                                                                                                                        break block95;
                                                                                                                    }
                                                                                                                    EnumHolder137 = (float)false;
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (EnumHolder137 == false) break block97;
                                                                                                                            v12 = PanelScreen.w.D();
                                                                                                                            if (var6_6 != null) break block98;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v13) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        if (v12 != null) break block97;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v14) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    this.r = true;
                                                                                                                    this.V = mX - this.p;
                                                                                                                    this.l = mY - this.J;
                                                                                                                }
                                                                                                                catch (NumberFormatException v15) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            v12 = this;
                                                                                                        }
                                                                                                        var7_5 = v12.p;
                                                                                                        try {
                                                                                                            try {
                                                                                                                cfr_temp_2 = mX - (this.p + this.o);
                                                                                                                v16 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                                                                v17 = var6_6;
                                                                                                                if (a > 0L) {
                                                                                                                    if (v17 != null) break block99;
                                                                                                                    if (v16 > 0) break block100;
                                                                                                                }
                                                                                                                ** GOTO lbl144
                                                                                                            }
                                                                                                            catch (NumberFormatException v18) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v16 = var7_5 == mX ? 0 : (var7_5 < mX ? -1 : 1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v19) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v17 = var6_6;
lbl144:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (v17 != null) break block101;
                                                                                                            if (v16 > 0) break block102;
                                                                                                        }
                                                                                                        catch (NumberFormatException v20) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v16 = (float)true;
                                                                                                        break block101;
                                                                                                    }
                                                                                                    catch (NumberFormatException v21) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                v16 = (float)false;
                                                                                                break block101;
                                                                                            }
                                                                                            v16 = (float)false;
                                                                                        }
                                                                                        if (v16 == false) break block107;
                                                                                        var7_5 = this.J + this.k - (float)5;
                                                                                        try {
                                                                                            try {
                                                                                                cfr_temp_3 = mY - (this.J + this.k);
                                                                                                v22 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                                                                v23 = var6_6;
                                                                                                if (a > 0L) {
                                                                                                    if (v23 != null) break block103;
                                                                                                    if (v22 > 0) break block104;
                                                                                                }
                                                                                                ** GOTO lbl189
                                                                                            }
                                                                                            catch (NumberFormatException v24) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v22 = var7_5 == mY ? 0 : (var7_5 < mY ? -1 : 1);
                                                                                        }
                                                                                        catch (NumberFormatException v25) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v23 = var6_6;
lbl189:
                                                                                            // WatermarkWidget sources

                                                                                            if (v23 != null) break block105;
                                                                                            if (v22 > 0) break block106;
                                                                                        }
                                                                                        catch (NumberFormatException v26) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v22 = (float)true;
                                                                                        break block105;
                                                                                    }
                                                                                    catch (NumberFormatException v27) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v22 = (float)false;
                                                                                break block105;
                                                                            }
                                                                            v22 = (float)false;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (v22 == false) break block107;
                                                                                    v28 = PanelScreen.w.D();
                                                                                    if (var6_6 != null) break block108;
                                                                                }
                                                                                catch (NumberFormatException v29) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (v28 != null) break block107;
                                                                            }
                                                                            catch (NumberFormatException v30) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            this.A = true;
                                                                            this.l = mY - this.k;
                                                                        }
                                                                        catch (NumberFormatException v31) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v28 = this;
                                                                }
                                                                var7_5 = v28.p + this.o - (float)5;
                                                                try {
                                                                    try {
                                                                        cfr_temp_4 = mX - (this.p + this.o);
                                                                        v32 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                                                        v33 = var6_6;
                                                                        if (a > 0L) {
                                                                            if (v33 != null) break block109;
                                                                            if (v32 > 0) break block110;
                                                                        }
                                                                        ** GOTO lbl260
                                                                    }
                                                                    catch (NumberFormatException v34) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v32 = var7_5 == mX ? 0 : (var7_5 < mX ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException v35) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    v33 = var6_6;
lbl260:
                                                                    // WatermarkWidget sources

                                                                    if (v33 != null) break block111;
                                                                    if (v32 > 0) break block112;
                                                                }
                                                                catch (NumberFormatException v36) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v32 = (float)true;
                                                                break block111;
                                                            }
                                                            catch (NumberFormatException v37) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v32 = (float)false;
                                                        break block111;
                                                    }
                                                    v32 = (float)false;
                                                }
                                                if (v32 == false) break block117;
                                                var7_5 = this.J;
                                                try {
                                                    try {
                                                        cfr_temp_5 = mY - (this.J + this.k);
                                                        v38 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
                                                        v39 = var6_6;
                                                        if (a > 0L) {
                                                            if (v39 != null) break block113;
                                                            if (v38 > 0) break block114;
                                                        }
                                                        ** GOTO lbl305
                                                    }
                                                    catch (NumberFormatException v40) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v38 = var7_5 == mY ? 0 : (var7_5 < mY ? -1 : 1);
                                                }
                                                catch (NumberFormatException v41) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v39 = var6_6;
lbl305:
                                                    // WatermarkWidget sources

                                                    if (v39 != null) break block115;
                                                    if (v38 > 0) break block116;
                                                }
                                                catch (NumberFormatException v42) {
                                                    throw new NumberFormatException();
                                                }
                                                v38 = (float)true;
                                                break block115;
                                            }
                                            catch (NumberFormatException v43) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v38 = (float)false;
                                        break block115;
                                    }
                                    v38 = (float)false;
                                }
                                try {
                                    try {
                                        try {
                                            if (v38 == false) break block117;
                                            v44 = PanelScreen.w.D();
                                            if (a < 0L || var6_6 != null) break block118;
                                        }
                                        catch (NumberFormatException v45) {
                                            throw new NumberFormatException();
                                        }
                                        if (v44 != null) break block117;
                                    }
                                    catch (NumberFormatException v46) {
                                        throw new NumberFormatException();
                                    }
                                    this.C = true;
                                    this.V = mX - this.o;
                                }
                                catch (NumberFormatException v47) {
                                    throw new NumberFormatException();
                                }
                            }
                            v44 = this;
                        }
                        try {
                            try {
                                v48 = v44.r;
                                v49 = var6_6;
                                if (a < 0L) ** GOTO lbl375
                                if (v49 != null) break block119;
                                if (!v48) {
                                }
                                ** GOTO lbl392
                            }
                            catch (NumberFormatException v50) {
                                throw new NumberFormatException();
                            }
                            v48 = this.C;
                        }
                        catch (NumberFormatException v51) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (a <= 0L) break block120;
                            v49 = var6_6;
lbl375:
                            // WatermarkWidget sources

                            if (v49 != null) break block120;
                            if (!v48) {
                            }
                            ** GOTO lbl392
                        }
                        catch (NumberFormatException v52) {
                            throw new NumberFormatException();
                        }
                        v48 = this.A;
                    }
                    catch (NumberFormatException v53) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!v48) break block121;
lbl392:
                    // 3 sources

                    PanelScreen.w.C(this);
                }
                catch (NumberFormatException v54) {
                    throw new NumberFormatException();
                }
            }
            try {
                v55 = ReflectionInterop.a("A", (long)-4308013180718628516L, (long)a);
                if (a >= 0L) {
                    if (v55 != null) break block122;
                    v55 = new int[4];
                }
                ReflectionInterop.a("A", (Object)v55, (long)-4253708930763874208L, (long)a);
            }
            catch (NumberFormatException v56) {
                throw new NumberFormatException();
            }
        }
    }

    public void u(long a10, char key) {
        block4: {
            long l10 = (a10 = c ^ a10) ^ 0x7CFF370A0C4EL;
            CallSite callSite = ReflectionInterop.a("A", (long)316083709943549293L, (long)a10);
            try {
                GuiUtil25 xp2;
                try {
                    if (callSite != null || (xp2 = this.Z) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                xp2.C(l10, key);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public void Z(int keyCode, int scanCode, int modifiers, long a10) {
        block4: {
            long l10 = a10 ^ 0xBA176DC8BE5L;
            CallSite callSite = ReflectionInterop.a("A", (long)4215005016742507377L, (long)a10);
            try {
                GuiUtil25 xp2;
                try {
                    if (callSite != null || (xp2 = this.Z) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                xp2.x(keyCode, l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public void D(double mouseX, long a10, double mouseY, double amount) {
    }

    public final void v() {
        this.r = false;
        this.C = false;
        this.A = false;
        PanelScreen.w.C(null);
    }

    public static void k(int[] nArray) {
        I = nArray;
    }

    public static int[] l() {
        return I;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiPanel.c = KeyCombiner.a(6850780366978857403L, 3868127457109187572L, MethodHandles.lookup().lookupClass()).a(78541394485021L);
                        var20 = GuiPanel.c ^ 117440521572372L;
                        GuiPanel.Q = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)61228197905917006L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00fb\u00aapMb4\u00cf\u00ea\u00127\u0014D^Z\u00c7t\u0010\u00b2\"\u00f1\u00d7\u00f0&\u0096@\u00b0?\u00bc\u00dc\t\u00f7\u00de\u0081\u0010\u0090\u00f0\u00ddI,F\u00e6&x\u00bfSg\u00bec\\L";
                        var17_6 = "\u00fb\u00aapMb4\u00cf\u00ea\u00127\u0014D^Z\u00c7t\u0010\u00b2\"\u00f1\u00d7\u00f0&\u0096@\u00b0?\u00bc\u00dc\t\u00f7\u00de\u0081\u0010\u0090\u00f0\u00ddI,F\u00e6&x\u00bfSg\u00bec\\L".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = GuiPanel.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "K+\u001d,\u008e\u000e\u0016\u0087\u00a6%{G\u009c\u008f\u00a6\u00a8a\u00be\u0098\u0081hFz[\u00cf\u00eb~\u00ba\bUR\u00fd\u0018i\u008f'xm\u0080\u009f\u00a7\u00d1\OBFSTR|\u0091\u0017\u00b4\u00bc\u009b+\u00f0\u009f\u00ff\u00b8\u0099\u0018";
                            var17_6 = "K+\u001d,\u008e\u000e\u0016\u0087\u00a6%{G\u009c\u008f\u00a6\u00a8a\u00be\u0098\u0081hFz[\u00cf\u00eb~\u00ba\bUR\u00fd\u0018i\u008f'xm\u0080\u009f\u00a7\u00d1\OBFSTR|\u0091\u0017\u00b4\u00bc\u009b+\u00f0\u009f\u00ff\u00b8\u0099\u0018".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = GuiPanel.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiPanel.y = var18_3;
                GuiPanel.L = new String[5];
                GuiPanel.cb = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u00c6\u00bc?\u0010<\u00a0]\u00d0\u008d\u00f3\u000e\u00bb\u00a9G\u00bb\u00c9\u00f0\u00ff\u0019F\n\u001f\u00f0vu\u00a4\u00b4\u00e8U`\u0012\u0018U\u00e4\u00f5\u0002\u00b4\u0013\u00d4\u0089\u00c9Ch\u0002\u00df\u00d0\u00e6\u0095\u001d\u009e\u008eSi\u0096\u00dct\u00f4\u0099\u001b\u001au\u0099\u00b7\u0012";
                var5_15 = "\u00c6\u00bc?\u0010<\u00a0]\u00d0\u008d\u00f3\u000e\u00bb\u00a9G\u00bb\u00c9\u00f0\u00ff\u0019F\n\u001f\u00f0vu\u00a4\u00b4\u00e8U`\u0012\u0018U\u00e4\u00f5\u0002\u00b4\u0013\u00d4\u0089\u00c9Ch\u0002\u00df\u00d0\u00e6\u0095\u001d\u009e\u008eSi\u0096\u00dct\u00f4\u0099\u001b\u001au\u0099\u00b7\u0012".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u009fH\u00a2\u0080x\u0088\u00c3\u00b4\u00e6gi?\u00d8?V\u001c";
                    var5_15 = "\u009fH\u00a2\u0080x\u0088\u00c3\u00b4\u00e6gi?\u00d8?V\u001c".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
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
        GuiPanel.ab = var6_12;
        GuiPanel.bb = new Integer[10];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x74F9;
        if (L[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])Q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiPanel", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = y[n11].getBytes("ISO-8859-1");
            GuiPanel.L[n11] = GuiPanel.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return L[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiPanel.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x690D;
        if (ReflectionUtil17[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = CrystalDamageCalc[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ItemMacroSerializer.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ItemMacroSerializer.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiPanel", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiPanel.bb[n11] = n12;
        }
        return ReflectionUtil17[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiPanel.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiPanel.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiPanel.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

