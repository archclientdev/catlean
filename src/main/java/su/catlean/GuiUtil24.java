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
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import su.catlean.ReflectionUtil02;
import su.catlean.ClickGuiState;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class GuiUtil24 {
    @NotNull
    private final WidgetBase u;
    @NotNull
    private final ClickGuiState X;
    @NotNull
    private final ClickGuiState k;
    @NotNull
    private final Icon J;
    private float F;
    private float M;
    private float f;
    private float v;
    private static int c;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final long[] j;
    private static final Long[] l;
    private static final Map m;

    public GuiUtil24(long a10, @NotNull WidgetBase widget) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x7CC329A2A484L;
        long l12 = l10 ^ 0xA05E9E83DE6L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(widget, (String)((Object)GuiUtil24.a("f", (int)10722, (long)(0x4492CB641F6DD0C5L ^ a10))));
        this.u = widget;
        this.X = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil24.c("n", (int)10169, (long)(0x37594CEB5E5861F7L ^ a10)), (short)n10, (short)n11, n12);
        this.k = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil24.c("n", (int)27907, (long)(0x55E03023142AB4CL ^ a10)), (short)n10, (short)n11, n12);
        this.J = new Icon((String)((Object)GuiUtil24.a("f", (int)11148, (long)(0x3F173C683DCED2A8L ^ a10))), l11, (int)GuiUtil24.b("m", (int)20467, (long)(0x1FDAEC4485868D8L ^ a10)), (int)GuiUtil24.b("m", (int)7447, (long)(0x1340B6C8FCAD3A3BL ^ a10)));
        this.f = 116.0f;
        this.v = 13.0f;
    }

    @NotNull
    public final WidgetBase K() {
        return this.u;
    }

    public final float g() {
        return this.F;
    }

    public final void O(float f10) {
        this.F = f10;
    }

    public final float X() {
        return this.M;
    }

    public final void m(float f10) {
        this.M = f10;
    }

    public final float l() {
        return this.f;
    }

    public final void l(float f10) {
        this.f = f10;
    }

    public final float V() {
        return this.v;
    }

    public final void G(float f10) {
        this.v = f10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void w(@NotNull DrawContext context, long a, int mouseX, int mouseY, float xPos, float yPos) {
        block44: {
            block42: {
                block43: {
                    block41: {
                        block40: {
                            block38: {
                                block37: {
                                    block39: {
                                        block36: {
                                            block34: {
                                                block33: {
                                                    block35: {
                                                        block32: {
                                                            EnumHolder135 = a = GuiUtil24.a ^ a;
                                                            var8_7 = EnumHolder135 ^ 26818595342783L;
                                                            var10_8 = EnumHolder135 ^ 107621362692028L;
                                                            Proxy = EnumHolder135 ^ 72821764733855L;
                                                            var12_9 = (int)(Proxy >>> 48);
                                                            var13_10 = (int)(Proxy << 16 >>> 48);
                                                            var14_11 = (int)(Proxy << 32 >>> 32);
                                                            var15_12 = EnumHolder135 ^ 79433457965149L;
                                                            var17_13 = EnumHolder135 ^ 94094659199750L;
                                                            ShaderManager = EnumHolder135 ^ 4025854296383L;
                                                            var19_14 = (int)(ShaderManager >>> 32);
                                                            var20_15 = (int)(ShaderManager << 32 >>> 48);
                                                            var21_16 = (int)(ShaderManager << 48 >>> 48);
                                                            var22_17 = EnumHolder135 ^ 24599756598449L;
                                                            var24_18 = EnumHolder135 ^ 31468644270733L;
                                                            var26_19 = EnumHolder135 ^ 20152171070908L;
                                                            Intrinsics.checkNotNullParameter(context, (String)GuiUtil24.a("f", (int)3347, (long)(8215958673004636991L ^ a)));
                                                            this.F = xPos;
                                                            var28_20 = ReflectionInterop.a("A", (long)-3490077333343161760L, (long)a);
                                                            try {
                                                                this.M = yPos;
                                                                Internal36 = this.X;
                                                                ReflectionUtil156 = this.u.O(var26_19) != false ? 1.0f : 0.0f;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            Internal36.j(ReflectionUtil156, var8_7);
                                                            var29_21 = this.F + this.f - 18.0f;
                                                            var30_22 = this.F + this.f - 7.0f;
                                                            var31_23 = mouseX;
                                                            try {
                                                                try {
                                                                    EnumHolder137 = var29_21 == var31_23 ? 0 : (var29_21 < var31_23 ? -1 : 1);
                                                                    ReflectionUtil157 = var28_20;
                                                                    if (a > 0L) {
                                                                        if (ReflectionUtil157 != false) break block32;
                                                                        if (EnumHolder137 > 0) break block33;
                                                                    }
                                                                    ** GOTO lbl58
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder137 = var31_23 == var30_22 ? 0 : (var31_23 < var30_22 ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException ItemUtil10) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                ReflectionUtil157 = var28_20;
lbl58:
                                                                // WatermarkWidget sources

                                                                if (ReflectionUtil157 != false) break block34;
                                                                if (EnumHolder137 > 0) break block35;
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder137 = (float)true;
                                                            break block34;
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder137 = (float)false;
                                                    break block34;
                                                }
                                                EnumHolder137 = (float)false;
                                            }
                                            if (EnumHolder137 == false) break block40;
                                            var29_21 = this.M;
                                            var30_22 = this.M + 11.0f;
                                            var31_23 = mouseY;
                                            try {
                                                try {
                                                    v12 = var29_21 == var31_23 ? 0 : (var29_21 < var31_23 ? -1 : 1);
                                                    v13 = var28_20;
                                                    if (a >= 0L) {
                                                        if (v13 != false) break block36;
                                                        if (v12 > 0) break block37;
                                                    }
                                                    ** GOTO lbl104
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                                v12 = var31_23 == var30_22 ? 0 : (var31_23 < var30_22 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v13 = var28_20;
lbl104:
                                                // WatermarkWidget sources

                                                if (v13 != false) break block38;
                                                if (v12 > 0) break block39;
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            v12 = (float)true;
                                            break block38;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v12 = (float)false;
                                    break block38;
                                }
                                v12 = (float)false;
                            }
                            try {
                                if (v12 == false) break block40;
                                v18 = 1.0f;
                                break block41;
                            }
                            catch (NumberFormatException v19) {
                                throw new NumberFormatException();
                            }
                        }
                        v18 = 0.0f;
                    }
                    try {
                        this.k.j(v18, var8_7);
                        cfr_temp_0 = this.X.a() - 0.0f;
                        v20 /* !! */  = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        if (var28_20 != false) break block42;
                        if (v20 /* !! */  != false) break block43;
                    }
                    catch (NumberFormatException v21) {
                        throw new NumberFormatException();
                    }
                    v20 /* !! */  = (float)true;
                    break block42;
                }
                v20 /* !! */  = (float)false;
            }
            try {
                if (a > 0L) {
                    if (v20 /* !! */  == false) {
                        RenderUtil.E.h(context, var15_12, new Rectangle(this.F + this.f - 20.0f, this.M, this.F + this.f - 20.0f + this.X.a() * (float)GuiUtil24.b("m", (int)11578, (long)(5330991839339566362L ^ a)), this.M + 11.0f));
                        v22 = context.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(v22, (String)GuiUtil24.a("f", (int)26873, (long)(9109907766318714582L ^ a)));
                        Icon.J(this.J, (Matrix3x2f)v22, (double)(this.F + this.f) - 20.5, (double)this.M - 1.5, 0.0f, 0.0f, ColorPalette.I.O(), null, 0.0f, var10_8, (int)GuiUtil24.b("m", (int)12606, (long)(4362409564538751261L ^ a)), null);
                        RenderUtil.E.a(var22_17, context);
                    }
                }
                ** GOTO lbl172
            }
            catch (NumberFormatException v23) {
                throw new NumberFormatException();
            }
            try {
                ReflectionUtil61.K((char)var12_9, (char)var13_10, var14_11).o(var24_18, context, this.u.W(), this.F + WatermarkWidget.0f, this.M - 1.0f, RenderUtil.E.c(var17_13, ColorPalette.I.N(), ColorPalette.I.M(), this.X.a()));
                v24 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v24, (String)GuiUtil24.a("f", (int)4900, (long)(601108759138088204L ^ a)));
                ReflectionUtil02.M(v24, this.F + this.f - 20.0f, this.M, 11.0f, 11.0f, 3.0f, var19_14, WatermarkWidget.5f + this.LambdaFn15.a(), 0.15f * this.X.a(), (char)var20_15, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var21_16, 0.0f, (int)GuiUtil24.b("m", (int)30799, (long)(4589093552310288493L ^ a)), null);
                v20 /* !! */  = (float)var28_20;
lbl172:
                // WatermarkWidget sources

                if (a > 0L) {
                    if (v20 /* !! */  == false) break block44;
                    v20 /* !! */  = 5;
                }
                ReflectionInterop.a("A", (Object)new int[v20 /* !! */ ], (long)-3501833555827225379L, (long)a);
            }
            catch (NumberFormatException v25) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void L(double mouseX, double mouseY, long a) {
        block32: {
            block33: {
                block34: {
                    block30: {
                        block29: {
                            block31: {
                                block28: {
                                    block26: {
                                        block25: {
                                            block27: {
                                                block24: {
                                                    EnumHolder135 = a = GuiUtil24.a ^ a;
                                                    var7_4 = EnumHolder135 ^ 52726482648990L;
                                                    var9_5 = EnumHolder135 ^ 25701922906095L;
                                                    var12_6 = this.F + this.f - 20.0f;
                                                    var11_7 = ReflectionInterop.a("A", (long)6179998738899249203L, (long)a);
                                                    try {
                                                        try {
                                                            cfr_temp_0 = mouseX - (double)(this.F + this.f - 7.0f);
                                                            Proxy = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            if (var11_7 != false) break block24;
                                                            if (Proxy > 0) break block25;
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_tempFixall = (double)var12_6 - mouseX;
                                                        Proxy = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException Internal36) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var11_7 != false) break block26;
                                                        if (Proxy > 0) break block27;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    Proxy = (double)true;
                                                    break block26;
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            Proxy = (double)false;
                                            break block26;
                                        }
                                        Proxy = (double)false;
                                    }
                                    if (Proxy == false) break block32;
                                    var12_6 = this.M;
                                    try {
                                        try {
                                            cfr_temp_2 = mouseY - (double)(this.M + 11.0f);
                                            EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                            ReflectionUtil157 = var11_7;
                                            if (a > 0L) {
                                                if (ReflectionUtil157 != false) break block28;
                                                if (EnumHolder137 > 0) break block29;
                                            }
                                            ** GOTO lbl74
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_3 = (double)var12_6 - mouseY;
                                        EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        ReflectionUtil157 = var11_7;
lbl74:
                                        // WatermarkWidget sources

                                        if (ReflectionUtil157 != false) break block30;
                                        if (EnumHolder137 > 0) break block31;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder137 = (double)true;
                                    break block30;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder137 = (double)false;
                            break block30;
                        }
                        EnumHolder137 = (double)false;
                    }
                    try {
                        try {
                            if (EnumHolder137 == false) break block32;
                            v12 = this.u;
                            v13 = this.u.O(var9_5);
                            if (var11_7 != false) break block33;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                        if (v13) break block34;
                    }
                    catch (NumberFormatException v15) {
                        throw new NumberFormatException();
                    }
                    v13 = true;
                    break block33;
                }
                v13 = false;
            }
            v12.r(var7_4, v13);
        }
        try {
            if (a > 0L && ReflectionInterop.a("A", (long)6183031776440963236L, (long)a) == null) {
                ReflectionInterop.a("A", (int)(++var11_7), (long)6127691838025753387L, (long)a);
            }
        }
        catch (NumberFormatException v16) {
            throw new NumberFormatException();
        }
    }

    public static void F(int n10) {
        c = n10;
    }

    public static int u() {
        return c;
    }

    public static int J() {
        int n10 = GuiUtil24.u();
        try {
            if (n10 == 0) {
                return 13;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw GuiUtil24.a(numberFormatException);
        }
        return 0;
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
                                GuiUtil24.a = KeyCombiner.a(7808345200126070456L, 6350979945720071644L, MethodHandles.lookup().lookupClass()).a(30308687991265L);
                                var31 = GuiUtil24.a ^ 118284351251134L;
                                GuiUtil24.e = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (int)0, (long)-6726435742723730300L, (long)var31);
                                var22Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var31 >>> 56);
                                for (var23_2 = 1; var23_2 < 8; ++var23_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var23_2] = (byte)(var31 << var23_2 * 8 >>> 56);
                                }
                                var22Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var29_3 = new String[5];
                                var27_4 = 0;
                                var26_5 = "\u0017`\u00d2\u007fr\u00c4l\u001b)\u00ec\u0089\u00a8\u00b1\u00f1.s\u0010i\u00a3\u008e\\c\u00a1-,\u009dz3\u00c1j\u00a5'\n\u0010h\u00c1\u008d\u00e0\u009fTR\u0017\u0093\u00c6\u0012\u001b\u00b4\u00c6$m";
                                var28_6 = "\u0017`\u00d2\u007fr\u00c4l\u001b)\u00ec\u0089\u00a8\u00b1\u00f1.s\u0010i\u00a3\u008e\\c\u00a1-,\u009dz3\u00c1j\u00a5'\n\u0010h\u00c1\u008d\u00e0\u009fTR\u0017\u0093\u00c6\u0012\u001b\u00b4\u00c6$m".length();
                                var25_7 = 16;
                                var24_8 = -1;
lbl21:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var24_8;
                                    ReflectionUtil156 = var26_5.substring(Internal36, Internal36 + var25_7);
                                    EnumHolder136 = -1;
                                    break block21;
                                    break;
                                }
lbl26:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = GuiUtil24.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    var26_5 = "'\u00d8b5V\u00da\u00a7\u0098 I\u000e\u00cb\u0014A\u00cf\u00e4\u00fe\u00ad0|PEx- \u00f7\u00b0\u00d7\u00a4\u0085b0\u00f2\u0014\u00ea\u00ea'\u00f2\u00d16\u00f0Z\u00f0\u0098\u00dd\u0001\u0011O.\u00e3o\u00b9\u00a7\u00ac!\u00b7\u0087";
                                    var28_6 = "'\u00d8b5V\u00da\u00a7\u0098 I\u000e\u00cb\u0014A\u00cf\u00e4\u00fe\u00ad0|PEx- \u00f7\u00b0\u00d7\u00a4\u0085b0\u00f2\u0014\u00ea\u00ea'\u00f2\u00d16\u00f0Z\u00f0\u0098\u00dd\u0001\u0011O.\u00e3o\u00b9\u00a7\u00ac!\u00b7\u0087".length();
                                    var25_7 = 24;
                                    var24_8 = -1;
lbl35:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var24_8;
                                        ReflectionUtil156 = var26_5.substring(EnumHolder137, EnumHolder137 + var25_7);
                                        EnumHolder136 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl40:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = GuiUtil24.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_9 = var22Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                        GuiUtil24.b = var29_3;
                        GuiUtil24.d = new String[5];
                        GuiUtil24.i = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var31 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var31 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[5];
                        var14_13 = 0;
                        var15_14 = "\u00b0y\u0003\u0006~\u00a2\u00e3/\u001f\u0013\u00ce\u0014\u00d4\u00fbMk\u00b8\u00ea\u00ad\u00can\u0006G\b";
                        var16_15 = "\u00b0y\u0003\u0006~\u00a2\u00e3/\u001f\u0013\u00ce\u0014\u00d4\u00fbMk\u00b8\u00ea\u00ad\u00can\u0006G\b".length();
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
lbl79:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u009e\u00dc\u00d3\u00bcsly\u0096\u001bI<\u0092Z\u00ba&\u00cd";
                            var16_15 = "\u009e\u00dc\u00d3\u00bcsly\u0096\u001bI<\u0092Z\u00ba&\u00cd".length();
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
lbl92:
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
lbl105:
                        // 1 sources

                        ** continue;
                    }
                }
                GuiUtil24.g = var17_12;
                GuiUtil24.h = new Integer[5];
                GuiUtil24.m = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var31 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var31 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[WatermarkWidget];
                var3_23 = 0;
                var4_24 = "\u00e9\u0003\u0010Mb\u00a5b\u00c5\u009aaOu\u00c0\u00f3#\u00fa";
                var5_25 = "\u00e9\u0003\u0010Mb\u00a5b\u00c5\u009aaOu\u00c0\u00f3#\u00fa".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl127:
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
        GuiUtil24.j = var6_22;
        GuiUtil24.l = new Long[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6866;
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
                throw new RuntimeException("su/catlean/GuiUtil24", exception);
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
            GuiUtil24.d[n11] = GuiUtil24.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil24.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3668;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil24", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil24.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil24.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x570E;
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
                throw new RuntimeException("su/catlean/GuiUtil24", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiUtil24.l[n11] = l13;
        }
        return l[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiUtil24.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil24.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil24.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil24.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

