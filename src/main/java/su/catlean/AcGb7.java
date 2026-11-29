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
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.CrystalDamageCalc;
import su.catlean.KeyCombiner;
import su.catlean.AntiKnockBack;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.IClientService;

public final class AcGb7
implements IClientService {
    @NotNull
    public static final AcGb7 s;
    private static String t;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private AcGb7() {
    }

    public final int d(byte a10, long a11, @NotNull PlayerEntity target) {
        long l10;
        long l11 = l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
        long l12 = l11 ^ 0x621907238265L;
        long l13 = l11 ^ 0x583ACEB5BA9AL;
        Intrinsics.checkNotNullParameter(target, (String)((Object)AcGb7.a("o", (int)24200, (long)(0x3D977B0BAEDB0DF0L ^ l10))));
        int n10 = EntityUtil28.h(EntityUtil28.o, null, 1, l13, null);
        int n11 = EntityUtil28.o.X(target, l12);
        float f10 = 0.12857f * (float)(n10 + n11) - (float)AcGb7.b("k", (int)16379, (long)(0x548E03070A46E9A7L ^ l10));
        return RangesKt.coerceIn(MathKt.roundToInt(f10), 0, (int)AcGb7.b("k", (int)29666, (long)(0x7B9E14AEB361A5BDL ^ l10)));
    }

    /*
     * Exception decompiling
     */
    public final boolean M(@NotNull PlayerEntity $this$isInWeb, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [25[DOLOOP], 24[DOLOOP]], but top level block is 5[TRYBLOCK]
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
    public final boolean x(@NotNull PlayerEntity $this$isInBerry, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [25[DOLOOP], 24[DOLOOP]], but top level block is 5[TRYBLOCK]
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

    @NotNull
    public final List O(@NotNull PlayerEntity $this$getAffectedBlocks, long a10) {
        List list;
        a10 = a ^ a10;
        CallSite callSite = ReflectionInterop.a("A", (long)7946625312662425501L, (long)a10);
        Intrinsics.checkNotNullParameter($this$getAffectedBlocks, (String)((Object)AcGb7.a("o", (int)9517, (long)(0x371A48CE764BC7BEL ^ a10))));
        CallSite callSite2 = callSite;
        double d10 = BlockPos.ofFloored((double)$this$getAffectedBlocks.getX(), (double)MathKt.roundToInt($this$getAffectedBlocks.getY()), (double)$this$getAffectedBlocks.getZ()).getY();
        Box box = $this$getAffectedBlocks.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(box, (String)((Object)AcGb7.a("o", (int)19997, (long)(0x42E4094C67842C8AL ^ a10))));
        Box box2 = box;
        float f10 = 1.0E-5f;
        BlockPos[] blockPosArray = new BlockPos[4];
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)box2.minX, (double)d10, (double)box2.minZ), (String)((Object)AcGb7.a("o", (int)31538, (long)(0x66A8F5BC3BB299A6L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)box2.minX, (double)d10, (double)(box2.maxZ - (double)f10)), (String)((Object)AcGb7.a("o", (int)13345, (long)(0x143EDCBEBD3656B1L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)(box2.maxX - (double)f10), (double)d10, (double)box2.minZ), (String)((Object)AcGb7.a("o", (int)13345, (long)(0x143EDCBEBD3656B1L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(BlockPos.ofFloored((double)(box2.maxX - (double)f10), (double)d10, (double)(box2.maxZ - (double)f10)), (String)((Object)AcGb7.a("o", (int)13345, (long)(0x143EDCBEBD3656B1L ^ a10))));
        Set<BlockPos> set = SetsKt.setOf(blockPosArray);
        try {
            list = CollectionsKt.toList((Iterable)set);
            if (ReflectionInterop.a("A", (long)8029311305781570055L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)8004491712844706791L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return list;
    }

    public final boolean d(long a10, @NotNull Vec3d from, @NotNull Vec3d to2) {
        boolean bl2;
        long l10 = (a10 = a ^ a10) ^ 0x32B3ED9DB104L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        try {
            Intrinsics.checkNotNullParameter(from, (String)((Object)AcGb7.a("o", (int)32433, (long)(0x146312ADF7722C8AL ^ a10))));
            Intrinsics.checkNotNullParameter(to2, (String)((Object)AcGb7.a("o", (int)16168, (long)(0x2EAF8B0043296D17L ^ a10))));
            bl2 = CrystalDamageCalc.S(CrystalDamageCalc.O, n10, from, to2, false, null, false, (short)n11, (int)AcGb7.b("k", (int)355, (long)(0x5F2C897BD944567DL ^ a10)), n12, null) == null;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    public final boolean u(@NotNull PlayerEntity $this$isPartlyInWeb, char a10, int a11, char a12, boolean checkFace) {
        boolean bl2;
        block10: {
            block9: {
                block11: {
                    CallSite callSite;
                    long l10;
                    int n10;
                    int n11;
                    int n12;
                    block8: {
                        long l11;
                        long l12 = l11 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                        long l13 = l12 ^ 0x32C8D222FAD4L;
                        n12 = (int)(l13 >>> 48);
                        n11 = (int)(l13 << 16 >>> 32);
                        n10 = (int)(l13 << 48 >>> 48);
                        l10 = l12 ^ 0x6B5DF1A83073L;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-4784768323278676916L, (long)l11);
                        Intrinsics.checkNotNullParameter($this$isPartlyInWeb, (String)((Object)AcGb7.a("o", (int)5746, (long)(0x38EE537829002731L ^ l11))));
                        callSite = callSite2;
                        try {
                            bl2 = Intrinsics.areEqual(Mc.i((char)n12, n11, (short)n10).getBlockState(BlockPos.ofFloored((Position)((Position)AntiKnockBack.Y.W(l10, (Entity)$this$isPartlyInWeb)))).getBlock(), Blocks.COBWEB);
                            if (callSite == null) break block8;
                            if (!bl2) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = checkFace;
                    }
                    try {
                        try {
                            try {
                                if (callSite == null) break block10;
                                if (!bl2) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = Intrinsics.areEqual(Mc.i((char)n12, n11, (short)n10).getBlockState(BlockPos.ofFloored((Position)((Position)AntiKnockBack.Y.W(l10, (Entity)$this$isPartlyInWeb))).up()).getBlock(), Blocks.COBWEB);
                            if (callSite == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block10;
            }
            bl2 = false;
        }
        return bl2;
    }

    public static /* synthetic */ boolean K(AcGb7 xk2, PlayerEntity playerEntity, long l10, boolean bl2, int n10, Object object) {
        boolean bl3;
        block2: {
            int n11;
            int n12;
            int n13;
            block3: {
                long l11 = (l10 = a ^ l10) ^ 0x1F900F8219B1L;
                n13 = (int)(l11 >>> 48);
                n12 = (int)(l11 << 16 >>> 32);
                n11 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)4546479487268576973L, (long)l10);
                try {
                    bl3 = n10 & 1;
                    if (callSite == null) break block2;
                    if (!bl3) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = false;
            }
            bl3 = xk2.u(playerEntity, (char)n13, n12, (char)n11, bl2);
        }
        return bl3;
    }

    public final boolean j(int a10, @NotNull PlayerEntity $this$isPartlyInBerry, char a11, short a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x7D07F33EF64EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x2492D0B43CE9L;
        Intrinsics.checkNotNullParameter($this$isPartlyInBerry, (String)((Object)AcGb7.a("o", (int)5746, (long)(0x38EE1CB7081C2BABL ^ l10))));
        return Intrinsics.areEqual(Mc.i((char)n10, n11, (short)n12).getBlockState(BlockPos.ofFloored((Position)((Position)AntiKnockBack.Y.W(l13, (Entity)$this$isPartlyInBerry)))).getBlock(), Blocks.SWEET_BERRY_BUSH);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AcGb7.a = KeyCombiner.a(2624795223712539299L, 160629536239234671L, MethodHandles.lookup().lookupClass()).a(248695999342676L);
                        var20 = AcGb7.a ^ 49777157398690L;
                        AcGb7.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", "AcGb7", (long)8848257424835789762L, (long)var20);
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
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "Z\u00d9\u008bL=\u0017W\u009d\u0083m\u0093\u00c1\u00fe;\u0093\u009e($JH5y\u0089\u0082)\u00ce\u00be\u00f8\u00f6\u008b3\u008d\u00e2\u00dcV\u0014qX$\u00e5 \u009d\u00dap\u00f1\u00ad)\f\u00fd[\u0085^\u00fa\u0014\u0089\u00f1\u00e8 \u00cf\u0090\u00e0\u00fc8\u00c7\u0081\u00e33\u009f>)Z\u00ff\u00f3\u00bd\u00c7\u00cc\u00f7\u00d0>-\u00c3\u00b0\u00bc\r\u0001)\u0081\u00b1/\u00fb\u0010N\u008c\u00a9\u00d7E\u0006\u0084V\u00ba\u009d@\u00fc\u00a9\u00cbU\u00fd\u0010\u00f2\u0005\u00e9gK\u0006q\nMPBI\u00c0\u00ceb\u00d7\u0010\u00ff\u00ff\u00db]\u008e\u009e\u0080\u00d4\u007ff\u00d9\u0089$\u00dd\u00a2f";
                        var17_6 = "Z\u00d9\u008bL=\u0017W\u009d\u0083m\u0093\u00c1\u00fe;\u0093\u009e($JH5y\u0089\u0082)\u00ce\u00be\u00f8\u00f6\u008b3\u008d\u00e2\u00dcV\u0014qX$\u00e5 \u009d\u00dap\u00f1\u00ad)\f\u00fd[\u0085^\u00fa\u0014\u0089\u00f1\u00e8 \u00cf\u0090\u00e0\u00fc8\u00c7\u0081\u00e33\u009f>)Z\u00ff\u00f3\u00bd\u00c7\u00cc\u00f7\u00d0>-\u00c3\u00b0\u00bc\r\u0001)\u0081\u00b1/\u00fb\u0010N\u008c\u00a9\u00d7E\u0006\u0084V\u00ba\u009d@\u00fc\u00a9\u00cbU\u00fd\u0010\u00f2\u0005\u00e9gK\u0006q\nMPBI\u00c0\u00ceb\u00d7\u0010\u00ff\u00ff\u00db]\u008e\u009e\u0080\u00d4\u007ff\u00d9\u0089$\u00dd\u00a2f".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AcGb7.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ab[\u00e5\u0002jU\u00f3|\u0096\u00e2\u0018\u00b5\u009b\u00ad\u00fd\u008cT\u009d\u00c7\u0098#\u00be\u00dcL\u0010V\u0098q\u00aa\u00ed\u0084\u00f8\u00f1\u00fa\u00a90,\u00fe>\u0014C";
                            var17_6 = "\u00ab[\u00e5\u0002jU\u00f3|\u0096\u00e2\u0018\u00b5\u009b\u00ad\u00fd\u008cT\u009d\u00c7\u0098#\u00be\u00dcL\u0010V\u0098q\u00aa\u00ed\u0084\u00f8\u00f1\u00fa\u00a90,\u00fe>\u0014C".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AcGb7.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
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
                AcGb7.b = var18_3;
                AcGb7.c = new String[8];
                AcGb7.g = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00cd\u0010\u007f\u00dc\u00f5K\u00c2[\u00d5E\u00e0\u00f5k\u00de\u00106I\u00dc\u00f7\u0096%7\u0013W";
                var5_15 = "\u00cd\u0010\u007f\u00dc\u00f5K\u00c2[\u00d5E\u00e0\u00f5k\u00de\u00106I\u00dc\u00f7\u0096%7\u0013W".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        AcGb7.e = var6_12;
        AcGb7.f = new Integer[3];
        AcGb7.s = new AcGb7();
    }

    public static void S(String string) {
        t = string;
    }

    public static String p() {
        return t;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xC2C;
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
                throw new RuntimeException("su/catlean/AcGb7", exception);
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
            AcGb7.c[n11] = AcGb7.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AcGb7.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AcGb7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x90A;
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
                throw new RuntimeException("su/catlean/AcGb7", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AcGb7.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AcGb7.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AcGb7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AcGb7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AcGb7.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

