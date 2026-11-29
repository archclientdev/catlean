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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder19;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.EnumHolder79;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ItemsValue;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn32;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class ChestStealer
extends ModuleBase {
    @NotNull
    public static final ChestStealer I;
    static final KProperty[] L;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final LambdaFn32 c;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final LambdaFn29 m;
    @NotNull
    private static final LambdaFn29 Q;
    @NotNull
    private static final LambdaFn29 B;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final ReflectionUtil84 d;
    @NotNull
    private static final ReflectionUtil84 J;
    @NotNull
    private static final ReflectionUtil84 S;
    private static int b;
    private static int P;
    private static final long f;
    private static final String[] i;
    private static final String[] k;
    private static final Map l;
    private static final long[] o;
    private static final Integer[] q;
    private static final Map r;

    private ChestStealer(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x3C8C7F9CCA64L;
        long cfr_ignored_0 = 0x49401DCA744A82D8L ^ l10;
        super(l11, "chest-stealer", CategoryRegistry.b(), null, 4, null);
    }

    private final EnumHolder79 t(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x31B526BD0EBBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder79)((Object)g.k((short)n10, this, L[0], (short)n11, n12));
    }

    private final EnumHolder19 k(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x3BC674F61E5CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder19)((Object)s.k((short)n10, this, L[1], (short)n11, n12));
    }

    private final ItemsValue K(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x7241197FF910L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ItemsValue)c.k((short)n10, this, L[WatermarkWidget], (short)n11, n12);
    }

    private final int r(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x51665E132C81L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, L[3], (short)n11, n12)).intValue();
    }

    private final int h(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ f;
        long l12 = l11 ^ 0x10AA375D8605L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)m.k((short)n11, this, L[4], (short)n12, n13)).intValue();
    }

    private final int P(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x177B79760C9EL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)Q.k((short)n12, this, L[5], (short)n13, n14)).intValue();
    }

    private final int J(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x32EAD36357F8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, L[ChestStealer.c("h", (int)16015, (long)(0x4756827F6D0A2922L ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean V(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x2F63ED87E5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, L[ChestStealer.c("h", (int)17666, (long)(0x7EFB0C2488102B7L ^ l10))], (short)n11, n12);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x7B8828BAE51AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5BA7758D9DA9C2CEL ^ l10;
        return (Boolean)e.k((short)n10, this, L[8], (short)n11, n12);
    }

    private final boolean v(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x41B09FB8296FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, L[ChestStealer.c("h", (int)27487, (long)(0x1930EC34B8978273L ^ l10))], (short)n11, n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x331EDB1CF7A0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, L[ChestStealer.c("h", (int)24820, (long)(0x521A5C9650C45713L ^ l10))], (short)n11, n12);
    }

    @Flow
    private final void L(PostTasksProcessEvent postTasksProcessEvent) {
        block5: {
            ChestStealer t92;
            long l10;
            block4: {
                long l11;
                long l12 = l11 = f ^ 0x5DAB27403899L;
                long l13 = l12 ^ 0x5EEE2CCBC4FFL;
                l10 = l12 ^ 0x1DBE7A784103L;
                int n10 = 66;
                try {
                    try {
                        t92 = this;
                        if (n10 == 0) break block4;
                        if (t92.t(l13) != EnumHolder79.FAST) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    t92 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            t92.F(false, l10);
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void p(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [15[DOLOOP]], but top level block is 3[TRYBLOCK]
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
    private final void F(boolean var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [38[UNCONDITIONALDOLOOP]], but top level block is 39[WHILELOOP]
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

    private final void f(long l10) {
        long l11 = l10 = f ^ l10;
        long l12 = l11 ^ 0x3BD9B6E9711DL;
        long l13 = l11 ^ 0x3F77067412C8L;
        int n10 = (int)(l13 >>> 32);
        long l14 = l13 << 32 >>> 32;
        long l15 = l11 ^ 0x38A6485F9853L;
        int n11 = (int)(l15 >>> 32);
        int n12 = (int)(l15 << 32 >>> 48);
        int n13 = (int)(l15 << 48 >>> 48);
        long l16 = l11 ^ 0x1D37E24AC335L;
        long l17 = l11 ^ 0x7EBB6F3AB84CL;
        P = ReflectionUtil69.l(new IntRange(this.r(l17), this.h(n10, l14)), false, WatermarkWidget, null, l12);
        b = ReflectionUtil69.l(new IntRange(this.P(n11, (short)n12, n13), this.J(l16)), false, WatermarkWidget, null, l12);
    }

    /*
     * Exception decompiling
     */
    private final boolean c(byte var1Fixall, int var2_2, int var3_3, ItemStack var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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
    private final boolean x(int var1Fixall, char var2_2, GenericContainerScreenHandler var3_3, int var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private static final boolean u() {
        boolean bl2;
        long l10 = f ^ 0x5747EFB96421L;
        long l11 = l10 ^ 0x5E71B67988A0L;
        try {
            bl2 = I.k(l11) != EnumHolder19.NONE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        long l10 = f ^ 0x1D4414A4C5FAL;
        long l11 = l10 ^ 0x1E011F2F399CL;
        try {
            bl2 = I.t(l11) == EnumHolder79.FAST;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        long l10 = f ^ 0xF4F001695F1L;
        long l11 = l10 ^ 0xC0A0B9D6997L;
        try {
            bl2 = I.t(l11) == EnumHolder79.FAST;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean x() {
        boolean bl2;
        long l10 = f ^ 0xAB9209F0B29L;
        long l11 = l10 ^ 0x9FC2B14F74FL;
        try {
            bl2 = I.t(l11) == EnumHolder79.ON_TICK;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        long l10 = f ^ 0x1D9286943419L;
        long l11 = l10 ^ 0x1ED78D1FC87FL;
        try {
            bl2 = I.t(l11) == EnumHolder79.ON_TICK;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean b() {
        long l10 = f ^ 0x4B18C96F784EL;
        long l11 = l10 ^ 0x38587BE1A3FCL;
        return I.v(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ChestStealer.f = KeyCombiner.a(4556922794277889137L, 1491869927525507891L, MethodHandles.lookup().lookupClass()).a(223342529494897L);
                        EnumHolder135 = var20 = ChestStealer.f ^ 128025039724721L;
                        var22Fixall = EnumHolder135 ^ 37280166337834L;
                        var24_2 = EnumHolder135 ^ 70604748472462L;
                        Proxy = EnumHolder135 ^ 33139708670377L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 48);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 57921590662175L;
                        var31_7 = EnumHolder135 ^ 123147270466599L;
                        var33_8 = EnumHolder135 ^ 7280273773548L;
                        ChestStealer.l = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[42];
                        var16_12 = 0;
                        var15_13 = "=qH\u0083\u00a8\u00f4N\u0084\u0006\u00e9\u00ff\u001f\u00ad.N\u00c2\u00b95{\u000f`\u0010,\u00b4_\u008c\u00a5\u0087\u008cw\u0005~8\u00004\u00d0\u00e0d^\u00a9[\u000e\u00d5Z\u00a5\u00b8\u00936x~\u00ea\u00eaaS\u00da\u00c1\u00f4\u00a4/\u008e^\t\u00ce\u00ae\u00cc\u009f\u00bb\u00a2K`H\u0004R\u0089\u00e3O}M\u00e3L\u0083\u00dc,\u00f9a\u00820Z^\u0010\u0017\"\u00d5\u00c1\u00d5v\u00ac\u0017\u00c1\u00dep\u0004\u00d4\u00d5x9\u0018\u009f$\u00d9\u008d\u0012\u00e9\u00c8r\u001c\u0094E\u008ep\u0004\u00e7\u00e6S\u00fa\u00106\u00a2\u00bf\u00a1\u00070A$\u00e88\u00dc\u00afl\u008d\u0006\u008aH \u00eb1\u00d2\\\u001bn\u00fb1\u00a6B\u00f8\u00c4:tZV\u008c\u00ea1Y\u0080\u0010\u000e\u00f8?(\u00ec\u00fb8\u00cf\u00d7&\u00c9\u001a`\u0017(\u000f\u00f3\u00a4\u008cvl\"\u000eY\u0097\u00d8[\u0097PL\u00b5\u00bb\u00f0\u00aaX@\u0084X\u008a\u00ec\u00f7D\u0002\u00c5\u0005>\u001e\u00f4\u00d8\u0094\u008f|:\u00f4\u0001\u0018\u00e7L9m\u00b6u\u00b2I\u008c\u00ef\u00f1u\u0084\u00af\u00b5\\^\u009eO|\u00a0y\u001bs\u0010\u00a1\u00fc\u0098 p\u00a9+\u00cev}\u008b\u00ea\u009a\u00ab\r!\u0018\u00d3'\u00a8\u0087\u00a5\u009e\u00c4\u00d9\u00a8^:w\u00ea\u00fb\u00d8\u00a5F^\u00c1\u009e{\u0097J\u0098\u0010\u00ad#Yn\u008c\u001e\u00efNP\u0018\NoServerSlot\u00cfXiO(\u00e7IB\u00f6\u0091\u00b31\u0099\u00ec9\u00fd\u0099\u0089\u0099 h\u00bd\u0012D\u00cc\u0013\u00d6h)\u00b1_\u0094\u000e\u00fc\u0081\u00d6\u0090\u00b0\u0004p!\t\u0007\u00cf\u0010 \u00ba\u001c\u00fb\u0093\u00bf%\u000e>\u00c5\r|\\\u00c6lH\u000fc\u0019f!N\"\u001e\u0088#\u000e@+\u00a9\u00df \u00fd\u0010\u0004\u00f7(\u00ab\u00cb]>\u00dd\u0086\u00acr\u00d8\u0006\u00b3\u0089\u0016 \u00bdd\u0004\u00aa\u001e-\u00ff9\u0094\u00b3\u001c\u009dd\n\u00a1Zo\u00c1\u0082\u00d5ND\u00ee.\u00a9\u00c2c\u00e1\u000f\u000f\u008aE\u0018\u0004e\u00d4\u00fc\u00d5\u008er\u00a8\u00ca\u00f8\u00e0f\u0012\u0081^\u00ed%JG\u00d1\u009e\u0082\u00e2\u008c\u0010\u0082\u0091,\u001e7\u00ce\u0099O\u00a16\u00a8\u009cv\u008f0U(\u009f1\u00c7\u00c3\u0017E\u00d2\u0096\u00f6\u00c8\u00fef,\u00d7\u00b9b\u0003\u00a0\u00c7\u0018\u00ae%y\u0007\u00ea\u00e0E\u0017b\u00b2\u00bf4\u00f7\u00f2\u00b2\u00e0\u00d8p{p\u0018\u00f2\u00d6P\\s\u00dc$\u0089\u00b3F\u0085S|g\u00cb!0\u00d3B,\u0019%\u009b\u00b0\u0018\u00fa\u00ec\u0002o\u00d4f\u00ebh\u0017\u0005L\u00fcq\u009b\u00ab\u00a1\u0005\f\u0083\u0085\u00be0v, \u00beV\u00b3\u00a7\u00c9 \f\u00fbd\u001f\u0088\u000f/\u0007UM\"lV\u00bd8\u00ac\u00ca\u00cf?J\u00dd\u0093\f\u00c7)}0\u001a\u00cb\u00c16B\u00c2n\n\u0010\u00921\u00af\u00ea\u00d9\u0005v\u00a1\u00c0\u0094\u0094\u0097\u00e0Y\u00aa\u00ad\u008e\u00dfH\u00b1\u00f3bq\u00ef1p\u0003\u00ff\u00cd\u008dC\fiM\u00e8\u0019Wk \u0018\u00f6\u00a5T\fW\u00d0\u0011\u00cf\u00bd\u00cfr\u00ac:\u00af\u00f1\u00faF\u00aa\u00c9>\u009f\u008c\u00a9\u0015 \u00e4\u00e1\u00e1,\u00a6 \u0082\u00a0\u00d1H\u00cb\u009a\\\u00f5\u00e5\u00fd\u0085X\u00f8\u0013\u008e\u0018\u0018d\u0082\u001b\u00e03\u00af\u00a2|\u0006\u0010\u00a9\u00a1\u0090\u00ae\u00a8e\u00f5\u00d1x#\u00c2\u00ad\u0018R8\u00ae\u0018\u009a\u00b6h\u00c1\u0017VB2\u0013P\u00e8B\u00ce\u00ed\u00c9B<MJ~\u00d2M\u0085\u00ad(8\u000f\u00d9\u00e6\u0089\u00cbLi\u00c2NS2=\u0015\u00f0\u00d9\u00d8\u00adi\u00e6\u0096n\u00d5\u00dfm6\u0084\u00f7uc(\u00d0Vh\u00bd\u001c\u00bc\u00deo\f\u0010$\u0013\u0082\u009a\u00a6\u009a\u0019\u008b\u0005\u00b3\u00e29\u00ff\u00a7\u0017\u00e18\u0004\u00d8\u008e~\u00efwg!\u00b6@\u009a\u009eQ\u0092\u00847\u00b5\u00fb_t\u00f5g\u0086Lv\u009bn\u00c5|\u00dbo\u00db\u0086\u00817\u0001\u00afoU\u00f3\"\u00dess\u0085Q\u00ce\u00f7\u00ccyE\u00a2\u0087\u00c8\u0001*\u0010\u000bt=\u00bf+\u0090\u0001N\u00a8\u00f2\u0089\u00fd\u00b2\u001f__ [\u00dd\u0013\u009b{\u00c8\u00c7\u00c9\u00f3R}\u00d3q>\u00e6\u0084\u00a2v\u00cb\u0091\u0006n$\u0082c\u001f\u00bf\u00bc\"f\u00146\u0018%\u000bj}\u0083v\u0088\u00fa\u0014F\u0080\u008f\u009c_a\u00b4 S\u00d9P\u00dcC\u008b\u0099 <z\u008c'\u00b6P\u0088D\u00f6\u008f\u00aa\u00b9\u0093=N\u0001\u001d\u0010ls\u00a5\u00ac& \u00f3Z\u00f0\u0087LZ\u00fb\u00d0\u0010`Pr\r\u00a6$|\u0089I\n\u00d6'\u00e3\u008f\u0001'\u0018Ls\u00c7\u00dd\u00f7\u009ds,>p*}\u0099\u00f5\u00a7D\u009aW\u009b\u00c9\u0002\u0089&\u001b \u00ca\u00c7\u0092\u00a0C\u0096\t\u00bd\u00a9\u008c\u00a2D\u00e2\u00c2\u0013\u001b\u0011\u001f7*Cmee\u00a3\u00f1W\u0087\u00cb\u0013~\u00ed\u0018*P\u00ff\t\u00e2\b\u00ac\u0097Ein,\u00fe\u00fa\u0006\u009b\u00dfoP\u00c1\u00cc/}\u00ad\u0080\t\u00afH8\u00b4\u008cv\u00b5\u00db\u008b4\"7\u008c\u00a2\u009a\u00ccY\n\u009d\u00a0t\u009f\u00ff\u00b4\u0004(\u00b1\u00a6\u0015\u00d3)\n\r\u0012\u0087M\u0010\u0089v\u00fd\u00e7\u00a8Ne\u009a\u007fe\u00d5\u00ceH\u0015\u00a2\u00e3\u00d47\u00e9\u00b5wR\u00fbUP\u00fe\u00a5\u0085\u00cd\u00f0#c\u00c2\b\u00162|H\u009cR\u00f5\u00bbP\u0003m\u0099\u00f3X\u00114\u00dbK-U\u0085O\n7*\u00a0\u00a7\u00d14\u0003\u00c5\u00b0\u0099\u001c\u00f9\u0093!\u00ea\u00d2\u00f2\u00a3\u00e9\u00e3\u009f\u0095d\b\u0093\u0015\u00abh\u00c4\u00cb\u00f4\u00d9\u0090 \\O\u00a5\u0087-\u00d7\u009f]<\u00c9\u0095U\u009f^\u00b6\u00dd\u00d5#\u00e7H\u0013\u00f8\u0095\u009e\u00dfL\u0019,r\u00e0\f$\u0018\u00d5b\u00a8\u00e5d\u00f8r\u00d0N\u0082y\u00ccN|\u00fd\u0014\u00df\b\u00b7\u00ab\u00d0\u00d2y\u00bb \u00c0\u001b\u0015\u00acI\u00050M:$\u00c2,ex_v)\u0088\u001fCS\t\u008e\u00ac\u00d0\u00ab6\u00ce\u001b\u0098\u0086A";
                        var17_14 = "=qH\u0083\u00a8\u00f4N\u0084\u0006\u00e9\u00ff\u001f\u00ad.N\u00c2\u00b95{\u000f`\u0010,\u00b4_\u008c\u00a5\u0087\u008cw\u0005~8\u00004\u00d0\u00e0d^\u00a9[\u000e\u00d5Z\u00a5\u00b8\u00936x~\u00ea\u00eaaS\u00da\u00c1\u00f4\u00a4/\u008e^\t\u00ce\u00ae\u00cc\u009f\u00bb\u00a2K`H\u0004R\u0089\u00e3O}M\u00e3L\u0083\u00dc,\u00f9a\u00820Z^\u0010\u0017\"\u00d5\u00c1\u00d5v\u00ac\u0017\u00c1\u00dep\u0004\u00d4\u00d5x9\u0018\u009f$\u00d9\u008d\u0012\u00e9\u00c8r\u001c\u0094E\u008ep\u0004\u00e7\u00e6S\u00fa\u00106\u00a2\u00bf\u00a1\u00070A$\u00e88\u00dc\u00afl\u008d\u0006\u008aH \u00eb1\u00d2\\\u001bn\u00fb1\u00a6B\u00f8\u00c4:tZV\u008c\u00ea1Y\u0080\u0010\u000e\u00f8?(\u00ec\u00fb8\u00cf\u00d7&\u00c9\u001a`\u0017(\u000f\u00f3\u00a4\u008cvl\"\u000eY\u0097\u00d8[\u0097PL\u00b5\u00bb\u00f0\u00aaX@\u0084X\u008a\u00ec\u00f7D\u0002\u00c5\u0005>\u001e\u00f4\u00d8\u0094\u008f|:\u00f4\u0001\u0018\u00e7L9m\u00b6u\u00b2I\u008c\u00ef\u00f1u\u0084\u00af\u00b5\\^\u009eO|\u00a0y\u001bs\u0010\u00a1\u00fc\u0098 p\u00a9+\u00cev}\u008b\u00ea\u009a\u00ab\r!\u0018\u00d3'\u00a8\u0087\u00a5\u009e\u00c4\u00d9\u00a8^:w\u00ea\u00fb\u00d8\u00a5F^\u00c1\u009e{\u0097J\u0098\u0010\u00ad#Yn\u008c\u001e\u00efNP\u0018\NoServerSlot\u00cfXiO(\u00e7IB\u00f6\u0091\u00b31\u0099\u00ec9\u00fd\u0099\u0089\u0099 h\u00bd\u0012D\u00cc\u0013\u00d6h)\u00b1_\u0094\u000e\u00fc\u0081\u00d6\u0090\u00b0\u0004p!\t\u0007\u00cf\u0010 \u00ba\u001c\u00fb\u0093\u00bf%\u000e>\u00c5\r|\\\u00c6lH\u000fc\u0019f!N\"\u001e\u0088#\u000e@+\u00a9\u00df \u00fd\u0010\u0004\u00f7(\u00ab\u00cb]>\u00dd\u0086\u00acr\u00d8\u0006\u00b3\u0089\u0016 \u00bdd\u0004\u00aa\u001e-\u00ff9\u0094\u00b3\u001c\u009dd\n\u00a1Zo\u00c1\u0082\u00d5ND\u00ee.\u00a9\u00c2c\u00e1\u000f\u000f\u008aE\u0018\u0004e\u00d4\u00fc\u00d5\u008er\u00a8\u00ca\u00f8\u00e0f\u0012\u0081^\u00ed%JG\u00d1\u009e\u0082\u00e2\u008c\u0010\u0082\u0091,\u001e7\u00ce\u0099O\u00a16\u00a8\u009cv\u008f0U(\u009f1\u00c7\u00c3\u0017E\u00d2\u0096\u00f6\u00c8\u00fef,\u00d7\u00b9b\u0003\u00a0\u00c7\u0018\u00ae%y\u0007\u00ea\u00e0E\u0017b\u00b2\u00bf4\u00f7\u00f2\u00b2\u00e0\u00d8p{p\u0018\u00f2\u00d6P\\s\u00dc$\u0089\u00b3F\u0085S|g\u00cb!0\u00d3B,\u0019%\u009b\u00b0\u0018\u00fa\u00ec\u0002o\u00d4f\u00ebh\u0017\u0005L\u00fcq\u009b\u00ab\u00a1\u0005\f\u0083\u0085\u00be0v, \u00beV\u00b3\u00a7\u00c9 \f\u00fbd\u001f\u0088\u000f/\u0007UM\"lV\u00bd8\u00ac\u00ca\u00cf?J\u00dd\u0093\f\u00c7)}0\u001a\u00cb\u00c16B\u00c2n\n\u0010\u00921\u00af\u00ea\u00d9\u0005v\u00a1\u00c0\u0094\u0094\u0097\u00e0Y\u00aa\u00ad\u008e\u00dfH\u00b1\u00f3bq\u00ef1p\u0003\u00ff\u00cd\u008dC\fiM\u00e8\u0019Wk \u0018\u00f6\u00a5T\fW\u00d0\u0011\u00cf\u00bd\u00cfr\u00ac:\u00af\u00f1\u00faF\u00aa\u00c9>\u009f\u008c\u00a9\u0015 \u00e4\u00e1\u00e1,\u00a6 \u0082\u00a0\u00d1H\u00cb\u009a\\\u00f5\u00e5\u00fd\u0085X\u00f8\u0013\u008e\u0018\u0018d\u0082\u001b\u00e03\u00af\u00a2|\u0006\u0010\u00a9\u00a1\u0090\u00ae\u00a8e\u00f5\u00d1x#\u00c2\u00ad\u0018R8\u00ae\u0018\u009a\u00b6h\u00c1\u0017VB2\u0013P\u00e8B\u00ce\u00ed\u00c9B<MJ~\u00d2M\u0085\u00ad(8\u000f\u00d9\u00e6\u0089\u00cbLi\u00c2NS2=\u0015\u00f0\u00d9\u00d8\u00adi\u00e6\u0096n\u00d5\u00dfm6\u0084\u00f7uc(\u00d0Vh\u00bd\u001c\u00bc\u00deo\f\u0010$\u0013\u0082\u009a\u00a6\u009a\u0019\u008b\u0005\u00b3\u00e29\u00ff\u00a7\u0017\u00e18\u0004\u00d8\u008e~\u00efwg!\u00b6@\u009a\u009eQ\u0092\u00847\u00b5\u00fb_t\u00f5g\u0086Lv\u009bn\u00c5|\u00dbo\u00db\u0086\u00817\u0001\u00afoU\u00f3\"\u00dess\u0085Q\u00ce\u00f7\u00ccyE\u00a2\u0087\u00c8\u0001*\u0010\u000bt=\u00bf+\u0090\u0001N\u00a8\u00f2\u0089\u00fd\u00b2\u001f__ [\u00dd\u0013\u009b{\u00c8\u00c7\u00c9\u00f3R}\u00d3q>\u00e6\u0084\u00a2v\u00cb\u0091\u0006n$\u0082c\u001f\u00bf\u00bc\"f\u00146\u0018%\u000bj}\u0083v\u0088\u00fa\u0014F\u0080\u008f\u009c_a\u00b4 S\u00d9P\u00dcC\u008b\u0099 <z\u008c'\u00b6P\u0088D\u00f6\u008f\u00aa\u00b9\u0093=N\u0001\u001d\u0010ls\u00a5\u00ac& \u00f3Z\u00f0\u0087LZ\u00fb\u00d0\u0010`Pr\r\u00a6$|\u0089I\n\u00d6'\u00e3\u008f\u0001'\u0018Ls\u00c7\u00dd\u00f7\u009ds,>p*}\u0099\u00f5\u00a7D\u009aW\u009b\u00c9\u0002\u0089&\u001b \u00ca\u00c7\u0092\u00a0C\u0096\t\u00bd\u00a9\u008c\u00a2D\u00e2\u00c2\u0013\u001b\u0011\u001f7*Cmee\u00a3\u00f1W\u0087\u00cb\u0013~\u00ed\u0018*P\u00ff\t\u00e2\b\u00ac\u0097Ein,\u00fe\u00fa\u0006\u009b\u00dfoP\u00c1\u00cc/}\u00ad\u0080\t\u00afH8\u00b4\u008cv\u00b5\u00db\u008b4\"7\u008c\u00a2\u009a\u00ccY\n\u009d\u00a0t\u009f\u00ff\u00b4\u0004(\u00b1\u00a6\u0015\u00d3)\n\r\u0012\u0087M\u0010\u0089v\u00fd\u00e7\u00a8Ne\u009a\u007fe\u00d5\u00ceH\u0015\u00a2\u00e3\u00d47\u00e9\u00b5wR\u00fbUP\u00fe\u00a5\u0085\u00cd\u00f0#c\u00c2\b\u00162|H\u009cR\u00f5\u00bbP\u0003m\u0099\u00f3X\u00114\u00dbK-U\u0085O\n7*\u00a0\u00a7\u00d14\u0003\u00c5\u00b0\u0099\u001c\u00f9\u0093!\u00ea\u00d2\u00f2\u00a3\u00e9\u00e3\u009f\u0095d\b\u0093\u0015\u00abh\u00c4\u00cb\u00f4\u00d9\u0090 \\O\u00a5\u0087-\u00d7\u009f]<\u00c9\u0095U\u009f^\u00b6\u00dd\u00d5#\u00e7H\u0013\u00f8\u0095\u009e\u00dfL\u0019,r\u00e0\f$\u0018\u00d5b\u00a8\u00e5d\u00f8r\u00d0N\u0082y\u00ccN|\u00fd\u0014\u00df\b\u00b7\u00ab\u00d0\u00d2y\u00bb \u00c0\u001b\u0015\u00acI\u00050M:$\u00c2,ex_v)\u0088\u001fCS\t\u008e\u00ac\u00d0\u00ab6\u00ce\u001b\u0098\u0086A".length();
                        var14_15 = 32;
                        var13_16 = -1;
lbl31:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_16;
                            EnumHolder137 = var15_13.substring(EnumHolder136, EnumHolder136 + var14_15);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl36:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = ChestStealer.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "'[\u00a7\u00de\nK\u001aN\u00b6N$\u00d8\u00eeZ\u00bf\u00c6\u00e7\u00c4<\u0011c\u00a4\u0005\u00b4 \u00b63\u00d5]\u00b0\u0081\u0006\u00c4\u00fa\u00fc$Rl\u008f\u008eFH\u00c1\u0017\u0011Z\u00b3G-\u00f7\u00d2[\u008fJ\u00e0]\u00a9";
                            var17_14 = "'[\u00a7\u00de\nK\u001aN\u00b6N$\u00d8\u00eeZ\u00bf\u00c6\u00e7\u00c4<\u0011c\u00a4\u0005\u00b4 \u00b63\u00d5]\u00b0\u0081\u0006\u00c4\u00fa\u00fc$Rl\u008f\u008eFH\u00c1\u0017\u0011Z\u00b3G-\u00f7\u00d2[\u008fJ\u00e0]\u00a9".length();
                            var14_15 = 24;
                            var13_16 = -1;
lbl45:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_16;
                                EnumHolder137 = var15_13.substring(RenderUtil08, RenderUtil08 + var14_15);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl50:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = ChestStealer.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl62:
                        // 1 sources

                        ** continue;
                    }
                }
                ChestStealer.i = var18_11;
                ChestStealer.k = new String[42];
                ChestStealer.r = new HashMap<K, V>(13);
                var0_18 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_19 = 1; var1_19 < 8; ++var1_19) {
                    v11 = v11;
                    v11[var1_19] = (byte)(var20 << var1_19 * 8 >>> 56);
                }
                var0_18.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_20 = new long[24];
                var3_21 = 0;
                var4_22 = "a\u00ce\u0017\u008b\u00ac\u008a\\RBsge\u00e3\u00ac7\u00e4z\u001ex\u00ba\u0006yu{\u00edmW\u00a8\u00bb\u0088\u00e1\u0096\"\u00c6\u0016KJ\r\u00fc\u00e72\u00d2-\u00108i\u00e5=\u00a0_]L\f\u001d\r\f\u00e1s\u0089\u0007\u00bc\u0013\u009c[\u0012c&\u00bb0\u0080?\u00d5i\u0017\u00e8\u000e\u00a8\u0017\u009d\u00ceimtv\u0096\u0012\u00ac\u009a{\u00b1\u00d3\u0092K\u00f8\u00a4\u00c3\u0010\u00a8\u00ae\u008a\u00b7\u0097\u00c7\u00a8\u00d8\u00b1H\u00b8\u00c8\\[\u0089O\u00d7\u00d5\u0099\u0088G\u00b7\u00df\u00f0\u00b4\u00ab\u00da\u00c2\u00b2\u00ef\u00c0o\f\fPD\u00a5!?\u00f4\u00ed\u00a9\u00df\u008d\u00d9\u00d3E\u00ccb\u008f\u008c\u0080\u00e6Y\u009c=\u00cc. 6\u00d1\u00f9\u000b\u00a8Fl\u000f\u00ce\u00cb\u001c\n\u00ccK\u0087l\u00a8+\u0085~";
                var5_23 = "a\u00ce\u0017\u008b\u00ac\u008a\\RBsge\u00e3\u00ac7\u00e4z\u001ex\u00ba\u0006yu{\u00edmW\u00a8\u00bb\u0088\u00e1\u0096\"\u00c6\u0016KJ\r\u00fc\u00e72\u00d2-\u00108i\u00e5=\u00a0_]L\f\u001d\r\f\u00e1s\u0089\u0007\u00bc\u0013\u009c[\u0012c&\u00bb0\u0080?\u00d5i\u0017\u00e8\u000e\u00a8\u0017\u009d\u00ceimtv\u0096\u0012\u00ac\u009a{\u00b1\u00d3\u0092K\u00f8\u00a4\u00c3\u0010\u00a8\u00ae\u008a\u00b7\u0097\u00c7\u00a8\u00d8\u00b1H\u00b8\u00c8\\[\u0089O\u00d7\u00d5\u0099\u0088G\u00b7\u00df\u00f0\u00b4\u00ab\u00da\u00c2\u00b2\u00ef\u00c0o\f\fPD\u00a5!?\u00f4\u00ed\u00a9\u00df\u008d\u00d9\u00d3E\u00ccb\u008f\u008c\u0080\u00e6Y\u009c=\u00cc. 6\u00d1\u00f9\u000b\u00a8Fl\u000f\u00ce\u00cb\u001c\n\u00ccK\u0087l\u00a8+\u0085~".length();
                var2_24 = 0;
                while (true) {
                    var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                    v12 = var6_20;
                    v13 = var3_21++;
                    v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl89:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    var4_22 = "\u00bfL\u0019\u00d8\u0087\u008f\u00ab<Y\u00c5\u0011u\u00f8{7|";
                    var5_23 = "\u00bfL\u0019\u00d8\u0087\u008f\u00ab<Y\u00c5\u0011u\u00f8{7|".length();
                    var2_24 = 0;
                    while (true) {
                        var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                        v12 = var6_20;
                        v13 = var3_21++;
                        v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl102:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    break block21;
                    break;
                }
            }
            var8_26 = v14;
            var10_27 = var0_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            v16 = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl115:
                // 1 sources

                ** continue;
            }
        }
        ChestStealer.o = var6_20;
        ChestStealer.q = new Integer[24];
        9031413144598819602L ^ var20;
        var35_28 = new KProperty[11];
        4181582847434128132L ^ var20;
        5732375967314306114L ^ var20;
        var35_28[0] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "action", "getAction()Lsu/catlean/EnumHolder79;", 0));
        3872358931474107285L ^ var20;
        498475754821753553L ^ var20;
        var35_28[1] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "sort", "getSort()Lsu/catlean/EnumHolder19;", 0));
        7781102870157477815L ^ var20;
        851176380503414870L ^ var20;
        var35_28[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "items", "getItems()Lsu/catlean/ItemsValue;", 0));
        6586604628557007952L ^ var20;
        4055634452830765034L ^ var20;
        var35_28[3] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "minDelayMs", "getMinDelayMs()I", 0));
        8409403323354863089L ^ var20;
        8035736051993382894L ^ var20;
        var35_28[4] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "maxDelayMs", "getMaxDelayMs()I", 0));
        2338898534384911409L ^ var20;
        4511560885550110868L ^ var20;
        var35_28[5] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "minDelayTicks", "getMinDelayTicks()I", 0));
        3281613253082357443L ^ var20;
        1146459865937080406L ^ var20;
        5064460433813531501L ^ var20;
        var35_28[6] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "maxDelayTicks", "getMaxDelayTicks()I", 0));
        3542389337127066779L ^ var20;
        8564047908434875664L ^ var20;
        8322441953115790586L ^ var20;
        var35_28[7] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "randomizeSlots", "getRandomizeSlots()Z", 0));
        7720981244850662786L ^ var20;
        7522373847801822727L ^ var20;
        5308328836785813800L ^ var20;
        var35_28[8] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "close", "getClose()Z", 0));
        2057925765724504196L ^ var20;
        7940154747504130897L ^ var20;
        6457927238416978311L ^ var20;
        var35_28[9] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "autoOpen", "getAutoOpen()Z", 0));
        8411850428772502280L ^ var20;
        3282846429129459521L ^ var20;
        7349324338618561460L ^ var20;
        var35_28[10] = Reflection.property1(new PropertyReference1Impl(ChestStealer.class, "rotate", "getRotate()Z", 0));
        ChestStealer.L = var35_28;
        ChestStealer.I = new ChestStealer(var26_3, (short)var27_4, var28_5);
        8759452335467945792L ^ var20;
        8697961559804062113L ^ var20;
        ChestStealer.g = SettingFactory.M((ModuleApi)ChestStealer.I, "action", EnumHolder79.FAST, null, null, 12, null, var29_6);
        8131110183370605166L ^ var20;
        7184751374239716924L ^ var20;
        ChestStealer.s = SettingFactory.M((ModuleApi)ChestStealer.I, "sort", EnumHolder19.NONE, null, null, 12, null, var29_6);
        597034412036326225L ^ var20;
        ChestStealer.c = SettingFactory.M((ModuleApi)ChestStealer.I, "items", new ItemsValue(var24_2, null, 1, null), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Ljava/lang/Boolean;)(), var31_7, 4, null);
        1368903983542732137L ^ var20;
        2119219809790538094L ^ var20;
        1980327094486330191L ^ var20;
        6604376615010149957L ^ var20;
        ChestStealer.n = SettingFactory.o(ChestStealer.I, "min-delay-ms", 80, new IntRange(0, 500), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 8, null);
        1239921848719272933L ^ var20;
        3908281384708174190L ^ var20;
        1076777434521874432L ^ var20;
        6604376615010149957L ^ var20;
        ChestStealer.m = SettingFactory.o(ChestStealer.I, "max-delay-ms", 80, new IntRange(0, 500), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 8, null);
        2584721888235041314L ^ var20;
        1967268477367629393L ^ var20;
        6604376615010149957L ^ var20;
        ChestStealer.Q = SettingFactory.o(ChestStealer.I, "min-delay-ticks", 0, new IntRange(0, 30), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, x(), ()Ljava/lang/Boolean;)(), 8, null);
        2347768118096358942L ^ var20;
        7739326039983740042L ^ var20;
        6604376615010149957L ^ var20;
        ChestStealer.B = SettingFactory.o(ChestStealer.I, "max-delay-ticks", 1, new IntRange(0, 30), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 8, null);
        700338765387841495L ^ var20;
        7184751374239716924L ^ var20;
        ChestStealer.T = SettingFactory.R(ChestStealer.I, "randomize-slots", false, null, null, 12, var33_8, null);
        9119718037902097881L ^ var20;
        7184751374239716924L ^ var20;
        ChestStealer.e = SettingFactory.R(ChestStealer.I, "close-if-empty", false, null, null, 12, var33_8, null);
        6704324415765765124L ^ var20;
        7184751374239716924L ^ var20;
        ChestStealer.N = SettingFactory.R(ChestStealer.I, "auto-open", false, null, null, 12, var33_8, null);
        2508669964766643901L ^ var20;
        ChestStealer.C = SettingFactory.R(ChestStealer.I, "rotate", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var33_8, null);
        ChestStealer.d = new ReflectionUtil84();
        ChestStealer.J = new ReflectionUtil84();
        ChestStealer.S = new ReflectionUtil84();
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1240;
        if (k[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])l.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ChestStealer", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = i[n11].getBytes("ISO-8859-1");
            ChestStealer.k[n11] = ChestStealer.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ChestStealer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ChestStealer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x328B;
        if (q[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = o[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])r.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ChestStealer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ChestStealer.q[n11] = n12;
        }
        return q[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ChestStealer.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ChestStealer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChestStealer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ChestStealer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

