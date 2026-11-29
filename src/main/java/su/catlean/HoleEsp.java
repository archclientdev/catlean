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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder102;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class HoleEsp
extends ModuleBase {
    @NotNull
    public static final HoleEsp m;
    static final KProperty[] e;
    @NotNull
    private static final LambdaFn41 Q;
    @NotNull
    private static final LambdaFn29 k;
    @NotNull
    private static final LambdaFn29 y;
    @NotNull
    private static final LambdaFn33 z;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final LambdaFn43 C;
    @NotNull
    private static final LambdaFn43 b;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final LambdaFn33 w;
    @NotNull
    private static final LambdaFn29 M;
    private static final long c;
    private static final String[] d;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map n;

    private HoleEsp(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x213E7175FD06L;
        long cfr_ignored_0 = 0x2BA8437ABBABDA75L ^ l10;
        super(l11, "hole-esp", CategoryRegistry.W(), null, 4, null);
    }

    private final EnumHolder102 x(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x77644612D706L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder102)((Object)Q.k((short)n10, this, e[0], (short)n11, n12));
    }

    public final int h(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x45B356383CE9L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n13, this, e[1], (short)n14, n15)).intValue();
    }

    public final int k(long l10) {
        int n10;
        long l11 = (l10 = c ^ l10) ^ 0x32F4F17BFDE8L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)1073258100613048892L, (long)l10);
        try {
            n10 = ((Number)y.k((short)n11, this, e[WatermarkWidget], (short)n12, n13)).intValue();
            if (ReflectionInterop.a("A", (long)1072692381632826248L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)1011080450836640239L, (long)l10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return n10;
    }

    private final float b(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x59D1440F7769L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)z.k((short)n11, this, e[3], (short)n12, n13)).floatValue();
    }

    private final boolean f(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x749ADCC756EDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, e[4], (short)n11, n12);
    }

    private final Color P(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ c;
        long l12 = l11 ^ 0x3C38E19047A7L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Color)C.k((short)n10, this, e[5], (short)n11, n12);
    }

    private final Color Y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5F909088CC1AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)b.k((short)n10, this, e[HoleEsp.c("k", (int)8810, (long)(0x1E7F6650EAE01BADL ^ l10))], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2799D09E7BB3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, e[HoleEsp.c("k", (int)20488, (long)(0x98EA8490A8BDE77L ^ l10))], (short)n11, n12);
    }

    private final float c(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x6EDCA2C39028L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, e[HoleEsp.c("k", (int)3106, (long)(0x6753583C586569C3L ^ l11))], (short)n11, n12)).floatValue();
    }

    private final float w(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x527E613710C4L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, e[HoleEsp.c("k", (int)10081, (long)(0x61B9C2B08972C27FL ^ l11))], (short)n11, n12)).floatValue();
    }

    private final int v(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4982AC273BE0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, e[HoleEsp.c("k", (int)2952, (long)(0x3F9097F6740145A0L ^ l10))], (short)n11, n12)).intValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void o(Render3DEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[TRYBLOCK]], but top level block is 5[SWITCH]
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
    private final void g(long var1Fixall, MatrixStack var3_2, int var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [28[DOLOOP]], but top level block is WatermarkWidget[TRYBLOCK]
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

    private final Color L(Box box, Color color, long l10, int n10) {
        float f10;
        long l11;
        block12: {
            float f11;
            float f12;
            block10: {
                float f13;
                float f14;
                block11: {
                    int n11;
                    CallSite callSite;
                    long l12;
                    block8: {
                        int n12;
                        int n13;
                        int n14;
                        block9: {
                            long l13 = l10 = c ^ l10;
                            long l14 = l13 ^ 0x3A14BC47D331L;
                            l12 = l13 ^ 0xC8C332F14BBL;
                            l11 = l13 ^ 0x17391AB8CFAEL;
                            long l15 = l13 ^ 0xB3D36B8B935L;
                            n14 = (int)(l15 >>> 32);
                            n13 = (int)(l15 << 32 >>> 48);
                            n12 = (int)(l15 << 48 >>> 48);
                            callSite = ReflectionInterop.a("A", (long)6767468589593377074L, (long)l10);
                            try {
                                try {
                                    n11 = this.f(l14);
                                    if (callSite == null) break block8;
                                    if (n11 != 0) break block9;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                return RenderUtil.E.e(l11, color, (float)n10 / 255.0f);
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        n11 = this.h(n14, n13, n12);
                    }
                    f14 = (float)n11 * 0.5f;
                    f13 = MovementEngine.v.w(box.getCenter().getX(), l12, box.getCenter().getZ());
                    try {
                        try {
                            f12 = f13;
                            f11 = f14;
                            if (callSite == null) break block10;
                            if (!(f12 <= f11)) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f10 = 1.0f;
                        break block12;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                f12 = 1.0f - (f13 - f14) / f14;
                f11 = 0.0f;
            }
            f10 = RangesKt.coerceIn(f12, f11, 1.0f);
        }
        float f15 = f10;
        return RenderUtil.E.e(l11, color, (float)((double)f15 * ((double)n10 / 255.0)));
    }

    static Color K(HoleEsp li2, Box box, Color color, long l10, int n10, int n11, Object object) {
        Color color2;
        CallSite callSite;
        long l11;
        block8: {
            int n12;
            block7: {
                l11 = (l10 = c ^ l10) ^ 0x739AF4B6DFE3L;
                callSite = ReflectionInterop.a("A", (long)-6254385603717870101L, (long)l10);
                try {
                    try {
                        n12 = n11 & 4;
                        if (callSite == null) break block7;
                        if (n12 == 0) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n12 = color.getAlpha();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = n12;
        }
        try {
            color2 = li2.L(box, color, l11, n10);
            if (l10 >= 0L && callSite == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-6210881052258899339L, (long)l10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return color2;
    }

    private static final boolean L() {
        long l10 = c ^ 0x718A314D10EDL;
        long l11 = l10 ^ 0x64E3CCE59983L;
        return m.I(l11);
    }

    private static final boolean V() {
        long l10 = c ^ 0x6BFADE550B01L;
        long l11 = l10 ^ 0x7E9323FD826FL;
        return m.I(l11);
    }

    private static final boolean U() {
        long l10 = c ^ 0x14AE815DA32BL;
        long l11 = l10 ^ 0x1C77CF52A45L;
        return m.I(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        HoleEsp.c = KeyCombiner.a(-1483549967539755632L, 7889920316042980351L, MethodHandles.lookup().lookupClass()).a(17775433976905L);
                        EnumHolder135 = var20 = HoleEsp.c ^ 48331591519113L;
                        var22Fixall = EnumHolder135 ^ 41000178093781L;
                        var24_2 = EnumHolder135 ^ 101244360388083L;
                        var26_3 = EnumHolder135 ^ 52776655210464L;
                        var28_4 = EnumHolder135 ^ 94768813489156L;
                        var30_5 = EnumHolder135 ^ 2418003574803L;
                        var32_6 = EnumHolder135 ^ 57722971716913L;
                        HoleEsp.g = new HashMap<K, V>(13);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            Internal36 = Internal36;
                            Internal36[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[42];
                        var16_10 = 0;
                        var15_11 = "\u009a\u00e1c~g\u00e9\u00d5\u0085\u00b5\u00e1\u00ee\u00ea\u00d4H$\u0098\u0010\u00bf\u00b8|\u0094\u0087\u009b\u00d4\u00ab\u00d7\u000fc\u00dcv\u00a6\u00ee\u00e2\u0010\u00b0\u00b7\f\u00d4\u00be4\u00f4\u00c8\u00b9\u0085\u00c5\u0086G}g\u0092(\u00f9:N\u00ddP\u00cf\nbd\u00b2\u00e7\u0093\rEi\u0087\u00c5\u00830\u000b\u00fcu#\u001b/\u00f2;\u00c4\u00c4\u0012S\u009f\u00a5\u0015\"\u0016\u0091h\u00f0\u00dc\u0010W\u00e4\u00d9\u0093\u007fA c\u00edK\u00ed\u00c1T\u00d4iJ\u0018\u00021A\u0091%`^b&\u0097\u00fd\u00ea\u008f/\u00c3?\u0005LY\u008b\u00f3\u0099\u008f\u00ed\u0018\u00a1\u009av\u00ef$\r\u00f0h\u00bb\u00df\u00c8\"NO\u00c6\u00a3Hi\u00c7\u00a6hZ\u0018i0\u00946\u00b9W\u0000\u0016\u0098\u00d5\u00b1Uu\u00f6m\u0084\u00e5:\u00b0\u0015F\u00a5\u0085\u00d1\u00dd\u00fdV\u00d9\u00cd`\u00e6\u00ac\u00f6\\\b\u00f7G\u00b17\u00e0\u00c3\u00aaP@\u00c1\u0016=\u000b\u0018\u00d0 \u00a5>\u00f3Jj@\u00b6\u001b\u00ff\u00f3\u00fc\u0019\u00e8J\u0094\u00c0\u00ef\u00cf\u001d)g\u00e1\u00c2\u0004P\u0089F\u009fF\u00e8Z\u00a5\u0018\u00fbI\u009fk\b\u001d\u0092\u00a2f\u001a\u00c37\u00afM\u009d+I\u0088-g?B}O D\u00b9+\u00d3`\u00be\u0011B_\u001e\f\u00df\u00a1\u00ed\u008c\u00c6=\u0095+\u00c1\u00bf\u0099\u0000t\u00bc\u0011\u00bf\u00ec\u0098\u00869\u00c1\u0010\u0097\u008d\u0083\u00c2\u00c1}\u00b4/=o\u007fF\u000e\u0011!p\u0018K)\u00f4xQ4\u00bfi\u00c4\u00b3\u008b\u00ac\u00f1Q\u00bfYyZ:\u0099\u0017\u0018\u00c6'(\u00f39\u00f8\u00815{yS\u00f3Y\u0093)\u00a0\u0081f\u00bb\u00db\u00eb\u001fZ6{P\u00b2\"4\u00eb\u00f9\u001e%\u001a\u00f1\u00abK\u0010\u00fb+/\u008f\u001d\u0010\u00d5-\u0005\u00b9$\u00beU\u00d5\u00e2\u0015\u0003E.I\u00d8W\u0018Fc\u0016J\u001d{\u000f\u0017\u00f9GjV\u001e>\u00de\u001c-\u00c2qo\u00fe\u0003\u00de\u00078I\u0097fU\u0097\u00dah\u00ffE\u0019\u00c2\u009f\u00f2\u00bc)\u00eb\r\u0000\u0094v\u00e2.6q\u009d\u0082\u0087\u00b3\u00cd\u00afAr|\u00c8\u001e\u0016\u00e8\u000f4\u00dd\u0094P\u0088$\u001b\u00ef2{\u001c\u0094E\u00c7\u00ed\u001bU\u00eb t\u00e0\u0010_\u008d\u0004\u0091\u00c9\u0004j\u00b0\u008f\u00efq\u00a3\u0011k\u00df1\u00a6\u00e5]8\u00ce\u0085#f\u00ed\u00b1\u00fd\u0001\u001e\u0018\b\"r\u001cl\u00dc/\u008b\u00e8j\u009f\u00d9\u00f8\u00a5\u001a\u0084\u009d\u00cc\u001f\u00ca\u00953\u00bdQ\u0010\u00db\u00cd\u00d16}\f\u00b6w\u00a3\u00a3\u0089\u00f3\u00c1\u00af\u0006\u00ea\u0018\u00e4\u00a6ZR%'\u00dcy!\u00a8d\u00a9$\rfR\u00c4PLR\u00a6g\u00a0\u00c0HQ8D\u00dc\u0000\u00ec\u00d0\u00aa\u009b;\u00c1|\u00f5\u00c9\u00c7\u00dde\u00c4\\\u0083\u00a8>K\u00ba\"w\u00f3\u00e9\r\u00b0P\u00f1\u0092\u00c9\u0099P\u008ak\u00ea\u008e\u00e3T\u008e\u001d\u00d8\u00c8\u00d7\u009c&\u000f\u0013\u001c\u00ef\u0014\u00c6\u0095\u00af\u00c5\u00e0\u00b7\u00fdCi3\u00beX\u00ec\u00c80W\"x\u001822\u00e9\u001a\u00aa\u0090n\u0099\u0096\u00ef\u009e\u0081z8\u00a7\u00855W?s!\u0088\u0083Z(4\u00c5N\u009f5\u00e1\u0013^\u00fa\u00c0W{\u00e4\u0092X\u00fe'\u00d2\u00a3;F\u00c4\u00e61TC\u00ecct\u00c8F@\"\u00b4R\u00ff\u001a\u00d1\u000bG(WatermarkWidget\u00f5=\u00b6\u00fe\"v\u00ae\u00ee28!\u00f7\u00a3\u0001\u00f6\u00eaT,\u0092\u0084\u00ca\u00e4\"\u008c\u00e5\u00f5\u00de\u00baY\u001f\u0005\u00b8l\u00ba;o\u00a4\u0095_ \\4?\u00ff>\u0019\u00d91\u00ebRX>]\u00cf\u0087m\u00f3@\u00e8/\u00c2yA\u00de8[\u009f\u00af\u001f.\u0007\u0017\u0018f\u00d0\b\u00abY\u0014>\u00f9YC\u00bf\u00e8\u00dbg\u00f4Wr\u00db\u00ec\u00c9\u0085\u00f3\u0005\u00b3\u0018\u00892)J\u00a1\u00a3oE;LY?\u00a18\u00d2\u001doz]\u00a7\u00e3\u001f\u008a\u00c2\u0010,'\u0088m\u0090\u00adq\u0083\u008c\u00f8G_\u0086(\u000bd\u0018\u0012\u009fbN78\u00fa\u00c8\n6b\r\u00ac\u00eb-\u0088\u00a0\u008d\u009c\u00f2s\u001bP1 F\u009b\u0099r,a\u00ddg\u00f1\u00181\u00ed\u0097\u008c\u008b\u00ad?\u00ac\u0091\u00fb@\u0012\u007f\u0097\u00e4M\u00b0\u000b\u0082\u00fc\u0099\u00fe G\u00e6\u00eb\u0081\u008a\u0005\u00aa\u008a\u00bf\u00a8\u00bc\u000e\u00b5k\u0089\rj\u00c7\u00ab.S\u00c8\u0099\u00de\u00e3\u0019a\u0091\u0013y\u00b03\u0018\u0088B.'\u00cc\u00ff[\u00cf\u00a1v\u00ba\u00a2;\u001c\u00ac\u0002z\u0088c\"\u00c5\u00c4\u00a6~ \u0015\u00b8\u00f8\u00d778&\u00fe9\u0082E_\u008b\u00d5M\u0017E\u007f@\u0003\u00d6\faM\u008ba\u0013\u00ee\u00dby\u00f9\u00f2\u0010\u00b1k\u0001\u00c3\u00a3\u00d0\u00eb3j\fd\u001f:\u00a8\u0092\u00fc\u0018\u0081\u00f4\u008d\u00eb\u00f0\u00f6\u00c8\u008f\u0087\r\u000b\u0097\u0001]u:%\u00e4\\m\u008f\u00a6\u00a1z\u0010\u009f\u00a4\u00f0\u00f0w\u00ac\u00c72FYuOZu}\u00b7\u0010\u0093\u001a\u0097\u00beY\u00c4\u00a0kd\u00ec)09>\u009e\u0084(\u0010\u00f2#qj<f\u0012X\u0000\u000bA\u00fds\u00cb\u00a8\u00e7\fV\u0084}&^\u0096p\u0084\u00ec\u00f6js\u00bf\u00e9Y\u00a1\b_\u0005\u00a7gd\u0018\u00e7\u00d8\u00a0\u001d\u007fNN\u000fA\u00fa\u00c99\u00b60`h8\u0017GI4\u00c0\u0003`";
                        var17_12 = "\u009a\u00e1c~g\u00e9\u00d5\u0085\u00b5\u00e1\u00ee\u00ea\u00d4H$\u0098\u0010\u00bf\u00b8|\u0094\u0087\u009b\u00d4\u00ab\u00d7\u000fc\u00dcv\u00a6\u00ee\u00e2\u0010\u00b0\u00b7\f\u00d4\u00be4\u00f4\u00c8\u00b9\u0085\u00c5\u0086G}g\u0092(\u00f9:N\u00ddP\u00cf\nbd\u00b2\u00e7\u0093\rEi\u0087\u00c5\u00830\u000b\u00fcu#\u001b/\u00f2;\u00c4\u00c4\u0012S\u009f\u00a5\u0015\"\u0016\u0091h\u00f0\u00dc\u0010W\u00e4\u00d9\u0093\u007fA c\u00edK\u00ed\u00c1T\u00d4iJ\u0018\u00021A\u0091%`^b&\u0097\u00fd\u00ea\u008f/\u00c3?\u0005LY\u008b\u00f3\u0099\u008f\u00ed\u0018\u00a1\u009av\u00ef$\r\u00f0h\u00bb\u00df\u00c8\"NO\u00c6\u00a3Hi\u00c7\u00a6hZ\u0018i0\u00946\u00b9W\u0000\u0016\u0098\u00d5\u00b1Uu\u00f6m\u0084\u00e5:\u00b0\u0015F\u00a5\u0085\u00d1\u00dd\u00fdV\u00d9\u00cd`\u00e6\u00ac\u00f6\\\b\u00f7G\u00b17\u00e0\u00c3\u00aaP@\u00c1\u0016=\u000b\u0018\u00d0 \u00a5>\u00f3Jj@\u00b6\u001b\u00ff\u00f3\u00fc\u0019\u00e8J\u0094\u00c0\u00ef\u00cf\u001d)g\u00e1\u00c2\u0004P\u0089F\u009fF\u00e8Z\u00a5\u0018\u00fbI\u009fk\b\u001d\u0092\u00a2f\u001a\u00c37\u00afM\u009d+I\u0088-g?B}O D\u00b9+\u00d3`\u00be\u0011B_\u001e\f\u00df\u00a1\u00ed\u008c\u00c6=\u0095+\u00c1\u00bf\u0099\u0000t\u00bc\u0011\u00bf\u00ec\u0098\u00869\u00c1\u0010\u0097\u008d\u0083\u00c2\u00c1}\u00b4/=o\u007fF\u000e\u0011!p\u0018K)\u00f4xQ4\u00bfi\u00c4\u00b3\u008b\u00ac\u00f1Q\u00bfYyZ:\u0099\u0017\u0018\u00c6'(\u00f39\u00f8\u00815{yS\u00f3Y\u0093)\u00a0\u0081f\u00bb\u00db\u00eb\u001fZ6{P\u00b2\"4\u00eb\u00f9\u001e%\u001a\u00f1\u00abK\u0010\u00fb+/\u008f\u001d\u0010\u00d5-\u0005\u00b9$\u00beU\u00d5\u00e2\u0015\u0003E.I\u00d8W\u0018Fc\u0016J\u001d{\u000f\u0017\u00f9GjV\u001e>\u00de\u001c-\u00c2qo\u00fe\u0003\u00de\u00078I\u0097fU\u0097\u00dah\u00ffE\u0019\u00c2\u009f\u00f2\u00bc)\u00eb\r\u0000\u0094v\u00e2.6q\u009d\u0082\u0087\u00b3\u00cd\u00afAr|\u00c8\u001e\u0016\u00e8\u000f4\u00dd\u0094P\u0088$\u001b\u00ef2{\u001c\u0094E\u00c7\u00ed\u001bU\u00eb t\u00e0\u0010_\u008d\u0004\u0091\u00c9\u0004j\u00b0\u008f\u00efq\u00a3\u0011k\u00df1\u00a6\u00e5]8\u00ce\u0085#f\u00ed\u00b1\u00fd\u0001\u001e\u0018\b\"r\u001cl\u00dc/\u008b\u00e8j\u009f\u00d9\u00f8\u00a5\u001a\u0084\u009d\u00cc\u001f\u00ca\u00953\u00bdQ\u0010\u00db\u00cd\u00d16}\f\u00b6w\u00a3\u00a3\u0089\u00f3\u00c1\u00af\u0006\u00ea\u0018\u00e4\u00a6ZR%'\u00dcy!\u00a8d\u00a9$\rfR\u00c4PLR\u00a6g\u00a0\u00c0HQ8D\u00dc\u0000\u00ec\u00d0\u00aa\u009b;\u00c1|\u00f5\u00c9\u00c7\u00dde\u00c4\\\u0083\u00a8>K\u00ba\"w\u00f3\u00e9\r\u00b0P\u00f1\u0092\u00c9\u0099P\u008ak\u00ea\u008e\u00e3T\u008e\u001d\u00d8\u00c8\u00d7\u009c&\u000f\u0013\u001c\u00ef\u0014\u00c6\u0095\u00af\u00c5\u00e0\u00b7\u00fdCi3\u00beX\u00ec\u00c80W\"x\u001822\u00e9\u001a\u00aa\u0090n\u0099\u0096\u00ef\u009e\u0081z8\u00a7\u00855W?s!\u0088\u0083Z(4\u00c5N\u009f5\u00e1\u0013^\u00fa\u00c0W{\u00e4\u0092X\u00fe'\u00d2\u00a3;F\u00c4\u00e61TC\u00ecct\u00c8F@\"\u00b4R\u00ff\u001a\u00d1\u000bG(WatermarkWidget\u00f5=\u00b6\u00fe\"v\u00ae\u00ee28!\u00f7\u00a3\u0001\u00f6\u00eaT,\u0092\u0084\u00ca\u00e4\"\u008c\u00e5\u00f5\u00de\u00baY\u001f\u0005\u00b8l\u00ba;o\u00a4\u0095_ \\4?\u00ff>\u0019\u00d91\u00ebRX>]\u00cf\u0087m\u00f3@\u00e8/\u00c2yA\u00de8[\u009f\u00af\u001f.\u0007\u0017\u0018f\u00d0\b\u00abY\u0014>\u00f9YC\u00bf\u00e8\u00dbg\u00f4Wr\u00db\u00ec\u00c9\u0085\u00f3\u0005\u00b3\u0018\u00892)J\u00a1\u00a3oE;LY?\u00a18\u00d2\u001doz]\u00a7\u00e3\u001f\u008a\u00c2\u0010,'\u0088m\u0090\u00adq\u0083\u008c\u00f8G_\u0086(\u000bd\u0018\u0012\u009fbN78\u00fa\u00c8\n6b\r\u00ac\u00eb-\u0088\u00a0\u008d\u009c\u00f2s\u001bP1 F\u009b\u0099r,a\u00ddg\u00f1\u00181\u00ed\u0097\u008c\u008b\u00ad?\u00ac\u0091\u00fb@\u0012\u007f\u0097\u00e4M\u00b0\u000b\u0082\u00fc\u0099\u00fe G\u00e6\u00eb\u0081\u008a\u0005\u00aa\u008a\u00bf\u00a8\u00bc\u000e\u00b5k\u0089\rj\u00c7\u00ab.S\u00c8\u0099\u00de\u00e3\u0019a\u0091\u0013y\u00b03\u0018\u0088B.'\u00cc\u00ff[\u00cf\u00a1v\u00ba\u00a2;\u001c\u00ac\u0002z\u0088c\"\u00c5\u00c4\u00a6~ \u0015\u00b8\u00f8\u00d778&\u00fe9\u0082E_\u008b\u00d5M\u0017E\u007f@\u0003\u00d6\faM\u008ba\u0013\u00ee\u00dby\u00f9\u00f2\u0010\u00b1k\u0001\u00c3\u00a3\u00d0\u00eb3j\fd\u001f:\u00a8\u0092\u00fc\u0018\u0081\u00f4\u008d\u00eb\u00f0\u00f6\u00c8\u008f\u0087\r\u000b\u0097\u0001]u:%\u00e4\\m\u008f\u00a6\u00a1z\u0010\u009f\u00a4\u00f0\u00f0w\u00ac\u00c72FYuOZu}\u00b7\u0010\u0093\u001a\u0097\u00beY\u00c4\u00a0kd\u00ec)09>\u009e\u0084(\u0010\u00f2#qj<f\u0012X\u0000\u000bA\u00fds\u00cb\u00a8\u00e7\fV\u0084}&^\u0096p\u0084\u00ec\u00f6js\u00bf\u00e9Y\u00a1\b_\u0005\u00a7gd\u0018\u00e7\u00d8\u00a0\u001d\u007fNN\u000fA\u00fa\u00c99\u00b60`h8\u0017GI4\u00c0\u0003`".length();
                        var14_13 = 16;
                        var13_14 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_14;
                            EnumHolder136 = var15_11.substring(ReflectionUtil156, ReflectionUtil156 + var14_13);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = HoleEsp.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u00db\u009b\u008eQ2\u00d4\u009d?\u00fd}\u00c0U:\r\u0098D\u00bc7\u00bd\u001d\u00e3\u00dfd\u00f1\u00d6\u008c\u001an/\u0000D\u00ff*\t\u008c+?\u0098f\u00d9+g<\u0094\u0002\u009b\u00ac>\u009e\u00e1\u0001\u00feSDXKR\u00f9P}d\\+j\b\u00a1yl9\u00ed\u00edm(\u00d7F;u\u001ee\u0001N\u00eev\u0093=c\u0087A]\u009d\u00f6?j\u00ce\u00c0\u0094\u00de+\u00c8\u0014\u0018Q\u008d\u00a93\u0084\"\u00be\u000f\u008f\u00ae\u008a~";
                            var17_12 = "\u00db\u009b\u008eQ2\u00d4\u009d?\u00fd}\u00c0U:\r\u0098D\u00bc7\u00bd\u001d\u00e3\u00dfd\u00f1\u00d6\u008c\u001an/\u0000D\u00ff*\t\u008c+?\u0098f\u00d9+g<\u0094\u0002\u009b\u00ac>\u009e\u00e1\u0001\u00feSDXKR\u00f9P}d\\+j\b\u00a1yl9\u00ed\u00edm(\u00d7F;u\u001ee\u0001N\u00eev\u0093=c\u0087A]\u009d\u00f6?j\u00ce\u00c0\u0094\u00de+\u00c8\u0014\u0018Q\u008d\u00a93\u0084\"\u00be\u000f\u008f\u00ae\u008a~".length();
                            var14_13 = 72;
                            var13_14 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_14;
                                EnumHolder136 = var15_11.substring(ReflectionUtil157, ReflectionUtil157 + var14_13);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = HoleEsp.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                HoleEsp.d = var18_9;
                HoleEsp.f = new String[42];
                HoleEsp.n = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v10 = v10;
                    v10[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[24];
                var3_19 = 0;
                var4_20 = "\u00ae\u0006a\u00b5\u00fb\u00ab\u00d8Z+vc\u009e\u00c7+aI\\WatermarkWidget\u00d6\u001b\u00ed!\u00ccj!\u00f1\u0085e\u0013\u0017\u009f\u0012I)\u00e7G\u009a\u0087Q\u0098P'y\u00e6IO6\u0014\u00eb\u00c2\u009fW\u0010[\u008c<\u00d2\u0091!\u00ae\u001c\"\u0006\u00af\u00b07-\u00ae}wc\u0001\u00f7\u00d7KM\u00fe\u00ee\u00f1\u00d6\u0017\u0095a\u0092N%~\u000b\u00e8\u000e5\u00b1\u00eb8{%8\u00ae\u0096\u00e2\u0080\u00dcF\u0089\u00c8f@]\u0096I\u00a7\u00d4$\u00ba\u00f3\u0083\u00c6\u0000\u0002b\u000bM\u001c\u00bb\u00af\u00fa\u0007\u00c0\u0091\u001eQr#BS/\u00bd\"\u00b5a\u00deW\u00c0\u0017>\u00deX\u0019\u001b\u00f2\u00ef}\u00e0\u00ae\u00ab{\u00cbQ\u00c8j>WatermarkWidget\u00dcet\u00d3\\%v\u007f\u00cf'\u00a9\u00c4\u00fb?";
                var5_21 = "\u00ae\u0006a\u00b5\u00fb\u00ab\u00d8Z+vc\u009e\u00c7+aI\\WatermarkWidget\u00d6\u001b\u00ed!\u00ccj!\u00f1\u0085e\u0013\u0017\u009f\u0012I)\u00e7G\u009a\u0087Q\u0098P'y\u00e6IO6\u0014\u00eb\u00c2\u009fW\u0010[\u008c<\u00d2\u0091!\u00ae\u001c\"\u0006\u00af\u00b07-\u00ae}wc\u0001\u00f7\u00d7KM\u00fe\u00ee\u00f1\u00d6\u0017\u0095a\u0092N%~\u000b\u00e8\u000e5\u00b1\u00eb8{%8\u00ae\u0096\u00e2\u0080\u00dcF\u0089\u00c8f@]\u0096I\u00a7\u00d4$\u00ba\u00f3\u0083\u00c6\u0000\u0002b\u000bM\u001c\u00bb\u00af\u00fa\u0007\u00c0\u0091\u001eQr#BS/\u00bd\"\u00b5a\u00deW\u00c0\u0017>\u00deX\u0019\u001b\u00f2\u00ef}\u00e0\u00ae\u00ab{\u00cbQ\u00c8j>WatermarkWidget\u00dcet\u00d3\\%v\u007f\u00cf'\u00a9\u00c4\u00fb?".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v11 = var6_18;
                    v12 = var3_19++;
                    v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "\u007f#\u0001\u00cc>+\u00e5\u00a66\u00ea\u0015\u00eb\u009e\u00da\u00c4*";
                    var5_21 = "\u007f#\u0001\u00cc>+\u00e5\u00a66\u00ea\u0015\u00eb\u009e\u00da\u00c4*".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v11 = var6_18;
                        v12 = var3_19++;
                        v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v13;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v15 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        HoleEsp.i = var6_18;
        HoleEsp.l = new Integer[24];
        2903654201098244228L ^ var20;
        var34_26 = new KProperty[11];
        5635861612587222700L ^ var20;
        5631369124578399073L ^ var20;
        var34_26[0] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "mode", "getMode()Lsu/catlean/EnumHolder102;", 0));
        2376324079694194592L ^ var20;
        1031951265042483434L ^ var20;
        var34_26[1] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "rangeXZ", "getRangeXZ()I", 0));
        5205615030060956816L ^ var20;
        2006858111086141531L ^ var20;
        var34_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "rangeY", "getRangeY()I", 0));
        1606781142609648009L ^ var20;
        6676785263168758515L ^ var20;
        var34_26[3] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "height", "getHeight()F", 0));
        7437780044540028984L ^ var20;
        7709885542444220676L ^ var20;
        var34_26[4] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "rangeFade", "getRangeFade()Z", 0));
        8650179793401601450L ^ var20;
        2796074244209073913L ^ var20;
        var34_26[5] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "bedrockColor", "getBedrockColor()Ljava/awt/Color;", 0));
        2197553080025155033L ^ var20;
        7048251922619125718L ^ var20;
        4139570939034938247L ^ var20;
        var34_26[6] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "indestrictibleColor", "getIndestrictibleColor()Ljava/awt/Color;", 0));
        1755010091171463751L ^ var20;
        4756424078517291655L ^ var20;
        3444694575420905112L ^ var20;
        var34_26[7] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "bloomAnimation", "getBloomAnimation()Z", 0));
        8616224357340581670L ^ var20;
        4199843074211062431L ^ var20;
        5661386625271599684L ^ var20;
        var34_26[8] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "bloomSkew", "getBloomSkew()F", 0));
        1716674750788327006L ^ var20;
        3003183560725090508L ^ var20;
        3525654333451636382L ^ var20;
        var34_26[9] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "distribution", "getDistribution()F", 0));
        7069953452257457545L ^ var20;
        3046834956317330200L ^ var20;
        390300180030677602L ^ var20;
        var34_26[10] = Reflection.property1(new PropertyReference1Impl(HoleEsp.class, "amount", "getAmount()I", 0));
        HoleEsp.e = var34_26;
        HoleEsp.m = new HoleEsp(var24_2);
        2849285570925940715L ^ var20;
        2624133841395808444L ^ var20;
        HoleEsp.Q = SettingFactory.M((ModuleApi)HoleEsp.m, "mode", EnumHolder102.CubeOutline, null, null, 12, null, var26_3);
        1034137628430092318L ^ var20;
        7069953452257457545L ^ var20;
        3527435848803293519L ^ var20;
        7346286740182272289L ^ var20;
        HoleEsp.k = SettingFactory.o(HoleEsp.m, "range--x-y", 10, new IntRange(1, 32), var22Fixall, null, null, 24, null);
        4389753126035842084L ^ var20;
        8020344218190310887L ^ var20;
        2278497053415317472L ^ var20;
        HoleEsp.y = SettingFactory.o(HoleEsp.m, "range--y", 5, new IntRange(1, 32), var22Fixall, null, null, 24, null);
        6201746223933295198L ^ var20;
        2278497053415317472L ^ var20;
        HoleEsp.z = SettingFactory.g(HoleEsp.m, "height", 1.0f, RangesKt.rangeTo(0.01f, 5.0f), null, null, 24, var28_4, null);
        8911927388871925639L ^ var20;
        608960054637382655L ^ var20;
        HoleEsp.t = SettingFactory.R(HoleEsp.m, "range-fade", true, null, null, 12, var30_5, null);
        2252120216032082063L ^ var20;
        3664131893832488477L ^ var20;
        608960054637382655L ^ var20;
        HoleEsp.C = SettingFactory.F(HoleEsp.m, "safe", new Color(65361), null, null, 12, var32_6, null);
        3555675306959393077L ^ var20;
        1937874613455730042L ^ var20;
        608960054637382655L ^ var20;
        HoleEsp.b = SettingFactory.F(HoleEsp.m, "unsafe", new Color(65361), null, null, 12, var32_6, null);
        8015776947045099725L ^ var20;
        608960054637382655L ^ var20;
        HoleEsp.W = SettingFactory.R(HoleEsp.m, "bloom-animation", true, null, null, 12, var30_5, null);
        7953576997065704421L ^ var20;
        8616224357340581670L ^ var20;
        HoleEsp.J = SettingFactory.g(HoleEsp.m, "skew", 0.8f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        155246552002664071L ^ var20;
        8616224357340581670L ^ var20;
        HoleEsp.w = SettingFactory.g(HoleEsp.m, "distribution", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        2656531183936492614L ^ var20;
        7069953452257457545L ^ var20;
        8616224357340581670L ^ var20;
        HoleEsp.M = SettingFactory.o(HoleEsp.m, "amount", WatermarkWidget, new IntRange(1, 10), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 8, null);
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3AF4;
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
                throw new RuntimeException("su/catlean/HoleEsp", exception);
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
            HoleEsp.f[n11] = HoleEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HoleEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HoleEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x707;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HoleEsp", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HoleEsp.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HoleEsp.b(n10, l10);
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
            throw new RuntimeException("su/catlean/HoleEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HoleEsp.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

