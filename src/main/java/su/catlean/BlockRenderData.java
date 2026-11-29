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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder104;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder143;

public final class BlockRenderData {
    @NotNull
    private final BlockPos B;
    @NotNull
    private final Color D;
    @NotNull
    private final Color L;
    @NotNull
    private final EnumHolder104 y;
    @NotNull
    private final EnumHolder143 x;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;

    public BlockRenderData(@NotNull BlockPos pos, @NotNull Color lineColor, @NotNull Color fillColor, @NotNull EnumHolder104 animationMode, @NotNull EnumHolder143 renderMode, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)BlockRenderData.a("v", (int)8686, (long)(0x86FBCE2C8DBED0CL ^ a10))));
        Intrinsics.checkNotNullParameter(lineColor, (String)((Object)BlockRenderData.a("v", (int)25205, (long)(0x77FA095D05E72E91L ^ a10))));
        Intrinsics.checkNotNullParameter(fillColor, (String)((Object)BlockRenderData.a("v", (int)9261, (long)(0x294E79BD84AD68CDL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)animationMode, (String)((Object)BlockRenderData.a("v", (int)2598, (long)(0x54B33456969346CEL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)renderMode, (String)((Object)BlockRenderData.a("v", (int)20640, (long)(0x7DDF7D10BD6E9C4EL ^ a10))));
        this.B = pos;
        this.D = lineColor;
        this.L = fillColor;
        this.y = animationMode;
        this.x = renderMode;
    }

    @NotNull
    public final BlockPos p() {
        return this.B;
    }

    @NotNull
    public final Color i() {
        return this.D;
    }

    @NotNull
    public final Color a() {
        return this.L;
    }

    @NotNull
    public final EnumHolder104 X() {
        return this.y;
    }

    @NotNull
    public final EnumHolder143 h() {
        return this.x;
    }

    /*
     * Exception decompiling
     */
    public final void I(long time, @NotNull MatrixStack stack, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 10[SWITCH]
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
    private final void O(float var1Fixall, Box var2_2, char var3_3, EnumHolder143 var4_4, Color var5_5, Color var6_6, long var7_7) {
        block26: {
            block27: {
                block25: {
                    block23: {
                        block24: {
                            block22: {
                                EnumHolder135 = var9_8 = ((long)var3_3 << 48 | var7_7 << 16 >>> 16) ^ BlockRenderData.a;
                                var11_9 = EnumHolder135 ^ 9236213679240L;
                                var13_10 = EnumHolder135 ^ 84567282324419L;
                                var15_11 = EnumHolder135 ^ 49270657245964L;
                                var17_12 = EnumHolder135 ^ 40865154978084L;
                                var19_13 = EnumHolder135 ^ 9050640712393L;
                                var21_14 = ReflectionInterop.a("A", (long)-2987765857320835178L, (long)var9_8);
                                try {
                                    try {
                                        Proxy = var4_4;
                                        ShaderManager = EnumHolder143.BOTH;
                                        if (var21_14 != null) break block22;
                                        if (Proxy != ShaderManager) {
                                        }
                                        ** GOTO lbl41
                                    }
                                    catch (NoWhenBranchMatchedException Internal36) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Proxy = var4_4;
                                    ShaderManager = EnumHolder143.LINE;
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder136 = var21_14;
                                    if (var3_3 >= '\u0000') {
                                        if (EnumHolder136 != null) break block23;
                                        if (Proxy != ShaderManager) break block24;
                                    }
                                    ** GOTO lbl55
                                }
                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                    throw new NoWhenBranchMatchedException();
                                }
lbl41:
                                // WatermarkWidget sources

                                ProjectionUtil.B(ProjectionUtil.A, var2_2, RenderUtil.E.e(var11_9, var5_5, RenderUtil.E.D(var17_12, var5_5) * var1Fixall), null, 4, null, var15_11);
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        Proxy = var4_4;
                        ShaderManager = EnumHolder143.BOTH;
                    }
                    try {
                        try {
                            EnumHolder136 = var21_14;
lbl55:
                            // WatermarkWidget sources

                            if (var3_3 < '\u0000') ** GOTO lbl76
                            if (EnumHolder136 != null) break block25;
                            if (Proxy != ShaderManager) {
                            }
                            ** GOTO lbl83
                        }
                        catch (NoWhenBranchMatchedException RenderUtil08) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Proxy = var4_4;
                        ShaderManager = EnumHolder143.FILL;
                    }
                    catch (NoWhenBranchMatchedException ItemUtil10) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (var7_7 <= 0L) break block26;
                        EnumHolder136 = var21_14;
lbl76:
                        // WatermarkWidget sources

                        if (EnumHolder136 != null) break block26;
                        if (Proxy != ShaderManager) break block27;
                    }
                    catch (NoWhenBranchMatchedException v10) {
                        throw new NoWhenBranchMatchedException();
                    }
lbl83:
                    // WatermarkWidget sources

                    ProjectionUtil.Y(ProjectionUtil.A, var2_2, RenderUtil.E.e(var11_9, var6_6, RenderUtil.E.D(var17_12, var6_6) * var1Fixall), null, 4, null, var13_10);
                }
                catch (NoWhenBranchMatchedException v11) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Proxy = var4_4;
            ShaderManager = EnumHolder143.SHADER;
        }
        try {
            if (Proxy == ShaderManager) {
                ProjectionUtil.A.N(var2_2, RenderUtil.E.e(var11_9, var6_6, RenderUtil.E.D(var17_12, var6_6) * var1Fixall), RenderUtil.E.e(var11_9, var5_5, RenderUtil.E.D(var17_12, var5_5) * var1Fixall), var19_13);
            }
        }
        catch (NoWhenBranchMatchedException v12) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final BlockPos J() {
        return this.B;
    }

    @NotNull
    public final Color T() {
        return this.D;
    }

    @NotNull
    public final Color V() {
        return this.L;
    }

    @NotNull
    public final EnumHolder104 K() {
        return this.y;
    }

    @NotNull
    public final EnumHolder143 r() {
        return this.x;
    }

    @NotNull
    public final BlockRenderData N(@NotNull BlockPos pos, char a10, short a11, int a12, @NotNull Color lineColor, @NotNull Color fillColor, @NotNull EnumHolder104 animationMode, @NotNull EnumHolder143 renderMode) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x1DE7A18E94FEL;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)BlockRenderData.a("v", (int)20405, (long)(0x48DDDE217062212FL ^ l10))));
        Intrinsics.checkNotNullParameter(lineColor, (String)((Object)BlockRenderData.a("v", (int)9091, (long)(0x1F527345B506CD13L ^ l10))));
        Intrinsics.checkNotNullParameter(fillColor, (String)((Object)BlockRenderData.a("v", (int)31876, (long)(0x78FE4AC945B19211L ^ l10))));
        Intrinsics.checkNotNullParameter((Object)animationMode, (String)((Object)BlockRenderData.a("v", (int)8539, (long)(0x2A90D68FAA8CCFC5L ^ l10))));
        Intrinsics.checkNotNullParameter((Object)renderMode, (String)((Object)BlockRenderData.a("v", (int)25395, (long)(0x53B6618AA9490DAAL ^ l10))));
        return new BlockRenderData(pos, lineColor, fillColor, animationMode, renderMode, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static BlockRenderData X(BlockRenderData var0, BlockPos var1Fixall, Color var2_2, Color var3_3, EnumHolder104 var4_4, EnumHolder143 var5_5, long var6_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = (var6_6 = BlockRenderData.a ^ var6_6) ^ 101312291447313L;
                                        var10_9 = (int)(EnumHolder135 >>> 48);
                                        var11_10 = (int)(EnumHolder135 << 16 >>> 48);
                                        var12_11 = (int)(EnumHolder135 << 32 >>> 32);
                                        var13_12 = ReflectionInterop.a("A", (long)-6835318246917173189L, (long)var6_6);
                                        try {
                                            Proxy = var8_7 & 1;
                                            if (var13_12 != null) break block11;
                                            if (Proxy == 0) break block12;
                                        }
                                        catch (NoWhenBranchMatchedException ShaderManager) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        var1Fixall = var0.B;
                                    }
                                    Proxy = var8_7 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_12;
                                    if (var6_6 >= 0L) {
                                        if (Internal36 != null) break block13;
                                        if (Proxy == 0) break block14;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                var2_2 = var0.D;
                            }
                            Proxy = var8_7 & 4;
                        }
                        try {
                            Internal36 = var13_12;
lbl38:
                            // WatermarkWidget sources

                            if (var6_6 >= 0L) {
                                if (Internal36 != null) break block15;
                                if (Proxy == 0) break block16;
                            }
                            ** GOTO lbl53
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        var3_3 = var0.L;
                    }
                    Proxy = var8_7 & BlockRenderData.b("g", (int)1517, (long)(4352296275953956406L ^ var6_6));
                }
                try {
                    Internal36 = var13_12;
lbl53:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block17;
                    if (Proxy == 0) break block18;
                }
                catch (NoWhenBranchMatchedException EnumHolder137) {
                    throw new NoWhenBranchMatchedException();
                }
                var4_4 = var0.y;
            }
            Proxy = var8_7 & BlockRenderData.b("g", (int)18364, (long)(8568030140897293414L ^ var6_6));
        }
        if (Proxy != 0) {
            var5_5 = var0.x;
        }
        return var0.N(var1Fixall, (char)var10_9, (short)var11_10, var12_11, var2_2, var3_3, var4_4, var5_5);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2512B7B00566L;
        EnumHolder143 vr2 = this.x;
        EnumHolder104 py2 = this.y;
        Color color = this.L;
        Color color2 = this.D;
        BlockPos blockPos = this.B;
        long cfr_ignored_0 = 0x6A525C870222F079L ^ l10;
        long cfr_ignoredFixall = 0x7F096743582C9620L ^ l10;
        long cfr_ignored_2 = 0x68F6A78BC2A54F75L ^ l10;
        long cfr_ignored_3 = 0x41C7E0303477D797L ^ l10;
        long cfr_ignored_4 = 0x50BF614BD251D5EEL ^ l10;
        return "BlockRenderData(pos=" + blockPos + ", lineColor=" + color2 + ", fillColor=" + color + ", animationMode=" + py2 + ", renderMode=" + vr2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x26E0AF1938D3L;
        int n10 = this.B.hashCode();
        long cfr_ignored_0 = 0x1D33176C1A4908A0L ^ l10;
        n10 = n10 * 31 + this.D.hashCode();
        long cfr_ignoredFixall = 0x63580566650CFC54L ^ l10;
        n10 = n10 * 31 + this.L.hashCode();
        long cfr_ignored_2 = 0x63580566650CFC54L ^ l10;
        n10 = n10 * 31 + this.y.hashCode();
        long cfr_ignored_3 = 0x63580566650CFC54L ^ l10;
        n10 = n10 * 31 + this.x.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        BlockRenderData hm2;
        BlockRenderData hm3;
        block37: {
            block38: {
                CallSite callSite;
                block36: {
                    boolean bl2;
                    block34: {
                        block35: {
                            block32: {
                                block33: {
                                    Object object;
                                    block30: {
                                        block31: {
                                            block28: {
                                                block29: {
                                                    long l10 = a ^ 0x3870A3F6D381L;
                                                    callSite = ReflectionInterop.a("A", (long)-1975948618289195637L, (long)l10);
                                                    try {
                                                        try {
                                                            object = this;
                                                            if (callSite != null) break block28;
                                                            if (object != other) break block29;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        return true;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                object = other;
                                            }
                                            try {
                                                try {
                                                    if (callSite != null) break block30;
                                                    if (object instanceof BlockRenderData) break block31;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                return false;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        object = other;
                                    }
                                    hm3 = (BlockRenderData)object;
                                    try {
                                        try {
                                            bl2 = Intrinsics.areEqual(this.B, hm3.B);
                                            if (callSite != null) break block32;
                                            if (bl2) break block33;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        return false;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                bl2 = Intrinsics.areEqual(this.D, hm3.D);
                            }
                            try {
                                try {
                                    if (callSite != null) break block34;
                                    if (bl2) break block35;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                return false;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            hm2 = this;
                            if (callSite != null) break block36;
                            bl2 = Intrinsics.areEqual(hm2.L, hm3.L);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (!bl2) {
                            return false;
                        }
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hm2 = this;
                }
                try {
                    try {
                        if (callSite != null) break block37;
                        if (hm2.y == hm3.y) break block38;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            hm2 = this;
        }
        try {
            if (hm2.x != hm3.x) {
                return false;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return true;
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
                                BlockRenderData.a = KeyCombiner.a(945791848356497853L, 2379558889727448005L, MethodHandles.lookup().lookupClass()).a(57830871664235L);
                                BlockRenderData.d = new HashMap<K, V>(13);
                                var22 = BlockRenderData.a ^ 106663169414028L;
                                var24Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[18];
                                var29_4 = 0;
                                var28_5 = "c\u00ee\u00bb{\u00cad\u00cc\u00ba\u0082\u00c6\u00cci\u00ee\u00c4I\u00b2\u00f5\u00e2\u0019U\u0004F\u0082\u00a0a\u00e0\u0014\u00e2\u0097\u00f0[m\u0018\u00eeb\u00a7\u00d9\u00f3\u009a\u001e\u00d5U\u001b\u00d1Y\u00ea\u00d5\u008a\u00e2!\u0097\u007f\u0090\u0096,$[ \u0019H\u00e9\u00ed\u00f5\u0014\u00f6E\b\u0002\u001a\u0082Y\u00b1\r\u00e3Cy\u00a9{\u0082P3\u0084\u00c7SB\f\u00e7\u00d2\u0016\u008a(ct\u0019\u0010\b\u00cb\u0000f\u0001\u00f8)\u0087|\u00df`.6\u00c2\u00ab\u00e0\u0007\u009c\u00c2\u009cQ\u00ba\u00cd\u00f5\u00ef\u00960\u00f3\u00fc,\u00efX\u00c98\u00ca5  \u00ca\u0082j\u0082X\u00bc\u00f7\u00f5\u0015\u0082\u00bdV\u001aIf\u0095\u00fa!\u008d\u0000\u00d8\u0017k\u00ce\u00e4\u001bB\u00f8}\u00fa\u0080 Y\u00f3\u00fe\u00efB\u00b8\u00e7\u008a\u00edk.\u00d88\u00e1\u00f7\u0091\u00f5\u00c5\u0096\u00c1\u00f0_0\u00cb\u009f5\u000e\u00fa\u00e16\u0015\u0007\u00184\u001eS\u00ffK\u000b\u00b3;\u001f\u009f\u00c0gz\u00f9\u00c1\u0017\u00cb\u00c3\u00ec\u00d0\u00d7V\u00e0\f\u0018\u00f0p\u001b4eJ\u00b5(JS\u00fa\u0096\u00ben\u001cc\u001d\u00f6e(;\u00e7=\u00b6\u0010o\u0080bq\u00e5\u00ab\u0012j\u00b8&\u00f6y>y\u00dfd\u0010\u00e2\u00d3\u00ce\u009a8\u001eLz\u0082M\u0094\u00c2\u00d1L\u0098\u00dd \u0018\u0015\u0084\u0099\u008b\u00e7\u001d\u00a1X\u00bfO\u00a4\u0087G\u00b9\bB\u00b0\u00b1\u00b3a\u0085\u0092\u0007\u00f8\u00fa^\u0004\u0019\u00fcZ\u00a9\u0018A\u000ee\u00c9\f\u0084\u00aa\u00cfD\u0096m\\\u00da\u0081\u00a3 \u00d9z\u00bfD\u00ef\u00d9f\u00d2 :\u001f\u00b1\u00d5\u0089\u0098\u00bd\u00b3\u00a0\u00cd\u00b53\u00d8\u0098\u00a6\u0089)\u00bbZ8D\u0005\u0006f\u00c1\u0001]\u009a)\u00e0r\u00c8\u0018-\u0017G\u00faR\u00e7\u00fb\u000fj\u0083\u0000\u00ba\u0080\u00fch\u00af+\ba\b'\u00f0\u008c% b+6\u00f5\u001f\u00fbP\t\u00f3F+\f`\u00e3T\u00a0\u0000>\u00d1qn\u00b5M^\u00a3\u00f6\u00de\u009aU1\u00e9\u00a9\u0010\u0094\b\u00d3\u0011$\u00b9)\u00a5#\u0080)\u00e7\u00adETn";
                                var30_6 = "c\u00ee\u00bb{\u00cad\u00cc\u00ba\u0082\u00c6\u00cci\u00ee\u00c4I\u00b2\u00f5\u00e2\u0019U\u0004F\u0082\u00a0a\u00e0\u0014\u00e2\u0097\u00f0[m\u0018\u00eeb\u00a7\u00d9\u00f3\u009a\u001e\u00d5U\u001b\u00d1Y\u00ea\u00d5\u008a\u00e2!\u0097\u007f\u0090\u0096,$[ \u0019H\u00e9\u00ed\u00f5\u0014\u00f6E\b\u0002\u001a\u0082Y\u00b1\r\u00e3Cy\u00a9{\u0082P3\u0084\u00c7SB\f\u00e7\u00d2\u0016\u008a(ct\u0019\u0010\b\u00cb\u0000f\u0001\u00f8)\u0087|\u00df`.6\u00c2\u00ab\u00e0\u0007\u009c\u00c2\u009cQ\u00ba\u00cd\u00f5\u00ef\u00960\u00f3\u00fc,\u00efX\u00c98\u00ca5  \u00ca\u0082j\u0082X\u00bc\u00f7\u00f5\u0015\u0082\u00bdV\u001aIf\u0095\u00fa!\u008d\u0000\u00d8\u0017k\u00ce\u00e4\u001bB\u00f8}\u00fa\u0080 Y\u00f3\u00fe\u00efB\u00b8\u00e7\u008a\u00edk.\u00d88\u00e1\u00f7\u0091\u00f5\u00c5\u0096\u00c1\u00f0_0\u00cb\u009f5\u000e\u00fa\u00e16\u0015\u0007\u00184\u001eS\u00ffK\u000b\u00b3;\u001f\u009f\u00c0gz\u00f9\u00c1\u0017\u00cb\u00c3\u00ec\u00d0\u00d7V\u00e0\f\u0018\u00f0p\u001b4eJ\u00b5(JS\u00fa\u0096\u00ben\u001cc\u001d\u00f6e(;\u00e7=\u00b6\u0010o\u0080bq\u00e5\u00ab\u0012j\u00b8&\u00f6y>y\u00dfd\u0010\u00e2\u00d3\u00ce\u009a8\u001eLz\u0082M\u0094\u00c2\u00d1L\u0098\u00dd \u0018\u0015\u0084\u0099\u008b\u00e7\u001d\u00a1X\u00bfO\u00a4\u0087G\u00b9\bB\u00b0\u00b1\u00b3a\u0085\u0092\u0007\u00f8\u00fa^\u0004\u0019\u00fcZ\u00a9\u0018A\u000ee\u00c9\f\u0084\u00aa\u00cfD\u0096m\\\u00da\u0081\u00a3 \u00d9z\u00bfD\u00ef\u00d9f\u00d2 :\u001f\u00b1\u00d5\u0089\u0098\u00bd\u00b3\u00a0\u00cd\u00b53\u00d8\u0098\u00a6\u0089)\u00bbZ8D\u0005\u0006f\u00c1\u0001]\u009a)\u00e0r\u00c8\u0018-\u0017G\u00faR\u00e7\u00fb\u000fj\u0083\u0000\u00ba\u0080\u00fch\u00af+\ba\b'\u00f0\u008c% b+6\u00f5\u001f\u00fbP\t\u00f3F+\f`\u00e3T\u00a0\u0000>\u00d1qn\u00b5M^\u00a3\u00f6\u00de\u009aU1\u00e9\u00a9\u0010\u0094\b\u00d3\u0011$\u00b9)\u00a5#\u0080)\u00e7\u00adETn".length();
                                var27_7 = 32;
                                var26_8 = -1;
lbl20:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var26_8;
                                    ReflectionUtil156 = var28_5.substring(Internal36, Internal36 + var27_7);
                                    EnumHolder136 = -1;
                                    break block21;
                                    break;
                                }
lbl25:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = BlockRenderData.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00fd\u008a\u0083\u00a2;\u000f\u0087\u0006,\u0093Z\u0007\u00e63?\u0085=\u00ae\u00b3\u00f4\u009a\u00c4\u00f0\u00ce\u00ae\u00dc\u00fb\u00eb\u009a\u00b6\u0011Nic3\u00ed\u00f3\u00883\u00e4\u0018\u00f6\u0081t4\u00a3\u00a5~}\u00ff\u0080\u00b1\u0098h\u00ab\u00c86\u00c1\u00f9$}fhO\u0015";
                                    var30_6 = "\u00fd\u008a\u0083\u00a2;\u000f\u0087\u0006,\u0093Z\u0007\u00e63?\u0085=\u00ae\u00b3\u00f4\u009a\u00c4\u00f0\u00ce\u00ae\u00dc\u00fb\u00eb\u009a\u00b6\u0011Nic3\u00ed\u00f3\u00883\u00e4\u0018\u00f6\u0081t4\u00a3\u00a5~}\u00ff\u0080\u00b1\u0098h\u00ab\u00c86\u00c1\u00f9$}fhO\u0015".length();
                                    var27_7 = 40;
                                    var26_8 = -1;
lbl34:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var26_8;
                                        ReflectionUtil156 = var28_5.substring(EnumHolder137, EnumHolder137 + var27_7);
                                        EnumHolder136 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl39:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = BlockRenderData.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                        BlockRenderData.b = var31_3;
                        BlockRenderData.c = new String[18];
                        BlockRenderData.g = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[7];
                        var14_13 = 0;
                        var15_14 = "\u00d03\u00c7\u0013\u00c3\u00dd\u00e00\u00b0t\u008fy\u0012\u0092\u00c6\u00ba\u00d9F\u00b3\u008a\u0018\u00bf\u00ac\u0080\u0085@\u009d\u00c4\u00eb\u00a0\u00d5\u00b6\u00a7mZ\u00ce\u00f5\u00dfU\u00e3";
                        var16_15 = "\u00d03\u00c7\u0013\u00c3\u00dd\u00e00\u00b0t\u008fy\u0012\u0092\u00c6\u00ba\u00d9F\u00b3\u008a\u0018\u00bf\u00ac\u0080\u0085@\u009d\u00c4\u00eb\u00a0\u00d5\u00b6\u00a7mZ\u00ce\u00f5\u00dfU\u00e3".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl78:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00e2\u0099\u00c6\u00eb\u00da\u008a\u00d7\u0015\u00df\u0019\u0089fs\u0011q\u0098";
                            var16_15 = "\u00e2\u0099\u00c6\u00eb\u00da\u008a\u00d7\u0015\u00df\u0019\u0089fs\u0011q\u0098".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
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
                BlockRenderData.e = var17_12;
                BlockRenderData.f = new Integer[7];
                BlockRenderData.j = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = "\u00be1\u0082\u0017\u0096\u00cbg\u00fcu\u00d0\u008a7\u00bd\r5\u008d\u00da\u00ec.d\u000e\u00bb\u00f4\u0082";
                var5_25 = "\u00be1\u0082\u0017\u0096\u00cbg\u00fcu\u00d0\u008a7\u00bd\r5\u008d\u00da\u00ec.d\u000e\u00bb\u00f4\u0082".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl126:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        BlockRenderData.h = var6_22;
        BlockRenderData.i = new Long[3];
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AB5;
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
                throw new RuntimeException("su/catlean/BlockRenderData", exception);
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
            BlockRenderData.c[n11] = BlockRenderData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BlockRenderData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BlockRenderData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x136E;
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
                throw new RuntimeException("su/catlean/BlockRenderData", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlockRenderData.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BlockRenderData.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BlockRenderData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E6E;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BlockRenderData", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            BlockRenderData.i[n11] = l13;
        }
        return i[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = BlockRenderData.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/BlockRenderData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockRenderData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockRenderData.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(BlockRenderData.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

