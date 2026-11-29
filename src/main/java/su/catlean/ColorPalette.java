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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.FileUtil;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil82;
import su.catlean.KeyCombiner;
import su.catlean.ThemeConfig;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;

public final class ColorPalette {
    @NotNull
    public static final ColorPalette I;
    @NotNull
    private static ThemeConfig J;
    @NotNull
    private static final ClickGuiState m;
    @NotNull
    private static Color Z;
    @NotNull
    private static Color D;
    @NotNull
    private static Color F;
    @NotNull
    private static Color t;
    @NotNull
    private static Color G;
    @NotNull
    private static Color x;
    @NotNull
    private static Color l;
    @NotNull
    private static Color O;
    @NotNull
    private static Color h;
    @NotNull
    private static Color Q;
    @NotNull
    private static Color N;
    @NotNull
    private static Color c;
    @NotNull
    private static Color M;
    private static String[] L;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private ColorPalette() {
    }

    @NotNull
    public final Color i() {
        return Z;
    }

    public final void o(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96A201ED21FC95L ^ a10))));
        Z = color;
    }

    @NotNull
    public final Color O() {
        return D;
    }

    public final void T(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96EF645E2F9654L ^ a10))));
        D = color;
    }

    @NotNull
    public final Color T() {
        return F;
    }

    public final void r(short a10, @NotNull Color color, int a11, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)2368, (long)(0xFA17FAD104E1927L ^ l10))));
        F = color;
    }

    @NotNull
    public final Color F() {
        return t;
    }

    public final void f(@NotNull Color color, int a10, byte a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96A11D10F81FB2L ^ l10))));
        t = color;
    }

    @NotNull
    public final Color r() {
        return G;
    }

    public final void Q(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96EF9669B0F7D7L ^ a10))));
        G = color;
    }

    @NotNull
    public final Color E() {
        return x;
    }

    public final void J(@NotNull Color color, short a10, int a11, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE968B3F70DCD68DL ^ l10))));
        x = color;
    }

    @NotNull
    public final Color M() {
        return l;
    }

    public final void W(short a10, int a11, short a12, @NotNull Color color) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96B63D53A89C50L ^ l10))));
        l = color;
    }

    @NotNull
    public final Color N() {
        return O;
    }

    public final void g(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96A248898E0230L ^ a10))));
        O = color;
    }

    @NotNull
    public final Color h() {
        return h;
    }

    public final void O(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96BFC37570AF8EL ^ a10))));
        h = color;
    }

    @NotNull
    public final Color a() {
        return Q;
    }

    public final void R(@NotNull Color color, int a10, long a11) {
        long l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96AE356F712BFDL ^ l10))));
        Q = color;
    }

    @NotNull
    public final Color U() {
        return N;
    }

    public final void B(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96C2EB7002EBB3L ^ a10))));
        N = color;
    }

    @NotNull
    public final Color V() {
        return c;
    }

    public final void u(short a10, short a11, int a12, @NotNull Color color) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96818EE676205DL ^ l10))));
        c = color;
    }

    @NotNull
    public final Color p() {
        return M;
    }

    public final void i(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ColorPalette.a("j", (int)22827, (long)(0xE96FE27CF9EE996L ^ a10))));
        M = color;
    }

    public final void d(@NotNull ThemeConfig newTheme, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x626704934A4L;
        long l12 = l10 ^ 0x1904BF599C0L;
        long l13 = l10 ^ 0x6397C118CEECL;
        long l14 = l10 ^ 0x627EF1C3B58DL;
        Intrinsics.checkNotNullParameter(newTheme, (String)((Object)ColorPalette.a("j", (int)13384, (long)(0x787E0D3FF98A4EBEL ^ a10))));
        J = FileUtil.S.v().E(l14);
        FileUtil.S.v().v(l11, newTheme);
        FileUtil.S.O().A(l12).n(newTheme.F(), l13);
        m.T(0.0f);
    }

    public final void x(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x679C6B2FB6EFL;
        long l13 = l11 ^ 0x2A6C454A5C56L;
        long l14 = l11 ^ 0x2B35A7E59F21L;
        CallSite callSite = ReflectionInterop.a("A", (long)3488884764828362076L, (long)l10);
        m.j(1.0f, l12);
        ThemeConfig mm2 = FileUtil.S.v().E(l14);
        float f10 = m.a();
        D = RenderUtil.E.c(l13, J.a(), mm2.a(), f10);
        F = RenderUtil.E.c(l13, J.h(), mm2.h(), f10);
        t = RenderUtil.E.c(l13, J.b(), mm2.b(), f10);
        CallSite callSite2 = callSite;
        try {
            G = RenderUtil.E.c(l13, J.x(), mm2.x(), f10);
            x = RenderUtil.E.c(l13, J.J(), mm2.J(), f10);
            l = RenderUtil.E.c(l13, J.G(), mm2.G(), f10);
            O = RenderUtil.E.c(l13, J.c(), mm2.c(), f10);
            h = RenderUtil.E.c(l13, J.v(), mm2.v(), f10);
            Q = RenderUtil.E.c(l13, J.Z(), mm2.Z(), f10);
            N = RenderUtil.E.c(l13, J.R(), mm2.R(), f10);
            c = RenderUtil.E.c(l13, J.H(), mm2.H(), f10);
            M = RenderUtil.E.c(l13, J.g(), mm2.g(), f10);
            if (ReflectionInterop.a("A", (long)3516731215078110631L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)3529805600101900491L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @NotNull
    public final Color Z(long a10, int offset) {
        int n10;
        int n11;
        long l10;
        block6: {
            block5: {
                Object object;
                Object object2;
                block4: {
                    l10 = (a10 = a ^ a10) ^ 0x7B98B7DD9122L;
                    n11 = (int)(((double)Mc.Z() / 14.0 + (double)offset) % (double)ColorPalette.b("n", (int)20029, (long)(0x311BA68C43AC2BC5L ^ a10)));
                    CallSite callSite = ReflectionInterop.a("A", (long)-207354966769522648L, (long)a10);
                    try {
                        try {
                            object2 = n11;
                            object = ColorPalette.b("n", (int)17915, (long)(0x3D77AD55F844A000L ^ a10));
                            if (callSite != null) break block4;
                            if (object2 < object) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object2 = ColorPalette.b("n", (int)5994, (long)(0x1A82845C5D637297L ^ a10));
                        object = n11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = object2 - object;
                break block6;
            }
            n10 = n11;
        }
        n11 = n10;
        return RenderUtil.E.c(l10, D, F, (float)n11 / 360.0f);
    }

    @NotNull
    public final Map F(int a10, @NotNull ThemeConfig theme, char a11, char a12) {
        Map map;
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(theme, (String)((Object)ColorPalette.a("j", (int)25048, (long)(0x3B5C9F178CBB5A65L ^ l10))));
        ThemeConfig mm2 = theme;
        boolean bl2 = false;
        Pair[] pairArray = new Pair[ColorPalette.b("n", (int)3680, (long)(0x404791A044F24D0AL ^ l10))];
        pairArray[0] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)25694, (long)(0x3EA82F5369705FEEL ^ l10)), mm2.a());
        pairArray[1] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)11775, (long)(0x5C75954FE0AD9649L ^ l10)), mm2.h());
        pairArray[WatermarkWidget] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)14701, (long)(0x5726602686B582D2L ^ l10)), mm2.b());
        pairArray[3] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)21366, (long)(0x31EC6B0A5D8DE8C7L ^ l10)), mm2.x());
        pairArray[4] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)20471, (long)(0x51FCC5088C91744FL ^ l10)), mm2.J());
        pairArray[5] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)25504, (long)(0x4D5DB2C0F754D819L ^ l10)), mm2.G());
        pairArray[ColorPalette.b("n", (int)14756, (long)(0x5D039963C4DFAC3L ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)4785, (long)(0x4D614C5BA11A906L ^ l10)), mm2.c());
        CallSite callSite = ReflectionInterop.a("A", (long)6593869033008893621L, (long)l10);
        try {
            pairArray[ColorPalette.b("n", (int)24825, (long)(0x29008E39E49B239AL ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)11099, (long)(0xFA47022497D90EEL ^ l10)), mm2.v());
            pairArray[ColorPalette.b("n", (int)13459, (long)(0x6D1545F7C1E577F2L ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)4504, (long)(0x4325A802DA1CAA39L ^ l10)), mm2.Z());
            pairArray[ColorPalette.b("n", (int)17320, (long)(0x746CE4BB9D9800CAL ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)23040, (long)(0x557C557B913161BBL ^ l10)), mm2.R());
            pairArray[ColorPalette.b("n", (int)18769, (long)(0x4000ED3F2F78A3AL ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)26953, (long)(0x52A545A4EF24D2FDL ^ l10)), mm2.H());
            pairArray[ColorPalette.b("n", (int)4013, (long)(0x60879CEA84034CC9L ^ l10))] = TuplesKt.AutoArmor(ColorPalette.a("j", (int)604, (long)(0x34AB37A1CEB839E2L ^ l10)), mm2.g());
            map = MapsKt.mapOf(pairArray);
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)6620187896609151076L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return map;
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
                            ColorPalette.a = KeyCombiner.a(3224107359917683971L, 3514305136328709690L, MethodHandles.lookup().lookupClass()).a(228521796207166L);
                            EnumHolder135 = var27 = ColorPalette.a ^ 23717907920909L;
                            Proxy = EnumHolder135 ^ 49433566103191L;
                            var29Fixall = (int)(Proxy >>> 48);
                            var30_2 = (int)(Proxy << 16 >>> 48);
                            var31_3 = (int)(Proxy << 32 >>> 32);
                            var32_4 = EnumHolder135 ^ 103905133544458L;
                            ColorPalette.e = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)-1460413146221542009L, (long)var27);
                            var18_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var27 >>> 56);
                            for (var19_6 = 1; var19_6 < 8; ++var19_6) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var19_6] = (byte)(var27 << var19_6 * 8 >>> 56);
                            }
                            var18_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var25_7 = new String[17];
                            var23_8 = 0;
                            var22_9 = "[\u00e3PL\u00cd\u00e4\u00b8\u00f1v_w\u00e8O\u000eT\u00b9\u009aVp\u00cbLE0\u00ce\u0010\u00c7\bb\u00d7\u00c4\u00a7\u0010\u0084\u0084\u00b9\u00e8u;\u00a9QW \u00d7\u00e4\u00a7SA\u00ba\u00ebB\u00f6\u008b\u001eD\u00feGF\u00d5\u0098\u00d6\u009b\u00ae\u00ee@\u00ff/\u00fe\u0082\u0013\u000f\u00c0\u001e#\b\u0010=\u00dd\u00a8\u00e3\u001eo\u00f0GrK\u00fa\u00b4\u0098h\u00e8\u00ac\u0010\u0014\u00c1\u00d6\u00cfmH\u00bb\u0083\u0087\u00aa\u0092\u00ad\u0085\u000f\u00f4M\u0018\u00ef\u0007U\u00d1\u00e6\u00c9\u00dc\u00dd\u00f1\u008a?\u00c8`F\u00d3\u00b4\u00c8w*\u0086\u00a6\u00ba^\u00b9\u0018\u00c3~!\u0087\u00bb\u00c8\u00166b\u0014#7\u00d3\u00c4z|T\u0099(\u001c0\u000f\u009f\u00de \u00fa\u00ac\u0016)w\u00907\u00ab\u00fa\u00c1\u009b\n\u001f\u0005Bbi\u00af\u00c5\u00efd\u0082\u001de=\u00af\u00a5\u00a8%\u00f3\u00ed\u0093\u0010/AI\u001b\u00ea\u00e5L\u0081_\u0092\u0016\u00ec\u00e1XJ8\u0010\\\u008eW\u00de6w\u00cd\u00b8\u00c8aA)\u00be\u00b1\u001a\u00ac\u0010\u00ebK\u00b2>\u00a3R\u00a8\u0092\u0006\u00dd\u0004\u00c7\u00d7\u00b6\u0098\u00d9\u0010\u00d3\u00ef\u00e7\u00b4\u000e\u00d2\u0001\u0096\u00d2)\u00e5H9\u00c9|\u001b\u0010\u00bc\u0086\u00e2\u00d67\u008d\u00c6\u00a8\u00ad\u009b\u00ca,\u00fbE\t\u009e\u00103\u00ab \u00a5\u00b2\u00aa\u008c\u00e8}\u00c07\u0015\u00ecZ\u00ca\u00e2\u0010z7Y\u00eacy\u00f03X\u0015\u00a5\u00e4\u00ee\u00b9\u00f2\u009f";
                            var24_10 = "[\u00e3PL\u00cd\u00e4\u00b8\u00f1v_w\u00e8O\u000eT\u00b9\u009aVp\u00cbLE0\u00ce\u0010\u00c7\bb\u00d7\u00c4\u00a7\u0010\u0084\u0084\u00b9\u00e8u;\u00a9QW \u00d7\u00e4\u00a7SA\u00ba\u00ebB\u00f6\u008b\u001eD\u00feGF\u00d5\u0098\u00d6\u009b\u00ae\u00ee@\u00ff/\u00fe\u0082\u0013\u000f\u00c0\u001e#\b\u0010=\u00dd\u00a8\u00e3\u001eo\u00f0GrK\u00fa\u00b4\u0098h\u00e8\u00ac\u0010\u0014\u00c1\u00d6\u00cfmH\u00bb\u0083\u0087\u00aa\u0092\u00ad\u0085\u000f\u00f4M\u0018\u00ef\u0007U\u00d1\u00e6\u00c9\u00dc\u00dd\u00f1\u008a?\u00c8`F\u00d3\u00b4\u00c8w*\u0086\u00a6\u00ba^\u00b9\u0018\u00c3~!\u0087\u00bb\u00c8\u00166b\u0014#7\u00d3\u00c4z|T\u0099(\u001c0\u000f\u009f\u00de \u00fa\u00ac\u0016)w\u00907\u00ab\u00fa\u00c1\u009b\n\u001f\u0005Bbi\u00af\u00c5\u00efd\u0082\u001de=\u00af\u00a5\u00a8%\u00f3\u00ed\u0093\u0010/AI\u001b\u00ea\u00e5L\u0081_\u0092\u0016\u00ec\u00e1XJ8\u0010\\\u008eW\u00de6w\u00cd\u00b8\u00c8aA)\u00be\u00b1\u001a\u00ac\u0010\u00ebK\u00b2>\u00a3R\u00a8\u0092\u0006\u00dd\u0004\u00c7\u00d7\u00b6\u0098\u00d9\u0010\u00d3\u00ef\u00e7\u00b4\u000e\u00d2\u0001\u0096\u00d2)\u00e5H9\u00c9|\u001b\u0010\u00bc\u0086\u00e2\u00d67\u008d\u00c6\u00a8\u00ad\u009b\u00ca,\u00fbE\t\u009e\u00103\u00ab \u00a5\u00b2\u00aa\u008c\u00e8}\u00c07\u0015\u00ecZ\u00ca\u00e2\u0010z7Y\u00eacy\u00f03X\u0015\u00a5\u00e4\u00ee\u00b9\u00f2\u009f".length();
                            var21_11 = 24;
                            var20_12 = -1;
lbl28:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var20_12;
                                EnumHolder137 = var22_9.substring(EnumHolder136, EnumHolder136 + var21_11);
                                ReflectionUtil157 = -1;
                                break block20;
                                break;
                            }
lbl33:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = ColorPalette.a(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                var22_9 = "\u00c6\u00f4\u007f]\u008a\u00d5\u00c29I\u00e5\u00c4\u00a0\u0007hD~\u00e1\u00e5LQ\u0085\u00af\u0085\u00da\u000eO;'\u00b8\u00cd\u0002 \u00cd\u0085@\u00d7\u00165\u008f\u00a3 \u0014\u00ca\u00ac\u00f9\u00f0]\u00c5\u0012\"\u009b\u0095\u001c0\u00a2\u00ed;\u008b&\u0090|\u001e\u0097\b\u009f\u008e\u00aa\u00b39'i\u008bJ";
                                var24_10 = "\u00c6\u00f4\u007f]\u008a\u00d5\u00c29I\u00e5\u00c4\u00a0\u0007hD~\u00e1\u00e5LQ\u0085\u00af\u0085\u00da\u000eO;'\u00b8\u00cd\u0002 \u00cd\u0085@\u00d7\u00165\u008f\u00a3 \u0014\u00ca\u00ac\u00f9\u00f0]\u00c5\u0012\"\u009b\u0095\u001c0\u00a2\u00ed;\u008b&\u0090|\u001e\u0097\b\u009f\u008e\u00aa\u00b39'i\u008bJ".length();
                                var21_11 = 40;
                                var20_12 = -1;
lbl42:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var20_12;
                                    EnumHolder137 = var22_9.substring(RenderUtil08, RenderUtil08 + var21_11);
                                    ReflectionUtil157 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl47:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = ColorPalette.a(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_13 = var18_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                        switch (ReflectionUtil157) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl59:
                            // 1 sources

                            ** continue;
                        }
                    }
                    ColorPalette.b = var25_7;
                    ColorPalette.d = new String[17];
                    ColorPalette.i = new HashMap<K, V>(13);
                    var7_14 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var27 >>> 56);
                    for (var8_15 = 1; var8_15 < 8; ++var8_15) {
                        v11 = v11;
                        v11[var8_15] = (byte)(var27 << var8_15 * 8 >>> 56);
                    }
                    var7_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var13_16 = new long[10];
                    var10_17 = 0;
                    var11_18 = "\u00ba\u00c1\u00eal~\u00e54\u00b2\u00af\u00ed\u00c3u\u00c1ekz$1ci\u0006}\u00ff!<\u00b8#w\u00f8\u00a6\u001f\u001cl\u00de \u001d\u001a\u00f1\u001b\\\u00b2\u00a3\u0082m\u0085\u00f9;\u00bb\u00e8\u00f0>\u00bd\u00abS\u00c7+6L\u00c3r\u0005\u00d4\u00f1\u0084";
                    var12_19 = "\u00ba\u00c1\u00eal~\u00e54\u00b2\u00af\u00ed\u00c3u\u00c1ekz$1ci\u0006}\u00ff!<\u00b8#w\u00f8\u00a6\u001f\u001cl\u00de \u001d\u001a\u00f1\u001b\\\u00b2\u00a3\u0082m\u0085\u00f9;\u00bb\u00e8\u00f0>\u00bd\u00abS\u00c7+6L\u00c3r\u0005\u00d4\u00f1\u0084".length();
                    var9_20 = 0;
                    while (true) {
                        var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                        v12 = var13_16;
                        v13 = var10_17++;
                        v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                        v15 = -1;
                        break block22;
                        break;
                    }
lbl86:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        var11_18 = "\u008c=e\u00ee^O\u00c4\u00f0\u00aa$C&\u0091\u00d5\u0089\u0087";
                        var12_19 = "\u008c=e\u00ee^O\u00c4\u00f0\u00aa$C&\u0091\u00d5\u0089\u0087".length();
                        var9_20 = 0;
                        while (true) {
                            var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                            v12 = var13_16;
                            v13 = var10_17++;
                            v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                            v15 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl99:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_22 = v14;
                var17_23 = var7_14.doFinal(new byte[]{(byte)(var15_22 >>> 56), (byte)(var15_22 >>> 48), (byte)(var15_22 >>> 40), (byte)(var15_22 >>> 32), (byte)(var15_22 >>> 24), (byte)(var15_22 >>> 16), (byte)(var15_22 >>> 8), (byte)var15_22});
                v16 = ((long)var17_23[0] & 255L) << 56 | ((long)var17_23[1] & 255L) << 48 | ((long)var17_23[WatermarkWidget] & 255L) << 40 | ((long)var17_23[3] & 255L) << 32 | ((long)var17_23[4] & 255L) << 24 | ((long)var17_23[5] & 255L) << 16 | ((long)var17_23[6] & 255L) << 8 | (long)var17_23[7] & 255L;
                switch (v15) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl112:
                    // 1 sources

                    ** continue;
                }
            }
            ColorPalette.f = var13_16;
            ColorPalette.g = new Integer[10];
            var2_24 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var27 >>> 56);
            for (var3_25 = 1; var3_25 < 8; ++var3_25) {
                v19 = v19;
                v19[var3_25] = (byte)(var27 << var3_25 * 8 >>> 56);
            }
            break block24;
lbl126:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_24.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var4_27 = 6506285909888197742L;
        var6_28 = var2_24.doFinal(new byte[]{(byte)(var4_27 >>> 56), (byte)(var4_27 >>> 48), (byte)(var4_27 >>> 40), (byte)(var4_27 >>> 32), (byte)(var4_27 >>> 24), (byte)(var4_27 >>> 16), (byte)(var4_27 >>> 8), (byte)var4_27});
        ** while (true)
        var0_26 = ((long)var6_28[0] & 255L) << 56 | ((long)var6_28[1] & 255L) << 48 | ((long)var6_28[WatermarkWidget] & 255L) << 40 | ((long)var6_28[3] & 255L) << 32 | ((long)var6_28[4] & 255L) << 24 | ((long)var6_28[5] & 255L) << 16 | ((long)var6_28[6] & 255L) << 8 | (long)var6_28[7] & 255L;
        ColorPalette.I = new ColorPalette();
        ColorPalette.J = ReflectionUtil82.p();
        ColorPalette.m = new ClickGuiState(Easing.OUT_EXPO, var0_26, (short)var29Fixall, (short)var30_2, var31_3);
        v20 = Color.WHITE;
        2658309416754668825L ^ var27;
        Intrinsics.checkNotNullExpressionValue(v20, "WHITE");
        ColorPalette.Z = v20;
        ColorPalette.D = FileUtil.S.v().E(var32_4).a();
        ColorPalette.F = FileUtil.S.v().E(var32_4).h();
        ColorPalette.t = FileUtil.S.v().E(var32_4).b();
        ColorPalette.G = FileUtil.S.v().E(var32_4).x();
        ColorPalette.x = FileUtil.S.v().E(var32_4).J();
        ColorPalette.l = FileUtil.S.v().E(var32_4).G();
        ColorPalette.O = FileUtil.S.v().E(var32_4).c();
        ColorPalette.h = FileUtil.S.v().E(var32_4).v();
        ColorPalette.Q = FileUtil.S.v().E(var32_4).Z();
        ColorPalette.N = FileUtil.S.v().E(var32_4).R();
        ColorPalette.c = FileUtil.S.v().E(var32_4).H();
        ColorPalette.M = FileUtil.S.v().E(var32_4).g();
    }

    public static void R(String[] stringArray) {
        L = stringArray;
    }

    public static String[] D() {
        return L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6142;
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
                throw new RuntimeException("su/catlean/ColorPalette", exception);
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
            ColorPalette.d[n11] = ColorPalette.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ColorPalette.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ColorPalette" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1990;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/ColorPalette", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ColorPalette.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ColorPalette.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ColorPalette" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorPalette.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ColorPalette.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

