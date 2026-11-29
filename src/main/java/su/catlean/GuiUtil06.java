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
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;
import su.catlean.LambdaFn42;

public final class GuiUtil06
extends GuiComponent {
    @NotNull
    private final SettingBase K;
    @NotNull
    private final ClickGuiState C;
    @NotNull
    private final ClickGuiState q;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long[] l;
    private static final Long[] m;
    private static final Map n;

    public GuiUtil06(long a10, @NotNull SettingBase setting) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x25D131849F8DL;
        long l12 = l10 ^ 0x605A3116F5E6L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil06.a("a", (int)32331, (long)(0x2EB18288491AC6DDL ^ a10))));
        super(l11, setting);
        this.K = setting;
        this.C = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil06.c("m", (int)7872, (long)(0x6ED80A272C76568AL ^ a10)), (short)n10, (short)n11, n12);
        this.q = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil06.c("m", (int)19955, (long)(0x7F3E9E2E123705B8L ^ a10)), (short)n10, (short)n11, n12);
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.K;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block61: {
            block59: {
                block60: {
                    block57: {
                        block56: {
                            block58: {
                                block55: {
                                    block53: {
                                        block52: {
                                            block54: {
                                                block51: {
                                                    block50: {
                                                        block49: {
                                                            block47: {
                                                                block46: {
                                                                    block48: {
                                                                        block45: {
                                                                            block43: {
                                                                                block42: {
                                                                                    block44: {
                                                                                        block41: {
                                                                                            EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                                                                            var10_8 = EnumHolder135 ^ 101429269061261L;
                                                                                            Proxy = EnumHolder135 ^ 7012679101613L;
                                                                                            var12_9 = (int)(Proxy >>> 48);
                                                                                            var13_10 = (int)(Proxy << 16 >>> 48);
                                                                                            var14_11 = (int)(Proxy << 32 >>> 32);
                                                                                            ShaderManager = EnumHolder135 ^ 79107673658893L;
                                                                                            var15_12 = (int)(ShaderManager >>> 32);
                                                                                            var16_13 = (int)(ShaderManager << 32 >>> 48);
                                                                                            var17_14 = (int)(ShaderManager << 48 >>> 48);
                                                                                            Internal36 = EnumHolder135 ^ 106158264724385L;
                                                                                            var18_15 = (int)(Internal36 >>> 48);
                                                                                            var19_16 = (int)(Internal36 << 16 >>> 48);
                                                                                            var20_17 = (int)(Internal36 << 32 >>> 32);
                                                                                            var21_18 = EnumHolder135 ^ 68885154646765L;
                                                                                            var23_19 = EnumHolder135 ^ 34033637191648L;
                                                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiUtil06.a("a", (int)3136, (long)(4799841298226361580L ^ var8_7)));
                                                                                            var25_20 = ReflectionUtil156;
                                                                                            this.H(14.0f);
                                                                                            var26_21 = this.i();
                                                                                            var27_22 = this.i() + this.L() - 7.0f;
                                                                                            var28_23 = mouseX;
                                                                                            try {
                                                                                                try {
                                                                                                    EnumHolder136 = var26_21 == var28_23 ? 0 : (var26_21 < var28_23 ? -1 : 1);
                                                                                                    if (var25_20 != null) break block41;
                                                                                                    if (EnumHolder136 > 0) break block42;
                                                                                                }
                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                EnumHolder136 = var28_23 == var27_22 ? 0 : (var28_23 < var27_22 ? -1 : 1);
                                                                                            }
                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (var25_20 != null) break block43;
                                                                                                if (EnumHolder136 > 0) break block44;
                                                                                            }
                                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            EnumHolder136 = (float)true;
                                                                                            break block43;
                                                                                        }
                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    EnumHolder136 = (float)false;
                                                                                    break block43;
                                                                                }
                                                                                EnumHolder136 = (float)false;
                                                                            }
                                                                            if (EnumHolder136 == false) break block49;
                                                                            var26_21 = this.R();
                                                                            var27_22 = this.R() + (float)GuiUtil06.b("e", (int)15, (long)(5158637020126871389L ^ var8_7));
                                                                            var28_23 = mouseY;
                                                                            try {
                                                                                try {
                                                                                    v10 = var26_21 == var28_23 ? 0 : (var26_21 < var28_23 ? -1 : 1);
                                                                                    v11 = var25_20;
                                                                                    if (a >= '\u0000') {
                                                                                        if (v11 != null) break block45;
                                                                                        if (v10 > 0) break block46;
                                                                                    }
                                                                                    ** GOTO lbl93
                                                                                }
                                                                                catch (NumberFormatException v12) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v10 = var28_23 == var27_22 ? 0 : (var28_23 < var27_22 ? -1 : 1);
                                                                            }
                                                                            catch (NumberFormatException v13) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v11 = var25_20;
lbl93:
                                                                                // WatermarkWidget sources

                                                                                if (v11 != null) break block47;
                                                                                if (v10 > 0) break block48;
                                                                            }
                                                                            catch (NumberFormatException v14) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v10 = (float)true;
                                                                            break block47;
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v10 = (float)false;
                                                                    break block47;
                                                                }
                                                                v10 = (float)false;
                                                            }
                                                            try {
                                                                if (v10 == false) break block49;
                                                                v16 = 1.0f;
                                                                break block50;
                                                            }
                                                            catch (NumberFormatException v17) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v16 = 0.0f;
                                                    }
                                                    this.C.j(v16, var10_8);
                                                    var26_21 = this.i();
                                                    var27_22 = this.i() + this.L() - 7.0f;
                                                    var28_23 = mouseX;
                                                    try {
                                                        try {
                                                            v18 = var26_21 == var28_23 ? 0 : (var26_21 < var28_23 ? -1 : 1);
                                                            v19 = var25_20;
                                                            if (a > '\u0000') {
                                                                if (v19 != null) break block51;
                                                                if (v18 > 0) break block52;
                                                            }
                                                            ** GOTO lbl150
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v18 = var28_23 == var27_22 ? 0 : (var28_23 < var27_22 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v21) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v19 = var25_20;
lbl150:
                                                        // WatermarkWidget sources

                                                        if (v19 != null) break block53;
                                                        if (v18 > 0) break block54;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v18 = (float)true;
                                                    break block53;
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v18 = (float)false;
                                            break block53;
                                        }
                                        v18 = (float)false;
                                    }
                                    if (v18 == false) break block60;
                                    var26_21 = this.R();
                                    var27_22 = this.R() + (float)GuiUtil06.b("e", (int)13813, (long)(8782535012087253667L ^ var8_7));
                                    var28_23 = mouseY;
                                    try {
                                        try {
                                            v24 = var26_21 == var28_23 ? 0 : (var26_21 < var28_23 ? -1 : 1);
                                            v25 = var25_20;
                                            if (a >= '\u0000') {
                                                if (v25 != null) break block55;
                                                if (v24 > 0) break block56;
                                            }
                                            ** GOTO lbl196
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
                                        v24 = var28_23 == var27_22 ? 0 : (var28_23 < var27_22 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v25 = var25_20;
lbl196:
                                        // WatermarkWidget sources

                                        if (v25 != null) break block57;
                                        if (v24 > 0) break block58;
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                    v24 = (char)true;
                                    break block57;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                            }
                            v24 = (char)false;
                            break block57;
                        }
                        v24 = (char)false;
                    }
                    try {
                        try {
                            if (a <= 0L) break block59;
                            if (v24 == false) break block60;
                            v24 = (char)GLFW.glfwGetPlatform();
                            v30 /* !! */  = (char)GuiUtil06.b("e", (int)27227, (long)(5538663533123998988L ^ var8_7));
                            if (a < 0L) break block61;
                            if (v24 == v30 /* !! */ ) break block60;
                        }
                        catch (NumberFormatException v31) {
                            throw new NumberFormatException();
                        }
                        GLFW.glfwSetCursor((long)Mc.H((short)var18_15, (short)var19_16, var20_17).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil06.b("e", (int)32075, (long)(6453637241816252958L ^ var8_7))));
                        ClickGuiScreen.D.k(false);
                    }
                    catch (NumberFormatException v32) {
                        throw new NumberFormatException();
                    }
                }
                this.q.j(0.0f, var10_8);
                v33 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v33, (String)GuiUtil06.a("a", (int)26513, (long)(8393403066084319038L ^ var8_7)));
                ReflectionUtil02.M(v33, this.i(), this.R() - 1.0f, this.L() - 7.0f, 13.0f, 3.0f, var15_12, WatermarkWidget.5f, this.C.a() / WatermarkWidget.0f + this.ReflectionUtil109.a() / WatermarkWidget.0f, (char)var16_13, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var17_14, 0.0f, (int)GuiUtil06.b("e", (int)22224, (long)(8299043457959864708L ^ var8_7)), null);
                v24 = (char)var12_9;
            }
            v30 /* !! */  = (char)var13_10;
        }
        ReflectionUtil61.K(v24, v30 /* !! */ , var14_11).R(context, this.t().m(), this.i() + (this.L() - 7.0f) / WatermarkWidget.0f, this.R() - WatermarkWidget.0f + this.l() / WatermarkWidget.0f, var23_19, RenderUtil.E.e(var21_18, ColorPalette.I.O(), 1.0f));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block29: {
            block27: {
                block26: {
                    block28: {
                        block25: {
                            block23: {
                                block22: {
                                    block24: {
                                        block21: {
                                            var9_5 = this.i();
                                            var8_6 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    Proxy = var8_6;
                                                    if (a >= 0L) {
                                                        if (Proxy != null) break block21;
                                                        if (EnumHolder135 > 0) break block22;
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

                                                if (Proxy != null) break block23;
                                                if (EnumHolder135 > 0) break block24;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = (double)true;
                                            break block23;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = (double)false;
                                    break block23;
                                }
                                EnumHolder135 = (double)false;
                            }
                            if (EnumHolder135 == false) break block29;
                            var9_5 = this.R();
                            try {
                                try {
                                    cfr_temp_2 = mouseY - (double)(this.R() + (float)GuiUtil06.b("e", (int)13813, (long)(8782479875824230276L ^ a)));
                                    EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    ReflectionUtil157 = var8_6;
                                    if (a > 0L) {
                                        if (ReflectionUtil157 != null) break block25;
                                        if (EnumHolder137 > 0) break block26;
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

                                if (ReflectionUtil157 != null) break block27;
                                if (EnumHolder137 > 0) break block28;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = (double)true;
                            break block27;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block27;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    ((LambdaFn42)this.t().B()).a().invoke();
                    this.q.T(1.0f);
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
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
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            GuiUtil06.a = KeyCombiner.a(3051777504119321842L, 5529684853471291806L, MethodHandles.lookup().lookupClass()).a(171049860309372L);
                            GuiUtil06.h = new HashMap<K, V>(13);
                            var22 = GuiUtil06.a ^ 111738241087976L;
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
                            var31_3 = new String[3];
                            var29_4 = 0;
                            var28_5 = "tJ\u008b\u00fa6&\u00de{XY>\u00d4T\u00a2\u00be\u00c7\u0000;\u00a3v\u0012\n\u00a8\u00fd\u0018\u00eb9\u00d6\u00ccnc1\u008a\u0088h-\u0090\u008b,\u00188\u00fd\u00b7L\t\u00d7\u0004\u0016M\u0010\u00b8\u00ae\u00bb\u0002\u00cd\u00f9&\u0086\u00cd \u00ad\u00fc\u001e6\u0081\u000f";
                            var30_6 = "tJ\u008b\u00fa6&\u00de{XY>\u00d4T\u00a2\u00be\u00c7\u0000;\u00a3v\u0012\n\u00a8\u00fd\u0018\u00eb9\u00d6\u00ccnc1\u008a\u0088h-\u0090\u008b,\u00188\u00fd\u00b7L\t\u00d7\u0004\u0016M\u0010\u00b8\u00ae\u00bb\u0002\u00cd\u00f9&\u0086\u00cd \u00ad\u00fc\u001e6\u0081\u000f".length();
                            var27_7 = 24;
                            var26_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                continue;
                                break;
                            }
lbl22:
                            // 1 sources

                            while (true) {
                                var31_3[var29_4++] = GuiUtil06.b(var32_9).intern();
                                if ((var26_8 += var27_7) < var30_6) {
                                    var27_7 = var28_5.charAt(var26_8);
                                    ** continue;
                                }
                                break block15;
                                break;
                            }
                            Internal36 = ++var26_8;
                            var32_9 = var24Fixall.doFinal(var28_5.substring(Internal36, Internal36 + var27_7).getBytes("ISO-8859-1"));
                            ** while (true)
                        }
                        GuiUtil06.c = var31_3;
                        GuiUtil06.g = new String[3];
                        GuiUtil06.k = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[5];
                        var14_13 = 0;
                        var15_14 = "WL\u00f4\u00f3\u00d4\u00cf\u00f1\u00f8g1\u00cf\u0019s\u00da\u008c\u00b3YNn#\u0014Cq\u00ed";
                        var16_15 = "WL\u00f4\u00f3\u00d4\u00cf\u00f1\u00f8g1\u00cf\u0019s\u00da\u008c\u00b3YNn#\u0014Cq\u00ed".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            ReflectionUtil157 = var17_12;
                            RenderUtil08 = var14_13++;
                            ItemUtil10 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v10 = -1;
                            break block16;
                            break;
                        }
lbl58:
                        // 1 sources

                        while (true) {
                            ReflectionUtil157[RenderUtil08] = v11;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00a8HGY\u007f\u00b0\u00e1%(\u00a5E+\u00d0<\u0013A";
                            var16_15 = "\u00a8HGY\u007f\u00b0\u00e1%(\u00a5E+\u00d0<\u0013A".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                ReflectionUtil157 = var17_12;
                                RenderUtil08 = var14_13++;
                                ItemUtil10 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v10 = 0;
                                break block16;
                                break;
                            }
                            break;
                        }
lbl71:
                        // 1 sources

                        while (true) {
                            ReflectionUtil157[RenderUtil08] = v11;
                            if (var13_16 < var16_15) ** continue;
                            break block17;
                            break;
                        }
                    }
                    var19_18 = ItemUtil10;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v11 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl84:
                        // 1 sources

                        ** continue;
                    }
                }
                GuiUtil06.i = var17_12;
                GuiUtil06.j = new Integer[5];
                GuiUtil06.n = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v12 = SecretKeyFactory.getInstance("DES");
                v13 = new byte[8];
                v14 = v13;
                v13[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v14 = v14;
                    v14[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[WatermarkWidget];
                var3_23 = 0;
                var4_24 = "\u009a\t\u00ab\u00199\u009c\u00bb\u0084\u0004\u00ear\u00e2)\u0087\u00c8\u00cd";
                var5_25 = "\u009a\t\u00ab\u00199\u009c\u00bb\u0084\u0004\u00ear\u00e2)\u0087\u00c8\u00cd".length();
                var2_26 = 0;
                while (true) {
                    break block18;
                    break;
                }
lbl106:
                // 1 sources

                while (true) {
                    var6_22[v15] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block19;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v15 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        GuiUtil06.l = var6_22;
        GuiUtil06.m = new Long[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x61D6;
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
                throw new RuntimeException("su/catlean/GuiUtil06", exception);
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
            GuiUtil06.g[n11] = GuiUtil06.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil06.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x262E;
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
                throw new RuntimeException("su/catlean/GuiUtil06", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil06.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil06.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x110B;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil06", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiUtil06.m[n11] = l13;
        }
        return m[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiUtil06.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil06.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil06.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil06.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

