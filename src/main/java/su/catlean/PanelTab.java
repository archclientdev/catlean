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
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import su.catlean.ReflectionUtil02;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.Icon;
import su.catlean.RenderUtil;
import su.catlean.GuiHost;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn35;

public class PanelTab {
    @NotNull
    private final ClickGuiState O;
    private float e;
    private float H;
    private float z;
    private boolean G;
    private static String[] g;
    private static final long b;
    private static final String[] d;
    private static final String[] j;
    private static final Map k;
    private static final long[] t;
    private static final Integer[] u;
    private static final Map v;
    private static final long B;

    public PanelTab(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x63E6FBC055C5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        this.O = new ClickGuiState(Easing.OUT_QUINT, B, (short)n10, (short)n11, n12);
        this.e = 200.0f;
        this.H = 250.0f;
    }

    @NotNull
    public final ClickGuiState I() {
        return this.O;
    }

    public final float M() {
        return this.e;
    }

    public final void y(float f10) {
        this.e = f10;
    }

    public final float G() {
        return this.H;
    }

    public final void e(float f10) {
        this.H = f10;
    }

    public final float J() {
        return this.z;
    }

    public final void P(float f10) {
        this.z = f10;
    }

    public final boolean K() {
        return this.G;
    }

    public final void g(boolean bl2) {
        this.G = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void B(@NotNull DrawContext context, long a, int mouseX, int mouseY) {
        block50: {
            block52: {
                block51: {
                    block49: {
                        block48: {
                            block47: {
                                block45: {
                                    block44: {
                                        block46: {
                                            block43: {
                                                block41: {
                                                    block40: {
                                                        block42: {
                                                            block39: {
                                                                EnumHolder135 = a = PanelTab.b ^ a;
                                                                var6_5 = EnumHolder135 ^ 103609389799L;
                                                                var8_6 = EnumHolder135 ^ 133717940466916L;
                                                                Proxy = EnumHolder135 ^ 30603669740135L;
                                                                var10_7 = (int)(Proxy >>> 32);
                                                                var11_8 = (int)(Proxy << 32 >>> 48);
                                                                var12_9 = (int)(Proxy << 48 >>> 48);
                                                                ShaderManager = EnumHolder135 ^ 66705904379851L;
                                                                var13_10 = (int)(ShaderManager >>> 48);
                                                                var14_11 = (int)(ShaderManager << 16 >>> 48);
                                                                var15_12 = (int)(ShaderManager << 32 >>> 32);
                                                                var16_13 = EnumHolder135 ^ 103603792350158L;
                                                                Internal36 = EnumHolder135 ^ 43659104165252L;
                                                                var18_14 = (int)(Internal36 >>> 48);
                                                                var19_15 = (int)(Internal36 << 16 >>> 32);
                                                                var20_16 = (int)(Internal36 << 48 >>> 48);
                                                                ReflectionUtil156 = ReflectionInterop.a("A", (long)6071328973302699205L, (long)a);
                                                                Intrinsics.checkNotNullParameter(context, (String)PanelTab.a("j", (int)23261, (long)(3325723636250927749L ^ a)));
                                                                var21_17 = ReflectionUtil156;
                                                                try {
                                                                    EnumHolder136 = this.O;
                                                                    EnumHolder137 = this.G == false ? 1.0f : 0.0f;
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder136.j(EnumHolder137, var6_5);
                                                                var22_18 = (float)Mc.H((short)var13_10, (short)var14_11, var15_12).getWindow().getScaledWidth() / WatermarkWidget.0f - this.e / WatermarkWidget.0f;
                                                                var23_19 = (float)Mc.H((short)var13_10, (short)var14_11, var15_12).getWindow().getScaledHeight() / WatermarkWidget.0f - this.H / WatermarkWidget.0f - 50.0f;
                                                                context.getMatrices().pushMatrix();
                                                                context.getMatrices().translate(var22_18 + this.e / WatermarkWidget.0f, var23_19 + this.H / WatermarkWidget.0f);
                                                                context.getMatrices().scale(Math.clamp(this.O.a(), 0.0f, WatermarkWidget.0f), Math.clamp(this.O.a(), 0.0f, WatermarkWidget.0f));
                                                                context.getMatrices().translate(-(var22_18 + this.e / WatermarkWidget.0f), -(var23_19 + this.H / WatermarkWidget.0f));
                                                                RenderUtil08 = context.getMatrices();
                                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)PanelTab.a("j", (int)26497, (long)(1016092976397246426L ^ a)));
                                                                ReflectionUtil02.M(RenderUtil08, var22_18, var23_19, this.e, this.H, 7.0f, var10_7, WatermarkWidget.0f, 0.0f, (char)var11_8, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var12_9, 0.0f, (int)PanelTab.d("b", (int)21270, (long)(2497977500369113209L ^ a)), null);
                                                                ItemUtil10 = context.getMatrices();
                                                                Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)PanelTab.a("j", (int)30465, (long)(1844908423412207448L ^ a)));
                                                                var24_20 = new Color[]{new Color((int)PanelTab.d("b", (int)14922, (long)(8012418073317980448L ^ a)), true)};
                                                                RenderUtil.E.r(ItemUtil10, (short)var18_14, var22_18 + (float)PanelTab.d("b", (int)12170, (long)(7151423090600750314L ^ a)), var23_19 + (float)PanelTab.d("b", (int)24717, (long)(2737687784643486703L ^ a)), var19_15, this.e - (float)PanelTab.d("b", (int)29157, (long)(6610801575622505092L ^ a)), var20_16, 0.5f, var24_20);
                                                                var24_21 = var22_18 + this.e - (float)PanelTab.d("b", (int)31134, (long)(2819795480380144374L ^ a));
                                                                var25_22 = var22_18 + this.e - (float)5;
                                                                var26_23 = mouseX;
                                                                try {
                                                                    try {
                                                                        v10 = var24_21 == var26_23 ? 0 : (var24_21 < var26_23 ? -1 : 1);
                                                                        v11 = var21_17;
                                                                        if (a > 0L) {
                                                                            if (v11 == null) break block39;
                                                                            if (v10 > 0) break block40;
                                                                        }
                                                                        ** GOTO lbl75
                                                                    }
                                                                    catch (NumberFormatException v12) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v10 = var26_23 == var25_22 ? 0 : (var26_23 < var25_22 ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException v13) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    v11 = var21_17;
lbl75:
                                                                    // WatermarkWidget sources

                                                                    if (v11 == null) break block41;
                                                                    if (v10 > 0) break block42;
                                                                }
                                                                catch (NumberFormatException v14) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v10 = (float)true;
                                                                break block41;
                                                            }
                                                            catch (NumberFormatException v15) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v10 = (float)false;
                                                        break block41;
                                                    }
                                                    v10 = (float)false;
                                                }
                                                if (v10 == false) break block47;
                                                var24_21 = var23_19 + 5.0f;
                                                var25_22 = var23_19 + 25.0f;
                                                var26_23 = mouseY;
                                                try {
                                                    try {
                                                        v16 = var24_21 == var26_23 ? 0 : (var24_21 < var26_23 ? -1 : 1);
                                                        v17 = var21_17;
                                                        if (a >= 0L) {
                                                            if (v17 == null) break block43;
                                                            if (v16 > 0) break block44;
                                                        }
                                                        ** GOTO lbl121
                                                    }
                                                    catch (NumberFormatException v18) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v16 = var26_23 == var25_22 ? 0 : (var26_23 < var25_22 ? -1 : 1);
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v17 = var21_17;
lbl121:
                                                    // WatermarkWidget sources

                                                    if (v17 == null) break block45;
                                                    if (v16 > 0) break block46;
                                                }
                                                catch (NumberFormatException v20) {
                                                    throw new NumberFormatException();
                                                }
                                                v16 = (float)true;
                                                break block45;
                                            }
                                            catch (NumberFormatException v21) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v16 = (float)false;
                                        break block45;
                                    }
                                    v16 = (float)false;
                                }
                                try {
                                    try {
                                        if (v16 == false) break block47;
                                        v22 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v22, (String)PanelTab.a("j", (int)30465, (long)(1844908423412207448L ^ a)));
                                        v23 = var22_18 + this.e - (float)PanelTab.d("b", (int)9545, (long)(3189674192700778016L ^ a));
                                        v24 = var23_19 + (float)5;
                                        v25 = (char)var11_8;
                                        v26 = ColorPalette.I.F().brighter();
                                        Intrinsics.checkNotNullExpressionValue(v26, (String)PanelTab.a("j", (int)8663, (long)(4136736525099800973L ^ a)));
                                        ReflectionUtil02.M(v22, v23, v24, 20.0f, 15.0f, 4.0f, var10_7, WatermarkWidget.0f, 0.0f, v25, 1.0f, v26, ColorPalette.I.E(), 0.0f, 0.0f, (short)var12_9, 0.0f, (int)PanelTab.d("b", (int)21953, (long)(4992106147342898863L ^ a)), null);
                                        v27 = GuiHost.v.j();
                                        v28 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v28, (String)PanelTab.a("j", (int)30465, (long)(1844908423412207448L ^ a)));
                                        Icon.J(v27, (Matrix3x2f)v28, (double)(var22_18 + this.e) - 19.5, (double)var23_19 + 5.5, 0.0f, 0.0f, ColorPalette.I.M(), null, 0.0f, var8_6, (int)PanelTab.d("b", (int)22811, (long)(6273755461303523958L ^ a)), null);
                                        if (a > 0L) {
                                            if (var21_17 != null) break block48;
                                        }
                                        ** GOTO lbl184
                                    }
                                    catch (NumberFormatException v29) {
                                        throw new NumberFormatException();
                                    }
                                    ReflectionInterop.a("A", (Object)new int[3], (long)6070540668107790213L, (long)a);
                                }
                                catch (NumberFormatException v30) {
                                    throw new NumberFormatException();
                                }
                            }
                            v31 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v31, (String)PanelTab.a("j", (int)30465, (long)(1844908423412207448L ^ a)));
                            ReflectionUtil02.M(v31, var22_18 + this.e - (float)PanelTab.d("b", (int)9545, (long)(3189674192700778016L ^ a)), var23_19 + (float)5, 20.0f, 15.0f, 4.0f, var10_7, WatermarkWidget.0f, 0.0f, (char)var11_8, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var12_9, 0.0f, (int)PanelTab.d("b", (int)21953, (long)(4992106147342898863L ^ a)), null);
                            v32 = GuiHost.v.j();
                            v33 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v33, (String)PanelTab.a("j", (int)30465, (long)(1844908423412207448L ^ a)));
                            Icon.J(v32, (Matrix3x2f)v33, (double)(var22_18 + this.e) - 19.5, (double)var23_19 + 5.5, 0.0f, 0.0f, ColorPalette.I.N(), null, 0.0f, var8_6, (int)PanelTab.d("b", (int)14371, (long)(2874546813433068360L ^ a)), null);
                        }
                        try {
                            try {
                                try {
                                    this.X(context, mouseX, mouseY, var16_13);
                                    context.getMatrices().popMatrix();
lbl184:
                                    // WatermarkWidget sources

                                    v34 = this.G;
                                    if (a < 0L || var21_17 == null) break block49;
                                    if (v34 == 0) break block50;
                                }
                                catch (NumberFormatException v35) {
                                    throw new NumberFormatException();
                                }
                                v36 = this;
                                if (a <= 0L || var21_17 == null) break block51;
                            }
                            catch (NumberFormatException v37) {
                                throw new NumberFormatException();
                            }
                            cfr_temp_0 = v36.O.a() - 0.0f;
                            v34 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        }
                        catch (NumberFormatException v38) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (v34 > 0) break block50;
                            v39 = LambdaFn35.E;
                            if (var21_17 == null) break block52;
                        }
                        catch (NumberFormatException v40) {
                            throw new NumberFormatException();
                        }
                        v36 = v39.L();
                    }
                    catch (NumberFormatException v41) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block53: {
                        try {
                            if (v36 != null) break block53;
                            ClickGuiScreen.D.I(null);
                            if (var21_17 != null) break block50;
                        }
                        catch (NumberFormatException v42) {
                            throw new NumberFormatException();
                        }
                    }
                    v39 = LambdaFn35.E;
                }
                catch (NumberFormatException v43) {
                    throw new NumberFormatException();
                }
            }
            v39.p(null);
        }
    }

    public void X(@NotNull DrawContext context, int mouseX, int mouseY, long a10) {
        Intrinsics.checkNotNullParameter(context, (String)((Object)PanelTab.a("j", (int)23846, (long)(0x206A2B04CEC06EB6L ^ a10))));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public void p(int a, char a, int mouseX, short a, int mouseY, int mouseButton) {
        block31: {
            block29: {
                block28: {
                    block30: {
                        block27: {
                            block25: {
                                block24: {
                                    block26: {
                                        block23: {
                                            var7_7 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                            EnumHolder135 = var7_7 ^ 100409122398813L;
                                            var9_8 = (int)(EnumHolder135 >>> 48);
                                            var10_9 = (int)(EnumHolder135 << 16 >>> 48);
                                            var11_10 = (int)(EnumHolder135 << 32 >>> 32);
                                            var13_11 = (float)Mc.H((short)var9_8, (short)var10_9, var11_10).getWindow().getScaledWidth() / WatermarkWidget.0f - this.e / WatermarkWidget.0f;
                                            var14_12 = (float)Mc.H((short)var9_8, (short)var10_9, var11_10).getWindow().getScaledHeight() / WatermarkWidget.0f - this.H / WatermarkWidget.0f - 50.0f;
                                            var15_13 = var13_11 + this.e - (float)PanelTab.d("b", (int)9545, (long)(3189560353877369782L ^ var7_7));
                                            var16_14 = var13_11 + this.e - (float)5;
                                            var12_15 = ReflectionInterop.a("A", (long)-3325954015487848109L, (long)var7_7);
                                            var17_16 = mouseX;
                                            try {
                                                try {
                                                    Proxy = var15_13 == var17_16 ? 0 : (var15_13 < var17_16 ? -1 : 1);
                                                    if (var12_15 == null) break block23;
                                                    if (Proxy > 0) break block24;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                Proxy = var17_16 == var16_14 ? 0 : (var17_16 < var16_14 ? -1 : 1);
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var12_15 == null) break block25;
                                                if (Proxy > 0) break block26;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            Proxy = (float)true;
                                            break block25;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Proxy = (float)false;
                                    break block25;
                                }
                                Proxy = (float)false;
                            }
                            if (Proxy == false) break block31;
                            var15_13 = var14_12 + 5.0f;
                            var16_14 = var14_12 + 25.0f;
                            var17_16 = mouseY;
                            try {
                                try {
                                    EnumHolder137 = var15_13 == var17_16 ? 0 : (var15_13 < var17_16 ? -1 : 1);
                                    ReflectionUtil157 = var12_15;
                                    if (a > 0) {
                                        if (ReflectionUtil157 == null) break block27;
                                        if (EnumHolder137 > 0) break block28;
                                    }
                                    ** GOTO lbl79
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = var17_16 == var16_14 ? 0 : (var17_16 < var16_14 ? -1 : 1);
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var12_15;
lbl79:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 == null) break block29;
                                if (EnumHolder137 > 0) break block30;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = (float)true;
                            break block29;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = (float)false;
                    break block29;
                }
                EnumHolder137 = (float)false;
            }
            try {
                if (EnumHolder137 != false) {
                    this.G = true;
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
        try {
            if (a > '\u0000' && ReflectionInterop.a("A", (long)-3363080522281855943L, (long)var7_7) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-3356878065414016832L, (long)var7_7);
            }
        }
        catch (NumberFormatException v13) {
            throw new NumberFormatException();
        }
    }

    public void i() {
    }

    public void P(int key, long a10) {
        try {
            if (a10 > 0L && key == PanelTab.d("b", (int)463, (long)(0x7889828BB500DB74L ^ a10))) {
                this.G = true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public void B(char c10, int a10, int a11) {
    }

    public void w(double mouseX, double mouseY, double verticalAmount, long a10) {
        this.z += (float)verticalAmount * 10.0f;
        this.z = Math.min(this.z, 0.0f);
    }

    public static void v(String[] stringArray) {
        g = stringArray;
    }

    public static String[] f() {
        return g;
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
                            PanelTab.b = KeyCombiner.a(1217044903991430789L, 9060334359384143885L, MethodHandles.lookup().lookupClass()).a(135939752799492L);
                            var25 = PanelTab.b ^ 72176085138377L;
                            PanelTab.k = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (Object)new String[5], (long)8862452979914824532L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[5];
                            var21_4 = 0;
                            var20_5 = "a\u00a2AI\u00af\u00f8\u00d8\u00ce\u0096{\u00c9\u0013J\u00e9Q\u00bb\u008e\u00b7\u00a4\u00a8\u00dd\u0094\u00bbL9QQ\u0010\u00a5\u00c5\u00dd{ ,\u00e8\u00ae\u0097\u00b6`'\u00b2\u009b>\u001b\u008d\u00c6#\u00d5\u00fd]\u00f24*\u00cf\u00ec\u00fb\u00d7\u0099\u00a71{\f\u00e2vr\u0010X\u009el\u00f1\t\u001bKFk\u00ba|\u0003A>{\u00a5";
                            var22_6 = "a\u00a2AI\u00af\u00f8\u00d8\u00ce\u0096{\u00c9\u0013J\u00e9Q\u00bb\u008e\u00b7\u00a4\u00a8\u00dd\u0094\u00bbL9QQ\u0010\u00a5\u00c5\u00dd{ ,\u00e8\u00ae\u0097\u00b6`'\u00b2\u009b>\u001b\u008d\u00c6#\u00d5\u00fd]\u00f24*\u00cf\u00ec\u00fb\u00d7\u0099\u00a71{\f\u00e2vr\u0010X\u009el\u00f1\t\u001bKFk\u00ba|\u0003A>{\u00a5".length();
                            var19_7 = 32;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = PanelTab.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u0018i\u0082\u001a\u00fe\u001c\u00b6\u00f7\u001f\u0086\u00c8C\u00f5\u00dd\u0089'\u00ad\u008e\u00ec\u0080\u009e\u0001?\u0087\u00c1\u00bb\n\u0089c(|\"\u00107\u0080%u\u00e1K]b\u00fd\u0087\u00c9,\u00f1\u00c2Yq";
                                var22_6 = "\u0018i\u0082\u001a\u00fe\u001c\u00b6\u00f7\u001f\u0086\u00c8C\u00f5\u00dd\u0089'\u00ad\u008e\u00ec\u0080\u009e\u0001?\u0087\u00c1\u00bb\n\u0089c(|\"\u00107\u0080%u\u00e1K]b\u00fd\u0087\u00c9,\u00f1\u00c2Yq".length();
                                var19_7 = 32;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = PanelTab.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    PanelTab.d = var23_3;
                    PanelTab.j = new String[5];
                    PanelTab.v = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[11];
                    var8_13 = 0;
                    var9_14 = "$++\u00ee\u0097\u00de\u00da\u00e9\u00c8\u00d6\u00f1\u0013\u0095\u00b6\u00d3p\u00b4Ciz\u00fe\u0017\u00c8\f\t\u008d\u0091\u0015\u001c?\u001e\u0013\u00f6\u00f3*\u00b2x~\u00ff_i&d\u00a8x\u00fa\u008c\u00e1\u00fb\u00c9!\u00839\u00abt\u0014\u0004H\\\u00f5C8\u008c\n\u00fb\u0082q\u00bd\u00a9\u0015\u008d\u00de";
                    var10_15 = "$++\u00ee\u0097\u00de\u00da\u00e9\u00c8\u00d6\u00f1\u0013\u0095\u00b6\u00d3p\u00b4Ciz\u00fe\u0017\u00c8\f\t\u008d\u0091\u0015\u001c?\u001e\u0013\u00f6\u00f3*\u00b2x~\u00ff_i&d\u00a8x\u00fa\u008c\u00e1\u00fb\u00c9!\u00839\u00abt\u0014\u0004H\\\u00f5C8\u008c\n\u00fb\u0082q\u00bd\u00a9\u0015\u008d\u00de".length();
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
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u0019\u001cc-\u00ebb\u00deM\u009b\u00d8\u00ff\u0081\u00c8.\u00eb3";
                        var10_15 = "\u0019\u001cc-\u00ebb\u00deM\u009b\u00d8\u00ff\u0081\u00c8.\u00eb3".length();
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
lbl92:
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
lbl105:
                    // 1 sources

                    ** continue;
                }
            }
            PanelTab.t = var11_12;
            PanelTab.u = new Integer[11];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -6103672037894309849L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        PanelTab.B = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static NumberFormatException c(NumberFormatException numberFormatException) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6D48;
        if (j[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PanelTab", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            PanelTab.j[n11] = PanelTab.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PanelTab.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PanelTab" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x567A;
        if (u[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = t[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PanelTab", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PanelTab.u[n11] = n12;
        }
        return u[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PanelTab.d(n10, l10);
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
            throw new RuntimeException("su/catlean/PanelTab" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PanelTab.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PanelTab.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

