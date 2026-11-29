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
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.CrystalDamageCalc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.J05z9;
import su.catlean.AutoActionBase;
import su.catlean.Category;
import su.catlean.Comparator13;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Comparator23;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;

public class BlockPickModule
extends AutoActionBase {
    static final KProperty[] C;
    @NotNull
    private final LambdaFn40 c;
    @NotNull
    private final BooleanSetting A;
    private static String[] k;
    private static final long e;
    private static final String[] q;
    private static final String[] s;
    private static final Map z;
    private static final long[] K;
    private static final Integer[] P;
    private static final Map Q;

    public BlockPickModule(char a10, @NotNull String id2, int a11, @NotNull Category category, int a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ e;
        long l12 = l11 ^ 0x361972996EE9L;
        long l13 = l11 ^ 0x74C2668C5CE5L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 32);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l11 ^ 0x10AB725F85AFL;
        long l15 = l11 ^ 0x4BA06A05B69DL;
        int n13 = (int)(l15 >>> 32);
        int n14 = (int)(l15 << 32 >>> 48);
        int n15 = (int)(l15 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(id2, (String)((Object)BlockPickModule.c("o", (int)26836, (long)(0x25E5455A4659D826L ^ l10))));
        Intrinsics.checkNotNullParameter(category, (String)((Object)BlockPickModule.c("o", (int)11912, (long)(0x1947141CAD3C1E78L ^ l10))));
        super(id2, category, l12, (int)BlockPickModule.f("e", (int)16355, (long)(0x3CF973D72C6ED873L ^ l10)), true);
        ModuleApi il2 = this;
        CallSite callSite = BlockPickModule.c("o", (int)10203, (long)(0x6BE024CAB642972EL ^ l10));
        Block[] blockArray = new Block[1];
        Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, (String)((Object)BlockPickModule.c("o", (int)20089, (long)(0x152B622A6B1CFE82L ^ l10))));
        this.c = SettingFactory.K(il2, n13, (String)((Object)callSite), new J05z9((short)n10, n11, CollectionsKt.mutableListOf(blockArray), (char)n12), null, (short)n14, null, (char)n15, (int)BlockPickModule.f("e", (int)9576, (long)(0x7FE0551F2E5F42FDL ^ l10)), null);
        this.A = SettingFactory.R(this, (String)((Object)BlockPickModule.c("o", (int)13993, (long)(0x42CC795976888653L ^ l10))), true, null, null, (int)BlockPickModule.f("e", (int)7993, (long)(0x2F13C313114F8A8L ^ l10)), l14, null);
    }

    private final J05z9 i(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x13591106C363L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)this.c.k((short)n10, this, C[0], (short)n11, n12);
    }

    private final void O(J05z9 kq2, long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1C63EEDFFA42L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.c.P(this, n10, C[0], (short)n11, kq2, (short)n12);
    }

    public final boolean y(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x23C4DD716F97L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.A.k((short)n10, this, C[1], (short)n11, n12);
    }

    public final void W(long a10, @Nullable PlayerEntity target) {
        block27: {
            PlayerEntity playerEntity;
            CallSite callSite;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            long l12;
            long l13;
            int n13;
            block22: {
                block23: {
                    long l14 = a10 = e ^ a10;
                    long l15 = l14 ^ 0x19CBD7885917L;
                    n13 = (int)(l15 >>> 32);
                    l13 = l15 << 32 >>> 32;
                    l12 = l14 ^ 0x6154234DDB90L;
                    l11 = l14 ^ 0x7B5E37CB263CL;
                    l10 = l14 ^ 0x58DAD2425482L;
                    long l16 = l14 ^ 0x4E6DD352D7BAL;
                    n12 = (int)(l16 >>> 32);
                    n11 = (int)(l16 << 32 >>> 56);
                    n10 = (int)(l16 << 40 >>> 40);
                    long l17 = l14 ^ 0xD6DFD2CA0CDL;
                    callSite = ReflectionInterop.a("A", (long)-2859290366615314111L, (long)a10);
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        playerEntity = target;
                                        if (callSite == null) break block22;
                                        if (!Intrinsics.areEqual(playerEntity, Mc.f(l12))) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    playerEntity = Mc.f(l12);
                                    if (callSite == null) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!playerEntity.isInSwimmingPose()) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!this.y(l17)) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                playerEntity = target;
            }
            if (playerEntity != null) {
                PlayerEntity playerEntity2;
                double d10;
                double d11;
                double d12;
                double d13;
                double d14;
                double d15;
                block26: {
                    List list;
                    double[] dArray;
                    block25: {
                        PlayerEntity playerEntity3;
                        block24: {
                            dArray = MovementEngine.H(MovementEngine.v, 0.5f, true, 0.0f, 0.0f, 0.0f, (int)BlockPickModule.f("e", (int)9778, (long)(0x60A57103AB21BD35L ^ a10)), l11, null);
                            d15 = target.getBoundingBox().minX;
                            d14 = target.getBoundingBox().minY;
                            d13 = target.getBoundingBox().minZ;
                            d12 = target.getBoundingBox().maxX;
                            d11 = target.getBoundingBox().maxY;
                            d10 = target.getBoundingBox().maxZ;
                            try {
                                try {
                                    playerEntity3 = target;
                                    if (callSite == null) break block24;
                                    if (playerEntity3.isOnGround()) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                playerEntity3 = target;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        playerEntity3.setBoundingBox(new Box(d15, d14, d13, d12, d11 - (double)0.5f, d10));
                    }
                    BlockPos blockPos = BlockPos.ofFloored((Position)((Position)this.W(l10, (Entity)target)));
                    Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)BlockPickModule.c("o", (int)25844, (long)(0x5815C0F92EBAA890L ^ a10))));
                    Set set = new LinkedHashSet();
                    BlockPos blockPos2 = blockPos;
                    List list2 = CollectionsKt.toList(this.l(n13, l13, blockPos2, set));
                    if (Intrinsics.areEqual(target, Mc.f(l12))) {
                        var35_23 = list2;
                        var36_24 = false;
                        list = CollectionsKt.sortedWith(var35_23, new Comparator13(dArray));
                    } else {
                        var35_23 = list2;
                        var36_24 = false;
                        list = CollectionsKt.sortedWith(var35_23, new Comparator23());
                    }
                    list2 = list;
                    try {
                        try {
                            boolean bl2 = AutoActionBase.X(this, list2, false, n12, (byte)n11, n10, false, null, false, (int)BlockPickModule.f("e", (int)13614, (long)(0x367171F4B8E4AE2FL ^ a10)), null);
                            if (a10 >= 0L) {
                                playerEntity2 = target;
                                if (callSite == null) break block26;
                                bl2 = playerEntity2.isOnGround();
                            }
                            if (bl2) break block27;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        playerEntity2 = target;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                playerEntity2.setBoundingBox(new Box(d15, d14, d13, d12, d11, d10));
            }
        }
    }

    @Override
    protected boolean t(@NotNull Entity crystal, long a10) {
        float f10;
        block2: {
            block3: {
                long l10 = a10;
                long l11 = l10 ^ 0x2353BC011F0EL;
                long l12 = l10 ^ 0x719B9EB762DL;
                long l13 = l10 ^ 0x1ADD4D0E901CL;
                CallSite callSite = ReflectionInterop.a("A", (long)2076019275172046303L, (long)a10);
                Intrinsics.checkNotNullParameter(crystal, (String)((Object)BlockPickModule.c("o", (int)6167, (long)(0x1E044757788390EAL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    float f11 = CrystalDamageCalc.X(CrystalDamageCalc.O, l12, this.W(l13, crystal), (PlayerEntity)Mc.f(l11), 0, false, null, false, (int)BlockPickModule.f("e", (int)13425, (long)(0x6C9D3ABA7973EBE9L ^ a10)), null) + 4.0f - (Mc.f(l11).getHealth() + Mc.f(l11).getAbsorptionAmount());
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (callSite2 == null) break block2;
                    if (f10 >= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = 1.0f;
                break block2;
            }
            f10 = 0.0f;
        }
        return (boolean)f10;
    }

    /*
     * Exception decompiling
     */
    private final List l(int var1Fixall, long var2_2, BlockPos var4_3, Set var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [27[DOLOOP]], but top level block is 29[WHILELOOP]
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
    @NotNull
    protected List W(long l10) {
        long l11 = l10 ^ 0x653B40387D79L;
        return this.i(l11).G();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BlockPickModule.e = KeyCombiner.a(-7504269982959352667L, 1181648778058402428L, MethodHandles.lookup().lookupClass()).a(159421783291386L);
                        var20 = BlockPickModule.e ^ 29423771046649L;
                        BlockPickModule.z = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[5], (long)3977117869518112608L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[14];
                        var16_4 = 0;
                        var15_5 = "W\u00d9\u00a4\u0019kRN\u00cd\u008e\u00b9\u0087\u00de\u00df\u00ac\u00ba\u00da~\u0097\u00bd\u001bo\u00c0\u00bc\u0016\u0018\u0011\\\u00864'\u0007`\u009c\u001cx\u00b4\u00b5\u00d7\u00f0N\u00d4\u00c1Gc]\u008ei\u000b\u00a8\u0010\u00ca\u0001\u00a6$R\u001e\u00ef\u00b8\u00cc\u0092\u00e00\u008b\u0084\u00bf(@\u00e6\u0091{\u00c4Pz\u00fc6\u00da\u00b5\u00e3\u00e1TUF\u000f\u008d\u00aa~\u00888\u00b2\u0017,y.Cq1\u00f4\u0005\u00cf\u009eYS\u00e1\u00f4\u00f0\u00f4\u00c6\u00ecw:``\u00a6_Z\u00e7B\u00d9\u00b7\u00b6t\u008b\u00b9\u00d0V\"W\u0091\u00fe\u00bd\u00f0 \u00a6\u008d\u0085\u00bfoB$\u001eE\u00c2\u0006W\u009b4\u00fc\u00e3R\u0086Q\u00d9p\u00a5x\u00ef\u00e3\n\u00bb\u0098x\u0095\u0092\u00a9\u0010\u00e0]\u00c2\tP\u0012\u00a4\u00f21\u00bfZA\u00ecc\u00f9\u00da\u0010\u00c4\u00aa\u00d3\u00dbl0\u00ae=\u00a7\u0095\u00fe}\u008eG\u00a2o 6gE\u009fy=\u00d1*\u008a\u00d8\u00e1W\u00b4)\u00ebx.\u000e4Q>\u00fc\u00a5\u0086\u0010\u0016\u00a8\u00a0\u00f3\u00b5\u00c9K \u00cd\u0093\u00a1H#{\u00b0Y\u0082,@\u009c\u00ba8\u0018\u0080[\u0084\u00e81z\u009bV\u0083\u0088\u00edG\u00a4\u00d99\u00cf3 P`\u0016\u0095j\u00a4\u00e6\u0003\u00fcYE\u00f6r\u00e1f(\u00b7\u00f8\u00cd\u0015\u00c2\u0084\b\u00ce\u00f2\u00d5>\u00a8I\b&\u0006 \u001e\u00faS\u00a6\u00e6\u00f5\u0006\u000b\u00f4\u00a6\u001c\u00d2\u00b7\u00e8\u0016.k\u00b7\u00edn\u008d+?\u00d4*N\u00ba\u0097\u00e1\u008b\u00fd\u0097 Ku!~i\u009b$6\u00a6\u0004\u00f4\u0087\u000f\u00c0\u00ac\u00ba\u009f\u00dfv\u0018;\u00fd d\u0093{\u0002@!\u0090\u00f4\u00c1";
                        var17_6 = "W\u00d9\u00a4\u0019kRN\u00cd\u008e\u00b9\u0087\u00de\u00df\u00ac\u00ba\u00da~\u0097\u00bd\u001bo\u00c0\u00bc\u0016\u0018\u0011\\\u00864'\u0007`\u009c\u001cx\u00b4\u00b5\u00d7\u00f0N\u00d4\u00c1Gc]\u008ei\u000b\u00a8\u0010\u00ca\u0001\u00a6$R\u001e\u00ef\u00b8\u00cc\u0092\u00e00\u008b\u0084\u00bf(@\u00e6\u0091{\u00c4Pz\u00fc6\u00da\u00b5\u00e3\u00e1TUF\u000f\u008d\u00aa~\u00888\u00b2\u0017,y.Cq1\u00f4\u0005\u00cf\u009eYS\u00e1\u00f4\u00f0\u00f4\u00c6\u00ecw:``\u00a6_Z\u00e7B\u00d9\u00b7\u00b6t\u008b\u00b9\u00d0V\"W\u0091\u00fe\u00bd\u00f0 \u00a6\u008d\u0085\u00bfoB$\u001eE\u00c2\u0006W\u009b4\u00fc\u00e3R\u0086Q\u00d9p\u00a5x\u00ef\u00e3\n\u00bb\u0098x\u0095\u0092\u00a9\u0010\u00e0]\u00c2\tP\u0012\u00a4\u00f21\u00bfZA\u00ecc\u00f9\u00da\u0010\u00c4\u00aa\u00d3\u00dbl0\u00ae=\u00a7\u0095\u00fe}\u008eG\u00a2o 6gE\u009fy=\u00d1*\u008a\u00d8\u00e1W\u00b4)\u00ebx.\u000e4Q>\u00fc\u00a5\u0086\u0010\u0016\u00a8\u00a0\u00f3\u00b5\u00c9K \u00cd\u0093\u00a1H#{\u00b0Y\u0082,@\u009c\u00ba8\u0018\u0080[\u0084\u00e81z\u009bV\u0083\u0088\u00edG\u00a4\u00d99\u00cf3 P`\u0016\u0095j\u00a4\u00e6\u0003\u00fcYE\u00f6r\u00e1f(\u00b7\u00f8\u00cd\u0015\u00c2\u0084\b\u00ce\u00f2\u00d5>\u00a8I\b&\u0006 \u001e\u00faS\u00a6\u00e6\u00f5\u0006\u000b\u00f4\u00a6\u001c\u00d2\u00b7\u00e8\u0016.k\u00b7\u00edn\u008d+?\u00d4*N\u00ba\u0097\u00e1\u008b\u00fd\u0097 Ku!~i\u009b$6\u00a6\u0004\u00f4\u0087\u000f\u00c0\u00ac\u00ba\u009f\u00dfv\u0018;\u00fd d\u0093{\u0002@!\u0090\u00f4\u00c1".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = BlockPickModule.c(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u007f\u001ez\u0097<\u0087\u000e\u0093\u008f\u0090\u00c1\u00ddD\u00c8\u00f9\u0015\u0081\u0084\u00a1\u00c9\u009b\u000f{K\u00b9\u0081\u0016\u0089xk5\bg$\u00ab\u00e4v\u00cb\u00cf\u00af(\\C\u00de\u000epb\u00f2\u00e7\u00a3\u00e1\u00d7\u00c6\u00ae\u00aa\u00cc\u00a9W\rN\u00a0b!\u0016\u0019\u00ffk\u007f\u00f0@ <\u0010\u00a6RVlR\u00f0>\u00b0";
                            var17_6 = "\u007f\u001ez\u0097<\u0087\u000e\u0093\u008f\u0090\u00c1\u00ddD\u00c8\u00f9\u0015\u0081\u0084\u00a1\u00c9\u009b\u000f{K\u00b9\u0081\u0016\u0089xk5\bg$\u00ab\u00e4v\u00cb\u00cf\u00af(\\C\u00de\u000epb\u00f2\u00e7\u00a3\u00e1\u00d7\u00c6\u00ae\u00aa\u00cc\u00a9W\rN\u00a0b!\u0016\u0019\u00ffk\u007f\u00f0@ <\u0010\u00a6RVlR\u00f0>\u00b0".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = BlockPickModule.c(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                BlockPickModule.q = var18_3;
                BlockPickModule.s = new String[14];
                BlockPickModule.Q = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "\u0004\u0080(gnR\u00af\u0007\u00b2\u00ed\u0092a\u0006</[\u00c1\u0012\u00cf\u0095\u00da?\u00bb\u00a4\u0014\u00d8\u00dcP\u001d\u0098\u00e3D";
                var5_15 = "\u0004\u0080(gnR\u00af\u0007\u00b2\u00ed\u0092a\u0006</[\u00c1\u0012\u00cf\u0095\u00da?\u00bb\u00a4\u0014\u00d8\u00dcP\u001d\u0098\u00e3D".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0003\u00e1\u00d1r\u00f5\u0083n\u0086\u0081\u0006Wy.?|\u0084";
                    var5_15 = "\u0003\u00e1\u00d1r\u00f5\u0083n\u0086\u0081\u0006Wy.?|\u0084".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        BlockPickModule.K = var6_12;
        BlockPickModule.P = new Integer[6];
        var22_20 = new KProperty[WatermarkWidget];
        443189962359494170L ^ var20;
        9043378453586333424L ^ var20;
        var22_20[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BlockPickModule.class, "selectedBlocks", "getSelectedBlocks()Lsu/catlean/J05z9;", 0));
        8257453167224185175L ^ var20;
        6048556735602918119L ^ var20;
        var22_20[1] = Reflection.property1(new PropertyReference1Impl(BlockPickModule.class, "onlyStanding", "getOnlyStanding()Z", 0));
        BlockPickModule.C = var22_20;
    }

    public static void t(String[] stringArray) {
        k = stringArray;
    }

    public static String[] t() {
        return k;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x15FF;
        if (s[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])z.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    z.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BlockPickModule", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = q[n11].getBytes("ISO-8859-1");
            BlockPickModule.s[n11] = BlockPickModule.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return s[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BlockPickModule.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/BlockPickModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x429F;
        if (P[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = K[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])Q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BlockPickModule", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlockPickModule.P[n11] = n12;
        }
        return P[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BlockPickModule.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/BlockPickModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPickModule.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPickModule.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

