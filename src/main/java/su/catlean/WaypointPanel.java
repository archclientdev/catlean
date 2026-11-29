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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.WayPoint;
import su.catlean.ClickGuiState;
import su.catlean.LambdaFn05;
import su.catlean.GuiUtil13;
import su.catlean.GuiUtil14;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.EntityUtil29;

public final class WaypointPanel
extends GuiPanel {
    @NotNull
    public static final WaypointPanel a;
    @NotNull
    private static List O;
    @Nullable
    private static GuiUtil14 D;
    @Nullable
    private static GuiUtil14 s;
    @Nullable
    private static GuiUtil14 F;
    @Nullable
    private static GuiUtil13 U;
    @NotNull
    private static ClickGuiState i;
    @NotNull
    private static ClickGuiState d;
    @NotNull
    private static ClickGuiState T;
    private static boolean h;
    private static float K;
    @NotNull
    private static final LambdaFn05 B;
    @NotNull
    private static final LambdaFn05 t;
    @NotNull
    private static final LambdaFn05 z;
    @NotNull
    private static final LambdaFn05 w;
    @NotNull
    private static final LambdaFn05 G;
    private static final long b;
    private static final String[] g;
    private static final String[] j;
    private static final Map m;
    private static final long[] q;
    private static final Integer[] u;
    private static final Map v;

    private WaypointPanel(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5CAD9F69A5EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        long cfr_ignored_0 = 0x1A9A434E7B887230L ^ l10;
        long cfr_ignoredFixall = 0x304F2ED07D127A0AL ^ l10;
        super("waypoint-panel", (short)n10, n11, n12, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
    }

    @NotNull
    public final List j() {
        return O;
    }

    public final void K(@NotNull List list, int a10, char a11, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(list, (String)((Object)WaypointPanel.b("d", (int)30764, (long)(0x24F12E2B180ADBA7L ^ l10))));
        O = list;
    }

    @Nullable
    public final GuiUtil14 m() {
        return D;
    }

    public final void h(@Nullable GuiUtil14 dx2) {
        D = dx2;
    }

    @Nullable
    public final GuiUtil14 f() {
        return F;
    }

    public final void U(@Nullable GuiUtil14 dx2) {
        F = dx2;
    }

    @Nullable
    public final GuiUtil13 s() {
        return U;
    }

    public final void C(@Nullable GuiUtil13 dw2) {
        U = dw2;
    }

    @NotNull
    public final ClickGuiState G() {
        return i;
    }

    public final void X(long a10, @NotNull ClickGuiState aa2) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(aa2, (String)((Object)WaypointPanel.b("d", (int)24236, (long)(0x4FAED7D76045BE46L ^ a10))));
        i = aa2;
    }

    @Override
    public void y(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0x7AA4F3E7A4A1L;
        long l13 = l11 ^ 0x4D3A779A270DL;
        O.clear();
        Iterable iterable = EntityUtil29.o.K(l13);
        boolean bl2 = false;
        for (Object t10 : iterable) {
            WayPoint _k2 = (WayPoint)t10;
            boolean bl3 = false;
            O.add(new GuiUtil13(l12, _k2));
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [35[DOLOOP]], but top level block is 37[SIMPLE_IF_TAKEN]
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
    private final void T(long var1Fixall, String var3_2) {
        block17: {
            block16: {
                block15: {
                    block14: {
                        EnumHolder135 = var1Fixall = WaypointPanel.b ^ var1Fixall;
                        var4_3 = EnumHolder135 ^ 22187137224370L;
                        var6_4 = EnumHolder135 ^ 121356681051390L;
                        Proxy = EnumHolder135 ^ 102735264565565L;
                        var8_5 = (int)(Proxy >>> 48);
                        var9_6 = (int)(Proxy << 16 >>> 32);
                        var10_7 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 55992502936960L;
                        var11_8 = (int)(ShaderManager >>> 48);
                        var12_9 = (int)(ShaderManager << 16 >>> 32);
                        var13_10 = (int)(ShaderManager << 48 >>> 48);
                        var14_11 = EnumHolder135 ^ 91221208473653L;
                        var16_12 = EnumHolder135 ^ 66599514329901L;
                        Internal36 = EnumHolder135 ^ 123581732704486L;
                        var18_13 = (int)(Internal36 >>> 48);
                        var19_14 = (int)(Internal36 << 16 >>> 48);
                        var20_15 = (int)(Internal36 << 32 >>> 32);
                        var21_16 = EnumHolder135 ^ 56017723698626L;
                        var23_17 = ReflectionInterop.a("A", (long)2576481962573610101L, (long)var1Fixall);
                        try {
                            try {
                                ReflectionUtil156 = Mc.H((short)var18_13, (short)var19_14, var20_15);
                                if (var23_17 != null) break block14;
                                if (ReflectionUtil156.player != null) {
                                }
                                ** GOTO lbl68
                            }
                            catch (NumberFormatException EnumHolder136) {
                                throw new NumberFormatException();
                            }
                            ReflectionUtil156 = Mc.H((short)var18_13, (short)var19_14, var20_15);
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (var1Fixall <= 0L || var23_17 != null) break block15;
                            if (ReflectionUtil156.world != null) {
                            }
                            ** GOTO lbl68
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil156 = Mc.H((short)var18_13, (short)var19_14, var20_15);
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    ItemUtil10 = ReflectionUtil156.getNetworkHandler();
                    v10 /* !! */  = ItemUtil10 != null ? ItemUtil10.getServerInfo() : null;
                }
                catch (NumberFormatException v11) {
                    throw new NumberFormatException();
                }
                try {
                    if (v10 /* !! */  != null) break block16;
lbl68:
                    // 3 sources

                    v12 = EntityUtil29.o.y(new WayPoint(var3_2, 0, 0, 0, null, 0, (char)var8_5, var9_6, false, (int)WaypointPanel.d("s", (int)4890, (long)(6008140392100489080L ^ var1Fixall)), (char)var10_7, null), var4_3);
                    break block17;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
            }
            v14 = (int)Mc.f(var14_11).getX();
            v15 = (int)Mc.f(var14_11).getY();
            v16 = (int)Mc.f(var14_11).getZ();
            v17 = Mc.Y(var21_16).getServerInfo();
            Intrinsics.checkNotNull(v17);
            v18 = v17.address;
            Intrinsics.checkNotNullExpressionValue(v18, (String)WaypointPanel.b("d", (int)11277, (long)(8952100055114179551L ^ var1Fixall)));
            v19 = Mc.i((char)var11_8, var12_9, (short)var13_10).getRegistryKey().getValue().getPath();
            Intrinsics.checkNotNullExpressionValue(v19, (String)WaypointPanel.b("d", (int)23328, (long)(565963639688336624L ^ var1Fixall)));
            v12 = EntityUtil29.o.y(new WayPoint(var3_2, v14, v15, v16, v18, EntityUtil29.o.W(var6_4, v19), (char)var8_5, var9_6, false, (int)WaypointPanel.d("s", (int)12492, (long)(747158426402702506L ^ var1Fixall)), (char)var10_7, null), var4_3);
        }
        this.y(var16_12);
        this.K(null);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void T(float mX, float mY, int button, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[TRYBLOCK]], but top level block is 12[SWITCH]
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
                                            var9_6 = ReflectionInterop.a("A", (long)5754955531733160041L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.h() + 76.0f);
                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    Proxy = var9_6;
                                                    if (a > 0L) {
                                                        if (Proxy != null) break block21;
                                                        if (EnumHolder135 > 0) break block22;
                                                    }
                                                    ** GOTO lbl28
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_tempFixall = (double)var10_5 - mouseX;
                                                EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                Proxy = var9_6;
lbl28:
                                                // WatermarkWidget sources

                                                if (Proxy != null) break block23;
                                                if (EnumHolder135 > 0) break block24;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = (double)true;
                                            break block23;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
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
                                    ** GOTO lbl74
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_3 = (double)var10_5 - mouseY;
                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var9_6;
lbl74:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 != null) break block27;
                                if (EnumHolder137 > 0) break block28;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = (double)true;
                            break block27;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block27;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    WaypointPanel.K += (float)amount * 7.0f;
                    WaypointPanel.K = Math.clamp(WaypointPanel.K, (float)WaypointPanel.O.size() * -29.0f, 0.0f);
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
    }

    private static final Unit E(LambdaFn05 dj2) {
        block5: {
            long l10 = b ^ 0x75A4B03AAE94L;
            long l11 = l10 ^ 0x17E0CC7FE2D0L;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x70D989DE4ED9D6CCL ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = U;
                    if (object != null && (object = ((GuiUtil13)object).o()) != null) {
                    }
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                ((WayPoint)object).A(l11, dj2.f());
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit W(LambdaFn05 dj2) {
        block4: {
            long l10 = b ^ 0x7260E10F0E5EL;
            long l11 = l10 ^ 0x46E348A9EDCCL;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x3757C737D0278040L ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = U;
                    if (object == null || (object = ((GuiUtil13)object).o()) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                ((WayPoint)object).q(dj2.f(), l11);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit n(LambdaFn05 dj2) {
        block6: {
            int n10;
            Object object;
            block8: {
                block7: {
                    long l10 = b ^ 0x12DFE8D0EAA1L;
                    try {
                        Integer n11;
                        try {
                            try {
                                long cfr_ignored_0 = 0x3757A788D9F864BFL ^ l10;
                                Intrinsics.checkNotNullParameter(dj2, "it");
                                object = U;
                                if (object == null || (object = ((GuiUtil13)object).o()) == null) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n11 = StringsKt.toIntOrNull(dj2.f());
                            if (n11 == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = n11;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = 0;
            }
            ((WayPoint)object).U(n10);
        }
        return Unit.INSTANCE;
    }

    private static final Unit D(LambdaFn05 dj2) {
        block6: {
            int n10;
            Object object;
            block8: {
                block7: {
                    long l10 = b ^ 0x2A0EA2976646L;
                    try {
                        Integer n11;
                        try {
                            try {
                                long cfr_ignored_0 = 0x37579F5993BFE858L ^ l10;
                                Intrinsics.checkNotNullParameter(dj2, "it");
                                object = U;
                                if (object == null || (object = ((GuiUtil13)object).o()) == null) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n11 = StringsKt.toIntOrNull(dj2.f());
                            if (n11 == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = n11;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = 0;
            }
            ((WayPoint)object).L(n10);
        }
        return Unit.INSTANCE;
    }

    private static final Unit x(LambdaFn05 dj2) {
        block6: {
            int n10;
            Object object;
            block8: {
                block7: {
                    long l10 = b ^ 0x6D918BAB21D5L;
                    try {
                        Integer n11;
                        try {
                            try {
                                long cfr_ignored_0 = 0x3757D8C6BA83AFCBL ^ l10;
                                Intrinsics.checkNotNullParameter(dj2, "it");
                                object = U;
                                if (object == null || (object = ((GuiUtil13)object).o()) == null) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n11 = StringsKt.toIntOrNull(dj2.f());
                            if (n11 == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = n11;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = 0;
            }
            ((WayPoint)object).S(n10);
        }
        return Unit.INSTANCE;
    }

    private static final Unit k() {
        long l10 = b ^ 0x5DE5F8AC4703L;
        long l11 = l10 ^ 0x1C11934FCBCCL;
        GuiUtil13 dw2 = U;
        Intrinsics.checkNotNull(dw2);
        EntityUtil29.o.C(dw2.o(), l11);
        Collection collection = O;
        GuiUtil13 dw3 = U;
        TypeIntrinsics.asMutableCollection(collection).remove(dw3);
        U = null;
        return Unit.INSTANCE;
    }

    private static final Unit i(String string) {
        long l10 = b ^ 0x43E76037E8D1L;
        long l11 = l10 ^ 0x60C88D0BCAEEL;
        long cfr_ignored_0 = 0x3757F6B0511F66CFL ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        a.T(l11, string);
        return Unit.INSTANCE;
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
                                WaypointPanel.b = KeyCombiner.a(5132846040188013533L, 1000207017300972340L, MethodHandles.lookup().lookupClass()).a(111615936603876L);
                                EnumHolder135 = var31 = WaypointPanel.b ^ 114714073754088L;
                                var33Fixall = EnumHolder135 ^ 83598289433249L;
                                var35_2 = EnumHolder135 ^ 52575556097385L;
                                Proxy = EnumHolder135 ^ 26155880474444L;
                                var37_3 = (int)(Proxy >>> 32);
                                var38_4 = (int)(Proxy << 32 >>> 48);
                                var39_5 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 2821242138389L;
                                var40_6 = (int)(ShaderManager >>> 48);
                                var41_7 = (int)(ShaderManager << 16 >>> 48);
                                var42_8 = (int)(ShaderManager << 32 >>> 32);
                                WaypointPanel.m = new HashMap<K, V>(13);
                                var22_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_10 = 1; var23_10 < 8; ++var23_10) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_10] = (byte)(var31 << var23_10 * 8 >>> 56);
                                }
                                var22_9.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_11 = new String[16];
                                var27_12 = 0;
                                var26_13 = "\u0012\u0097b\u00dcnzb\u0003\u0098\u008aG\u008a\u00ce\u0010(\n\u00a0\u00a19\u00a6\u0005Jj\f\u0002\u00e5\u00e4\u0015\u00aa\u008f\u00b4\u00d1_\u000f\u00fe\u00e9\f\u00d2,d^\u001a&\u0082#\u00d7x\u00b5t\u0015\u00e6\u00df\u00bc:\u0096\u00cd\u00fc\u00dc\u00a5:\u0081\u0093\u00ac\"+\u0098\u0081\u0000\u00fa\u00e1;\u00ef\u00a0\u0087\u00ef\u00fb%\u00eau\u0013\u00b1\u00c9t\u00f6rL\u0095<\u0013\u00c7\u00a7]>\u00f53L\u00d2\u00fcG*z*[\u009a%\u00bb|O$o\u0092\u00f3V=-\u00cfG%q\u00cbh'\u00f5\u0099sV\u00ads\u0091J\u0093\u0087W\u009f\u00f7g\u00f4C\u00b6]t\u0002O)\u00bd\u00af\u009b\u000f\u00c8IR*\u00d5P\u0004\u0080\u0095\u0007\u00dfy\u00d4\u00c3L\u00cf\u00f5\u00da\u0091\u001c\u0098r\u00be&\b\r\u0085\u0012O\u0010\u0097\u00a5K\u00f0\u0012e\u00ee\u00a9\u0099\u0088*\u00bc\u00e8\u0085\u0099\u0003 \u00d86\u0019\u00ac\u0019\u009b\u00b6\u00fd\u0007A|\u0011wZ\u00dfu+d\u00dc0z\u00cf\u00ad\u0096\u0081\u008f\u00e8r\u00d7\u00af\u0094\u000e\u00106\u00fbF+P\u00d9\u00f9\u00f1<M\u00a4\u00cc\u0097\u00c17\u00d0\u0010\u00ccH\u009a=:XE\u008cf\u0000\u00b2R\u0092\u0088\u00c1\u00ef\u0010\u0092so~\u0080\"r\u0096\u00ebRA\u0005*\u00f3U]\u0010\u0002a\u00ef0\u00de\u00b0hNO\\\u001a!\u00a4\u00a7\u008a-\u0010-\u0083g\u001c\u007f\u00aa\u009bw\u00e5j\u00bb\u00dc-\"d^\u0010\u00cf\u00b2\u008f\u00a2\u0095\u0096`p;B\u00eb\u007f\u00adW\u0002\u0084 \u00a7\u00cd\u00f6-|\u00cb\u0017\u00c7\u001dW:Z\u009c\u0016L\u00b3Q\u00e1\u00a8R\u0080\u00b3\u00e8\u00dfn\u00eb\u0004\u00c8z\u00d7\u00d2J\u0018@Z<\u007f\u00bf1X\u00a2\u00db\u00d1S\u00b75\u00f9\u008cD\u00ee\u0089\u00b4J\u0011\u00d9\u00bf\u00a2\u0010\u00e2\u0099\u00ee\u00c8\u0087\u00f6.f\u00ee\u00e6\u00e9\u0003\u00ed\u0019w\u00b1 \u0094.k\u0017\u0093'\u00da7)0\u009c(\u00fc\u00cb\u00c7!dX\u001e\u00fd];-=\u00d01\u0010\u001d\u00bb\u00d3\u0019e";
                                var28_14 = "\u0012\u0097b\u00dcnzb\u0003\u0098\u008aG\u008a\u00ce\u0010(\n\u00a0\u00a19\u00a6\u0005Jj\f\u0002\u00e5\u00e4\u0015\u00aa\u008f\u00b4\u00d1_\u000f\u00fe\u00e9\f\u00d2,d^\u001a&\u0082#\u00d7x\u00b5t\u0015\u00e6\u00df\u00bc:\u0096\u00cd\u00fc\u00dc\u00a5:\u0081\u0093\u00ac\"+\u0098\u0081\u0000\u00fa\u00e1;\u00ef\u00a0\u0087\u00ef\u00fb%\u00eau\u0013\u00b1\u00c9t\u00f6rL\u0095<\u0013\u00c7\u00a7]>\u00f53L\u00d2\u00fcG*z*[\u009a%\u00bb|O$o\u0092\u00f3V=-\u00cfG%q\u00cbh'\u00f5\u0099sV\u00ads\u0091J\u0093\u0087W\u009f\u00f7g\u00f4C\u00b6]t\u0002O)\u00bd\u00af\u009b\u000f\u00c8IR*\u00d5P\u0004\u0080\u0095\u0007\u00dfy\u00d4\u00c3L\u00cf\u00f5\u00da\u0091\u001c\u0098r\u00be&\b\r\u0085\u0012O\u0010\u0097\u00a5K\u00f0\u0012e\u00ee\u00a9\u0099\u0088*\u00bc\u00e8\u0085\u0099\u0003 \u00d86\u0019\u00ac\u0019\u009b\u00b6\u00fd\u0007A|\u0011wZ\u00dfu+d\u00dc0z\u00cf\u00ad\u0096\u0081\u008f\u00e8r\u00d7\u00af\u0094\u000e\u00106\u00fbF+P\u00d9\u00f9\u00f1<M\u00a4\u00cc\u0097\u00c17\u00d0\u0010\u00ccH\u009a=:XE\u008cf\u0000\u00b2R\u0092\u0088\u00c1\u00ef\u0010\u0092so~\u0080\"r\u0096\u00ebRA\u0005*\u00f3U]\u0010\u0002a\u00ef0\u00de\u00b0hNO\\\u001a!\u00a4\u00a7\u008a-\u0010-\u0083g\u001c\u007f\u00aa\u009bw\u00e5j\u00bb\u00dc-\"d^\u0010\u00cf\u00b2\u008f\u00a2\u0095\u0096`p;B\u00eb\u007f\u00adW\u0002\u0084 \u00a7\u00cd\u00f6-|\u00cb\u0017\u00c7\u001dW:Z\u009c\u0016L\u00b3Q\u00e1\u00a8R\u0080\u00b3\u00e8\u00dfn\u00eb\u0004\u00c8z\u00d7\u00d2J\u0018@Z<\u007f\u00bf1X\u00a2\u00db\u00d1S\u00b75\u00f9\u008cD\u00ee\u0089\u00b4J\u0011\u00d9\u00bf\u00a2\u0010\u00e2\u0099\u00ee\u00c8\u0087\u00f6.f\u00ee\u00e6\u00e9\u0003\u00ed\u0019w\u00b1 \u0094.k\u0017\u0093'\u00da7)0\u009c(\u00fc\u00cb\u00c7!dX\u001e\u00fd];-=\u00d01\u0010\u001d\u00bb\u00d3\u0019e".length();
                                var25_15 = 16;
                                var24_16 = -1;
lbl33:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_16;
                                    ReflectionUtil157 = var26_13.substring(EnumHolder137, EnumHolder137 + var25_15);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl38:
                                // 1 sources

                                while (true) {
                                    var29_11[var27_12++] = WaypointPanel.b(var30_17).intern();
                                    if ((var24_16 += var25_15) < var28_14) {
                                        var25_15 = var26_13.charAt(var24_16);
                                        ** continue;
                                    }
                                    var26_13 = "\u00f0u\\\u0081\u000f\u00a2\u0010\u0084d\u00fb\u00db\u00caX\u00b2#\u00a0\u0010\u00b8M Qo\u00ea\u00bb\u0005\u0006\u0012[\f\u00d9\u00eev\u0017";
                                    var28_14 = "\u00f0u\\\u0081\u000f\u00a2\u0010\u0084d\u00fb\u00db\u00caX\u00b2#\u00a0\u0010\u00b8M Qo\u00ea\u00bb\u0005\u0006\u0012[\f\u00d9\u00eev\u0017".length();
                                    var25_15 = 16;
                                    var24_16 = -1;
lbl47:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_16;
                                        ReflectionUtil157 = var26_13.substring(ItemUtil10, ItemUtil10 + var25_15);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl52:
                                // 1 sources

                                while (true) {
                                    var29_11[var27_12++] = WaypointPanel.b(var30_17).intern();
                                    if ((var24_16 += var25_15) < var28_14) {
                                        var25_15 = var26_13.charAt(var24_16);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_17 = var22_9.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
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
                        WaypointPanel.g = var29_11;
                        WaypointPanel.j = new String[16];
                        WaypointPanel.v = new HashMap<K, V>(13);
                        var11_18 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_19 = 1; var12_19 < 8; ++var12_19) {
                            v12 = v12;
                            v12[var12_19] = (byte)(var31 << var12_19 * 8 >>> 56);
                        }
                        var11_18.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_20 = new long[8];
                        var14_21 = 0;
                        var15_22 = "C\u00ae\u0003\u00bd\u0019\u00eam\u0095c\u00a0D7\u0081\u00b5\u009f4\u00db\u0088lfr\u00c4\u0097\u00c3h\u00d7\n\u00c5_\u00de\u009f{F}\u009eVt\u00ebe\u00a00\u00d7\u00cc\u001e\u00bc\u00df\u001f\"";
                        var16_23 = "C\u00ae\u0003\u00bd\u0019\u00eam\u0095c\u00a0D7\u0081\u00b5\u009f4\u00db\u0088lfr\u00c4\u0097\u00c3h\u00d7\n\u00c5_\u00de\u009f{F}\u009eVt\u00ebe\u00a00\u00d7\u00cc\u001e\u00bc\u00df\u001f\"".length();
                        var13_24 = 0;
                        while (true) {
                            var18_25 = var15_22.substring(var13_24, var13_24 += 8).getBytes("ISO-8859-1");
                            v13 = var17_20;
                            v14 = var14_21++;
                            v15 = ((long)var18_25[0] & 255L) << 56 | ((long)var18_25[1] & 255L) << 48 | ((long)var18_25[WatermarkWidget] & 255L) << 40 | ((long)var18_25[3] & 255L) << 32 | ((long)var18_25[4] & 255L) << 24 | ((long)var18_25[5] & 255L) << 16 | ((long)var18_25[6] & 255L) << 8 | (long)var18_25[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_24 < var16_23) ** continue;
                            var15_22 = "'HSO\u00a0C\u00dc\u0089;Q\u00c8F\u008a\u00bc\u0095\u00ad";
                            var16_23 = "'HSO\u00a0C\u00dc\u0089;Q\u00c8F\u008a\u00bc\u0095\u00ad".length();
                            var13_24 = 0;
                            while (true) {
                                var18_25 = var15_22.substring(var13_24, var13_24 += 8).getBytes("ISO-8859-1");
                                v13 = var17_20;
                                v14 = var14_21++;
                                v15 = ((long)var18_25[0] & 255L) << 56 | ((long)var18_25[1] & 255L) << 48 | ((long)var18_25[WatermarkWidget] & 255L) << 40 | ((long)var18_25[3] & 255L) << 32 | ((long)var18_25[4] & 255L) << 24 | ((long)var18_25[5] & 255L) << 16 | ((long)var18_25[6] & 255L) << 8 | (long)var18_25[7] & 255L;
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
                            if (var13_24 < var16_23) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_26 = v15;
                    var21_27 = var11_18.doFinal(new byte[]{(byte)(var19_26 >>> 56), (byte)(var19_26 >>> 48), (byte)(var19_26 >>> 40), (byte)(var19_26 >>> 32), (byte)(var19_26 >>> 24), (byte)(var19_26 >>> 16), (byte)(var19_26 >>> 8), (byte)var19_26});
                    v17 = ((long)var21_27[0] & 255L) << 56 | ((long)var21_27[1] & 255L) << 48 | ((long)var21_27[WatermarkWidget] & 255L) << 40 | ((long)var21_27[3] & 255L) << 32 | ((long)var21_27[4] & 255L) << 24 | ((long)var21_27[5] & 255L) << 16 | ((long)var21_27[6] & 255L) << 8 | (long)var21_27[7] & 255L;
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
                WaypointPanel.q = var17_20;
                WaypointPanel.u = new Integer[8];
                var1_28 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_29 = 1; var2_29 < 8; ++var2_29) {
                    v20 = v20;
                    v20[var2_29] = (byte)(var31 << var2_29 * 8 >>> 56);
                }
                var1_28.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_30 = new long[3];
                var4_31 = 0;
                var5_32 = "\u00e3\u00f4-\u0094\n-\u00e7\u00ae\u00e3\u00f4-\u0094\n-\u00e7\u00aeG1\u008dU\u0011\u00af\u00d6\u008a";
                var6_33 = "\u00e3\u00f4-\u0094\n-\u00e7\u00ae\u00e3\u00f4-\u0094\n-\u00e7\u00aeG1\u008dU\u0011\u00af\u00d6\u008a".length();
                var3_34 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl138:
                // 1 sources

                while (true) {
                    var0_30[v21] = ((long)var10_37[0] & 255L) << 56 | ((long)var10_37[1] & 255L) << 48 | ((long)var10_37[WatermarkWidget] & 255L) << 40 | ((long)var10_37[3] & 255L) << 32 | ((long)var10_37[4] & 255L) << 24 | ((long)var10_37[5] & 255L) << 16 | ((long)var10_37[6] & 255L) << 8 | (long)var10_37[7] & 255L;
                    if (var3_34 < var6_33) ** continue;
                    break block26;
                    break;
                }
            }
            var7_35 = var5_32.substring(var3_34, var3_34 += 8).getBytes("ISO-8859-1");
            v21 = var4_31++;
            var8_36 = ((long)var7_35[0] & 255L) << 56 | ((long)var7_35[1] & 255L) << 48 | ((long)var7_35[WatermarkWidget] & 255L) << 40 | ((long)var7_35[3] & 255L) << 32 | ((long)var7_35[4] & 255L) << 24 | ((long)var7_35[5] & 255L) << 16 | ((long)var7_35[6] & 255L) << 8 | (long)var7_35[7] & 255L;
            var10_37 = var1_28.doFinal(new byte[]{(byte)(var8_36 >>> 56), (byte)(var8_36 >>> 48), (byte)(var8_36 >>> 40), (byte)(var8_36 >>> 32), (byte)(var8_36 >>> 24), (byte)(var8_36 >>> 16), (byte)(var8_36 >>> 8), (byte)var8_36});
            ** while (true)
        }
        WaypointPanel.a = new WaypointPanel(var35_2);
        WaypointPanel.O = new ArrayList<E>();
        WaypointPanel.i = new ClickGuiState(Easing.OUT_QUINT, var0_30[1], (short)var40_6, (short)var41_7, var42_8);
        WaypointPanel.d = new ClickGuiState(Easing.OUT_QUINT, var0_30[0], (short)var40_6, (short)var41_7, var42_8);
        WaypointPanel.T = new ClickGuiState(Easing.OUT_QUINT, var0_30[WatermarkWidget], (short)var40_6, (short)var41_7, var42_8);
        7937279769855756590L ^ var31;
        WaypointPanel.B = new LambdaFn05(var37_3, (char)var38_4, "Name", WaypointPanel.a.K(), null, (char)var39_5, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, E(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        8022651461869225584L ^ var31;
        WaypointPanel.t = new LambdaFn05(var37_3, (char)var38_4, "Server", WaypointPanel.a.K(), null, (char)var39_5, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, W(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        WaypointPanel.z = new LambdaFn05(var37_3, (char)var38_4, "X", WaypointPanel.a.K(), null, (char)var39_5, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, n(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        WaypointPanel.w = new LambdaFn05(var37_3, (char)var38_4, "Y", WaypointPanel.a.K(), null, (char)var39_5, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, D(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        WaypointPanel.G = new LambdaFn05(var37_3, (char)var38_4, "Z", WaypointPanel.a.K(), null, (char)var39_5, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, x(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        WaypointPanel.a.y(var33Fixall);
        WaypointPanel.a.u(290.0f);
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
        return numberFormatException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6DE2;
        if (j[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WaypointPanel", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = g[n11].getBytes("ISO-8859-1");
            WaypointPanel.j[n11] = WaypointPanel.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return j[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WaypointPanel.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WaypointPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x565F;
        if (u[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = q[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WaypointPanel", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WaypointPanel.u[n11] = n12;
        }
        return u[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WaypointPanel.d(n10, l10);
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
            throw new RuntimeException("su/catlean/WaypointPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WaypointPanel.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WaypointPanel.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

