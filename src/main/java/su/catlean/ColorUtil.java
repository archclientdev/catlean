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

import ReflectionUtil82.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import ReflectionUtil82.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import ReflectionUtil82.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import ReflectionUtil82.unimi.dsi.fastutil.objects.ObjectArrayList;
import ReflectionUtil82.unimi.dsi.fastutil.objects.ObjectList;
import java.awt.Color;
import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import su.catlean.IndyBootstrap;
import su.catlean.ReflectionUtil77;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil100;
import su.catlean.ReflectionUtil105;
import su.catlean.ReflectionInterop;
import su.catlean.NameProtect;
import su.catlean.ColorPalette;

public final class ColorUtil {
    @NotNull
    public static final ColorUtil n;
    private static final char H;
    @NotNull
    private static final Char2IntArrayMap G;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ColorUtil() {
    }

    @NotNull
    public final Char2IntArrayMap V() {
        return G;
    }

    public final int F(int x10, int n10) {
        return n10 * (int)Math.floor((double)x10 / (double)n10);
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final String b(@NotNull String text, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 3[SWITCH]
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

    @NotNull
    public final Identifier F(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x794BEAC0C862L;
        long l13 = l11 ^ 0x39CF6890F794L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        return ReflectionUtil77.o(l12, (String)((Object)ColorUtil.a("c", (int)9667, (long)(0x377FB8DC44F6CD8CL ^ l10))), (String)((Object)ColorUtil.a("c", (int)8077, (long)(0x38FA05852604F7F5L ^ l10))) + this.u((short)n10, (short)n11, n12));
    }

    @NotNull
    public final String u(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        String string = IntStream.range(0, (int)ColorUtil.b("a", (int)11481, (long)(0x490F15261D253395L ^ l10))).mapToObj(ColorUtil::n).collect(Collectors.joining());
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)ColorUtil.a("c", (int)23108, (long)(0x60E96AC4766000E1L ^ l10))));
        return string;
    }

    @NotNull
    public final int[] E(int i10, long a10) {
        a10 = a ^ a10;
        int n10 = i10 >> ColorUtil.b("a", (int)17140, (long)(0x73B959323FF07A01L ^ a10)) & ColorUtil.b("a", (int)14382, (long)(0x2DEB114962C600AEL ^ a10));
        int n11 = i10 >> ColorUtil.b("a", (int)2364, (long)(0x202AD74528A7B196L ^ a10)) & ColorUtil.b("a", (int)14382, (long)(0x2DEB114962C600AEL ^ a10));
        int n12 = i10 & ColorUtil.b("a", (int)14382, (long)(0x2DEB114962C600AEL ^ a10));
        int[] nArray = new int[]{n10, n11, n12};
        return nArray;
    }

    public final float i(long a10, float n10) {
        float f10;
        block6: {
            int n11;
            block4: {
                block5: {
                    a10 = a ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)2670460368781042613L, (long)a10);
                    try {
                        try {
                            n11 = Float.isNaN(n10);
                            if (callSite == null) break block4;
                            if (n11 == 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = 1.0f;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n11 = MathKt.roundToInt((float)MathKt.roundToInt(n10 * 100.0f) / 100.0f * 10.0f);
            }
            f10 = (float)n11 / 10.0f;
        }
        return f10;
    }

    @NotNull
    public final a w(char from, char to2, @NotNull Font font, @NotNull ObjectArrayList maps, int padding, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x3C382399E610L;
        long l12 = l10 ^ 0x2B6FA0B5DE69L;
        Intrinsics.checkNotNullParameter(font, (String)((Object)ColorUtil.a("c", (int)29032, (long)(0x3651C985AB61823EL ^ a10))));
        Intrinsics.checkNotNullParameter(maps, (String)((Object)ColorUtil.a("c", (int)12215, (long)(0x7C2B18D412C85CDFL ^ a10))));
        a a11 = new IndyBootstrap(l11, from, to2, font, this.F(l12), padding);
        maps.add((Object)a11);
        return a11;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Nullable
    public final ReflectionUtil105 F(char glyph, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack, long a) {
        EnumHolder135 = a = ColorUtil.a ^ a;
        var7_6 = EnumHolder135 ^ 115923280101044L;
        var9_7 = EnumHolder135 ^ 107945701754807L;
        var11_8 = EnumHolder135 ^ 23262517767066L;
        Intrinsics.checkNotNullParameter(maps, (String)ColorUtil.a("c", (int)12215, (long)(8947280194262490643L ^ a)));
        Intrinsics.checkNotNullParameter(font, (String)ColorUtil.a("c", (int)29032, (long)(3914136871655866610L ^ a)));
        Intrinsics.checkNotNullParameter(fallBack, (String)ColorUtil.a("c", (int)30400, (long)(3582574956996167489L ^ a)));
        var13_9 = 5;
        var14_10 = ColorUtil.b("a", (int)9077, (long)(378755269996320559L ^ a));
        Proxy = maps.iterator();
        Intrinsics.checkNotNullExpressionValue(Proxy, (String)ColorUtil.a("c", (int)247, (long)(2649317640774185342L ^ a)));
        var15_11 = Proxy;
        while (var15_11.hasNext()) {
            ShaderManager = var15_11.next();
            while ((var16_13 = (a)ShaderManager).B(var7_6, glyph)) {
                ShaderManager = var16_13.V(var11_8, glyph);
                if (a <= 0L) continue;
                return ShaderManager;
            }
        }
        var15_12 = this.F(glyph, (int)var14_10);
        Internal36 = font.canDisplay(glyph);
        if (a <= 0L) ** GOTO lbl36
        if (Internal36) {
            var16_13 = this.w((char)var15_12, (char)(var15_12 + var14_10), font, maps, var13_9, var9_7).V(var11_8, glyph);
            try {
                if (a > 0L && var16_13 != null) {
                    return var16_13;
                }
            }
            catch (NumberFormatException ReflectionUtil156) {
                throw new NumberFormatException();
            }
        }
        try {
            Internal36 = fallBack.canDisplay(glyph);
lbl36:
            // WatermarkWidget sources

            if (Internal36) {
                return this.w((char)var15_12, (char)(var15_12 + var14_10), fallBack, maps, var13_9, var9_7).V(var11_8, glyph);
            }
        }
        catch (NumberFormatException EnumHolder136) {
            throw new NumberFormatException();
        }
        return null;
    }

    @Nullable
    public final ReflectionUtil105 T(long a10, char glyph, @NotNull Char2ObjectArrayMap allGlyphs, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack) {
        long l10 = (a10 = a ^ a10) ^ 0x18985D048B53L;
        Intrinsics.checkNotNullParameter(allGlyphs, (String)((Object)ColorUtil.a("c", (int)2960, (long)(0x3B636B7AFF5B3437L ^ a10))));
        Intrinsics.checkNotNullParameter(maps, (String)((Object)ColorUtil.a("c", (int)12215, (long)(0x7C2B62615EF9903BL ^ a10))));
        Intrinsics.checkNotNullParameter(font, (String)((Object)ColorUtil.a("c", (int)29032, (long)(0x3651B330E7504EDAL ^ a10))));
        Intrinsics.checkNotNullParameter(fallBack, (String)((Object)ColorUtil.a("c", (int)30400, (long)(0x31B7A17EE6E94969L ^ a10))));
        ReflectionUtil105 ps2 = (ReflectionUtil105)allGlyphs.get(glyph);
        if (ps2 != null) {
            ReflectionUtil105 ps3 = ps2;
            boolean bl2 = false;
            return ps3;
        }
        ReflectionUtil105 ps4 = this.F(glyph, maps, font, fallBack, l10);
        ((Map)allGlyphs).put(Character.valueOf(glyph), ps4);
        return ps4;
    }

    /*
     * Exception decompiling
     */
    public final void S(@NotNull Matrix3x2fStack stack, long a, @NotNull String s, float x, float y, @NotNull Color color, boolean gradient, int offset, float scaleMul, @NotNull Char2ObjectArrayMap allGlyphs, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack, @NotNull Object2ObjectOpenHashMap glyphPage) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [37[DOLOOP]], but top level block is 39[SIMPLE_IF_TAKEN]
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
     * Could not resolve type clashes
     */
    public final void G(@NotNull Matrix3x2fStack stack, @NotNull String s, float x, short a, short a, float y, @NotNull Color color, boolean gradient, int offset, float scaleMul, @NotNull Char2ObjectArrayMap allGlyphs, int a, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack, float z, @NotNull Object2ObjectOpenHashMap batchedDraws) {
        block49: {
            EnumHolder135 = var18_18 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ ColorUtil.a;
            var20_19 = EnumHolder135 ^ 6279549720301L;
            var22_20 = EnumHolder135 ^ 112744610221544L;
            var24_21 = EnumHolder135 ^ 101023891622488L;
            var26_22 = EnumHolder135 ^ 140116504761150L;
            var28_23 = EnumHolder135 ^ 39017096742260L;
            Proxy = EnumHolder135 ^ 82748532151773L;
            var30_24 = (int)(Proxy >>> 48);
            var31_25 = Proxy << 16 >>> 16;
            var33_26 = EnumHolder135 ^ 128341379400298L;
            var35_27 = EnumHolder135 ^ 100775728026075L;
            Intrinsics.checkNotNullParameter(stack, (String)ColorUtil.a("c", (int)25815, (long)(7510078222131892164L ^ var18_18)));
            Intrinsics.checkNotNullParameter(s, "s");
            Intrinsics.checkNotNullParameter(color, (String)ColorUtil.a("c", (int)22203, (long)(6796536499921632678L ^ var18_18)));
            Intrinsics.checkNotNullParameter(allGlyphs, (String)ColorUtil.a("c", (int)2960, (long)(4279358400312762519L ^ var18_18)));
            Intrinsics.checkNotNullParameter(maps, (String)ColorUtil.a("c", (int)12215, (long)(8947347139107439771L ^ var18_18)));
            Intrinsics.checkNotNullParameter(font, (String)ColorUtil.a("c", (int)29032, (long)(3914065135768083066L ^ var18_18)));
            Intrinsics.checkNotNullParameter(fallBack, (String)ColorUtil.a("c", (int)30400, (long)(3582507739408735689L ^ var18_18)));
            Intrinsics.checkNotNullParameter(batchedDraws, (String)ColorUtil.a("c", (int)327, (long)(3529348238217243224L ^ var18_18)));
            var44_28 = NameProtect.s.H(s, var20_19);
            var45_29 = (float)color.getRed() / 255.0f;
            var46_30 = (float)color.getGreen() / 255.0f;
            var47_31 = (float)color.getBlue() / 255.0f;
            var48_32 = (float)color.getAlpha() / 255.0f;
            var49_33 = this.i(var24_21, x + 0.5f);
            var50_34 = this.i(var24_21, y + 1.5f);
            stack.pushMatrix();
            stack.translate(var49_33, var50_34);
            stack.scale(1.0f / scaleMul, 1.0f / scaleMul);
            var51_35 = new Matrix3x2f((Matrix3x2fc)stack);
            ShaderManager = ReflectionInterop.a("A", (long)-1572777199218119530L, (long)var18_18);
            Internal36 = var44_28.toCharArray();
            Intrinsics.checkNotNullExpressionValue(Internal36, (String)ColorUtil.a("c", (int)1416, (long)(3492367584194621084L ^ var18_18)));
            var52_36 = Internal36;
            var53_37 = 0.0f;
            var54_38 = 0.0f;
            var55_39 = 0;
            var43_40 = ShaderManager;
            var56_41 = 0;
            var57_42 = null;
            var58_43 = null;
            var59_44 = 0;
            block39: while (true) {
                ReflectionUtil156 = var59_44;
                block40: while (ReflectionUtil156 < var52_36.length) {
                    block59: {
                        block60: {
                            block61: {
                                block63: {
                                    block64: {
                                        block65: {
                                            block66: {
                                                block62: {
                                                    block57: {
                                                        block58: {
                                                            block50: {
                                                                block51: {
                                                                    block54: {
                                                                        block55: {
                                                                            block56: {
                                                                                block53: {
                                                                                    block52: {
                                                                                        var60_51 = var52_36[var59_44];
                                                                                        try {
                                                                                            try {
                                                                                                if (a > 0 || var43_40 == null) break block49;
                                                                                                EnumHolder136 = var55_39;
                                                                                                EnumHolder137 = var43_40;
                                                                                                if (a > 0) {
                                                                                                    if (EnumHolder137 == null) break block50;
                                                                                                }
                                                                                                ** GOTO lbl162
                                                                                            }
                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (EnumHolder136 == 0) break block51;
                                                                                        }
                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var55_39 = 0;
                                                                                        try {
                                                                                            ItemUtil10 = var60_51;
                                                                                            if (var43_40 == null) break block52;
                                                                                        }
                                                                                        catch (NumberFormatException v10) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        {
                                                                                            ** switch (ItemUtil10)
                                                                                        }
lbl-1000:
                                                                                        // 1 sources

                                                                                        {
                                                                                            case 88: 
                                                                                            case 120: {
                                                                                                var61_52 = this.h(var33_26, var52_36, var59_44);
                                                                                                try {
                                                                                                    v11 = var43_40;
                                                                                                    if (a <= 0) ** GOTO lbl105
                                                                                                    if (v11 == null) ** GOTO lbl104
                                                                                                    if (var61_52 != null) {
                                                                                                    }
                                                                                                    ** GOTO lbl103
                                                                                                }
                                                                                                catch (NumberFormatException v12) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                var62_56 = ((Number)var61_52.component1()).intValue();
                                                                                                var63_58 = ((Number)var61_52.component2()).intValue();
                                                                                                var64_61 = ((Number)var61_52.component3()).intValue();
                                                                                                var45_29 = (float)var62_56 / 255.0f;
                                                                                                var46_30 = (float)var63_58 / 255.0f;
                                                                                                var47_31 = (float)var64_61 / 255.0f;
                                                                                                var59_44 += 12;
lbl103:
                                                                                                // WatermarkWidget sources

                                                                                                ++var59_44;
lbl104:
                                                                                                // WatermarkWidget sources

                                                                                                v11 = var43_40;
lbl105:
                                                                                                // WatermarkWidget sources

                                                                                                if (v11 != null) ** break;
                                                                                            }
                                                                                        }
lbl106:
                                                                                        // WatermarkWidget sources

                                                                                        ItemUtil10 = Character.toUpperCase((char)var60_51);
                                                                                    }
                                                                                    var61_53 = ItemUtil10;
                                                                                    try {
                                                                                        v13 = ColorUtil.G.containsKey((char)var61_53);
                                                                                        v14 = var43_40;
                                                                                        if (a >= 0) ** GOTO lbl139
                                                                                        if (v14 == null) break block53;
                                                                                        if (v13 != 0) {
                                                                                        }
                                                                                        ** GOTO lbl130
                                                                                    }
                                                                                    catch (NumberFormatException v15) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var62_56 = ColorUtil.G.get((char)var61_53);
                                                                                    var63_59 = this.E(var62_56, var26_22);
                                                                                    var45_29 = (float)var63_59[0] / 255.0f;
                                                                                    var46_30 = (float)var63_59[1] / 255.0f;
                                                                                    var47_31 = (float)var63_59[WatermarkWidget] / 255.0f;
                                                                                    try {
                                                                                        v16 = var43_40;
                                                                                        if (a < 0) break block54;
                                                                                        if (v16 != null) break block55;
lbl130:
                                                                                        // WatermarkWidget sources

                                                                                        v13 = var61_53;
                                                                                    }
                                                                                    catch (NumberFormatException v17) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    v14 = var43_40;
lbl139:
                                                                                    // WatermarkWidget sources

                                                                                    if (v14 == null) break block56;
                                                                                    if (v13 != ColorUtil.b("a", (int)7942, (long)(7721897496195412469L ^ var18_18))) break block55;
                                                                                }
                                                                                catch (NumberFormatException v18) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var45_29 = (float)color.getRed() / 255.0f;
                                                                                var46_30 = (float)color.getGreen() / 255.0f;
                                                                                var47_31 = (float)color.getBlue() / 255.0f;
                                                                                v13 = color.getAlpha();
                                                                            }
                                                                            var48_32 = (float)v13 / 255.0f;
                                                                        }
                                                                        ++var59_44;
                                                                        v16 = var43_40;
                                                                    }
                                                                    if (v16 != null) continue block39;
                                                                }
                                                                EnumHolder136 = gradient;
                                                            }
                                                            try {
                                                                EnumHolder137 = var43_40;
lbl162:
                                                                // WatermarkWidget sources

                                                                if (a > 0) {
                                                                    if (EnumHolder137 == null) break block57;
                                                                    if (EnumHolder136 != 0) {
                                                                    }
                                                                    break block58;
                                                                }
                                                                ** GOTO lbl182
                                                            }
                                                            catch (NumberFormatException v19) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var61_54 = ColorPalette.I.Z(var28_23, var59_44 * offset);
                                                            var45_29 = (float)var61_54.getRed() / 255.0f;
                                                            var46_30 = (float)var61_54.getGreen() / 255.0f;
                                                            var47_31 = (float)var61_54.getBlue() / 255.0f;
                                                            var48_32 = (float)var61_54.getAlpha() / 255.0f;
                                                        }
                                                        EnumHolder136 = var60_51;
                                                    }
                                                    try {
                                                        EnumHolder137 = var43_40;
lbl182:
                                                        // WatermarkWidget sources

                                                        if (EnumHolder137 != null) {
                                                        }
                                                        ** GOTO lbl192
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    {
                                                        ** switch (EnumHolder136)
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        case 167: {
                                                            EnumHolder136 = 1;
lbl192:
                                                            // WatermarkWidget sources

                                                            var55_39 = EnumHolder136;
                                                            ++var59_44;
                                                            if (var43_40 != null) continue block39;
                                                        }
lbl195:
                                                        // WatermarkWidget sources

                                                        case 10: {
                                                            Intrinsics.checkNotNullExpressionValue(var44_28.substring(var56_41, var59_44), (String)ColorUtil.a("c", (int)23779, (long)(2737771950770075617L ^ var18_18)));
                                                            var37_45 = scaleMul;
                                                            var38_46 = fallBack;
                                                            var39_47 = font;
                                                            var40_48 = maps;
                                                            var41_49 = allGlyphs;
                                                            var54_38 += this.A(var22_20, var42_50, var41_49, var40_48, var39_47, var38_46, var37_45) * scaleMul;
                                                            var53_37 = 0.0f;
                                                            ReflectionUtil156 = var59_44 + 1;
                                                            if (a < 0) continue block40;
                                                            var56_41 = ReflectionUtil156;
                                                            ++var59_44;
                                                            if (var43_40 != null) ** break;
                                                        }
                                                    }
lbl209:
                                                    // WatermarkWidget sources

                                                    var61_55 = this.T(var35_27, (char)var60_51, allGlyphs, maps, font, fallBack);
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v21 = var43_40;
                                                                    if (a > 0) break block59;
                                                                    if (v21 == null) break block60;
                                                                    if (var61_55 == null) break block61;
                                                                }
                                                                catch (NumberFormatException v22) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v23 = var61_55;
                                                                if (var43_40 == null) break block62;
                                                            }
                                                            catch (NumberFormatException v24) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v23.E() == ColorUtil.b("a", (int)11481, (long)(5264500722079302188L ^ var18_18))) break block63;
                                                        }
                                                        catch (NumberFormatException v25) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v23 = var61_55;
                                                    }
                                                    catch (NumberFormatException v26) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                var62_57 = v23.S().R();
                                                var63_60 = new ReflectionUtil100((short)var30_24, var53_37, var54_38, var31_25, var45_29, var46_30, var47_31, var48_32, var61_55.K(), var61_55.X(), var61_55.S().k(), var61_55.S().n(), var61_55.I(), var61_55.e(), z, var51_35);
                                                try {
                                                    v27 = Intrinsics.areEqual(var57_42, var62_57);
                                                    if (var43_40 == null) break block63;
                                                    if (v27) break block64;
                                                }
                                                catch (NumberFormatException v28) {
                                                    throw new NumberFormatException();
                                                }
                                                var57_42 = var62_57;
                                                var64_62 = (ObjectList)batchedDraws.get((Object)var62_57);
                                                try {
                                                    v29 = var64_62;
                                                    if (var43_40 == null) break block65;
                                                    if (v29 != null) break block66;
                                                }
                                                catch (NumberFormatException v30) {
                                                    throw new NumberFormatException();
                                                }
                                                var64_62 = (ObjectList)new ObjectArrayList();
                                                ((Map)batchedDraws).put(var62_57, var64_62);
                                            }
                                            v29 = var64_62;
                                        }
                                        var58_43 = v29;
                                    }
                                    v31 = var58_43;
                                    Intrinsics.checkNotNull(v31);
                                    v27 = v31.add((Object)var63_60);
                                }
                                var53_37 += (float)var61_55.K();
                            }
                            ++var59_44;
                        }
                        v21 = var43_40;
                    }
                    if (v21 == null) break block39;
                    continue block39;
                }
                break;
            }
            stack.popMatrix();
            if (a >= 0) {
                // empty if block
            }
        }
        try {
            if (a > 0 && ReflectionInterop.a("A", (long)-1517173616656322661L, (long)var18_18) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-1560381586040750371L, (long)var18_18);
            }
        }
        catch (NumberFormatException v32) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final float A(long a, @NotNull String text, @NotNull Char2ObjectArrayMap allGlyphs, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack, float scaleMul) {
        block19: {
            block20: {
                EnumHolder135 = a = ColorUtil.a ^ a;
                var9_8 = EnumHolder135 ^ 6785565957758L;
                var11_9 = EnumHolder135 ^ 84963725510363L;
                var13_10 = EnumHolder135 ^ 97007676135752L;
                Proxy = ReflectionInterop.a("A", (long)-2107863959541505019L, (long)a);
                Intrinsics.checkNotNullParameter(text, (String)ColorUtil.a("c", (int)7635, (long)(4903596307871432267L ^ a)));
                var15_11 = Proxy;
                Intrinsics.checkNotNullParameter(allGlyphs, (String)ColorUtil.a("c", (int)2960, (long)(4279359003472095236L ^ a)));
                Intrinsics.checkNotNullParameter(maps, (String)ColorUtil.a("c", (int)12215, (long)(8947349867239328776L ^ a)));
                Intrinsics.checkNotNullParameter(font, (String)ColorUtil.a("c", (int)29032, (long)(3914065807110935273L ^ a)));
                Intrinsics.checkNotNullParameter(fallBack, (String)ColorUtil.a("c", (int)30400, (long)(3582503909662430554L ^ a)));
                var16_12 = NameProtect.s.H(text, var9_8);
                ShaderManager = this.b(var16_12, var11_9).toCharArray();
                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)ColorUtil.a("c", (int)1416, (long)(3492368120787068431L ^ a)));
                var17_13 = ShaderManager;
                try {
                    Internal36 = var17_13.length;
                    if (var15_11 == null) break block19;
                    if (Internal36 != 0) break block20;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                Internal36 = 1;
                break block19;
            }
            Internal36 = 0;
        }
        if (Internal36 != 0) {
            var18_14 = new char[]{(char)ColorUtil.b("a", (int)11481, (long)(5264496988392000191L ^ a))};
            var17_13 = var18_14;
        }
        var18_15 = 0.0f;
        var19_16 = 0.0f;
        var20_17 = var17_13;
        var21_18 = 0;
        var22_19 = var20_17.length;
        while (var21_18 < var22_19) {
            block30: {
                block31: {
                    block32: {
                        block29: {
                            block28: {
                                block22: {
                                    block25: {
                                        block27: {
                                            block26: {
                                                block23: {
                                                    block24: {
                                                        block21: {
                                                            var23_20 = var20_17[var21_18];
                                                            try {
                                                                try {
                                                                    EnumHolder136 = var23_20;
                                                                    EnumHolder137 = var15_11;
                                                                    if (a > 0L) {
                                                                        if (EnumHolder137 == null) break block21;
                                                                        if (EnumHolder136 != ColorUtil.b("a", (int)29098, (long)(8426164495784859603L ^ a))) break block22;
                                                                    }
                                                                    ** GOTO lbl64
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_temp_0 = var18_15 - 0.0f;
                                                                EnumHolder136 = (char)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1));
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            EnumHolder137 = var15_11;
lbl64:
                                                            // WatermarkWidget sources

                                                            if (EnumHolder137 == null) break block23;
                                                            if (EnumHolder136 != '\u0000') break block24;
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder136 = '\u0001';
                                                        break block23;
                                                    }
                                                    EnumHolder136 = '\u0000';
                                                }
                                                try {
                                                    try {
                                                        if (EnumHolder136 == '\u0000') break block25;
                                                        if (a <= 0L || (v10 = this.T(var13_10, (char)ColorUtil.b("a", (int)11481, (long)(5264496988392000191L ^ a)), allGlyphs, maps, font, fallBack)) == null) break block26;
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v12 = v10.X();
                                                    break block27;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v12 = 1.0f / scaleMul;
                                        }
                                        var18_15 = v12;
                                    }
                                    var19_16 += var18_15;
                                    var18_15 = 0.0f;
                                    v14 = var15_11;
                                    if (a < 0L) break block30;
                                    if (v14 != null) break block31;
                                }
                                var24_21 = this.T(var13_10, var23_20, allGlyphs, maps, font, fallBack);
                                try {
                                    try {
                                        if (var15_11 == null) break block28;
                                        v15 = var24_21;
                                        if (v15 != null) break block29;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                            }
                            v18 = 0.0f;
                            break block32;
                        }
                        v18 = (float)v15.X() / scaleMul;
                    }
                    var18_15 = Math.max(v18, var18_15);
                }
                ++var21_18;
                v14 = var15_11;
            }
            if (v14 != null) continue;
        }
        return var18_15 + var19_16;
    }

    /*
     * Exception decompiling
     */
    public final void f(long a, @NotNull Object2ObjectOpenHashMap batchedDraws) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[DOLOOP]], but top level block is 10[SIMPLE_IF_TAKEN]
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

    public final float Z(@NotNull String text, @NotNull Char2ObjectArrayMap allGlyphs, long a10, @NotNull ObjectArrayList maps, @NotNull Font font, @NotNull Font fallBack, float scaleMul) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x1B69F5E92644L;
        long l12 = l10 ^ 0x50043E7B3EE1L;
        long l13 = l10 ^ 0x45784AC52172L;
        Intrinsics.checkNotNullParameter(text, (String)((Object)ColorUtil.a("c", (int)21997, (long)(0x2CDA4BB835F18E40L ^ a10))));
        Intrinsics.checkNotNullParameter(allGlyphs, (String)((Object)ColorUtil.a("c", (int)4045, (long)(0x52634E5BCD22D46CL ^ a10))));
        Intrinsics.checkNotNullParameter(maps, (String)((Object)ColorUtil.a("c", (int)2379, (long)(0x41D1C9ED0D4E52F7L ^ a10))));
        Intrinsics.checkNotNullParameter(font, (String)((Object)ColorUtil.a("c", (int)30237, (long)(0x7103C22E1C9CADB8L ^ a10))));
        Intrinsics.checkNotNullParameter(fallBack, (String)((Object)ColorUtil.a("c", (int)1391, (long)(0x342B578ADA1D5EC0L ^ a10))));
        String string = NameProtect.s.H(text, l11);
        char[] cArray = this.b(string, l12).toCharArray();
        Intrinsics.checkNotNullExpressionValue(cArray, (String)((Object)ColorUtil.a("c", (int)32378, (long)(0x7A3412A9445EA5CDL ^ a10))));
        char[] cArray2 = cArray;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (char c10 : cArray2) {
            float f12;
            float f13;
            block6: {
                block5: {
                    if (a10 <= 0L) break block5;
                    if (c10 != ColorUtil.b("a", (int)12172, (long)(0x630E8DB18780B1E4L ^ a10))) break block6;
                    f11 = Math.max(f10, f11);
                    f10 = 0.0f;
                }
                if (a10 >= 0L) continue;
            }
            ReflectionUtil105 ps2 = this.T(l13, c10, allGlyphs, maps, font, fallBack);
            try {
                ReflectionUtil105 ps3;
                f13 = f10;
                f12 = a10 <= 0L || ps2 == null ? 0.0f : (float)ps3.K() / scaleMul;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            f10 = f13 + f12;
            if (a10 > 0L) continue;
        }
        return Math.max(f10, f11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final int Y(char var1Fixall, long var2_2) {
        block27: {
            block33: {
                block32: {
                    block34: {
                        block31: {
                            block29: {
                                block28: {
                                    block30: {
                                        block26: {
                                            block24: {
                                                block23: {
                                                    block25: {
                                                        var2_2 = ColorUtil.a ^ var2_2;
                                                        var4_3 = var1Fixall;
                                                        try {
                                                            try {
                                                                if (ColorUtil.b("a", (int)6503, (long)(9220945779221129396L ^ var2_2)) > var4_3) break block23;
                                                                EnumHolder135 /* !! */  = var4_3;
                                                                if (var2_2 <= 0L) break block24;
                                                                if (EnumHolder135 /* !! */  >= ColorUtil.b("a", (int)3548, (long)(370451593753263155L ^ var2_2))) break block25;
                                                            }
                                                            catch (NumberFormatException Proxy) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 /* !! */  = 1;
                                                            break block24;
                                                        }
                                                        catch (NumberFormatException ShaderManager) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder135 /* !! */  = 0;
                                                    break block24;
                                                }
                                                EnumHolder135 /* !! */  = 0;
                                            }
                                            try {
                                                if (var2_2 >= 0L) {
                                                    if (EnumHolder135 /* !! */  == 0) break block26;
                                                    EnumHolder135 /* !! */  = var1Fixall - ColorUtil.b("a", (int)6503, (long)(9220945779221129396L ^ var2_2));
                                                    break block27;
                                                }
                                                ** GOTO lbl40
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                EnumHolder135 /* !! */  = (int)ColorUtil.b("a", (int)15490, (long)(7005061030570609998L ^ var2_2));
lbl40:
                                                // WatermarkWidget sources

                                                ReflectionUtil156 /* !! */  = var4_3;
                                                if (var2_2 >= 0L) {
                                                    if (EnumHolder135 /* !! */  > ReflectionUtil156 /* !! */ ) break block28;
                                                    EnumHolder135 /* !! */  = var4_3;
                                                    if (var2_2 <= 0L) break block29;
                                                    ReflectionUtil156 /* !! */  = (int)ColorUtil.b("a", (int)4272, (long)(1361942488666333507L ^ var2_2));
                                                }
                                                if (EnumHolder135 /* !! */  >= ReflectionUtil156 /* !! */ ) break block30;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 /* !! */  = 1;
                                            break block29;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 /* !! */  = 0;
                                    break block29;
                                }
                                EnumHolder135 /* !! */  = 0;
                            }
                            try {
                                if (var2_2 >= 0L) {
                                    if (EnumHolder135 /* !! */  == 0) break block31;
                                    EnumHolder135 /* !! */  = var1Fixall - ColorUtil.b("a", (int)15490, (long)(7005061030570609998L ^ var2_2)) + ColorUtil.b("a", (int)29098, (long)(8426117257981919348L ^ var2_2));
                                    break block27;
                                }
                                ** GOTO lbl78
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                EnumHolder135 /* !! */  = (int)ColorUtil.b("a", (int)20272, (long)(1300683677213507308L ^ var2_2));
lbl78:
                                // WatermarkWidget sources

                                RenderUtil08 /* !! */  = var4_3;
                                if (var2_2 >= 0L) {
                                    if (EnumHolder135 /* !! */  > RenderUtil08 /* !! */ ) break block32;
                                    EnumHolder135 /* !! */  = var4_3;
                                    if (var2_2 < 0L) break block33;
                                    RenderUtil08 /* !! */  = (int)ColorUtil.b("a", (int)4698, (long)(5013137155409339281L ^ var2_2));
                                }
                                if (EnumHolder135 /* !! */  >= RenderUtil08 /* !! */ ) break block34;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 /* !! */  = 1;
                            break block33;
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 /* !! */  = 0;
                    break block33;
                }
                EnumHolder135 /* !! */  = 0;
            }
            try {
                if (var2_2 > 0L) {
                    EnumHolder135 /* !! */  = EnumHolder135 /* !! */  != 0 ? var1Fixall - ColorUtil.b("a", (int)20272, (long)(1300683677213507308L ^ var2_2)) + ColorUtil.b("a", (int)29098, (long)(8426117257981919348L ^ var2_2)) : -1;
                }
            }
            catch (NumberFormatException v11) {
                throw new NumberFormatException();
            }
        }
        return EnumHolder135 /* !! */ ;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean G(char[] var1Fixall, int var2_2, long var3_3) {
        block21: {
            block19: {
                block20: {
                    block18: {
                        var5_4 = (var3_3 = ColorUtil.a ^ var3_3) ^ 63941049720944L;
                        try {
                            if (var2_2 + ColorUtil.b("a", (int)14942, (long)(7242772041081761461L ^ var3_3)) >= var1Fixall.length) {
                                return false;
                            }
                        }
                        catch (NumberFormatException EnumHolder135) {
                            throw new NumberFormatException();
                        }
                        try {
                            Proxy = var1Fixall[var2_2];
                            if (var3_3 < 0L) break block18;
                            if (Proxy != ColorUtil.b("a", (int)4842, (long)(7189834540982765078L ^ var3_3))) {
                                return false;
                            }
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                        Proxy = var1Fixall[var2_2 + 1];
                    }
                    var7_5 = Proxy;
                    try {
                        try {
                            Internal36 = var7_5;
                            if (var3_3 <= 0L) break block19;
                            if (Internal36 == ColorUtil.b("a", (int)6847, (long)(73169355130179166L ^ var3_3))) break block20;
                            Internal36 = var7_5;
                            if (var3_3 < 0L) break block19;
                            if (Internal36 == ColorUtil.b("a", (int)4022, (long)(1324259146376092528L ^ var3_3))) break block20;
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        return false;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                }
                Internal36 = 0;
            }
            var8_6 = Internal36;
            var8_6 = var2_2 + WatermarkWidget;
            var9_7 /* !! */  = ColorUtil.b("a", (int)26596, (long)(172670132398256917L ^ var3_3));
            for (var10_8 = 0; var10_8 < var9_7 /* !! */ ; ++var10_8) {
                block22: {
                    var11_9 = var10_8;
                    var12_10 = false;
                    try {
                        EnumHolder137 = var1Fixall[var8_6];
                        if (var3_3 < 0L) break block21;
                        if (var3_3 > 0L) {
                            if (EnumHolder137 != ColorUtil.b("a", (int)4842, (long)(7189834540982765078L ^ var3_3))) {
                                return false;
                            }
                        }
                        ** GOTO lbl65
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    try {
                        RenderUtil08 = ColorUtil.n.Y(var1Fixall[var8_6 + 1], var5_4);
lbl65:
                        // WatermarkWidget sources

                        if (var3_3 <= 0L) break block22;
                        if (RenderUtil08 < 0) {
                            return false;
                        }
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw new NumberFormatException();
                    }
                    RenderUtil08 = var8_6 + WatermarkWidget;
                }
                var8_6 = RenderUtil08;
                if (var3_3 > 0L) continue;
            }
            EnumHolder137 = '\u0001';
        }
        return (boolean)EnumHolder137;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private final Triple h(long l10, char[] cArray, int n10) {
        int n11;
        int n12;
        Object object;
        int n13;
        int n14;
        block30: {
            int n15;
            CallSite callSite;
            long l11;
            block28: {
                Object object2;
                block26: {
                    block27: {
                        block25: {
                            l11 = (l10 = a ^ l10) ^ 0x5DD384B19D5EL;
                            callSite = ReflectionInterop.a("A", (long)-1351837631162668153L, (long)l10);
                            try {
                                try {
                                    n15 = n10 - 1;
                                    if (callSite == null) break block25;
                                    if (n15 < 0) return null;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n15 = cArray[n10 - 1];
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                object2 = ColorUtil.b("a", (int)4842, (long)(0x63C70B9F1A233B38L ^ l10));
                                if (l10 < 0L || callSite == null) break block26;
                                if (n15 == object2) break block27;
                                return null;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        n15 = n10;
                        object2 = ColorUtil.b("a", (int)9892, (long)(0x520D444BD2408F44L ^ l10));
                        if (l10 < 0L) break block26;
                        n15 = n15 + object2;
                        if (callSite == null) break block28;
                        object2 = cArray.length;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n15 >= object2) {
                        return null;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n15 = 0;
            }
            int n16 = n15;
            int n17 = 0;
            n17 = n10 + 1;
            CallSite callSite2 = ColorUtil.b("a", (int)22742, (long)(0xA14ECE8251CF173L ^ l10));
            n14 = 0;
            while (n14 < callSite2) {
                block32: {
                    int n18;
                    block33: {
                        int n19;
                        block34: {
                            int n20;
                            block29: {
                                block31: {
                                    n13 = n14;
                                    boolean bl2 = false;
                                    try {
                                        try {
                                            try {
                                                n20 = cArray[n17];
                                                if (callSite == null) break block29;
                                                object = ColorUtil.b("a", (int)4842, (long)(0x63C70B9F1A233B38L ^ l10));
                                                if (callSite == null) break block30;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (n20 == object) break block31;
                                            return null;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                n20 = n.Y(cArray[n17 + 1], l11);
                            }
                            n19 = n20;
                            try {
                                try {
                                    if (l10 <= 0L) break block32;
                                    n18 = n19;
                                    if (callSite == null) break block33;
                                    if (n18 >= 0) break block34;
                                    return null;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n16 = n16 << 4 | n19;
                        n18 = n17 + WatermarkWidget;
                    }
                    n17 = n18;
                    ++n14;
                }
                if (callSite != null) continue;
            }
            n12 = n16 >> ColorUtil.b("a", (int)31397, (long)(0x2554F0A120BB537EL ^ l10)) & ColorUtil.b("a", (int)23783, (long)(0x98B97F2EA21F543L ^ l10));
            n14 = n16 >> ColorUtil.b("a", (int)10202, (long)(0x25723AAC87140E04L ^ l10)) & ColorUtil.b("a", (int)14382, (long)(0x2DEB1A9FC6EC11FAL ^ l10));
            n11 = n16;
            object = 14382;
            if (l10 > 0L) {
                object = ColorUtil.b("a", (int)object, (long)(0x2DEB1A9FC6EC11FAL ^ l10));
            }
        }
        n13 = n11 & object;
        return new Triple<Integer, Integer, Integer>(n12, n14, n13);
    }

    private static final String n(int n10) {
        long l10 = a ^ 0x28BAFC1A6219L;
        long cfr_ignored_0 = 0x5031DF4A8CE8AFD1L ^ l10;
        long cfr_ignoredFixall = 0x2057E05A7E7ABD75L ^ l10;
        return String.valueOf((char)new Random().nextInt(97, 123));
    }

    private static final ObjectList X(Object object) {
        return (ObjectList)new ObjectArrayList();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ColorUtil.a = KeyCombiner.a(6894356235754026732L, 9140235426807923741L, MethodHandles.lookup().lookupClass()).a(68468537219102L);
                        var20 = ColorUtil.a ^ 119303905902902L;
                        ColorUtil.d = new HashMap<K, V>(13);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[35];
                        var16_4 = 0;
                        var15_5 = "\u009a\u0014\u0082a\u009d\u00f7\u008d\u009e-;k\u00a6C\u00cf\u00be\u0004\u0018\u00b4\u00b39\u000b\u0099\u00f2\u00a6h\u001e\u0087\u00b9\u009av\u00e5\u00a1\u00b1\u00a8z\u0012$\u00b2\t\u00ff\u00fc0,\u00ef\u00f4\u001e\u00d40\u00e9\u0093\u009b\u00b1}\u0099=/o\t\u00b8V\u00b0\u00d05\u008d4\u00b6\u00fc!\RPC\u00bd\u00e7\u0012\u0000\u00d7VT\u0012\u0097L\u00bdR\u00b7\u00a3\u00c3\u00ac\u00b6\u0098Jp(%9\u001f\u00d4\u0097Y\u00c6\u009f\u00ed\u00b3aS(\u00e5\u008b\u00bf^\u00d4\u00ba\u0092\u008eh\u00ea\u00c1J\u00d7u\u00d2'`p\u00c3\u00ca\u00f8.\u00bc` \u00bb\u00b9\u0018\u0096\u00be\u00f5W\u00e7\u00e09v\u00a6\u00e9\u00ae\u00b3\u0095\u00979-l\u008b\u0006|]\u00b7\u0081E \u00a6\f\u00c50\u00e5\u00e7/\u00bd\u0019NVzM\u00d1b\u00bc`\u009a\u00fd\\\u00e2\u00dc\u00e2\u00f28A\u0094\u0091\u00a6\u0097\u008f\u00950'\u00b8an\AutoLeave\u00a1*U\u00f4\u00cb\u001b\u00b3\u0097\u00b3\u00f51\u00dex\u001ax7\n0\u00df5\u00aa\u00e9\u0098\u0087B!\u00fd\u0081\u00c6\u009a\u0090}\b\u0090\u00a5\u008b1\u00d2\u0004\u00187:\u0010\u00f4k\u0017=8?\u009a)\u00fb\u0014\u00ef\u008a\u00f6\u00d9\u0007\u00f8\u0010N\u00a2\u000e\u008f\u00d3{\u0000D\u00d0\u00f2\u00e2\u00b4\u00f4\u00f3\u00af! \u00fd6\u00a5\u00ecm\u0011X&\u00de+\u0081\u00bf\u00c9Q\u00a2X\u0082\u008a\u00c7\u00ee\u00d7\u00b5{\r\u00da+\u00ed\u00bd\u00bc\b7\u00e8 \u00dd\u009ea\u00ed\u00b4\u00b9\u00fbd\u00b4\u001b\u00e6\u00f6Q\u009d\u00a1\u0001\u00c4\u00d1\u00dcCE'D^\u00f4\u00c9\u00e0\u00f0w\u00ff\u00cam\u0018\u00f1\u00d9/\u008fL\u008c!b\u00eb\b(tC\u009a!\u00d8U4\u0015\u0018H\u00ef\u00fd\u0013\u0010=\u009f\u0081\u00c2\u00e78p?o\u0080\u00faAO\u00af\u00f9\u00f1\u0018y\u00e8\u00fd\u00c6\u0005\u007f\u0015u\u00a9\u0097\u00f4\u00b4\u00fc\u0098e\u00fcS\u0083x>\u00f7d\u00c4\u00fe B@9\u000f\u0005 E\u00ff\u0087\u00d7\u0082\u0088\u00f6\u00b586\u00ba\u00df\u00fa\u001e\u00d0w&\u0089x\u00dd\u00f3=a\u008b\u0083. \u00f3\u00d6\u007f\u007f\u0007\u0096I\u00aa\u00f2\u0002\u00a2@W\u00ebr\u009bc!\u00a5\u0003\u00f4]\ro\u00b1\u0083R\u00e8+\u0082Ww \u008c5F\\\u000e6\u0013\u00f4\u00eb\u00a8\u0087\u00ea\u00b8\u00c7,\u00ff\u00107\u000f:\u0000 \u008a\u0093\u00bf\u00f0\u00be\r\u00b7\\\u00a6G\u0010\u00bf\u0081\u00f0~NY[\u0004J)W\u00ad\u00d4\u00a6K\u00c1(\u00f1 \u00e4\u00a4\u00ec\u001d\u0089\t\u00e6\u0007\u0096\u001f\u0018\u00f3Sz\u00e5\u00c0\u000bM*\u00a6\u0012Y\u0001\u00a9\u00f5\u00122\u0090R\u00eb\u00da\u00f1\u0085\u00d3\u00c3fGF\u0018\u00e8Ll\u001b\f1g]\u00c0\u008b\u00a0>\u00a6\u00ec\u00a9\u0015\u0004\u00ada\u00a8,\u00dar7(rZ\u00c7\u000e\\\u00ac\u00cc\u00e6\u0005\u0086\u00ad\u00b3\u00c1/\"l\u001b;\u00da\u0015\u0099\u00d5()\u0086\u00b9\u00d4\u00cd\u00c2\u001d\u00e3\u00fc\u00f5\u00e1g\u00d85\u008f5\u001f\u0010[k\u00fc\u0092+o\u000b\u008a\u00d21\u00d9\u00b7\u00bc\u00a4\u009e# w\u0014\u00ba\u00a1\u00b1M\u00d1m\u0085m\u0015t\u00bb\"8\u00bdj\u000bv\u00d1r\u0019\u0091\u00ab\u00eeE\u00cf.|\u00c5}u8\u0010\u00f3\u00a8\u00e6\u00f1J\u00ba\u00fe\u0091p>\u009d.W\u00ba0\u00af\u00d1\u00d2Bw\u00db\u0099\u00b0\u0014\u008b\u0084\u00b2%\u0012\u00b0\u009b\u00c1<\u00150\u00f4\u00b2-\\\u00fbs\u00eb\u0086\u00e5\u00e30[\u00a7\u00c9\u00f1\u0013P9\u001e\u00f30bc\u00e2\u00b3+\u0095{\u00d3\u007f\u00ff'AiDataCollector{e\f\u00a3\u00ee\u0082\u0086\u00ce\u00b1\u00e3%\u001e\u008e\u00c3\u00ab}\u0085tW\u00df\u0017zO\u0015\u0007\u008d\u0007\u001b\u00eb\u00f0N\u00ee\u00cf\u00d8\t\u0010\u00f6m\u00aaW\f\u0095\u00e3\u0097\f\u00b1+WatermarkWidget\u00eeBO\u00aa V\u0090\u00ef\u00a1\r\u00aa\u00e1\u00fbgq).j\u0090\r{'\u0096\u00ff=4.E*\u001cv\u0096\u00c0Z\u00c0\"\"\u0018\u000ev\u009b\u0082\u0082\u009f\u0018\u001f\u00b7\tU-\u00f7\u0094\"\u007fS\u0014\u00d6t0\u00f0\u00f7\u001f\u0018\u00bf)\u008f\u00c2*\u00da\u00b7E\u00ab\u0087\u000f\u0015\u000b\u0012\u0098\u00fe\u00d0:6\u00a7G\u00eb[o\u0018\u00a6E\u00abFunrJ\u00c4\u0002\u00da\u0091\u00fa\u00c4\u00b8\u000ek\u00b3\u00ccv\u00b6\f$\u0017\u0010\n\u001f9\u00f1\u00be/\u00da\u00ca\u00e5\u001d\u00b9\rX\u0091\u00fe\u00b1\u0010;$m\u00c4K]\u00bc=\u00e5\u0083\rHf\u00e1\u00ba&\u0010OS\u001d\u00cb\b.\u009e\u00c4\u0015\u00ad*\u0094Q\u00dey\u009b";
                        var17_6 = "\u009a\u0014\u0082a\u009d\u00f7\u008d\u009e-;k\u00a6C\u00cf\u00be\u0004\u0018\u00b4\u00b39\u000b\u0099\u00f2\u00a6h\u001e\u0087\u00b9\u009av\u00e5\u00a1\u00b1\u00a8z\u0012$\u00b2\t\u00ff\u00fc0,\u00ef\u00f4\u001e\u00d40\u00e9\u0093\u009b\u00b1}\u0099=/o\t\u00b8V\u00b0\u00d05\u008d4\u00b6\u00fc!\RPC\u00bd\u00e7\u0012\u0000\u00d7VT\u0012\u0097L\u00bdR\u00b7\u00a3\u00c3\u00ac\u00b6\u0098Jp(%9\u001f\u00d4\u0097Y\u00c6\u009f\u00ed\u00b3aS(\u00e5\u008b\u00bf^\u00d4\u00ba\u0092\u008eh\u00ea\u00c1J\u00d7u\u00d2'`p\u00c3\u00ca\u00f8.\u00bc` \u00bb\u00b9\u0018\u0096\u00be\u00f5W\u00e7\u00e09v\u00a6\u00e9\u00ae\u00b3\u0095\u00979-l\u008b\u0006|]\u00b7\u0081E \u00a6\f\u00c50\u00e5\u00e7/\u00bd\u0019NVzM\u00d1b\u00bc`\u009a\u00fd\\\u00e2\u00dc\u00e2\u00f28A\u0094\u0091\u00a6\u0097\u008f\u00950'\u00b8an\AutoLeave\u00a1*U\u00f4\u00cb\u001b\u00b3\u0097\u00b3\u00f51\u00dex\u001ax7\n0\u00df5\u00aa\u00e9\u0098\u0087B!\u00fd\u0081\u00c6\u009a\u0090}\b\u0090\u00a5\u008b1\u00d2\u0004\u00187:\u0010\u00f4k\u0017=8?\u009a)\u00fb\u0014\u00ef\u008a\u00f6\u00d9\u0007\u00f8\u0010N\u00a2\u000e\u008f\u00d3{\u0000D\u00d0\u00f2\u00e2\u00b4\u00f4\u00f3\u00af! \u00fd6\u00a5\u00ecm\u0011X&\u00de+\u0081\u00bf\u00c9Q\u00a2X\u0082\u008a\u00c7\u00ee\u00d7\u00b5{\r\u00da+\u00ed\u00bd\u00bc\b7\u00e8 \u00dd\u009ea\u00ed\u00b4\u00b9\u00fbd\u00b4\u001b\u00e6\u00f6Q\u009d\u00a1\u0001\u00c4\u00d1\u00dcCE'D^\u00f4\u00c9\u00e0\u00f0w\u00ff\u00cam\u0018\u00f1\u00d9/\u008fL\u008c!b\u00eb\b(tC\u009a!\u00d8U4\u0015\u0018H\u00ef\u00fd\u0013\u0010=\u009f\u0081\u00c2\u00e78p?o\u0080\u00faAO\u00af\u00f9\u00f1\u0018y\u00e8\u00fd\u00c6\u0005\u007f\u0015u\u00a9\u0097\u00f4\u00b4\u00fc\u0098e\u00fcS\u0083x>\u00f7d\u00c4\u00fe B@9\u000f\u0005 E\u00ff\u0087\u00d7\u0082\u0088\u00f6\u00b586\u00ba\u00df\u00fa\u001e\u00d0w&\u0089x\u00dd\u00f3=a\u008b\u0083. \u00f3\u00d6\u007f\u007f\u0007\u0096I\u00aa\u00f2\u0002\u00a2@W\u00ebr\u009bc!\u00a5\u0003\u00f4]\ro\u00b1\u0083R\u00e8+\u0082Ww \u008c5F\\\u000e6\u0013\u00f4\u00eb\u00a8\u0087\u00ea\u00b8\u00c7,\u00ff\u00107\u000f:\u0000 \u008a\u0093\u00bf\u00f0\u00be\r\u00b7\\\u00a6G\u0010\u00bf\u0081\u00f0~NY[\u0004J)W\u00ad\u00d4\u00a6K\u00c1(\u00f1 \u00e4\u00a4\u00ec\u001d\u0089\t\u00e6\u0007\u0096\u001f\u0018\u00f3Sz\u00e5\u00c0\u000bM*\u00a6\u0012Y\u0001\u00a9\u00f5\u00122\u0090R\u00eb\u00da\u00f1\u0085\u00d3\u00c3fGF\u0018\u00e8Ll\u001b\f1g]\u00c0\u008b\u00a0>\u00a6\u00ec\u00a9\u0015\u0004\u00ada\u00a8,\u00dar7(rZ\u00c7\u000e\\\u00ac\u00cc\u00e6\u0005\u0086\u00ad\u00b3\u00c1/\"l\u001b;\u00da\u0015\u0099\u00d5()\u0086\u00b9\u00d4\u00cd\u00c2\u001d\u00e3\u00fc\u00f5\u00e1g\u00d85\u008f5\u001f\u0010[k\u00fc\u0092+o\u000b\u008a\u00d21\u00d9\u00b7\u00bc\u00a4\u009e# w\u0014\u00ba\u00a1\u00b1M\u00d1m\u0085m\u0015t\u00bb\"8\u00bdj\u000bv\u00d1r\u0019\u0091\u00ab\u00eeE\u00cf.|\u00c5}u8\u0010\u00f3\u00a8\u00e6\u00f1J\u00ba\u00fe\u0091p>\u009d.W\u00ba0\u00af\u00d1\u00d2Bw\u00db\u0099\u00b0\u0014\u008b\u0084\u00b2%\u0012\u00b0\u009b\u00c1<\u00150\u00f4\u00b2-\\\u00fbs\u00eb\u0086\u00e5\u00e30[\u00a7\u00c9\u00f1\u0013P9\u001e\u00f30bc\u00e2\u00b3+\u0095{\u00d3\u007f\u00ff'AiDataCollector{e\f\u00a3\u00ee\u0082\u0086\u00ce\u00b1\u00e3%\u001e\u008e\u00c3\u00ab}\u0085tW\u00df\u0017zO\u0015\u0007\u008d\u0007\u001b\u00eb\u00f0N\u00ee\u00cf\u00d8\t\u0010\u00f6m\u00aaW\f\u0095\u00e3\u0097\f\u00b1+WatermarkWidget\u00eeBO\u00aa V\u0090\u00ef\u00a1\r\u00aa\u00e1\u00fbgq).j\u0090\r{'\u0096\u00ff=4.E*\u001cv\u0096\u00c0Z\u00c0\"\"\u0018\u000ev\u009b\u0082\u0082\u009f\u0018\u001f\u00b7\tU-\u00f7\u0094\"\u007fS\u0014\u00d6t0\u00f0\u00f7\u001f\u0018\u00bf)\u008f\u00c2*\u00da\u00b7E\u00ab\u0087\u000f\u0015\u000b\u0012\u0098\u00fe\u00d0:6\u00a7G\u00eb[o\u0018\u00a6E\u00abFunrJ\u00c4\u0002\u00da\u0091\u00fa\u00c4\u00b8\u000ek\u00b3\u00ccv\u00b6\f$\u0017\u0010\n\u001f9\u00f1\u00be/\u00da\u00ca\u00e5\u001d\u00b9\rX\u0091\u00fe\u00b1\u0010;$m\u00c4K]\u00bc=\u00e5\u0083\rHf\u00e1\u00ba&\u0010OS\u001d\u00cb\b.\u009e\u00c4\u0015\u00ad*\u0094Q\u00dey\u009b".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ColorUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00e1\u00c7\u0085\u009au\u00ff\u00ad\u0019k\u00ad\u00db(\u008bI\u00f0$\u0010q\f]\u0083L\u008a\u001b;\u00c8S\u00d4\u0090\u0007O\u00fd\u00e6";
                            var17_6 = "\u00e1\u00c7\u0085\u009au\u00ff\u00ad\u0019k\u00ad\u00db(\u008bI\u00f0$\u0010q\f]\u0083L\u008a\u001b;\u00c8S\u00d4\u0090\u0007O\u00fd\u00e6".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ColorUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ColorUtil.b = var18_3;
                ColorUtil.c = new String[35];
                ColorUtil.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[73];
                var3_13 = 0;
                var4_14 = "\u00d8\r\u00952&E_@\u0006._\u008a\u00cd~\u00eb\u0019\u00c7n\u00c8z\u00d5\u0012\u001c\u00fd\u00ce\u0006\u0098\u00adO\f\u00f8^T#\u009b\u009cW\f[\u000b\u00e4I}T<$f\u00d0\u00beW\u00d7\u0098.$<\u00cdaS'\u00f9\u00c6\u00b9K-,\u00dcG\u00d70\u0090\r\u00c3\u00d8\u0092-\u0014\u00d7\u00cf\u00a4\u0093`\u00ff\u00a0\u0010\u00e2\u00fa\u0084\u00c7\u00cb0G\u00a1\u001a\u0092WI\u00e0\u00f77\u001b\u000f\u00e0\u00c8\u00c8A\u00a4\u0018\u00e7C\u009a\u00ac\u00d6\u00c3\u0001\u00ab\u00ce\u00c7\b\tR\u0082\u00d5%\u00ae\u001cc\u009b\u0002\u00e8\u0002@d\u00aa\u00f7\u0002sr\u00954\u0013\"R\u0097\u00a2\u00d2)\u00f97\u000b`\u0017\u00a0_\u00cb\u00cb0;<%wsI\u0081\u001c\u00e1\u00c6b\u00e7B'\u008cb\u0019\u00bb\u0015\u00c9\u0013\u007f\u0019\u00bd\u00e8\u00b0L*\u009e62\u00d3\u0013\u008f\u009e\u000b\u009aGQ\u00e2r\u00e5\u00050\r\u00f6\u00a1\u00c2u\u0090\u00a8{\u00eb\u00d8s\u00ac&\u00d1\u001e?M^\u00e8\u00ddZM%8\u0006\u00d4\u00d7%\u00e7,S\u00b2\u00c9\u0011H\u00f8\u00bd\u00844=\"\u00de!\u00d4\u00c3\u0002I\u00d9\u00e6z\u00c9\u00165\u0012W\u00f5p\u0010\u008b~E\u00e6nV\u0015\u00dfgVP)g\u00e0\u009be\u00d8PIj\u00ab\u00855\u00e7M\u00b1\u0085\u00c8Y9\u00ce+\u00f4\u00c7\u00f5^BM\u008a\u0089\u0080\u00d8#\u009a-\u0019\u0017\u0011~\u00ba\u009b\u00e3\u00e4\u0000\u00a1\u0011\u00f9\u001a\u001d\u0090\u0000\u0082\u008b\u00f8\u00fa!W\u0005,\u00e2\u00d2\u00ce\u0004\u0099\u0085v\u009c\u0098\u00e2}`Oc\u00d4\u0080\u00e4\u00f5\u00d4\u00e0qj\u001e\u00aa\u00d6e`\u00bf\u0019\u00bb`\u00cb[s1=TD\u00b9j\u0004\u009d\u00b6\u00b9\u001b\u0004\u00c2\u001d\u00c94\u0007\u00d6\u00c0\u00bc\u00e4\u00a8K{\r\u0082A]\u008eB\u00caP\u0018{\u0096h\u00dc.|\\\u0007\u0004\u00fa\u00ce\u00ed\u0005\u00a6\u00e0\u00beo\u00cd\u00cc\u0086\u001a\u00b83\u00a2\u00ce\u00fd\u0091T\u0096\u0096U\u00f4\u00d5\u0004>\u00cc}\u00b87\u00ec\u0098A\u00bc\u00ae\nW&\u00cb\u00b3\u00fan\u0015\u00d2]\u001adx$d\u00bcc\u00c1\u00f9\u00ca?\u00da\u00ef\u00cd\u00df\u00bd\u0018<\u00e5Z\u00920M\u0087\u00d0\u0085\\\u0088W(\u00ee\u00c4^\u0087T*\u00aa\u00b0z*\u0011,0\u0089\u008f<\u008e\u009de\u009c\u009e}>\u00eci<\u00c2\u00ca\u00e1P\u0089\u00ca\u0087.P2\u0097L\u008fx[|\u00f7\u00d18D\u00c2,b\u00fa\u0087\u007fM7\u0016\u00d6\u00e0\u00b2\u0088\u00eav\u0093\u00c2(\u00e9\u0083\u0083\u0086\"\u00ad\u00c7}{\u00ff\u00b9\u00d3=\u00bd\u009f&\u00b8\u00b1\u0082\u0019\u00abm0\u0082\u0089\u00f8";
                var5_15 = "\u00d8\r\u00952&E_@\u0006._\u008a\u00cd~\u00eb\u0019\u00c7n\u00c8z\u00d5\u0012\u001c\u00fd\u00ce\u0006\u0098\u00adO\f\u00f8^T#\u009b\u009cW\f[\u000b\u00e4I}T<$f\u00d0\u00beW\u00d7\u0098.$<\u00cdaS'\u00f9\u00c6\u00b9K-,\u00dcG\u00d70\u0090\r\u00c3\u00d8\u0092-\u0014\u00d7\u00cf\u00a4\u0093`\u00ff\u00a0\u0010\u00e2\u00fa\u0084\u00c7\u00cb0G\u00a1\u001a\u0092WI\u00e0\u00f77\u001b\u000f\u00e0\u00c8\u00c8A\u00a4\u0018\u00e7C\u009a\u00ac\u00d6\u00c3\u0001\u00ab\u00ce\u00c7\b\tR\u0082\u00d5%\u00ae\u001cc\u009b\u0002\u00e8\u0002@d\u00aa\u00f7\u0002sr\u00954\u0013\"R\u0097\u00a2\u00d2)\u00f97\u000b`\u0017\u00a0_\u00cb\u00cb0;<%wsI\u0081\u001c\u00e1\u00c6b\u00e7B'\u008cb\u0019\u00bb\u0015\u00c9\u0013\u007f\u0019\u00bd\u00e8\u00b0L*\u009e62\u00d3\u0013\u008f\u009e\u000b\u009aGQ\u00e2r\u00e5\u00050\r\u00f6\u00a1\u00c2u\u0090\u00a8{\u00eb\u00d8s\u00ac&\u00d1\u001e?M^\u00e8\u00ddZM%8\u0006\u00d4\u00d7%\u00e7,S\u00b2\u00c9\u0011H\u00f8\u00bd\u00844=\"\u00de!\u00d4\u00c3\u0002I\u00d9\u00e6z\u00c9\u00165\u0012W\u00f5p\u0010\u008b~E\u00e6nV\u0015\u00dfgVP)g\u00e0\u009be\u00d8PIj\u00ab\u00855\u00e7M\u00b1\u0085\u00c8Y9\u00ce+\u00f4\u00c7\u00f5^BM\u008a\u0089\u0080\u00d8#\u009a-\u0019\u0017\u0011~\u00ba\u009b\u00e3\u00e4\u0000\u00a1\u0011\u00f9\u001a\u001d\u0090\u0000\u0082\u008b\u00f8\u00fa!W\u0005,\u00e2\u00d2\u00ce\u0004\u0099\u0085v\u009c\u0098\u00e2}`Oc\u00d4\u0080\u00e4\u00f5\u00d4\u00e0qj\u001e\u00aa\u00d6e`\u00bf\u0019\u00bb`\u00cb[s1=TD\u00b9j\u0004\u009d\u00b6\u00b9\u001b\u0004\u00c2\u001d\u00c94\u0007\u00d6\u00c0\u00bc\u00e4\u00a8K{\r\u0082A]\u008eB\u00caP\u0018{\u0096h\u00dc.|\\\u0007\u0004\u00fa\u00ce\u00ed\u0005\u00a6\u00e0\u00beo\u00cd\u00cc\u0086\u001a\u00b83\u00a2\u00ce\u00fd\u0091T\u0096\u0096U\u00f4\u00d5\u0004>\u00cc}\u00b87\u00ec\u0098A\u00bc\u00ae\nW&\u00cb\u00b3\u00fan\u0015\u00d2]\u001adx$d\u00bcc\u00c1\u00f9\u00ca?\u00da\u00ef\u00cd\u00df\u00bd\u0018<\u00e5Z\u00920M\u0087\u00d0\u0085\\\u0088W(\u00ee\u00c4^\u0087T*\u00aa\u00b0z*\u0011,0\u0089\u008f<\u008e\u009de\u009c\u009e}>\u00eci<\u00c2\u00ca\u00e1P\u0089\u00ca\u0087.P2\u0097L\u008fx[|\u00f7\u00d18D\u00c2,b\u00fa\u0087\u007fM7\u0016\u00d6\u00e0\u00b2\u0088\u00eav\u0093\u00c2(\u00e9\u0083\u0083\u0086\"\u00ad\u00c7}{\u00ff\u00b9\u00d3=\u00bd\u009f&\u00b8\u00b1\u0082\u0019\u00abm0\u0082\u0089\u00f8".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00b4gw\u00cb>'#/G\u0015h\u00f7j\u00ad\u00a2\u0089";
                    var5_15 = "\u00b4gw\u00cb>'#/G\u0015h\u00f7j\u00ad\u00a2\u0089".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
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
        ColorUtil.e = var6_12;
        ColorUtil.f = new Integer[73];
        var20 ^ 7761107294302432391L;
        ColorUtil.H = (char)167;
        ColorUtil.n = new ColorUtil();
        ColorUtil.G = new Char2IntArrayMap();
        2917591539435505465L ^ var20;
        ColorUtil.G.put('0', 0);
        368348474750061458L ^ var20;
        1320083871522846644L ^ var20;
        ColorUtil.G.put('1', 170);
        384659354778160177L ^ var20;
        8757672807727838765L ^ var20;
        ColorUtil.G.put('WatermarkWidget', 43520);
        3828374871414260242L ^ var20;
        7383546095848074712L ^ var20;
        ColorUtil.G.put('3', 43690);
        392698278330485567L ^ var20;
        729760165088214025L ^ var20;
        ColorUtil.G.put('4', 0xAA0000);
        397990511082096759L ^ var20;
        4458604519226649069L ^ var20;
        ColorUtil.G.put('5', 0xAA00AA);
        4528751257347031548L ^ var20;
        8742885816597651273L ^ var20;
        ColorUtil.G.put('6', 0xFFAA00);
        6243293918692948374L ^ var20;
        7700697417212444214L ^ var20;
        ColorUtil.G.put('7', 0xAAAAAA);
        6774298028789522402L ^ var20;
        7867214554633252270L ^ var20;
        ColorUtil.G.put('8', 0x555555);
        4249453074999559064L ^ var20;
        2814659443488593378L ^ var20;
        ColorUtil.G.put('9', 0x5555FF);
        1863183821671613569L ^ var20;
        8723582010403159544L ^ var20;
        ColorUtil.G.put('A', 0x55FF55);
        7005010261198191889L ^ var20;
        5324743030872774519L ^ var20;
        ColorUtil.G.put('a', 0x55FF55);
        7986278437803208901L ^ var20;
        8773060060302295377L ^ var20;
        ColorUtil.G.put('B', 0x55FFFF);
        3620849110143088566L ^ var20;
        8039380474216941500L ^ var20;
        ColorUtil.G.put('b', 0x55FFFF);
        145760742997404194L ^ var20;
        9222430261727643120L ^ var20;
        ColorUtil.G.put('C', 0xFF5555);
        2731057318722990540L ^ var20;
        5995831258255902189L ^ var20;
        ColorUtil.G.put('c', 0xFF5555);
        7184425290402741266L ^ var20;
        5485291643829839153L ^ var20;
        ColorUtil.G.put('D', 0xFF55FF);
        1800183682769490010L ^ var20;
        8117231104349208931L ^ var20;
        ColorUtil.G.put('d', 0xFF55FF);
        25556373604266032L ^ var20;
        5039750473704256486L ^ var20;
        ColorUtil.G.put('E', 0xFFFF55);
        8110889651630353436L ^ var20;
        6661896954539052110L ^ var20;
        ColorUtil.G.put('e', 0xFFFF55);
        4799963049254927273L ^ var20;
        3314126478774873334L ^ var20;
        ColorUtil.G.put('F', 0xFFFFFF);
        2437419371223443264L ^ var20;
        1116189616571505632L ^ var20;
        ColorUtil.G.put('f', 0xFFFFFF);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2A;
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
                throw new RuntimeException("su/catlean/ColorUtil", exception);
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
            ColorUtil.c[n11] = ColorUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ColorUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ColorUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x45D2;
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
                throw new RuntimeException("su/catlean/ColorUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ColorUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ColorUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ColorUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ColorUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

