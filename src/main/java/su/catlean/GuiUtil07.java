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
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil07
extends GuiComponent {
    @NotNull
    private final SettingBase V;
    @NotNull
    private final ClickGuiState N;
    @NotNull
    private final ClickGuiState h;
    @NotNull
    private final Icon l;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map m;
    private static final long[] n;
    private static final Long[] o;
    private static final Map p;

    public GuiUtil07(long a10, @NotNull SettingBase setting) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x688C6815040CL;
        long l12 = l10 ^ 0x5BC1A8CDF705L;
        long l13 = l10 ^ 0x1E4AA85F9D6EL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil07.a("m", (int)21650, (long)(0x2CAF3DB61CA3F82CL ^ a10))));
        super(l12, setting);
        this.V = setting;
        this.N = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil07.c("y", (int)20319, (long)(0x309A33576F75C06FL ^ a10)), (short)n10, (short)n11, n12);
        this.h = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil07.c("y", (int)26465, (long)(0x3F8B9619D548E850L ^ a10)), (short)n10, (short)n11, n12);
        this.l = new Icon((String)((Object)GuiUtil07.a("m", (int)1619, (long)(0x469D857DBCDC2AEEL ^ a10))), l11, (int)GuiUtil07.b("j", (int)23534, (long)(0x6769FEE1203CE9C0L ^ a10)), (int)GuiUtil07.b("j", (int)4, (long)(0x54F97308A6A5B228L ^ a10)));
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.V;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block71: {
            block69: {
                block68: {
                    block70: {
                        block67: {
                            block65: {
                                block64: {
                                    block66: {
                                        block63: {
                                            block61: {
                                                block62: {
                                                    block60: {
                                                        block59: {
                                                            block57: {
                                                                block56: {
                                                                    block58: {
                                                                        block55: {
                                                                            block53: {
                                                                                block52: {
                                                                                    block54: {
                                                                                        block51: {
                                                                                            EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                                                                            var10_8 = EnumHolder135 ^ 101429269061261L;
                                                                                            var12_9 = EnumHolder135 ^ 41482576984206L;
                                                                                            Proxy = EnumHolder135 ^ 7012679101613L;
                                                                                            var14_10 = (int)(Proxy >>> 48);
                                                                                            var15_11 = (int)(Proxy << 16 >>> 48);
                                                                                            var16_12 = (int)(Proxy << 32 >>> 32);
                                                                                            var17_13 = EnumHolder135 ^ 13629749432175L;
                                                                                            ShaderManager = EnumHolder135 ^ 79107673658893L;
                                                                                            var19_14 = (int)(ShaderManager >>> 32);
                                                                                            var20_15 = (int)(ShaderManager << 32 >>> 48);
                                                                                            var21_16 = (int)(ShaderManager << 48 >>> 48);
                                                                                            var22_17 = EnumHolder135 ^ 90179089267587L;
                                                                                            var24_18 = EnumHolder135 ^ 106132313959200L;
                                                                                            Internal36 = EnumHolder135 ^ 106158264724385L;
                                                                                            var26_19 = (int)(Internal36 >>> 48);
                                                                                            var27_20 = (int)(Internal36 << 16 >>> 48);
                                                                                            var28_21 = (int)(Internal36 << 32 >>> 32);
                                                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiUtil07.a("m", (int)10876, (long)(7915258959032118899L ^ var8_7)));
                                                                                            var29_22 = ReflectionUtil156;
                                                                                            try {
                                                                                                EnumHolder136 = this.N;
                                                                                                EnumHolder137 = (Boolean)this.t().B() != false ? 1.0f : 0.0f;
                                                                                            }
                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            EnumHolder136.j(EnumHolder137, var10_8);
                                                                                            var30_23 = this.i() + this.L() - 18.0f;
                                                                                            var31_24 = this.i() + this.L() - 7.0f;
                                                                                            var32_25 = mouseX;
                                                                                            try {
                                                                                                try {
                                                                                                    RenderUtil08 = var30_23 == var32_25 ? 0 : (var30_23 < var32_25 ? -1 : 1);
                                                                                                    ItemUtil10 = var29_22;
                                                                                                    if (a >= '\u0000') {
                                                                                                        if (ItemUtil10 != null) break block51;
                                                                                                        if (RenderUtil08 > 0) break block52;
                                                                                                    }
                                                                                                    ** GOTO lbl60
                                                                                                }
                                                                                                catch (NumberFormatException v10) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                RenderUtil08 = var32_25 == var31_24 ? 0 : (var32_25 < var31_24 ? -1 : 1);
                                                                                            }
                                                                                            catch (NumberFormatException v11) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                ItemUtil10 = var29_22;
lbl60:
                                                                                                // WatermarkWidget sources

                                                                                                if (ItemUtil10 != null) break block53;
                                                                                                if (RenderUtil08 > 0) break block54;
                                                                                            }
                                                                                            catch (NumberFormatException v12) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            RenderUtil08 = (float)true;
                                                                                            break block53;
                                                                                        }
                                                                                        catch (NumberFormatException v13) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    RenderUtil08 = (float)false;
                                                                                    break block53;
                                                                                }
                                                                                RenderUtil08 = (float)false;
                                                                            }
                                                                            if (RenderUtil08 == false) break block59;
                                                                            var30_23 = this.R();
                                                                            var31_24 = this.R() + 11.0f;
                                                                            var32_25 = mouseY;
                                                                            try {
                                                                                try {
                                                                                    v14 = var30_23 == var32_25 ? 0 : (var30_23 < var32_25 ? -1 : 1);
                                                                                    v15 = var29_22;
                                                                                    if (a > 0L) {
                                                                                        if (v15 != null) break block55;
                                                                                        if (v14 > 0) break block56;
                                                                                    }
                                                                                    ** GOTO lbl106
                                                                                }
                                                                                catch (NumberFormatException v16) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v14 = var32_25 == var31_24 ? 0 : (var32_25 < var31_24 ? -1 : 1);
                                                                            }
                                                                            catch (NumberFormatException v17) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v15 = var29_22;
lbl106:
                                                                                // WatermarkWidget sources

                                                                                if (v15 != null) break block57;
                                                                                if (v14 > 0) break block58;
                                                                            }
                                                                            catch (NumberFormatException v18) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v14 = (float)true;
                                                                            break block57;
                                                                        }
                                                                        catch (NumberFormatException v19) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v14 = (float)false;
                                                                    break block57;
                                                                }
                                                                v14 = (float)false;
                                                            }
                                                            try {
                                                                if (v14 == false) break block59;
                                                                v20 = 1.0f;
                                                                break block60;
                                                            }
                                                            catch (NumberFormatException v21) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v20 = 0.0f;
                                                    }
                                                    try {
                                                        this.h.j(v20, var10_8);
                                                        cfr_temp_0 = this.N.a() - 0.0f;
                                                        v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                        if (var29_22 != null) break block61;
                                                        if (v22 != false) break block62;
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v22 = (float)true;
                                                    break block61;
                                                }
                                                v22 = (float)false;
                                            }
                                            try {
                                                if (a > '\u0000') {
                                                    if (v22 == false) {
                                                        RenderUtil.E.h(context, var17_13, new Rectangle(this.i() + this.L() - 18.0f, this.R(), this.i() + this.L() - 18.0f + this.N.a() * (float)GuiUtil07.b("j", (int)29885, (long)(7552266088191831588L ^ var8_7)), this.R() + 11.0f));
                                                        v24 = context.getMatrices();
                                                        Intrinsics.checkNotNullExpressionValue(v24, (String)GuiUtil07.a("m", (int)18091, (long)(3412995765101003431L ^ var8_7)));
                                                        Icon.J(this.l, (Matrix3x2f)v24, (double)(this.i() + this.L()) - 18.5, (double)this.R() - 1.5, 0.0f, 0.0f, ColorPalette.I.O(), null, 0.0f, var12_9, (int)GuiUtil07.b("j", (int)28162, (long)(8737100627392509080L ^ var8_7)), null);
                                                        RenderUtil.E.a(var22_17, context);
                                                    }
                                                }
                                                ** GOTO lbl180
                                            }
                                            catch (NumberFormatException v25) {
                                                throw new NumberFormatException();
                                            }
                                            v26 = ReflectionUtil61.K((char)var14_10, (char)var15_11, var16_12);
                                            v27 = context.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v27, (String)GuiUtil07.a("m", (int)5137, (long)(7879646783078060059L ^ var8_7)));
                                            LambdaFn10.X(v26, v27, this.t().m(), this.i(), this.R(), ColorPalette.I.M(), false, 0, (int)GuiUtil07.b("j", (int)4037, (long)(3003378547587732829L ^ var8_7)), var24_18, null);
                                            v28 = context.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v28, (String)GuiUtil07.a("m", (int)5137, (long)(7879646783078060059L ^ var8_7)));
                                            ReflectionUtil02.M(v28, this.i() + this.L() - 18.0f, this.R(), 11.0f, 11.0f, 3.0f, var19_14, WatermarkWidget.5f + this.h.a(), 0.15f * this.N.a(), (char)var20_15, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var21_16, 0.0f, (int)GuiUtil07.b("j", (int)31361, (long)(8333871595237285914L ^ var8_7)), null);
                                            var30_23 = this.i() + this.L() - 18.0f;
                                            var31_24 = this.i() + this.L() - 7.0f;
                                            var32_25 = mouseX;
                                            try {
                                                try {
                                                    v22 = var30_23 == var32_25 ? 0 : (var30_23 < var32_25 ? -1 : 1);
lbl180:
                                                    // WatermarkWidget sources

                                                    v29 = var29_22;
                                                    if (a >= 0L) {
                                                        if (v29 != null) break block63;
                                                        if (v22 > 0) break block64;
                                                    }
                                                    ** GOTO lbl200
                                                }
                                                catch (NumberFormatException v30) {
                                                    throw new NumberFormatException();
                                                }
                                                v22 = var32_25 == var31_24 ? 0 : (var32_25 < var31_24 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v31) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v29 = var29_22;
lbl200:
                                                // WatermarkWidget sources

                                                if (v29 != null) break block65;
                                                if (v22 > 0) break block66;
                                            }
                                            catch (NumberFormatException v32) {
                                                throw new NumberFormatException();
                                            }
                                            v22 = (float)true;
                                            break block65;
                                        }
                                        catch (NumberFormatException v33) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v22 = (float)false;
                                    break block65;
                                }
                                v22 = (float)false;
                            }
                            if (v22 == false) break block71;
                            var30_23 = this.R();
                            var31_24 = this.R() + 11.0f;
                            var32_25 = mouseY;
                            try {
                                try {
                                    v34 = var30_23 == var32_25 ? 0 : (var30_23 < var32_25 ? -1 : 1);
                                    v35 = var29_22;
                                    if (a > '\u0000') {
                                        if (v35 != null) break block67;
                                        if (v34 > 0) break block68;
                                    }
                                    ** GOTO lbl246
                                }
                                catch (NumberFormatException v36) {
                                    throw new NumberFormatException();
                                }
                                v34 = var32_25 == var31_24 ? 0 : (var32_25 < var31_24 ? -1 : 1);
                            }
                            catch (NumberFormatException v37) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v35 = var29_22;
lbl246:
                                // WatermarkWidget sources

                                if (v35 != null) break block69;
                                if (v34 > 0) break block70;
                            }
                            catch (NumberFormatException v38) {
                                throw new NumberFormatException();
                            }
                            v34 = (float)true;
                            break block69;
                        }
                        catch (NumberFormatException v39) {
                            throw new NumberFormatException();
                        }
                    }
                    v34 = (float)false;
                    break block69;
                }
                v34 = (float)false;
            }
            try {
                try {
                    if (a >= '\u0000') {
                        if (v34 == false) break block71;
                        v34 = GLFW.glfwGetPlatform();
                    }
                    if (v34 == GuiUtil07.b("j", (int)14725, (long)(4184140228128105242L ^ var8_7))) break block71;
                }
                catch (NumberFormatException v40) {
                    throw new NumberFormatException();
                }
                GLFW.glfwSetCursor((long)Mc.H((short)var26_19, (short)var27_20, var28_21).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil07.b("j", (int)6589, (long)(4379491491794240288L ^ var8_7))));
                ClickGuiScreen.D.k(false);
            }
            catch (NumberFormatException v41) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block30: {
            block31: {
                block32: {
                    block28: {
                        block27: {
                            block29: {
                                block26: {
                                    block24: {
                                        block23: {
                                            block25: {
                                                block22: {
                                                    var9_5 = this.i() + this.L() - 18.0f;
                                                    var8_6 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                    try {
                                                        try {
                                                            cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                            EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            Proxy = var8_6;
                                                            if (a > 0L) {
                                                                if (Proxy != null) break block22;
                                                                if (EnumHolder135 > 0) break block23;
                                                            }
                                                            ** GOTO lbl28
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_tempFixall = (double)var9_5 - mouseX;
                                                        EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException Internal36) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        Proxy = var8_6;
lbl28:
                                                        // WatermarkWidget sources

                                                        if (Proxy != null) break block24;
                                                        if (EnumHolder135 > 0) break block25;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder135 = (double)true;
                                                    break block24;
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            EnumHolder135 = (double)false;
                                            break block24;
                                        }
                                        EnumHolder135 = (double)false;
                                    }
                                    if (EnumHolder135 == false) break block30;
                                    var9_5 = this.R();
                                    try {
                                        try {
                                            cfr_temp_2 = mouseY - (double)(this.R() + 11.0f);
                                            EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                            ReflectionUtil157 = var8_6;
                                            if (a >= 0L) {
                                                if (ReflectionUtil157 != null) break block26;
                                                if (EnumHolder137 > 0) break block27;
                                            }
                                            ** GOTO lbl74
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_3 = (double)var9_5 - mouseY;
                                        EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        ReflectionUtil157 = var8_6;
lbl74:
                                        // WatermarkWidget sources

                                        if (ReflectionUtil157 != null) break block28;
                                        if (EnumHolder137 > 0) break block29;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder137 = (double)true;
                                    break block28;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder137 = (double)false;
                            break block28;
                        }
                        EnumHolder137 = (double)false;
                    }
                    try {
                        try {
                            if (EnumHolder137 == false) break block30;
                            v12 = this.t();
                            v13 = (Boolean)this.t().B();
                            if (var8_6 != null) break block31;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                        if (v13) break block32;
                    }
                    catch (NumberFormatException v15) {
                        throw new NumberFormatException();
                    }
                    v13 = true;
                    break block31;
                }
                v13 = false;
            }
            v12.v(v13);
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
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                GuiUtil07.a = KeyCombiner.a(2026267999096140584L, 2886968416499257792L, MethodHandles.lookup().lookupClass()).a(254999235921806L);
                                GuiUtil07.i = new HashMap<K, V>(13);
                                var22 = GuiUtil07.a ^ 54794127227715L;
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
                                var31_3 = new String[5];
                                var29_4 = 0;
                                var28_5 = ">\u00ady\u00dac_M/@\u00bf\u00d9U;\u00fd\u00eb$\u0010\u0089\u009e\u00e8\u0014I\u00a3K\u00c2\u009a\u00f3\u0097\u00ff\u0015\u0091\u00136\u0018\u00a4\u0007CM\u00ad\u008c\u00d2\u0085W\u00ba[q\u0017\u00d49\u00ce\u0098\u000eAsF\u00d9\u0087\u0000";
                                var30_6 = ">\u00ady\u00dac_M/@\u00bf\u00d9U;\u00fd\u00eb$\u0010\u0089\u009e\u00e8\u0014I\u00a3K\u00c2\u009a\u00f3\u0097\u00ff\u0015\u0091\u00136\u0018\u00a4\u0007CM\u00ad\u008c\u00d2\u0085W\u00ba[q\u0017\u00d49\u00ce\u0098\u000eAsF\u00d9\u0087\u0000".length();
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
                                    var31_3[var29_4++] = GuiUtil07.b(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "Pk*\u00de\u00d4\u00f8\u00cc\u00e7\"\u00f3\u00fc=B\u00d2\u008bk \u009c8z@D^\u00eb\u00ccY\u0095\u0006E-\u00b5K\u0095\u00f6k\u00c1\u00b6{0\u00de\u009b!\u00c3\u00fe\u00ad\u00f0\u0083\u00b8\u008b";
                                    var30_6 = "Pk*\u00de\u00d4\u00f8\u00cc\u00e7\"\u00f3\u00fc=B\u00d2\u008bk \u009c8z@D^\u00eb\u00ccY\u0095\u0006E-\u00b5K\u0095\u00f6k\u00c1\u00b6{0\u00de\u009b!\u00c3\u00fe\u00ad\u00f0\u0083\u00b8\u008b".length();
                                    var27_7 = 16;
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
                                    var31_3[var29_4++] = GuiUtil07.b(var32_9).intern();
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
                        GuiUtil07.c = var31_3;
                        GuiUtil07.g = new String[5];
                        GuiUtil07.m = new HashMap<K, V>(13);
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
                        var17_12 = new long[8];
                        var14_13 = 0;
                        var15_14 = "l\u00a8\u00daG\u0003\u009a\u00e3\u00d6\u000fQ\u00cc\u00bb\u0083s.\u00ba\u00a2@O\u00fbB\u00d1V\u00fe\u00ca\u009bpc\u0006\u0002\u0094\u00af_\u009e\"\u0002\u00b9\u00a0\u00be\u00d2\u0081\u00eb\u0016\u00ec\u00d5\u00f2\u00a0N";
                        var16_15 = "l\u00a8\u00daG\u0003\u009a\u00e3\u00d6\u000fQ\u00cc\u00bb\u0083s.\u00ba\u00a2@O\u00fbB\u00d1V\u00fe\u00ca\u009bpc\u0006\u0002\u0094\u00af_\u009e\"\u0002\u00b9\u00a0\u00be\u00d2\u0081\u00eb\u0016\u00ec\u00d5\u00f2\u00a0N".length();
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
                            var15_14 = "'~\u0081\u00c2\u008b\u00e9/\u00fe\u0015\u00b20>I\u0092\u00b60";
                            var16_15 = "'~\u0081\u00c2\u008b\u00e9/\u00fe\u0015\u00b20>I\u0092\u00b60".length();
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
                GuiUtil07.j = var17_12;
                GuiUtil07.k = new Integer[8];
                GuiUtil07.p = new HashMap<K, V>(13);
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
                var4_24 = "u\u00a9\"%Ry\u0099\u00e5\u00b2J\u00e9\u0091\u0090\u00e4B[";
                var5_25 = "u\u00a9\"%Ry\u0099\u00e5\u00b2J\u00e9\u0091\u0090\u00e4B[".length();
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
        GuiUtil07.n = var6_22;
        GuiUtil07.o = new Long[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D76;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil07", exception);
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
            GuiUtil07.g[n11] = GuiUtil07.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil07.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3E7;
        if (k[n11] == null) {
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
                throw new RuntimeException("su/catlean/GuiUtil07", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil07.k[n11] = n12;
        }
        return k[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil07.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EF9;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = n[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil07", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiUtil07.o[n11] = l13;
        }
        return o[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiUtil07.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil07.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil07.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil07.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

