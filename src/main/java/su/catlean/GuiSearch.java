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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.minecraft.block.Block;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.GuiElement;
import su.catlean.LambdaFn05;
import su.catlean.GuiUtil14;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ChatMacro;
import su.catlean.SettingMacro;
import su.catlean.Bind;
import su.catlean.ReflectionUtil103;
import su.catlean.InteractionManager;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.Internal34;
import su.catlean.Easing;
import su.catlean.ConfigParser;
import su.catlean.ItemMacro;
import su.catlean.SettingBase;

public final class GuiSearch
extends GuiPanel {
    @NotNull
    public static final GuiSearch G;
    @NotNull
    private static final List T;
    @Nullable
    private static GuiUtil14 m;
    @Nullable
    private static GuiUtil14 z;
    @Nullable
    private static GuiUtil14 j;
    private static boolean t;
    @Nullable
    private static GuiElement u;
    @Nullable
    private static GuiElement x;
    @NotNull
    private static final ClickGuiState R;
    @NotNull
    private static final ClickGuiState F;
    @NotNull
    private static final ClickGuiState a;
    private static boolean W;
    private static float i;
    @NotNull
    private static final LambdaFn05 v;
    @NotNull
    private static final LambdaFn05 E;
    @NotNull
    private static final LambdaFn05 q;
    @NotNull
    private static final LambdaFn05 g;
    @NotNull
    private static final LambdaFn05 H;
    @NotNull
    private static final LambdaFn05 O;
    @NotNull
    private static final LambdaFn05 M;
    private static boolean d;
    private static final long b;
    private static final String[] h;
    private static final String[] s;
    private static final Map w;
    private static final long[] B;
    private static final Integer[] D;
    private static final Map K;

    private GuiSearch(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4DF545525F81L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        super((String)((Object)GuiSearch.b("u", (int)26099, (long)(0x7F7C10F1D1E76DEAL ^ l10))), (short)n10, n11, n12, 0.0f, 0.0f, 0.0f, 0.0f, (int)GuiSearch.d("a", (int)7848, (long)(0x60B1C1777A2680F2L ^ l10)), null);
    }

    @NotNull
    public final List I() {
        return T;
    }

    @Nullable
    public final GuiUtil14 g() {
        return m;
    }

    public final void G(@Nullable GuiUtil14 dx2) {
        m = dx2;
    }

    @Nullable
    public final GuiUtil14 G() {
        return j;
    }

    public final void H(@Nullable GuiUtil14 dx2) {
        j = dx2;
    }

    public final boolean M() {
        return t;
    }

    public final void y(boolean bl2) {
        t = bl2;
    }

    @Nullable
    public final GuiElement f() {
        return u;
    }

    public final void i(@Nullable GuiElement d32) {
        u = d32;
    }

    @Nullable
    public final GuiElement p() {
        return x;
    }

    public final void f(@Nullable GuiElement d32) {
        x = d32;
    }

    @NotNull
    public final ClickGuiState r() {
        return R;
    }

    @Override
    public void y(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0x4B6B8BFDA2D9L;
        long l13 = l11 ^ 0x662BA079E18EL;
        T.clear();
        Iterable iterable = InteractionManager.n.i(l12);
        boolean bl2 = false;
        for (Object t10 : iterable) {
            Internal34 s62 = (Internal34)t10;
            boolean bl3 = false;
            T.add(new GuiElement(l13, s62));
            if (l10 <= 0L) break;
            if (l10 > 0L) continue;
            break;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void X(@NotNull DrawContext context, int mouseX, long a, int mouseY) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [53[DOLOOP]], but top level block is 57[SIMPLE_IF_TAKEN]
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

    @Override
    public void Z(int keyCode, int scanCode, int modifiers, long a10) {
        block9: {
            long l10;
            block10: {
                block11: {
                    long l11 = a10;
                    long l12 = l11 ^ 0x40B33FFD6D74L;
                    int n10 = (int)(l12 >>> 32);
                    int n11 = (int)(l12 << 32 >>> 48);
                    int n12 = (int)(l12 << 48 >>> 48);
                    l10 = l11 ^ 0L;
                    long l13 = l11 ^ 0x31626B68117DL;
                    CallSite callSite = ReflectionInterop.a("A", (long)4238345294327009069L, (long)a10);
                    try {
                        Object object;
                        try {
                            try {
                                try {
                                    if (callSite != null) break block9;
                                    if (x == null) break block10;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4203412960904291451L, (long)a10);
                                }
                                object = x;
                                if (object == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4203412960904291451L, (long)a10);
                            }
                            if ((object = ((GuiElement)object).i()) != null) {
                            }
                            break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4203412960904291451L, (long)a10);
                        }
                        object.d(l13, new Bind(keyCode, n10, (char)n11, false, (char)n12, false, (int)GuiSearch.d("a", (int)840, (long)(0x66A5030CF334DF8FL ^ a10)), null));
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4203412960904291451L, (long)a10);
                    }
                }
                x = null;
                return;
            }
            super.Z(keyCode, scanCode, modifiers, l10);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void T(float mX, float mY, int button, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [21[CASE]], but top level block is 15[TRYBLOCK]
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
    public void D(double mouseX, long a, double mouseY, double amount) {
        block29: {
            block27: {
                block26: {
                    block28: {
                        block25: {
                            block23: {
                                block22: {
                                    block24: {
                                        block21: {
                                            var10_5 = this.h();
                                            var9_6 = ReflectionInterop.a("A", (long)5706825155263675086L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.h() + 76.0f);
                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    Proxy = var9_6;
                                                    if (a >= 0L) {
                                                        if (Proxy != null) break block21;
                                                        if (EnumHolder135 > 0) break block22;
                                                    }
                                                    ** GOTO lbl24
                                                }
                                                catch (NoWhenBranchMatchedException ShaderManager) {
                                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)5743939426434109848L, (long)a);
                                                }
                                                cfr_tempFixall = (double)var10_5 - mouseX;
                                                EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)5743939426434109848L, (long)a);
                                            }
                                        }
                                        try {
                                            try {
                                                Proxy = var9_6;
lbl24:
                                                // WatermarkWidget sources

                                                if (Proxy != null) break block23;
                                                if (EnumHolder135 > 0) break block24;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5743939426434109848L, (long)a);
                                            }
                                            EnumHolder135 = (double)true;
                                            break block23;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5743939426434109848L, (long)a);
                                        }
                                    }
                                    EnumHolder135 = (double)false;
                                    break block23;
                                }
                                EnumHolder135 = (double)false;
                            }
                            if (EnumHolder135 == false) break block29;
                            var10_5 = this.R();
                            try {
                                try {
                                    cfr_temp_2 = mouseY - (double)(this.R() + this.t() - WatermarkWidget.0f);
                                    EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    ReflectionUtil157 = var9_6;
                                    if (a > 0L) {
                                        if (ReflectionUtil157 != null) break block25;
                                        if (EnumHolder137 > 0) break block26;
                                    }
                                    ** GOTO lbl62
                                }
                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5743939426434109848L, (long)a);
                                }
                                cfr_temp_3 = (double)var10_5 - mouseY;
                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            }
                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5743939426434109848L, (long)a);
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var9_6;
lbl62:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 != null) break block27;
                                if (EnumHolder137 > 0) break block28;
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw ReflectionInterop.a("A", (Object)v10, (long)5743939426434109848L, (long)a);
                            }
                            EnumHolder137 = (double)true;
                            break block27;
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw ReflectionInterop.a("A", (Object)v11, (long)5743939426434109848L, (long)a);
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block27;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    GuiSearch.i += (float)amount * 7.0f;
                    GuiSearch.i = Math.clamp(GuiSearch.i, (float)GuiSearch.T.size() * -29.0f, 0.0f);
                }
            }
            catch (NoWhenBranchMatchedException v12) {
                throw ReflectionInterop.a("A", (Object)v12, (long)5743939426434109848L, (long)a);
            }
        }
    }

    private static final Unit U(LambdaFn05 dj2) {
        block4: {
            long l10 = b ^ 0x32CEEB32D8A5L;
            long l11 = l10 ^ 0x3A6C53DFEF3CL;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x422CB80D30BD336FL ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = u;
                    if (object == null || (object = ((GuiElement)object).i()) == null) break block4;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4700543824734281493L, (long)l10);
                }
                object.T(dj2.f(), l11);
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4700543824734281493L, (long)l10);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit g(LambdaFn05 dj2) {
        Internal34 s62;
        long l10;
        long l11;
        block14: {
            block13: {
                Internal34 s63;
                CallSite callSite;
                block12: {
                    block11: {
                        l11 = b ^ 0x4EA84D19FB76L;
                        l10 = l11 ^ 0x12BC223E1B42L;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)7092314634210514832L, (long)l11);
                        long cfr_ignored_0 = 0x422CC46B969610BCL ^ l11;
                        Intrinsics.checkNotNullParameter(dj2, "it");
                        callSite = callSite2;
                        try {
                            GuiElement d32;
                            try {
                                if (callSite != null || (d32 = u) == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7127179311800024262L, (long)l11);
                            }
                            s63 = d32.i();
                            break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7127179311800024262L, (long)l11);
                        }
                    }
                    s63 = null;
                }
                try {
                    if (!(s63 instanceof ChatMacro)) {
                        return Unit.INSTANCE;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7127179311800024262L, (long)l11);
                }
                try {
                    GuiElement d33;
                    try {
                        if (callSite != null || (d33 = u) == null) break block13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7127179311800024262L, (long)l11);
                    }
                    s62 = d33.i();
                    break block14;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7127179311800024262L, (long)l11);
                }
            }
            s62 = null;
        }
        long cfr_ignoredFixall = 0x6DCBF92B51684B54L ^ l11;
        Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.ChatMacro");
        ((ChatMacro)s62).W(l10, dj2.f());
        return Unit.INSTANCE;
    }

    private static final Unit w(LambdaFn05 dj2) {
        Internal34 s62;
        int n10;
        int n11;
        int n12;
        long l10;
        block14: {
            block13: {
                Internal34 s63;
                CallSite callSite;
                block12: {
                    block11: {
                        l10 = b ^ 0x19ED47375B06L;
                        long l11 = l10 ^ 0x1850BE6B3ABEL;
                        n12 = (int)(l11 >>> 32);
                        n11 = (int)(l11 << 32 >>> 56);
                        n10 = (int)(l11 << 40 >>> 40);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-4459511614982146080L, (long)l10);
                        long cfr_ignored_0 = 0x422C932E9CB8B0CCL ^ l10;
                        Intrinsics.checkNotNullParameter(dj2, "it");
                        callSite = callSite2;
                        try {
                            GuiElement d32;
                            try {
                                if (callSite != null || (d32 = u) == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4424640847393006410L, (long)l10);
                            }
                            s63 = d32.i();
                            break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4424640847393006410L, (long)l10);
                        }
                    }
                    s63 = null;
                }
                try {
                    if (!(s63 instanceof ItemMacro)) {
                        return Unit.INSTANCE;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4424640847393006410L, (long)l10);
                }
                try {
                    GuiElement d33;
                    try {
                        if (callSite != null || (d33 = u) == null) break block13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4424640847393006410L, (long)l10);
                    }
                    s62 = d33.i();
                    break block14;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4424640847393006410L, (long)l10);
                }
            }
            s62 = null;
        }
        long cfr_ignoredFixall = 0x28599B9904FA3073L ^ l10;
        Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.ItemMacro");
        ((ItemMacro)s62).E(n12, (byte)n11, dj2.f(), n10);
        return Unit.INSTANCE;
    }

    private static final Unit d(LambdaFn05 dj2) {
        Internal34 s62;
        int n10;
        int n11;
        int n12;
        long l10;
        block14: {
            block13: {
                Internal34 s63;
                CallSite callSite;
                block12: {
                    block11: {
                        l10 = b ^ 0x448D7805BF56L;
                        long l11 = l10 ^ 0x7C29927365E0L;
                        n12 = (int)(l11 >>> 32);
                        n11 = (int)(l11 << 32 >>> 48);
                        n10 = (int)(l11 << 48 >>> 48);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)2759858506435679152L, (long)l10);
                        long cfr_ignored_0 = 0x422CCE4EA38A549CL ^ l10;
                        Intrinsics.checkNotNullParameter(dj2, "it");
                        callSite = callSite2;
                        try {
                            GuiElement d32;
                            try {
                                if (callSite != null || (d32 = u) == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2794723226604157158L, (long)l10);
                            }
                            s63 = d32.i();
                            break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2794723226604157158L, (long)l10);
                        }
                    }
                    s63 = null;
                }
                try {
                    if (!(s63 instanceof SettingMacro)) {
                        return Unit.INSTANCE;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2794723226604157158L, (long)l10);
                }
                try {
                    GuiElement d33;
                    try {
                        if (callSite != null || (d33 = u) == null) break block13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2794723226604157158L, (long)l10);
                    }
                    s62 = d33.i();
                    break block14;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2794723226604157158L, (long)l10);
                }
            }
            s62 = null;
        }
        long cfr_ignoredFixall = 0x6AECB01C9A53208CL ^ l10;
        Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.SettingMacro");
        ((SettingMacro)s62).r(n12, (char)n11, n10, dj2.f());
        return Unit.INSTANCE;
    }

    private static final Unit N(LambdaFn05 dj2) {
        List list;
        LambdaFn05 dj3;
        SettingMacro mt2;
        long l10;
        long l11;
        long l12;
        block30: {
            block27: {
                Collection collection;
                LambdaFn05 dj4;
                block29: {
                    Iterable iterable;
                    Object object;
                    CallSite callSite;
                    long l13;
                    block28: {
                        ModuleBase k92;
                        Iterable iterable2;
                        block26: {
                            Object v11;
                            block25: {
                                Internal34 s62;
                                block24: {
                                    block23: {
                                        Internal34 s63;
                                        block22: {
                                            block21: {
                                                long l14 = l13 = b ^ 0x7478EEAC8E67L;
                                                l12 = l14 ^ 0x6E1E064EC0FFL;
                                                l11 = l14 ^ 0x1CC703DD1A5EL;
                                                l10 = l14 ^ 0x5F046BE4F657L;
                                                CallSite callSite2 = ReflectionInterop.a("A", (long)1692733635525436033L, (long)l13);
                                                long cfr_ignored_0 = 0x24BBDB7BAD99DD87L ^ l13;
                                                Intrinsics.checkNotNullParameter(dj2, "it");
                                                callSite = callSite2;
                                                try {
                                                    GuiElement d32;
                                                    try {
                                                        if (callSite != null || (d32 = u) == null) break block21;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                                                    }
                                                    s63 = d32.i();
                                                    break block22;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                                                }
                                            }
                                            s63 = null;
                                        }
                                        try {
                                            if (!(s63 instanceof SettingMacro)) {
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                                        }
                                        try {
                                            GuiElement d33;
                                            try {
                                                if (callSite != null || (d33 = u) == null) break block23;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                                            }
                                            s62 = d33.i();
                                            break block24;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                                        }
                                    }
                                    s62 = null;
                                }
                                long cfr_ignoredFixall = 0x346172D150FA29D9L ^ l13;
                                Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.SettingMacro");
                                mt2 = (SettingMacro)s62;
                                boolean bl2 = false;
                                iterable2 = ConfigParser.w.r();
                                dj4 = dj2;
                                boolean bl3 = false;
                                block16: for (Object t10 : iterable2) {
                                    v11 = t10;
                                    do {
                                        object = v11;
                                        boolean bl4 = false;
                                        if (!Intrinsics.areEqual(((ModuleBase)object).D(), mt2.m())) continue block16;
                                        v11 = t10;
                                    } while (callSite != null);
                                    break block25;
                                }
                                v11 = null;
                            }
                            dj3 = dj4;
                            ModuleBase k93 = v11;
                            try {
                                k92 = k93;
                                if (callSite != null) break block26;
                                if (k92 == null) break block27;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                            }
                            k92 = k93;
                        }
                        iterable2 = k92.B();
                        try {
                            try {
                                iterable = iterable2;
                                if (callSite != null) break block28;
                                if (iterable == null) break block27;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                            }
                            iterable = iterable2;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1727668127844469207L, (long)l13);
                        }
                    }
                    Iterable iterable3 = iterable;
                    dj4 = dj3;
                    boolean bl5 = false;
                    object = iterable3;
                    Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, (int)GuiSearch.d("a", (int)8461, (long)(0x3FF9E65651DDD062L ^ l13))));
                    boolean bl6 = false;
                    Iterator iterator2 = object.iterator();
                    while (iterator2.hasNext()) {
                        Object t11 = iterator2.next();
                        collection = collectioPhaseWidget;
                        SettingBase zf2 = (SettingBase)t11;
                        if (callSite == null) {
                            Collection collection3 = collection;
                            boolean bl7 = false;
                            collection3.add(zf2.M());
                            if (callSite == null) continue;
                        }
                        break block29;
                    }
                    collection = collectioPhaseWidget;
                }
                list = (List)collection;
                dj3 = dj4;
                break block30;
            }
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        dj3.u(l10, new ReflectionUtil103(list2, l12));
        mt2.U(l11, dj2.f());
        return Unit.INSTANCE;
    }

    private static final Unit c(LambdaFn05 dj2) {
        Internal34 s62;
        int n10;
        int n11;
        int n12;
        long l10;
        block14: {
            block13: {
                Internal34 s63;
                CallSite callSite;
                block12: {
                    block11: {
                        l10 = b ^ 0x10D6E604B5EAL;
                        long l11 = l10 ^ 0x1921AFD0544CL;
                        n12 = (int)(l11 >>> 48);
                        n11 = (int)(l11 << 16 >>> 32);
                        n10 = (int)(l11 << 48 >>> 48);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)3238273863317018892L, (long)l10);
                        long cfr_ignored_0 = 0x422C9A153D8B5E20L ^ l10;
                        Intrinsics.checkNotNullParameter(dj2, "it");
                        callSite = callSite2;
                        try {
                            GuiElement d32;
                            try {
                                if (callSite != null || (d32 = u) == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3203341005667906138L, (long)l10);
                            }
                            s63 = d32.i();
                            break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3203341005667906138L, (long)l10);
                        }
                    }
                    s63 = null;
                }
                try {
                    if (!(s63 instanceof SettingMacro)) {
                        return Unit.INSTANCE;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3203341005667906138L, (long)l10);
                }
                try {
                    GuiElement d33;
                    try {
                        if (callSite != null || (d33 = u) == null) break block13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3203341005667906138L, (long)l10);
                    }
                    s62 = d33.i();
                    break block14;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3203341005667906138L, (long)l10);
                }
            }
            s62 = null;
        }
        long cfr_ignoredFixall = 0x6AECE44704522A30L ^ l10;
        Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.SettingMacro");
        ((SettingMacro)s62).v((char)n12, dj2.f(), n11, n10);
        return Unit.INSTANCE;
    }

    private static final Unit k(LambdaFn05 dj2) {
        Internal34 s62;
        long l10;
        long l11;
        block14: {
            block13: {
                Internal34 s63;
                CallSite callSite;
                block12: {
                    block11: {
                        l11 = b ^ 0x767E8E61C81L;
                        l10 = l11 ^ 0x1FA32F8CE2C8L;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-8819245048205676441L, (long)l11);
                        long cfr_ignored_0 = 0x422C8DA43369F74BL ^ l11;
                        Intrinsics.checkNotNullParameter(dj2, "it");
                        callSite = callSite2;
                        try {
                            GuiElement d32;
                            try {
                                if (callSite != null || (d32 = u) == null) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8854188891974558927L, (long)l11);
                            }
                            s63 = d32.i();
                            break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8854188891974558927L, (long)l11);
                        }
                    }
                    s63 = null;
                }
                try {
                    if (!(s63 instanceof SettingMacro)) {
                        return Unit.INSTANCE;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8854188891974558927L, (long)l11);
                }
                try {
                    GuiElement d33;
                    try {
                        if (callSite != null || (d33 = u) == null) break block13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8854188891974558927L, (long)l11);
                    }
                    s62 = d33.i();
                    break block14;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8854188891974558927L, (long)l11);
                }
            }
            s62 = null;
        }
        long cfr_ignoredFixall = 0x6AECF3F60AB0835BL ^ l11;
        Intrinsics.checkNotNull(s62, "null cannot be cast AutoArmor non-null type su.catlean.client.services.client.macro.SettingMacro");
        ((SettingMacro)s62).b(l10, dj2.f());
        return Unit.INSTANCE;
    }

    private static final Unit C() {
        long l10 = b ^ 0x624B5B761344L;
        long l11 = l10 ^ 0x2999DDE45DFAL;
        GuiElement d32 = u;
        Intrinsics.checkNotNull(d32);
        InteractionManager.ReflectionUtil98.e(l11, d32.i());
        Collection collection = T;
        GuiElement d33 = u;
        TypeIntrinsics.asMutableCollection(collection).remove(d33);
        u = null;
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    static {
        block29: {
            block28: {
                block27: {
                    block26: {
                        block25: {
                            block24: {
                                GuiSearch.b = KeyCombiner.a(-8765966005393502134L, 4503337001659256346L, MethodHandles.lookup().lookupClass()).a(85483674665653L);
                                EnumHolder135 = var31 = GuiSearch.b ^ 80360544695342L;
                                var33Fixall = EnumHolder135 ^ 87574568836407L;
                                var35_2 = EnumHolder135 ^ 49556747890966L;
                                var37_3 = EnumHolder135 ^ 91742872943286L;
                                Proxy = EnumHolder135 ^ 22436217063642L;
                                var39_4 = (int)(Proxy >>> 32);
                                var40_5 = (int)(Proxy << 32 >>> 48);
                                var41_6 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 1369732530307L;
                                var42_7 = (int)(ShaderManager >>> 48);
                                var43_8 = (int)(ShaderManager << 16 >>> 48);
                                var44_9 = (int)(ShaderManager << 32 >>> 32);
                                var45_10 = EnumHolder135 ^ 77705518845296L;
                                GuiSearch.w = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (boolean)false, (long)-1345429454830787586L, (long)var31);
                                var22_11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_12 = 1; var23_12 < 8; ++var23_12) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_12] = (byte)(var31 << var23_12 * 8 >>> 56);
                                }
                                var22_11.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_13 = new String[33];
                                var27_14 = 0;
                                var26_15 = "\u0011L\u00b2\u0083-v\u00d8&\u0006\u0010\u00c2N\u00e2d\u00b91 \u001f\\}\b\u001c\u00d9:\u00ff)\u0091C\r\u00cb\u00c1>\u00d2`\u00fd\u00ba\u001c\f\u009e\u00cb(R\u00ee\u00cc\u00cb\u0001\u00ea\u00a5w\u00b5\u00145\u00a8\u00d4n:\u00cb\u00c5`\u00a4\u00f9\u00e7\u00b8\u0013\u000fHu\u008d\u00a0\u0014\u00f2?\u00c4=\u0084N\u00f7\u00d4\"\u00c7\u0012\u00902N\u0081\u00f0\u00c4\u00b2\u008d\u001e\u00d0+!\u0093\u008a\u00d8\u00f4\u00a8\u00e8-{c+\u00c42w\u001d\u00bb\u00c7\u00d1\u00d1\u0095\u007f\u00ea9P\u00e5\u00c5\u00bf\u00a31\u00ac\u00cc\u00ca:\u00e5\u00c2\u001a\u00e0\u009e\u00add\u008b\u0089\u0000\t\u00cd\u00da\u008dee\u0003\u00ba\u0084\u001b*\u00cf\u0016&\u0081\u0006\u0094\u0001S\u00c18\u00b8\u00bc=*\u0012\u00d1\u0091\u00ab\u008a\u00a8\u00a4\u00cc\u00e1\n\u000f\u0097[\u00d3\u00fec\u0007\u0098J;\u0012B_\u00b1)Pr\u0099\u0098\u00eb\u00bf\u001c\u00b1\u00aa\b\u009f\u00f8u\u00cd\u009e*\u00d7y\u00ca%E,Y\u00d2\u0002\u0092\u00c0\u00a2\u00b9 r\u00d5\u00af'Y\u001e\u00b7\u0015\u00e4\u00f1\u00f7\u0098\u0010\u00eai\u00d8-s\u009d+\u00b3\u00e5,\u00e4\u0019\u00b6|\u00e3w&\u00dc\u0010]\u007f\u0017\u00a4\u009d\u0090l\u00b5IX\u00e6A?X\u00c5x/@)\u0016\u00d9\u00f9Z\u0000J\u001b\u001ax&\u0006G\u0086\u00ad\u0092<\u00db\u0016\u00a8S\u000b;6HX\u00a8\u00f0Kg\u00041\u00a4\u0090\u00ddSc]\u007fM\u00dayk\u00d2\u00ea\u00f2\u00e4\u008d\u00d3*\u00e2\u009ag\u00e1\u00e7\u0089\u00e1\u008b\u000bY\u00fe\u00de \u00b7\u00a4\u00df\u0007\u00a3tc\u00f4\u00d9\u0011h:\u00ae\u00ebP!\u008b\u0095\u00df\u00cbU\ngC\u00b4\u0007(\n\u0003\u0011\u00d1^\u00a8eP#\u00cfj\u00e7\u00fez\u00da\u00f0\u00bf\u00aa\u00f5\u00f6\u00ad>\u0019\u00b2\u0010!\u00a8\u0096\u008f\u00b1a\u008e4(v`D\u00b5\u001c\u00c1z\u0088\u008b\u0083\u00e7\u0007\u00c9s\u00e6\u00df\u00ecm\u00aa\u00c2j\u00fe\u00f8[\u0094\u00b3\u00c0\u008c\u0014w\u0002\u0093\u00f9\u00cf\u00be9\u00cfBnG\u00a5\u00d2\u0019%\u0013\u00e2d\u0019\u00ddU\u0081\u0015\u00d2ug\u00a0\u00b9\u00b6\u0004h?Y\u00fc\u008a\u00f9\u0080h\u00fc\u00ce\u00d5\u00fc\u0005\u0083\u0088\u0006\u00a7\u001e]A\u0097\u007f\u00e9\u009a\u00a8\u0012\u0080\u0015r\u008c\u0011XpP\u0099\u00a9\u001d*\u00b0\u0003\u009f.\u0090\u00cac+\u00d5\u00d6$\u0018c4\u00d3G\u009a\u0082\u009cb\r\u0085s\u00e8\u00bf\u0015\u00cc\b`\u001c\u00f2>p\u0000FT\u0091\u0001\u00e9a\u008f/-\u00bd\u0002So\u0010\u00a3>\u00ea\u00e8x\u00b1\u00996\u0002A\u00e8\u000b\u0006\u00b2\u00e3\u00da\u0010\u00e2\u00e1\u0014V\u00ea\u0012\u00ffX{+M\u0018\u00ad\u00d7\u0000\u00e8 \u0088\u00026\u0095\u00b6\u0097fWg\u0016Z\u008d\u00cfc\u00f5K\u00da\u00c9\u00c3M\u00c7ld\u00a6\t\u009eh\u00e8\u00c5t\u00fb~\u0010\u0094\u00bc\u00d6-\u00987\u0080QAQ\u0095Vj\u008fz)\u0010\u00b8K\u00b0\u0084l\u00f2S\u00b1K\u00de\u008eS3\u00c9\u00c0\u00b6\u0010NK\u0011\u00b6r\u00f6n\u00acgju\u008d\u00bc\u00b6\u00f9\u0002\u00103\u00f1\u00d6\u00a9\u00a6\u00b1\u007f\u00bd\u008d9r]WatermarkWidget}\u00af\u00f2\u0010\u00b3$\u0086v\u00b2\u00b2\u00fd`C(\u00f4\u009cq\u009d\u00f0\u00fb nh\u00e1\u00ee\u00dd_\u00bdS\u00b3\u00ddG2\u00922\u00daY'\u00de\u00c3\u00f8t\u00a9rR\u009f6\u00bb3\u00d9-\u009cE\u0018\u00e5\u0016\u0019\u0003\u001cM\u00faB=\u0004w.\u0001\u000f\u0099\u00db{\u0010I\u00bf2\u00d0\u0010d\u0010\u0006'\u00bc\u00da\u00d3\u008b\u00c6\u00b0yWd\u000b'\u0016/\u00ee\u0010\u00a9\u00eaTcP\u001b,i\b~\u00e4\u008bviw\u00d7(^y\u0006\u00dcR\u00c0\u00d3\u001f\u00a3\u008d\u0088\u0085\u008e\u0097\u00e6\u00e3d\n\u00f2\u00e3q\u0086O\u00d3\u001e\u0007\u00e8\u00d8\u0003\u00de\u00f3\u00fa\u00f1F\u00fe\u00b0v'\u0090\u00d9\u0010\u00e7\u001d\u00bb\u000fN\u00a7+\b\u00b9f\u0002\u000eR j\u001c\u0088H\u0017'\u00d8\u00ee\u00d4O\u0007}\u00e4\u001e$]\u009f<\u009c\u00d5\u0085\u00f6:\u00ec\u00c4\u0007\u00d7\u009b\u00dfT\u00e8\u0086\u009fSV\u009d\u0084&\u0003\u0010e\u00b0\u00c0\u008a\u0014\u0015\u00a8\u009d\u001fU\u0083\u0092\u00d4\u00d4\u0019\u00a7\u00a8\u00dfU\u008d\u00f9\u00e5.:`\u00ceQ\u00d1Bd\u00d9\\\u001e\u0093Y\u00ae#\u00fb\u0088\u00e95R\u00fam\u00a5\u00dd\\\u0089\u00d8)oHE\u00d2!\u009ch\u00e1]\u0093`m\u00ab\u00de\u0086h\u007fG\u0082n\f|je4\u00a9=\u009f\u00cc5Rw\u00a5Ai@\u00bcF*v\u00dad\u0014\u00b8\u009cg=\u0094Q\u0088\u0016ec\u00d6\u00e3\u00d7\u00ac\u00e4\u001b\u00b6\u0091\u000fadDY\u008f@\u0084\u00d0\u00c1\u00db\u00d8\u00c5&D\u00ec\u0095\u00feD\u0012\u00e3\u0091YO\u001aV[b\u00a7FAK\u0001\u00c5\u00f7\u00bd\u0005v\u000e\u0015\u00f3\u0006iRcH\u00c3\u00d1\u00f2\u0091\u008cS\\\u00dd>\u00fa\u000f\u008b\n\u00c0+x\u00d0\u0016\u0006\u00ben6^\u00a7T`h\u0085\u00b7\u0007\u0006\u0003Vu\u00f9\u00baH\u0003\u00d0.\u009a\u00c8\u00a6\u00a9\u0014\u00ef\u0001`/(\u00dd,\u0011%\nU\u00c1B\u00e5\u00c5\u00a1\u00d8\u0013\u008e\u00e8s'\u0099gI\u00f5X\u00d53\u001d\u008c\u00cf\u00dc\u0090\u0010\u00f5r\u0098\u00cbM\u00e2\u00fdK\u00e4\\\u00e9W\u0013\u00f7\u001d\u00de\u0010\u00beJ\u00fa[|\u00d8\u0010\u00ac@\u00f5\u0097)\u00d4f\u00c0\"\u0010yT\u00037\u00ea\u00c3iL\u0014\u00dd\u00bf\u0096\u001ar|Q\u0010\u009cS\u00a6@}H\u009b\u0082(V9\u000e\u00fe4\u00be\u0013\u0010\u00d2'\u00f2\u00c3\r\u001b\u00a7\u00b9\u00e2t\u00f8\u00ab\u0082c\u00b5e\u0010\u0086zhk\u001f\u00e2\u009e\u00b5 \u00b8\u00f2\u00c3\u00a0\u00b9\u00acw\u0090&\u009a\u0093\u008c\u00db\u0099\u00ea\u009bx\u0010\u0085d#\u000b`\u00f6\u001d\u0015\u008e\u0003[,Fc\u0016~g|j\u0007u\u008c_\u00e6\u00b4\u00a72\u00b5Q\u001d\u00aa^\n\u009f\u00f5\u00a6t\u001b\u00f3K+\t\u0014\u001c\u00ba\u00ee\u00be\u0012*\u0090\u007f\u00b7\u00aaW\u00c4B\u0016\u00a1\u00d9\u001a\u00fe\u00fa(\u00c2\r\u00d2d\u0088\u00ba\u00d1\u00bd\u00a2\u0080n$\u0017;\u009f\u0089\u0000\u00ea\u00d0b;u+u \u00d750!DOg\u00a76&/\u0015w\u0082\u0014\b\u00ea\u0081~\u0011\u00fc\u0006\u00cf_\u0093\u00e2y\u0091\u0092\u00b7\u00f6\u00981\u00e9D\u0001D|\u00cb\u00ee\u00cd[vF\u00f7\u00f7\u0010\u0090\u00cc\u0000\u0089\u00c3\u00d8\u00a7\u001c\u00ea\u00ce\u00ff\u009bB\u00e5?\u00ba\u0098\u00f1K\u00ea\u00e3\u00ae\u00c5\u00bbG\u00bbE\u00ae\u0016\u00b5\u00d8\u00f1\u00d5S\u007f\u00a9&0MY\u00e3\u00ef\u00e2\u00ae\u00d2\u00de\u0084\u00cb\u00d9\u0098\u00ce\u0094X\u00fc\u00e6<\u00f7\u00c2\u001b\u00b6\u00cd\u00fa0\\Q\u0014\u00a4\u0087\u009f\u008dd5x\u00b3\u00b1P\u00f6\u00e3\u008bw\f\u00bbij\u00a5l$\u00e5\u0092ZT\u00f2\u00b6\u0019\u001a\u00b1@L\u0084#J\u00abj\u00eco\u009f\u0001\u000e|\u008cr\u00ea\u00a9\u00cc\u00d5\u009f\u00c1\u0017\u00b4\u00d4d\u009b\u00e7!\u00f8A\u00fe\u00ceEuq\u00a3E\u00c4\u00db\u00d3_j\u00d2=m\u00eb\u008aYiW?r=\u001f\u00f2y5j\u00e2\\\u00f8\u00c9\u00a3\u000b(nOK\u00df\u0000T\u00ae)";
                                var28_16 = "\u0011L\u00b2\u0083-v\u00d8&\u0006\u0010\u00c2N\u00e2d\u00b91 \u001f\\}\b\u001c\u00d9:\u00ff)\u0091C\r\u00cb\u00c1>\u00d2`\u00fd\u00ba\u001c\f\u009e\u00cb(R\u00ee\u00cc\u00cb\u0001\u00ea\u00a5w\u00b5\u00145\u00a8\u00d4n:\u00cb\u00c5`\u00a4\u00f9\u00e7\u00b8\u0013\u000fHu\u008d\u00a0\u0014\u00f2?\u00c4=\u0084N\u00f7\u00d4\"\u00c7\u0012\u00902N\u0081\u00f0\u00c4\u00b2\u008d\u001e\u00d0+!\u0093\u008a\u00d8\u00f4\u00a8\u00e8-{c+\u00c42w\u001d\u00bb\u00c7\u00d1\u00d1\u0095\u007f\u00ea9P\u00e5\u00c5\u00bf\u00a31\u00ac\u00cc\u00ca:\u00e5\u00c2\u001a\u00e0\u009e\u00add\u008b\u0089\u0000\t\u00cd\u00da\u008dee\u0003\u00ba\u0084\u001b*\u00cf\u0016&\u0081\u0006\u0094\u0001S\u00c18\u00b8\u00bc=*\u0012\u00d1\u0091\u00ab\u008a\u00a8\u00a4\u00cc\u00e1\n\u000f\u0097[\u00d3\u00fec\u0007\u0098J;\u0012B_\u00b1)Pr\u0099\u0098\u00eb\u00bf\u001c\u00b1\u00aa\b\u009f\u00f8u\u00cd\u009e*\u00d7y\u00ca%E,Y\u00d2\u0002\u0092\u00c0\u00a2\u00b9 r\u00d5\u00af'Y\u001e\u00b7\u0015\u00e4\u00f1\u00f7\u0098\u0010\u00eai\u00d8-s\u009d+\u00b3\u00e5,\u00e4\u0019\u00b6|\u00e3w&\u00dc\u0010]\u007f\u0017\u00a4\u009d\u0090l\u00b5IX\u00e6A?X\u00c5x/@)\u0016\u00d9\u00f9Z\u0000J\u001b\u001ax&\u0006G\u0086\u00ad\u0092<\u00db\u0016\u00a8S\u000b;6HX\u00a8\u00f0Kg\u00041\u00a4\u0090\u00ddSc]\u007fM\u00dayk\u00d2\u00ea\u00f2\u00e4\u008d\u00d3*\u00e2\u009ag\u00e1\u00e7\u0089\u00e1\u008b\u000bY\u00fe\u00de \u00b7\u00a4\u00df\u0007\u00a3tc\u00f4\u00d9\u0011h:\u00ae\u00ebP!\u008b\u0095\u00df\u00cbU\ngC\u00b4\u0007(\n\u0003\u0011\u00d1^\u00a8eP#\u00cfj\u00e7\u00fez\u00da\u00f0\u00bf\u00aa\u00f5\u00f6\u00ad>\u0019\u00b2\u0010!\u00a8\u0096\u008f\u00b1a\u008e4(v`D\u00b5\u001c\u00c1z\u0088\u008b\u0083\u00e7\u0007\u00c9s\u00e6\u00df\u00ecm\u00aa\u00c2j\u00fe\u00f8[\u0094\u00b3\u00c0\u008c\u0014w\u0002\u0093\u00f9\u00cf\u00be9\u00cfBnG\u00a5\u00d2\u0019%\u0013\u00e2d\u0019\u00ddU\u0081\u0015\u00d2ug\u00a0\u00b9\u00b6\u0004h?Y\u00fc\u008a\u00f9\u0080h\u00fc\u00ce\u00d5\u00fc\u0005\u0083\u0088\u0006\u00a7\u001e]A\u0097\u007f\u00e9\u009a\u00a8\u0012\u0080\u0015r\u008c\u0011XpP\u0099\u00a9\u001d*\u00b0\u0003\u009f.\u0090\u00cac+\u00d5\u00d6$\u0018c4\u00d3G\u009a\u0082\u009cb\r\u0085s\u00e8\u00bf\u0015\u00cc\b`\u001c\u00f2>p\u0000FT\u0091\u0001\u00e9a\u008f/-\u00bd\u0002So\u0010\u00a3>\u00ea\u00e8x\u00b1\u00996\u0002A\u00e8\u000b\u0006\u00b2\u00e3\u00da\u0010\u00e2\u00e1\u0014V\u00ea\u0012\u00ffX{+M\u0018\u00ad\u00d7\u0000\u00e8 \u0088\u00026\u0095\u00b6\u0097fWg\u0016Z\u008d\u00cfc\u00f5K\u00da\u00c9\u00c3M\u00c7ld\u00a6\t\u009eh\u00e8\u00c5t\u00fb~\u0010\u0094\u00bc\u00d6-\u00987\u0080QAQ\u0095Vj\u008fz)\u0010\u00b8K\u00b0\u0084l\u00f2S\u00b1K\u00de\u008eS3\u00c9\u00c0\u00b6\u0010NK\u0011\u00b6r\u00f6n\u00acgju\u008d\u00bc\u00b6\u00f9\u0002\u00103\u00f1\u00d6\u00a9\u00a6\u00b1\u007f\u00bd\u008d9r]WatermarkWidget}\u00af\u00f2\u0010\u00b3$\u0086v\u00b2\u00b2\u00fd`C(\u00f4\u009cq\u009d\u00f0\u00fb nh\u00e1\u00ee\u00dd_\u00bdS\u00b3\u00ddG2\u00922\u00daY'\u00de\u00c3\u00f8t\u00a9rR\u009f6\u00bb3\u00d9-\u009cE\u0018\u00e5\u0016\u0019\u0003\u001cM\u00faB=\u0004w.\u0001\u000f\u0099\u00db{\u0010I\u00bf2\u00d0\u0010d\u0010\u0006'\u00bc\u00da\u00d3\u008b\u00c6\u00b0yWd\u000b'\u0016/\u00ee\u0010\u00a9\u00eaTcP\u001b,i\b~\u00e4\u008bviw\u00d7(^y\u0006\u00dcR\u00c0\u00d3\u001f\u00a3\u008d\u0088\u0085\u008e\u0097\u00e6\u00e3d\n\u00f2\u00e3q\u0086O\u00d3\u001e\u0007\u00e8\u00d8\u0003\u00de\u00f3\u00fa\u00f1F\u00fe\u00b0v'\u0090\u00d9\u0010\u00e7\u001d\u00bb\u000fN\u00a7+\b\u00b9f\u0002\u000eR j\u001c\u0088H\u0017'\u00d8\u00ee\u00d4O\u0007}\u00e4\u001e$]\u009f<\u009c\u00d5\u0085\u00f6:\u00ec\u00c4\u0007\u00d7\u009b\u00dfT\u00e8\u0086\u009fSV\u009d\u0084&\u0003\u0010e\u00b0\u00c0\u008a\u0014\u0015\u00a8\u009d\u001fU\u0083\u0092\u00d4\u00d4\u0019\u00a7\u00a8\u00dfU\u008d\u00f9\u00e5.:`\u00ceQ\u00d1Bd\u00d9\\\u001e\u0093Y\u00ae#\u00fb\u0088\u00e95R\u00fam\u00a5\u00dd\\\u0089\u00d8)oHE\u00d2!\u009ch\u00e1]\u0093`m\u00ab\u00de\u0086h\u007fG\u0082n\f|je4\u00a9=\u009f\u00cc5Rw\u00a5Ai@\u00bcF*v\u00dad\u0014\u00b8\u009cg=\u0094Q\u0088\u0016ec\u00d6\u00e3\u00d7\u00ac\u00e4\u001b\u00b6\u0091\u000fadDY\u008f@\u0084\u00d0\u00c1\u00db\u00d8\u00c5&D\u00ec\u0095\u00feD\u0012\u00e3\u0091YO\u001aV[b\u00a7FAK\u0001\u00c5\u00f7\u00bd\u0005v\u000e\u0015\u00f3\u0006iRcH\u00c3\u00d1\u00f2\u0091\u008cS\\\u00dd>\u00fa\u000f\u008b\n\u00c0+x\u00d0\u0016\u0006\u00ben6^\u00a7T`h\u0085\u00b7\u0007\u0006\u0003Vu\u00f9\u00baH\u0003\u00d0.\u009a\u00c8\u00a6\u00a9\u0014\u00ef\u0001`/(\u00dd,\u0011%\nU\u00c1B\u00e5\u00c5\u00a1\u00d8\u0013\u008e\u00e8s'\u0099gI\u00f5X\u00d53\u001d\u008c\u00cf\u00dc\u0090\u0010\u00f5r\u0098\u00cbM\u00e2\u00fdK\u00e4\\\u00e9W\u0013\u00f7\u001d\u00de\u0010\u00beJ\u00fa[|\u00d8\u0010\u00ac@\u00f5\u0097)\u00d4f\u00c0\"\u0010yT\u00037\u00ea\u00c3iL\u0014\u00dd\u00bf\u0096\u001ar|Q\u0010\u009cS\u00a6@}H\u009b\u0082(V9\u000e\u00fe4\u00be\u0013\u0010\u00d2'\u00f2\u00c3\r\u001b\u00a7\u00b9\u00e2t\u00f8\u00ab\u0082c\u00b5e\u0010\u0086zhk\u001f\u00e2\u009e\u00b5 \u00b8\u00f2\u00c3\u00a0\u00b9\u00acw\u0090&\u009a\u0093\u008c\u00db\u0099\u00ea\u009bx\u0010\u0085d#\u000b`\u00f6\u001d\u0015\u008e\u0003[,Fc\u0016~g|j\u0007u\u008c_\u00e6\u00b4\u00a72\u00b5Q\u001d\u00aa^\n\u009f\u00f5\u00a6t\u001b\u00f3K+\t\u0014\u001c\u00ba\u00ee\u00be\u0012*\u0090\u007f\u00b7\u00aaW\u00c4B\u0016\u00a1\u00d9\u001a\u00fe\u00fa(\u00c2\r\u00d2d\u0088\u00ba\u00d1\u00bd\u00a2\u0080n$\u0017;\u009f\u0089\u0000\u00ea\u00d0b;u+u \u00d750!DOg\u00a76&/\u0015w\u0082\u0014\b\u00ea\u0081~\u0011\u00fc\u0006\u00cf_\u0093\u00e2y\u0091\u0092\u00b7\u00f6\u00981\u00e9D\u0001D|\u00cb\u00ee\u00cd[vF\u00f7\u00f7\u0010\u0090\u00cc\u0000\u0089\u00c3\u00d8\u00a7\u001c\u00ea\u00ce\u00ff\u009bB\u00e5?\u00ba\u0098\u00f1K\u00ea\u00e3\u00ae\u00c5\u00bbG\u00bbE\u00ae\u0016\u00b5\u00d8\u00f1\u00d5S\u007f\u00a9&0MY\u00e3\u00ef\u00e2\u00ae\u00d2\u00de\u0084\u00cb\u00d9\u0098\u00ce\u0094X\u00fc\u00e6<\u00f7\u00c2\u001b\u00b6\u00cd\u00fa0\\Q\u0014\u00a4\u0087\u009f\u008dd5x\u00b3\u00b1P\u00f6\u00e3\u008bw\f\u00bbij\u00a5l$\u00e5\u0092ZT\u00f2\u00b6\u0019\u001a\u00b1@L\u0084#J\u00abj\u00eco\u009f\u0001\u000e|\u008cr\u00ea\u00a9\u00cc\u00d5\u009f\u00c1\u0017\u00b4\u00d4d\u009b\u00e7!\u00f8A\u00fe\u00ceEuq\u00a3E\u00c4\u00db\u00d3_j\u00d2=m\u00eb\u008aYiW?r=\u001f\u00f2y5j\u00e2\\\u00f8\u00c9\u00a3\u000b(nOK\u00df\u0000T\u00ae)".length();
                                var25_17 = 40;
                                var24_18 = -1;
lbl36:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_18;
                                    ReflectionUtil157 = var26_15.substring(EnumHolder137, EnumHolder137 + var25_17);
                                    RenderUtil08 = -1;
                                    break block24;
                                    break;
                                }
lbl41:
                                // 1 sources

                                while (true) {
                                    var29_13[var27_14++] = GuiSearch.b(var30_19).intern();
                                    if ((var24_18 += var25_17) < var28_16) {
                                        var25_17 = var26_15.charAt(var24_18);
                                        ** continue;
                                    }
                                    var26_15 = "\u0094\u00e6q\u008b\\6\u00bca\u009d\u00d7z2~\u00c63\u00f6\u000f\u00e8\u00bcnk\u00e94C\u00f7\u00ace\u00a4 \u0090\u00f0\u00dc\u0010\u009a%\t\u00c9JG\u00e2H\u00aca\u0097>\u008c\u00ad\u000b\u000b";
                                    var28_16 = "\u0094\u00e6q\u008b\\6\u00bca\u009d\u00d7z2~\u00c63\u00f6\u000f\u00e8\u00bcnk\u00e94C\u00f7\u00ace\u00a4 \u0090\u00f0\u00dc\u0010\u009a%\t\u00c9JG\u00e2H\u00aca\u0097>\u008c\u00ad\u000b\u000b".length();
                                    var25_17 = 32;
                                    var24_18 = -1;
lbl50:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_18;
                                        ReflectionUtil157 = var26_15.substring(ItemUtil10, ItemUtil10 + var25_17);
                                        RenderUtil08 = 0;
                                        break block24;
                                        break;
                                    }
                                    break;
                                }
lbl55:
                                // 1 sources

                                while (true) {
                                    var29_13[var27_14++] = GuiSearch.b(var30_19).intern();
                                    if ((var24_18 += var25_17) < var28_16) {
                                        var25_17 = var26_15.charAt(var24_18);
                                        ** continue;
                                    }
                                    break block25;
                                    break;
                                }
                            }
                            var30_19 = var22_11.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl67:
                                // 1 sources

                                ** continue;
                            }
                        }
                        GuiSearch.h = var29_13;
                        GuiSearch.s = new String[33];
                        GuiSearch.K = new HashMap<K, V>(13);
                        var11_20 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_21 = 1; var12_21 < 8; ++var12_21) {
                            v12 = v12;
                            v12[var12_21] = (byte)(var31 << var12_21 * 8 >>> 56);
                        }
                        var11_20.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_22 = new long[9];
                        var14_23 = 0;
                        var15_24 = ";\u00da$8y\u00cb\u00b52\u00dc|\u0083\u00a7\u00b3\u00b7&\u0086\u0018\u0006\u00f2\u00bfs;%\u00e8r\u00fa\u0014zk\b\u009c>8\u00aeYu\u00c6\u00ab\u009b \u0083|\u008d\u00ceRy}+\u00bdt\u00de4C>,\u001d";
                        var16_25 = ";\u00da$8y\u00cb\u00b52\u00dc|\u0083\u00a7\u00b3\u00b7&\u0086\u0018\u0006\u00f2\u00bfs;%\u00e8r\u00fa\u0014zk\b\u009c>8\u00aeYu\u00c6\u00ab\u009b \u0083|\u008d\u00ceRy}+\u00bdt\u00de4C>,\u001d".length();
                        var13_26 = 0;
                        while (true) {
                            var18_27 = var15_24.substring(var13_26, var13_26 += 8).getBytes("ISO-8859-1");
                            v13 = var17_22;
                            v14 = var14_23++;
                            v15 = ((long)var18_27[0] & 255L) << 56 | ((long)var18_27[1] & 255L) << 48 | ((long)var18_27[WatermarkWidget] & 255L) << 40 | ((long)var18_27[3] & 255L) << 32 | ((long)var18_27[4] & 255L) << 24 | ((long)var18_27[5] & 255L) << 16 | ((long)var18_27[6] & 255L) << 8 | (long)var18_27[7] & 255L;
                            v16 = -1;
                            break block26;
                            break;
                        }
lbl94:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_26 < var16_25) ** continue;
                            var15_24 = "\u0093Lp\u00f5\u00d0\u0010\u00ba\u0011\u00a9\u00e1\u00c1\u00e1\u001c\u00c8o\u0094";
                            var16_25 = "\u0093Lp\u00f5\u00d0\u0010\u00ba\u0011\u00a9\u00e1\u00c1\u00e1\u001c\u00c8o\u0094".length();
                            var13_26 = 0;
                            while (true) {
                                var18_27 = var15_24.substring(var13_26, var13_26 += 8).getBytes("ISO-8859-1");
                                v13 = var17_22;
                                v14 = var14_23++;
                                v15 = ((long)var18_27[0] & 255L) << 56 | ((long)var18_27[1] & 255L) << 48 | ((long)var18_27[WatermarkWidget] & 255L) << 40 | ((long)var18_27[3] & 255L) << 32 | ((long)var18_27[4] & 255L) << 24 | ((long)var18_27[5] & 255L) << 16 | ((long)var18_27[6] & 255L) << 8 | (long)var18_27[7] & 255L;
                                v16 = 0;
                                break block26;
                                break;
                            }
                            break;
                        }
lbl107:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_26 < var16_25) ** continue;
                            break block27;
                            break;
                        }
                    }
                    var19_28 = v15;
                    var21_29 = var11_20.doFinal(new byte[]{(byte)(var19_28 >>> 56), (byte)(var19_28 >>> 48), (byte)(var19_28 >>> 40), (byte)(var19_28 >>> 32), (byte)(var19_28 >>> 24), (byte)(var19_28 >>> 16), (byte)(var19_28 >>> 8), (byte)var19_28});
                    v17 = ((long)var21_29[0] & 255L) << 56 | ((long)var21_29[1] & 255L) << 48 | ((long)var21_29[WatermarkWidget] & 255L) << 40 | ((long)var21_29[3] & 255L) << 32 | ((long)var21_29[4] & 255L) << 24 | ((long)var21_29[5] & 255L) << 16 | ((long)var21_29[6] & 255L) << 8 | (long)var21_29[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl120:
                        // 1 sources

                        ** continue;
                    }
                }
                GuiSearch.B = var17_22;
                GuiSearch.D = new Integer[9];
                var1_30 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_31 = 1; var2_31 < 8; ++var2_31) {
                    v20 = v20;
                    v20[var2_31] = (byte)(var31 << var2_31 * 8 >>> 56);
                }
                var1_30.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_32 = new long[3];
                var4_33 = 0;
                var5_34 = "\u00ef\u00e9M%Rd\u00b25\u00ef\u00e9M%Rd\u00b25\u00c1y\u001f-JzxP";
                var6_35 = "\u00ef\u00e9M%Rd\u00b25\u00ef\u00e9M%Rd\u00b25\u00c1y\u001f-JzxP".length();
                var3_36 = 0;
                while (true) {
                    break block28;
                    break;
                }
lbl141:
                // 1 sources

                while (true) {
                    var0_32[v21] = ((long)var10_39[0] & 255L) << 56 | ((long)var10_39[1] & 255L) << 48 | ((long)var10_39[WatermarkWidget] & 255L) << 40 | ((long)var10_39[3] & 255L) << 32 | ((long)var10_39[4] & 255L) << 24 | ((long)var10_39[5] & 255L) << 16 | ((long)var10_39[6] & 255L) << 8 | (long)var10_39[7] & 255L;
                    if (var3_36 < var6_35) ** continue;
                    break block29;
                    break;
                }
            }
            var7_37 = var5_34.substring(var3_36, var3_36 += 8).getBytes("ISO-8859-1");
            v21 = var4_33++;
            var8_38 = ((long)var7_37[0] & 255L) << 56 | ((long)var7_37[1] & 255L) << 48 | ((long)var7_37[WatermarkWidget] & 255L) << 40 | ((long)var7_37[3] & 255L) << 32 | ((long)var7_37[4] & 255L) << 24 | ((long)var7_37[5] & 255L) << 16 | ((long)var7_37[6] & 255L) << 8 | (long)var7_37[7] & 255L;
            var10_39 = var1_30.doFinal(new byte[]{(byte)(var8_38 >>> 56), (byte)(var8_38 >>> 48), (byte)(var8_38 >>> 40), (byte)(var8_38 >>> 32), (byte)(var8_38 >>> 24), (byte)(var8_38 >>> 16), (byte)(var8_38 >>> 8), (byte)var8_38});
            ** while (true)
        }
        GuiSearch.G = new GuiSearch(var45_10);
        GuiSearch.T = new ArrayList<E>();
        GuiSearch.R = new ClickGuiState(Easing.OUT_QUINT, var0_32[0], (short)var42_7, (short)var43_8, var44_9);
        GuiSearch.F = new ClickGuiState(Easing.OUT_QUINT, var0_32[1], (short)var42_7, (short)var43_8, var44_9);
        GuiSearch.a = new ClickGuiState(Easing.OUT_QUINT, var0_32[WatermarkWidget], (short)var42_7, (short)var43_8, var44_9);
        3484787794262811750L ^ var31;
        GuiSearch.v = new LambdaFn05(var39_4, (char)var40_5, "Name", GuiSearch.G.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, U(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        3387052355836282596L ^ var31;
        GuiSearch.E = new LambdaFn05(var39_4, (char)var40_5, "Text", GuiSearch.G.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, g(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        4420632692358827242L ^ var31;
        var47_40 = new ArrayList<E>();
        var48_41 = var47_40;
        var62_43 = GuiSearch.G.K();
        var61_44 = "Item";
        var49_45 = false;
        v22 = Registries.BLOCK;
        4653106673802951866L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v22, "BLOCK");
        var50_47 = (Iterable)v22;
        var51_48 = var48_41;
        var52_50 = false;
        var53_52 /* !! */  = var50_47;
        var54_53 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var50_47, (int)GuiSearch.d("a", (int)10268, (long)(1297773280530932536L ^ var31))));
        var55_54 = false;
        for (T var57_56 : var53_52 /* !! */ ) {
            var58_57 = (Block)var57_56;
            var59_58 = var54_53;
            var60_59 = false;
            v23 = var58_57.getTranslationKey();
            7875542074889373641L ^ var31;
            Intrinsics.checkNotNullExpressionValue(v23, "getDescriptionId(...)");
            5965799455426327766L ^ var31;
            var59_58.add(StringsKt.replace$default(v23, "block.minecraft.", "", false, 4, null));
        }
        var51_48.addAll((List)var54_53);
        v24 = Registries.ITEM;
        3987125014396739L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v24, "ITEM");
        var50_47 = (Iterable)v24;
        var51_48 = var48_41;
        var52_50 = false;
        var53_52 /* !! */  = var50_47;
        var54_53 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var50_47, (int)GuiSearch.d("a", (int)10268, (long)(1297773280530932536L ^ var31))));
        var55_54 = false;
        for (T var57_56 : var53_52 /* !! */ ) {
            var58_57 = (Item)var57_56;
            var59_58 = var54_53;
            var60_59 = false;
            v25 = var58_57.getTranslationKey();
            1318237022698476675L ^ var31;
            Intrinsics.checkNotNullExpressionValue(v25, "getDescriptionId(...)");
            5435672791668493812L ^ var31;
            var59_58.add(StringsKt.replace$default(v25, "item.minecraft.", "", false, 4, null));
        }
        var51_48.addAll((List)var54_53);
        var63_60 = Unit.INSTANCE;
        var64_61 = var47_40;
        var65_62 = (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, w(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)();
        var66_63 = new ReflectionUtil103(var64_61, var37_3);
        var67_64 = var62_43;
        var68_65 = var61_44;
        GuiSearch.q = new LambdaFn05(var68_65, var67_64, var66_63, var35_2, var65_62);
        var47_40 = ConfigParser.w.r();
        var62_43 = GuiSearch.G.K();
        var61_44 = GuiSearch.b("u", (int)20438, (long)(4283661156929163949L ^ var31));
        var48_42 = false;
        var49_46 = var47_40;
        var50_47 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var47_40, (int)GuiSearch.d("a", (int)10268, (long)(1297773280530932536L ^ var31))));
        var51_49 = false;
        for (Iterable var53_52 : var49_46) {
            var54_53 = (ModuleBase)var53_52 /* !! */ ;
            var63_60 = var50_47;
            var55_54 = false;
            var63_60.add(var54_53.D());
        }
        var69_66 = var63_60 = (List)var50_47;
        var70_67 = (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, d(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)();
        var71_68 = new ReflectionUtil103((List)var69_66, var37_3);
        var72_69 = var62_43;
        var73_70 = var61_44;
        GuiSearch.g = new LambdaFn05((String)var73_70, var72_69, var71_68, var35_2, var70_67);
        8145957068206239861L ^ var31;
        GuiSearch.H = new LambdaFn05(var39_4, (char)var40_5, "Setting", GuiSearch.G.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, N(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        1076329472062488755L ^ var31;
        GuiSearch.O = new LambdaFn05(var39_4, (char)var40_5, "Press", GuiSearch.G.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, c(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        1421344522138825556L ^ var31;
        GuiSearch.M = new LambdaFn05(var39_4, (char)var40_5, "Release", GuiSearch.G.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, k(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        GuiSearch.G.y(var33Fixall);
        GuiSearch.G.P(240.0f);
    }

    public static void X(boolean bl2) {
        d = bl2;
    }

    public static boolean X() {
        return d;
    }

    public static boolean Q() {
        boolean bl2 = GuiSearch.X();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw GuiSearch.a(noWhenBranchMatchedException);
        }
        return false;
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x714F;
        if (s[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ReflectionUtil163.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiSearch", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = h[n11].getBytes("ISO-8859-1");
            GuiSearch.s[n11] = GuiSearch.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return s[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiSearch.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/GuiSearch" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6701;
        if (D[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = B[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])K.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    K.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiSearch", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiSearch.D[n11] = n12;
        }
        return D[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiSearch.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/GuiSearch" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiSearch.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiSearch.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

