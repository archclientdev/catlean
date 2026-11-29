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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.LambdaFn01;
import su.catlean.EnumHolder33;
import su.catlean.VN0csc;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.WorldUtil04;
import su.catlean.InteractUtil;
import su.catlean.AutoCrystal;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder116;
import su.catlean.EnumHolder126;
import su.catlean.EnumHolder132;
import su.catlean.EnumHolder133;
import su.catlean.SpeedMine;

public final class WorldUtil01 {
    @NotNull
    private final BlockPos g;
    private float J;
    private float a;
    @NotNull
    private final ArrayDeque Y;
    private int G;
    @NotNull
    private final ReflectionUtil84 q;
    private static boolean s;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    public WorldUtil01(@NotNull BlockPos pos, long a10, @Nullable Direction direction) {
        long l10 = (a10 = b ^ a10) ^ 0x139EA6AE1E79L;
        long l11 = l10 >>> 16;
        int n10 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(pos, (String)((Object)WorldUtil01.a("i", (int)2185, (long)(0x4111244CC9687B4L ^ a10))));
        this.g = pos;
        this.Y = new ArrayDeque();
        this.q = new ReflectionUtil84();
        this.L(direction, l11, (short)n10);
    }

    @NotNull
    public final BlockPos r() {
        return this.g;
    }

    public final float g() {
        return this.J;
    }

    public final float p() {
        return this.a;
    }

    public final int G() {
        return this.G;
    }

    public final void r(int n10) {
        this.G = n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void L(@Nullable Direction direction, long a, short a) {
        block57: {
            block58: {
                block59: {
                    block56: {
                        block54: {
                            block53: {
                                block50: {
                                    block51: {
                                        block47: {
                                            block48: {
                                                block49: {
                                                    block46: {
                                                        block45: {
                                                            EnumHolder135 = var5_4 = (a << 16 | (long)a << 48 >>> 48) ^ WorldUtil01.b;
                                                            var7_5 = EnumHolder135 ^ 139411513391082L;
                                                            var9_6 = EnumHolder135 ^ 72770947882878L;
                                                            var11_7 = EnumHolder135 ^ 46726472437580L;
                                                            var13_8 = EnumHolder135 ^ 122273582658078L;
                                                            var15_9 = EnumHolder135 ^ 4244798788618L;
                                                            var17_10 = EnumHolder135 ^ 84341985294335L;
                                                            var19_11 = EnumHolder135 ^ 38162415202002L;
                                                            var21_12 = EnumHolder135 ^ 127384825035270L;
                                                            var23_13 = EnumHolder135 ^ 2468515317655L;
                                                            var25_14 = EnumHolder135 ^ 8252638436229L;
                                                            Proxy = EnumHolder135 ^ 102562642826740L;
                                                            var27_15 = (int)(Proxy >>> 32);
                                                            var28_16 = (int)(Proxy << 32 >>> 48);
                                                            var29_17 = (int)(Proxy << 48 >>> 48);
                                                            var33_18 = ReflectionInterop.a("A", (long)-8298101483526455257L, (long)var5_4);
                                                            try {
                                                                try {
                                                                    ShaderManager = direction;
                                                                    Internal36 = ShaderManager;
                                                                    ReflectionUtil156 = ShaderManager;
                                                                    if (var33_18 != false) break block45;
                                                                    if (Internal36 != null) break block46;
                                                                }
                                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                EnumHolder137 = Mc.f(var11_7).getHorizontalFacing();
                                                                Internal36 = EnumHolder137;
                                                                ReflectionUtil156 = EnumHolder137;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        Intrinsics.checkNotNullExpressionValue(Internal36, (String)WorldUtil01.a("i", (int)27351, (long)(136091023789580396L ^ var5_4)));
                                                    }
                                                    var34_19 = ReflectionUtil156;
                                                    var35_20 = Mc.f(var11_7).getInventory().getSelectedSlot();
                                                    var36_21 = SpeedMine.E(SpeedMine.m, var25_14, this.g);
                                                    try {
                                                        try {
                                                            try {
                                                                RenderUtil08 = SpeedMine.m;
                                                                ItemUtil10 /* !! */  = var33_18;
                                                                if (a >= 0L) {
                                                                    if (ItemUtil10 /* !! */  != false) break block47;
                                                                    if (SpeedMine.S(RenderUtil08, var21_12) != EnumHolder133.ALWAYS) break block48;
                                                                }
                                                                ** GOTO lbl81
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (var36_21 != -1) break block49;
                                                        }
                                                        catch (NoWhenBranchMatchedException v11) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        return;
                                                    }
                                                    catch (NoWhenBranchMatchedException v12) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                SpeedMine.Z(var9_6, SpeedMine.m, var36_21, -1);
                                            }
                                            RenderUtil08 = SpeedMine.m;
                                        }
                                        try {
                                            block52: {
                                                try {
                                                    try {
                                                        try {
                                                            ItemUtil10 /* !! */  = var33_18;
lbl81:
                                                            // WatermarkWidget sources

                                                            if (a <= 0) ** GOTO lbl137
                                                            if (ItemUtil10 /* !! */  != false) break block50;
                                                            if (RenderUtil08.p(var13_8)) {
                                                            }
                                                            ** GOTO lbl123
                                                        }
                                                        catch (NoWhenBranchMatchedException v13) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (a < 0) break block51;
                                                        if (SpeedMine.L(var15_9, SpeedMine.m) != EnumHolder132.NEW) break block52;
                                                    }
                                                    catch (NoWhenBranchMatchedException v14) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, f(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                                    VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.g.add(0, (int)WorldUtil01.b("f", (int)25550, (long)(8561385337859957615L ^ var5_4)), 0), Direction.DOWN), var19_11);
                                                    v15 = var33_18;
                                                    if (a > 0L) {
                                                        if (v15 == false) break block51;
                                                    }
                                                    ** GOTO lbl121
                                                }
                                                catch (NoWhenBranchMatchedException v16) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, M(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, J(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                        }
                                        catch (NoWhenBranchMatchedException v17) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    try {
                                        block61: {
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, U(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                            if (a < 0) break block61;
                                            v15 = var33_18;
lbl121:
                                            // WatermarkWidget sources

                                            if (v15 == false) break block53;
lbl123:
                                            // WatermarkWidget sources

                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, t(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                        }
                                        RenderUtil08 = SpeedMine.m;
                                    }
                                    catch (NoWhenBranchMatchedException v18) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    block55: {
                                        try {
                                            try {
                                                try {
                                                    ItemUtil10 /* !! */  = var33_18;
lbl137:
                                                    // WatermarkWidget sources

                                                    if (a > 0) {
                                                        if (ItemUtil10 /* !! */  != false) break block54;
                                                        if (SpeedMine.s(RenderUtil08, var27_15, (short)var28_16, var29_17) == EnumHolder116.NONE) break block53;
                                                    }
                                                    ** GOTO lbl173
                                                }
                                                catch (NoWhenBranchMatchedException v19) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (a <= 0L) break block53;
                                                if (SpeedMine.s(SpeedMine.m, var27_15, (short)var28_16, var29_17) != EnumHolder116.ABORT) break block55;
                                            }
                                            catch (NoWhenBranchMatchedException v20) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.g, Direction.DOWN), var19_11);
                                            if (var33_18 == false) break block53;
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, e(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var34_19), var17_10);
                                }
                                catch (NoWhenBranchMatchedException v22) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            RenderUtil08 = SpeedMine.m;
                        }
                        try {
                            try {
                                ItemUtil10 /* !! */  = var33_18;
lbl173:
                                // WatermarkWidget sources

                                if (a >= 0L) {
                                    if (ItemUtil10 /* !! */  != false) break block56;
                                    if (SpeedMine.S(RenderUtil08, var21_12) != EnumHolder133.ALWAYS) break block57;
                                }
                                ** GOTO lbl194
                            }
                            catch (NoWhenBranchMatchedException v23) {
                                throw new NoWhenBranchMatchedException();
                            }
                            SpeedMine.m.A().set(true);
                            RenderUtil08 = SpeedMine.m;
                        }
                        catch (NoWhenBranchMatchedException v24) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        block60: {
                            try {
                                try {
                                    ItemUtil10 /* !! */  = var33_18;
lbl194:
                                    // WatermarkWidget sources

                                    if (a < 0) break block58;
                                    if (ItemUtil10 /* !! */  != false) break block59;
                                    if (!SpeedMine.f(RenderUtil08, var7_5)) break block60;
                                }
                                catch (NoWhenBranchMatchedException v25) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                LambdaFn01.K(LambdaFn01.V, 1, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, Y(int int ), ()V)((int)var35_20, (int)var36_21), (int)WorldUtil01.b("f", (int)12531, (long)(6583089482249187411L ^ var5_4)), var23_13, null);
                                if (var33_18 == false) break block57;
                            }
                            catch (NoWhenBranchMatchedException v26) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        RenderUtil08 = SpeedMine.m;
                    }
                    catch (NoWhenBranchMatchedException v27) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ItemUtil10 /* !! */  = (CallSite)var35_20;
            }
            var30_22 = var36_21;
            var31_23 /* !! */  = ItemUtil10 /* !! */ ;
            var32_24 = RenderUtil08;
            SpeedMine.Z(var9_6, var32_24, (int)var31_23 /* !! */ , var30_22);
        }
    }

    /*
     * Exception decompiling
     */
    public final boolean t(long a, boolean async) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [139[DOLOOP]], but top level block is 145[SIMPLE_IF_TAKEN]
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

    public static boolean Q(WorldUtil01 ef2, boolean bl2, long l10, int n10, Object object) {
        boolean bl3;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = b ^ l10) ^ 0x64CB300CF6D5L;
                CallSite callSite = ReflectionInterop.a("A", (long)1535738741135645088L, (long)l10);
                try {
                    bl3 = n10 & 1;
                    if (callSite != false) break block2;
                    if (!bl3) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = false;
            }
            bl3 = ef2.t(l11, bl2);
        }
        return bl3;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final boolean R(long var1Fixall) {
        block32: {
            block28: {
                block30: {
                    block29: {
                        EnumHolder135 = var1Fixall = WorldUtil01.b ^ var1Fixall;
                        Proxy = EnumHolder135 ^ 15215554303148L;
                        var3_2 = Proxy >>> 32;
                        var5_3 = (int)(Proxy << 32 >>> 32);
                        var6_4 = EnumHolder135 ^ 45447790191441L;
                        var8_5 = EnumHolder135 ^ 135213332901220L;
                        var10_6 = EnumHolder135 ^ 89145883009248L;
                        var12_7 = ReflectionInterop.a("A", (long)682717355339613577L, (long)var1Fixall);
                        try {
                            try {
                                try {
                                    if (this.G <= 0) break block28;
                                    ShaderManager = SpeedMine.m;
                                    if (var1Fixall < 0L || var12_7 != false) break block29;
                                }
                                catch (NoWhenBranchMatchedException Internal36) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (ShaderManager.s(var10_6) != EnumHolder33.GRIM) break block28;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ShaderManager = SpeedMine.m;
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        block31: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                EnumHolder137 = SpeedMine.B(var8_5, ShaderManager, this.g);
                                                if (var12_7 != false) break block30;
                                                if (EnumHolder137 == 0) break block31;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            EnumHolder137 = SpeedMine.N(SpeedMine.m, var3_2, var5_3);
                                            if (var12_7 != false) break block30;
                                        }
                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (var1Fixall <= 0L) break block30;
                                        if (EnumHolder137 != 0) {
                                        }
                                        break block31;
                                    }
                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    EnumHolder137 = (int)WorldUtil04.s.p(var6_4, this.g);
                                    v10 = var12_7;
                                    if (var1Fixall > 0L) {
                                        if (v10 != false) break block30;
                                    }
                                    ** GOTO lbl94
                                }
                                catch (NoWhenBranchMatchedException v11) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (EnumHolder137 == 0) break block28;
                            }
                            catch (NoWhenBranchMatchedException v12) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        EnumHolder137 = Intrinsics.areEqual(this.g, SpeedMine.Q());
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    block33: {
                        try {
                            try {
                                try {
                                    v10 = var12_7;
lbl94:
                                    // WatermarkWidget sources

                                    if (v10 != false) break block32;
                                    if (EnumHolder137 != 0) break block33;
                                }
                                catch (NoWhenBranchMatchedException v14) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                EnumHolder137 = SpeedMine.m.k().size();
                                if (var12_7 != false) break block32;
                            }
                            catch (NoWhenBranchMatchedException v15) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (EnumHolder137 > 1) break block28;
                        }
                        catch (NoWhenBranchMatchedException v16) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EnumHolder137 = 1;
                    break block32;
                }
                catch (NoWhenBranchMatchedException v17) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            EnumHolder137 = 0;
        }
        return (boolean)EnumHolder137;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void G(int var1Fixall, long var2_2, int var4_3, Direction var5_4) {
        block31: {
            block32: {
                block30: {
                    block27: {
                        block29: {
                            block28: {
                                block25: {
                                    block23: {
                                        block24: {
                                            EnumHolder135 = var2_2 = WorldUtil01.b ^ var2_2;
                                            var6_5 = EnumHolder135 ^ 97072442558683L;
                                            var8_6 = EnumHolder135 ^ 110696267309135L;
                                            var10_7 = EnumHolder135 ^ 116785862789326L;
                                            var12_8 = EnumHolder135 ^ 81051346717999L;
                                            var14_9 = EnumHolder135 ^ 4635695567331L;
                                            var16_10 = EnumHolder135 ^ 40392208021670L;
                                            var18_11 = EnumHolder135 ^ 53785510500991L;
                                            SpeedMine.Z(var8_6, SpeedMine.m, var1Fixall, -1);
                                            Proxy = ReflectionInterop.a("A", (long)-930849054210896047L, (long)var2_2);
                                            SpeedMine.m.A().set(true);
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, Z(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var5_4), var10_7);
                                            var20_12 = Proxy;
                                            try {
                                                try {
                                                    ShaderManager /* !! */  = SpeedMine.m.s(var18_11);
                                                    if (var20_12 == false) break block23;
                                                    if (ShaderManager /* !! */  != EnumHolder33.NCP_AIR) break block24;
                                                }
                                                catch (NoWhenBranchMatchedException Internal36) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.g, Direction.DOWN), var14_9);
                                                VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, d(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var5_4), var10_7);
                                                VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, z(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var5_4), var10_7);
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        ShaderManager /* !! */  = AutoCrystal.V.W().put(this.g, Mc.Z());
                                    }
                                    try {
                                        block26: {
                                            try {
                                                try {
                                                    try {
                                                        this.Y.clear();
                                                        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var14_9);
                                                        EnumHolder136 = SpeedMine.m.p(var12_8);
                                                        EnumHolder137 = var20_12;
                                                        if (var2_2 > 0L) {
                                                            if (EnumHolder137 == false) break block25;
                                                            if (EnumHolder136 == 0) break block26;
                                                        }
                                                        ** GOTO lbl76
                                                    }
                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    EnumHolder136 = this.G;
                                                    if (var20_12 == false) break block27;
                                                }
                                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (EnumHolder136 < 1) break block28;
                                            }
                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        EnumHolder136 = (int)SpeedMine.f(SpeedMine.m, var6_5);
                                    }
                                    catch (NoWhenBranchMatchedException v10) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    EnumHolder137 = var20_12;
lbl76:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 == false) break block27;
                                    if (EnumHolder136 == 0) break block29;
                                }
                                catch (NoWhenBranchMatchedException v11) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            EnumHolder136 = 1;
                            break block27;
                        }
                        EnumHolder136 = 0;
                    }
                    var21_13 = EnumHolder136;
                    try {
                        try {
                            v12 /* !! */  = var20_12;
                            if (var2_2 <= 0L) ** GOTO lbl111
                            if (v12 /* !! */  == false) break block30;
                            if (var21_13 != 0) {
                            }
                            ** GOTO lbl113
                        }
                        catch (NoWhenBranchMatchedException v13) {
                            throw new NoWhenBranchMatchedException();
                        }
                        LambdaFn01.K(LambdaFn01.V, var21_13, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, n(int int ), ()V)((int)var4_3, (int)var1Fixall), (int)WorldUtil01.b("f", (int)30921, (long)(8751707184726116187L ^ var2_2)), var16_10, null);
                    }
                    catch (NoWhenBranchMatchedException v14) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    v12 /* !! */  = var20_12;
lbl111:
                    // WatermarkWidget sources

                    if (var2_2 < 0L) break block31;
                    if (v12 /* !! */  != false) break block32;
lbl113:
                    // WatermarkWidget sources

                    SpeedMine.Z(var8_6, SpeedMine.m, var4_3, var1Fixall);
                }
                catch (NoWhenBranchMatchedException v15) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            SpeedMine.Nw().a();
            SpeedMine.g(this.g);
            v12 /* !! */  = (CallSite)this.G;
        }
        var22_14 = v12 /* !! */ ;
        this.G = (int)(var22_14 + true);
        ((Map)SpeedMine.Nu()).put(this.g, Mc.Z());
        this.J = this.a = 0.0f;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void U(@NotNull EnumHolder126 reason, long a) {
        block26: {
            block28: {
                block27: {
                    block24: {
                        block25: {
                            block23: {
                                block22: {
                                    block21: {
                                        block20: {
                                            EnumHolder135 = a = WorldUtil01.b ^ a;
                                            Proxy = EnumHolder135 ^ 123942570579319L;
                                            var4_3 = (int)(Proxy >>> 48);
                                            var5_4 = (int)(Proxy << 16 >>> 32);
                                            var6_5 = (int)(Proxy << 48 >>> 48);
                                            var7_6 = EnumHolder135 ^ 18289889710274L;
                                            var9_7 = EnumHolder135 ^ 130190369433713L;
                                            ShaderManager = EnumHolder135 ^ 104957786915955L;
                                            var11_8 = ShaderManager >>> 16;
                                            var13_9 = (int)(ShaderManager << 48 >>> 48);
                                            var14_10 = EnumHolder135 ^ 1131864609828L;
                                            var16_11 = EnumHolder135 ^ 26836190376284L;
                                            var18_12 = EnumHolder135 ^ 49160050686656L;
                                            Internal36 = ReflectionInterop.a("A", (long)1394148271196741545L, (long)a);
                                            Intrinsics.checkNotNullParameter((Object)reason, (String)WorldUtil01.a("i", (int)17042, (long)(4593098813415380897L ^ a)));
                                            var20_13 = Internal36;
                                            try {
                                                try {
                                                    this.Y.clear();
                                                    ReflectionUtil156 = (Direction)CollectionsKt.firstOrNull(InteractUtil.j.k(var14_10, this.g));
                                                    EnumHolder136 = ReflectionUtil156;
                                                    EnumHolder137 = ReflectionUtil156;
                                                    if (var20_13 != false) break block20;
                                                    if (EnumHolder136 != null) break block21;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                RenderUtil08 = Mc.f(var7_6).getHorizontalFacing();
                                                EnumHolder136 = RenderUtil08;
                                                EnumHolder137 = RenderUtil08;
                                            }
                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)WorldUtil01.a("i", (int)8608, (long)(912745478189986962L ^ a)));
                                    }
                                    var21_14 = EnumHolder137;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (reason != EnumHolder126.SWITCH || SpeedMine.m.s(var18_12) != EnumHolder33.NCP_AIR) break block22;
                                                }
                                                catch (NoWhenBranchMatchedException v10) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v11 = (float)Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(this.g);
                                                v12 = var20_13;
                                                if (a >= 0L) {
                                                    if (v12 != false) break block23;
                                                }
                                                ** GOTO lbl84
                                            }
                                            catch (NoWhenBranchMatchedException v13) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (v11 == false) break block22;
                                        }
                                        catch (NoWhenBranchMatchedException v14) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        this.a = this.J = 0.0f;
                                        VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, m(su.catlean.WorldUtil01 net.minecraft.util.math.Direction int ), (I)Lnet/minecraft/network/packet/Packet;)((WorldUtil01)this, (Direction)var21_14), var9_7);
                                        return;
                                    }
                                    catch (NoWhenBranchMatchedException v15) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                v11 = (cfr_temp_0 = this.J - 0.0f) == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                            }
                            try {
                                v12 = var20_13;
lbl84:
                                // WatermarkWidget sources

                                if (v12 != false) break block24;
                                if (v11 != false) break block25;
                            }
                            catch (NoWhenBranchMatchedException v16) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v11 = (float)true;
                            break block24;
                        }
                        v11 = (float)false;
                    }
                    if (v11 != false) {
                        return;
                    }
                    try {
                        try {
                            this.a = this.J = 0.0f;
                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.g, Direction.DOWN), var16_11);
                            this.L(var21_14, var11_8, (short)var13_9);
                            if (ReflectionInterop.a("A", (long)1377988751620576885L, (long)a) != null) break block26;
                            if (var20_13 == false) break block27;
                        }
                        catch (NoWhenBranchMatchedException v17) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v18 = false;
                        break block28;
                    }
                    catch (NoWhenBranchMatchedException v19) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v18 = true;
            }
            ReflectionInterop.a("A", (boolean)v18, (long)1384349541921987978L, (long)a);
        }
    }

    public final void Y(long l10) {
        float f10;
        long l11;
        block5: {
            block6: {
                l11 = (l10 = b ^ l10) ^ 0x79AE02601AFFL;
                CallSite callSite = ReflectionInterop.a("A", (long)4037626800423863373L, (long)l10);
                this.Y.clear();
                CallSite callSite2 = callSite;
                try {
                    float f11 = this.J - 0.0f;
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (callSite2 == false) break block5;
                    if (f10 != false) break block6;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
                break block5;
            }
            f10 = 0.0f;
        }
        try {
            if (f10 == false) {
                VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.g, Direction.DOWN), l11);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private static final Packet f(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet M(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet J(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet U(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet t(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet e(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final void Y(int n10, int n11) {
        long l10 = b ^ 0x7A36B1607B2DL;
        long l11 = l10 ^ 0x6161463F2E8L;
        SpeedMine.Z(l11, SpeedMine.m, n10, n11);
        SpeedMine.m.A().set(false);
    }

    private static final Unit l(boolean bl2, WorldUtil01 ef2, int n10, Direction direction) {
        long l10;
        long l11 = l10 = b ^ 0x627CC3CE8241L;
        long l12 = l11 ^ 0x760C72781BB6L;
        long l13 = l11 ^ 0x1F59564D7036L;
        try {
            if (!bl2) {
                ef2.G(n10, l13, Mc.f(l12).getInventory().getSelectedSlot(), direction);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private static final Packet Z(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet d(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final Packet z(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    private static final void n(int n10, int n11) {
        long l10 = b ^ 0x439FB0AC75B8L;
        long l11 = l10 ^ 0x3FBF15AFFC7DL;
        SpeedMine.Z(l11, SpeedMine.m, n10, n11);
    }

    private static final Packet m(WorldUtil01 ef2, Direction direction, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, ef2.g, direction, n10);
    }

    public static void m(boolean bl2) {
        s = bl2;
    }

    public static boolean v() {
        return s;
    }

    public static boolean i() {
        boolean bl2 = WorldUtil01.v();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw WorldUtil01.a(noWhenBranchMatchedException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WorldUtil01.b = KeyCombiner.a(6895087750326910462L, 4511056399434890664L, MethodHandles.lookup().lookupClass()).a(30113653496567L);
                        var20 = WorldUtil01.b ^ 6405974279657L;
                        WorldUtil01.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)false, (long)-2311978749543198378L, (long)var20);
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
                        var18_3 = new String[7];
                        var16_4 = 0;
                        var15_5 = "\u00baAN\u0083\u0084\u0095\u00a2\u00c0RJ\u00be\u0094\u00a4\u00e1I\u00f1\u00c9;m\n\u0013\u001e\u0086\u0082\u009ep\u00f5Fzm\u00f8\u00f8(V\u00bc\u0088\u00d8\u00a7\u00c8\u008d\u00dd\u00e0\u00df\u00dd\u00e6\u0093\u00adQ\u00fb\u00f6\u00b8\u00bc\u0084I\u0011\u00f7\u00aa\u00d6\u00e4\u00fd\u00d3_\u00fb\u00c5\u0012U\u00d3\u0003ib<\u00af\u00ee\u0010 \u00a12\u00fe\u00d6J\u00c2`\u0097}R\\\u0088^-+(\u00b4\u00e7sQ\u00c0\u0083\u00149\u00a1\u00a8R\u0018[\u00e1V4\u00f1\u00eeT\u00b3\u00d4\u00c5\u0081\u0084\u00fc\u00f7\u009a\u00fb\u00e0N\u00f5kvz\u00e2\u0083\u00b8B\u0015\u00e4(C\u0004F\u00f7%\u00f24l\u00ac\u008e\u00ee\u00e6\u009d\u00c4%\u00b8\u00ed\u00e6\u00a8\u00d9\u0099\u001emq\u00d7\u00a0O*\u0011!\u00cc\u0095V\u00ab,\u00f0$\u0094\u0094\u0016";
                        var17_6 = "\u00baAN\u0083\u0084\u0095\u00a2\u00c0RJ\u00be\u0094\u00a4\u00e1I\u00f1\u00c9;m\n\u0013\u001e\u0086\u0082\u009ep\u00f5Fzm\u00f8\u00f8(V\u00bc\u0088\u00d8\u00a7\u00c8\u008d\u00dd\u00e0\u00df\u00dd\u00e6\u0093\u00adQ\u00fb\u00f6\u00b8\u00bc\u0084I\u0011\u00f7\u00aa\u00d6\u00e4\u00fd\u00d3_\u00fb\u00c5\u0012U\u00d3\u0003ib<\u00af\u00ee\u0010 \u00a12\u00fe\u00d6J\u00c2`\u0097}R\\\u0088^-+(\u00b4\u00e7sQ\u00c0\u0083\u00149\u00a1\u00a8R\u0018[\u00e1V4\u00f1\u00eeT\u00b3\u00d4\u00c5\u0081\u0084\u00fc\u00f7\u009a\u00fb\u00e0N\u00f5kvz\u00e2\u0083\u00b8B\u0015\u00e4(C\u0004F\u00f7%\u00f24l\u00ac\u008e\u00ee\u00e6\u009d\u00c4%\u00b8\u00ed\u00e6\u00a8\u00d9\u0099\u001emq\u00d7\u00a0O*\u0011!\u00cc\u0095V\u00ab,\u00f0$\u0094\u0094\u0016".length();
                        var14_7 = 32;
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
                            var18_3[var16_4++] = WorldUtil01.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\b\u00b9\u001c\u00ac\u0004\u0012u\u00172\u009c\u00de\u00a0\u00b3W\u000f\u00c1\u00c5v\u008b\u00b1`6\u00afr\u00ec\" \u00ae\u00e2\u00fe$\u00b7\u007fd\u00f0\u00ccUS\u00e2,\u0010\u00cf.\u00a9\u00e9\u00d9\u00bf\u00f3\u000e<B\u00af\u0089\u00a8K\u00c4\u00e6";
                            var17_6 = "\b\u00b9\u001c\u00ac\u0004\u0012u\u00172\u009c\u00de\u00a0\u00b3W\u000f\u00c1\u00c5v\u008b\u00b1`6\u00afr\u00ec\" \u00ae\u00e2\u00fe$\u00b7\u007fd\u00f0\u00ccUS\u00e2,\u0010\u00cf.\u00a9\u00e9\u00d9\u00bf\u00f3\u000e<B\u00af\u0089\u00a8K\u00c4\u00e6".length();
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
                            var18_3[var16_4++] = WorldUtil01.a(var19_9).intern();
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
                WorldUtil01.c = var18_3;
                WorldUtil01.d = new String[7];
                WorldUtil01.i = new HashMap<K, V>(13);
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
                var4_14 = "\u001b\u0006i\u0093 \u00c1\u0000\u0002\u00a6`\u00b1\u009f\u00ab\u009e^\u0099\u00a4\u00ba\u00e3\u0091\u00b8t\u0092S#\u00bbw\u000b\u0002\u00cf\u001b\u00c3";
                var5_15 = "\u001b\u0006i\u0093 \u00c1\u0000\u0002\u00a6`\u00b1\u009f\u00ab\u009e^\u0099\u00a4\u00ba\u00e3\u0091\u00b8t\u0092S#\u00bbw\u000b\u0002\u00cf\u001b\u00c3".length();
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
                    var4_14 = "\u00b2#\u00a3f\u00184\u00c6k\u001cb\u00f1Z\u00a3\u001d\u00d9\u00e7";
                    var5_15 = "\u00b2#\u00a3f\u00184\u00c6k\u001cb\u00f1Z\u00a3\u001d\u00d9\u00e7".length();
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
        WorldUtil01.f = var6_12;
        WorldUtil01.h = new Integer[6];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F9;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/WorldUtil01", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            WorldUtil01.d[n11] = WorldUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xDE7;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WorldUtil01", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WorldUtil01.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WorldUtil01.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WorldUtil01.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

