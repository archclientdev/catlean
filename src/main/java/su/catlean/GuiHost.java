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
import java.util.ArrayList;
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
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.ReflectionUtil02;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil21;
import su.catlean.FileUtil;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ThemeConfig;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ScreenManager;
import su.catlean.ColorPalette;

public final class GuiHost {
    @NotNull
    public static final GuiHost v;
    private static float b;
    private static float G;
    private static float I;
    private static float P;
    @Nullable
    private static ThemeConfig Y;
    @Nullable
    private static ThemeConfig H;
    @NotNull
    private static List z;
    private static float u;
    @NotNull
    private static String p;
    private static boolean W;
    private static boolean r;
    @NotNull
    private static final ClickGuiState M;
    @NotNull
    private static final ClickGuiState o;
    @NotNull
    private static final ClickGuiState m;
    @NotNull
    private static final Icon d;
    @NotNull
    private static final Icon U;
    private static String[] s;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;

    private GuiHost() {
    }

    public final float m() {
        return b;
    }

    public final void V(float f10) {
        b = f10;
    }

    public final float k() {
        return G;
    }

    public final void s(float f10) {
        G = f10;
    }

    @NotNull
    public final Icon j() {
        return U;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void L(@NotNull DrawContext context, int mouseX, long a, int mouseY) {
        block144: {
            block145: {
                block160: {
                    block172: {
                        block173: {
                            block170: {
                                block171: {
                                    block168: {
                                        block167: {
                                            block169: {
                                                block166: {
                                                    block164: {
                                                        block163: {
                                                            block165: {
                                                                block162: {
                                                                    block161: {
                                                                        block139: {
                                                                            block140: {
                                                                                block143: {
                                                                                    block142: {
                                                                                        block141: {
                                                                                            block138: {
                                                                                                block137: {
                                                                                                    block135: {
                                                                                                        block134: {
                                                                                                            block136: {
                                                                                                                block133: {
                                                                                                                    block131: {
                                                                                                                        block130: {
                                                                                                                            block132: {
                                                                                                                                block129: {
                                                                                                                                    block128: {
                                                                                                                                        block127: {
                                                                                                                                            block125: {
                                                                                                                                                block124: {
                                                                                                                                                    block126: {
                                                                                                                                                        block123: {
                                                                                                                                                            block121: {
                                                                                                                                                                block120: {
                                                                                                                                                                    block122: {
                                                                                                                                                                        block119: {
                                                                                                                                                                            EnumHolder135 = a = GuiHost.a ^ a;
                                                                                                                                                                            Proxy = EnumHolder135 ^ 53633307087074L;
                                                                                                                                                                            var6_5 = (int)(Proxy >>> 48);
                                                                                                                                                                            var7_6 = (int)(Proxy << 16 >>> 48);
                                                                                                                                                                            var8_7 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                                            var9_8 = EnumHolder135 ^ 43328835946619L;
                                                                                                                                                                            var11_9 = EnumHolder135 ^ 64608426996512L;
                                                                                                                                                                            ShaderManager = EnumHolder135 ^ 124610133699138L;
                                                                                                                                                                            var13_10 = (int)(ShaderManager >>> 32);
                                                                                                                                                                            var14_11 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                                                                            var15_12 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                            var16_13 = EnumHolder135 ^ 110654641686476L;
                                                                                                                                                                            var18_14 = EnumHolder135 ^ 121369400551920L;
                                                                                                                                                                            Internal36 = EnumHolder135 ^ 94744220801006L;
                                                                                                                                                                            var20_15 = (int)(Internal36 >>> 48);
                                                                                                                                                                            var21_16 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                                                            var22_17 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 6938225968165L;
                                                                                                                                                                            var23_18 = ReflectionUtil156 >>> 16;
                                                                                                                                                                            var25_19 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                                            var26_20 = EnumHolder135 ^ 44339846861743L;
                                                                                                                                                                            var28_21 = EnumHolder135 ^ 18413136546022L;
                                                                                                                                                                            var30_22 = EnumHolder135 ^ 117202837955266L;
                                                                                                                                                                            var32_23 = EnumHolder135 ^ 21018836681921L;
                                                                                                                                                                            var34_24 = EnumHolder135 ^ 7700226868081L;
                                                                                                                                                                            var36_25 = EnumHolder135 ^ 111021358719699L;
                                                                                                                                                                            var38_26 = EnumHolder135 ^ 8801145386658L;
                                                                                                                                                                            EnumHolder136 = EnumHolder135 ^ 111974423012078L;
                                                                                                                                                                            var40_27 = (int)(EnumHolder136 >>> 32);
                                                                                                                                                                            var41_28 = (int)(EnumHolder136 << 32 >>> 48);
                                                                                                                                                                            var42_29 = (int)(EnumHolder136 << 48 >>> 48);
                                                                                                                                                                            EnumHolder137 = EnumHolder135 ^ 84891563273633L;
                                                                                                                                                                            var43_30 = (int)(EnumHolder137 >>> 48);
                                                                                                                                                                            var44_31 = (int)(EnumHolder137 << 16 >>> 32);
                                                                                                                                                                            var45_32 = (int)(EnumHolder137 << 48 >>> 48);
                                                                                                                                                                            var46_33 = EnumHolder135 ^ 41994668722956L;
                                                                                                                                                                            var48_34 = EnumHolder135 ^ 138950939181906L;
                                                                                                                                                                            var50_35 = EnumHolder135 ^ 2188190728297L;
                                                                                                                                                                            ReflectionUtil157 = ReflectionInterop.a("A", (long)7254325330248464093L, (long)a);
                                                                                                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiHost.a("g", (int)15226, (long)(52375769878413974L ^ a)));
                                                                                                                                                                            var62_36 = ReflectionUtil157;
                                                                                                                                                                            try {
                                                                                                                                                                                RenderUtil08 = GuiHost.m;
                                                                                                                                                                                ItemUtil10 = GuiHost.W != false ? 1.0f : 0.0f;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v10) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v10, (long)7246428118384522988L, (long)a);
                                                                                                                                                                            }
                                                                                                                                                                            RenderUtil08.j(ItemUtil10, var30_22);
                                                                                                                                                                            var63_37 = GuiHost.I + GuiHost.b - 21.0f;
                                                                                                                                                                            var64_40 = GuiHost.I + GuiHost.b - 7.0f;
                                                                                                                                                                            var65_44 = mouseX;
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v11 = var63_37 == var65_44 ? 0 : (var63_37 < var65_44 ? -1 : 1);
                                                                                                                                                                                    v12 = var62_36;
                                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                                        if (v12 == null) break block119;
                                                                                                                                                                                        if (v11 > 0) break block120;
                                                                                                                                                                                    }
                                                                                                                                                                                    ** GOTO lbl77
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v13) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v13, (long)7246428118384522988L, (long)a);
                                                                                                                                                                                }
                                                                                                                                                                                v11 = var65_44 == var64_40 ? 0 : (var65_44 < var64_40 ? -1 : 1);
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v14) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v14, (long)7246428118384522988L, (long)a);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                v12 = var62_36;
lbl77:
                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                if (v12 == null) break block121;
                                                                                                                                                                                if (v11 > 0) break block122;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v15) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v15, (long)7246428118384522988L, (long)a);
                                                                                                                                                                            }
                                                                                                                                                                            v11 = (float)true;
                                                                                                                                                                            break block121;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v16) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v16, (long)7246428118384522988L, (long)a);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v11 = (float)false;
                                                                                                                                                                    break block121;
                                                                                                                                                                }
                                                                                                                                                                v11 = (float)false;
                                                                                                                                                            }
                                                                                                                                                            if (v11 == false) break block127;
                                                                                                                                                            var63_37 = GuiHost.P + 31.0f;
                                                                                                                                                            var64_40 = GuiHost.P + 45.0f;
                                                                                                                                                            var65_44 = mouseY;
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v17 = var63_37 == var65_44 ? 0 : (var63_37 < var65_44 ? -1 : 1);
                                                                                                                                                                    v18 = var62_36;
                                                                                                                                                                    if (a > 0L) {
                                                                                                                                                                        if (v18 == null) break block123;
                                                                                                                                                                        if (v17 > 0) break block124;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl115
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v19) {
                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v19, (long)7246428118384522988L, (long)a);
                                                                                                                                                                }
                                                                                                                                                                v17 = var65_44 == var64_40 ? 0 : (var65_44 < var64_40 ? -1 : 1);
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v20) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v20, (long)7246428118384522988L, (long)a);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v18 = var62_36;
lbl115:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (v18 == null) break block125;
                                                                                                                                                                if (v17 > 0) break block126;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v21) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v21, (long)7246428118384522988L, (long)a);
                                                                                                                                                            }
                                                                                                                                                            v17 = (float)true;
                                                                                                                                                            break block125;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v22) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v22, (long)7246428118384522988L, (long)a);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v17 = (float)false;
                                                                                                                                                    break block125;
                                                                                                                                                }
                                                                                                                                                v17 = (float)false;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (a >= 0L) {
                                                                                                                                                            if (v17 == false) break block127;
                                                                                                                                                            v17 = (float)GuiHost.W;
                                                                                                                                                        }
                                                                                                                                                        if (v17 == false) break block127;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v23) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v23, (long)7246428118384522988L, (long)a);
                                                                                                                                                    }
                                                                                                                                                    if (GuiHost.H != null) break block127;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v24) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v24, (long)7246428118384522988L, (long)a);
                                                                                                                                                }
                                                                                                                                                v25 = 1.0f;
                                                                                                                                                break block128;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v26) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v26, (long)7246428118384522988L, (long)a);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v25 = 0.0f;
                                                                                                                                    }
                                                                                                                                    GuiHost.o.j(v25, var30_22);
                                                                                                                                    v27 = context.getMatrices();
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(v27, (String)GuiHost.a("g", (int)20029, (long)(362036703512999891L ^ a)));
                                                                                                                                    ReflectionUtil02.M(v27, GuiHost.I, GuiHost.P, GuiHost.b, GuiHost.G, 5.0f, var13_10, 0.0f, 0.0f, (char)var14_11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)27232, (long)(3761368734278947496L ^ a)), null);
                                                                                                                                    v28 = context.getMatrices();
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(v28, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                                                                    var64_40 = GuiHost.I + 5.0f;
                                                                                                                                    var65_44 = GuiHost.I + 20.0f;
                                                                                                                                    var66_48 = mouseX;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v29 = var64_40 == var66_48 ? 0 : (var64_40 < var66_48 ? -1 : 1);
                                                                                                                                            v30 = var62_36;
                                                                                                                                            if (a > 0L) {
                                                                                                                                                if (v30 == null) break block129;
                                                                                                                                                if (v29 > 0) break block130;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl179
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v31) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v31, (long)7246428118384522988L, (long)a);
                                                                                                                                        }
                                                                                                                                        v29 = var66_48 == var65_44 ? 0 : (var66_48 < var65_44 ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v32) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v32, (long)7246428118384522988L, (long)a);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        v30 = var62_36;
lbl179:
                                                                                                                                        // WatermarkWidget sources

                                                                                                                                        if (v30 == null) break block131;
                                                                                                                                        if (v29 > 0) break block132;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v33) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v33, (long)7246428118384522988L, (long)a);
                                                                                                                                    }
                                                                                                                                    v29 = (float)true;
                                                                                                                                    break block131;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v34) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v34, (long)7246428118384522988L, (long)a);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v29 = (float)false;
                                                                                                                            break block131;
                                                                                                                        }
                                                                                                                        v29 = (float)false;
                                                                                                                    }
                                                                                                                    if (v29 == false) break block137;
                                                                                                                    var64_40 = GuiHost.P + 6.0f;
                                                                                                                    var65_44 = GuiHost.P + 21.0f;
                                                                                                                    var66_48 = mouseY;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v35 = var64_40 == var66_48 ? 0 : (var64_40 < var66_48 ? -1 : 1);
                                                                                                                            v36 = var62_36;
                                                                                                                            if (a > 0L) {
                                                                                                                                if (v36 == null) break block133;
                                                                                                                                if (v35 > 0) break block134;
                                                                                                                            }
                                                                                                                            ** GOTO lbl217
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v37) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v37, (long)7246428118384522988L, (long)a);
                                                                                                                        }
                                                                                                                        v35 = var66_48 == var65_44 ? 0 : (var66_48 < var65_44 ? -1 : 1);
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v38) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v38, (long)7246428118384522988L, (long)a);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v36 = var62_36;
lbl217:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v36 == null) break block135;
                                                                                                                        if (v35 > 0) break block136;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v39) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v39, (long)7246428118384522988L, (long)a);
                                                                                                                    }
                                                                                                                    v35 = (float)true;
                                                                                                                    break block135;
                                                                                                                }
                                                                                                                catch (NumberFormatException v40) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v40, (long)7246428118384522988L, (long)a);
                                                                                                                }
                                                                                                            }
                                                                                                            v35 = (float)false;
                                                                                                            break block135;
                                                                                                        }
                                                                                                        v35 = (float)false;
                                                                                                    }
                                                                                                    try {
                                                                                                        if (v35 == false) break block137;
                                                                                                        v41 = ColorPalette.I.F().brighter().brighter().brighter().brighter().brighter();
                                                                                                        break block138;
                                                                                                    }
                                                                                                    catch (NumberFormatException v42) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v42, (long)7246428118384522988L, (long)a);
                                                                                                    }
                                                                                                }
                                                                                                v41 = ColorPalette.I.E().brighter();
                                                                                            }
                                                                                            var63_38 = v41;
                                                                                            Intrinsics.checkNotNull(var63_38);
                                                                                            v43 = ColorPalette.I.E().brighter();
                                                                                            Intrinsics.checkNotNullExpressionValue(v43, (String)GuiHost.a("g", (int)24964, (long)(4322151373403363437L ^ a)));
                                                                                            var52_52 = null;
                                                                                            var53_53 = GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a));
                                                                                            var54_55 = 0.0f;
                                                                                            var55_56 = 0.0f;
                                                                                            var56_58 = 0.0f;
                                                                                            var57_60 = v43;
                                                                                            var58_61 = var63_38;
                                                                                            var59_62 = 1.0f;
                                                                                            var60_63 = 0.0f;
                                                                                            var61_64 = 1.0f;
                                                                                            ReflectionUtil02.M(v28, GuiHost.I + 5.0f, GuiHost.P + 6.0f, 15.0f, 15.0f, 3.0f, var13_10, var61_64, var60_63, (char)var14_11, var59_62, (Color)var58_61, var57_60, var56_58, var55_56, (short)var15_12, var54_55, (int)var53_53, var52_52);
                                                                                            v44 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v44, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            Icon.J(GuiHost.d, (Matrix3x2f)v44, (double)GuiHost.I + 7.5, (double)GuiHost.P + 7.5, 0.0f, 0.0f, null, null, 0.0f, var32_23, (int)GuiHost.b("m", (int)26596, (long)(3948174648002584363L ^ a)), null);
                                                                                            ReflectionUtil61.b(var40_27, var41_28, (short)var42_29).x(context, (String)GuiHost.a("g", (int)10620, (long)(6086136934024335512L ^ a)), GuiHost.I + GuiHost.b / WatermarkWidget.0f, GuiHost.P + (float)5, (int)GuiHost.b("m", (int)1470, (long)(7454080799022480763L ^ a)), var36_25);
                                                                                            v45 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v45, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            var63_38 = new Color[1];
                                                                                            try {
                                                                                                var63_38[0] = new Color((int)GuiHost.b("m", (int)16114, (long)(7490568664044553776L ^ a)), true);
                                                                                                RenderUtil.E.r(v45, (short)var43_30, GuiHost.I + (float)GuiHost.b("m", (int)7221, (long)(5949753094158640376L ^ a)), GuiHost.P + (float)GuiHost.b("m", (int)12156, (long)(1375627799242332088L ^ a)), var44_31, GuiHost.b - (float)GuiHost.b("m", (int)6455, (long)(4637532529261699568L ^ a)), var45_32, 0.5f, (Color[])var63_38);
                                                                                                GuiHost.Y = null;
                                                                                                if (var62_36 == null) break block139;
                                                                                                if (GuiHost.H != null) break block140;
                                                                                            }
                                                                                            catch (NumberFormatException v46) {
                                                                                                throw ReflectionInterop.a("A", (Object)v46, (long)7246428118384522988L, (long)a);
                                                                                            }
                                                                                            v47 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v47, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            ReflectionUtil02.M(v47, GuiHost.I + 4.0f, GuiHost.P + 28.0f, GuiHost.b - 8.0f, 20.0f, 4.0f, var13_10, 0.0f, 0.1f, (char)var14_11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                                                                                            v48 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v48, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            ReflectionUtil02.M(v48, GuiHost.I + GuiHost.b - 21.0f, GuiHost.P + 31.0f, 14.0f, 14.0f, 3.0f, var13_10, 0.0f, 0.2f + GuiHost.o.a() / 10.0f, (char)var14_11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                                                                                            v49 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v49, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            var63_38 = new Color[]{ColorPalette.I.N()};
                                                                                            RenderUtil.E.r(v49, (short)var43_30, GuiHost.I + GuiHost.b - 14.0f, GuiHost.P + 35.0f, var44_31, 1.0f, var45_32, 6.0f, (Color[])var63_38);
                                                                                            v50 = context.getMatrices();
                                                                                            Intrinsics.checkNotNullExpressionValue(v50, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                            var63_38 = new Color[1];
                                                                                            try {
                                                                                                var63_38[0] = ColorPalette.I.N();
                                                                                                RenderUtil.E.r(v50, (short)var43_30, GuiHost.I + GuiHost.b - 16.5f, GuiHost.P + 37.5f, var44_31, 6.0f, var45_32, 1.0f, (Color[])var63_38);
                                                                                                v51 = ReflectionUtil61.C(var50_35);
                                                                                                v52 = context;
                                                                                                v53 = GuiHost.p;
                                                                                                cfr_temp_0 = System.currentTimeMillis() % (long)GuiHost.b("m", (int)19732, (long)(4327111816087451090L ^ a)) - GuiHost.c("f", (int)15544, (long)(7292582017150386195L ^ a));
                                                                                                v54 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                                                                if (a <= 0L || var62_36 == null) break block141;
                                                                                                if (v54 <= 0) break block142;
                                                                                            }
                                                                                            catch (NumberFormatException v55) {
                                                                                                throw ReflectionInterop.a("A", (Object)v55, (long)7246428118384522988L, (long)a);
                                                                                            }
                                                                                            v54 = (long)GuiHost.W;
                                                                                        }
                                                                                        try {
                                                                                            if (v54 == false) break block142;
                                                                                            v56 = "_";
                                                                                            break block143;
                                                                                        }
                                                                                        catch (NumberFormatException v57) {
                                                                                            throw ReflectionInterop.a("A", (Object)v57, (long)7246428118384522988L, (long)a);
                                                                                        }
                                                                                    }
                                                                                    v56 = "";
                                                                                }
                                                                                var52_52 = RenderUtil.E.c(var9_8, ColorPalette.I.N(), ColorPalette.I.M(), GuiHost.m.a());
                                                                                var53_54 = GuiHost.P + 31.5f;
                                                                                var54_55 = GuiHost.I + 10.0f;
                                                                                var55_57 = v53 + v56;
                                                                                var56_59 = v52;
                                                                                v51.o(var18_14, var56_59, var55_57, var54_55, var53_54, var52_52);
                                                                                GuiHost.G = (float)(FileUtil.S.v().I(var23_18, (short)var25_19).size() * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a))) + 52.0f;
                                                                                var63_38 = FileUtil.S.v().I(var23_18, (short)var25_19);
                                                                                var64_41 = false;
                                                                                var65_45 = 0;
                                                                                var66_49 = var63_38.iterator();
                                                                                block102: while (var66_49.hasNext()) {
                                                                                    v58 /* !! */  = var66_49.next();
                                                                                    do {
                                                                                        block159: {
                                                                                            block157: {
                                                                                                block158: {
                                                                                                    block174: {
                                                                                                        block155: {
                                                                                                            block154: {
                                                                                                                block156: {
                                                                                                                    block153: {
                                                                                                                        block151: {
                                                                                                                            block150: {
                                                                                                                                block152: {
                                                                                                                                    block149: {
                                                                                                                                        block146: {
                                                                                                                                            block147: {
                                                                                                                                                block148: {
                                                                                                                                                    var67_65 = v58 /* !! */ ;
                                                                                                                                                    var68_67 = var65_45++;
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            if (a <= 0L) break block144;
                                                                                                                                                            v59 = var68_67;
                                                                                                                                                            if (var62_36 == null) break block145;
                                                                                                                                                            v60 /* !! */  = var62_36;
                                                                                                                                                            if (a <= 0L) break block146;
                                                                                                                                                            if (v60 /* !! */  == null) break block147;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v61) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v61, (long)7246428118384522988L, (long)a);
                                                                                                                                                        }
                                                                                                                                                        if (v59 >= 0) break block148;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v62) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v62, (long)7246428118384522988L, (long)a);
                                                                                                                                                    }
                                                                                                                                                    CollectionsKt.throwIndexOverflow();
                                                                                                                                                }
                                                                                                                                                v63 = var68_67;
                                                                                                                                            }
                                                                                                                                            v60 /* !! */  = var67_65;
                                                                                                                                        }
                                                                                                                                        var69_69 = (ThemeConfig)v60 /* !! */ ;
                                                                                                                                        var70_71 = v63;
                                                                                                                                        var71_72 = false;
                                                                                                                                        var72_73 = GuiHost.I + 4.0f;
                                                                                                                                        var73_74 = GuiHost.I + 4.0f + GuiHost.b - 8.0f;
                                                                                                                                        var74_75 = mouseX;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v64 = var72_73 == var74_75 ? 0 : (var72_73 < var74_75 ? -1 : 1);
                                                                                                                                                v65 = var62_36;
                                                                                                                                                if (a > 0L) {
                                                                                                                                                    if (v65 == null) break block149;
                                                                                                                                                    if (v64 > 0) break block150;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl373
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v66) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v66, (long)7246428118384522988L, (long)a);
                                                                                                                                            }
                                                                                                                                            v64 = var74_75 == var73_74 ? 0 : (var74_75 < var73_74 ? -1 : 1);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v67) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v67, (long)7246428118384522988L, (long)a);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v65 = var62_36;
lbl373:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            if (v65 == null) break block151;
                                                                                                                                            if (v64 > 0) break block152;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v68) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v68, (long)7246428118384522988L, (long)a);
                                                                                                                                        }
                                                                                                                                        v64 = (float)true;
                                                                                                                                        break block151;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v69) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v69, (long)7246428118384522988L, (long)a);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v64 = (float)false;
                                                                                                                                break block151;
                                                                                                                            }
                                                                                                                            v64 = (float)false;
                                                                                                                        }
                                                                                                                        if (v64 == false) break block174;
                                                                                                                        var72_73 = GuiHost.P + 52.0f + (float)(var70_71 * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a)));
                                                                                                                        var73_74 = GuiHost.P + 72.0f + (float)(var70_71 * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a)));
                                                                                                                        var74_75 = mouseY;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v70 = var72_73 == var74_75 ? 0 : (var72_73 < var74_75 ? -1 : 1);
                                                                                                                                v71 = var62_36;
                                                                                                                                if (a > 0L) {
                                                                                                                                    if (v71 == null) break block153;
                                                                                                                                    if (v70 > 0) break block154;
                                                                                                                                }
                                                                                                                                ** GOTO lbl411
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v72) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v72, (long)7246428118384522988L, (long)a);
                                                                                                                            }
                                                                                                                            v70 = var74_75 == var73_74 ? 0 : (var74_75 < var73_74 ? -1 : 1);
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v73) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v73, (long)7246428118384522988L, (long)a);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v71 = var62_36;
lbl411:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (v71 == null) break block155;
                                                                                                                            if (v70 > 0) break block156;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v74) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v74, (long)7246428118384522988L, (long)a);
                                                                                                                        }
                                                                                                                        v70 = (float)true;
                                                                                                                        break block155;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v75) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v75, (long)7246428118384522988L, (long)a);
                                                                                                                    }
                                                                                                                }
                                                                                                                v70 = (float)false;
                                                                                                                break block155;
                                                                                                            }
                                                                                                            v70 = (float)false;
                                                                                                        }
                                                                                                        try {
                                                                                                            if (a > 0L) {
                                                                                                                if (v70 != false) {
                                                                                                                    GuiHost.Y = var69_69;
                                                                                                                }
                                                                                                            }
                                                                                                            ** GOTO lbl443
                                                                                                        }
                                                                                                        catch (NumberFormatException v76) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v76, (long)7246428118384522988L, (long)a);
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v77 = context.getMatrices();
                                                                                                            Intrinsics.checkNotNullExpressionValue(v77, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                                            ReflectionUtil02.M(v77, GuiHost.I + 4.0f, GuiHost.P + 52.0f + (float)(var70_71 * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a))), GuiHost.b - 8.0f, 20.0f, 4.0f, var13_10, WatermarkWidget.0f, 0.0f, (char)var14_11, 1.0f, var69_69.b(), var69_69.J(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                                                                                                            v70 = (float)Intrinsics.areEqual(FileUtil.S.v().E(var46_33), var69_69);
lbl443:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (a <= 0L || var62_36 == null) break block157;
                                                                                                            if (v70 == false) break block158;
                                                                                                        }
                                                                                                        catch (NumberFormatException v78) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v78, (long)7246428118384522988L, (long)a);
                                                                                                        }
                                                                                                        v79 = 0.55f;
                                                                                                        break block159;
                                                                                                    }
                                                                                                    catch (NumberFormatException v80) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v80, (long)7246428118384522988L, (long)a);
                                                                                                    }
                                                                                                }
                                                                                                v70 = (float)Intrinsics.areEqual(GuiHost.Y, var69_69);
                                                                                            }
                                                                                            try {
                                                                                                v79 = v70 != false ? 0.5f : 0.4f;
                                                                                            }
                                                                                            catch (NumberFormatException v81) {
                                                                                                throw ReflectionInterop.a("A", (Object)v81, (long)7246428118384522988L, (long)a);
                                                                                            }
                                                                                        }
                                                                                        var72_73 = v79;
                                                                                        v82 = GuiHost.P + 52.0f + (float)(var70_71 * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a)));
                                                                                        v83 = RenderUtil.E.e(var38_26, var69_69.a(), var72_73);
                                                                                        v84 = RenderUtil.E.e(var38_26, var69_69.h(), var72_73);
                                                                                        v85 = RenderUtil.E.e(var38_26, var69_69.b(), var72_73);
                                                                                        v86 = RenderUtil.E.e(var38_26, var69_69.J(), var72_73);
                                                                                        v87 = context.getMatrices();
                                                                                        Intrinsics.checkNotNullExpressionValue(v87, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                                        ReflectionUtil21.f(GuiHost.I + 4.0f, v82, GuiHost.b - 8.0f, 20.0f, 4.0f, v83, v84, v85, v86, v87, var34_24, 0.0f, null, (int)GuiHost.b("m", (int)3929, (long)(5341993095086536597L ^ a)), null);
                                                                                        ReflectionUtil61.C(var50_35).R(context, var69_69.F(), GuiHost.I + 4.0f + (GuiHost.b / WatermarkWidget.0f - 4.0f), GuiHost.P + 61.0f + (float)(var70_71 * GuiHost.b("m", (int)31873, (long)(8495365051126842434L ^ a))), var26_20, var69_69.G());
                                                                                        if (var62_36 != null) continue block102;
                                                                                        v58 /* !! */  = (T)new int[1];
                                                                                    } while (a < 0L);
                                                                                    ReflectionInterop.a("A", v58 /* !! */ , (long)7213515442084423584L, (long)a);
                                                                                    break block160;
                                                                                }
                                                                                break block160;
                                                                            }
                                                                            v88 = context.getMatrices();
                                                                            Intrinsics.checkNotNullExpressionValue(v88, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                            v89 = (char)var14_11;
                                                                            v90 = GuiHost.H;
                                                                            Intrinsics.checkNotNull(v90);
                                                                            v91 = v90.b();
                                                                            v92 = GuiHost.H;
                                                                            Intrinsics.checkNotNull(v92);
                                                                            ReflectionUtil02.M(v88, GuiHost.I + 4.0f, GuiHost.P + 28.0f, GuiHost.b - 8.0f, 20.0f, 4.0f, var13_10, 0.0f, 0.1f, v89, 1.0f, v91, v92.J(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                                                                            v93 = ReflectionUtil61.C(var50_35);
                                                                            v94 = GuiHost.H;
                                                                            Intrinsics.checkNotNull(v94);
                                                                            v95 = v94.F();
                                                                            v96 = GuiHost.H;
                                                                            Intrinsics.checkNotNull(v96);
                                                                            v93.o(var18_14, context, v95, GuiHost.I + 10.0f, GuiHost.P + 31.5f, RenderUtil.E.e(var38_26, v96.a(), 0.5f));
                                                                            v97 = context.getMatrices();
                                                                            Intrinsics.checkNotNullExpressionValue(v97, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                            ReflectionUtil02.M(v97, GuiHost.I + GuiHost.b - 19.0f, GuiHost.P + 33.0f, 10.5f, 10.5f, WatermarkWidget.0f, var13_10, WatermarkWidget.0f, 0.0f, (char)var14_11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                                                                            v98 = context.getMatrices();
                                                                            Intrinsics.checkNotNullExpressionValue(v98, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                                                                            Icon.J(GuiHost.U, (Matrix3x2f)v98, (double)(GuiHost.I + GuiHost.b) - 19.0, (double)GuiHost.P + 32.0, 0.0f, 0.0f, ColorPalette.I.M(), null, 0.0f, var32_23, (int)GuiHost.b("m", (int)20155, (long)(2179407835026011765L ^ a)), null);
                                                                            RenderUtil.E.h(context, var11_9, new Rectangle(GuiHost.I, GuiHost.P + (float)GuiHost.b("m", (int)5509, (long)(1768353837820210508L ^ a)), GuiHost.I + GuiHost.b, GuiHost.P + GuiHost.G));
                                                                        }
                                                                        var63_39 = 0.0f;
                                                                        var64_42 = GuiHost.z;
                                                                        var65_46 = false;
                                                                        block104: for (T var67_66 : var64_42) {
                                                                            var68_68 = (ScreenManager)var67_66;
                                                                            var69_70 = false;
                                                                            var68_68.u(GuiHost.I + 5.0f);
                                                                            var68_68.L(GuiHost.P + 52.0f + var63_39 + GuiHost.u);
                                                                            var68_68.W(context, mouseX, mouseY, var48_34);
                                                                            v99 = var63_39 + (var68_68.n() + WatermarkWidget.0f);
                                                                            if (a > 0L) {
                                                                                var63_39 = v99;
                                                                                try {
                                                                                    while (var62_36 != null) {
                                                                                        if (var62_36 != null) continue block104;
                                                                                        if (a < 0L) continue;
                                                                                        break block104;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                catch (NumberFormatException v100) {
                                                                                    throw ReflectionInterop.a("A", (Object)v100, (long)7246428118384522988L, (long)a);
                                                                                }
                                                                            }
                                                                            break block161;
                                                                        }
                                                                        v99 = GuiHost.I + 5.0f;
                                                                    }
                                                                    var64_43 = v99;
                                                                    var65_47 = GuiHost.I + 115.0f;
                                                                    var66_51 = mouseX;
                                                                    try {
                                                                        try {
                                                                            v101 = var64_43 == var66_51 ? 0 : (var64_43 < var66_51 ? -1 : 1);
                                                                            v102 = var62_36;
                                                                            if (a >= 0L) {
                                                                                if (v102 == null) break block162;
                                                                                if (v101 > 0) break block163;
                                                                            }
                                                                            ** GOTO lbl560
                                                                        }
                                                                        catch (NumberFormatException v103) {
                                                                            throw ReflectionInterop.a("A", (Object)v103, (long)7246428118384522988L, (long)a);
                                                                        }
                                                                        v101 = var66_51 == var65_47 ? 0 : (var66_51 < var65_47 ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v104) {
                                                                        throw ReflectionInterop.a("A", (Object)v104, (long)7246428118384522988L, (long)a);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v102 = var62_36;
lbl560:
                                                                        // WatermarkWidget sources

                                                                        if (v102 == null) break block164;
                                                                        if (v101 > 0) break block165;
                                                                    }
                                                                    catch (NumberFormatException v105) {
                                                                        throw ReflectionInterop.a("A", (Object)v105, (long)7246428118384522988L, (long)a);
                                                                    }
                                                                    v101 = (float)true;
                                                                    break block164;
                                                                }
                                                                catch (NumberFormatException v106) {
                                                                    throw ReflectionInterop.a("A", (Object)v106, (long)7246428118384522988L, (long)a);
                                                                }
                                                            }
                                                            v101 = (float)false;
                                                            break block164;
                                                        }
                                                        v101 = (float)false;
                                                    }
                                                    if (v101 == false) break block171;
                                                    var64_43 = GuiHost.P + 52.0f + var63_39 + GuiHost.u;
                                                    var65_47 = GuiHost.P + 64.0f + var63_39 + GuiHost.u;
                                                    var66_51 = mouseY;
                                                    try {
                                                        try {
                                                            v107 = var64_43 == var66_51 ? 0 : (var64_43 < var66_51 ? -1 : 1);
                                                            v108 = var62_36;
                                                            if (a >= 0L) {
                                                                if (v108 == null) break block166;
                                                                if (v107 > 0) break block167;
                                                            }
                                                            ** GOTO lbl598
                                                        }
                                                        catch (NumberFormatException v109) {
                                                            throw ReflectionInterop.a("A", (Object)v109, (long)7246428118384522988L, (long)a);
                                                        }
                                                        v107 = var66_51 == var65_47 ? 0 : (var66_51 < var65_47 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v110) {
                                                        throw ReflectionInterop.a("A", (Object)v110, (long)7246428118384522988L, (long)a);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v108 = var62_36;
lbl598:
                                                        // WatermarkWidget sources

                                                        if (v108 == null) break block168;
                                                        if (v107 > 0) break block169;
                                                    }
                                                    catch (NumberFormatException v111) {
                                                        throw ReflectionInterop.a("A", (Object)v111, (long)7246428118384522988L, (long)a);
                                                    }
                                                    v107 = 1;
                                                    break block168;
                                                }
                                                catch (NumberFormatException v112) {
                                                    throw ReflectionInterop.a("A", (Object)v112, (long)7246428118384522988L, (long)a);
                                                }
                                            }
                                            v107 = 0;
                                            break block168;
                                        }
                                        v107 = 0;
                                    }
                                    try {
                                        if (a < 0L) break block170;
                                        if (v107 == 0) break block171;
                                        v107 = 1;
                                        break block170;
                                    }
                                    catch (NumberFormatException v113) {
                                        throw ReflectionInterop.a("A", (Object)v113, (long)7246428118384522988L, (long)a);
                                    }
                                }
                                v107 = 0;
                            }
                            try {
                                GuiHost.r = v107;
                                v114 = GuiHost.M;
                                v115 = GuiHost.r != false ? 1.0f : 0.0f;
                            }
                            catch (NumberFormatException v116) {
                                throw ReflectionInterop.a("A", (Object)v116, (long)7246428118384522988L, (long)a);
                            }
                            v114.j(v115, var30_22);
                            v117 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v117, (String)GuiHost.a("g", (int)30927, (long)(998686428393242922L ^ a)));
                            v118 = (char)var14_11;
                            v119 = Color.RED;
                            Intrinsics.checkNotNullExpressionValue(v119, (String)GuiHost.a("g", (int)32067, (long)(7518707566459356328L ^ a)));
                            v120 = RenderUtil.E.e(var38_26, v119, 0.5f + GuiHost.M.a() / 5.0f);
                            v121 = Color.RED;
                            Intrinsics.checkNotNullExpressionValue(v121, (String)GuiHost.a("g", (int)18932, (long)(3842482302174408722L ^ a)));
                            ReflectionUtil02.M(v117, GuiHost.I + 5.0f, GuiHost.P + 52.0f + var63_39 + GuiHost.u, 110.0f, 12.0f, 3.0f, var13_10, WatermarkWidget.0f, 0.4f, v118, 1.0f, v120, v121, 0.0f, 0.0f, (short)var15_12, 0.0f, (int)GuiHost.b("m", (int)32333, (long)(2303882279696795276L ^ a)), null);
                            ReflectionUtil61.K((char)var6_5, (char)var7_6, var8_7).R(context, ReflectionUtil99.s.G((String)GuiHost.a("g", (int)13400, (long)(5977429042426105266L ^ a)), var28_21, new Object[0]), GuiHost.I + 5.0f + 55.0f, GuiHost.P + 57.0f + var63_39 + GuiHost.u, var26_20, ColorPalette.I.M());
                            var63_39 += 16.0f;
                            try {
                                RenderUtil.E.a(var16_13, context);
                                cfr_tempFixall = var63_39 - 0.0f;
                                v122 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                if (var62_36 == null) break block172;
                                if (v122 != false) break block173;
                            }
                            catch (NumberFormatException v123) {
                                throw ReflectionInterop.a("A", (Object)v123, (long)7246428118384522988L, (long)a);
                            }
                            v122 = (float)true;
                            break block172;
                        }
                        v122 = (float)false;
                    }
                    try {
                        if (v122 == false) {
                            GuiHost.u = Math.clamp(GuiHost.u, -var63_39 + (float)GuiHost.b("m", (int)11731, (long)(3744981747586192659L ^ a)), 0.0f);
                        }
                    }
                    catch (NumberFormatException v124) {
                        throw ReflectionInterop.a("A", (Object)v124, (long)7246428118384522988L, (long)a);
                    }
                    GuiHost.G = 262.0f;
                }
                GuiHost.I = (float)Mc.H((short)var20_15, (short)var21_16, var22_17).getWindow().getScaledWidth() - GuiHost.b - 5.0f;
                v59 = Mc.H((short)var20_15, (short)var21_16, var22_17).getWindow().getScaledHeight();
            }
            GuiHost.P = (float)v59 / WatermarkWidget.0f - GuiHost.G / WatermarkWidget.0f;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void x(double mouseX, long a, double mouseY, int button) {
        block136: {
            block135: {
                block138: {
                    block127: {
                        block126: {
                            block128: {
                                block125: {
                                    block123: {
                                        block122: {
                                            block124: {
                                                block121: {
                                                    block119: {
                                                        block120: {
                                                            block118: {
                                                                block116: {
                                                                    block115: {
                                                                        block117: {
                                                                            block114: {
                                                                                block112: {
                                                                                    block111: {
                                                                                        block113: {
                                                                                            block110: {
                                                                                                block137: {
                                                                                                    block107: {
                                                                                                        block106: {
                                                                                                            block108: {
                                                                                                                block105: {
                                                                                                                    block103: {
                                                                                                                        block102: {
                                                                                                                            block104: {
                                                                                                                                block101: {
                                                                                                                                    block99: {
                                                                                                                                        block100: {
                                                                                                                                            EnumHolder135 = a = GuiHost.a ^ a;
                                                                                                                                            var8_5 = EnumHolder135 ^ 29913543798113L;
                                                                                                                                            var10_6 = EnumHolder135 ^ 68651939407115L;
                                                                                                                                            Proxy = EnumHolder135 ^ 45079216612122L;
                                                                                                                                            var12_7 = (int)(Proxy >>> 32);
                                                                                                                                            var13_8 = (int)(Proxy << 32 >>> 48);
                                                                                                                                            var14_9 = (int)(Proxy << 48 >>> 48);
                                                                                                                                            var15_10 = EnumHolder135 ^ 74161044791903L;
                                                                                                                                            ShaderManager = EnumHolder135 ^ 115656208403143L;
                                                                                                                                            var17_11 = ShaderManager >>> 16;
                                                                                                                                            var19_12 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                            Internal36 = EnumHolder135 ^ 122492519480663L;
                                                                                                                                            var20_13 = (int)(Internal36 >>> 48);
                                                                                                                                            var21_14 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                            var22_15 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                            var24_16 = ReflectionInterop.a("A", (long)3048625840898881599L, (long)a);
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (GuiHost.H == null) break block99;
                                                                                                                                                        ReflectionUtil156 = GuiHost.r;
                                                                                                                                                        if (var24_16 == null) break block100;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)3058529662159255566L, (long)a);
                                                                                                                                                    }
                                                                                                                                                    if (!ReflectionUtil156) break block99;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)3058529662159255566L, (long)a);
                                                                                                                                                }
                                                                                                                                                ReflectionUtil157 = FileUtil.S.v().I(var17_11, (short)var19_12);
                                                                                                                                                RenderUtil08 = GuiHost.H;
                                                                                                                                                Intrinsics.checkNotNull(RenderUtil08);
                                                                                                                                                ReflectionUtil156 = ReflectionUtil157.remove(RenderUtil08);
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException ItemUtil10) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)3058529662159255566L, (long)a);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        GuiHost.H = null;
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    var25_17 = GuiHost.I + 5.0f;
                                                                                                                                    var26_22 = GuiHost.I + 20.0f;
                                                                                                                                    var27_25 = (float)mouseX;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v10 = var25_17 == var27_25 ? 0 : (var25_17 < var27_25 ? -1 : 1);
                                                                                                                                            v11 = var24_16;
                                                                                                                                            if (a >= 0L) {
                                                                                                                                                if (v11 == null) break block101;
                                                                                                                                                if (v10 > 0) break block102;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl67
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)3058529662159255566L, (long)a);
                                                                                                                                        }
                                                                                                                                        v10 = var27_25 == var26_22 ? 0 : (var27_25 < var26_22 ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v13, (long)3058529662159255566L, (long)a);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        v11 = var24_16;
lbl67:
                                                                                                                                        // WatermarkWidget sources

                                                                                                                                        if (v11 == null) break block103;
                                                                                                                                        if (v10 > 0) break block104;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v14) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v14, (long)3058529662159255566L, (long)a);
                                                                                                                                    }
                                                                                                                                    v10 = (float)true;
                                                                                                                                    break block103;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v15) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v15, (long)3058529662159255566L, (long)a);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v10 = (float)false;
                                                                                                                            break block103;
                                                                                                                        }
                                                                                                                        v10 = (float)false;
                                                                                                                    }
                                                                                                                    if (v10 == false) break block137;
                                                                                                                    var25_17 = GuiHost.P + 6.0f;
                                                                                                                    var26_22 = GuiHost.P + 21.0f;
                                                                                                                    var27_25 = (float)mouseY;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v16 = var25_17 == var27_25 ? 0 : (var25_17 < var27_25 ? -1 : 1);
                                                                                                                            v17 = var24_16;
                                                                                                                            if (a > 0L) {
                                                                                                                                if (v17 == null) break block105;
                                                                                                                                if (v16 > 0) break block106;
                                                                                                                            }
                                                                                                                            ** GOTO lbl105
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v18, (long)3058529662159255566L, (long)a);
                                                                                                                        }
                                                                                                                        v16 = var27_25 == var26_22 ? 0 : (var27_25 < var26_22 ? -1 : 1);
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v19, (long)3058529662159255566L, (long)a);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v17 = var24_16;
lbl105:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v17 == null) break block107;
                                                                                                                        if (v16 > 0) break block108;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v20) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v20, (long)3058529662159255566L, (long)a);
                                                                                                                    }
                                                                                                                    v16 = (float)true;
                                                                                                                    break block107;
                                                                                                                }
                                                                                                                catch (NumberFormatException v21) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v21, (long)3058529662159255566L, (long)a);
                                                                                                                }
                                                                                                            }
                                                                                                            v16 = (float)false;
                                                                                                            break block107;
                                                                                                        }
                                                                                                        v16 = (float)false;
                                                                                                    }
                                                                                                    if (v16 != false) {
                                                                                                        block109: {
                                                                                                            var26_23 = var25_18 = FileUtil.S.v().K();
                                                                                                            var36_29 = Util.getOperatingSystem();
                                                                                                            var27_26 = false;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v22 = var26_23.exists();
                                                                                                                    if (var24_16 == null || v22) break block109;
                                                                                                                }
                                                                                                                catch (NumberFormatException v23) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)3058529662159255566L, (long)a);
                                                                                                                }
                                                                                                                v22 = var26_23.createNewFile();
                                                                                                            }
                                                                                                            catch (NumberFormatException v24) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v24, (long)3058529662159255566L, (long)a);
                                                                                                            }
                                                                                                        }
                                                                                                        var36_29.open(var25_18);
                                                                                                    }
                                                                                                }
                                                                                                var25_19 = GuiHost.I + GuiHost.b - 21.0f;
                                                                                                try {
                                                                                                    try {
                                                                                                        cfr_temp_0 = mouseX - (double)(GuiHost.I + GuiHost.b - 7.0f);
                                                                                                        v25 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                        v26 = var24_16;
                                                                                                        if (a >= 0L) {
                                                                                                            if (v26 == null) break block110;
                                                                                                            if (v25 > 0) break block111;
                                                                                                        }
                                                                                                        ** GOTO lbl160
                                                                                                    }
                                                                                                    catch (NumberFormatException v27) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v27, (long)3058529662159255566L, (long)a);
                                                                                                    }
                                                                                                    cfr_tempFixall = (double)var25_19 - mouseX;
                                                                                                    v25 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                }
                                                                                                catch (NumberFormatException v28) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v28, (long)3058529662159255566L, (long)a);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    v26 = var24_16;
lbl160:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v26 == null) break block112;
                                                                                                    if (v25 > 0) break block113;
                                                                                                }
                                                                                                catch (NumberFormatException v29) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v29, (long)3058529662159255566L, (long)a);
                                                                                                }
                                                                                                v25 = (double)true;
                                                                                                break block112;
                                                                                            }
                                                                                            catch (NumberFormatException v30) {
                                                                                                throw ReflectionInterop.a("A", (Object)v30, (long)3058529662159255566L, (long)a);
                                                                                            }
                                                                                        }
                                                                                        v25 = (double)false;
                                                                                        break block112;
                                                                                    }
                                                                                    v25 = (double)false;
                                                                                }
                                                                                if (v25 == false) break block118;
                                                                                var25_19 = GuiHost.P + 31.0f;
                                                                                try {
                                                                                    try {
                                                                                        cfr_temp_2 = mouseY - (double)(GuiHost.P + 45.0f);
                                                                                        v31 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                        v32 = var24_16;
                                                                                        if (a >= 0L) {
                                                                                            if (v32 == null) break block114;
                                                                                            if (v31 > 0) break block115;
                                                                                        }
                                                                                        ** GOTO lbl198
                                                                                    }
                                                                                    catch (NumberFormatException v33) {
                                                                                        throw ReflectionInterop.a("A", (Object)v33, (long)3058529662159255566L, (long)a);
                                                                                    }
                                                                                    cfr_temp_3 = (double)var25_19 - mouseY;
                                                                                    v31 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                }
                                                                                catch (NumberFormatException v34) {
                                                                                    throw ReflectionInterop.a("A", (Object)v34, (long)3058529662159255566L, (long)a);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v32 = var24_16;
lbl198:
                                                                                    // WatermarkWidget sources

                                                                                    if (v32 == null) break block116;
                                                                                    if (v31 > 0) break block117;
                                                                                }
                                                                                catch (NumberFormatException v35) {
                                                                                    throw ReflectionInterop.a("A", (Object)v35, (long)3058529662159255566L, (long)a);
                                                                                }
                                                                                v31 = (double)true;
                                                                                break block116;
                                                                            }
                                                                            catch (NumberFormatException v36) {
                                                                                throw ReflectionInterop.a("A", (Object)v36, (long)3058529662159255566L, (long)a);
                                                                            }
                                                                        }
                                                                        v31 = (double)false;
                                                                        break block116;
                                                                    }
                                                                    v31 = (double)false;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (a >= 0L) {
                                                                                    if (v31 == false) break block118;
                                                                                    v31 = (double)GuiHost.W;
                                                                                }
                                                                                v37 = var24_16;
                                                                                if (a >= 0L) {
                                                                                    if (v37 == null) break block119;
                                                                                }
                                                                                ** GOTO lbl248
                                                                            }
                                                                            catch (NumberFormatException v38) {
                                                                                throw ReflectionInterop.a("A", (Object)v38, (long)3058529662159255566L, (long)a);
                                                                            }
                                                                            if (v31 == false) break block118;
                                                                        }
                                                                        catch (NumberFormatException v39) {
                                                                            throw ReflectionInterop.a("A", (Object)v39, (long)3058529662159255566L, (long)a);
                                                                        }
                                                                        if (a <= 0L) break block120;
                                                                        if (GuiHost.H != null) break block118;
                                                                    }
                                                                    catch (NumberFormatException v40) {
                                                                        throw ReflectionInterop.a("A", (Object)v40, (long)3058529662159255566L, (long)a);
                                                                    }
                                                                    this.g((char)var20_13, (short)var21_14, var22_15);
                                                                    return;
                                                                }
                                                                catch (NumberFormatException v41) {
                                                                    throw ReflectionInterop.a("A", (Object)v41, (long)3058529662159255566L, (long)a);
                                                                }
                                                            }
                                                            var25_19 = GuiHost.I + 4.0f;
                                                        }
                                                        v31 = (cfr_temp_4 = mouseX - (double)(GuiHost.I + 4.0f + GuiHost.b - 8.0f)) == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                    }
                                                    try {
                                                        try {
                                                            v37 = var24_16;
lbl248:
                                                            // WatermarkWidget sources

                                                            if (a >= 0L) {
                                                                if (v37 == null) break block121;
                                                                if (v31 > 0) break block122;
                                                            }
                                                            ** GOTO lbl264
                                                        }
                                                        catch (NumberFormatException v42) {
                                                            throw ReflectionInterop.a("A", (Object)v42, (long)3058529662159255566L, (long)a);
                                                        }
                                                        cfr_temp_5 = (double)var25_19 - mouseX;
                                                        v31 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v43) {
                                                        throw ReflectionInterop.a("A", (Object)v43, (long)3058529662159255566L, (long)a);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v37 = var24_16;
lbl264:
                                                        // WatermarkWidget sources

                                                        if (v37 == null) break block123;
                                                        if (v31 > 0) break block124;
                                                    }
                                                    catch (NumberFormatException v44) {
                                                        throw ReflectionInterop.a("A", (Object)v44, (long)3058529662159255566L, (long)a);
                                                    }
                                                    v31 = (double)true;
                                                    break block123;
                                                }
                                                catch (NumberFormatException v45) {
                                                    throw ReflectionInterop.a("A", (Object)v45, (long)3058529662159255566L, (long)a);
                                                }
                                            }
                                            v31 = (double)false;
                                            break block123;
                                        }
                                        v31 = (double)false;
                                    }
                                    if (v31 == false) break block138;
                                    var25_19 = GuiHost.P + 28.0f;
                                    try {
                                        try {
                                            cfr_temp_6 = mouseY - (double)(GuiHost.P + 48.0f);
                                            v46 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                            v47 = var24_16;
                                            if (a > 0L) {
                                                if (v47 == null) break block125;
                                                if (v46 > 0) break block126;
                                            }
                                            ** GOTO lbl302
                                        }
                                        catch (NumberFormatException v48) {
                                            throw ReflectionInterop.a("A", (Object)v48, (long)3058529662159255566L, (long)a);
                                        }
                                        cfr_temp_7 = (double)var25_19 - mouseY;
                                        v46 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v49) {
                                        throw ReflectionInterop.a("A", (Object)v49, (long)3058529662159255566L, (long)a);
                                    }
                                }
                                try {
                                    try {
                                        v47 = var24_16;
lbl302:
                                        // WatermarkWidget sources

                                        if (v47 == null) break block127;
                                        if (v46 > 0) break block128;
                                    }
                                    catch (NumberFormatException v50) {
                                        throw ReflectionInterop.a("A", (Object)v50, (long)3058529662159255566L, (long)a);
                                    }
                                    v46 = (double)true;
                                    break block127;
                                }
                                catch (NumberFormatException v51) {
                                    throw ReflectionInterop.a("A", (Object)v51, (long)3058529662159255566L, (long)a);
                                }
                            }
                            v46 = (double)false;
                            break block127;
                        }
                        v46 = (double)false;
                    }
                    if (v46 != false) {
                        block134: {
                            block131: {
                                block132: {
                                    block130: {
                                        block129: {
                                            var25_20 = GuiHost.H;
                                            try {
                                                v52 = var25_20;
                                                if (var24_16 == null) break block129;
                                                if (v52 == null) break block130;
                                            }
                                            catch (NumberFormatException v53) {
                                                throw ReflectionInterop.a("A", (Object)v53, (long)3058529662159255566L, (long)a);
                                            }
                                            v52 = var25_20;
                                        }
                                        var27_27 = v52;
                                        var28_30 = false;
                                        GuiHost.H = null;
                                        return;
                                    }
                                    try {
                                        block133: {
                                            try {
                                                try {
                                                    if (a < 0L) break block131;
                                                    v54 = GuiHost.W;
                                                    if (var24_16 == null) break block132;
                                                    if (!v54) break block133;
                                                }
                                                catch (NumberFormatException v55) {
                                                    throw ReflectionInterop.a("A", (Object)v55, (long)3058529662159255566L, (long)a);
                                                }
                                                GuiHost.W = false;
                                                GuiHost.p = GuiHost.a("g", (int)569, (long)(3127935671726519612L ^ a));
                                                if (var24_16 != null) break block134;
                                            }
                                            catch (NumberFormatException v56) {
                                                throw ReflectionInterop.a("A", (Object)v56, (long)3058529662159255566L, (long)a);
                                            }
                                        }
                                        v54 = true;
                                    }
                                    catch (NumberFormatException v57) {
                                        throw ReflectionInterop.a("A", (Object)v57, (long)3058529662159255566L, (long)a);
                                    }
                                }
                                GuiHost.W = v54;
                            }
                            GuiHost.p = "";
                        }
                        return;
                    }
                }
                var25_21 = GuiHost.z;
                var26_24 = false;
                block82: for (T var28_31 : var25_21) {
                    var29_34 = (ScreenManager)var28_31;
                    var30_36 = false;
                    try {
                        var29_34.T(mouseX, mouseY, var10_6, button);
                        while (a > 0L && var24_16 != null) {
                            if (var24_16 != null) continue block82;
                            if (a < 0L) continue;
                            break block82;
                        }
                        break;
                    }
                    catch (NumberFormatException v58) {
                        throw ReflectionInterop.a("A", (Object)v58, (long)3058529662159255566L, (long)a);
                    }
                }
                try {
                    if (button == 0) {
                        v59 = GuiHost.Y;
                        if (a < 0L) break block135;
                        v59 = v59;
                        if (v59 == null) break block135;
                    }
                    ** GOTO lbl397
                }
                catch (NumberFormatException v60) {
                    throw ReflectionInterop.a("A", (Object)v60, (long)3058529662159255566L, (long)a);
                }
                var27_28 = v59;
                var28_32 = false;
                ColorPalette.I.d((ThemeConfig)var27_28, var15_10);
                break block136;
            }
            try {
                block139: {
                    if (a > 0L) {
                        if (var24_16 != null) break block136;
                    }
                    break block139;
lbl397:
                    // WatermarkWidget sources

                    v59 = v61 = GuiHost.Y;
                }
                if (v59 == null) break block136;
            }
            catch (NumberFormatException v62) {
                throw ReflectionInterop.a("A", (Object)v62, (long)3058529662159255566L, (long)a);
            }
            var27_28 = v61;
            var28_33 = false;
            GuiHost.z.clear();
            GuiHost.H = GuiHost.Y;
            var29_35 = 0;
            v63 = GuiHost.H;
            Intrinsics.checkNotNull(v63);
            var23_38 = v63;
            var30_37 = ColorPalette.I.F(var12_7, var23_38, (char)var13_8, (char)var14_9);
            var31_39 = false;
            var32_40 = var30_37.entrySet().iterator();
            block84: while (var32_40.hasNext()) {
                var34_42 = var33_41 = var32_40.next();
                var35_43 = false;
                v64 = (String)var34_42.getKey();
                v65 = GuiHost.H;
                Intrinsics.checkNotNull(v65);
                GuiHost.z.add(new ScreenManager(v64, v65, GuiHost.I + 4.0f, GuiHost.P + 55.0f + (float)var29_35 * 16.0f, var8_5, (Color)var34_42.getValue()));
                ++var29_35;
                try {
                    do {
                        v66 = var24_16;
                        if (a > 0L) {
                            if (v66 == null) break block136;
                            v66 = var24_16;
                        }
                        if (v66 != null) continue block84;
                    } while (a <= 0L);
                    break;
                }
                catch (NumberFormatException v67) {
                    throw ReflectionInterop.a("A", (Object)v67, (long)3058529662159255566L, (long)a);
                }
            }
        }
    }

    public final void h(double mouseX, long a10, double mouseY, int button) {
        a10 = a ^ a10;
        Iterable iterable = z;
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-806490951715232065L, (long)a10);
        block2: for (Object t10 : iterable) {
            ScreenManager uu2 = (ScreenManager)t10;
            boolean bl3 = false;
            try {
                uu2.P();
                do {
                    CallSite callSite2 = callSite;
                    if (a10 >= 0L) {
                        if (callSite2 == null) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (a10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-796515594154826098L, (long)a10);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void Z(int keyCode, int scanCode, int modifiers, int a10, int a11, byte a12) {
        int n10;
        CallSite callSite;
        int n11;
        int n12;
        int n13;
        long l10;
        block17: {
            long l11 = l10 = ((long)a10 << 32 | (long)a11 << 40 >>> 32 | (long)a12 << 56 >>> 56) ^ a;
            long l12 = l11 ^ 0x4B89154246D9L;
            n13 = (int)(l12 >>> 48);
            n12 = (int)(l12 << 16 >>> 48);
            n11 = (int)(l12 << 32 >>> 32);
            long l13 = l11 ^ 0x4DD98598ED8FL;
            Iterable iterable = z;
            boolean bl2 = false;
            Iterator iterator2 = iterable.iterator();
            callSite = ReflectionInterop.a("A", (long)1279235521541079985L, (long)l10);
            block15: while (iterator2.hasNext()) {
                Object t10 = iterator2.next();
                ScreenManager uu2 = (ScreenManager)t10;
                boolean bl3 = false;
                try {
                    uu2.P(keyCode, l13);
                    while (a11 > 0 && callSite != null) {
                        if (callSite != null) continue block15;
                        if (a11 <= 0) continue;
                        break block15;
                    }
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1295964002213512064L, (long)l10);
                }
            }
            try {
                n10 = W;
                if (a12 >= 0 || callSite == null) break block17;
                if (n10 == 0) return;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1295964002213512064L, (long)l10);
            }
            n10 = keyCode;
        }
        try {
            try {
                try {
                    switch (n10) {
                        case 259: {
                            p = StringsKt.dropLast(p, 1);
                            if (callSite != null) return;
                        }
                        case 257: {
                            this.g((char)n13, (short)n12, n11);
                            if (callSite != null) return;
                        }
                        case 256: {
                            W = false;
                            p = GuiHost.a("g", (int)32258, (long)(0x3AA2BD281F02F281L ^ l10));
                            return;
                        }
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1295964002213512064L, (long)l10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1295964002213512064L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1295964002213512064L, (long)l10);
        }
    }

    private final void g(char c10, short s10, int n10) {
        int n11;
        long l10;
        long l11;
        long l12;
        block3: {
            boolean bl2;
            block2: {
                long l13 = l12 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
                l11 = l13 ^ 0x7FA20B3C4736L;
                long l14 = l13 ^ 0x15AC789C125FL;
                l10 = l14 >>> 16;
                n11 = (int)(l14 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-948401823525281625L, (long)l12);
                try {
                    bl2 = StringsKt.isBlank(p);
                    if (callSite == null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-942826711499366250L, (long)l12);
                }
                bl2 = false;
            }
            W = bl2;
            p = GuiHost.a("g", (int)32258, (long)(0x3AA2E5553EF71197L ^ l12));
            return;
        }
        ColorPalette z82 = ColorPalette.I;
        boolean bl3 = false;
        FileUtil.S.v().I(l10, (short)n11).add(new ThemeConfig(p, l11, z82.O(), z82.T(), z82.F(), z82.r(), z82.E(), z82.M(), z82.N(), z82.h(), z82.a(), z82.U(), z82.V(), z82.p()));
        W = false;
        p = GuiHost.a("g", (int)32258, (long)(0x3AA2E5553EF71197L ^ l12));
    }

    public final void w(long a10, char chr, char a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3ABF4620DC59L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Iterable iterable = z;
        CallSite callSite = ReflectionInterop.a("A", (long)-4628635240555991630L, (long)l10);
        boolean bl2 = false;
        block4: for (Object t10 : iterable) {
            ScreenManager uu2 = (ScreenManager)t10;
            boolean bl3 = false;
            try {
                uu2.q(chr, (short)n10, n11, (char)n12);
                while (a10 >= 0L && callSite != null) {
                    if (callSite != null) continue block4;
                    if (a11 <= '\u0000') continue;
                    break block4;
                }
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4611904492006543997L, (long)l10);
            }
        }
        try {
            if (a11 >= '\u0000' && W) {
                p = p + chr;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4611904492006543997L, (long)l10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean Z(double mX, double mY, short a, double amount, short a, int a) {
        block37: {
            block36: {
                block34: {
                    block35: {
                        block32: {
                            block31: {
                                block33: {
                                    block30: {
                                        block28: {
                                            block27: {
                                                block29: {
                                                    block26: {
                                                        var10_7 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ GuiHost.a;
                                                        var13_8 = GuiHost.I;
                                                        var12_9 = ReflectionInterop.a("A", (long)1435755621791531421L, (long)var10_7);
                                                        try {
                                                            try {
                                                                cfr_temp_0 = mX - (double)(GuiHost.I + GuiHost.b);
                                                                EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                if (var12_9 == null) break block26;
                                                                if (EnumHolder135 > 0) break block27;
                                                            }
                                                            catch (NumberFormatException Proxy) {
                                                                throw ReflectionInterop.a("A", (Object)Proxy, (long)1427682487928242604L, (long)var10_7);
                                                            }
                                                            cfr_tempFixall = (double)var13_8 - mX;
                                                            EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)1427682487928242604L, (long)var10_7);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var12_9 == null) break block28;
                                                            if (EnumHolder135 > 0) break block29;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw ReflectionInterop.a("A", (Object)Internal36, (long)1427682487928242604L, (long)var10_7);
                                                        }
                                                        EnumHolder135 = (double)true;
                                                        break block28;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)1427682487928242604L, (long)var10_7);
                                                    }
                                                }
                                                EnumHolder135 = (double)false;
                                                break block28;
                                            }
                                            EnumHolder135 = (double)false;
                                        }
                                        if (EnumHolder135 == false) break block37;
                                        var13_8 = GuiHost.P;
                                        try {
                                            try {
                                                cfr_temp_2 = mY - (double)(GuiHost.P + GuiHost.G);
                                                EnumHolder136 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                EnumHolder137 = var12_9;
                                                if (a >= 0) {
                                                    if (EnumHolder137 == null) break block30;
                                                    if (EnumHolder136 > 0) break block31;
                                                }
                                                ** GOTO lbl59
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)1427682487928242604L, (long)var10_7);
                                            }
                                            cfr_temp_3 = (double)var13_8 - mY;
                                            EnumHolder136 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)1427682487928242604L, (long)var10_7);
                                        }
                                    }
                                    try {
                                        try {
                                            EnumHolder137 = var12_9;
lbl59:
                                            // WatermarkWidget sources

                                            if (EnumHolder137 == null) break block32;
                                            if (EnumHolder136 > 0) break block33;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)1427682487928242604L, (long)var10_7);
                                        }
                                        EnumHolder136 = (double)true;
                                        break block32;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw ReflectionInterop.a("A", (Object)v10, (long)1427682487928242604L, (long)var10_7);
                                    }
                                }
                                EnumHolder136 = (double)false;
                                break block32;
                            }
                            EnumHolder136 = (double)false;
                        }
                        if (EnumHolder136 == false) break block37;
                        GuiHost.u += (float)amount * 10.0f;
                        var13_8 = 0.0f;
                        var13_8 = 14.0f;
                        var14_10 = GuiHost.z;
                        var15_11 = false;
                        block22: for (T var17_13 : var14_10) {
                            var18_14 = (ScreenManager)var17_13;
                            var19_15 = false;
                            var13_8 += var18_14.n() + WatermarkWidget.0f;
                            try {
                                while (a >= 0 && var12_9 != null) {
                                    if (var12_9 != null) continue block22;
                                    if (a <= 0) continue;
                                    break block22;
                                }
                                break;
                            }
                            catch (NumberFormatException v11) {
                                throw ReflectionInterop.a("A", (Object)v11, (long)1427682487928242604L, (long)var10_7);
                            }
                        }
                        try {
                            cfr_temp_4 = var13_8 - 14.0f;
                            v12 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                            if (var12_9 == null) break block34;
                            if (v12 != false) break block35;
                        }
                        catch (NumberFormatException v13) {
                            throw ReflectionInterop.a("A", (Object)v13, (long)1427682487928242604L, (long)var10_7);
                        }
                        v12 = (float)true;
                        break block34;
                    }
                    v12 = (float)false;
                }
                try {
                    if (a < 0) break block36;
                    if (v12 != false) {
                        return false;
                    }
                }
                catch (NumberFormatException v14) {
                    throw ReflectionInterop.a("A", (Object)v14, (long)1427682487928242604L, (long)var10_7);
                }
                GuiHost.u = Math.clamp(GuiHost.u, -var13_8 + (float)GuiHost.b("m", (int)28771, (long)(4432160062436933609L ^ var10_7)), 0.0f);
                v12 = (float)true;
            }
            return (boolean)v12;
        }
        return false;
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
                                GuiHost.a = KeyCombiner.a(2159296026282282088L, 4242750128453797543L, MethodHandles.lookup().lookupClass()).a(58014701244650L);
                                EnumHolder135 = var31 = GuiHost.a ^ 12746650515495L;
                                var33Fixall = EnumHolder135 ^ 69820587206700L;
                                Proxy = EnumHolder135 ^ 82641804046129L;
                                var35_2 = (int)(Proxy >>> 48);
                                var36_3 = (int)(Proxy << 16 >>> 48);
                                var37_4 = (int)(Proxy << 32 >>> 32);
                                ShaderManager = EnumHolder135 ^ 80567664570702L;
                                var38_5 = (int)(ShaderManager >>> 48);
                                var39_6 = (int)(ShaderManager << 16 >>> 48);
                                var40_7 = (int)(ShaderManager << 32 >>> 32);
                                GuiHost.f = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (Object)new String[5], (long)-2563272119534876026L, (long)var31);
                                var22_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_9 = 1; var23_9 < 8; ++var23_9) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_9] = (byte)(var31 << var23_9 * 8 >>> 56);
                                }
                                var22_8.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_10 = new String[12];
                                var27_11 = 0;
                                var26_12 = "\u00f0\u001a\\\u00e3\u0080\u00ddf\u00f8{\u0091^h7\u0099np\u00f6#\u00f7^\u00bd gRV&5o,\u0088\u00a4\u0011\u0018\u00e5Rq\u00a9/Q\u00b5\u00f7\u0089u\u00bbr\\h\u00edW\u0089i`0\u00d4~y\u00a4\u00103t\u00e98F-\u00ae\u00afW\u0095\u00888\u00f10\u001f\u00f6\u0018T\u00b9\u00fd\AutoEz\u00df\u00d7\u00e4\u0089\u0095\u00c0\u00b3&aQ\u00f8\u0095\u00a9<\u00de\u00d4\u0084\u00f3Z f_\u00f2\u00c7x\u0000\u00bf\u00b7\u00bd\u00bc\u0099o\u00d7+\u00ab\u00d4\u00d5ktF0M\u00af\u00c0\u00df\u00baj\u0084F\u00c8w\u00d8\u0010\u009f \u00b3\u00c9\u00deB=F\u00c4 \u00171!A4\u0005\u0010O\u0005\u008a\u00c9\u00c6l\u000b\u0091\u0098\u007fnl\u008d\u00b6(\u000f\u00180\u00a8\u0015\u00d5\u0017\u00e2\u00d4\u008b\u0084\f\u00d3\u00d7\u00c7$j\u00aaA\u0099\b\u00ca\u00b9\u00caI>\u0010\u00a3\u00e4\u0015\u00e28/\u000fZ\u0004\u00d9{\u001e\u0088\u0012\u00df\u00e8 \u0017\u0019\u000f\u00d9\\\u00b6\u00d3\u0013%8\u0005\u00ee\u0089]wf\u0004b\u00a9\u00db!C\u0016\u00f5\u0004\u00ca\u0015\u000e\u0096c\u0087\u00bb";
                                var28_13 = "\u00f0\u001a\\\u00e3\u0080\u00ddf\u00f8{\u0091^h7\u0099np\u00f6#\u00f7^\u00bd gRV&5o,\u0088\u00a4\u0011\u0018\u00e5Rq\u00a9/Q\u00b5\u00f7\u0089u\u00bbr\\h\u00edW\u0089i`0\u00d4~y\u00a4\u00103t\u00e98F-\u00ae\u00afW\u0095\u00888\u00f10\u001f\u00f6\u0018T\u00b9\u00fd\AutoEz\u00df\u00d7\u00e4\u0089\u0095\u00c0\u00b3&aQ\u00f8\u0095\u00a9<\u00de\u00d4\u0084\u00f3Z f_\u00f2\u00c7x\u0000\u00bf\u00b7\u00bd\u00bc\u0099o\u00d7+\u00ab\u00d4\u00d5ktF0M\u00af\u00c0\u00df\u00baj\u0084F\u00c8w\u00d8\u0010\u009f \u00b3\u00c9\u00deB=F\u00c4 \u00171!A4\u0005\u0010O\u0005\u008a\u00c9\u00c6l\u000b\u0091\u0098\u007fnl\u008d\u00b6(\u000f\u00180\u00a8\u0015\u00d5\u0017\u00e2\u00d4\u008b\u0084\f\u00d3\u00d7\u00c7$j\u00aaA\u0099\b\u00ca\u00b9\u00caI>\u0010\u00a3\u00e4\u0015\u00e28/\u000fZ\u0004\u00d9{\u001e\u0088\u0012\u00df\u00e8 \u0017\u0019\u000f\u00d9\\\u00b6\u00d3\u0013%8\u0005\u00ee\u0089]wf\u0004b\u00a9\u00db!C\u0016\u00f5\u0004\u00ca\u0015\u000e\u0096c\u0087\u00bb".length();
                                var25_14 = 32;
                                var24_15 = -1;
lbl33:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_15;
                                    ReflectionUtil157 = var26_12.substring(EnumHolder137, EnumHolder137 + var25_14);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl38:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = GuiHost.a(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    var26_12 = "\u00a6\u00ca\u0084L\taLw\u00fa\u008d\u00de\u0080\u00bd%d\u00f3#\rb\u00b1\u0083\u00ff\u0087/\u0099U\u00f8-\u00cf\u00aa\u0011K \u0007\u0016\u00d1\u00b5\u001f\u00fd\u00e0\u001f\u00ca\u001e\u00b2\u00e3\u00a1r\u00ae\u0087\InventoryManager\u00c1)\u000b\u00d8(rJU1\u00c31\u0090\u00e9{";
                                    var28_13 = "\u00a6\u00ca\u0084L\taLw\u00fa\u008d\u00de\u0080\u00bd%d\u00f3#\rb\u00b1\u0083\u00ff\u0087/\u0099U\u00f8-\u00cf\u00aa\u0011K \u0007\u0016\u00d1\u00b5\u001f\u00fd\u00e0\u001f\u00ca\u001e\u00b2\u00e3\u00a1r\u00ae\u0087\InventoryManager\u00c1)\u000b\u00d8(rJU1\u00c31\u0090\u00e9{".length();
                                    var25_14 = 32;
                                    var24_15 = -1;
lbl47:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_15;
                                        ReflectionUtil157 = var26_12.substring(ItemUtil10, ItemUtil10 + var25_14);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl52:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = GuiHost.a(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_16 = var22_8.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl64:
                                // 1 sources

                                ** continue;
                            }
                        }
                        GuiHost.c = var29_10;
                        GuiHost.e = new String[12];
                        GuiHost.i = new HashMap<K, V>(13);
                        var11_17 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_18 = 1; var12_18 < 8; ++var12_18) {
                            v12 = v12;
                            v12[var12_18] = (byte)(var31 << var12_18 * 8 >>> 56);
                        }
                        var11_17.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_19 = new long[16];
                        var14_20 = 0;
                        var15_21 = "\u0097]F\u00e8l\u00ed\u00f3\u00b3X>\u00ae\u00db-\n;\u0093\u00de\u00f7\u0017y\u00f7\u00b8\u0096\u00e9\u0083\u0019*\u00a9\u00b9\u00a5\u00f5\u00f1g\u0098`\u00ecC2 Y\u00c4*\u001e\u00e7<\u00e8\u0094_\u00bd\u00cc\u009b\u00c1\u0083h\u00a7\u00fax\u00ec|,B\u00e4\u00f9($fqV\u001e\u00c1p\u00b4\u00f7X*\u00a2\u00f9\u007f\u0089\u00b6^\u007f\u00cb\u00db\u00fa!\u00c1\u00fc\u0004\u00dd\u0011|\u001c_\u00ecG:\u001e)\u0092y\u00d0\u0010%Zy\u0093\u00b84\n\u0000\n";
                        var16_22 = "\u0097]F\u00e8l\u00ed\u00f3\u00b3X>\u00ae\u00db-\n;\u0093\u00de\u00f7\u0017y\u00f7\u00b8\u0096\u00e9\u0083\u0019*\u00a9\u00b9\u00a5\u00f5\u00f1g\u0098`\u00ecC2 Y\u00c4*\u001e\u00e7<\u00e8\u0094_\u00bd\u00cc\u009b\u00c1\u0083h\u00a7\u00fax\u00ec|,B\u00e4\u00f9($fqV\u001e\u00c1p\u00b4\u00f7X*\u00a2\u00f9\u007f\u0089\u00b6^\u007f\u00cb\u00db\u00fa!\u00c1\u00fc\u0004\u00dd\u0011|\u001c_\u00ecG:\u001e)\u0092y\u00d0\u0010%Zy\u0093\u00b84\n\u0000\n".length();
                        var13_23 = 0;
                        while (true) {
                            var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                            v13 = var17_19;
                            v14 = var14_20++;
                            v15 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_23 < var16_22) ** continue;
                            var15_21 = "\u0091\u00dfh\u00f3\u00ed}y+\u000f\u00e1n\u0090\u00e6Vr\\";
                            var16_22 = "\u0091\u00dfh\u00f3\u00ed}y+\u000f\u00e1n\u0090\u00e6Vr\\".length();
                            var13_23 = 0;
                            while (true) {
                                var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                                v13 = var17_19;
                                v14 = var14_20++;
                                v15 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                                v16 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl104:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_23 < var16_22) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_25 = v15;
                    var21_26 = var11_17.doFinal(new byte[]{(byte)(var19_25 >>> 56), (byte)(var19_25 >>> 48), (byte)(var19_25 >>> 40), (byte)(var19_25 >>> 32), (byte)(var19_25 >>> 24), (byte)(var19_25 >>> 16), (byte)(var19_25 >>> 8), (byte)var19_25});
                    v17 = ((long)var21_26[0] & 255L) << 56 | ((long)var21_26[1] & 255L) << 48 | ((long)var21_26[WatermarkWidget] & 255L) << 40 | ((long)var21_26[3] & 255L) << 32 | ((long)var21_26[4] & 255L) << 24 | ((long)var21_26[5] & 255L) << 16 | ((long)var21_26[6] & 255L) << 8 | (long)var21_26[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl117:
                        // 1 sources

                        ** continue;
                    }
                }
                GuiHost.g = var17_19;
                GuiHost.h = new Integer[16];
                GuiHost.l = new HashMap<K, V>(13);
                var0_27 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var1_28 = 1; var1_28 < 8; ++var1_28) {
                    v20 = v20;
                    v20[var1_28] = (byte)(var31 << var1_28 * 8 >>> 56);
                }
                var0_27.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var6_29 = new long[3];
                var3_30 = 0;
                var4_31 = "K\u00db\u00c7\u000b\u009c\u0097J\u0095L\u00cb'\u00f2\u0001\u000f\u008a\u00ea\u0000\u001a\u009e\u00c0\u0001\u0080\u009f\u00c2";
                var5_32 = "K\u00db\u00c7\u000b\u009c\u0097J\u0095L\u00cb'\u00f2\u0001\u000f\u008a\u00ea\u0000\u001a\u009e\u00c0\u0001\u0080\u009f\u00c2".length();
                var2_33 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl139:
                // 1 sources

                while (true) {
                    var6_29[v21] = ((long)var10_36[0] & 255L) << 56 | ((long)var10_36[1] & 255L) << 48 | ((long)var10_36[WatermarkWidget] & 255L) << 40 | ((long)var10_36[3] & 255L) << 32 | ((long)var10_36[4] & 255L) << 24 | ((long)var10_36[5] & 255L) << 16 | ((long)var10_36[6] & 255L) << 8 | (long)var10_36[7] & 255L;
                    if (var2_33 < var5_32) ** continue;
                    break block26;
                    break;
                }
            }
            var7_34 = var4_31.substring(var2_33, var2_33 += 8).getBytes("ISO-8859-1");
            v21 = var3_30++;
            var8_35 = ((long)var7_34[0] & 255L) << 56 | ((long)var7_34[1] & 255L) << 48 | ((long)var7_34[WatermarkWidget] & 255L) << 40 | ((long)var7_34[3] & 255L) << 32 | ((long)var7_34[4] & 255L) << 24 | ((long)var7_34[5] & 255L) << 16 | ((long)var7_34[6] & 255L) << 8 | (long)var7_34[7] & 255L;
            var10_36 = var0_27.doFinal(new byte[]{(byte)(var8_35 >>> 56), (byte)(var8_35 >>> 48), (byte)(var8_35 >>> 40), (byte)(var8_35 >>> 32), (byte)(var8_35 >>> 24), (byte)(var8_35 >>> 16), (byte)(var8_35 >>> 8), (byte)var8_35});
            ** while (true)
        }
        GuiHost.j = var6_29;
        GuiHost.k = new Long[3];
        GuiHost.v = new GuiHost();
        GuiHost.b = 120.0f;
        GuiHost.G = 270.0f;
        GuiHost.I = (float)Mc.H((short)var35_2, (short)var36_3, var37_4).getWindow().getScaledWidth() - GuiHost.b - 5.0f;
        GuiHost.P = (float)Mc.H((short)var35_2, (short)var36_3, var37_4).getWindow().getScaledHeight() / WatermarkWidget.0f - GuiHost.G / WatermarkWidget.0f;
        GuiHost.z = new ArrayList<E>();
        GuiHost.p = GuiHost.a("g", (int)32258, (long)(4225198562929688370L ^ var31));
        GuiHost.M = new ClickGuiState(Easing.OUT_QUINT, (long)GuiHost.c("f", (int)29195, (long)(6230583754493752956L ^ var31)), (short)var38_5, (short)var39_6, var40_7);
        GuiHost.o = new ClickGuiState(Easing.OUT_QUINT, (long)GuiHost.c("f", (int)894, (long)(2471527957773813512L ^ var31)), (short)var38_5, (short)var39_6, var40_7);
        GuiHost.m = new ClickGuiState(Easing.OUT_QUINT, (long)GuiHost.c("f", (int)894, (long)(2471527957773813512L ^ var31)), (short)var38_5, (short)var39_6, var40_7);
        GuiHost.d = new Icon((String)GuiHost.a("g", (int)2509, (long)(1152691418685720831L ^ var31)), var33Fixall, (int)GuiHost.b("m", (int)25781, (long)(2512288603826988193L ^ var31)), (int)GuiHost.b("m", (int)1470, (long)(7454068697136940452L ^ var31)));
        GuiHost.U = new Icon((String)GuiHost.a("g", (int)29307, (long)(759418746175664972L ^ var31)), var33Fixall, (int)GuiHost.b("m", (int)1470, (long)(7454068697136940452L ^ var31)), (int)GuiHost.b("m", (int)1470, (long)(7454068697136940452L ^ var31)));
    }

    public static void D(String[] stringArray) {
        s = stringArray;
    }

    public static String[] Z() {
        return s;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1CD9;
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
                throw new RuntimeException("su/catlean/GuiHost", exception);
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
            GuiHost.e[n11] = GuiHost.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiHost.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiHost" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1DF1;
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
                throw new RuntimeException("su/catlean/GuiHost", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiHost.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiHost.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiHost" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x599E;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiHost", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiHost.k[n11] = l13;
        }
        return k[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiHost.c(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiHost" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiHost.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiHost.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GuiHost.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

