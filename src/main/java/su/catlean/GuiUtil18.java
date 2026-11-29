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
import kotlin.reflect.KMutableProperty0;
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

public final class GuiUtil18 {
    @NotNull
    private KMutableProperty0 l;
    private float f;
    private float m;
    private final int I;
    private boolean k;
    @NotNull
    private String o;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;

    public GuiUtil18(@NotNull KMutableProperty0 setting, long a10, float x10, float y10, int index) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil18.a("z", (int)25007, (long)(0x2C2D45E70F70518BL ^ a10))));
        this.l = setting;
        this.f = x10;
        this.m = y10;
        this.I = index;
        this.o = "-";
    }

    @NotNull
    public final KMutableProperty0 B() {
        return this.l;
    }

    public final void O(@NotNull KMutableProperty0 kMutableProperty0, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(kMutableProperty0, (String)((Object)GuiUtil18.a("z", (int)22916, (long)(0x1775579140D87841L ^ a10))));
        this.l = kMutableProperty0;
    }

    public final float s() {
        return this.f;
    }

    public final void M(float f10) {
        this.f = f10;
    }

    public final float k() {
        return this.m;
    }

    public final void e(float f10) {
        this.m = f10;
    }

    public final int b() {
        return this.I;
    }

    public final void K(char a10, short a11, int a12, @Nullable Matrix3x2fStack m10, @NotNull DrawContext context) {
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
                    long l12;
                    long l13 = l12 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
                    long l14 = l13 ^ 0x58E42D0B58C2L;
                    long l15 = l13 ^ 0x7153FD63BD97L;
                    int n11 = (int)(l15 >>> 32);
                    int n12 = (int)(l15 << 32 >>> 48);
                    int n13 = (int)(l15 << 48 >>> 48);
                    l11 = l13 ^ 0x807DE866177L;
                    l10 = l13 ^ 0x28555F70C47AL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-902538014772600568L, (long)l12);
                    Intrinsics.checkNotNullParameter(context, (String)((Object)GuiUtil18.a("z", (int)13792, (long)(0x6068727DD2EE46ABL ^ l12))));
                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiUtil18.a("z", (int)5728, (long)(0x61565427A964E52EL ^ l12))));
                    ReflectionUtil02.M(matrix3x2fStack, this.f + 40.0f, this.m + 10.0f + (float)this.I * 10.0f, 15.0f, 8.0f, WatermarkWidget.0f, n11, WatermarkWidget.0f, 0.0f, (char)n12, 1.0f, ColorPalette.I.U(), ColorPalette.I.h(), 0.0f, 0.0f, (short)n13, 0.0f, (int)GuiUtil18.b("e", (int)24992, (long)(0x1E1C5299E0D5D1CAL ^ l12)), null);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            ReflectionUtil61.X(l14).R(context, String.valueOf(((String)((Object)GuiUtil18.a("z", (int)19074, (long)(0xDA2D71A0A17B9C8L ^ l12)))).charAt(this.I)), this.f + 34.0f, this.m + 13.5f + (float)this.I * 10.0f, l10, ColorPalette.I.M());
                            fc2 = ReflectionUtil61.X(l14);
                            drawContext = context;
                            n10 = this.k;
                            if (callSite2 == null) break block6;
                            if (n10 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        string = this.o;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                n10 = 4;
            }
            Integer[] integerArray = new Integer[n10];
            integerArray[0] = ((Color)this.l.get()).getRed();
            integerArray[1] = ((Color)this.l.get()).getGreen();
            integerArray[WatermarkWidget] = ((Color)this.l.get()).getBlue();
            integerArray[3] = ((Color)this.l.get()).getAlpha();
            string = String.valueOf(((Number)CollectionsKt.listOf(integerArray).get(this.I)).intValue());
        }
        try {
            float f11 = this.f + 47.0f;
            f11 = this.m + 13.0f + (float)this.I * 10.0f;
            gk2 = RenderUtil.E;
            color = ColorPalette.I.N();
            f10 = this.k ? (float)Math.sin((double)System.currentTimeMillis() / 50.0) + 0.5f : 1.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        fc2.R(drawContext, string, f12, f11, l10, gk2.e(l11, color, f10));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void g(long a, int mouseX, int mouseY) {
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
                                                    a = GuiUtil18.a ^ a;
                                                    var6_4 = this.f + 40.0f;
                                                    var5_6 = ReflectionInterop.a("A", (long)-2609325803204818504L, (long)a);
                                                    var7_7 = this.f + 55.0f;
                                                    var8_8 = mouseX;
                                                    try {
                                                        try {
                                                            EnumHolder135 = var6_4 == var8_8 ? 0 : (var6_4 < var8_8 ? -1 : 1);
                                                            if (var5_6 == null) break block21;
                                                            if (EnumHolder135 > 0) break block22;
                                                        }
                                                        catch (NumberFormatException Proxy) {
                                                            throw new Exception();
                                                        }
                                                        EnumHolder135 = var8_8 == var7_7 ? 0 : (var8_8 < var7_7 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException ShaderManager) {
                                                        throw new Exception();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var5_6 == null) break block23;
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
                                    var6_4 = this.m + 10.0f + (float)this.I * 10.0f;
                                    var7_7 = this.m + 18.0f + (float)this.I * 10.0f;
                                    var8_8 = mouseY;
                                    try {
                                        try {
                                            EnumHolder136 = var6_4 == var8_8 ? 0 : (var6_4 < var8_8 ? -1 : 1);
                                            EnumHolder137 = var5_6;
                                            if (a >= 0L) {
                                                if (EnumHolder137 == null) break block25;
                                                if (EnumHolder136 > 0) break block26;
                                            }
                                            ** GOTO lbl71
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new Exception();
                                        }
                                        EnumHolder136 = var8_8 == var7_7 ? 0 : (var8_8 < var7_7 ? -1 : 1);
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    try {
                                        EnumHolder137 = var5_6;
lbl71:
                                        // WatermarkWidget sources

                                        if (EnumHolder137 == null) break block27;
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
                            v12 = this.k;
                            if (var5_6 == null) break block30;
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
            v11.k = v12;
            var6_5 = new Integer[]{((Color)this.l.get()).getRed(), ((Color)this.l.get()).getGreen(), ((Color)this.l.get()).getBlue(), ((Color)this.l.get()).getAlpha()};
            this.o = String.valueOf(((Number)CollectionsKt.listOf(var6_5).get(this.I)).intValue());
        }
    }

    public final void A(char c10, long a10) {
        block9: {
            block10: {
                GuiUtil18 hk2;
                int n10;
                block8: {
                    a10 = a ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)-3787554925550282466L, (long)a10);
                    try {
                        try {
                            try {
                                n10 = this.o.length();
                                if (callSite == null) break block8;
                                if (n10 >= 3) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            hk2 = this;
                            if (callSite == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        n10 = hk2.k ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                if (n10 == 0) break block9;
                hk2 = this;
            }
            hk2.o = this.o + c10;
        }
    }

    /*
     * Exception decompiling
     */
    public final void G(long a, int key) {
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
    public final void Y(double mouseX, long a, double mouseY, double verticalAmount) {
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
                                                a = GuiUtil18.a ^ a;
                                                var10_5 = this.f + 40.0f;
                                                var9_7 = ReflectionInterop.a("A", (long)-8807761448802904139L, (long)a);
                                                var11_8 = this.f + 55.0f;
                                                var12_10 = (float)mouseX;
                                                try {
                                                    try {
                                                        EnumHolder135 = var10_5 == var12_10 ? 0 : (var10_5 < var12_10 ? -1 : 1);
                                                        if (var9_7 == null) break block27;
                                                        if (EnumHolder135 > 0) break block28;
                                                    }
                                                    catch (NumberFormatException Proxy) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder135 = var12_10 == var11_8 ? 0 : (var12_10 < var11_8 ? -1 : 1);
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var9_7 == null) break block29;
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
                                var10_5 = this.m + 10.0f + (float)this.I * 10.0f;
                                var11_8 = this.m + 18.0f + (float)this.I * 10.0f;
                                var12_10 = (float)mouseY;
                                try {
                                    try {
                                        EnumHolder136 = var10_5 == var12_10 ? 0 : (var10_5 < var12_10 ? -1 : 1);
                                        EnumHolder137 = var9_7;
                                        if (a > 0L) {
                                            if (EnumHolder137 == null) break block31;
                                            if (EnumHolder136 > 0) break block32;
                                        }
                                        ** GOTO lbl71
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new Exception();
                                    }
                                    EnumHolder136 = var12_10 == var11_8 ? 0 : (var12_10 < var11_8 ? -1 : 1);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var9_7;
lbl71:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 == null) break block33;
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
                var11_9 = new Integer[]{((Color)this.l.get()).getRed(), ((Color)this.l.get()).getGreen(), ((Color)this.l.get()).getBlue(), ((Color)this.l.get()).getAlpha()};
                var10_6 = CollectionsKt.listOf(var11_9);
                var12_11 = var10_6;
                var13_12 = false;
                var14_13 = var12_11;
                var15_14 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var12_11, (int)GuiUtil18.b("e", (int)5923, (long)(3433122954693661174L ^ a))));
                var16_15 = false;
                var17_16 = 0;
                block24: for (Collection<Object> v11 : var14_13) {
                    do {
                        block39: {
                            block41: {
                                block40: {
                                    block36: {
                                        block37: {
                                            block38: {
                                                var19_18 = v11;
                                                v11 = var15_14;
                                                var20_19 = var17_16++;
                                                try {
                                                    try {
                                                        if (var9_7 == null) break block35;
                                                        v12 = var20_19;
                                                        v13 = var9_7;
                                                        if (a < 0L) break block36;
                                                        if (v13 == null) break block37;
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
                                            v12 = var20_19;
                                        }
                                        v13 = var19_18;
                                    }
                                    var21_20 = ((Number)v13).intValue();
                                    var22_21 = v12;
                                    var24_23 = v11;
                                    var23_22 = false;
                                    try {
                                        try {
                                            v16 = var22_21;
                                            if (a <= 0L) break block39;
                                            v17 = this.I;
                                            if (var9_7 == null) break block40;
                                            if (v16 != v17) break block41;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new Exception();
                                        }
                                        v19 = var21_20 + (int)verticalAmount;
                                        v17 = 0;
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new Exception();
                                    }
                                }
                                v16 = MathHelper.clamp((int)v19, (int)v17, (int)GuiUtil18.b("e", (int)18250, (long)(4724430490367000988L ^ a)));
                                break block39;
                            }
                            v16 = var21_20;
                        }
                        var24_23.add(v16);
                        if (var9_7 != null) continue block24;
                        v11 = var15_14;
                    } while (a < 0L);
                }
            }
            var11_9 = (List)v11;
            this.l.set(new Color(((Number)var11_9.get(0)).intValue(), ((Number)var11_9.get(1)).intValue(), ((Number)var11_9.get(WatermarkWidget)).intValue(), ((Number)var11_9.get(3)).intValue()));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiUtil18.a = KeyCombiner.a(293380573900751301L, 7085183496977338390L, MethodHandles.lookup().lookupClass()).a(192563407744330L);
                        GuiUtil18.d = new HashMap<K, V>(13);
                        var11 = GuiUtil18.a ^ 34142619979628L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u00896\u00c51T\u00e7;\u0015O\u00e5\u00dd?EcExploit.\u00d0\u00e7\u00a4\u00d0\u00ed\u001a=\u00ddh\u00f7\u00ea\u0019\u001f)\u00f4\u0019b\u0010\u00bc\u000fGI\u00c9\u0002\u008eV\u0085\u00e9B\u0093\u009bbNF\u0010\u001b\u0085\u008c\u00d7\u00c8\u00ff\u00b1\u001e\u00eb\u0003\u00a5\u00dd\u00b26+#\u0018\u0085_\u0004\u00cb\u008a,'\u00f8\u00af|a\u00b4\u00eb\u00e0\u00e7oV4\u00ddg\u0003\u001a9@";
                        var19_6 = "\u00896\u00c51T\u00e7;\u0015O\u00e5\u00dd?EcExploit.\u00d0\u00e7\u00a4\u00d0\u00ed\u001a=\u00ddh\u00f7\u00ea\u0019\u001f)\u00f4\u0019b\u0010\u00bc\u000fGI\u00c9\u0002\u008eV\u0085\u00e9B\u0093\u009bbNF\u0010\u001b\u0085\u008c\u00d7\u00c8\u00ff\u00b1\u001e\u00eb\u0003\u00a5\u00dd\u00b26+#\u0018\u0085_\u0004\u00cb\u008a,'\u00f8\u00af|a\u00b4\u00eb\u00e0\u00e7oV4\u00ddg\u0003\u001a9@".length();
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
                            var20_3[var18_4++] = GuiUtil18.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "E\u0006\u00c4o\u0085\u0014W\u00cbPxE\u0097\u00c6L8\u0016\u0010m\u00a2\u00c9Z\u009a\u00e5+#\u00d0\u0099L\u00a6\u00b9\b\u00f6E";
                            var19_6 = "E\u0006\u00c4o\u0085\u0014W\u00cbPxE\u0097\u00c6L8\u0016\u0010m\u00a2\u00c9Z\u009a\u00e5+#\u00d0\u0099L\u00a6\u00b9\b\u00f6E".length();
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
                            var20_3[var18_4++] = GuiUtil18.a(var21_9).intern();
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
                GuiUtil18.b = var20_3;
                GuiUtil18.c = new String[6];
                GuiUtil18.h = new HashMap<K, V>(13);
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
                var4_14 = "\u0092\u00a0o\u0013\u0081Mp\u0014\u0018\u00f9\u00edbs\u008b\u00f3\u0092";
                var5_15 = "\u0092\u00a0o\u0013\u0081Mp\u0014\u0018\u00f9\u00edbs\u008b\u00f3\u0092".length();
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
                    var4_14 = "\u00c7a\u001a\u0000\u008b\u0018\u00d0\u000e!l\u00f4\u00e3,\u0082\u00a9j";
                    var5_15 = "\u00c7a\u001a\u0000\u008b\u0018\u00d0\u000e!l\u00f4\u00e3,\u0082\u00a9j".length();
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
        GuiUtil18.e = var6_12;
        GuiUtil18.g = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1AC;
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
                throw new RuntimeException("su/catlean/GuiUtil18", exception);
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
            GuiUtil18.c[n11] = GuiUtil18.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil18.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4288;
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
                throw new RuntimeException("su/catlean/GuiUtil18", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil18.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil18.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil18.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

