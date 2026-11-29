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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ReflectionUtil02;
import su.catlean.RenderUtil01;
import su.catlean.PanelScreen;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.ClickGuiScreen;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.GuiHost;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.LambdaFn18;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ConfigParser;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiInputDispatcher {
    @NotNull
    public static final GuiInputDispatcher e;
    @NotNull
    private static LambdaFn18 u;
    @NotNull
    private static LambdaFn18 S;
    private static boolean d;
    private static boolean i;
    @NotNull
    private static final List a;
    @NotNull
    private static final ClickGuiState D;
    @NotNull
    private static String Y;
    @Nullable
    private static Function0 Z;
    @NotNull
    private static final String C;
    @NotNull
    private static final String x;
    private static ModuleBase[] l;
    private static final long b;
    private static final String[] c;
    private static final String[] f;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] j;
    private static final Map k;

    private GuiInputDispatcher() {
    }

    public final boolean H() {
        return i;
    }

    public final void O(boolean bl2) {
        i = bl2;
    }

    /*
     * Exception decompiling
     */
    public final void d(long a, @NotNull DrawContext context, int mouseX, int mouseY) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [4[TRYBLOCK]], but top level block is 15[SWITCH]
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
    private final void o(long var1Fixall, DrawContext var3_2, int var4_3, int var5_4, float var6_5, float var7_6, float var8_7, float var9_8) {
        block31: {
            block34: {
                block35: {
                    block33: {
                        block32: {
                            EnumHolder135 = var1Fixall = GuiInputDispatcher.b ^ var1Fixall;
                            Proxy = EnumHolder135 ^ 101856072052816L;
                            var10_9 = (int)(Proxy >>> 48);
                            var11_10 = (int)(Proxy << 16 >>> 48);
                            var12_11 = (int)(Proxy << 32 >>> 32);
                            var13_12 = EnumHolder135 ^ 989633746425L;
                            ShaderManager = EnumHolder135 ^ 32097398459120L;
                            var15_13 = (int)(ShaderManager >>> 32);
                            var16_14 = (int)(ShaderManager << 32 >>> 48);
                            var17_15 = (int)(ShaderManager << 48 >>> 48);
                            var18_16 = EnumHolder135 ^ 2228161612098L;
                            var20_17 = EnumHolder135 ^ 110386597418512L;
                            GuiInputDispatcher.Z = null;
                            var27_18 = ReflectionInterop.a("A", (long)-4309230034936291039L, (long)var1Fixall);
                            try {
                                try {
                                    if (!GuiInputDispatcher.i) break block31;
                                    Internal36 = ReflectionUtil61.K((char)var10_9, (char)var11_10, var12_11);
                                    ReflectionUtil156 = var3_2;
                                    EnumHolder136 = GuiInputDispatcher.Y;
                                    if (!((double)System.currentTimeMillis() % 1000.0 > 500.0)) break block32;
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil157 = "";
                                break block33;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil157 = "_";
                    }
                    ItemUtil10 = EnumHolder136 + ReflectionUtil157;
                    v10 = var6_5 - var8_7 / WatermarkWidget.0f + 6.0f;
                    v11 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(v11, (String)GuiInputDispatcher.a("f", (int)15460, (long)(6827291232820068182L ^ var1Fixall)));
                    var22_19 = RenderUtil.E.e(var20_17, v11, GuiInputDispatcher.D.a());
                    var23_20 = var7_6 + WatermarkWidget.0f;
                    var24_21 = v10;
                    var25_22 = ItemUtil10;
                    var26_23 = ReflectionUtil156;
                    Internal36.o(var18_16, var26_23, var25_22, var24_21, var23_20, var22_19);
                    var28_24 = this.Z(var13_12);
                    try {
                        v12 = var28_24.isEmpty();
                        if (var27_18 == null) break block34;
                        if (v12) break block35;
                    }
                    catch (NumberFormatException v13) {
                        throw new NumberFormatException();
                    }
                    v12 = true;
                    break block34;
                }
                v12 = false;
            }
            if (!v12) break block31;
            v14 = var3_2.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v14, (String)GuiInputDispatcher.a("f", (int)1939, (long)(4204190101994620093L ^ var1Fixall)));
            ReflectionUtil02.M(v14, var6_5 - var8_7 / WatermarkWidget.0f, var7_6 + var9_8 + 4.0f, var8_7, (float)var28_24.size() * 14.0f + 4.0f, 5.0f, var15_13, WatermarkWidget.0f, 0.0f, (char)var16_14, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var17_15, 0.0f, (int)GuiInputDispatcher.b("w", (int)13816, (long)(1145855970844659905L ^ var1Fixall)), null);
            var29_25 = CollectionsKt.withIndex((Iterable)var28_24.entrySet());
            var30_26 = false;
            var31_27 = var29_25.iterator();
            while (var31_27.hasNext()) {
                block44: {
                    block45: {
                        block42: {
                            block41: {
                                block43: {
                                    block40: {
                                        block38: {
                                            block37: {
                                                block39: {
                                                    block36: {
                                                        var33_29 = var32_28 = var31_27.next();
                                                        var34_30 = false;
                                                        var35_31 = var33_29.component1();
                                                        var36_32 = (Map.Entry)var33_29.component2();
                                                        var37_33 = (String)var36_32.getKey();
                                                        var38_34 = (Function0)var36_32.getValue();
                                                        var39_35 = var6_5 - var8_7 / WatermarkWidget.0f + 6.0f;
                                                        var40_36 = var7_6 + var9_8 + 6.0f + 14.0f * (float)var35_31;
                                                        var41_37 = var39_35 - WatermarkWidget.0f;
                                                        var42_38 = var39_35 + var8_7 - 4.0f;
                                                        var43_39 = var4_3;
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var27_18 == null) break block31;
                                                                    v15 = var41_37 == var43_39 ? 0 : (var41_37 < var43_39 ? -1 : 1);
                                                                    v16 = var27_18;
                                                                    if (var1Fixall >= 0L) {
                                                                        if (v16 == null) break block36;
                                                                    }
                                                                    ** GOTO lbl114
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v15 > 0) break block37;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v15 = var43_39 == var42_38 ? 0 : (var43_39 < var42_38 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v19) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v16 = var27_18;
lbl114:
                                                            // WatermarkWidget sources

                                                            if (v16 == null) break block38;
                                                            if (v15 > 0) break block39;
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v15 = (float)true;
                                                        break block38;
                                                    }
                                                    catch (NumberFormatException v21) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v15 = (float)false;
                                                break block38;
                                            }
                                            v15 = (float)false;
                                        }
                                        if (v15 == false) break block45;
                                        var41_37 = var40_36 - WatermarkWidget.0f;
                                        var42_38 = var40_36 + 11.0f;
                                        var43_39 = var5_4;
                                        try {
                                            try {
                                                v22 = (char)(var41_37 == var43_39 ? 0 : (var41_37 < var43_39 ? -1 : 1));
                                                v23 = var27_18;
                                                if (var1Fixall > 0L) {
                                                    if (v23 == null) break block40;
                                                    if (v22 > '\u0000') break block41;
                                                }
                                                ** GOTO lbl160
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            v22 = (char)(var43_39 == var42_38 ? 0 : (var43_39 < var42_38 ? -1 : 1));
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            v23 = var27_18;
lbl160:
                                            // WatermarkWidget sources

                                            if (v23 == null) break block42;
                                            if (v22 > '\u0000') break block43;
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
                                        v22 = '\u0001';
                                        break block42;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v22 = '\u0000';
                                break block42;
                            }
                            v22 = '\u0000';
                        }
                        try {
                            if (var1Fixall <= 0L) break block44;
                            if (v22 != '\u0000') {
                                v28 = var3_2.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v28, (String)GuiInputDispatcher.a("f", (int)4802, (long)(8118655333041623537L ^ var1Fixall)));
                                ReflectionUtil02.M(v28, var39_35 - 4.0f, var40_36, var8_7 - 4.0f, 14.0f, 4.0f, var15_13, WatermarkWidget.0f, 0.0f, (char)var16_14, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var17_15, 0.0f, (int)GuiInputDispatcher.b("w", (int)11329, (long)(4263776123201505658L ^ var1Fixall)), null);
                                GuiInputDispatcher.Z = var38_34;
                            }
                        }
                        catch (NumberFormatException v29) {
                            throw new NumberFormatException();
                        }
                    }
                    v22 = (char)var10_9;
                }
                v30 = ReflectionUtil61.K(v22, (char)var11_10, var12_11);
                v31 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(v31, (String)GuiInputDispatcher.a("f", (int)21244, (long)(1180729934319292869L ^ var1Fixall)));
                v30.o(var18_16, var3_2, var37_33, var39_35, var40_36 + 1.0f, RenderUtil.E.e(var20_17, v31, GuiInputDispatcher.D.a()));
                if (var27_18 != null) continue;
            }
            if (var1Fixall >= 0L) {
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final Map Z(long var1Fixall) {
        block55: {
            block50: {
                block51: {
                    var1Fixall = GuiInputDispatcher.b ^ var1Fixall;
                    var4_2 = new LinkedHashMap<K, V>();
                    var3_3 = ReflectionInterop.a("A", (long)-6518761729585069925L, (long)var1Fixall);
                    try {
                        EnumHolder135 = ((CharSequence)GuiInputDispatcher.Y).length();
                        if (var3_3 == null) break block50;
                        if (EnumHolder135 != 0) break block51;
                    }
                    catch (NumberFormatException Proxy) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = 1;
                    break block50;
                }
                EnumHolder135 = 0;
            }
            try {
                if (EnumHolder135 != 0) {
                    return var4_2;
                }
            }
            catch (NumberFormatException ShaderManager) {
                throw new NumberFormatException();
            }
            var5_4 = null;
            Internal36 = StringsKt.replace$default(GuiInputDispatcher.Y, " ", "-", false, 4, null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(Internal36, (String)GuiInputDispatcher.a("f", (int)27495, (long)(5113803204723821025L ^ var1Fixall)));
            var5_4 = Internal36;
            var6_5 = var5_4;
            var7_6 = 0;
            var8_8 = var6_5.length();
            while (var7_6 < var8_8) {
                block52: {
                    block53: {
                        block54: {
                            var9_10 = var6_5.charAt(var7_6);
                            try {
                                ReflectionUtil156 = var3_3;
                                if (var1Fixall <= 0L) break block52;
                                if (ReflectionUtil156 == null) break block53;
                                if (!StringsKt.contains$default((CharSequence)GuiInputDispatcher.a("f", (int)23681, (long)(5857117625268665861L ^ var1Fixall)), var9_10, false, WatermarkWidget, null)) break block54;
                            }
                            catch (NumberFormatException EnumHolder136) {
                                throw new NumberFormatException();
                            }
                            var5_4 = StringsKt.replace$default(var5_4, var9_10, GuiInputDispatcher.a("f", (int)2669, (long)(4925041311023900899L ^ var1Fixall)).charAt(StringsKt.indexOf$default((CharSequence)GuiInputDispatcher.a("f", (int)7515, (long)(1740857014333489113L ^ var1Fixall)), var9_10, 0, false, (int)GuiInputDispatcher.b("w", (int)9665, (long)(5800295362121998661L ^ var1Fixall)), null)), false, 4, null);
                        }
                        ++var7_6;
                    }
                    ReflectionUtil156 = var3_3;
                }
                if (ReflectionUtil156 != null) continue;
            }
            EnumHolder137 = ConfigParser.w.r().iterator();
            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)GuiInputDispatcher.a("f", (int)25608, (long)(6068765310618584717L ^ var1Fixall)));
            var6_5 = EnumHolder137;
            block33: while (true) {
                ReflectionUtil157 = var6_5.hasNext();
                while (ReflectionUtil157) {
                    block69: {
                        block67: {
                            block68: {
                                block65: {
                                    block66: {
                                        block64: {
                                            block63: {
                                                block61: {
                                                    block62: {
                                                        block56: {
                                                            block57: {
                                                                RenderUtil08 = var6_5.next();
                                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiInputDispatcher.a("f", (int)10442, (long)(5333262731293100615L ^ var1Fixall)));
                                                                var7_7 = (ModuleBase)RenderUtil08;
                                                                try {
                                                                    try {
                                                                        ItemUtil10 = var4_2;
                                                                        v10 = var3_3;
                                                                        if (var1Fixall > 0L) {
                                                                            if (v10 == null) break block55;
                                                                            v10 = var3_3;
                                                                        }
                                                                        if (v10 == null) break block55;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (ItemUtil10.size() >= GuiInputDispatcher.b("w", (int)7422, (long)(2200024591738050686L ^ var1Fixall))) break;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var8_9 = var7_7.B();
                                                                var17_23 = var4_2;
                                                                var9_11 = false;
                                                                var10_14 = var8_9;
                                                                var11_15 = new ArrayList<E>();
                                                                var12_16 = false;
                                                                for (T var14_19 : var10_14) {
                                                                    block58: {
                                                                        block60: {
                                                                            block59: {
                                                                                var15_21 = (SettingBase)var14_19;
                                                                                var16_22 = false;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var1Fixall < 0L) break block56;
                                                                                                v13 = StringsKt.contains$default((CharSequence)var15_21.M(), var5_4, false, WatermarkWidget, null);
                                                                                                if (var3_3 == null) break block57;
                                                                                                if (var3_3 == null) break block58;
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v13) break block59;
                                                                                        }
                                                                                        catch (NumberFormatException v15) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v16 = StringsKt.contains$default((CharSequence)StringsKt.replace$default(var15_21.M(), "-", "", false, 4, null), var5_4, false, WatermarkWidget, null);
                                                                                        if (var3_3 == null) break block58;
                                                                                    }
                                                                                    catch (NumberFormatException v17) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (!v16) break block60;
                                                                                }
                                                                                catch (NumberFormatException v18) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v16 = true;
                                                                            break block58;
                                                                        }
                                                                        v16 = false;
                                                                    }
                                                                    if (!v16) continue;
                                                                    var11_15.add(var14_19);
                                                                    if (var3_3 != null) continue;
                                                                    break;
                                                                }
                                                                var8_9 = (List)var11_15;
                                                                var9_11 = false;
                                                                var10_14 = var8_9;
                                                                var11_15 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var8_9, (int)GuiInputDispatcher.b("w", (int)291, (long)(7447014439451231652L ^ var1Fixall))));
                                                                if (var1Fixall < 0L) break block56;
                                                                v13 = false;
                                                            }
                                                            var12_16 = v13;
                                                        }
                                                        block36: for (T var14_19 : var10_14) {
                                                            var15_21 = (SettingBase)var14_19;
                                                            var18_24 = var11_15;
                                                            var16_22 = false;
                                                            try {
                                                                v19 = var7_7;
                                                                if (var1Fixall < 0L) break block61;
                                                                var18_24.add(TuplesKt.AutoArmor(v19.g() + (String)GuiInputDispatcher.a("f", (int)22350, (long)(619515515023914433L ^ var1Fixall)) + var15_21.m(), (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, l(su.catlean.ModuleBase ), ()Lkotlin/Unit;)((ModuleBase)var7_7)));
                                                                while (var3_3 != null) {
                                                                    if (var3_3 != null) continue block36;
                                                                    if (var1Fixall <= 0L) continue;
                                                                    break block36;
                                                                }
                                                                break block62;
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        MapsKt.putAll(var17_23, (List)var11_15);
                                                    }
                                                    v19 = var7_7;
                                                }
                                                var9_12 = v19.z();
                                                var10_13 = false;
                                                block38: for (Object v21 : var9_12) {
                                                    block39: while (true) {
                                                        v22 = var12_17 = v21;
                                                        do {
                                                            var13_18 = v22;
                                                            var14_20 = false;
                                                            if (!StringsKt.contains$default((CharSequence)var13_18, var5_4, false, WatermarkWidget, null)) continue block38;
                                                            v21 = var12_17;
                                                            if (var1Fixall <= 0L) continue block39;
                                                        } while (var3_3 == null);
                                                        break;
                                                    }
                                                    break block63;
                                                }
                                                v21 = null;
                                            }
                                            var8_9 = v21;
                                            try {
                                                try {
                                                    v23 = var7_7.D();
                                                    v24 = var3_3;
                                                    if (var1Fixall >= 0L) {
                                                        if (v24 == null) break block64;
                                                        if (StringsKt.contains$default((CharSequence)v23, var5_4, false, WatermarkWidget, null)) break block65;
                                                    }
                                                    ** GOTO lbl203
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw new NumberFormatException();
                                                }
                                                v23 = var8_9;
                                            }
                                            catch (NumberFormatException v26) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v24 = var3_3;
lbl203:
                                                // WatermarkWidget sources

                                                if (v24 == null) break block66;
                                                if (v23 != null) break block65;
                                            }
                                            catch (NumberFormatException v27) {
                                                throw new NumberFormatException();
                                            }
                                            v23 = StringsKt.replace$default(var7_7.D(), "-", "", false, 4, null);
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil157 = StringsKt.contains$default((CharSequence)v23, var5_4, false, WatermarkWidget, null);
                                    if (var3_3 == null) continue;
                                    if (!ReflectionUtil157) continue block33;
                                }
                                try {
                                    try {
                                        v29 = var4_2;
                                        v30 = var8_9;
                                        if (var3_3 == null) break block67;
                                        if (v30 != null) break block68;
                                    }
                                    catch (NumberFormatException v31) {
                                        throw new NumberFormatException();
                                    }
                                    v32 = var7_7.g();
                                    break block69;
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                            }
                            v30 = var7_7.g();
                        }
                        v32 = (String)v30 + (String)GuiInputDispatcher.a("f", (int)2005, (long)(3896244575030584658L ^ var1Fixall)) + (String)var8_9 + ")";
                    }
                    v29.put(v32, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Z(su.catlean.ModuleBase ), ()Lkotlin/Unit;)((ModuleBase)var7_7));
                    if (var3_3 != null) continue block33;
                }
                if (var1Fixall >= 0L) break;
            }
            ItemUtil10 = var4_2;
        }
        return ItemUtil10;
    }

    /*
     * Exception decompiling
     */
    public final boolean u(double mouseX, double mouseY, int button, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [40[WHILELOOP], 41[DOLOOP]], but top level block is 15[TRYBLOCK]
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

    public final void S(int a10, int a11, double mouseX, int a12, double mouseY, int button) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x6E498B2C748BL;
        try {
            if (d) {
                GuiHost.v.h(mouseX, l11, mouseY, button);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void N(long a, int keyCode, int scanCode, int modifiers) {
        block41: {
            block39: {
                block37: {
                    block38: {
                        block33: {
                            block34: {
                                block35: {
                                    block36: {
                                        EnumHolder135 = a = GuiInputDispatcher.b ^ a;
                                        var6_5 = EnumHolder135 ^ 108722153258815L;
                                        Proxy = EnumHolder135 ^ 23712349284867L;
                                        var8_6 = (int)(Proxy >>> 32);
                                        var9_7 = (int)(Proxy << 32 >>> 40);
                                        var10_8 = (int)(Proxy << 56 >>> 56);
                                        var11_9 = ReflectionInterop.a("A", (long)6782609621864626995L, (long)a);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            ShaderManager = keyCode;
                                                            if (var11_9 == null) break block33;
                                                            if (ShaderManager != GuiInputDispatcher.b("w", (int)30443, (long)(5172687572455262662L ^ a))) break block34;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ShaderManager = (int)RenderUtil01.O((int)GuiInputDispatcher.b("w", (int)19724, (long)(4925455095405457954L ^ a)), var6_5);
                                                        ReflectionUtil156 = var11_9;
                                                        if (a >= 0L) {
                                                            if (ReflectionUtil156 == null) break block33;
                                                        }
                                                        ** GOTO lbl66
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (ShaderManager == 0) break block34;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil157 = GuiInputDispatcher.i;
                                                if (var11_9 == null) break block35;
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                            if (ReflectionUtil157) break block36;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = true;
                                        break block35;
                                    }
                                    ReflectionUtil157 = false;
                                }
                                GuiInputDispatcher.i = ReflectionUtil157;
                            }
                            ShaderManager = (int)GuiInputDispatcher.i;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        ReflectionUtil156 = var11_9;
lbl66:
                                        // WatermarkWidget sources

                                        if (ReflectionUtil156 == null) break block37;
                                        if (ShaderManager == 0) break block38;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    ShaderManager = keyCode;
                                    v11 = var11_9;
                                    if (a > 0L) {
                                        if (v11 == null) break block37;
                                    }
                                    ** GOTO lbl104
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                if (ShaderManager != GuiInputDispatcher.b("w", (int)6702, (long)(5449103282134607108L ^ a))) break block38;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                            GuiInputDispatcher.i = false;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    ShaderManager = (int)GuiInputDispatcher.i;
                }
                try {
                    block40: {
                        try {
                            try {
                                try {
                                    try {
                                        v11 = var11_9;
lbl104:
                                        // WatermarkWidget sources

                                        if (v11 == null) break block39;
                                        if (ShaderManager == 0) break block40;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                    ShaderManager = keyCode;
                                    if (a <= 0L || var11_9 == null) break block39;
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                                if (a < 0L) break block39;
                                if (ShaderManager != GuiInputDispatcher.b("w", (int)16582, (long)(335336321566261218L ^ a))) break block40;
                            }
                            catch (NumberFormatException v17) {
                                throw new NumberFormatException();
                            }
                            GuiInputDispatcher.Y = StringsKt.dropLast(GuiInputDispatcher.Y, 1);
                            if (var11_9 != null) break block41;
                        }
                        catch (NumberFormatException v18) {
                            throw new NumberFormatException();
                        }
                    }
                    ShaderManager = (int)GuiInputDispatcher.d;
                }
                catch (NumberFormatException v19) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ShaderManager != 0) {
                    GuiHost.v.Z(keyCode, scanCode, modifiers, var8_6, var9_7, (byte)var10_8);
                }
            }
            catch (NumberFormatException v20) {
                throw new NumberFormatException();
            }
        }
    }

    public final void o(long a10, char chr) {
        block15: {
            int n10;
            int n11;
            long l10;
            block13: {
                long l11 = (a10 = b ^ a10) ^ 0x621A261009EFL;
                l10 = l11 >>> 16;
                n11 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)1427593946071987932L, (long)a10);
                try {
                    block14: {
                        try {
                            try {
                                try {
                                    try {
                                        n10 = i;
                                        if (callSite == null) break block13;
                                        if (n10 == 0) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = Y.length();
                                    if (a10 < 0L || callSite == null) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (a10 < 0L) break block13;
                                if (n10 >= GuiInputDispatcher.b("w", (int)31786, (long)(0x7DC6018F45604EE0L ^ a10))) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Y = Y + chr;
                            if (callSite != null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = d;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != 0) {
                    GuiHost.v.w(l10, chr, (char)n11);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final boolean e(double mX, double mY, double amount, short a10, int a11, int a12) {
        boolean bl2;
        block4: {
            block5: {
                long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
                long l11 = l10 ^ 0x5BFEC85735BL;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 48);
                int n12 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-4227562420112809913L, (long)l10);
                try {
                    try {
                        bl2 = d;
                        if (callSite == null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return GuiHost.v.Z(mX, mY, (short)n10, amount, (short)n11, n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final Unit Y() {
        long l10 = b ^ 0x63C63FB9528DL;
        long l11 = l10 ^ 0xEC9D980D417L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).setScreen((Screen)ClickGuiScreen.D);
        return Unit.INSTANCE;
    }

    private static final Unit B() {
        long l10 = b ^ 0x7920FAE4B4D7L;
        long l11 = l10 ^ 0x142F1CDD324DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).setScreen((Screen)PanelScreen.w);
        return Unit.INSTANCE;
    }

    private static final Unit y() {
        long l10 = b ^ 0x6E7ED4FF4BE3L;
        long l11 = l10 ^ 0x37132C6CD79L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).setScreen((Screen)WidgetEditorScreen.Q);
        return Unit.INSTANCE;
    }

    private static final Unit P() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x64B87A77769BL;
                String string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                try {
                    bl2 = d;
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        d = bl2;
        return Unit.INSTANCE;
    }

    private static final Unit s() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x19F564E8144AL;
                String string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                try {
                    bl2 = i;
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        i = bl2;
        Y = "";
        return Unit.INSTANCE;
    }

    private static final Unit l(ModuleBase k92) {
        long l10 = b ^ 0x63F9095E180BL;
        long l11 = l10 ^ 0x56BF3CAB8981L;
        long l12 = l11 >>> 16;
        int n10 = (int)(l11 << 48 >>> 48);
        ClickGuiScreen.D.x(k92, l12, (short)n10);
        return Unit.INSTANCE;
    }

    private static final Unit Z(ModuleBase k92) {
        long l10 = b ^ 0x7ED2F203BCA1L;
        long l11 = l10 ^ 0x7025A0E36676L;
        ClickGuiScreen.D.b(l11, k92);
        return Unit.INSTANCE;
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
                            GuiInputDispatcher.b = KeyCombiner.a(8909068354530316382L, 1557100630699644587L, MethodHandles.lookup().lookupClass()).a(86175363392845L);
                            EnumHolder135 = var27 = GuiInputDispatcher.b ^ 10096940944216L;
                            Proxy = EnumHolder135 ^ 97212243496867L;
                            var29Fixall = (int)(Proxy >>> 48);
                            var30_2 = Proxy << 16 >>> 16;
                            ShaderManager = EnumHolder135 ^ 112485511517117L;
                            var32_3 = (int)(ShaderManager >>> 48);
                            var33_4 = (int)(ShaderManager << 16 >>> 48);
                            var34_5 = (int)(ShaderManager << 32 >>> 32);
                            GuiInputDispatcher.g = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-105587062327942523L, (long)var27);
                            var18_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Internal36 = SecretKeyFactory.getInstance("DES");
                            ReflectionUtil156 = new byte[8];
                            EnumHolder136 = ReflectionUtil156;
                            ReflectionUtil156[0] = (byte)(var27 >>> 56);
                            for (var19_7 = 1; var19_7 < 8; ++var19_7) {
                                EnumHolder136 = EnumHolder136;
                                EnumHolder136[var19_7] = (byte)(var27 << var19_7 * 8 >>> 56);
                            }
                            var18_6.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                            var25_8 = new String[22];
                            var23_9 = 0;
                            var22_10 = "\u0018\u0018\u0086\u0081\u0014c\u00d7\u00f2\u0006\u00ae\u00bf5\u00e3\u0019\u00f4\u00e9h\u00b3\u0010\u00c2\u00d0\u00c7\u00a3\u00fe\u0002\u00c9\u00c7E\u00c4K\u001c\u0082K\u00bd\u0099\u000e\u00bf\u0092\u0003\u00d0\u00aar\u0000\u00d1\u00ac\u00f5\u00b5\u0099\u00b7\u00e6\u009d\u00af\u00cdw&\u00b6\u00f6t\u00a1\u00e6oU\"\u00f5\u0001\u00a69\u00adZ6\u008b\u009fQ3\\\u008f\u008b\u000b\u00fd\u00b5\u00b0V\u00e9;\u00f0m\u00e06\u009f\u0093\u00d2w\u00c1\u00fc-\u00cf+N]$\u00cch[\u00b0 \u00d7\u009a\u0087> \u00b2\u0097\u00a3\\\u00aa\u00e6\u00fc\u008a\u0002@\u00f8s\u00e16\u00b5\u001dc?b\u00ca44\u001fe\u00fc\u00f6+(\u0012\u00f6\u00a1H{}\u00b12\u00b7\u00f9\u00db\u00feF\u00a9\u0086\u00c4\u0014\u009c\u00a4\b\u000fGt%\u008d\u00c3|\u00c2\u008bE\u00a0\u007f\u00ebk$\u00fe\u00ec\u00c0\u00d8\u00a1\u0010_#f7X2\u0098\u00d0\"\u0089\u0005?\u00bdsb\u0083@P\u0086n\u0093\u008d\u00d9\u00f8\u0003\u00b5nT3\f\u00aaE\u00ba\u0097\u00ff7zN\u00e4\u00cd\u0092\u00d7\u0011d\u00fa\u00d9%\u007fK\u00f7eV&\u0018\u000f\u00e8i\u000b\u00d5\u0085:*\u00f7\u00fd'\u0005\u0098\u008d\u00da\u0082\u009d=\u0096\u009f\u00e2\u00b1T\u00e0\u00e4\u0007M\u0010\u0017c\u0007\u00a9L\u0014s\u00f1\"\u0089\u000f\u0083\u00c6\u009a\u00c8\u00a5p=\u00fa\u00deu@M9R\u0002\u00e5\u00c8yE!\u00f4\u00fc\u00f0\u00c7\u008a\u000eg|\u0007\u00a4\OBFSTR\u00f6U\u00c8\u00deZ\u0015O;\u00fa\u00a1\u00c2\u00199\u008f\u000bHx\u009a^\u00c9\u00bc\u009b\u001be\u00ea?c\u00d3\t\u00c4\u00fb\u00d4\u00f1\u0000\u00c0\u00eb69\u00bar(a\u0010\u00f6`r\u00bd\u00f5U\u00a8\u0013/#\u00ac\f\u0085A\u00db\u0088O\u0012\rhB\u00c1\u00fb\u00a9\u00b6\u00fd\u00e4\u00c43A\u00a5\u00a0<\u0084\u0084\u0088\u00c2@F~\u00ac\u0016\u00cb\u0010\u00fffY\u0012\u00a5H%\u00e2\u0085\u00dd\u00ed\u00f3\u0014s\u00fb\u00ad\u0010\u0011z\u00dd\u0002\u009c-\u00ca?\u00dc\u0014|\u00d9\u00ce\u00c1\u00a4u \u0015P\u0003S\u00a0w\u0016=\u00a8rF\u00c9$\u008e`c\u00d0\u001e\u0097+\u0019+,=',\u0094j\u008e\u00b3[\u00b1@Ln\u00abL+\u00bfPM1C\u0083\u0093\u008f(\u00b9W\u00f6kDh\u00c5\u00cb6\u00c36\u001f\u00f2\u00b9D\u009b0-\u0084;F\u00d1\u00d0b\u0003\u00c0\u001e\u00c3\u00ba\u00fa\u00c2z\u0082\u009ae7\u00b0\u0014$\u00f7\u00ce\u00cd\u00e1\u0081=\u00bbuR\u00c9L\u0010t\u0015J\n+Aa~J\u0004\u0015\u00d0\u00c8f\u00ae%\u00107;H\u00f8\u00ca1\u00f4\u00e2\u0094\u00feR\u00c4\u00ffEc\u00d6 \u00c3\u0086\u008b\u0099\u00b04m\u00a05N\u0082y\u0013\u0085.\u00fd\u000ecJ\u00ba(\u0011\u0018\u0018O<\u000f/\u00c7\u0007\u00d1\u0011\u0010\u008e\u00ebF\u0085\u00f02\u0091Q\u000e\u00c0\u0005\r\u008d\u0081<\u001c\u0010\u0014\u00934\u00b9u\u008c\u00d6J>\u00dd\u00d01\u007f\u00f7\u00d72 \u00848;\u00140\u00c0\u0019x\"\u0090\u0081\u00ff\u0010'\u0083\\\u0095Rmx\u0005\u009d\u00bc_\u0090\u00f6|\u00b9\u0080`d\u00c5\u0010\u00bb9\u008f\u00b8\"{~\u00c9\u00ca\u0086\u00abD\u00ee7y.\u0010\u00a0wpn\u008b+\u00d9[\u00eeV\u00c1>\u008c\u009c\u00b1\u00b6\u0010\u001f!\u0084\u00cc\u00bf\u00ef+\u0091)4u\u000fQ\u00e9\u008d\u0088";
                            var24_11 = "\u0018\u0018\u0086\u0081\u0014c\u00d7\u00f2\u0006\u00ae\u00bf5\u00e3\u0019\u00f4\u00e9h\u00b3\u0010\u00c2\u00d0\u00c7\u00a3\u00fe\u0002\u00c9\u00c7E\u00c4K\u001c\u0082K\u00bd\u0099\u000e\u00bf\u0092\u0003\u00d0\u00aar\u0000\u00d1\u00ac\u00f5\u00b5\u0099\u00b7\u00e6\u009d\u00af\u00cdw&\u00b6\u00f6t\u00a1\u00e6oU\"\u00f5\u0001\u00a69\u00adZ6\u008b\u009fQ3\\\u008f\u008b\u000b\u00fd\u00b5\u00b0V\u00e9;\u00f0m\u00e06\u009f\u0093\u00d2w\u00c1\u00fc-\u00cf+N]$\u00cch[\u00b0 \u00d7\u009a\u0087> \u00b2\u0097\u00a3\\\u00aa\u00e6\u00fc\u008a\u0002@\u00f8s\u00e16\u00b5\u001dc?b\u00ca44\u001fe\u00fc\u00f6+(\u0012\u00f6\u00a1H{}\u00b12\u00b7\u00f9\u00db\u00feF\u00a9\u0086\u00c4\u0014\u009c\u00a4\b\u000fGt%\u008d\u00c3|\u00c2\u008bE\u00a0\u007f\u00ebk$\u00fe\u00ec\u00c0\u00d8\u00a1\u0010_#f7X2\u0098\u00d0\"\u0089\u0005?\u00bdsb\u0083@P\u0086n\u0093\u008d\u00d9\u00f8\u0003\u00b5nT3\f\u00aaE\u00ba\u0097\u00ff7zN\u00e4\u00cd\u0092\u00d7\u0011d\u00fa\u00d9%\u007fK\u00f7eV&\u0018\u000f\u00e8i\u000b\u00d5\u0085:*\u00f7\u00fd'\u0005\u0098\u008d\u00da\u0082\u009d=\u0096\u009f\u00e2\u00b1T\u00e0\u00e4\u0007M\u0010\u0017c\u0007\u00a9L\u0014s\u00f1\"\u0089\u000f\u0083\u00c6\u009a\u00c8\u00a5p=\u00fa\u00deu@M9R\u0002\u00e5\u00c8yE!\u00f4\u00fc\u00f0\u00c7\u008a\u000eg|\u0007\u00a4\OBFSTR\u00f6U\u00c8\u00deZ\u0015O;\u00fa\u00a1\u00c2\u00199\u008f\u000bHx\u009a^\u00c9\u00bc\u009b\u001be\u00ea?c\u00d3\t\u00c4\u00fb\u00d4\u00f1\u0000\u00c0\u00eb69\u00bar(a\u0010\u00f6`r\u00bd\u00f5U\u00a8\u0013/#\u00ac\f\u0085A\u00db\u0088O\u0012\rhB\u00c1\u00fb\u00a9\u00b6\u00fd\u00e4\u00c43A\u00a5\u00a0<\u0084\u0084\u0088\u00c2@F~\u00ac\u0016\u00cb\u0010\u00fffY\u0012\u00a5H%\u00e2\u0085\u00dd\u00ed\u00f3\u0014s\u00fb\u00ad\u0010\u0011z\u00dd\u0002\u009c-\u00ca?\u00dc\u0014|\u00d9\u00ce\u00c1\u00a4u \u0015P\u0003S\u00a0w\u0016=\u00a8rF\u00c9$\u008e`c\u00d0\u001e\u0097+\u0019+,=',\u0094j\u008e\u00b3[\u00b1@Ln\u00abL+\u00bfPM1C\u0083\u0093\u008f(\u00b9W\u00f6kDh\u00c5\u00cb6\u00c36\u001f\u00f2\u00b9D\u009b0-\u0084;F\u00d1\u00d0b\u0003\u00c0\u001e\u00c3\u00ba\u00fa\u00c2z\u0082\u009ae7\u00b0\u0014$\u00f7\u00ce\u00cd\u00e1\u0081=\u00bbuR\u00c9L\u0010t\u0015J\n+Aa~J\u0004\u0015\u00d0\u00c8f\u00ae%\u00107;H\u00f8\u00ca1\u00f4\u00e2\u0094\u00feR\u00c4\u00ffEc\u00d6 \u00c3\u0086\u008b\u0099\u00b04m\u00a05N\u0082y\u0013\u0085.\u00fd\u000ecJ\u00ba(\u0011\u0018\u0018O<\u000f/\u00c7\u0007\u00d1\u0011\u0010\u008e\u00ebF\u0085\u00f02\u0091Q\u000e\u00c0\u0005\r\u008d\u0081<\u001c\u0010\u0014\u00934\u00b9u\u008c\u00d6J>\u00dd\u00d01\u007f\u00f7\u00d72 \u00848;\u00140\u00c0\u0019x\"\u0090\u0081\u00ff\u0010'\u0083\\\u0095Rmx\u0005\u009d\u00bc_\u0090\u00f6|\u00b9\u0080`d\u00c5\u0010\u00bb9\u008f\u00b8\"{~\u00c9\u00ca\u0086\u00abD\u00ee7y.\u0010\u00a0wpn\u008b+\u00d9[\u00eeV\u00c1>\u008c\u009c\u00b1\u00b6\u0010\u001f!\u0084\u00cc\u00bf\u00ef+\u0091)4u\u000fQ\u00e9\u008d\u0088".length();
                            var21_12 = 104;
                            var20_13 = -1;
lbl31:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var20_13;
                                ReflectionUtil157 = var22_10.substring(EnumHolder137, EnumHolder137 + var21_12);
                                RenderUtil08 = -1;
                                break block20;
                                break;
                            }
lbl36:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = GuiInputDispatcher.a(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                var22_10 = "5 \u0016C\u00d7\r\u00ad\u0017TQ\u001f\u00eb\u00c8W.\u0095p\u00c3A\u00ee\u00b0W\u00cd\u00ff\u0085\u00dd\u00d9\u00e9s\b\u00ba\u0091\u00cft2Y\u0091\u008b\u00e9\u0080\u001c\u0089'\u009cu\u00c0H\u00b8\u00a7$#k\bQ\u00cct\u00afz\u00cb\n\u00ac-\u00a3\u00b7,\u0080dY[\\|\u00aa{\u00fb:L\u00e6@\u00d8[\u0090vU,\u00c3\u008c2\u0006\u0085\u00f5S\n\u00a3pf+a\u0000\u00ac\u00a7\u008c[\u0006\u00d9e\u007f\u00a0\u0012\u0083&I\u00f7\u00b4\u00db\u0017Y\u00b4\u00c4:\u009f:G\u00e8\u0092\u0012{\u00fe9z";
                                var24_11 = "5 \u0016C\u00d7\r\u00ad\u0017TQ\u001f\u00eb\u00c8W.\u0095p\u00c3A\u00ee\u00b0W\u00cd\u00ff\u0085\u00dd\u00d9\u00e9s\b\u00ba\u0091\u00cft2Y\u0091\u008b\u00e9\u0080\u001c\u0089'\u009cu\u00c0H\u00b8\u00a7$#k\bQ\u00cct\u00afz\u00cb\n\u00ac-\u00a3\u00b7,\u0080dY[\\|\u00aa{\u00fb:L\u00e6@\u00d8[\u0090vU,\u00c3\u008c2\u0006\u0085\u00f5S\n\u00a3pf+a\u0000\u00ac\u00a7\u008c[\u0006\u00d9e\u007f\u00a0\u0012\u0083&I\u00f7\u00b4\u00db\u0017Y\u00b4\u00c4:\u009f:G\u00e8\u0092\u0012{\u00fe9z".length();
                                var21_12 = 16;
                                var20_13 = -1;
lbl45:
                                // WatermarkWidget sources

                                while (true) {
                                    ItemUtil10 = ++var20_13;
                                    ReflectionUtil157 = var22_10.substring(ItemUtil10, ItemUtil10 + var21_12);
                                    RenderUtil08 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl50:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = GuiInputDispatcher.a(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_14 = var18_6.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                        switch (RenderUtil08) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl62:
                            // 1 sources

                            ** continue;
                        }
                    }
                    GuiInputDispatcher.c = var25_8;
                    GuiInputDispatcher.f = new String[22];
                    6720939664591311985L ^ var27;
                    GuiInputDispatcher.C = "qwertyuiop[]asdfghjkl;'zxcvbnm,.";
                    831632253124194592L ^ var27;
                    GuiInputDispatcher.x = "\u0439\u0446\u0443\u043a\u0435\u043d\u0433\u0448\u0449\u0437\u0445\u044a\u0444\u044b\u0432\u0430\u043f\u0440\u043e\u043b\u0434\u0436\u044d\u044f\u0447\u0441\u043c\u0438\u0442\u044c\u0431\u044e";
                    GuiInputDispatcher.k = new HashMap<K, V>(13);
                    var7_15 = Cipher.getInstance("DES/CBC/NoPadding");
                    v10 = SecretKeyFactory.getInstance("DES");
                    v11 = new byte[8];
                    v12 = v11;
                    v11[0] = (byte)(var27 >>> 56);
                    for (var8_16 = 1; var8_16 < 8; ++var8_16) {
                        v12 = v12;
                        v12[var8_16] = (byte)(var27 << var8_16 * 8 >>> 56);
                    }
                    var7_15.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                    var13_17 = new long[10];
                    var10_18 = 0;
                    var11_19 = "\u00bc;l\u000bEi \u0089\u00cd\u007f^\u00d1-&m\u00ec\u00fe\u009b\u00fe\u00e6iD\u00ab\u00a9\u000eb1\u00f8\u0015\u001d\u00fb\u001d\u00d5X\u00db\u0086j\u00f8\u0015z&V\u00f6\u0007\u00ec\u008e4\u00a9\u00c2\u0082\u00c6\u00b9Z\u00a7\u009e\u0011\u00c1\u001f\fj\u00d8\u00e84j";
                    var12_20 = "\u00bc;l\u000bEi \u0089\u00cd\u007f^\u00d1-&m\u00ec\u00fe\u009b\u00fe\u00e6iD\u00ab\u00a9\u000eb1\u00f8\u0015\u001d\u00fb\u001d\u00d5X\u00db\u0086j\u00f8\u0015z&V\u00f6\u0007\u00ec\u008e4\u00a9\u00c2\u0082\u00c6\u00b9Z\u00a7\u009e\u0011\u00c1\u001f\fj\u00d8\u00e84j".length();
                    var9_21 = 0;
                    while (true) {
                        var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                        v13 = var13_17;
                        v14 = var10_18++;
                        v15 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                        v16 = -1;
                        break block22;
                        break;
                    }
lbl97:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_21 < var12_20) ** continue;
                        var11_19 = "\u00ee8U\u0016[\u0007\u00d4 6\u00f6\u00f7\u00bb3\u000e\u00a6\u00ef";
                        var12_20 = "\u00ee8U\u0016[\u0007\u00d4 6\u00f6\u00f7\u00bb3\u000e\u00a6\u00ef".length();
                        var9_21 = 0;
                        while (true) {
                            var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                            v13 = var13_17;
                            v14 = var10_18++;
                            v15 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                            v16 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl110:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_21 < var12_20) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_23 = v15;
                var17_24 = var7_15.doFinal(new byte[]{(byte)(var15_23 >>> 56), (byte)(var15_23 >>> 48), (byte)(var15_23 >>> 40), (byte)(var15_23 >>> 32), (byte)(var15_23 >>> 24), (byte)(var15_23 >>> 16), (byte)(var15_23 >>> 8), (byte)var15_23});
                v17 = ((long)var17_24[0] & 255L) << 56 | ((long)var17_24[1] & 255L) << 48 | ((long)var17_24[WatermarkWidget] & 255L) << 40 | ((long)var17_24[3] & 255L) << 32 | ((long)var17_24[4] & 255L) << 24 | ((long)var17_24[5] & 255L) << 16 | ((long)var17_24[6] & 255L) << 8 | (long)var17_24[7] & 255L;
                switch (v16) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl123:
                    // 1 sources

                    ** continue;
                }
            }
            GuiInputDispatcher.h = var13_17;
            GuiInputDispatcher.j = new Integer[10];
            var2_25 = Cipher.getInstance("DES/CBC/NoPadding");
            v18 = SecretKeyFactory.getInstance("DES");
            v19 = new byte[8];
            v20 = v19;
            v19[0] = (byte)(var27 >>> 56);
            for (var3_26 = 1; var3_26 < 8; ++var3_26) {
                v20 = v20;
                v20[var3_26] = (byte)(var27 << var3_26 * 8 >>> 56);
            }
            break block24;
lbl137:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_25.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
        var4_28 = -4886157624294960480L;
        var6_29 = var2_25.doFinal(new byte[]{(byte)(var4_28 >>> 56), (byte)(var4_28 >>> 48), (byte)(var4_28 >>> 40), (byte)(var4_28 >>> 32), (byte)(var4_28 >>> 24), (byte)(var4_28 >>> 16), (byte)(var4_28 >>> 8), (byte)var4_28});
        ** while (true)
        var0_27 = ((long)var6_29[0] & 255L) << 56 | ((long)var6_29[1] & 255L) << 48 | ((long)var6_29[WatermarkWidget] & 255L) << 40 | ((long)var6_29[3] & 255L) << 32 | ((long)var6_29[4] & 255L) << 24 | ((long)var6_29[5] & 255L) << 16 | ((long)var6_29[6] & 255L) << 8 | (long)var6_29[7] & 255L;
        GuiInputDispatcher.e = new GuiInputDispatcher();
        GuiInputDispatcher.D = new ClickGuiState(Easing.OUT_EXPO, var0_27, (short)var32_3, (short)var33_4, var34_5);
        GuiInputDispatcher.Y = "";
        var35_30 = new LambdaFn18[5];
        7878792466976118605L ^ var27;
        var35_30[0] = new LambdaFn18(0.0f, "UI", null, (char)var29Fixall, var30_2, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Lkotlin/Unit;)(), 4, null);
        1668065017220277041L ^ var27;
        var35_30[1] = new LambdaFn18(44.0f, "Windows", null, (char)var29Fixall, var30_2, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, B(), ()Lkotlin/Unit;)(), 4, null);
        7766656482403973279L ^ var27;
        var35_30[WatermarkWidget] = new LambdaFn18(88.0f, "Hud", null, (char)var29Fixall, var30_2, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Lkotlin/Unit;)(), 4, null);
        226104020632469271L ^ var27;
        var35_30[3] = new LambdaFn18(132.0f, "Theme", null, (char)var29Fixall, var30_2, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Lkotlin/Unit;)(), 4, null);
        2804747962172615038L ^ var27;
        var35_30[4] = new LambdaFn18(176.0f, "Search", null, (char)var29Fixall, var30_2, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Lkotlin/Unit;)(), 4, null);
        GuiInputDispatcher.a = CollectionsKt.mutableListOf(var35_30);
        GuiInputDispatcher.u = (LambdaFn18)GuiInputDispatcher.a.get(0);
        GuiInputDispatcher.S = GuiInputDispatcher.u;
    }

    public static void O(ModuleBase[] k9Array) {
        l = k9Array;
    }

    public static ModuleBase[] q() {
        return l;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6BB;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiInputDispatcher", exception);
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
            GuiInputDispatcher.f[n11] = GuiInputDispatcher.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiInputDispatcher.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiInputDispatcher" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x20BA;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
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
                throw new RuntimeException("su/catlean/GuiInputDispatcher", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiInputDispatcher.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiInputDispatcher.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiInputDispatcher" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiInputDispatcher.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiInputDispatcher.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

