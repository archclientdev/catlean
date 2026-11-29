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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil23 {
    @NotNull
    private final SettingBase z;
    private float E;
    private float u;
    private final int t;
    private boolean p;
    @NotNull
    private String C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public GuiUtil23(@NotNull SettingBase setting, float x10, float y10, long a10, int index) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil23.a("t", (int)3986, (long)(0x477684B1DDAC174DL ^ a10))));
        this.z = setting;
        this.E = x10;
        this.u = y10;
        this.t = index;
        this.C = "-";
    }

    @NotNull
    public final SettingBase G() {
        return this.z;
    }

    public final float N() {
        return this.E;
    }

    public final void K(float f10) {
        this.E = f10;
    }

    public final float F() {
        return this.u;
    }

    public final void v(float f10) {
        this.u = f10;
    }

    public final int q() {
        return this.t;
    }

    public final void g(@Nullable Matrix3x2fStack m10, @NotNull DrawContext context, long a10) {
        float f10;
        Color color;
        RenderUtil gk2;
        float f11;
        float f12;
        String string;
        DrawContext drawContext;
        LambdaFn10 fc2;
        long l10;
        long l11;
        block8: {
            int n10;
            block6: {
                block7: {
                    long l12 = a10 = a ^ a10;
                    long l13 = l12 ^ 0x481009F47AD0L;
                    long l14 = l12 ^ 0x61A7D99C9F85L;
                    int n11 = (int)(l14 >>> 32);
                    int n12 = (int)(l14 << 32 >>> 48);
                    int n13 = (int)(l14 << 48 >>> 48);
                    l11 = l12 ^ 0x18F3FA794365L;
                    l10 = l12 ^ 0x38A17B8FE668L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-3340646662248737618L, (long)a10);
                    Intrinsics.checkNotNullParameter(context, (String)((Object)GuiUtil23.a("t", (int)11612, (long)(0x75FD46B53D640404L ^ a10))));
                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiUtil23.a("t", (int)3200, (long)(0x1B6D983E11A4A5DAL ^ a10))));
                    ReflectionUtil02.M(matrix3x2fStack, this.E + 40.0f, this.u + 10.0f + (float)this.t * 10.0f, 15.0f, 8.0f, WatermarkWidget.0f, n11, WatermarkWidget.0f, 0.0f, (char)n12, 1.0f, ColorPalette.I.U(), ColorPalette.I.h(), 0.0f, 0.0f, (short)n13, 0.0f, (int)GuiUtil23.b("a", (int)10360, (long)(0x5F341CB4FBC6D537L ^ a10)), null);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            ReflectionUtil61.X(l13).R(context, String.valueOf(((String)((Object)GuiUtil23.a("t", (int)29744, (long)(0x31A139A49AEFDD69L ^ a10)))).charAt(this.t)), this.E + 34.0f, this.u + 13.5f + (float)this.t * 10.0f, l10, ColorPalette.I.M());
                            fc2 = ReflectionUtil61.X(l13);
                            drawContext = context;
                            n10 = this.p;
                            if (callSite2 != null) break block6;
                            if (n10 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        string = this.C;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                n10 = 4;
            }
            Integer[] integerArray = new Integer[n10];
            integerArray[0] = ((Color)this.z.B()).getRed();
            integerArray[1] = ((Color)this.z.B()).getGreen();
            integerArray[WatermarkWidget] = ((Color)this.z.B()).getBlue();
            integerArray[3] = ((Color)this.z.B()).getAlpha();
            string = String.valueOf(((Number)CollectionsKt.listOf(integerArray).get(this.t)).intValue());
        }
        try {
            float f11 = this.E + 47.0f;
            f11 = this.u + 13.0f + (float)this.t * 10.0f;
            gk2 = RenderUtil.E;
            color = ColorPalette.I.N();
            f10 = this.p ? (float)Math.sin((double)System.currentTimeMillis() / 50.0) + 0.5f : 1.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        fc2.R(drawContext, string, f12, f11, l10, gk2.e(l11, color, f10));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void n(int mouseX, int mouseY, long a) {
        block29: {
            block30: {
                block31: {
                    block27: {
                        block26: {
                            block28: {
                                block25: {
                                    block23: {
                                        block22: {
                                            block24: {
                                                block21: {
                                                    a = GuiUtil23.a ^ a;
                                                    var6_4 = this.E + 40.0f;
                                                    var7_6 = this.E + 55.0f;
                                                    var5_7 = ReflectionInterop.a("A", (long)-5828896279233648106L, (long)a);
                                                    var8_8 = mouseX;
                                                    try {
                                                        try {
                                                            EnumHolder135 = var6_4 == var8_8 ? 0 : (var6_4 < var8_8 ? -1 : 1);
                                                            if (var5_7 != null) break block21;
                                                            if (EnumHolder135 > 0) break block22;
                                                        }
                                                        catch (NumberFormatException Proxy) {
                                                            throw new Exception();
                                                        }
                                                        EnumHolder135 = var8_8 == var7_6 ? 0 : (var8_8 < var7_6 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException ShaderManager) {
                                                        throw new Exception();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var5_7 != null) break block23;
                                                        if (EnumHolder135 > 0) break block24;
                                                    }
                                                    catch (NumberFormatException Internal36) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder135 = (float)true;
                                                    break block23;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new Exception();
                                                }
                                            }
                                            EnumHolder135 = (float)false;
                                            break block23;
                                        }
                                        EnumHolder135 = (float)false;
                                    }
                                    if (EnumHolder135 == false) break block29;
                                    var6_4 = this.u + 10.0f + (float)this.t * 10.0f;
                                    var7_6 = this.u + 18.0f + (float)this.t * 10.0f;
                                    var8_8 = mouseY;
                                    try {
                                        try {
                                            EnumHolder136 = var6_4 == var8_8 ? 0 : (var6_4 < var8_8 ? -1 : 1);
                                            EnumHolder137 = var5_7;
                                            if (a >= 0L) {
                                                if (EnumHolder137 != null) break block25;
                                                if (EnumHolder136 > 0) break block26;
                                            }
                                            ** GOTO lbl71
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new Exception();
                                        }
                                        EnumHolder136 = var8_8 == var7_6 ? 0 : (var8_8 < var7_6 ? -1 : 1);
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    try {
                                        EnumHolder137 = var5_7;
lbl71:
                                        // WatermarkWidget sources

                                        if (EnumHolder137 != null) break block27;
                                        if (EnumHolder136 > 0) break block28;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new Exception();
                                    }
                                    EnumHolder136 = (float)true;
                                    break block27;
                                }
                                catch (NumberFormatException v10) {
                                    throw new Exception();
                                }
                            }
                            EnumHolder136 = (float)false;
                            break block27;
                        }
                        EnumHolder136 = (float)false;
                    }
                    try {
                        try {
                            if (EnumHolder136 == false) break block29;
                            v11 = this;
                            v12 = this.p;
                            if (var5_7 != null) break block30;
                        }
                        catch (NumberFormatException v13) {
                            throw new Exception();
                        }
                        if (v12) break block31;
                    }
                    catch (NumberFormatException v14) {
                        throw new Exception();
                    }
                    v12 = true;
                    break block30;
                }
                v12 = false;
            }
            v11.p = v12;
            var6_5 = new Integer[]{((Color)this.z.B()).getRed(), ((Color)this.z.B()).getGreen(), ((Color)this.z.B()).getBlue(), ((Color)this.z.B()).getAlpha()};
            this.C = String.valueOf(((Number)CollectionsKt.listOf(var6_5).get(this.t)).intValue());
        }
    }

    public final void R(char c10, byte a10, long a11) {
        block9: {
            block10: {
                GuiUtil23 ra2;
                int n10;
                block8: {
                    long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
                    CallSite callSite = ReflectionInterop.a("A", (long)4919008449476641102L, (long)l10);
                    try {
                        try {
                            try {
                                n10 = this.C.length();
                                if (callSite != null) break block8;
                                if (n10 >= 3) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            ra2 = this;
                            if (callSite != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        n10 = ra2.p ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                if (n10 == 0) break block9;
                ra2 = this;
            }
            ra2.C = this.C + c10;
        }
    }

    /*
     * Exception decompiling
     */
    public final void i(int key, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[CASE]], but top level block is 5[TRYBLOCK]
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
    public final boolean J(long a, int a, double mouseX, double mouseY, double verticalAmount) {
        block42: {
            block35: {
                block33: {
                    block32: {
                        block34: {
                            block31: {
                                block29: {
                                    block28: {
                                        block30: {
                                            block27: {
                                                var10_6 = (a << 32 | (long)a << 32 >>> 32) ^ GuiUtil23.a;
                                                var13_7 = this.E + 40.0f;
                                                var12_9 = ReflectionInterop.a("A", (long)8010665205630724646L, (long)var10_6);
                                                var14_10 = this.E + 55.0f;
                                                var15_12 = (float)mouseX;
                                                try {
                                                    try {
                                                        EnumHolder135 = var13_7 == var15_12 ? 0 : (var13_7 < var15_12 ? -1 : 1);
                                                        if (var12_9 != null) break block27;
                                                        if (EnumHolder135 > 0) break block28;
                                                    }
                                                    catch (NumberFormatException Proxy) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder135 = var15_12 == var14_10 ? 0 : (var15_12 < var14_10 ? -1 : 1);
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var12_9 != null) break block29;
                                                    if (EnumHolder135 > 0) break block30;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new Exception();
                                                }
                                                EnumHolder135 = (float)true;
                                                break block29;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new Exception();
                                            }
                                        }
                                        EnumHolder135 = (float)false;
                                        break block29;
                                    }
                                    EnumHolder135 = (float)false;
                                }
                                if (EnumHolder135 == false) break block42;
                                var13_7 = this.u + 10.0f + (float)this.t * 10.0f;
                                var14_10 = this.u + 18.0f + (float)this.t * 10.0f;
                                var15_12 = (float)mouseY;
                                try {
                                    try {
                                        EnumHolder136 = var13_7 == var15_12 ? 0 : (var13_7 < var15_12 ? -1 : 1);
                                        EnumHolder137 = var12_9;
                                        if (a > 0) {
                                            if (EnumHolder137 != null) break block31;
                                            if (EnumHolder136 > 0) break block32;
                                        }
                                        ** GOTO lbl71
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new Exception();
                                    }
                                    EnumHolder136 = var15_12 == var14_10 ? 0 : (var15_12 < var14_10 ? -1 : 1);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var12_9;
lbl71:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 != null) break block33;
                                    if (EnumHolder136 > 0) break block34;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new Exception();
                                }
                                EnumHolder136 = (float)true;
                                break block33;
                            }
                            catch (NumberFormatException v10) {
                                throw new Exception();
                            }
                        }
                        EnumHolder136 = (float)false;
                        break block33;
                    }
                    EnumHolder136 = (float)false;
                }
                if (EnumHolder136 == false) break block42;
                var14_11 = new Integer[]{((Color)this.z.B()).getRed(), ((Color)this.z.B()).getGreen(), ((Color)this.z.B()).getBlue(), ((Color)this.z.B()).getAlpha()};
                var13_8 = CollectionsKt.listOf(var14_11);
                var15_13 = var13_8;
                var16_14 = false;
                var17_15 = var15_13;
                var18_16 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var15_13, (int)GuiUtil23.b("a", (int)32435, (long)(4505886490703281525L ^ var10_6))));
                var19_17 = false;
                var20_18 = 0;
                block24: for (Collection<Object> v11 : var17_15) {
                    do {
                        block39: {
                            block41: {
                                block40: {
                                    block36: {
                                        block37: {
                                            block38: {
                                                var22_20 = v11;
                                                v11 = var18_16;
                                                var23_21 = var20_18++;
                                                try {
                                                    try {
                                                        if (var12_9 != null) break block35;
                                                        v12 = var23_21;
                                                        v13 = var12_9;
                                                        if (a < 0) break block36;
                                                        if (v13 != null) break block37;
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw new Exception();
                                                    }
                                                    if (v12 >= 0) break block38;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new Exception();
                                                }
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            v12 = var23_21;
                                        }
                                        v13 = var22_20;
                                    }
                                    var24_22 = ((Number)v13).intValue();
                                    var25_23 = v12;
                                    var27_25 = v11;
                                    var26_24 = false;
                                    try {
                                        try {
                                            v16 = var25_23;
                                            if (a < 0L) break block39;
                                            v17 = this.t;
                                            if (var12_9 != null) break block40;
                                            if (v16 != v17) break block41;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new Exception();
                                        }
                                        v19 = var24_22 + (int)verticalAmount;
                                        v17 = 0;
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new Exception();
                                    }
                                }
                                v16 = MathHelper.clamp((int)v19, (int)v17, (int)GuiUtil23.b("a", (int)28028, (long)(8770744184231276217L ^ var10_6)));
                                break block39;
                            }
                            v16 = var24_22;
                        }
                        var27_25.add(v16);
                        if (var12_9 == null) continue block24;
                        v11 = var18_16;
                    } while (a <= 0L);
                }
            }
            var14_11 = (List)v11;
            this.z.v(new Color(((Number)var14_11.get(0)).intValue(), ((Number)var14_11.get(1)).intValue(), ((Number)var14_11.get(WatermarkWidget)).intValue(), ((Number)var14_11.get(3)).intValue()));
            return true;
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiUtil23.a = KeyCombiner.a(1448415052936204132L, 8206351725856424615L, MethodHandles.lookup().lookupClass()).a(257544737651241L);
                        GuiUtil23.d = new HashMap<K, V>(13);
                        var11 = GuiUtil23.a ^ 80134590590443L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "+\u001eu\u00b4\u0019]\u00b5\u00c3S\u0085g\u00f1\b\u00bb\u00a6\u00d6.\u0089R\u00f3\u0080\u00c8s#\u001bM~j\u00c7\u00e0>o \u0019JPP5ji\u00a6\u00bd\u00c8\u00e32ql\u00073x;\u00c3?X\u00e0\u00c2Q\u00a4\u009eL\u009a\u00f6\u009d\u008b\u00ba\u0010\u0085D\u00a8\u009e\u0084 \u00ac\u008d\u00ca\u0083\u001dlx\u00ba,\u00db";
                        var19_6 = "+\u001eu\u00b4\u0019]\u00b5\u00c3S\u0085g\u00f1\b\u00bb\u00a6\u00d6.\u0089R\u00f3\u0080\u00c8s#\u001bM~j\u00c7\u00e0>o \u0019JPP5ji\u00a6\u00bd\u00c8\u00e32ql\u00073x;\u00c3?X\u00e0\u00c2Q\u00a4\u009eL\u009a\u00f6\u009d\u008b\u00ba\u0010\u0085D\u00a8\u009e\u0084 \u00ac\u008d\u00ca\u0083\u001dlx\u00ba,\u00db".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil23.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "@\u00c1\u0097h\u008e\u00fd\MiddleClick\u00f2\u00e8zE\u00d7\u0000\u001b\u0097\u0010mM\u0013\u00e5\u00e6<:\u00b9\u0085o\u00ba\u00ee\u0012TGk";
                            var19_6 = "@\u00c1\u0097h\u008e\u00fd\MiddleClick\u00f2\u00e8zE\u00d7\u0000\u001b\u0097\u0010mM\u0013\u00e5\u00e6<:\u00b9\u0085o\u00ba\u00ee\u0012TGk".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil23.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiUtil23.b = var20_3;
                GuiUtil23.c = new String[5];
                GuiUtil23.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "$\u00a9|%\u00b34\u00e3VM\u00bff\u001d\u001c\u0081\u00b3\u00bc";
                var5_15 = "$\u00a9|%\u00b34\u00e3VM\u00bff\u001d\u001c\u0081\u00b3\u00bc".length();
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
                    var4_14 = "\u0094]\u00c1\u001d\u00a7\u00af\u0015\u00f0\u00a7r\u00c8\u00abXu\u008e;";
                    var5_15 = "\u0094]\u00c1\u001d\u00a7\u00af\u0015\u00f0\u00a7r\u00c8\u00abXu\u008e;".length();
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
        GuiUtil23.e = var6_12;
        GuiUtil23.f = new Integer[4];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x79AB;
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
                throw new RuntimeException("su/catlean/GuiUtil23", exception);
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
            GuiUtil23.c[n11] = GuiUtil23.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil23.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2DBC;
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
                throw new RuntimeException("su/catlean/GuiUtil23", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil23.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil23.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil23.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

