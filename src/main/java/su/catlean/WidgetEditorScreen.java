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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiInputDispatcher;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil21;
import su.catlean.ClickGuiScreen;
import su.catlean.RenderUtil;
import su.catlean.RenderShapeBatch;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.GuiUtil24;
import su.catlean.ColorPalette;

public final class WidgetEditorScreen
extends Screen {
    @NotNull
    public static final WidgetEditorScreen Q;
    @NotNull
    private static final ClickGuiState H;
    private static float T;
    private static float G;
    private static float V;
    private static float E;
    private static boolean i;
    private static float c;
    private static float L;
    private static boolean h;
    private static boolean O;
    @NotNull
    private static ArrayList R;
    private static int z;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map j;

    private WidgetEditorScreen(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x5596603447559BCDL ^ l10;
        super(Text.Flight((String)"catlean-widget-editor"));
    }

    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        block71: {
            float f10;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            block68: {
                int n10;
                int n11;
                int n12;
                block69: {
                    float f11;
                    float f12;
                    float f13;
                    long l16;
                    block70: {
                        int n13;
                        int n14;
                        block65: {
                            float f14;
                            block66: {
                                block67: {
                                    float f15;
                                    block63: {
                                        block64: {
                                            float f16;
                                            ClickGuiState aa2;
                                            boolean bl2;
                                            long l17;
                                            block62: {
                                                block61: {
                                                    float f17;
                                                    block59: {
                                                        block58: {
                                                            block60: {
                                                                block57: {
                                                                    float f18;
                                                                    block55: {
                                                                        block54: {
                                                                            block56: {
                                                                                block53: {
                                                                                    block52: {
                                                                                        MinecraftClient minecraftClient;
                                                                                        int n15;
                                                                                        int n16;
                                                                                        int n17;
                                                                                        block50: {
                                                                                            block51: {
                                                                                                long l18 = l15 = a ^ 0x515A64351FD0L;
                                                                                                l17 = l18 ^ 0x7A034484D341L;
                                                                                                l14 = l18 ^ 0x179BF448B2F2L;
                                                                                                l13 = l18 ^ 0x37F36AE139F8L;
                                                                                                long l19 = l18 ^ 0x61CE23C01BC1L;
                                                                                                n12 = (int)(l19 >>> 32);
                                                                                                n11 = (int)(l19 << 32 >>> 48);
                                                                                                n10 = (int)(l19 << 48 >>> 48);
                                                                                                long l20 = l18 ^ 0x46B076A1266DL;
                                                                                                n17 = (int)(l20 >>> 48);
                                                                                                n16 = (int)(l20 << 16 >>> 48);
                                                                                                n15 = (int)(l20 << 32 >>> 32);
                                                                                                l12 = l18 ^ 0x189A0025C721L;
                                                                                                l16 = l18 ^ 0x70AE9486D6C1L;
                                                                                                l11 = l18 ^ 0x4D6F3145E989L;
                                                                                                l10 = l18 ^ 0x724C41871BF6L;
                                                                                                CallSite callSite2 = ReflectionInterop.a("A", (long)6162746931023392251L, (long)l15);
                                                                                                long cfr_ignored_3 = 0x1AE45A0877B196FAL ^ l15;
                                                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                                                                callSite = callSite2;
                                                                                                try {
                                                                                                    try {
                                                                                                        minecraftClient = Mc.H((short)n17, (short)n16, n15);
                                                                                                        if (callSite == null) break block50;
                                                                                                        if (minecraftClient.world != null) break block51;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                                    }
                                                                                                    ClickGuiScreen.D.renderBackground(context, mouseX, mouseY, delta);
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                                }
                                                                                            }
                                                                                            super.render(context, mouseX, mouseY, delta);
                                                                                            minecraftClient = Mc.H((short)n17, (short)n16, n15);
                                                                                        }
                                                                                        n14 = minecraftClient.getWindow().getScaledWidth();
                                                                                        n13 = Mc.H((short)n17, (short)n16, n15).getWindow().getScaledHeight();
                                                                                        try {
                                                                                            try {
                                                                                                if (callSite == null || !O) break block52;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                            }
                                                                                            V = (float)mouseX - T;
                                                                                            E = (float)mouseY - G;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                        }
                                                                                    }
                                                                                    f13 = V - 4.0f;
                                                                                    f10 = V - 4.0f + 100.0f;
                                                                                    f12 = mouseX;
                                                                                    try {
                                                                                        try {
                                                                                            f18 = f13 == f12 ? 0 : (f13 < f12 ? -1 : 1);
                                                                                            if (callSite == null) break block53;
                                                                                            if (f18 > 0) break block54;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                        }
                                                                                        f18 = f12 == f10 ? 0 : (f12 < f10 ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (callSite == null) break block55;
                                                                                        if (f18 > 0) break block56;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                    }
                                                                                    f18 = 1.0f;
                                                                                    break block55;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                                }
                                                                            }
                                                                            f18 = 0.0f;
                                                                            break block55;
                                                                        }
                                                                        f18 = 0.0f;
                                                                    }
                                                                    if (f18 == false) break block61;
                                                                    f13 = E - 8.0f;
                                                                    f10 = E - 5.0f;
                                                                    f12 = mouseY;
                                                                    try {
                                                                        try {
                                                                            f17 = f13 == f12 ? 0 : (f13 < f12 ? -1 : 1);
                                                                            if (callSite == null) break block57;
                                                                            if (f17 > 0) break block58;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                        }
                                                                        f17 = f12 == f10 ? 0 : (f12 < f10 ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite == null) break block59;
                                                                        if (f17 > 0) break block60;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                    }
                                                                    f17 = 1.0f;
                                                                    break block59;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                                }
                                                            }
                                                            f17 = 0.0f;
                                                            break block59;
                                                        }
                                                        f17 = 0.0f;
                                                    }
                                                    try {
                                                        if (f17 == false) break block61;
                                                        bl2 = true;
                                                        break block62;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                                    }
                                                }
                                                bl2 = false;
                                            }
                                            try {
                                                h = bl2;
                                                aa2 = H;
                                                f16 = h ? 1.0f : 0.0f;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                            }
                                            try {
                                                aa2.j(f16, l17);
                                                float f19 = V - -1.0f;
                                                f15 = f19 == 0.0f ? 0 : (f19 < 0.0f ? -1 : 1);
                                                if (callSite == null) break block63;
                                                if (f15 != false) break block64;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                            }
                                            f15 = 1.0f;
                                            break block63;
                                        }
                                        f15 = 0.0f;
                                    }
                                    try {
                                        try {
                                            if (f15 == false) break block65;
                                            float f20 = E - -1.0f;
                                            f14 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
                                            if (callSite == null) break block66;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                        }
                                        if (f14 != false) break block67;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                    }
                                    f14 = 1.0f;
                                    break block66;
                                }
                                f14 = 0.0f;
                            }
                            try {
                                if (f14 != false) {
                                    V = (float)n14 / WatermarkWidget.0f - (float)WidgetEditorScreen.b("n", (int)30019, (long)(0x1041377D8D3A2FA4L ^ l15));
                                    E = 50.0f;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                            }
                        }
                        try {
                            try {
                                try {
                                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                                    float f21 = (float)n13 - 10.0f;
                                    Color color = Color.WHITE;
                                    long cfr_ignored_4 = 0x5C0DCE3CF28D75D5L ^ l15;
                                    Intrinsics.checkNotNullExpressionValue(color, "WHITE");
                                    RenderUtil.E.s(matrix3x2fStack, 5.0f, 5.0f, l16, (float)n14 - 10.0f, f21, color);
                                    if (callSite == null) break block68;
                                    if (!(Math.abs((float)mouseX - c) > 1.0f)) break block69;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                                }
                                float f22 = Math.abs((float)mouseY - L) - 1.0f;
                                f11 = f22 == 0.0f ? 0 : (f22 > 0.0f ? 1 : -1);
                                if (callSite == null) break block70;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                            }
                            if (f11 <= 0) break block69;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                        }
                        f11 = (float)i;
                    }
                    try {
                        try {
                            if (f11 == false || RenderShapeBatch.M.q() != null) break block69;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                        }
                        if (O) break block69;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                    }
                    f13 = Math.min(c, (float)mouseX);
                    f10 = Math.min(L, (float)mouseY);
                    f12 = Math.abs(c - (float)mouseX);
                    float f23 = Math.abs(L - (float)mouseY);
                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                    Color color = Color.WHITE;
                    long cfr_ignored_5 = 0x2280467E29AC49CBL ^ l15;
                    Intrinsics.checkNotNullExpressionValue(color, "WHITE");
                    RenderUtil.E.s(matrix3x2fStack, f13, f10, l16, f12, f23, color);
                }
                Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                long cfr_ignored_6 = 0x726DD6D9864EB37BL ^ l15;
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                ReflectionUtil02.M(matrix3x2fStack, V - 4.0f, E - 14.0f, 116.0f, (float)R.size() * 15.0f + 15.0f, 7.0f, n12, WatermarkWidget.0f, 0.0f, (char)n11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n10, 0.0f, (int)WidgetEditorScreen.b("n", (int)11684, (long)(0x6FA8C60504247740L ^ l15)), null);
            }
            Color color = new Color((int)WidgetEditorScreen.b("n", (int)27493, (long)(0xD9D657982163180L ^ l15)), true);
            Color color2 = Color.white;
            long cfr_ignored_7 = 0x7002D94ADBD66B96L ^ l15;
            Intrinsics.checkNotNullExpressionValue(color2, "white");
            float f24 = H.a();
            Color color3 = RenderUtil.E.e(l12, color2, 0.5f);
            Color color4 = color;
            Color color5 = RenderUtil.E.c(l13, color4, color3, f24);
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            long cfr_ignored_8 = 0x5D4AF29B08F4BE8FL ^ l15;
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
            ReflectionUtil21.f(V + 4.0f, E - 8.0f, 100.0f, 3.0f, 1.5f, color5, color5, color5, color5, matrix3x2fStack, l14, 0.0f, null, (int)WidgetEditorScreen.b("n", (int)11669, (long)(0x34EE91A3F6997773L ^ l15)), null);
            f10 = 0.0f;
            Iterable iterable = R;
            boolean bl3 = false;
            for (Object t10 : iterable) {
                GuiUtil24 ud2 = (GuiUtil24)t10;
                boolean bl4 = false;
                ud2.w(context, l10, mouseX, mouseY, V, E + f10);
                f10 += 15.0f;
                try {
                    if (callSite == null) break block71;
                    if (callSite != null) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6142514505690732847L, (long)l15);
                }
                ReflectionInterop.a("A", (Object)new int[5], (long)6167853997949294115L, (long)l15);
                break;
            }
            GuiInputDispatcher.e.d(l11, context, mouseX, mouseY);
        }
    }

    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        boolean bl2;
        long l10;
        long l11 = l10 = a ^ 0x7DEB2D1DE4DAL;
        long l12 = l11 ^ 0x27C4766512CEL;
        long l13 = l11 ^ 0x5BC933AC7AAFL;
        long cfr_ignored_0 = 0x205D0AF1DE181A8CL ^ l10;
        Intrinsics.checkNotNullParameter(click, "click");
        double d10 = click.x();
        double d11 = click.y();
        int n10 = click.button();
        GuiInputDispatcher.e.u(d10, d11, n10, l12);
        i = true;
        c = (float)d10;
        L = (float)d11;
        O = h;
        T = (float)d10 - V;
        CallSite callSite = ReflectionInterop.a("A", (long)-5869222618821830927L, (long)l10);
        G = (float)d11 - E;
        Iterable iterable = R;
        boolean bl3 = false;
        for (Object t10 : iterable) {
            GuiUtil24 ud2 = (GuiUtil24)t10;
            boolean bl4 = false;
            try {
                ud2.L(d10, d11, l13);
                if (callSite != null && callSite != null) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5893887175563828699L, (long)l10);
            }
        }
        try {
            bl2 = super.mouseClicked(click, doubled);
            if (ReflectionInterop.a("A", (long)-5878955331161052413L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-5863368027722929548L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5893887175563828699L, (long)l10);
        }
        return bl2;
    }

    public boolean mouseReleased(@NotNull Click click) {
        long l10 = a ^ 0x20A4C24F3218L;
        long l11 = l10 ^ 0x6C2ED443A92EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        long cfr_ignored_0 = 0x2A556D8F84E752C3L ^ l10;
        Intrinsics.checkNotNullParameter(click, "click");
        double d10 = click.x();
        double d11 = click.y();
        int n13 = click.button();
        i = false;
        O = false;
        GuiInputDispatcher.e.S(n10, n11, d10, n12, d11, n13);
        return super.mouseReleased(click);
    }

    public boolean charTyped(@NotNull CharInput input) {
        char c10;
        long l10;
        block5: {
            block4: {
                long l11 = a ^ 0x152E33BCF87AL;
                l10 = l11 ^ 0x59F2A7305525L;
                CallSite callSite = ReflectionInterop.a("A", (long)-5608039425313420719L, (long)l11);
                Intrinsics.checkNotNullParameter(input, (String)((Object)WidgetEditorScreen.a("p", (int)4543, (long)(0x2BCB134BF70B81B6L ^ l11))));
                CallSite callSite2 = callSite;
                try {
                    Character c11;
                    try {
                        if (callSite2 == null) break block4;
                        String string = input.asString();
                        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)WidgetEditorScreen.a("p", (int)32618, (long)(0x37DAB8C00C9CEF64L ^ l11))));
                        char[] cArray = string.toCharArray();
                        long cfr_ignored_0 = 0x21B33301E77AB3E3L ^ l11;
                        Intrinsics.checkNotNullExpressionValue(cArray, "toCharArray(...)");
                        c11 = ArraysKt.firstOrNull(cArray);
                        if (c11 == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5578592067113140603L, (long)l11);
                    }
                    c10 = c11.charValue();
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5578592067113140603L, (long)l11);
                }
            }
            return super.charTyped(input);
        }
        char c12 = c10;
        GuiInputDispatcher.e.o(l10, c12);
        return super.charTyped(input);
    }

    public boolean shouldPause() {
        return false;
    }

    protected void applyBlur(@NotNull DrawContext context) {
        long l10 = a ^ 0x5035A049F7BL;
        long cfr_ignored_0 = 0x1E461DA3BAA26E62L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void renderBackground(@NotNull DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        long l10 = a ^ 0xC210353043L;
        long cfr_ignored_0 = 0x1AE40B9003B1B969L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block25: {
            block24: {
                block23: {
                    block22: {
                        block21: {
                            WidgetEditorScreen.a = KeyCombiner.a(7665991957878898251L, 732972765448336364L, MethodHandles.lookup().lookupClass()).a(230257486485506L);
                            EnumHolder135 = var27 = WidgetEditorScreen.a ^ 57804001859301L;
                            var29Fixall = EnumHolder135 ^ 76727926073903L;
                            Proxy = EnumHolder135 ^ 36385020064039L;
                            var31_2 = (int)(Proxy >>> 48);
                            var32_3 = (int)(Proxy << 16 >>> 48);
                            var33_4 = (int)(Proxy << 32 >>> 32);
                            var34_5 = EnumHolder135 ^ 65117341388233L;
                            WidgetEditorScreen.e = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (int)0, (long)2119972698733604260L, (long)var27);
                            var18_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var27 >>> 56);
                            for (var19_7 = 1; var19_7 < 8; ++var19_7) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var19_7] = (byte)(var27 << var19_7 * 8 >>> 56);
                            }
                            var18_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var25_8 = new String[13];
                            var23_9 = 0;
                            var22_10 = "\u00d7z&\u00af\u0097q\u00b9\u00b4\u00d4<f\u00ce\u00e9\u001a\u009e\u00db\u00c7\u0080%\u00a9\u0088\u00d8\u00b8\u0094\u00ac\u00c0\u00dd\u0007\u001b\u00ce\u00f1\u00a8\u0010\u00dc\u00cfl\u0084\u00e1\u00e0\u00f5*S\u00a4\u00a0\u0007>}\u00cf\u0002\u0010\u0007E\nL\u00bb\u0001\u000b';\u00fd5\u00a7_\u0012f\u00f1\u0010s\u001e\u00b1a\u001c\u007fEIa\u00b2\u001c\u00ab\u00f2\u00b1\u0084X(0\u009fO\u0088\u0013Lc\u00df\u00a7\u000f/\u0082\u0017(\\\u00ca\u00e1\u0088\u00f9\u00b0|x1\u00bc\u00f8\u00f7\u008f:F\u0017\u001c\u008cC\fF\u0080\u0092\u00de\u00bak(\b\u00b2Qu\u0002\u00d2\u00eb\u001b\u0082\u00fc0\u0098\u00beX\u00e3\u0016\u008d\u00f5\u00b6\u009a\u00a9\u00b8\r\u00fc)@f\u0005\u00d5\u00acKP\u0014\u00d1Kz\u0090Z\u00c3\u0099 \u00e9\u00d8\u00a5\u00ads\u00e5\u00c0\u00fb\u0080$_oA\u00e73b\u0085\u0088\u00e4O\u00c1\u00b6U\u000fpy\u00f3\u0091g ;\u00e8\u0010\u00b6(1\u009d\u00ab\u00a4V\b$i1\u00ce9\u0089\u0086\u00bd\u0010\u008d7\u00ee\u0018\u0005)\u0086\u0012\\_@\u008c\u008ca<\u0001\u0010O\u00bb\u00c1 \\\u00e1\u00dd\u00ef(;-LZ{W\u00e8\u0010\u00df\u00e3\u00a3H\u0017\u0006\u00cd\u0089H\u00ca(\u009e\u00b0\u00f9\u00af\u0083";
                            var24_11 = "\u00d7z&\u00af\u0097q\u00b9\u00b4\u00d4<f\u00ce\u00e9\u001a\u009e\u00db\u00c7\u0080%\u00a9\u0088\u00d8\u00b8\u0094\u00ac\u00c0\u00dd\u0007\u001b\u00ce\u00f1\u00a8\u0010\u00dc\u00cfl\u0084\u00e1\u00e0\u00f5*S\u00a4\u00a0\u0007>}\u00cf\u0002\u0010\u0007E\nL\u00bb\u0001\u000b';\u00fd5\u00a7_\u0012f\u00f1\u0010s\u001e\u00b1a\u001c\u007fEIa\u00b2\u001c\u00ab\u00f2\u00b1\u0084X(0\u009fO\u0088\u0013Lc\u00df\u00a7\u000f/\u0082\u0017(\\\u00ca\u00e1\u0088\u00f9\u00b0|x1\u00bc\u00f8\u00f7\u008f:F\u0017\u001c\u008cC\fF\u0080\u0092\u00de\u00bak(\b\u00b2Qu\u0002\u00d2\u00eb\u001b\u0082\u00fc0\u0098\u00beX\u00e3\u0016\u008d\u00f5\u00b6\u009a\u00a9\u00b8\r\u00fc)@f\u0005\u00d5\u00acKP\u0014\u00d1Kz\u0090Z\u00c3\u0099 \u00e9\u00d8\u00a5\u00ads\u00e5\u00c0\u00fb\u0080$_oA\u00e73b\u0085\u0088\u00e4O\u00c1\u00b6U\u000fpy\u00f3\u0091g ;\u00e8\u0010\u00b6(1\u009d\u00ab\u00a4V\b$i1\u00ce9\u0089\u0086\u00bd\u0010\u008d7\u00ee\u0018\u0005)\u0086\u0012\\_@\u008c\u008ca<\u0001\u0010O\u00bb\u00c1 \\\u00e1\u00dd\u00ef(;-LZ{W\u00e8\u0010\u00df\u00e3\u00a3H\u0017\u0006\u00cd\u0089H\u00ca(\u009e\u00b0\u00f9\u00af\u0083".length();
                            var21_12 = 32;
                            var20_13 = -1;
lbl29:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var20_13;
                                EnumHolder137 = var22_10.substring(EnumHolder136, EnumHolder136 + var21_12);
                                ReflectionUtil157 = -1;
                                break block21;
                                break;
                            }
lbl34:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = WidgetEditorScreen.a(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                var22_10 = "Sw\u00bcu5\u000b\u00e3NE\u00d9\u008f\u00c5\u007fs\u00d3\u0000(\u00f5%\u00d5\u00b0|\u00dd\"\u000bW=\u00c8\u00b9\u00a2\u0005P\u00ae\u00fa8\u00d0\u0002pF7\u00fc\t\u00dd\u00a0\u00b2\u00fc\u00acm\u0086kw\u0005\u0000\u00fb\u00aa\u00aa>";
                                var24_11 = "Sw\u00bcu5\u000b\u00e3NE\u00d9\u008f\u00c5\u007fs\u00d3\u0000(\u00f5%\u00d5\u00b0|\u00dd\"\u000bW=\u00c8\u00b9\u00a2\u0005P\u00ae\u00fa8\u00d0\u0002pF7\u00fc\t\u00dd\u00a0\u00b2\u00fc\u00acm\u0086kw\u0005\u0000\u00fb\u00aa\u00aa>".length();
                                var21_12 = 16;
                                var20_13 = -1;
lbl43:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var20_13;
                                    EnumHolder137 = var22_10.substring(RenderUtil08, RenderUtil08 + var21_12);
                                    ReflectionUtil157 = 0;
                                    break block21;
                                    break;
                                }
                                break;
                            }
lbl48:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = WidgetEditorScreen.a(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                break block22;
                                break;
                            }
                        }
                        var26_14 = var18_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                        switch (ReflectionUtil157) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl60:
                            // 1 sources

                            ** continue;
                        }
                    }
                    WidgetEditorScreen.b = var25_8;
                    WidgetEditorScreen.d = new String[13];
                    WidgetEditorScreen.j = new HashMap<K, V>(13);
                    var7_15 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var27 >>> 56);
                    for (var8_16 = 1; var8_16 < 8; ++var8_16) {
                        v11 = v11;
                        v11[var8_16] = (byte)(var27 << var8_16 * 8 >>> 56);
                    }
                    var7_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var13_17 = new long[4];
                    var10_18 = 0;
                    var11_19 = "nO\u009c\u000f\u00e5\u00df\u0017\u00ea\u00d48\u00c9\u00cf\u00bf\u00b8\u0006\t";
                    var12_20 = "nO\u009c\u000f\u00e5\u00df\u0017\u00ea\u00d48\u00c9\u00cf\u00bf\u00b8\u0006\t".length();
                    var9_21 = 0;
                    while (true) {
                        var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                        v12 = var13_17;
                        v13 = var10_18++;
                        v14 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                        v15 = -1;
                        break block23;
                        break;
                    }
lbl87:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_21 < var12_20) ** continue;
                        var11_19 = "F%]\u00fb\u00c7-\u0018\u008c\u00cec_\u0014j\u00c0\u009b)";
                        var12_20 = "F%]\u00fb\u00c7-\u0018\u008c\u00cec_\u0014j\u00c0\u009b)".length();
                        var9_21 = 0;
                        while (true) {
                            var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                            v12 = var13_17;
                            v13 = var10_18++;
                            v14 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                            v15 = 0;
                            break block23;
                            break;
                        }
                        break;
                    }
lbl100:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_21 < var12_20) ** continue;
                        break block24;
                        break;
                    }
                }
                var15_23 = v14;
                var17_24 = var7_15.doFinal(new byte[]{(byte)(var15_23 >>> 56), (byte)(var15_23 >>> 48), (byte)(var15_23 >>> 40), (byte)(var15_23 >>> 32), (byte)(var15_23 >>> 24), (byte)(var15_23 >>> 16), (byte)(var15_23 >>> 8), (byte)var15_23});
                v16 = ((long)var17_24[0] & 255L) << 56 | ((long)var17_24[1] & 255L) << 48 | ((long)var17_24[WatermarkWidget] & 255L) << 40 | ((long)var17_24[3] & 255L) << 32 | ((long)var17_24[4] & 255L) << 24 | ((long)var17_24[5] & 255L) << 16 | ((long)var17_24[6] & 255L) << 8 | (long)var17_24[7] & 255L;
                switch (v15) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl113:
                    // 1 sources

                    ** continue;
                }
            }
            WidgetEditorScreen.f = var13_17;
            WidgetEditorScreen.g = new Integer[4];
            var2_25 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var27 >>> 56);
            for (var3_26 = 1; var3_26 < 8; ++var3_26) {
                v19 = v19;
                v19[var3_26] = (byte)(var27 << var3_26 * 8 >>> 56);
            }
            break block25;
lbl127:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_25.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var4_28 = 3184765492037656625L;
        var6_29 = var2_25.doFinal(new byte[]{(byte)(var4_28 >>> 56), (byte)(var4_28 >>> 48), (byte)(var4_28 >>> 40), (byte)(var4_28 >>> 32), (byte)(var4_28 >>> 24), (byte)(var4_28 >>> 16), (byte)(var4_28 >>> 8), (byte)var4_28});
        ** while (true)
        var0_27 = ((long)var6_29[0] & 255L) << 56 | ((long)var6_29[1] & 255L) << 48 | ((long)var6_29[WatermarkWidget] & 255L) << 40 | ((long)var6_29[3] & 255L) << 32 | ((long)var6_29[4] & 255L) << 24 | ((long)var6_29[5] & 255L) << 16 | ((long)var6_29[6] & 255L) << 8 | (long)var6_29[7] & 255L;
        WidgetEditorScreen.Q = new WidgetEditorScreen(var29Fixall);
        WidgetEditorScreen.H = new ClickGuiState(Easing.OUT_QUINT, var0_27, (short)var31_2, (short)var32_3, var33_4);
        WidgetEditorScreen.V = -1.0f;
        WidgetEditorScreen.E = -1.0f;
        WidgetEditorScreen.c = -1.0f;
        WidgetEditorScreen.L = -1.0f;
        WidgetEditorScreen.R = new ArrayList<E>();
        var36_30 = RenderShapeBatch.M.R();
        var37_31 = false;
        for (T var39_33 : var36_30) {
            var40_34 = (WidgetBase)var39_33;
            var41_35 = false;
            WidgetEditorScreen.R.add(new GuiUtil24(var34_5, var40_34));
        }
    }

    public static void H(int n10) {
        z = n10;
    }

    public static int t() {
        return z;
    }

    public static int K() {
        int n10 = WidgetEditorScreen.t();
        try {
            if (n10 == 0) {
                return 119;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw WidgetEditorScreen.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x231C;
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
                throw new RuntimeException("su/catlean/WidgetEditorScreen", exception);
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
            WidgetEditorScreen.d[n11] = WidgetEditorScreen.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WidgetEditorScreen.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WidgetEditorScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xE52;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/WidgetEditorScreen", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WidgetEditorScreen.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WidgetEditorScreen.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WidgetEditorScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WidgetEditorScreen.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WidgetEditorScreen.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

