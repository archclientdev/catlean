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
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiUtil25;
import su.catlean.ColorPalette;

public final class GuiComponentState
implements GuiUtil25 {
    @NotNull
    private String J = "";
    private int S;
    private boolean v;
    private boolean f;
    private boolean q;
    private boolean I;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    @NotNull
    public final String i() {
        return this.J;
    }

    public final void y(int a10, char a11, @NotNull String string, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(string, (String)((Object)GuiComponentState.a("g", (int)12703, (long)(0xAEEE1E9DBDCD0D4L ^ l10))));
        this.J = string;
    }

    public final int r() {
        return this.S;
    }

    public final void O(int n10) {
        this.S = n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void A(@NotNull DrawContext context, float x, float y, float mouseX, float mouseY, long a) {
        block143: {
            block142: {
                block141: {
                    block140: {
                        block139: {
                            block138: {
                                block136: {
                                    block137: {
                                        block134: {
                                            block133: {
                                                block135: {
                                                    block132: {
                                                        block130: {
                                                            block129: {
                                                                block131: {
                                                                    block128: {
                                                                        block126: {
                                                                            block127: {
                                                                                block124: {
                                                                                    block123: {
                                                                                        block125: {
                                                                                            block122: {
                                                                                                block120: {
                                                                                                    block119: {
                                                                                                        block121: {
                                                                                                            block118: {
                                                                                                                block116: {
                                                                                                                    block117: {
                                                                                                                        block114: {
                                                                                                                            block113: {
                                                                                                                                block115: {
                                                                                                                                    block112: {
                                                                                                                                        block110: {
                                                                                                                                            block109: {
                                                                                                                                                block111: {
                                                                                                                                                    block108: {
                                                                                                                                                        block105: {
                                                                                                                                                            block106: {
                                                                                                                                                                block107: {
                                                                                                                                                                    block103: {
                                                                                                                                                                        block104: {
                                                                                                                                                                            block101: {
                                                                                                                                                                                block100: {
                                                                                                                                                                                    block102: {
                                                                                                                                                                                        block99: {
                                                                                                                                                                                            block97: {
                                                                                                                                                                                                block96: {
                                                                                                                                                                                                    block98: {
                                                                                                                                                                                                        block95: {
                                                                                                                                                                                                            EnumHolder135 = a;
                                                                                                                                                                                                            Proxy = EnumHolder135 ^ 122597894190800L;
                                                                                                                                                                                                            var8_7 = (int)(Proxy >>> 32);
                                                                                                                                                                                                            var9_8 = (int)(Proxy << 32 >>> 48);
                                                                                                                                                                                                            var10_9 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                                                            var11_10 = EnumHolder135 ^ 123931301148002L;
                                                                                                                                                                                                            var13_11 = EnumHolder135 ^ 25102608181808L;
                                                                                                                                                                                                            var15_12 = EnumHolder135 ^ 59949858000701L;
                                                                                                                                                                                                            var17_13 = EnumHolder135 ^ 37341938728051L;
                                                                                                                                                                                                            ShaderManager = EnumHolder135 ^ 92225268019507L;
                                                                                                                                                                                                            var19_14 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                                            var20_15 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                                                                            var21_16 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                                                            Internal36 = ReflectionInterop.a("A", (long)-5137276197491651256L, (long)a);
                                                                                                                                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiComponentState.a("g", (int)31007, (long)(8716873879838711220L ^ a)));
                                                                                                                                                                                                            var27_17 = Internal36;
                                                                                                                                                                                                            var28_18 = x + 43.0f;
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    cfr_temp_0 = mouseX - (x + 77.0f);
                                                                                                                                                                                                                    ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                                                                                    if (var27_17 != null) break block95;
                                                                                                                                                                                                                    if (ReflectionUtil156 > 0) break block96;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                ReflectionUtil156 = var28_18 == mouseX ? 0 : (var28_18 < mouseX ? -1 : 1);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (var27_17 != null) break block97;
                                                                                                                                                                                                                if (ReflectionUtil156 > 0) break block98;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            ReflectionUtil156 = (float)true;
                                                                                                                                                                                                            break block97;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ReflectionUtil156 = (float)false;
                                                                                                                                                                                                    break block97;
                                                                                                                                                                                                }
                                                                                                                                                                                                ReflectionUtil156 = (float)false;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (ReflectionUtil156 == false) break block104;
                                                                                                                                                                                            var28_18 = y + 45.0f;
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    cfr_tempFixall = mouseY - (y + 58.0f);
                                                                                                                                                                                                    ItemUtil10 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                                                                                                                                    v10 = var27_17;
                                                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                                                        if (v10 != null) break block99;
                                                                                                                                                                                                        if (ItemUtil10 > 0) break block100;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl86
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                ItemUtil10 = var28_18 == mouseY ? 0 : (var28_18 < mouseY ? -1 : 1);
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v12) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                v10 = var27_17;
lbl86:
                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                if (v10 != null) break block101;
                                                                                                                                                                                                if (ItemUtil10 > 0) break block102;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v13) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                            ItemUtil10 = 1;
                                                                                                                                                                                            break block101;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v14) {
                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    ItemUtil10 = 0;
                                                                                                                                                                                    break block101;
                                                                                                                                                                                }
                                                                                                                                                                                ItemUtil10 = 0;
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                if (a <= 0L) break block103;
                                                                                                                                                                                if (ItemUtil10 == 0) break block104;
                                                                                                                                                                                ItemUtil10 = 1;
                                                                                                                                                                                break block103;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v15) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        ItemUtil10 = 0;
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            this.v = ItemUtil10;
                                                                                                                                                                            v16 = context.getMatrices();
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v16, (String)GuiComponentState.a("g", (int)31690, (long)(3120957167057788771L ^ a)));
                                                                                                                                                                            ReflectionUtil02.M(v16, x, y, 120.0f, 66.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiComponentState.b("z", (int)31126, (long)(2526119626623675094L ^ a)), null);
                                                                                                                                                                            v17 = context.getMatrices();
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v17, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                                                                                                                                                                            ReflectionUtil02.M(v17, x + 43.0f, y + 45.0f, 34.0f, 13.0f, 4.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiComponentState.b("z", (int)27371, (long)(7807148834252487079L ^ a)), null);
                                                                                                                                                                            v18 = ReflectionUtil61.D(var17_13);
                                                                                                                                                                            v19 = context;
                                                                                                                                                                            v20 /* !! */  = this.J;
                                                                                                                                                                            if (a > 0L) {
                                                                                                                                                                                if (var27_17 != null) break block105;
                                                                                                                                                                                v20 /* !! */  = v20 /* !! */ ;
                                                                                                                                                                            }
                                                                                                                                                                            v21 = StringsKt.isBlank(v20 /* !! */ );
                                                                                                                                                                            if (a <= 0L) break block106;
                                                                                                                                                                            if (v21 == 0) break block107;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v22) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        v23 = GuiComponentState.a("g", (int)910, (long)(5923951878416213800L ^ a));
                                                                                                                                                                        break block105;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v24) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v21 = 27570;
                                                                                                                                                            }
                                                                                                                                                            v23 = GuiComponentState.a("g", (int)v21, (long)(487621393077817111L ^ a));
                                                                                                                                                        }
                                                                                                                                                        v25 = x + (float)GuiComponentState.b("z", (int)19029, (long)(3505123061009864977L ^ a));
                                                                                                                                                        v26 = Color.WHITE;
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v26, (String)GuiComponentState.a("g", (int)24408, (long)(3804521146042481650L ^ a)));
                                                                                                                                                        var22_22 = v26;
                                                                                                                                                        var23_23 = y + 46.0f;
                                                                                                                                                        var24_24 = v25;
                                                                                                                                                        var25_25 = v23;
                                                                                                                                                        var26_26 = v19;
                                                                                                                                                        v18.o(var11_10, var26_26, (String)var25_25, var24_24, var23_23, var22_22);
                                                                                                                                                        v27 = context.getMatrices();
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v27, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                                                                                                                                                        ReflectionUtil02.M(v27, x + 5.0f, y + 5.0f, 110.0f, 13.0f, 3.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiComponentState.b("z", (int)27371, (long)(7807148834252487079L ^ a)), null);
                                                                                                                                                        v28 = context.getMatrices();
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v28, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                                                                                                                                                        var28_19 = new Color[1];
                                                                                                                                                        try {
                                                                                                                                                            var28_19[0] = new Color((int)GuiComponentState.b("z", (int)524, (long)(7442552639181492555L ^ a)), true);
                                                                                                                                                            RenderUtil.E.r(v28, (short)var19_14, x + 33.0f, y + 9.0f, var20_15, 0.5f, var21_16, 7.0f, var28_19);
                                                                                                                                                            v29 = ReflectionUtil61.D(var17_13);
                                                                                                                                                            v30 = GuiComponentState.a("g", (int)27942, (long)(2449955694041876873L ^ a));
                                                                                                                                                            v31 = Color.WHITE;
                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v31, (String)GuiComponentState.a("g", (int)13392, (long)(2467025403652739316L ^ a)));
                                                                                                                                                            v29.o(var11_10, context, (String)v30, x + 8.0f, y + 6.0f, v31);
                                                                                                                                                            v32 = ReflectionUtil61.D(var17_13);
                                                                                                                                                            v33 = context;
                                                                                                                                                            v34 = this.J;
                                                                                                                                                            v35 = System.currentTimeMillis() % (long)GuiComponentState.b("z", (int)18829, (long)(4023519021692312264L ^ a)) > GuiComponentState.i ? "" : "|";
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v36) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v37 = v34 + v35;
                                                                                                                                                        v38 = Color.WHITE;
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v38, (String)GuiComponentState.a("g", (int)13392, (long)(2467025403652739316L ^ a)));
                                                                                                                                                        var22_22 = RenderUtil.E.e(var13_11, v38, 0.8f);
                                                                                                                                                        var23_23 = y + 6.0f;
                                                                                                                                                        var24_24 = x + 37.0f;
                                                                                                                                                        var25_25 = v37;
                                                                                                                                                        var26_26 = v33;
                                                                                                                                                        v32.o(var11_10, var26_26, (String)var25_25, var24_24, var23_23, var22_22);
                                                                                                                                                        v39 = context.getMatrices();
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v39, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                                                                                                                                                        ReflectionUtil02.M(v39, x + 5.0f, y + 25.0f, 110.0f, 13.0f, 3.0f, var8_7, WatermarkWidget.0f, 0.1f, (char)var9_8, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var10_9, 0.0f, (int)GuiComponentState.b("z", (int)27371, (long)(7807148834252487079L ^ a)), null);
                                                                                                                                                        var28_20 = x + 5.0f;
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                cfr_temp_2 = mouseX - (x + 41.0f);
                                                                                                                                                                v40 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                                                                                                                v41 = var27_17;
                                                                                                                                                                if (a >= 0L) {
                                                                                                                                                                    if (v41 != null) break block108;
                                                                                                                                                                    if (v40 > 0) break block109;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl220
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v42) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            v40 = var28_20 == mouseX ? 0 : (var28_20 < mouseX ? -1 : 1);
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v43) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v41 = var27_17;
lbl220:
                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                            if (v41 != null) break block110;
                                                                                                                                                            if (v40 > 0) break block111;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v44) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v40 = (float)true;
                                                                                                                                                        break block110;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v45) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v40 = (float)false;
                                                                                                                                                break block110;
                                                                                                                                            }
                                                                                                                                            v40 = (float)false;
                                                                                                                                        }
                                                                                                                                        if (v40 == false) break block117;
                                                                                                                                        var28_20 = y + 25.0f;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                cfr_temp_3 = mouseY - (y + 38.0f);
                                                                                                                                                v46 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                                                                                                                v47 = var27_17;
                                                                                                                                                if (a > 0L) {
                                                                                                                                                    if (v47 != null) break block112;
                                                                                                                                                    if (v46 > 0) break block113;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl265
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v48) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            v46 = var28_20 == mouseY ? 0 : (var28_20 < mouseY ? -1 : 1);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v49) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v47 = var27_17;
lbl265:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            if (v47 != null) break block114;
                                                                                                                                            if (v46 > 0) break block115;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v50) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        v46 = 1;
                                                                                                                                        break block114;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v51) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v46 = 0;
                                                                                                                                break block114;
                                                                                                                            }
                                                                                                                            v46 = 0;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (a <= 0L) break block116;
                                                                                                                            if (v46 == 0) break block117;
                                                                                                                            v46 = 1;
                                                                                                                            break block116;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v52) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v46 = 0;
                                                                                                                }
                                                                                                                this.f = v46;
                                                                                                                var28_20 = x + 42.0f;
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        cfr_temp_4 = mouseX - (x + 77.0f);
                                                                                                                        v53 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                                                                                                        v54 = var27_17;
                                                                                                                        if (a > 0L) {
                                                                                                                            if (v54 != null) break block118;
                                                                                                                            if (v53 > 0) break block119;
                                                                                                                        }
                                                                                                                        ** GOTO lbl322
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v55) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    v53 = var28_20 == mouseX ? 0 : (var28_20 < mouseX ? -1 : 1);
                                                                                                                }
                                                                                                                catch (NumberFormatException v56) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v54 = var27_17;
lbl322:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (v54 != null) break block120;
                                                                                                                    if (v53 > 0) break block121;
                                                                                                                }
                                                                                                                catch (NumberFormatException v57) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v53 = (float)true;
                                                                                                                break block120;
                                                                                                            }
                                                                                                            catch (NumberFormatException v58) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        v53 = (float)false;
                                                                                                        break block120;
                                                                                                    }
                                                                                                    v53 = (float)false;
                                                                                                }
                                                                                                if (v53 == false) break block127;
                                                                                                var28_20 = y + 25.0f;
                                                                                                try {
                                                                                                    try {
                                                                                                        cfr_temp_5 = mouseY - (y + 38.0f);
                                                                                                        v59 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
                                                                                                        v60 = var27_17;
                                                                                                        if (a >= 0L) {
                                                                                                            if (v60 != null) break block122;
                                                                                                            if (v59 > 0) break block123;
                                                                                                        }
                                                                                                        ** GOTO lbl367
                                                                                                    }
                                                                                                    catch (NumberFormatException v61) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v59 = var28_20 == mouseY ? 0 : (var28_20 < mouseY ? -1 : 1);
                                                                                                }
                                                                                                catch (NumberFormatException v62) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    v60 = var27_17;
lbl367:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v60 != null) break block124;
                                                                                                    if (v59 > 0) break block125;
                                                                                                }
                                                                                                catch (NumberFormatException v63) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v59 = 1;
                                                                                                break block124;
                                                                                            }
                                                                                            catch (NumberFormatException v64) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        v59 = 0;
                                                                                        break block124;
                                                                                    }
                                                                                    v59 = 0;
                                                                                }
                                                                                try {
                                                                                    if (a <= 0L) break block126;
                                                                                    if (v59 == 0) break block127;
                                                                                    v59 = 1;
                                                                                    break block126;
                                                                                }
                                                                                catch (NumberFormatException v65) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v59 = 0;
                                                                        }
                                                                        this.q = v59;
                                                                        var28_20 = x + 78.0f;
                                                                        try {
                                                                            try {
                                                                                cfr_temp_6 = mouseX - (x + 100.0f);
                                                                                v66 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                                                                                v67 = var27_17;
                                                                                if (a > 0L) {
                                                                                    if (v67 != null) break block128;
                                                                                    if (v66 > 0) break block129;
                                                                                }
                                                                                ** GOTO lbl424
                                                                            }
                                                                            catch (NumberFormatException v68) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v66 = var28_20 == mouseX ? 0 : (var28_20 < mouseX ? -1 : 1);
                                                                        }
                                                                        catch (NumberFormatException v69) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            v67 = var27_17;
lbl424:
                                                                            // WatermarkWidget sources

                                                                            if (v67 != null) break block130;
                                                                            if (v66 > 0) break block131;
                                                                        }
                                                                        catch (NumberFormatException v70) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v66 = (float)true;
                                                                        break block130;
                                                                    }
                                                                    catch (NumberFormatException v71) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v66 = (float)false;
                                                                break block130;
                                                            }
                                                            v66 = (float)false;
                                                        }
                                                        if (v66 == false) break block137;
                                                        var28_20 = y + 25.0f;
                                                        try {
                                                            try {
                                                                cfr_temp_7 = mouseY - (y + 38.0f);
                                                                v72 = cfr_temp_7 == 0.0f ? 0 : (cfr_temp_7 < 0.0f ? -1 : 1);
                                                                v73 = var27_17;
                                                                if (a >= 0L) {
                                                                    if (v73 != null) break block132;
                                                                    if (v72 > 0) break block133;
                                                                }
                                                                ** GOTO lbl469
                                                            }
                                                            catch (NumberFormatException v74) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v72 = var28_20 == mouseY ? 0 : (var28_20 < mouseY ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v75) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v73 = var27_17;
lbl469:
                                                            // WatermarkWidget sources

                                                            if (v73 != null) break block134;
                                                            if (v72 > 0) break block135;
                                                        }
                                                        catch (NumberFormatException v76) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v72 = 1;
                                                        break block134;
                                                    }
                                                    catch (NumberFormatException v77) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v72 = 0;
                                                break block134;
                                            }
                                            v72 = 0;
                                        }
                                        try {
                                            if (a < 0L) break block136;
                                            if (v72 == 0) break block137;
                                            v72 = 1;
                                            break block136;
                                        }
                                        catch (NumberFormatException v78) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v72 = 0;
                                }
                                try {
                                    this.I = v72;
                                    v79 = ReflectionUtil61.D(var17_13);
                                    v80 = context;
                                    v81 = GuiComponentState.a("g", (int)18057, (long)(4016757205673697829L ^ a));
                                    v82 = x + 23.0f;
                                    v83 = y + 30.0f;
                                    if (this.S != 0) break block138;
                                    v84 = Color.WHITE;
                                    break block139;
                                }
                                catch (NumberFormatException v85) {
                                    throw new NumberFormatException();
                                }
                            }
                            v86 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(v86, (String)GuiComponentState.a("g", (int)13392, (long)(2467025403652739316L ^ a)));
                            v84 = RenderUtil.E.e(var13_11, v86, 0.3f);
                        }
                        var28_21 /* !! */  = v84;
                        Intrinsics.checkNotNull(var28_21 /* !! */ );
                        v79.R(v80, (String)v81, v82, v83, var15_12, (Color)var28_21 /* !! */ );
                        v87 = context.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(v87, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                        var28_21 /* !! */  = new Color[1];
                        try {
                            var28_21 /* !! */ [0] = new Color((int)GuiComponentState.b("z", (int)25397, (long)(7346508942079881334L ^ a)), true);
                            RenderUtil.E.r(v87, (short)var19_14, x + 41.0f, y + 29.0f, var20_15, 0.5f, var21_16, 7.0f, var28_21 /* !! */ );
                            v88 = ReflectionUtil61.D(var17_13);
                            v89 = context;
                            v90 = GuiComponentState.a("g", (int)30004, (long)(8652979901995831705L ^ a));
                            v91 = x + 58.0f;
                            v92 = y + 30.0f;
                            if (this.S != 1) break block140;
                            v93 = Color.WHITE;
                            break block141;
                        }
                        catch (NumberFormatException v94) {
                            throw new NumberFormatException();
                        }
                    }
                    v95 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(v95, (String)GuiComponentState.a("g", (int)13392, (long)(2467025403652739316L ^ a)));
                    v93 = RenderUtil.E.e(var13_11, v95, 0.3f);
                }
                var28_21 /* !! */  = v93;
                Intrinsics.checkNotNull(var28_21 /* !! */ );
                v88.R(v89, (String)v90, v91, v92, var15_12, (Color)var28_21 /* !! */ );
                v96 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v96, (String)GuiComponentState.a("g", (int)8948, (long)(3518310702084392540L ^ a)));
                var28_21 /* !! */  = new Color[1];
                try {
                    var28_21 /* !! */ [0] = new Color((int)GuiComponentState.b("z", (int)25397, (long)(7346508942079881334L ^ a)), true);
                    RenderUtil.E.r(v96, (short)var19_14, x + 77.0f, y + 29.0f, var20_15, 0.5f, var21_16, 7.0f, var28_21 /* !! */ );
                    v97 = ReflectionUtil61.D(var17_13);
                    v98 = context;
                    v99 = GuiComponentState.a("g", (int)6100, (long)(4841684347388343162L ^ a));
                    v100 = x + 94.0f;
                    v101 = y + 30.0f;
                    if (this.S != WatermarkWidget) break block142;
                    v102 = Color.WHITE;
                    break block143;
                }
                catch (NumberFormatException v103) {
                    throw new NumberFormatException();
                }
            }
            v104 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v104, (String)GuiComponentState.a("g", (int)13392, (long)(2467025403652739316L ^ a)));
            v102 = RenderUtil.E.e(var13_11, v104, 0.3f);
        }
        var28_21 /* !! */  = v102;
        try {
            Intrinsics.checkNotNull(var28_21 /* !! */ );
            v97.R(v98, (String)v99, v100, v101, var15_12, (Color)var28_21 /* !! */ );
            if (a >= 0L && var27_17 != null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-5149425514983490766L, (long)a);
            }
        }
        catch (NumberFormatException v105) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void C(long a10, char chr) {
        block5: {
            block4: {
                CallSite callSite = ReflectionInterop.a("A", (long)613506217470426495L, (long)a10);
                try {
                    GuiComponentState xa2;
                    try {
                        xa2 = this;
                        if (callSite != null) break block4;
                        if (xa2.J.length() >= GuiComponentState.b("z", (int)30903, (long)(0x5B27B1C44AAB5BCDL ^ a10))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    xa2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            xa2.J = this.J + chr;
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public boolean H(long a, float x, float y, int button) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block20: {
                            block21: {
                                block18: {
                                    block19: {
                                        var6_5 = a ^ 50705017076109L;
                                        var8_6 = ReflectionInterop.a("A", (long)5546644319247481093L, (long)a);
                                        try {
                                            try {
                                                EnumHolder135 = this.v;
                                                if (var8_6 != null) break block18;
                                                if (!EnumHolder135) break block19;
                                            }
                                            catch (NumberFormatException Proxy) {
                                                throw new NumberFormatException();
                                            }
                                            this.v(var6_5);
                                            return true;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = this.f;
                                }
                                try {
                                    try {
                                        Internal36 = var8_6;
                                        if (a > 0L) {
                                            if (Internal36 != null) break block20;
                                            if (!EnumHolder135) break block21;
                                        }
                                        ** GOTO lbl47
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new NumberFormatException();
                                    }
                                    this.S = 0;
                                    return true;
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder135 = this.q;
                        }
                        try {
                            try {
                                Internal36 = var8_6;
lbl47:
                                // WatermarkWidget sources

                                if (a > 0L) {
                                    if (Internal36 != null) break block22;
                                    if (!EnumHolder135) break block23;
                                }
                                ** GOTO lbl68
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                            this.S = 1;
                            return true;
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = this.I;
                }
                try {
                    try {
                        Internal36 = var8_6;
lbl68:
                        // WatermarkWidget sources

                        if (Internal36 != null) break block24;
                        if (!EnumHolder135) break block25;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                    this.S = (int)GuiComponentState.b("z", (int)7652, (long)(1433214555881241323L ^ a));
                    return true;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder135 = false;
        }
        return EnumHolder135;
    }

    /*
     * Exception decompiling
     */
    private final void v(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [1[TRYBLOCK]], but top level block is 3[SWITCH]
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

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            GuiComponentState.a = KeyCombiner.a(7332373233434469192L, 1480674297257872782L, MethodHandles.lookup().lookupClass()).a(269567240173777L);
                            GuiComponentState.d = new HashMap<K, V>(13);
                            var16 = GuiComponentState.a ^ 93036742628082L;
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
                            var25_3 = new String[12];
                            var23_4 = 0;
                            var22_5 = "#v\u00e1|Ab+\u00e2r\u00e1\u00b6\u00fd\u0006\u00d4\u00bf\u009a\u0010G5\u009f\u0095\u00a1\u00d1R\u001f4\u0019\u00d0w\u00e3\u00eb8\u0000\u0010\u0093z\u0018\u00a3A\u00a0*N\u009d\u00d4\u00cf\u00ad\u00eb\u00db\u008e\u00fa\u0010\u0016\u0098\u00af6\u0012\u00c8]\u001b\u00da\u00a8\u00a4$%RS\u00ab\u0010\u00dfB7P\u00bd\u00a4\u00d3\u001e\u00d3s\u00bb]\u0000hp\u00be\u0010\u00b8\u0001\u007f\u00c1\u0001\u00f8\u00aa\u00d8\u0088\u00d6\u008f;\u0092\u00e6\u00d4  \u00d3V\u00ee\"\u00be\u00c9\u001dN\u00cd&\u00d0\u001306\u00db\f\u009e\u0011\u00b6\u009e\u009f\u00ceK\u00eb^\u00afN|'\u000bU\u000e\u0018\u00127\u00f5\u008e\u001cjW\u009c\u00d7G\u00d6Fi\u00acHpl\\\u001b\u00ca\u00d3\u00d0\u0090e\u0010\u00d8\u0004K_.\u00a8KL\u00a6\u00f9\u00f4\u007fX\u0099Wr\u0010\u00f6\u0084Y\u00da/\u0093\u0097b1?\u009c\u00bd\u0080B\u00d24";
                            var24_6 = "#v\u00e1|Ab+\u00e2r\u00e1\u00b6\u00fd\u0006\u00d4\u00bf\u009a\u0010G5\u009f\u0095\u00a1\u00d1R\u001f4\u0019\u00d0w\u00e3\u00eb8\u0000\u0010\u0093z\u0018\u00a3A\u00a0*N\u009d\u00d4\u00cf\u00ad\u00eb\u00db\u008e\u00fa\u0010\u0016\u0098\u00af6\u0012\u00c8]\u001b\u00da\u00a8\u00a4$%RS\u00ab\u0010\u00dfB7P\u00bd\u00a4\u00d3\u001e\u00d3s\u00bb]\u0000hp\u00be\u0010\u00b8\u0001\u007f\u00c1\u0001\u00f8\u00aa\u00d8\u0088\u00d6\u008f;\u0092\u00e6\u00d4  \u00d3V\u00ee\"\u00be\u00c9\u001dN\u00cd&\u00d0\u001306\u00db\f\u009e\u0011\u00b6\u009e\u009f\u00ceK\u00eb^\u00afN|'\u000bU\u000e\u0018\u00127\u00f5\u008e\u001cjW\u009c\u00d7G\u00d6Fi\u00acHpl\\\u001b\u00ca\u00d3\u00d0\u0090e\u0010\u00d8\u0004K_.\u00a8KL\u00a6\u00f9\u00f4\u007fX\u0099Wr\u0010\u00f6\u0084Y\u00da/\u0093\u0097b1?\u009c\u00bd\u0080B\u00d24".length();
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
                                var25_3[var23_4++] = GuiComponentState.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u009d\u00e1\u0086i\u00c9Lu\u0091\u00f5\u00b1\u0087\u00be\u009d\u00f4r\u0002\u0010A\u00b1\u00e8\u00cf,\u00c4\u001d\u00f5\u00c6^h\u00a7\u00a6\u0006\u0089\u00ca";
                                var24_6 = "\u009d\u00e1\u0086i\u00c9Lu\u0091\u00f5\u00b1\u0087\u00be\u009d\u00f4r\u0002\u0010A\u00b1\u00e8\u00cf,\u00c4\u001d\u00f5\u00c6^h\u00a7\u00a6\u0006\u0089\u00ca".length();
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
                                var25_3[var23_4++] = GuiComponentState.a(var26_9).intern();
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
                    GuiComponentState.b = var25_3;
                    GuiComponentState.c = new String[12];
                    GuiComponentState.h = new HashMap<K, V>(13);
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
                    var11_12 = new long[10];
                    var8_13 = 0;
                    var9_14 = "\u00e6\u00ebP\u00a4\u009d\u00ae\u00f0\u00df\u00f2\u00eecT{\u00ea\u00a0Ta\u0085\u00fc\u00d3\u00ac\u00c9\u008e\u00bf\u00db\u0001\u00f7\u00f8\u0018\u00bb\u0096\u00e3\u00b0?\u00a2Py\nQ\u0083\u00d0\u0087\u0085\u0094\u00a2\u00ea\u007f\u009b\u00a1\u0016\u00b8\u009bE\u00bd\u0018\u0090\u00c7\u00b3\u00bc\u0015\u0099\u001bI\u00de";
                    var10_15 = "\u00e6\u00ebP\u00a4\u009d\u00ae\u00f0\u00df\u00f2\u00eecT{\u00ea\u00a0Ta\u0085\u00fc\u00d3\u00ac\u00c9\u008e\u00bf\u00db\u0001\u00f7\u00f8\u0018\u00bb\u0096\u00e3\u00b0?\u00a2Py\nQ\u0083\u00d0\u0087\u0085\u0094\u00a2\u00ea\u007f\u009b\u00a1\u0016\u00b8\u009bE\u00bd\u0018\u0090\u00c7\u00b3\u00bc\u0015\u0099\u001bI\u00de".length();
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
                        var9_14 = "TN\u00168}w\u00e4\u00ddbK\u008d@\u001e#\u00c4l";
                        var10_15 = "TN\u00168}w\u00e4\u00ddbK\u008d@\u001e#\u00c4l".length();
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
            GuiComponentState.e = var11_12;
            GuiComponentState.g = new Integer[10];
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
        var2_22 = 4803028336956166428L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiComponentState.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D0B;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiComponentState", exception);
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
            GuiComponentState.c[n11] = GuiComponentState.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiComponentState.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiComponentState" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2AE0;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/GuiComponentState", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiComponentState.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiComponentState.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiComponentState" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiComponentState.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiComponentState.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

