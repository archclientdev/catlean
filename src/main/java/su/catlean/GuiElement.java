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
import su.catlean.ClickGuiState;
import su.catlean.GuiUtil14;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ChatMacro;
import su.catlean.KeyNames;
import su.catlean.ReflectionInterop;
import su.catlean.Internal34;
import su.catlean.Easing;
import su.catlean.GuiSearch;
import su.catlean.ItemMacro;
import su.catlean.ColorPalette;

public final class GuiElement
extends GuiUtil14 {
    @NotNull
    private Internal34 z;
    @NotNull
    private final ClickGuiState W;
    private static String[] o;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map b;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    public GuiElement(long a10, @NotNull Internal34 macros) {
        long l10 = (a10 = a ^ a10) ^ 0x5259E0B684D2L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(macros, (String)((Object)GuiElement.a("v", (int)20473, (long)(0x63B3A7E8091BF0A9L ^ a10))));
        this.z = macros;
        this.W = new ClickGuiState(Easing.OUT_QUINT, h, (short)n10, (short)n11, n12);
    }

    @NotNull
    public final Internal34 i() {
        return this.z;
    }

    public final void z(@NotNull Internal34 s62, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(s62, (String)((Object)GuiElement.a("v", (int)26031, (long)(0x3D4DF1372CCBD55DL ^ a10))));
        this.z = s62;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block95: {
            block94: {
                block92: {
                    block93: {
                        block91: {
                            block88: {
                                block89: {
                                    block90: {
                                        block86: {
                                            block87: {
                                                block96: {
                                                    block84: {
                                                        block83: {
                                                            block85: {
                                                                block82: {
                                                                    block80: {
                                                                        block79: {
                                                                            block81: {
                                                                                block78: {
                                                                                    block77: {
                                                                                        block72: {
                                                                                            block75: {
                                                                                                block74: {
                                                                                                    block76: {
                                                                                                        block73: {
                                                                                                            block70: {
                                                                                                                block69: {
                                                                                                                    block71: {
                                                                                                                        block68: {
                                                                                                                            EnumHolder135 = a;
                                                                                                                            var8_7 = EnumHolder135 ^ 21249269972277L;
                                                                                                                            var10_8 = EnumHolder135 ^ 104055604369292L;
                                                                                                                            Proxy = EnumHolder135 ^ 9475175282101L;
                                                                                                                            var12_9 = (int)(Proxy >>> 32);
                                                                                                                            var13_10 = (int)(Proxy << 32 >>> 48);
                                                                                                                            var14_11 = (int)(Proxy << 48 >>> 48);
                                                                                                                            var15_12 = EnumHolder135 ^ 82764068514737L;
                                                                                                                            var17_13 = EnumHolder135 ^ 26017145320967L;
                                                                                                                            var19_14 = EnumHolder135 ^ 125113463810389L;
                                                                                                                            var21_15 = EnumHolder135 ^ 89716471336024L;
                                                                                                                            var23_16 = EnumHolder135 ^ 77965725810454L;
                                                                                                                            var25_17 = EnumHolder135 ^ 132175083151262L;
                                                                                                                            ShaderManager = ReflectionInterop.a("A", (long)-4912902061350531539L, (long)a);
                                                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiElement.a("v", (int)6406, (long)(4994875517041587437L ^ a)));
                                                                                                                            var30_18 = ShaderManager;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    Internal36 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                                                                                                    if (var30_18 != null) break block68;
                                                                                                                                    if (Internal36 > 0) break block69;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                cfr_temp_0 = mouseX - (x + 70.0f);
                                                                                                                                Internal36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                            }
                                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (var30_18 != null) break block70;
                                                                                                                                if (Internal36 > 0) break block71;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            Internal36 = (float)true;
                                                                                                                            break block70;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    Internal36 = (float)false;
                                                                                                                    break block70;
                                                                                                                }
                                                                                                                Internal36 = (float)false;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (a > 0L) {
                                                                                                                            if (Internal36 == false) break block72;
                                                                                                                            Internal36 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                                                                                        }
                                                                                                                        RenderUtil08 = var30_18;
                                                                                                                        if (a >= 0L) {
                                                                                                                            if (RenderUtil08 != null) break block73;
                                                                                                                        }
                                                                                                                        ** GOTO lbl90
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    if (Internal36 > 0) break block74;
                                                                                                                }
                                                                                                                catch (NumberFormatException v10) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                cfr_tempFixall = mouseY - (y + 25.0f);
                                                                                                                Internal36 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                                            }
                                                                                                            catch (NumberFormatException v11) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                RenderUtil08 = var30_18;
lbl90:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (RenderUtil08 != null) break block75;
                                                                                                                if (Internal36 > 0) break block76;
                                                                                                            }
                                                                                                            catch (NumberFormatException v12) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            Internal36 = (float)true;
                                                                                                            break block75;
                                                                                                        }
                                                                                                        catch (NumberFormatException v13) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    Internal36 = (float)false;
                                                                                                    break block75;
                                                                                                }
                                                                                                Internal36 = (float)false;
                                                                                            }
                                                                                            try {
                                                                                                if (a <= 0L) break block77;
                                                                                                if (Internal36 == false) break block72;
                                                                                                Internal36 = (float)true;
                                                                                                break block77;
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        Internal36 = (float)false;
                                                                                    }
                                                                                    var31_19 = Internal36;
                                                                                    try {
                                                                                        v15 = GuiSearch.G;
                                                                                        v16 = var31_19 != false ? (GuiUtil14)this : GuiSearch.G.G();
                                                                                    }
                                                                                    catch (NumberFormatException v17) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    try {
                                                                                        v15.H(v16);
                                                                                        v18 = this.W;
                                                                                        v19 = var31_19 != false ? 1.0f : 0.0f;
                                                                                    }
                                                                                    catch (NumberFormatException v20) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    try {
                                                                                        v18.j(v19, var8_7);
                                                                                        v21 = RenderUtil.E;
                                                                                        v22 = ColorPalette.I.a();
                                                                                        v23 = ColorPalette.I.U();
                                                                                        v24 = this.z.X() != false ? 1.0f : 0.0f;
                                                                                    }
                                                                                    catch (NumberFormatException v25) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var27_20 = v24;
                                                                                    var28_21 = v23;
                                                                                    var29_22 = v22;
                                                                                    var32_23 = v21.c(var10_8, var29_22, var28_21, var27_20);
                                                                                    try {
                                                                                        v26 = RenderUtil.E;
                                                                                        v27 = ColorPalette.I.p();
                                                                                        v28 = ColorPalette.I.V();
                                                                                        v29 = this.z.X() != false ? 1.0f : 0.0f;
                                                                                    }
                                                                                    catch (NumberFormatException v30) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var27_20 = v29;
                                                                                    var28_21 = v28;
                                                                                    var29_22 = v27;
                                                                                    var33_24 = v26.c(var10_8, var29_22, var28_21, var27_20);
                                                                                    v31 = context.getMatrices();
                                                                                    Intrinsics.checkNotNullExpressionValue(v31, (String)GuiElement.a("v", (int)12394, (long)(3390062310702751117L ^ a)));
                                                                                    ReflectionUtil02.M(v31, x + 4.0f, y, 70.0f, 25.0f, WatermarkWidget.0f, var12_9, WatermarkWidget.5f + this.W.a(), 1.0f, (char)var13_10, 1.0f, var32_23, var33_24, 0.0f, 0.0f, (short)var14_11, 0.0f, (int)GuiElement.b("s", (int)27245, (long)(34382118948035372L ^ a)), null);
                                                                                    v32 = context.getMatrices();
                                                                                    Intrinsics.checkNotNullExpressionValue(v32, (String)GuiElement.a("v", (int)12537, (long)(4878393247279684887L ^ a)));
                                                                                    ReflectionUtil02.M(v32, x + 54.0f, y + 5.0f, 15.0f, 15.0f, WatermarkWidget.0f, var12_9, WatermarkWidget.0f, 0.0f, (char)var13_10, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var14_11, 0.0f, (int)GuiElement.b("s", (int)12088, (long)(1691768132110458488L ^ a)), null);
                                                                                    var34_25 = x + 54.0f;
                                                                                    try {
                                                                                        try {
                                                                                            cfr_temp_2 = mouseX - (x + 69.0f);
                                                                                            v33 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                                            v34 = var30_18;
                                                                                            if (a >= 0L) {
                                                                                                if (v34 != null) break block78;
                                                                                                if (v33 > 0) break block79;
                                                                                            }
                                                                                            ** GOTO lbl195
                                                                                        }
                                                                                        catch (NumberFormatException v35) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v33 = var34_25 == mouseX ? 0 : (var34_25 < mouseX ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v36) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v34 = var30_18;
lbl195:
                                                                                        // WatermarkWidget sources

                                                                                        if (v34 != null) break block80;
                                                                                        if (v33 > 0) break block81;
                                                                                    }
                                                                                    catch (NumberFormatException v37) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v33 = (float)true;
                                                                                    break block80;
                                                                                }
                                                                                catch (NumberFormatException v38) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v33 = (float)false;
                                                                            break block80;
                                                                        }
                                                                        v33 = (float)false;
                                                                    }
                                                                    if (v33 == false) break block96;
                                                                    var34_25 = y + 5.0f;
                                                                    try {
                                                                        try {
                                                                            cfr_temp_3 = mouseY - (y + 20.0f);
                                                                            v39 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                                            v40 = var30_18;
                                                                            if (a >= 0L) {
                                                                                if (v40 != null) break block82;
                                                                                if (v39 > 0) break block83;
                                                                            }
                                                                            ** GOTO lbl240
                                                                        }
                                                                        catch (NumberFormatException v41) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v39 = var34_25 == mouseY ? 0 : (var34_25 < mouseY ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v42) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v40 = var30_18;
lbl240:
                                                                        // WatermarkWidget sources

                                                                        if (v40 != null) break block84;
                                                                        if (v39 > 0) break block85;
                                                                    }
                                                                    catch (NumberFormatException v43) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v39 = (float)true;
                                                                    break block84;
                                                                }
                                                                catch (NumberFormatException v44) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v39 = (float)false;
                                                            break block84;
                                                        }
                                                        v39 = (float)false;
                                                    }
                                                    try {
                                                        if (v39 != false) {
                                                            GuiSearch.G.y(true);
                                                        }
                                                    }
                                                    catch (NumberFormatException v45) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v46 = ReflectionUtil61.D(var23_16);
                                                v47 = this.z.L();
                                                v48 = Color.WHITE;
                                                Intrinsics.checkNotNullExpressionValue(v48, (String)GuiElement.a("v", (int)25333, (long)(8533075639798353695L ^ a)));
                                                v46.o(var17_13, context, v47, x + 6.0f, y, v48);
                                                var35_27 = this.z;
                                                try {
                                                    try {
                                                        v49 = var35_27 instanceof ChatMacro;
                                                        if (a < 0L || var30_18 != null) break block86;
                                                        if (v49 == 0) break block87;
                                                    }
                                                    catch (NumberFormatException v50) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v51 = GuiElement.a("v", (int)9308, (long)(3349165969614047674L ^ a));
                                                    break block88;
                                                }
                                                catch (NumberFormatException v52) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v49 = var35_27 instanceof ItemMacro;
                                        }
                                        try {
                                            if (a <= 0L) break block89;
                                            if (v49 == 0) break block90;
                                            v51 = GuiElement.a("v", (int)15215, (long)(4877068845899847299L ^ a));
                                            break block88;
                                        }
                                        catch (NumberFormatException v53) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v49 = 27522;
                                }
                                v51 = GuiElement.a("v", (int)v49, (long)(4358145840872244843L ^ a));
                            }
                            var34_26 = v51;
                            v54 = ReflectionUtil61.D(var23_16);
                            v55 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(v55, (String)GuiElement.a("v", (int)22704, (long)(2806451590068434264L ^ a)));
                            v54.o(var17_13, context, (String)var34_26, x + 6.0f, y + 11.0f, RenderUtil.E.e(var19_14, v55, 0.7f));
                            context.getMatrices().pushMatrix();
                            var36_28 = var35_27 = KeyNames.K.m(this.z.f().y(), var15_12);
                            try {
                                try {
                                    try {
                                        v56 = var35_27.length();
                                        v57 = 1;
                                        if (a <= 0L || var30_18 != null) break block91;
                                        if (v56 <= v57) break block92;
                                    }
                                    catch (NumberFormatException v58) {
                                        throw new NumberFormatException();
                                    }
                                    context.getMatrices().translate(x + 54.0f + 7.5f, y + 5.0f + 7.5f);
                                    context.getMatrices().scale(0.5f, 0.5f);
                                    context.getMatrices().translate(-(x + 54.0f + 7.5f), -(y + 5.0f + 7.5f));
                                    v59 = var35_27;
                                    if (var30_18 != null) break block93;
                                }
                                catch (NumberFormatException v60) {
                                    throw new NumberFormatException();
                                }
                                v56 = v59.length();
                                v57 = 5;
                            }
                            catch (NumberFormatException v61) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (v56 <= v57) break block92;
                            v62 = var35_27.substring(0, 4);
                            v59 = v62;
                            Intrinsics.checkNotNullExpressionValue(v62, (String)GuiElement.a("v", (int)26827, (long)(3099733240737252644L ^ a)));
                        }
                        catch (NumberFormatException v63) {
                            throw new NumberFormatException();
                        }
                    }
                    var36_28 = v59;
                }
                try {
                    v64 = ReflectionUtil61.C(var25_17);
                    v65 = context;
                    v66 = Intrinsics.areEqual(GuiSearch.G.p(), this);
                    if (a >= 0L) {
                        if (v66 == 0) break block94;
                        v66 = 20227;
                    }
                    v67 = StringsKt.dropLast((String)GuiElement.a("v", (int)v66, (long)(7796450094277124846L ^ a)), 3 - (int)((double)4 * ((double)(System.currentTimeMillis() % (long)GuiElement.b("s", (int)18831, (long)(8631186490744797388L ^ a))) / 700.0)));
                    break block95;
                }
                catch (NumberFormatException v68) {
                    throw new NumberFormatException();
                }
            }
            v67 = var36_28;
        }
        v69 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v69, (String)GuiElement.a("v", (int)22704, (long)(2806451590068434264L ^ a)));
        v64.R(v65, (String)v67, x + 61.5f, y + 11.0f, var21_15, RenderUtil.E.e(var19_14, v69, 0.7f));
        context.getMatrices().popMatrix();
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        return false;
    }

    public static void x(String[] stringArray) {
        o = stringArray;
    }

    public static String[] t() {
        return o;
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
                            GuiElement.a = KeyCombiner.a(3446396835721365594L, 5074639973960999373L, MethodHandles.lookup().lookupClass()).a(68272034350668L);
                            var25 = GuiElement.a ^ 27396149412096L;
                            GuiElement.b = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)-5173398574818653449L, (long)var25);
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
                            var23_3 = new String[12];
                            var21_4 = 0;
                            var20_5 = "\u00afT\u00d59y\u00f9\t\u00dc\u00e1\u00b9\u0001\u0089\u0083\u00b7b\u001c\u0010(K\u0089*L\u00b8\u00d5\u0097y\u00ed,\u001a\u0092\r\u008c\u00b3\u0018\u0019\u0007\u00b5\u00840Y\u0005\u0010$\u0002\u00b6W\u0093\u001c\u00b0Z'\u00b4\u00d3\u0099\u0083\u0015]X \u0007)+\u00d5*.\u00c4\u001cax\u00ba?Y\u0082\u000b\u00c1h\u00b0O_\u00d8\u0096\u0093B<\u0094\u00cc}\u00dd(\u00ab#\u0010L?\u00d8\u0000\u00bd'-\u0015\u00f1\u0003\u0087\u00b4\n\u0090\u009b\u00fd\u0010\u00ee\u00c3\u00ff\u00de\u00b1u\u00f4\u00adC\u00a0\u001d\u00e4\t#5\u00e4\u0010\u0087\u007f\u00de\u0013\u0005\u00fc\u00a7\u00b2\u00c8\u0005B\u00c9\u0002\u00d2H$\u0010\u00c6\u0018\u001fr\n\u008fu\u00fa\u00d4\u00ab\b\u00da\u00fa\u0085gz\u0010\u00ba\u00a8%\u00dbHF\u0089\u0089c\u00ec\u00af+-\u00b8\\\u0006\u0010\u0089\u0099\u0082\u00fb,\u009f(\u00dc\u0084\u00b6\u00b6\u0083t\n\u00b7\u00f9";
                            var22_6 = "\u00afT\u00d59y\u00f9\t\u00dc\u00e1\u00b9\u0001\u0089\u0083\u00b7b\u001c\u0010(K\u0089*L\u00b8\u00d5\u0097y\u00ed,\u001a\u0092\r\u008c\u00b3\u0018\u0019\u0007\u00b5\u00840Y\u0005\u0010$\u0002\u00b6W\u0093\u001c\u00b0Z'\u00b4\u00d3\u0099\u0083\u0015]X \u0007)+\u00d5*.\u00c4\u001cax\u00ba?Y\u0082\u000b\u00c1h\u00b0O_\u00d8\u0096\u0093B<\u0094\u00cc}\u00dd(\u00ab#\u0010L?\u00d8\u0000\u00bd'-\u0015\u00f1\u0003\u0087\u00b4\n\u0090\u009b\u00fd\u0010\u00ee\u00c3\u00ff\u00de\u00b1u\u00f4\u00adC\u00a0\u001d\u00e4\t#5\u00e4\u0010\u0087\u007f\u00de\u0013\u0005\u00fc\u00a7\u00b2\u00c8\u0005B\u00c9\u0002\u00d2H$\u0010\u00c6\u0018\u001fr\n\u008fu\u00fa\u00d4\u00ab\b\u00da\u00fa\u0085gz\u0010\u00ba\u00a8%\u00dbHF\u0089\u0089c\u00ec\u00af+-\u00b8\\\u0006\u0010\u0089\u0099\u0082\u00fb,\u009f(\u00dc\u0084\u00b6\u00b6\u0083t\n\u00b7\u00f9".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GuiElement.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u007f\u00ff&\u00b0<\u00e6\u00b77\u00e8\u00ea\u007f:,BiE \u009a\u00ef\u00f4\u00f3\u0002y\u001a\n\u009ar\u00f7[\u00a1\u00df4\u00ef\u00c9\u009f-J\u0099\u00af\u00f8\u00df\u00f5\u00af\u001bj\b\u00d2\u008e\u00bc";
                                var22_6 = "\u007f\u00ff&\u00b0<\u00e6\u00b77\u00e8\u00ea\u007f:,BiE \u009a\u00ef\u00f4\u00f3\u0002y\u001a\n\u009ar\u00f7[\u00a1\u00df4\u00ef\u00c9\u009f-J\u0099\u00af\u00f8\u00df\u00f5\u00af\u001bj\b\u00d2\u008e\u00bc".length();
                                var19_7 = 16;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GuiElement.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block16;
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
                    GuiElement.c = var23_3;
                    GuiElement.d = new String[12];
                    GuiElement.g = new HashMap<K, V>(13);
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
                    var11_12 = new long[3];
                    var8_13 = 0;
                    var9_14 = "\u009eJ\u0006\u0004LG\u00e4\u0007\u0014\u00c4\\\u008fA\u0013YFD\u00ff8>\u00ba\u00a4f\u00af";
                    var10_15 = "\u009eJ\u0006\u0004LG\u00e4\u0007\u0014\u00c4\\\u008fA\u0013YFD\u00ff8>\u00ba\u00a4f\u00af".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl74:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            GuiElement.e = var11_12;
            GuiElement.f = new Integer[3];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl100:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = -4118260821272699578L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiElement.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x172C;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])b.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    b.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiElement", exception);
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
            GuiElement.d[n11] = GuiElement.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiElement.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xB81;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiElement", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiElement.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiElement.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiElement.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

