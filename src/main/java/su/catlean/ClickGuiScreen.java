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

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil01;
import su.catlean.GuiInputDispatcher;
import su.catlean.ClickGuiState;
import su.catlean.GuiRenderer;
import su.catlean.ReflectionUtil80;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil90;
import su.catlean.Category;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ConfigParser;
import su.catlean.HDhNpc;
import su.catlean.PanelTab;

public final class ClickGuiScreen
extends Screen {
    @NotNull
    public static final ClickGuiScreen D;
    private static boolean H;
    @NotNull
    private static final List F;
    @Nullable
    private static PanelTab i;
    @NotNull
    private static ClickGuiState V;
    @NotNull
    private static ClickGuiState X;
    private static boolean d;
    private static boolean t;
    private static int C;
    private static int R;
    private static String[] s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private ClickGuiScreen(long l10) {
        l10 = a ^ l10;
        super(Text.Flight((String)((Object)ClickGuiScreen.a("b", (int)7246, (long)(0x5E6C017720FCD03BL ^ l10)))));
    }

    public final boolean B() {
        return H;
    }

    public final void k(boolean bl2) {
        H = bl2;
    }

    @Nullable
    public final PanelTab Z() {
        return i;
    }

    public final void I(@Nullable PanelTab zt2) {
        i = zt2;
    }

    public void render(@NotNull DrawContext context, int mX, int mY, float delta) {
        block2: {
            PanelTab zt2;
            long l10 = a ^ 0x771A06B758E7L;
            long l11 = l10 ^ 0xEE2E0AA0C09L;
            Intrinsics.checkNotNullParameter(context, (String)((Object)ClickGuiScreen.a("b", (int)1515, (long)(0x25D282F18A32255BL ^ l10))));
            C = mX;
            R = mY;
            CallSite callSite = ReflectionInterop.a("A", (long)-6635274190324895710L, (long)l10);
            try {
                if (callSite != null) break block2;
                zt2 = i;
                if (zt2 == null) break block2;
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6653107165799908213L, (long)l10);
            }
            PanelTab zt3 = zt2;
            boolean bl2 = false;
            D.x(context, l11);
        }
    }

    /*
     * Exception decompiling
     */
    public final void x(@NotNull DrawContext context, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [29[DOLOOP]], but top level block is 30[SIMPLE_IF_TAKEN]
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

    public void tick() {
        boolean bl2;
        GuiRenderer c_2;
        boolean bl3;
        Iterable iterable;
        boolean bl4;
        CallSite callSite;
        long l10;
        block26: {
            long l11;
            block27: {
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                l10 = a ^ 0x66C935F21AAFL;
                                l11 = l10 ^ 0x40BF719840CDL;
                                CallSite callSite2 = ReflectionInterop.a("A", (long)-2187952735736253846L, (long)l10);
                                super.tick();
                                callSite = callSite2;
                                try {
                                    if (i != null) {
                                        return;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                                }
                                try {
                                    bl4 = RenderUtil01.O((int)ClickGuiScreen.b("u", (int)24127, (long)(0x7DB6B03B1B189C70L ^ l10)), l11);
                                    if (callSite != null) break block22;
                                    if (!bl4) break block23;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                                }
                                iterable = F;
                                bl3 = false;
                                for (Object t10 : iterable) {
                                    c_2 = (GuiRenderer)t10;
                                    bl2 = false;
                                    try {
                                        c_2.M(c_2.q() - ClickGuiScreen.b("u", (int)237, (long)(0x7CB24ECE3921C2A0L ^ l10)));
                                        if (callSite == null && callSite == null) continue;
                                        break;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                                    }
                                }
                            }
                            bl4 = RenderUtil01.O((int)ClickGuiScreen.b("u", (int)26254, (long)(0x37B219357BE224C5L ^ l10)), l11);
                        }
                        try {
                            if (callSite != null) break block24;
                            if (!bl4) break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                        }
                        iterable = F;
                        bl3 = false;
                        for (Object t10 : iterable) {
                            c_2 = (GuiRenderer)t10;
                            bl2 = false;
                            try {
                                c_2.M(c_2.q() + ClickGuiScreen.b("u", (int)5023, (long)(0x5408D3BEBA37D1D6L ^ l10)));
                                if (callSite == null && callSite == null) continue;
                                break;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                            }
                        }
                    }
                    bl4 = RenderUtil01.O((int)ClickGuiScreen.b("u", (int)14292, (long)(0x16CD03EECF497598L ^ l10)), l11);
                }
                try {
                    if (callSite != null) break block26;
                    if (!bl4) break block27;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                }
                iterable = F;
                bl3 = false;
                for (Object t10 : iterable) {
                    c_2 = (GuiRenderer)t10;
                    bl2 = false;
                    try {
                        c_2.L(c_2.u() - ClickGuiScreen.b("u", (int)5023, (long)(0x5408D3BEBA37D1D6L ^ l10)));
                        if (callSite == null && callSite == null) continue;
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                    }
                }
            }
            bl4 = RenderUtil01.O((int)ClickGuiScreen.b("u", (int)20738, (long)(0x7C304B152DCE134CL ^ l10)), l11);
        }
        if (bl4) {
            iterable = F;
            bl3 = false;
            for (Object t10 : iterable) {
                c_2 = (GuiRenderer)t10;
                bl2 = false;
                try {
                    c_2.L(c_2.u() + ClickGuiScreen.b("u", (int)5023, (long)(0x5408D3BEBA37D1D6L ^ l10)));
                    if (callSite == null && callSite == null) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2169754687754551613L, (long)l10);
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final void Q(Category var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [12[DOLOOP]], but top level block is 13[WHILELOOP]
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
     * Exception decompiling
     */
    public final void x(@NotNull ModuleBase module, long a, short a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [4[DOLOOP]], but top level block is 5[WHILELOOP]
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

    public final void b(long a10, @NotNull ModuleBase module) {
        long l10 = (a10 = a ^ a10) ^ 0x50DD1A162D7DL;
        Intrinsics.checkNotNullParameter(module, (String)((Object)ClickGuiScreen.a("b", (int)18848, (long)(0x4FCA4B38E5D69F60L ^ a10))));
        this.Q(module.X(), l10);
        HDhNpc u12 = HDhNpc.Z;
        CallSite callSite = ClickGuiScreen.b("u", (int)26904, (long)(0x4BC9498639701F6BL ^ a10));
        boolean bl2 = false;
        u12.d().execute(new ReflectionUtil90((int)callSite, module));
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        boolean bl2;
        block11: {
            block12: {
                int n10;
                CallSite callSite;
                double d10;
                double d11;
                long l10;
                long l11;
                long l12;
                block10: {
                    PanelTab zt2;
                    int n11;
                    int n12;
                    int n13;
                    block9: {
                        long l13 = l12 = a ^ 0x644179843803L;
                        l11 = l13 ^ 0x76C203777FB9L;
                        long l14 = l13 ^ 0x60551889124DL;
                        n13 = (int)(l14 >>> 32);
                        n12 = (int)(l14 << 32 >>> 48);
                        n11 = (int)(l14 << 48 >>> 48);
                        l10 = l13 ^ 0x1AF2DAD934A2L;
                        Intrinsics.checkNotNullParameter(click, (String)((Object)ClickGuiScreen.a("b", (int)30896, (long)(0x67DF72B8301DB8EBL ^ l12))));
                        d11 = click.x();
                        d10 = click.y();
                        callSite = ReflectionInterop.a("A", (long)-4391337170666876730L, (long)l12);
                        n10 = click.button();
                        try {
                            try {
                                zt2 = i;
                                if (callSite != null) break block9;
                                if (zt2 == null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4373143589722481553L, (long)l12);
                            }
                            PanelTab zt3 = i;
                            zt2 = zt3;
                            Intrinsics.checkNotNull(zt3);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4373143589722481553L, (long)l12);
                        }
                    }
                    zt2.p(n13, (char)n12, (int)d11, (short)n11, (int)d10, n10);
                    return false;
                }
                try {
                    bl2 = GuiInputDispatcher.e.u(d11, d10, n10, l11);
                    if (callSite != null) break block11;
                    if (bl2) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4373143589722481553L, (long)l12);
                }
                Iterable iterable = F;
                boolean bl3 = false;
                for (Object t10 : iterable) {
                    GuiRenderer c_2 = (GuiRenderer)t10;
                    boolean bl4 = false;
                    try {
                        c_2.M(d11, d10, l10, n10);
                        if (callSite == null && callSite == null) continue;
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4373143589722481553L, (long)l12);
                    }
                }
            }
            bl2 = super.mouseClicked(click, doubled);
        }
        return bl2;
    }

    public boolean mouseReleased(@NotNull Click click) {
        boolean bl2;
        long l10;
        block7: {
            long l11 = l10 = a ^ 0x468ED6DD0BC8L;
            long l12 = l11 ^ 0x42A8E15A2150L;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 48);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0xBF393826335L;
            Intrinsics.checkNotNullParameter(click, (String)((Object)ClickGuiScreen.a("b", (int)30304, (long)(0x6522101620CE05F8L ^ l10))));
            double d10 = click.x();
            double d11 = click.y();
            int n13 = click.button();
            Iterable iterable = F;
            CallSite callSite = ReflectionInterop.a("A", (long)-1097201744398015731L, (long)l10);
            boolean bl3 = false;
            for (Object t10 : iterable) {
                GuiRenderer c_2 = (GuiRenderer)t10;
                boolean bl4 = false;
                try {
                    c_2.x(l13, d10, d11, n13);
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1115665804654170204L, (long)l10);
                }
            }
            GuiInputDispatcher.e.S(n10, n11, d10, n12, d11, n13);
        }
        try {
            bl2 = super.mouseReleased(click);
            if (ReflectionInterop.a("A", (long)-1092771003533429313L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-1100687667808397223L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1115665804654170204L, (long)l10);
        }
        return bl2;
    }

    public boolean keyPressed(@NotNull KeyInput input) {
        block10: {
            int n10;
            int n11;
            CallSite callSite;
            int n12;
            int n13;
            int n14;
            int n15;
            long l10;
            long l11;
            block9: {
                PanelTab zt2;
                long l12;
                block8: {
                    long l13 = l11 = a ^ 0x61DEDA49D5D0L;
                    l10 = l13 ^ 0x1B0CD13384CEL;
                    l12 = l13 ^ 0x6E86E4A0A3DFL;
                    long l14 = l13 ^ 0x3150ED753893L;
                    n15 = (int)(l14 >>> 48);
                    n14 = (int)(l14 << 16 >>> 32);
                    n13 = (int)(l14 << 48 >>> 48);
                    CallSite callSite2 = ReflectionInterop.a("A", (long)3377087858121866517L, (long)l11);
                    Intrinsics.checkNotNullParameter(input, (String)((Object)ClickGuiScreen.a("b", (int)4350, (long)(0x5E63DE03CF31BD7CL ^ l11))));
                    n12 = input.key();
                    callSite = callSite2;
                    n11 = input.scancode();
                    n10 = input.modifiers();
                    try {
                        try {
                            zt2 = i;
                            if (callSite != null) break block8;
                            if (zt2 == null) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3358696365350547900L, (long)l11);
                        }
                        PanelTab zt3 = i;
                        zt2 = zt3;
                        Intrinsics.checkNotNull(zt3);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3358696365350547900L, (long)l11);
                    }
                }
                zt2.P(n12, l12);
                return false;
            }
            Iterable iterable = F;
            boolean bl2 = false;
            for (Object t10 : iterable) {
                GuiRenderer c_2 = (GuiRenderer)t10;
                boolean bl3 = false;
                try {
                    c_2.O(n12, (char)n15, n14, (short)n13);
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3358696365350547900L, (long)l11);
                }
            }
            GuiInputDispatcher.e.N(l10, n12, n11, n10);
        }
        return super.keyPressed(input);
    }

    public boolean charTyped(@NotNull CharInput input) {
        block16: {
            char c10;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            block15: {
                PanelTab zt2;
                int n10;
                int n11;
                block14: {
                    char c11;
                    block13: {
                        block12: {
                            long l13 = l12 = a ^ 0x7C98D1609B34L;
                            l11 = l13 ^ 0x78E8646787C5L;
                            long l14 = l13 ^ 0x2F15834CF37EL;
                            n11 = (int)(l14 >>> 32);
                            n10 = (int)(l14 << 32 >>> 32);
                            l10 = l13 ^ 0x675FFD9F8122L;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)6933800449594766321L, (long)l12);
                            Intrinsics.checkNotNullParameter(input, (String)((Object)ClickGuiScreen.a("b", (int)15527, (long)(0x50F8D28CF083DFCEL ^ l12))));
                            callSite = callSite2;
                            try {
                                Character c12;
                                try {
                                    if (callSite != null) break block12;
                                    String string = input.asString();
                                    Intrinsics.checkNotNullExpressionValue(string, (String)((Object)ClickGuiScreen.a("b", (int)12803, (long)(0x6B27C9885E76D16EL ^ l12))));
                                    char[] cArray = string.toCharArray();
                                    Intrinsics.checkNotNullExpressionValue(cArray, (String)((Object)ClickGuiScreen.a("b", (int)20665, (long)(0x31D146365B1333DCL ^ l12))));
                                    c12 = ArraysKt.firstOrNull(cArray);
                                    if (c12 == null) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6951413547711872856L, (long)l12);
                                }
                                c11 = c12.charValue();
                                break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6951413547711872856L, (long)l12);
                            }
                        }
                        return super.charTyped(input);
                    }
                    c10 = c11;
                    try {
                        try {
                            zt2 = i;
                            if (callSite != null) break block14;
                            if (zt2 == null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6951413547711872856L, (long)l12);
                        }
                        PanelTab zt3 = i;
                        zt2 = zt3;
                        Intrinsics.checkNotNull(zt3);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6951413547711872856L, (long)l12);
                    }
                }
                zt2.B(c10, n11, n10);
                return super.charTyped(input);
            }
            Iterable iterable = F;
            boolean bl2 = false;
            for (Object t10 : iterable) {
                GuiRenderer c_2 = (GuiRenderer)t10;
                boolean bl3 = false;
                try {
                    c_2.W(c10, l10);
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block16;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6951413547711872856L, (long)l12);
                }
            }
            GuiInputDispatcher.e.o(l11, c10);
        }
        return super.charTyped(input);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        boolean bl2;
        block24: {
            block25: {
                boolean bl3;
                GuiRenderer c_2;
                boolean bl4;
                Iterable iterable;
                CallSite callSite;
                long l10;
                block23: {
                    boolean bl5;
                    long l11;
                    int n10;
                    block20: {
                        block21: {
                            int n11;
                            int n12;
                            int n13;
                            block19: {
                                PanelTab zt2;
                                long l12;
                                block18: {
                                    long l13 = l10 = a ^ 0x5A1F237B0A25L;
                                    l12 = l13 ^ 0x4D3E6CB4C81DL;
                                    long l14 = l13 ^ 0x252E6200C04FL;
                                    n13 = (int)(l14 >>> 48);
                                    n12 = (int)(l14 << 16 >>> 32);
                                    n11 = (int)(l14 << 48 >>> 48);
                                    long l15 = l13 ^ 0xE596941FDB0L;
                                    n10 = (int)(l15 >>> 48);
                                    l11 = l15 << 16 >>> 16;
                                    callSite = ReflectionInterop.a("A", (long)-1069349539865845024L, (long)l10);
                                    try {
                                        try {
                                            zt2 = i;
                                            if (callSite != null) break block18;
                                            if (zt2 == null) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                                        }
                                        PanelTab zt3 = i;
                                        zt2 = zt3;
                                        Intrinsics.checkNotNull(zt3);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                                    }
                                }
                                zt2.w(mouseX, mouseY, verticalAmount, l12);
                                return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
                            }
                            try {
                                try {
                                    bl5 = GuiInputDispatcher.e.e(mouseX, mouseY, verticalAmount, (short)n13, n12, n11);
                                    if (callSite != null) break block20;
                                    if (!bl5) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                                }
                                return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                            }
                        }
                        bl5 = false;
                    }
                    boolean bl6 = bl5;
                    iterable = F;
                    bl4 = false;
                    for (Object t10 : iterable) {
                        block22: {
                            c_2 = (GuiRenderer)t10;
                            bl3 = false;
                            try {
                                try {
                                    if (callSite != null) break block22;
                                    bl2 = c_2.W((char)n10, mouseX, mouseY, verticalAmount, horizontalAmount, l11);
                                    if (callSite != null) break block23;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                                }
                                if (!bl2) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                            }
                            bl6 = true;
                        }
                        if (callSite == null) continue;
                        break;
                    }
                    bl2 = bl6;
                }
                try {
                    if (callSite != null) break block24;
                    if (bl2) break block25;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                }
                iterable = F;
                bl4 = false;
                for (Object t10 : iterable) {
                    c_2 = (GuiRenderer)t10;
                    bl3 = false;
                    try {
                        c_2.j(verticalAmount, horizontalAmount);
                        if (callSite == null && callSite == null) continue;
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1051230640161182135L, (long)l10);
                    }
                }
            }
            bl2 = super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        }
        return bl2;
    }

    public void close() {
        block4: {
            long l10 = a ^ 0x6E1E15E888A2L;
            long l11 = l10 ^ 0x334AE2501339L;
            Iterable iterable = F;
            boolean bl2 = false;
            CallSite callSite = ReflectionInterop.a("A", (long)8336123617234526311L, (long)l10);
            for (Object t10 : iterable) {
                GuiRenderer c_2 = (GuiRenderer)t10;
                boolean bl3 = false;
                try {
                    c_2.L(l11);
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8353741130595839182L, (long)l10);
                }
            }
            H = false;
            d = true;
            t = false;
        }
    }

    protected void applyBlur(@NotNull DrawContext context) {
        long l10 = a ^ 0x1807F43F3453L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)ClickGuiScreen.a("b", (int)1515, (long)(0x25D2EDEC78BA49EFL ^ l10))));
    }

    public void renderBackground(@NotNull DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        long l10 = a ^ 0x67EEC0035FAL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)ClickGuiScreen.a("b", (int)1515, (long)(0x25D2F39560854846L ^ l10))));
    }

    public static final List L() {
        return F;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block30: {
            block29: {
                block28: {
                    block27: {
                        block26: {
                            block25: {
                                ClickGuiScreen.a = KeyCombiner.a(2575712859210671847L, 9081629740963917859L, MethodHandles.lookup().lookupClass()).a(205627675518116L);
                                EnumHolder135 = var31 = ClickGuiScreen.a ^ 88239008791506L;
                                var33Fixall = EnumHolder135 ^ 95651489138571L;
                                var35_2 = EnumHolder135 ^ 77084974708018L;
                                Proxy = EnumHolder135 ^ 14747198090686L;
                                var37_3 = (int)(Proxy >>> 48);
                                var38_4 = (int)(Proxy << 16 >>> 48);
                                var39_5 = (int)(Proxy << 32 >>> 32);
                                ClickGuiScreen.e = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (Object)new String[4], (long)-4474175876095241554L, (long)var31);
                                var22_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                ShaderManager = SecretKeyFactory.getInstance("DES");
                                Internal36 = new byte[8];
                                ReflectionUtil156 = Internal36;
                                Internal36[0] = (byte)(var31 >>> 56);
                                for (var23_7 = 1; var23_7 < 8; ++var23_7) {
                                    ReflectionUtil156 = ReflectionUtil156;
                                    ReflectionUtil156[var23_7] = (byte)(var31 << var23_7 * 8 >>> 56);
                                }
                                var22_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                                var29_8 = new String[15];
                                var27_9 = 0;
                                var26_10 = "\u0018\u00cb\u0089&\u00cc\u001a\u00cfwC~\u00f5\u00d0\u00cd\u0097'\u00e0\\\u00e4\u00a6\u00bc\u001f\u00e8\u00e3\u00d6\u001dw1Y\u00060\u00e3\u008c\u00f6)\u00f6\u00cf\u00fc6\u00a9\u00d0\u0010s\u00c3\u009cB\u00dai\u0016\u001drw0\t\u00eb\u00c8\u00f7\u001f\u0010\u00e1\u00f8\u00ab,\u0001FT\u00928|a!\u001by@\u00e0\u0010\t\u0002\u00ce\u00d9\u0004!\u00e5R$.\u00cdNh\u0004\u0089j\u0010(K\u00d2\u00b8\u00f2\u001bO\u0011\u0002\u009ag\u0016M\u0015\u0083\u00b9\u0010\u0089(=z\u00a2\u00dee&\u00d0#M+K\u00a0'\u00d1\u0010:O\u0014&\u00e7>1\u001ex\u00b9\u0000N}\u00fc~3\u0010\u00e3\b\u00f0\u0012\u00db\u0090\u00ce\u00033\u00f5Y\u001aD\u00f4\u0003\u00b0(\u00afm\u00b0\u00d4\u00d8a'I\u009e\u00ea\u0003w\u00fa2\f\u009b\u008aG\u00dc\u00b28B,\r':\u00c3\u00de\u00b6\u00d3?\u00d4{kU,\u00cf\u00a5\u00d8\u00da\u0010\u0083\u008a\u0014\u00b2\u0084/8[\u00c2?\u00a6\u00f1\u00b7\u00a0{\u00bb\u0108\u00d5\u0099\u00a9\u0081\u00e1Ly&d\u00d2E\u00f26M\u0005\u00f7\u00f3\u00a6\u00b4\u00db\u00a2n\u00f2)\u00d4`z\u00b2:M\u00b8fW\u0003<\u00dbqkE\u001eu?\u0018]=\u00c8\u0095&eiI(\u0095 R\u00e0D\u00c6\\\u00a6\u0095!\u0016\u00cb\u00ab\u00a2\u00dcj\u00e6\u00e7S-\u0016\u0099\u00b9\u0095\u00a7\u00a0\u00e8\u00ad\u00bc\n\u00f35\u00e2\u00a9\u0019\u0017\u00e1o\u0005\u00c6'\u00e8\r:,x\u009f\u00a8;\u00baev\u0091\u0088\u00felR*$\u00e3\u008f\u00a4<1\u0014\u00c1\u00fcf=z\u00eb\u0080\u00f1\u00b2\u00cf\u0097Y\u0004s\u00b1'\u0007\u009a\u0007\u00030l\u009aCH\u009e?\u00cd\u00d1Q\u0084\u0084(\u00a9$\u00bblK\u009e\u00a1V\u00ae\u00e2\u00ac:B\u009c\u00c3Z\u0013\u0086\u00efC\u00d3r\u00c6\u00d3\u00f8hGA\u0091\u00afi\u0011\u0087x\u0090'#\u00ed\u0094vm\f\u00fa,?\u00f9\u00fb0\u00e8fs\u001b\n\u00a9\u008d\u0002\u00fd:\u0018\u00b0@\u0006\u0092)\f\"\u009f\u00c2}\u0092S\u001e7A_I\u001au\u00e6\u00a6~\u00d8m'\u00cb\u00a7\u00c5\u0086P\u00b2,\u00a3\u0010\u009e1\u008a;\u00ade\u0082\u0093\u00b8)\u009e\u00beO\t\u0015\u0086\u00fa\u009a4$\u00a4\u0010\u001eg\u00dc\u0002\u00c6\u0083\u00c4\u00b5\u00fb\b\u009f9\u00e5)F_\u0010\u0087\u001eSo\u00ad\u0017\u009f\u00b6\u00a0\u00e09{\u0085\u00f2\u00bc0";
                                var28_11 = "\u0018\u00cb\u0089&\u00cc\u001a\u00cfwC~\u00f5\u00d0\u00cd\u0097'\u00e0\\\u00e4\u00a6\u00bc\u001f\u00e8\u00e3\u00d6\u001dw1Y\u00060\u00e3\u008c\u00f6)\u00f6\u00cf\u00fc6\u00a9\u00d0\u0010s\u00c3\u009cB\u00dai\u0016\u001drw0\t\u00eb\u00c8\u00f7\u001f\u0010\u00e1\u00f8\u00ab,\u0001FT\u00928|a!\u001by@\u00e0\u0010\t\u0002\u00ce\u00d9\u0004!\u00e5R$.\u00cdNh\u0004\u0089j\u0010(K\u00d2\u00b8\u00f2\u001bO\u0011\u0002\u009ag\u0016M\u0015\u0083\u00b9\u0010\u0089(=z\u00a2\u00dee&\u00d0#M+K\u00a0'\u00d1\u0010:O\u0014&\u00e7>1\u001ex\u00b9\u0000N}\u00fc~3\u0010\u00e3\b\u00f0\u0012\u00db\u0090\u00ce\u00033\u00f5Y\u001aD\u00f4\u0003\u00b0(\u00afm\u00b0\u00d4\u00d8a'I\u009e\u00ea\u0003w\u00fa2\f\u009b\u008aG\u00dc\u00b28B,\r':\u00c3\u00de\u00b6\u00d3?\u00d4{kU,\u00cf\u00a5\u00d8\u00da\u0010\u0083\u008a\u0014\u00b2\u0084/8[\u00c2?\u00a6\u00f1\u00b7\u00a0{\u00bb\u0108\u00d5\u0099\u00a9\u0081\u00e1Ly&d\u00d2E\u00f26M\u0005\u00f7\u00f3\u00a6\u00b4\u00db\u00a2n\u00f2)\u00d4`z\u00b2:M\u00b8fW\u0003<\u00dbqkE\u001eu?\u0018]=\u00c8\u0095&eiI(\u0095 R\u00e0D\u00c6\\\u00a6\u0095!\u0016\u00cb\u00ab\u00a2\u00dcj\u00e6\u00e7S-\u0016\u0099\u00b9\u0095\u00a7\u00a0\u00e8\u00ad\u00bc\n\u00f35\u00e2\u00a9\u0019\u0017\u00e1o\u0005\u00c6'\u00e8\r:,x\u009f\u00a8;\u00baev\u0091\u0088\u00felR*$\u00e3\u008f\u00a4<1\u0014\u00c1\u00fcf=z\u00eb\u0080\u00f1\u00b2\u00cf\u0097Y\u0004s\u00b1'\u0007\u009a\u0007\u00030l\u009aCH\u009e?\u00cd\u00d1Q\u0084\u0084(\u00a9$\u00bblK\u009e\u00a1V\u00ae\u00e2\u00ac:B\u009c\u00c3Z\u0013\u0086\u00efC\u00d3r\u00c6\u00d3\u00f8hGA\u0091\u00afi\u0011\u0087x\u0090'#\u00ed\u0094vm\f\u00fa,?\u00f9\u00fb0\u00e8fs\u001b\n\u00a9\u008d\u0002\u00fd:\u0018\u00b0@\u0006\u0092)\f\"\u009f\u00c2}\u0092S\u001e7A_I\u001au\u00e6\u00a6~\u00d8m'\u00cb\u00a7\u00c5\u0086P\u00b2,\u00a3\u0010\u009e1\u008a;\u00ade\u0082\u0093\u00b8)\u009e\u00beO\t\u0015\u0086\u00fa\u009a4$\u00a4\u0010\u001eg\u00dc\u0002\u00c6\u0083\u00c4\u00b5\u00fb\b\u009f9\u00e5)F_\u0010\u0087\u001eSo\u00ad\u0017\u009f\u00b6\u00a0\u00e09{\u0085\u00f2\u00bc0".length();
                                var25_12 = 40;
                                var24_13 = -1;
lbl29:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder136 = ++var24_13;
                                    EnumHolder137 = var26_10.substring(EnumHolder136, EnumHolder136 + var25_12);
                                    ReflectionUtil157 = -1;
                                    break block25;
                                    break;
                                }
lbl34:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = ClickGuiScreen.a(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    var26_10 = "\u00e1\u00ac\u00cbj%\u00dd\u00c2I\u00fc\u00b5\u00d8)\u00fd\u0099\u00eb\u0012 9>T\u00de\u007fkVTm\u0097\u00a6\u00a5\u00fcy\u0090Y\u00b7\u0014\u00ed\u00c0\u0082\u0017\u00a2[\u00b0\\5\u009d\u00e8k\u00f3\u00a4\u00d3\u00ce\u00e7\u008127\u000e(K\u00d01\u00d1\u00d7)1\u0014\u00f84\"\u00ce\u00f8\u0017\u0084\u00a6x\f\u0019\u00fb\u0012yU\u00ad\u00f0p\u0013R\u0018;\u00e7\u00b4\u001d\u0083\u00ef\u00f7/D\u00fd\u00e1";
                                    var28_11 = "\u00e1\u00ac\u00cbj%\u00dd\u00c2I\u00fc\u00b5\u00d8)\u00fd\u0099\u00eb\u0012 9>T\u00de\u007fkVTm\u0097\u00a6\u00a5\u00fcy\u0090Y\u00b7\u0014\u00ed\u00c0\u0082\u0017\u00a2[\u00b0\\5\u009d\u00e8k\u00f3\u00a4\u00d3\u00ce\u00e7\u008127\u000e(K\u00d01\u00d1\u00d7)1\u0014\u00f84\"\u00ce\u00f8\u0017\u0084\u00a6x\f\u0019\u00fb\u0012yU\u00ad\u00f0p\u0013R\u0018;\u00e7\u00b4\u001d\u0083\u00ef\u00f7/D\u00fd\u00e1".length();
                                    var25_12 = 56;
                                    var24_13 = -1;
lbl43:
                                    // WatermarkWidget sources

                                    while (true) {
                                        RenderUtil08 = ++var24_13;
                                        EnumHolder137 = var26_10.substring(RenderUtil08, RenderUtil08 + var25_12);
                                        ReflectionUtil157 = 0;
                                        break block25;
                                        break;
                                    }
                                    break;
                                }
lbl48:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = ClickGuiScreen.a(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    break block26;
                                    break;
                                }
                            }
                            var30_14 = var22_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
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
                        ClickGuiScreen.b = var29_8;
                        ClickGuiScreen.c = new String[15];
                        ClickGuiScreen.h = new HashMap<K, V>(13);
                        var11_15 = Cipher.getInstance("DES/CBC/NoPadding");
                        ItemUtil10 = SecretKeyFactory.getInstance("DES");
                        v10 = new byte[8];
                        v11 = v10;
                        v10[0] = (byte)(var31 >>> 56);
                        for (var12_16 = 1; var12_16 < 8; ++var12_16) {
                            v11 = v11;
                            v11[var12_16] = (byte)(var31 << var12_16 * 8 >>> 56);
                        }
                        var11_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                        var17_17 = new long[7];
                        var14_18 = 0;
                        var15_19 = "a\u00b0`\u009e\u000b{<\u0087O\u00b5\u0083\u00e6c\u00f9~\u0096\u00c5Y\u00ab\u00ec\u0013n\u001a\u00f4\u00b9\u008aE\u00bc\u00d2,\u00fe\u001bJs\u00a52 ;JV";
                        var16_20 = "a\u00b0`\u009e\u000b{<\u0087O\u00b5\u0083\u00e6c\u00f9~\u0096\u00c5Y\u00ab\u00ec\u0013n\u001a\u00f4\u00b9\u008aE\u00bc\u00d2,\u00fe\u001bJs\u00a52 ;JV".length();
                        var13_21 = 0;
                        while (true) {
                            var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                            v12 = var17_17;
                            v13 = var14_18++;
                            v14 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                            v15 = -1;
                            break block27;
                            break;
                        }
lbl87:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_21 < var16_20) ** continue;
                            var15_19 = "\u0011f \u00de\u00a0[\u0082\u0011\u0012G\u00ce\u0003G\u00f4\u00df\u00c0";
                            var16_20 = "\u0011f \u00de\u00a0[\u0082\u0011\u0012G\u00ce\u0003G\u00f4\u00df\u00c0".length();
                            var13_21 = 0;
                            while (true) {
                                var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                                v12 = var17_17;
                                v13 = var14_18++;
                                v14 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                                v15 = 0;
                                break block27;
                                break;
                            }
                            break;
                        }
lbl100:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_21 < var16_20) ** continue;
                            break block28;
                            break;
                        }
                    }
                    var19_23 = v14;
                    var21_24 = var11_15.doFinal(new byte[]{(byte)(var19_23 >>> 56), (byte)(var19_23 >>> 48), (byte)(var19_23 >>> 40), (byte)(var19_23 >>> 32), (byte)(var19_23 >>> 24), (byte)(var19_23 >>> 16), (byte)(var19_23 >>> 8), (byte)var19_23});
                    v16 = ((long)var21_24[0] & 255L) << 56 | ((long)var21_24[1] & 255L) << 48 | ((long)var21_24[WatermarkWidget] & 255L) << 40 | ((long)var21_24[3] & 255L) << 32 | ((long)var21_24[4] & 255L) << 24 | ((long)var21_24[5] & 255L) << 16 | ((long)var21_24[6] & 255L) << 8 | (long)var21_24[7] & 255L;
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
                ClickGuiScreen.f = var17_17;
                ClickGuiScreen.g = new Integer[7];
                var1_25 = Cipher.getInstance("DES/CBC/NoPadding");
                v17 = SecretKeyFactory.getInstance("DES");
                v18 = new byte[8];
                v19 = v18;
                v18[0] = (byte)(var31 >>> 56);
                for (var2_26 = 1; var2_26 < 8; ++var2_26) {
                    v19 = v19;
                    v19[var2_26] = (byte)(var31 << var2_26 * 8 >>> 56);
                }
                var1_25.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
                var0_27 = new long[WatermarkWidget];
                var4_28 = 0;
                var5_29 = "<\u00a7\u00aaEGH\u00f8$\u00ddY\u00b8\u00c5k*\u00db\u0006";
                var6_30 = "<\u00a7\u00aaEGH\u00f8$\u00ddY\u00b8\u00c5k*\u00db\u0006".length();
                var3_31 = 0;
                while (true) {
                    break block29;
                    break;
                }
lbl134:
                // 1 sources

                while (true) {
                    var0_27[v20] = ((long)var10_34[0] & 255L) << 56 | ((long)var10_34[1] & 255L) << 48 | ((long)var10_34[WatermarkWidget] & 255L) << 40 | ((long)var10_34[3] & 255L) << 32 | ((long)var10_34[4] & 255L) << 24 | ((long)var10_34[5] & 255L) << 16 | ((long)var10_34[6] & 255L) << 8 | (long)var10_34[7] & 255L;
                    if (var3_31 < var6_30) ** continue;
                    break block30;
                    break;
                }
            }
            var7_32 = var5_29.substring(var3_31, var3_31 += 8).getBytes("ISO-8859-1");
            v20 = var4_28++;
            var8_33 = ((long)var7_32[0] & 255L) << 56 | ((long)var7_32[1] & 255L) << 48 | ((long)var7_32[WatermarkWidget] & 255L) << 40 | ((long)var7_32[3] & 255L) << 32 | ((long)var7_32[4] & 255L) << 24 | ((long)var7_32[5] & 255L) << 16 | ((long)var7_32[6] & 255L) << 8 | (long)var7_32[7] & 255L;
            var10_34 = var1_25.doFinal(new byte[]{(byte)(var8_33 >>> 56), (byte)(var8_33 >>> 48), (byte)(var8_33 >>> 40), (byte)(var8_33 >>> 32), (byte)(var8_33 >>> 24), (byte)(var8_33 >>> 16), (byte)(var8_33 >>> 8), (byte)var8_33});
            ** while (true)
        }
        ClickGuiScreen.D = new ClickGuiScreen(var35_2);
        ClickGuiScreen.H = true;
        var40_35 = ConfigParser.w.D();
        var41_36 = false;
        var42_37 = var40_35;
        var43_38 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var40_35, (int)ClickGuiScreen.b("u", (int)5023, (long)(6055341724207935659L ^ var31))));
        var44_39 = false;
        var45_40 = 0;
        for (T var47_42 : var42_37) {
            var48_43 = var45_40++;
            try {
                if (var48_43 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
            }
            catch (NumberFormatException v21) {
                throw ReflectionInterop.a("A", (Object)v21, (long)-4567128228349435970L, (long)var31);
            }
            var49_44 = (ReflectionUtil80)var47_42;
            var50_45 = var48_43;
            var52_47 = var43_38;
            var51_46 = false;
            var52_47.add(new GuiRenderer(var49_44, var50_45, var33Fixall));
        }
        ClickGuiScreen.F = (List)var43_38;
        ClickGuiScreen.V = new ClickGuiState(Easing.OUT_BACK, var0_27[0], (short)var37_3, (short)var38_4, var39_5);
        ClickGuiScreen.X = new ClickGuiState(Easing.IN_QUAD, var0_27[1], (short)var37_3, (short)var38_4, var39_5);
    }

    public static void g(String[] stringArray) {
        s = stringArray;
    }

    public static String[] t() {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x29B;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/ClickGuiScreen", exception);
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
            ClickGuiScreen.c[n11] = ClickGuiScreen.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ClickGuiScreen.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ClickGuiScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2228;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/ClickGuiScreen", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ClickGuiScreen.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ClickGuiScreen.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ClickGuiScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClickGuiScreen.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClickGuiScreen.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

