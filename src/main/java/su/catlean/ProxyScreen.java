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
import su.catlean.ClickGuiState;
import su.catlean.GuiUtil12;
import su.catlean.LambdaFn05;
import su.catlean.GuiUtil14;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.Easing;
import su.catlean.Proxy;
import su.catlean.ThreadUtil02;

public final class ProxyScreen
extends GuiPanel {
    @NotNull
    public static final ProxyScreen m;
    @NotNull
    private static final List N;
    @Nullable
    private static GuiUtil14 W;
    @Nullable
    private static GuiUtil14 R;
    @Nullable
    private static GuiUtil14 x;
    @Nullable
    private static GuiUtil12 O;
    @NotNull
    private static ClickGuiState X;
    @NotNull
    private static ClickGuiState E;
    @NotNull
    private static ClickGuiState H;
    private static boolean T;
    private static float F;
    @NotNull
    private static final LambdaFn05 g;
    @NotNull
    private static final LambdaFn05 w;
    @NotNull
    private static final LambdaFn05 U;
    @NotNull
    private static final LambdaFn05 q;
    @NotNull
    private static final LambdaFn05 t;
    private static String[] K;
    private static final long a;
    private static final String[] d;
    private static final String[] h;
    private static final Map b;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map s;

    private ProxyScreen(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x3490A6078306L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        long cfr_ignored_0 = 0x300BE0996C8A37BAL ^ l10;
        super("proxy-panel", (short)n10, n11, n12, 0.0f, 0.0f, 0.0f, 0.0f, (int)ProxyScreen.d("m", (int)6510, (long)(0x4A3BBFB9F3177623L ^ l10)), null);
    }

    @NotNull
    public final List G() {
        return N;
    }

    @Nullable
    public final GuiUtil14 O() {
        return W;
    }

    public final void l(@Nullable GuiUtil14 dx2) {
        W = dx2;
    }

    @Nullable
    public final GuiUtil14 c() {
        return x;
    }

    public final void H(@Nullable GuiUtil14 dx2) {
        x = dx2;
    }

    @Nullable
    public final GuiUtil12 i() {
        return O;
    }

    public final void g(@Nullable GuiUtil12 di2) {
        O = di2;
    }

    @NotNull
    public final ClickGuiState B() {
        return X;
    }

    public final void l(long a10, @NotNull ClickGuiState aa2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(aa2, (String)((Object)ProxyScreen.b("o", (int)24964, (long)(0x7D48DB33050DB1DL ^ a10))));
        X = aa2;
    }

    @Override
    public void y(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0x3E0242BC39EEL;
        long l13 = l11 ^ 0x65BF33499187L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        N.clear();
        Iterable iterable = ThreadUtil02.p.E(n10, (short)n11, (short)n12);
        boolean bl2 = false;
        for (Object t10 : iterable) {
            Proxy v12 = (Proxy)t10;
            boolean bl3 = false;
            N.add(new GuiUtil12(l12, v12));
            if (l10 < 0L) break;
            if (l10 >= 0L) continue;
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

    private final void L(long l10, String string) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x72769FE786B7L;
        long l13 = l11 ^ 0x1DB14DFB75CEL;
        long l14 = l11 ^ 0x69F5A81CAD3BL;
        ThreadUtil02.p.Z(l14, new Proxy(string, "", 0, "", "", false, l12, 0, (int)ProxyScreen.d("m", (int)5847, (long)(0x1675DE3C4E075898L ^ l10)), null));
        this.y(l13);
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[TRYBLOCK]], but top level block is 14[SWITCH]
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
                                            var9_6 = ReflectionInterop.a("A", (long)5738030016178504385L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.h() + 76.0f);
                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    Proxy = var9_6;
                                                    if (a >= 0L) {
                                                        if (Proxy == null) break block21;
                                                        if (EnumHolder135 > 0) break block22;
                                                    }
                                                    ** GOTO lbl24
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)5712917470758891016L, (long)a);
                                                }
                                                cfr_tempFixall = (double)var10_5 - mouseX;
                                                EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)5712917470758891016L, (long)a);
                                            }
                                        }
                                        try {
                                            try {
                                                Proxy = var9_6;
lbl24:
                                                // WatermarkWidget sources

                                                if (Proxy == null) break block23;
                                                if (EnumHolder135 > 0) break block24;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5712917470758891016L, (long)a);
                                            }
                                            EnumHolder135 = (double)true;
                                            break block23;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5712917470758891016L, (long)a);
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
                                    if (a >= 0L) {
                                        if (ReflectionUtil157 == null) break block25;
                                        if (EnumHolder137 > 0) break block26;
                                    }
                                    ** GOTO lbl62
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5712917470758891016L, (long)a);
                                }
                                cfr_temp_3 = (double)var10_5 - mouseY;
                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5712917470758891016L, (long)a);
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var9_6;
lbl62:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 == null) break block27;
                                if (EnumHolder137 > 0) break block28;
                            }
                            catch (NumberFormatException v10) {
                                throw ReflectionInterop.a("A", (Object)v10, (long)5712917470758891016L, (long)a);
                            }
                            EnumHolder137 = (double)true;
                            break block27;
                        }
                        catch (NumberFormatException v11) {
                            throw ReflectionInterop.a("A", (Object)v11, (long)5712917470758891016L, (long)a);
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block27;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    ProxyScreen.F += (float)amount * 7.0f;
                    ProxyScreen.F = Math.clamp(ProxyScreen.F, (float)ProxyScreen.N.size() * -29.0f, 0.0f);
                }
            }
            catch (NumberFormatException v12) {
                throw ReflectionInterop.a("A", (Object)v12, (long)5712917470758891016L, (long)a);
            }
        }
    }

    private static final Unit M(LambdaFn05 dj2) {
        block5: {
            long l10 = a ^ 0x69A07A2B47FBL;
            long l11 = l10 ^ 0x6D70C0B8628FL;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x71BC4388565AC9DEL ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = O;
                    if (object != null && (object = ((GuiUtil12)object).E()) != null) {
                    }
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4743367806104035476L, (long)l10);
                }
                ((Proxy)object).c(l11, dj2.f());
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4743367806104035476L, (long)l10);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit x(LambdaFn05 dj2) {
        block4: {
            long l10 = a ^ 0x7A3A5180251BL;
            long l11 = l10 ^ 0x4FD073EE7E07L;
            int n10 = (int)(l11 >>> 32);
            int n11 = (int)(l11 << 32 >>> 48);
            int n12 = (int)(l11 << 48 >>> 48);
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x71BC50127DF1AB3EL ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = O;
                    if (object == null || (object = ((GuiUtil12)object).E()) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2536582642312249972L, (long)l10);
                }
                ((Proxy)object).s(n10, (char)n11, dj2.f(), (char)n12);
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2536582642312249972L, (long)l10);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit A(LambdaFn05 dj2) {
        block6: {
            Object object;
            Object object2;
            block8: {
                long l10;
                block7: {
                    l10 = a ^ 0xB8E8C742FFDL;
                    try {
                        Integer n10;
                        try {
                            try {
                                long cfr_ignored_0 = 0x5CE726AF1AC72508L ^ l10;
                                Intrinsics.checkNotNullParameter(dj2, "it");
                                object2 = O;
                                if (object2 == null || (object2 = ((GuiUtil12)object2).E()) == null) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3014511022162938006L, (long)l10);
                            }
                            n10 = StringsKt.toIntOrNull(dj2.f());
                            if (n10 == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3014511022162938006L, (long)l10);
                        }
                        object = n10;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3014511022162938006L, (long)l10);
                    }
                }
                object = ProxyScreen.d("m", (int)2036, (long)(0x38C218B6060F1A27L ^ l10));
            }
            ((Proxy)object2).s(Math.abs(object));
        }
        return Unit.INSTANCE;
    }

    private static final Unit b(LambdaFn05 dj2) {
        block5: {
            long l10 = a ^ 0x4555A9E8B02L;
            long l11 = l10 ^ 0x1CFA1338D26EL;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x71BC2E7D76EF0527L ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = O;
                    if (object != null && (object = ((GuiUtil12)object).E()) != null) {
                    }
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8274592362543502229L, (long)l10);
                }
                ((Proxy)object).A(l11, dj2.f());
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8274592362543502229L, (long)l10);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit l(LambdaFn05 dj2) {
        block5: {
            long l10 = a ^ 0x4C1758BF8560L;
            long l11 = l10 ^ 0x173B3A4B5DF2L;
            try {
                Object object;
                try {
                    long cfr_ignored_0 = 0x71BC663F74CE0B45L ^ l10;
                    Intrinsics.checkNotNullParameter(dj2, "it");
                    object = O;
                    if (object != null && (object = ((GuiUtil12)object).E()) != null) {
                    }
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8986662214650945015L, (long)l10);
                }
                ((Proxy)object).F(l11, dj2.f());
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8986662214650945015L, (long)l10);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit d() {
        long l10 = a ^ 0x12CB1EE74338L;
        long l11 = l10 ^ 0xE65A70A9F6DL;
        GuiUtil12 di2 = O;
        Intrinsics.checkNotNull(di2);
        ThreadUtil02.p.d(di2.E(), l11);
        Collection collection = N;
        GuiUtil12 di3 = O;
        TypeIntrinsics.asMutableCollection(collection).remove(di3);
        O = null;
        return Unit.INSTANCE;
    }

    private static final Unit a(String string) {
        long l10 = a ^ 0x1DE483051346L;
        long l11 = l10 ^ 0x1FE84BA6979AL;
        long cfr_ignored_0 = 0x71BC37CCAF749D63L ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        m.L(l11, string);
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
                                ProxyScreen.a = KeyCombiner.a(1015426499464787753L, 2681694252977960844L, MethodHandles.lookup().lookupClass()).a(187653429368415L);
                                EnumHolder135 = var31 = ProxyScreen.a ^ 76488473489917L;
                                var33Fixall = EnumHolder135 ^ 94234164967507L;
                                var35_2 = EnumHolder135 ^ 18066754687643L;
                                var37_3 = EnumHolder135 ^ 56416064640036L;
                                Proxy = EnumHolder135 ^ 15896819215806L;
                                var39_4 = (int)(Proxy >>> 32);
                                var40_5 = (int)(Proxy << 32 >>> 48);
                                var41_6 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 29877815698919L;
                                var42_7 = (int)(ShaderManager >>> 48);
                                var43_8 = (int)(ShaderManager << 16 >>> 48);
                                var44_9 = (int)(ShaderManager << 32 >>> 32);
                                ProxyScreen.b = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", null, (long)5233805585331878165L, (long)var31);
                                var22_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_11 = 1; var23_11 < 8; ++var23_11) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_11] = (byte)(var31 << var23_11 * 8 >>> 56);
                                }
                                var22_10.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_12 = new String[18];
                                var27_13 = 0;
                                var26_14 = "\u00fc\u0004%\u00c7:\u0098t\u0091}\u00a3\u0001\u00e6B\u00e3\u00ba\u00d7\u0010\u00b0\u008fX~u\u00cf\u009a\u00a1>]\u00a6\u00c9\u00cc\u00ef\r\u009c\u0010\u00acw4\u00c1\u00d8L\u001e\u0001:u\u00c7\u00ed/gH\u00ef\u0010\u00f3\u00e0\u0089\u00e7\u00fas\u0083\u00e7\u001e\u00cb\u00d6\u001c\u00f6T\u0005O\u0010\u00bbN=\u008a(\u00f4\u00dd\u0016J`\u0001\u00cfr\u00c0\u00ff9\u0010p{?z\u009e1M\u0017{\u00c4\u00adL\u00af \u00fd\u00b9\u0018Y,\u00e1\u0090\u0007\u00b1\u00c4PO%p\u00d4*\u00bb\u00b3\u007f3\u0011.\u00a5\u0095NX\u00a2\u0010j\u00c5\u008d\u001fsi\u008b\u00a6W{\u00ac\u00c1\u00df#I\u00ee\u0010\u00ee\u00ef\u000e\u009d+\u00b7\u00ad\u00f2kS\u001c\u00a8\u0007&\u000e\u00ec\u0018\u00cb\u00c9\u008di\u00b3\u00bfBtKy\u00b4J>O\u00b6\u00dak=\u00e6\u00e3\u00fe\u00bb3\u00ef\u0098\u0087_w\ffj&\u00f0\u009fES\u0081\u00fc\u00bd&8\u00a1\u00c4\u00e8\u001f\u00e8\u0084\u00d44C\u00e5_H{\u00c00\u0099\u0011)JY\u0087\u00a2\u00fd\u00d9J\u00832\u00b67E\u00a7W0\u00aefI\u00e2\u00d9r\u001b\u00a0\u00ba\u00e5\u00bf\u00cc\u00b0gX\u00a3\u008c`\u000e\"+\u001a\u0015\u00c1\u00eb\u008b\u0081:\u0093\u00f7\u009e\u00f7\\\u00a4H\u00af\u0000~\u00fc\u00d7!\u00b5.\u00ecl\u00b2\u0096\u008b\u0000\u00a7\u00e8Si\u00baGO\u00fa\u001b\u00aa\u0005\u00c0\u00ec\f\u00cf\u00b3\u00cdr\u00be\u0015\u0014kx#\u00f5ka\u0098\u00d78M\u00d6<8k??/\u009fi\b4E\u0006uo0\u00c2\u0017\u000e\u00df\u009d\u000b\u00b0\u0010;\u00feuA\u00af\u0016\u0013\u00ea\u0083\u0010\u00b9=\u00c8>\u00ab\u00e5\u0010\u0091q\u00ea=\u00b2cf\u00daQ\u00b8\u0005?\u001b\u0005\u00b0\\\u0010u\u00a2\u0012\u00f7\fZDN\u001a\u00a4\u000eL\u0094\u0007E\u0001 \u009a\u00b2\u0018\u0085\u008c\u0090\u0005\u0090\u0005u4\u0003\u00b2:$\u00f7\u0095Gz\u0083\u00a2\u00cc\u00d1b\u00f8:\u00cd%%\u00d9\u0011\u00ad\u0010\u0012h\u00e8\u00feC \u0093\u009b\u007f\u00f7\u0084g\n\u00f1\u0017\u00a0";
                                var28_15 = "\u00fc\u0004%\u00c7:\u0098t\u0091}\u00a3\u0001\u00e6B\u00e3\u00ba\u00d7\u0010\u00b0\u008fX~u\u00cf\u009a\u00a1>]\u00a6\u00c9\u00cc\u00ef\r\u009c\u0010\u00acw4\u00c1\u00d8L\u001e\u0001:u\u00c7\u00ed/gH\u00ef\u0010\u00f3\u00e0\u0089\u00e7\u00fas\u0083\u00e7\u001e\u00cb\u00d6\u001c\u00f6T\u0005O\u0010\u00bbN=\u008a(\u00f4\u00dd\u0016J`\u0001\u00cfr\u00c0\u00ff9\u0010p{?z\u009e1M\u0017{\u00c4\u00adL\u00af \u00fd\u00b9\u0018Y,\u00e1\u0090\u0007\u00b1\u00c4PO%p\u00d4*\u00bb\u00b3\u007f3\u0011.\u00a5\u0095NX\u00a2\u0010j\u00c5\u008d\u001fsi\u008b\u00a6W{\u00ac\u00c1\u00df#I\u00ee\u0010\u00ee\u00ef\u000e\u009d+\u00b7\u00ad\u00f2kS\u001c\u00a8\u0007&\u000e\u00ec\u0018\u00cb\u00c9\u008di\u00b3\u00bfBtKy\u00b4J>O\u00b6\u00dak=\u00e6\u00e3\u00fe\u00bb3\u00ef\u0098\u0087_w\ffj&\u00f0\u009fES\u0081\u00fc\u00bd&8\u00a1\u00c4\u00e8\u001f\u00e8\u0084\u00d44C\u00e5_H{\u00c00\u0099\u0011)JY\u0087\u00a2\u00fd\u00d9J\u00832\u00b67E\u00a7W0\u00aefI\u00e2\u00d9r\u001b\u00a0\u00ba\u00e5\u00bf\u00cc\u00b0gX\u00a3\u008c`\u000e\"+\u001a\u0015\u00c1\u00eb\u008b\u0081:\u0093\u00f7\u009e\u00f7\\\u00a4H\u00af\u0000~\u00fc\u00d7!\u00b5.\u00ecl\u00b2\u0096\u008b\u0000\u00a7\u00e8Si\u00baGO\u00fa\u001b\u00aa\u0005\u00c0\u00ec\f\u00cf\u00b3\u00cdr\u00be\u0015\u0014kx#\u00f5ka\u0098\u00d78M\u00d6<8k??/\u009fi\b4E\u0006uo0\u00c2\u0017\u000e\u00df\u009d\u000b\u00b0\u0010;\u00feuA\u00af\u0016\u0013\u00ea\u0083\u0010\u00b9=\u00c8>\u00ab\u00e5\u0010\u0091q\u00ea=\u00b2cf\u00daQ\u00b8\u0005?\u001b\u0005\u00b0\\\u0010u\u00a2\u0012\u00f7\fZDN\u001a\u00a4\u000eL\u0094\u0007E\u0001 \u009a\u00b2\u0018\u0085\u008c\u0090\u0005\u0090\u0005u4\u0003\u00b2:$\u00f7\u0095Gz\u0083\u00a2\u00cc\u00d1b\u00f8:\u00cd%%\u00d9\u0011\u00ad\u0010\u0012h\u00e8\u00feC \u0093\u009b\u007f\u00f7\u0084g\n\u00f1\u0017\u00a0".length();
                                var25_16 = 16;
                                var24_17 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_17;
                                    ReflectionUtil157 = var26_14.substring(EnumHolder137, EnumHolder137 + var25_16);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl40:
                                // 1 sources

                                while (true) {
                                    var29_12[var27_13++] = ProxyScreen.b(var30_18).intern();
                                    if ((var24_17 += var25_16) < var28_15) {
                                        var25_16 = var26_14.charAt(var24_17);
                                        ** continue;
                                    }
                                    var26_14 = "\u008f$\u00bc\u0004\u00fbm\u0004\u00b5i\u00c9'\u00faF\u00f1\u0003\u00d9\u0010\u00e4\u0019\u00abx\u0092\u0095'c\u00a9\u00b0Uu\t\u0014\u00d8l";
                                    var28_15 = "\u008f$\u00bc\u0004\u00fbm\u0004\u00b5i\u00c9'\u00faF\u00f1\u0003\u00d9\u0010\u00e4\u0019\u00abx\u0092\u0095'c\u00a9\u00b0Uu\t\u0014\u00d8l".length();
                                    var25_16 = 16;
                                    var24_17 = -1;
lbl49:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_17;
                                        ReflectionUtil157 = var26_14.substring(ItemUtil10, ItemUtil10 + var25_16);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl54:
                                // 1 sources

                                while (true) {
                                    var29_12[var27_13++] = ProxyScreen.b(var30_18).intern();
                                    if ((var24_17 += var25_16) < var28_15) {
                                        var25_16 = var26_14.charAt(var24_17);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_18 = var22_10.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl66:
                                // 1 sources

                                ** continue;
                            }
                        }
                        ProxyScreen.d = var29_12;
                        ProxyScreen.h = new String[18];
                        ProxyScreen.s = new HashMap<K, V>(13);
                        var11_19 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_20 = 1; var12_20 < 8; ++var12_20) {
                            v12 = v12;
                            v12[var12_20] = (byte)(var31 << var12_20 * 8 >>> 56);
                        }
                        var11_19.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_21 = new long[8];
                        var14_22 = 0;
                        var15_23 = "\u0094\u00cb$\u00b8\u00f24\u00c3\u00b1\u00f7S1[\u0016\u00ea\u0099\u00b34C\u00db\u00a5%x\u00aaC\"p\u00e5\u00f4\u0019\u0010n\u00c0\u00e8z\u00ff+\u00d6H\u000f\"dD\u00b25v\u00e5\u00ae\u00c5";
                        var16_24 = "\u0094\u00cb$\u00b8\u00f24\u00c3\u00b1\u00f7S1[\u0016\u00ea\u0099\u00b34C\u00db\u00a5%x\u00aaC\"p\u00e5\u00f4\u0019\u0010n\u00c0\u00e8z\u00ff+\u00d6H\u000f\"dD\u00b25v\u00e5\u00ae\u00c5".length();
                        var13_25 = 0;
                        while (true) {
                            var18_26 = var15_23.substring(var13_25, var13_25 += 8).getBytes("ISO-8859-1");
                            v13 = var17_21;
                            v14 = var14_22++;
                            v15 = ((long)var18_26[0] & 255L) << 56 | ((long)var18_26[1] & 255L) << 48 | ((long)var18_26[WatermarkWidget] & 255L) << 40 | ((long)var18_26[3] & 255L) << 32 | ((long)var18_26[4] & 255L) << 24 | ((long)var18_26[5] & 255L) << 16 | ((long)var18_26[6] & 255L) << 8 | (long)var18_26[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl93:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_25 < var16_24) ** continue;
                            var15_23 = ",m\u00a7\u00b6\u000fC\u00a7:*l\u00d2\u00bb\u00bd#\u0090\t";
                            var16_24 = ",m\u00a7\u00b6\u000fC\u00a7:*l\u00d2\u00bb\u00bd#\u0090\t".length();
                            var13_25 = 0;
                            while (true) {
                                var18_26 = var15_23.substring(var13_25, var13_25 += 8).getBytes("ISO-8859-1");
                                v13 = var17_21;
                                v14 = var14_22++;
                                v15 = ((long)var18_26[0] & 255L) << 56 | ((long)var18_26[1] & 255L) << 48 | ((long)var18_26[WatermarkWidget] & 255L) << 40 | ((long)var18_26[3] & 255L) << 32 | ((long)var18_26[4] & 255L) << 24 | ((long)var18_26[5] & 255L) << 16 | ((long)var18_26[6] & 255L) << 8 | (long)var18_26[7] & 255L;
                                v16 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl106:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_25 < var16_24) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_27 = v15;
                    var21_28 = var11_19.doFinal(new byte[]{(byte)(var19_27 >>> 56), (byte)(var19_27 >>> 48), (byte)(var19_27 >>> 40), (byte)(var19_27 >>> 32), (byte)(var19_27 >>> 24), (byte)(var19_27 >>> 16), (byte)(var19_27 >>> 8), (byte)var19_27});
                    v17 = ((long)var21_28[0] & 255L) << 56 | ((long)var21_28[1] & 255L) << 48 | ((long)var21_28[WatermarkWidget] & 255L) << 40 | ((long)var21_28[3] & 255L) << 32 | ((long)var21_28[4] & 255L) << 24 | ((long)var21_28[5] & 255L) << 16 | ((long)var21_28[6] & 255L) << 8 | (long)var21_28[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl119:
                        // 1 sources

                        ** continue;
                    }
                }
                ProxyScreen.i = var17_21;
                ProxyScreen.j = new Integer[8];
                var1_29 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_30 = 1; var2_30 < 8; ++var2_30) {
                    v20 = v20;
                    v20[var2_30] = (byte)(var31 << var2_30 * 8 >>> 56);
                }
                var1_29.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_31 = new long[3];
                var4_32 = 0;
                var5_33 = "\u0017\u00cd\u00ddU^~\u00be\u009aE%\u00db\u0098T@\u00a5\u001e\u0017\u00cd\u00ddU^~\u00be\u009a";
                var6_34 = "\u0017\u00cd\u00ddU^~\u00be\u009aE%\u00db\u0098T@\u00a5\u001e\u0017\u00cd\u00ddU^~\u00be\u009a".length();
                var3_35 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl140:
                // 1 sources

                while (true) {
                    var0_31[v21] = ((long)var10_38[0] & 255L) << 56 | ((long)var10_38[1] & 255L) << 48 | ((long)var10_38[WatermarkWidget] & 255L) << 40 | ((long)var10_38[3] & 255L) << 32 | ((long)var10_38[4] & 255L) << 24 | ((long)var10_38[5] & 255L) << 16 | ((long)var10_38[6] & 255L) << 8 | (long)var10_38[7] & 255L;
                    if (var3_35 < var6_34) ** continue;
                    break block26;
                    break;
                }
            }
            var7_36 = var5_33.substring(var3_35, var3_35 += 8).getBytes("ISO-8859-1");
            v21 = var4_32++;
            var8_37 = ((long)var7_36[0] & 255L) << 56 | ((long)var7_36[1] & 255L) << 48 | ((long)var7_36[WatermarkWidget] & 255L) << 40 | ((long)var7_36[3] & 255L) << 32 | ((long)var7_36[4] & 255L) << 24 | ((long)var7_36[5] & 255L) << 16 | ((long)var7_36[6] & 255L) << 8 | (long)var7_36[7] & 255L;
            var10_38 = var1_29.doFinal(new byte[]{(byte)(var8_37 >>> 56), (byte)(var8_37 >>> 48), (byte)(var8_37 >>> 40), (byte)(var8_37 >>> 32), (byte)(var8_37 >>> 24), (byte)(var8_37 >>> 16), (byte)(var8_37 >>> 8), (byte)var8_37});
            ** while (true)
        }
        ProxyScreen.m = new ProxyScreen(var37_3);
        ProxyScreen.N = new ArrayList<E>();
        ProxyScreen.X = new ClickGuiState(Easing.OUT_QUINT, var0_31[0], (short)var42_7, (short)var43_8, var44_9);
        ProxyScreen.E = new ClickGuiState(Easing.OUT_QUINT, var0_31[WatermarkWidget], (short)var42_7, (short)var43_8, var44_9);
        ProxyScreen.H = new ClickGuiState(Easing.OUT_QUINT, var0_31[1], (short)var42_7, (short)var43_8, var44_9);
        8982758896120136802L ^ var31;
        ProxyScreen.g = new LambdaFn05(var39_4, (char)var40_5, "Name", ProxyScreen.m.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, M(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        6825006970798704621L ^ var31;
        ProxyScreen.w = new LambdaFn05(var39_4, (char)var40_5, "IP", ProxyScreen.m.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, x(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        5368315530436275602L ^ var31;
        ProxyScreen.U = new LambdaFn05(var39_4, (char)var40_5, "Port", ProxyScreen.m.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, A(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        ProxyScreen.q = new LambdaFn05(var39_4, (char)var40_5, (String)ProxyScreen.b("o", (int)16177, (long)(6992499271625320554L ^ var31)), ProxyScreen.m.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, b(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        4973570070182740270L ^ var31;
        ProxyScreen.t = new LambdaFn05(var39_4, (char)var40_5, "Pass", ProxyScreen.m.K(), null, (char)var41_6, (Function1<LambdaFn05, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, l(su.catlean.LambdaFn05 ), (Lsu/catlean/LambdaFn05;)Lkotlin/Unit;)(), 4, null);
        ThreadUtil02.p.l(var35_2);
        ProxyScreen.m.y(var33Fixall);
        ProxyScreen.m.u(530.0f);
    }

    public static void f(String[] stringArray) {
        K = stringArray;
    }

    public static String[] k() {
        return K;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E0B;
        if (h[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])b.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    b.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ProxyScreen", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            ProxyScreen.h[n11] = ProxyScreen.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ProxyScreen.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ProxyScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4A93;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ProxyScreen", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ProxyScreen.j[n11] = n12;
        }
        return j[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ProxyScreen.d(n10, l10);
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
            throw new RuntimeException("su/catlean/ProxyScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ProxyScreen.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ProxyScreen.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

