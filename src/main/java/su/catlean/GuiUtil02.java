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
import java.util.ArrayList;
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
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ModuleElement;
import su.catlean.ReflectionUtil25;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.Comparator08;
import su.catlean.KeyCombiner;
import su.catlean.SettingGroup;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil02
extends GuiComponent {
    @NotNull
    private final SettingBase R;
    @NotNull
    private final ModuleElement F;
    @NotNull
    private final ClickGuiState I;
    @NotNull
    private final Icon E;
    @NotNull
    private List V;
    private float Q;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long l;

    public GuiUtil02(@NotNull SettingBase setting, byte a10, int a11, int a12, @NotNull ModuleElement module) {
        block7: {
            long l10;
            long l11 = l10 = ((long)a10 << 56 | (long)a11 << 32 >>> 8 | (long)a12 << 40 >>> 40) ^ a;
            long l12 = l11 ^ 0x5FC71032CCFDL;
            long l13 = l11 ^ 0x25A74128D319L;
            long l14 = l11 ^ 0x16EA81F02010L;
            long l15 = l11 ^ 0x73D96C77F799L;
            long l16 = l15 >>> 16;
            int n10 = (int)(l15 << 48 >>> 48);
            long l17 = l11 ^ 0x382ABFA28BE2L;
            long l18 = l11 ^ 0x536181624A7BL;
            int n11 = (int)(l18 >>> 48);
            int n12 = (int)(l18 << 16 >>> 48);
            int n13 = (int)(l18 << 32 >>> 32);
            Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil02.a("l", (int)10074, (long)(0x2C6E0AA98A8F586L ^ l10))));
            Intrinsics.checkNotNullParameter(module, (String)((Object)GuiUtil02.a("l", (int)8396, (long)(0x2E033B0A1A0DF216L ^ l10))));
            super(l14, setting);
            this.R = setting;
            this.F = module;
            this.I = new ClickGuiState(Easing.OUT_QUINT, l, (short)n11, (short)n12, n13);
            this.E = new Icon((String)((Object)GuiUtil02.a("l", (int)9378, (long)(0x442A1550D27C7679L ^ l10))), l13, (int)GuiUtil02.b("i", (int)17147, (long)(0x11904833F6046251L ^ l10)), (int)GuiUtil02.b("i", (int)18158, (long)(0x440D05484F6FE64BL ^ l10)));
            this.V = new ArrayList();
            if (((SettingGroup)this.t().B()).V() == EnumHolder108.BOOLS) {
                Object object;
                float f10 = 0.0f;
                f10 = WatermarkWidget.0f;
                Iterable iterable = this.F.x().B();
                boolean bl2 = false;
                Iterable iterable2 = iterable;
                Collection collectioPhaseWidget = new ArrayList();
                boolean bl3 = false;
                Iterator iterator2 = iterable2.iterator();
                while (iterator2.hasNext()) {
                    object = iterator2.next();
                    SettingBase zf2 = (SettingBase)object;
                    boolean bl4 = false;
                    if (a12 > 0) {
                        boolean bl5 = Intrinsics.areEqual(zf2.s(), this.t().B());
                        if (a11 > 0) {
                            if (!bl5) continue;
                            bl5 = collectioPhaseWidget.add(object);
                        }
                        if (a11 >= 0) continue;
                        break;
                    }
                    break block7;
                }
                List list = (List)collectioPhaseWidget;
                iterable = list;
                bl2 = false;
                iterable = CollectionsKt.sortedWith(iterable, new Comparator08());
                bl2 = false;
                for (Collection collectioPhaseWidget : iterable) {
                    SettingBase zf3 = (SettingBase)((Object)collectioPhaseWidget);
                    boolean bl6 = false;
                    object = zf3.m();
                    float f11 = ReflectionUtil61.X(l12).e(l17, (String)object) + 6.0f;
                    if (a11 < 0) break;
                    float f12 = f10 + f11 - (this.L() - 10.0f);
                    float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                    if (a10 >= 0) {
                        if (f13 > 0) {
                            this.Q += 12.0f;
                            f10 = WatermarkWidget.0f;
                        }
                        char c10 = (char)n10;
                        Intrinsics.checkNotNull(zf3, (String)((Object)GuiUtil02.a("l", (int)13148, (long)(0x15592D8167C06181L ^ l10))));
                        f13 = (float)this.V.add(new ReflectionUtil25(f10, this.Q, l16, c10, f11, zf3, null, (int)GuiUtil02.b("i", (int)7909, (long)(0x8BBD3F766963E41L ^ l10)), null));
                    }
                    f10 += f11 + WatermarkWidget.0f;
                    if (a11 >= 0) continue;
                    break;
                }
            }
        }
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.R;
    }

    @NotNull
    public final ModuleElement g() {
        return this.F;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block52: {
            block39: {
                block40: {
                    EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                    Proxy = EnumHolder135 ^ 7012679101613L;
                    var10_8 = (int)(Proxy >>> 48);
                    var11_9 = (int)(Proxy << 16 >>> 48);
                    var12_10 = (int)(Proxy << 32 >>> 32);
                    var13_11 = EnumHolder135 ^ 101429269061261L;
                    var15_12 = EnumHolder135 ^ 41482576984206L;
                    var17_13 = EnumHolder135 ^ 121244252992344L;
                    var19_14 = EnumHolder135 ^ 19584948679732L;
                    ShaderManager = EnumHolder135 ^ 79107673658893L;
                    var21_15 = (int)(ShaderManager >>> 32);
                    var22_16 = (int)(ShaderManager << 32 >>> 48);
                    var23_17 = (int)(ShaderManager << 48 >>> 48);
                    var24_18 = EnumHolder135 ^ 106132313959200L;
                    Internal36 = EnumHolder135 ^ 106158264724385L;
                    var26_19 = (int)(Internal36 >>> 48);
                    var27_20 = (int)(Internal36 << 16 >>> 48);
                    var28_21 = (int)(Internal36 << 32 >>> 32);
                    var29_22 = EnumHolder135 ^ 57348605602288L;
                    var31_23 = EnumHolder135 ^ 34033637191648L;
                    ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil02.a("l", (int)21217, (long)(3412166140932636570L ^ var8_7)));
                    var33_24 = ReflectionUtil156;
                    try {
                        EnumHolder136 = this;
                        if (var33_24 != null) break block39;
                        if (((SettingGroup)EnumHolder136.t().B()).V() == EnumHolder108.BOOLS) {
                        }
                        ** GOTO lbl205
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    ReflectionUtil157 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                    RenderUtil08 = context.getMatrices();
                    Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiUtil02.a("l", (int)11875, (long)(8963692237739475737L ^ var8_7)));
                    LambdaFn10.X(ReflectionUtil157, RenderUtil08, this.t().m(), this.i(), this.R() - 1.0f, ColorPalette.I.M(), false, 0, (int)GuiUtil02.b("i", (int)30213, (long)(7655542883130501376L ^ var8_7)), var24_18, null);
                    this.H(this.Q + 26.0f);
                    var34_25 = this.V;
                    var35_27 = false;
                    for (T var37_30 : var34_25) {
                        block51: {
                            block49: {
                                block48: {
                                    block50: {
                                        block47: {
                                            block45: {
                                                block44: {
                                                    block46: {
                                                        block43: {
                                                            block42: {
                                                                block41: {
                                                                    var38_31 = (ReflectionUtil25)var37_30;
                                                                    var39_32 = false;
                                                                    try {
                                                                        try {
                                                                            ItemUtil10 = var33_24;
                                                                            if (a > '\u0000') {
                                                                                if (ItemUtil10 != null) break block40;
                                                                                v10 = var38_31.E();
                                                                                if (!((Boolean)var38_31.P().B()).booleanValue()) break block41;
                                                                            }
                                                                            ** GOTO lbl204
                                                                        }
                                                                        catch (NumberFormatException v11) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v12 = 1.0f;
                                                                        break block42;
                                                                    }
                                                                    catch (NumberFormatException v13) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v12 = 0.0f;
                                                            }
                                                            v10.j(v12, var13_11);
                                                            var40_33 = RenderUtil.E.c(var19_14, ColorPalette.I.a(), ColorPalette.I.U(), var38_31.E().a()).brighter();
                                                            var41_34 = RenderUtil.E.c(var19_14, ColorPalette.I.p(), ColorPalette.I.V(), var38_31.E().a()).brighter();
                                                            v14 = context.getMatrices();
                                                            Intrinsics.checkNotNullExpressionValue(v14, (String)GuiUtil02.a("l", (int)3689, (long)(1340039888807584533L ^ var8_7)));
                                                            v15 = this.i() + var38_31.c();
                                                            v16 = this.R() + var38_31.Y() + 13.0f;
                                                            v17 = var38_31.w();
                                                            v18 = (char)var22_16;
                                                            Intrinsics.checkNotNull(var40_33);
                                                            Intrinsics.checkNotNull(var41_34);
                                                            ReflectionUtil02.M(v14, v15, v16, v17, 10.0f, WatermarkWidget.0f, var21_15, WatermarkWidget.5f, 0.8f, v18, 1.0f, var40_33, var41_34, 0.0f, 0.0f, (short)var23_17, 0.0f, (int)GuiUtil02.b("i", (int)24067, (long)(7410507210490888448L ^ var8_7)), null);
                                                            ReflectionUtil61.X(var17_13).R(context, var38_31.P().m(), this.i() + var38_31.c() + var38_31.w() / WatermarkWidget.0f - 1.0f, this.R() - 1.0f + var38_31.Y() + 18.0f, var31_23, ColorPalette.I.M());
                                                            var42_35 = this.i() + var38_31.c() + 1.0f;
                                                            var43_36 = this.i() + var38_31.c() + 1.0f + var38_31.w();
                                                            var44_37 = mouseX;
                                                            try {
                                                                try {
                                                                    v19 = var42_35 == var44_37 ? 0 : (var42_35 < var44_37 ? -1 : 1);
                                                                    v20 = var33_24;
                                                                    if (a > 0L) {
                                                                        if (v20 != null) break block43;
                                                                        if (v19 > 0) break block44;
                                                                    }
                                                                    ** GOTO lbl112
                                                                }
                                                                catch (NumberFormatException v21) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v19 = var44_37 == var43_36 ? 0 : (var44_37 < var43_36 ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException v22) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                v20 = var33_24;
lbl112:
                                                                // WatermarkWidget sources

                                                                if (v20 != null) break block45;
                                                                if (v19 > 0) break block46;
                                                            }
                                                            catch (NumberFormatException v23) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v19 = (float)true;
                                                            break block45;
                                                        }
                                                        catch (NumberFormatException v24) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v19 = (float)false;
                                                    break block45;
                                                }
                                                v19 = (float)false;
                                            }
                                            if (v19 == false) break block51;
                                            var42_35 = this.R() - 1.0f + var38_31.Y() + 14.0f;
                                            var43_36 = this.R() + var38_31.Y() + 23.0f;
                                            var44_37 = mouseY;
                                            try {
                                                try {
                                                    v25 = var42_35 == var44_37 ? 0 : (var42_35 < var44_37 ? -1 : 1);
                                                    v26 = var33_24;
                                                    if (a > 0L) {
                                                        if (v26 != null) break block47;
                                                        if (v25 > 0) break block48;
                                                    }
                                                    ** GOTO lbl158
                                                }
                                                catch (NumberFormatException v27) {
                                                    throw new NumberFormatException();
                                                }
                                                v25 = var44_37 == var43_36 ? 0 : (var44_37 < var43_36 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v28) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v26 = var33_24;
lbl158:
                                                // WatermarkWidget sources

                                                if (v26 != null) break block49;
                                                if (v25 > 0) break block50;
                                            }
                                            catch (NumberFormatException v29) {
                                                throw new NumberFormatException();
                                            }
                                            v25 = (float)true;
                                            break block49;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v25 = (float)false;
                                    break block49;
                                }
                                v25 = (float)false;
                            }
                            try {
                                try {
                                    if (a > 0L) {
                                        if (v25 == false) break block51;
                                        v25 = GLFW.glfwGetPlatform();
                                    }
                                    if (v25 == GuiUtil02.b("i", (int)15477, (long)(4167806380130771827L ^ var8_7))) break block51;
                                }
                                catch (NumberFormatException v31) {
                                    throw new NumberFormatException();
                                }
                                GLFW.glfwSetCursor((long)Mc.H((short)var26_19, (short)var27_20, var28_21).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil02.b("i", (int)704, (long)(2674613442605227468L ^ var8_7))));
                                ClickGuiScreen.D.k(false);
                            }
                            catch (NumberFormatException v32) {
                                throw new NumberFormatException();
                            }
                        }
                        if (var33_24 == null) continue;
                        break;
                    }
                    if (a > 0L) {
                        // empty if block
                    }
                }
                try {
                    ItemUtil10 = var33_24;
lbl204:
                    // WatermarkWidget sources

                    if (ItemUtil10 == null) break block52;
lbl205:
                    // WatermarkWidget sources

                    EnumHolder136 = this;
                }
                catch (NumberFormatException v33) {
                    throw new NumberFormatException();
                }
            }
            try {
                v34 = EnumHolder136.I;
                v35 = ((SettingGroup)this.t().B()).C() != false ? 1.0f : 0.0f;
            }
            catch (NumberFormatException v36) {
                throw new NumberFormatException();
            }
            try {
                v34.j(v35, var13_11);
                v37 = this.F.n(var29_22, (SettingGroup)this.t().B());
                v38 = ((SettingGroup)this.t().B()).C() != false ? 1.0f : 0.0f;
            }
            catch (NumberFormatException v39) {
                throw new NumberFormatException();
            }
            var34_26 = v37 + v38;
            var35_28 = this.I.a() * (float)WatermarkWidget;
            this.H(13.0f);
            v40 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v40, (String)GuiUtil02.a("l", (int)3689, (long)(1340039888807584533L ^ var8_7)));
            ReflectionUtil02.M(v40, this.i() - var35_28, this.R() - 1.0f, this.L() - 7.0f + var35_28 * (float)WatermarkWidget, var34_26, 3.0f, var21_15, WatermarkWidget.5f, this.I.a() / WatermarkWidget.0f, (char)var22_16, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var23_17, 0.0f, (int)GuiUtil02.b("i", (int)15497, (long)(8590488507598578571L ^ var8_7)), null);
            v41 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
            v42 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v42, (String)GuiUtil02.a("l", (int)3689, (long)(1340039888807584533L ^ var8_7)));
            LambdaFn10.X(v41, v42, this.t().m(), this.i() + 3.0f, this.R() - 1.0f, ColorPalette.I.M(), false, 0, (int)GuiUtil02.b("i", (int)24086, (long)(3239716279417389330L ^ var8_7)), var24_18, null);
            v43 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v43, (String)GuiUtil02.a("l", (int)3689, (long)(1340039888807584533L ^ var8_7)));
            Icon.J(this.E, (Matrix3x2f)v43, (double)(this.i() + this.L()) - 18.0, (double)this.R() - 1.0, 0.0f, 0.0f, ColorPalette.I.M(), null, 0.0f, var15_12, (int)GuiUtil02.b("i", (int)22225, (long)(7301425944471652828L ^ var8_7)), null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block67: {
            block76: {
                block77: {
                    block74: {
                        block73: {
                            block75: {
                                block72: {
                                    block70: {
                                        block69: {
                                            block71: {
                                                block68: {
                                                    block54: {
                                                        block55: {
                                                            var8_5 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                            try {
                                                                EnumHolder135 = this;
                                                                if (a > 0L) {
                                                                    if (var8_5 != null) break block54;
                                                                    EnumHolder135 = EnumHolder135.t().B();
                                                                }
                                                                if (((SettingGroup)EnumHolder135).V() == EnumHolder108.BOOLS) {
                                                                }
                                                                ** GOTO lbl154
                                                            }
                                                            catch (NumberFormatException Proxy) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var9_6 = this.V;
                                                            var10_8 = false;
                                                            for (T var12_10 : var9_6) {
                                                                block64: {
                                                                    block65: {
                                                                        block66: {
                                                                            block62: {
                                                                                block61: {
                                                                                    block63: {
                                                                                        block60: {
                                                                                            block58: {
                                                                                                block57: {
                                                                                                    block59: {
                                                                                                        block56: {
                                                                                                            var13_11 = (ReflectionUtil25)var12_10;
                                                                                                            var14_12 = false;
                                                                                                            var15_13 = this.i() + var13_11.c();
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        ShaderManager = var8_5;
                                                                                                                        if (a <= 0L) ** GOTO lbl153
                                                                                                                        if (ShaderManager != null) break block55;
                                                                                                                        cfr_temp_0 = mouseX - (double)(this.i() + var13_11.c() + var13_11.w());
                                                                                                                        Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                        ReflectionUtil156 = var8_5;
                                                                                                                        if (a >= 0L) {
                                                                                                                            if (ReflectionUtil156 != null) break block56;
                                                                                                                        }
                                                                                                                        ** GOTO lbl54
                                                                                                                    }
                                                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    if (Internal36 > 0) break block57;
                                                                                                                }
                                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                cfr_tempFixall = (double)var15_13 - mouseX;
                                                                                                                Internal36 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                            }
                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                ReflectionUtil156 = var8_5;
lbl54:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (ReflectionUtil156 != null) break block58;
                                                                                                                if (Internal36 > 0) break block59;
                                                                                                            }
                                                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            Internal36 = (double)true;
                                                                                                            break block58;
                                                                                                        }
                                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    Internal36 = (double)false;
                                                                                                    break block58;
                                                                                                }
                                                                                                Internal36 = (double)false;
                                                                                            }
                                                                                            if (Internal36 == false) break block64;
                                                                                            var15_13 = this.R() - 1.0f + var13_11.Y() + 14.0f;
                                                                                            try {
                                                                                                try {
                                                                                                    cfr_temp_2 = mouseY - (double)(this.R() + var13_11.Y() + 23.0f);
                                                                                                    v10 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                                    v11 = var8_5;
                                                                                                    if (a > 0L) {
                                                                                                        if (v11 != null) break block60;
                                                                                                        if (v10 > 0) break block61;
                                                                                                    }
                                                                                                    ** GOTO lbl100
                                                                                                }
                                                                                                catch (NumberFormatException v12) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                cfr_temp_3 = (double)var15_13 - mouseY;
                                                                                                v10 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                            }
                                                                                            catch (NumberFormatException v13) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v11 = var8_5;
lbl100:
                                                                                                // WatermarkWidget sources

                                                                                                if (v11 != null) break block62;
                                                                                                if (v10 > 0) break block63;
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v10 = (double)true;
                                                                                            break block62;
                                                                                        }
                                                                                        catch (NumberFormatException v15) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v10 = (double)false;
                                                                                    break block62;
                                                                                }
                                                                                v10 = (double)false;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (v10 == false) break block64;
                                                                                    v16 = var13_11.P();
                                                                                    v17 = (Boolean)var13_11.P().B();
                                                                                    if (var8_5 != null) break block65;
                                                                                }
                                                                                catch (NumberFormatException v18) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (v17) break block66;
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v17 = true;
                                                                            break block65;
                                                                        }
                                                                        v17 = false;
                                                                    }
                                                                    v16.v(v17);
                                                                }
                                                                if (var8_5 == null) continue;
                                                                break;
                                                            }
                                                            if (a > 0L) {
                                                                // empty if block
                                                            }
                                                        }
                                                        try {
                                                            ShaderManager = var8_5;
lbl153:
                                                            // WatermarkWidget sources

                                                            if (ShaderManager == null) break block67;
lbl154:
                                                            // WatermarkWidget sources

                                                            v20 = this;
                                                        }
                                                        catch (NumberFormatException v21) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    var9_7 = v20.i();
                                                    try {
                                                        try {
                                                            cfr_temp_4 = mouseX - (double)(this.i() + (this.L() - (float)GuiUtil02.b("i", (int)30979, (long)(3797899790586655523L ^ a))));
                                                            v22 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                            v23 = var8_5;
                                                            if (a >= 0L) {
                                                                if (v23 != null) break block68;
                                                                if (v22 > 0) break block69;
                                                            }
                                                            ** GOTO lbl187
                                                        }
                                                        catch (NumberFormatException v24) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_temp_5 = (double)var9_7 - mouseX;
                                                        v22 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v25) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v23 = var8_5;
lbl187:
                                                        // WatermarkWidget sources

                                                        if (v23 != null) break block70;
                                                        if (v22 > 0) break block71;
                                                    }
                                                    catch (NumberFormatException v26) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v22 = (double)true;
                                                    break block70;
                                                }
                                                catch (NumberFormatException v27) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v22 = (double)false;
                                            break block70;
                                        }
                                        v22 = (double)false;
                                    }
                                    if (v22 == false) break block67;
                                    var9_7 = this.R();
                                    try {
                                        try {
                                            cfr_temp_6 = mouseY - (double)(this.R() + 13.0f);
                                            v28 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                            v29 = var8_5;
                                            if (a >= 0L) {
                                                if (v29 != null) break block72;
                                                if (v28 > 0) break block73;
                                            }
                                            ** GOTO lbl233
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_7 = (double)var9_7 - mouseY;
                                        v28 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v31) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v29 = var8_5;
lbl233:
                                        // WatermarkWidget sources

                                        if (v29 != null) break block74;
                                        if (v28 > 0) break block75;
                                    }
                                    catch (NumberFormatException v32) {
                                        throw new NumberFormatException();
                                    }
                                    v28 = (double)true;
                                    break block74;
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                            }
                            v28 = (double)false;
                            break block74;
                        }
                        v28 = (double)false;
                    }
                    try {
                        try {
                            if (v28 == false) break block67;
                            v34 = (SettingGroup)this.t().B();
                            v35 = ((SettingGroup)this.t().B()).C();
                            if (var8_5 != null) break block76;
                        }
                        catch (NumberFormatException v36) {
                            throw new NumberFormatException();
                        }
                        if (v35) break block77;
                    }
                    catch (NumberFormatException v37) {
                        throw new NumberFormatException();
                    }
                    v35 = true;
                    break block76;
                }
                v35 = false;
            }
            v34.n(v35);
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
    }

    @Override
    public void Z(long a10, int key) {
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
                            GuiUtil02.a = KeyCombiner.a(-2581735405559300801L, 7338111181850426536L, MethodHandles.lookup().lookupClass()).a(29679284874600L);
                            GuiUtil02.h = new HashMap<K, V>(13);
                            var16 = GuiUtil02.a ^ 125485449787427L;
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
                            var25_3 = new String[7];
                            var23_4 = 0;
                            var22_5 = "\u00bb\u00f4\u009a\u00af\u0010\u00de\u00d4\u00dfE\u00c3=\u0090\u00a6\u0001)\u009f\u008a\u00b3\u0006\u0080\u00c5Y'C8\u0012\u0019\u009ai\u00c3\u00b8\u008f\u0010\u00c8\u00f4\t\f@)<\u0018\u00b7Z\u001f\u0004\u001c\u0018\u00a1<\u0088\u00be4\u00deo\u0082!\u0095\u001b\u0017L\u00d9\u00b5\u00cb|ct\u00ad\u001f\u0081_+JR&\u00d1\u00f6\u00e0X\u0096\u0081\u00cf\u00d6\u00a6w\u00fbw<\u001aS\u00a64d\u00cb}-L8U:\u00d9&k\u00a9>$\u00fa\u0089\u008a\u00c7q\u00af\u008a\u00f5\u00b6\u0088\u0018\u008a=8\u001a\u00d3P\u000fc\u0012z)\u0002\u00e8U\u000fX\u00a2\u00f8\u00ab6\u009fW\u00a46B8\u0006\u00aa\u00ee\u0092POP\u00e9\u00ec\u0086x\u00897A\u008e\u00bc\u00e82DM\u0080\u0082\u00ae\u00d9*\u00d8H\u00d2\u0099\u0006\u00c69\u00be>~\u00b2\u00d5\u00f2\u00a1\u001e\u00b1?n%\u0010-\u00aa\u0087l9\u0016=\u00fd\u00f0\u00be\u00dc\u00cb\u00c9\u0001\u00fb\u0010\u0010\u00e0\u00c8.u\u00b8\u00eb\u00eb\u0007e\u00ed\u00d5\u001f\u00d2\u00e5b\u0012";
                            var24_6 = "\u00bb\u00f4\u009a\u00af\u0010\u00de\u00d4\u00dfE\u00c3=\u0090\u00a6\u0001)\u009f\u008a\u00b3\u0006\u0080\u00c5Y'C8\u0012\u0019\u009ai\u00c3\u00b8\u008f\u0010\u00c8\u00f4\t\f@)<\u0018\u00b7Z\u001f\u0004\u001c\u0018\u00a1<\u0088\u00be4\u00deo\u0082!\u0095\u001b\u0017L\u00d9\u00b5\u00cb|ct\u00ad\u001f\u0081_+JR&\u00d1\u00f6\u00e0X\u0096\u0081\u00cf\u00d6\u00a6w\u00fbw<\u001aS\u00a64d\u00cb}-L8U:\u00d9&k\u00a9>$\u00fa\u0089\u008a\u00c7q\u00af\u008a\u00f5\u00b6\u0088\u0018\u008a=8\u001a\u00d3P\u000fc\u0012z)\u0002\u00e8U\u000fX\u00a2\u00f8\u00ab6\u009fW\u00a46B8\u0006\u00aa\u00ee\u0092POP\u00e9\u00ec\u0086x\u00897A\u008e\u00bc\u00e82DM\u0080\u0082\u00ae\u00d9*\u00d8H\u00d2\u0099\u0006\u00c69\u00be>~\u00b2\u00d5\u00f2\u00a1\u001e\u00b1?n%\u0010-\u00aa\u0087l9\u0016=\u00fd\u00f0\u00be\u00dc\u00cb\u00c9\u0001\u00fb\u0010\u0010\u00e0\u00c8.u\u00b8\u00eb\u00eb\u0007e\u00ed\u00d5\u001f\u00d2\u00e5b\u0012".length();
                            var21_7 = 32;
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
                                var25_3[var23_4++] = GuiUtil02.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "2O\u008a-\u009d\u00ff1wl\u0097\u00f1\u00a2\u00efV# \u0018\u00e4\u00cf\u00a0\u00b0\u00fc\u00c6\u00ed\u00ec\u00c7\u0007h\u00cf\u00b6\u00a1\u00ab\u0082s\u0010r\u00f9\u00fd`G\u00cd";
                                var24_6 = "2O\u008a-\u009d\u00ff1wl\u0097\u00f1\u00a2\u00efV# \u0018\u00e4\u00cf\u00a0\u00b0\u00fc\u00c6\u00ed\u00ec\u00c7\u0007h\u00cf\u00b6\u00a1\u00ab\u0082s\u0010r\u00f9\u00fd`G\u00cd".length();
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
                                var25_3[var23_4++] = GuiUtil02.b(var26_9).intern();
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
                    GuiUtil02.c = var25_3;
                    GuiUtil02.g = new String[7];
                    GuiUtil02.k = new HashMap<K, V>(13);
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
                    var11_12 = new long[11];
                    var8_13 = 0;
                    var9_14 = "S>\u009ap\u00d8\u00ab^\u00c5\u008c\u00c9\u00cc>[\u0095\u00cfY\u00bc\u00c4\u000b\b\u0019x\u00a0\u009e\u00b8y\u0005w\u001e\b\u00e8E!\u00dd\u00bd\u00ad\u0080s=\u00c6\u00bcPe.&\u00cc\u009e\u009d\u00a4\u00c4\u00e1y\u008319\u00a6)(Q$'\u0081\u00cfQn\u00d1C\u0000p\u000e0\u00b0";
                    var10_15 = "S>\u009ap\u00d8\u00ab^\u00c5\u008c\u00c9\u00cc>[\u0095\u00cfY\u00bc\u00c4\u000b\b\u0019x\u00a0\u009e\u00b8y\u0005w\u001e\b\u00e8E!\u00dd\u00bd\u00ad\u0080s=\u00c6\u00bcPe.&\u00cc\u009e\u009d\u00a4\u00c4\u00e1y\u008319\u00a6)(Q$'\u0081\u00cfQn\u00d1C\u0000p\u000e0\u00b0".length();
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
                        var9_14 = "\u0002\u00ea|\u00e0\u00f2\u00bb\u00e1\u00e7J\u00ab\u00d2\u001f\u00c0\u00079\u0082";
                        var10_15 = "\u0002\u00ea|\u00e0\u00f2\u00bb\u00e1\u00e7J\u00ab\u00d2\u001f\u00c0\u00079\u0082".length();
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
            GuiUtil02.i = var11_12;
            GuiUtil02.j = new Integer[11];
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
        var2_22 = 3876608599931688174L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil02.l = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3402;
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
                throw new RuntimeException("su/catlean/GuiUtil02", exception);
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
            GuiUtil02.g[n11] = GuiUtil02.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x467D;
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
                throw new RuntimeException("su/catlean/GuiUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil02.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

