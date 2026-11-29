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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.AttackBlockEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.BlockStateEvent;
import su.catlean.EnumHolder28;
import su.catlean.BlockData;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder61;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.J05z9;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder148;
import su.catlean.EnumHolder154;
import su.catlean.SpeedMine;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;
import su.catlean.LambdaFn41;

public final class Nuker
extends ModuleBase {
    @NotNull
    public static final Nuker l;
    static final KProperty[] V;
    @NotNull
    private static final LambdaFn41 A;
    @NotNull
    private static final LambdaFn41 S;
    @NotNull
    private static final LambdaFn40 s;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final LambdaFn33 O;
    @NotNull
    private static final LambdaFn29 i;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting c;
    @Nullable
    private static Block t;
    @Nullable
    private static BlockData C;
    @NotNull
    private static final ReflectionUtil84 L;
    private static boolean d;
    private static ModuleBase[] K;
    private static final long b;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] k;
    private static final Integer[] m;
    private static final Map n;

    private Nuker(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1E0B5CE1D560L;
        long cfr_ignored_0 = 0x253977563DC21077L ^ l10;
        super(l11, "nuker", CategoryRegistry.m(), null, 4, null);
    }

    private final EnumHolder154 L(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x46AD74CF1AFDL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder154)((Object)A.k((short)n10, this, V[0], (short)n11, n12));
    }

    private final EnumHolder28 W(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x5221E7E0E890L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder28)((Object)S.k((short)n10, this, V[1], (short)n11, n12));
    }

    private final J05z9 S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3352AEDBD75CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)s.k((short)n10, this, V[WatermarkWidget], (short)n11, n12);
    }

    private final void N(J05z9 kq2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3211D9AFF597L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, V[WatermarkWidget], (short)n11, kq2, (short)n12);
    }

    private final int A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5412E3C8F584L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, V[3], (short)n11, n12)).intValue();
    }

    private final float K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2DF46871249EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, V[4], (short)n11, n12)).floatValue();
    }

    private final int s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x307554A16146L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, V[5], (short)n11, n12)).intValue();
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x37F4CD53B3C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, V[Nuker.c("l", (int)20718, (long)(0xBD333936FAFA7F5L ^ l10))], (short)n11, n12);
    }

    private final boolean U(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x76450C2FF086L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n11, this, V[Nuker.c("l", (int)12197, (long)(0xD05796F690E1BF5L ^ l10))], (short)n12, n13);
    }

    private final boolean I(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x7725F97984E3L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x41FEA04162449231L ^ l10;
        return (Boolean)J.k((short)n11, this, V[8], (short)n12, n13);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x17B2BFD94D2CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, V[Nuker.c("l", (int)24340, (long)(0x67E7252449056E7L ^ l10))], (short)n11, n12);
    }

    @Flow
    public final void C(@NotNull AttackBlockEvent e10) {
        block12: {
            Block block;
            block13: {
                BlockPos blockPos;
                ClientWorld clientWorld;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block10: {
                    int n11;
                    int n12;
                    int n13;
                    block11: {
                        long l12 = l11 = b ^ 0x3DA589515A28L;
                        long l13 = l12 ^ 0x10CEAA78A380L;
                        n13 = (int)(l13 >>> 48);
                        n12 = (int)(l13 << 16 >>> 32);
                        n11 = (int)(l13 << 48 >>> 48);
                        long l14 = l12 ^ 0x49F8D0A8B208L;
                        n10 = (int)(l14 >>> 56);
                        l10 = l14 << 8 >>> 8;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-1889475071021525148L, (long)l11);
                        Intrinsics.checkNotNullParameter(e10, "e");
                        callSite = callSite2;
                        try {
                            try {
                                clientWorld = Mc.i((char)n13, n12, (short)n11);
                                blockPos = e10.getPos();
                                if (callSite != null) break block10;
                                if (!clientWorld.isAir(blockPos)) break block11;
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
                    clientWorld = Mc.i((char)n13, n12, (short)n11);
                    blockPos = e10.getPos();
                }
                Block block2 = clientWorld.getBlockState(blockPos).getBlock();
                long cfr_ignored_0 = 0x4AC88E8FFD597CE2L ^ l11;
                Intrinsics.checkNotNullExpressionValue(block2, "getBlock(...)");
                Block block3 = block2;
                try {
                    try {
                        try {
                            if (this.L((byte)n10, l10) != EnumHolder154.Select) break block12;
                            block = t;
                            if (callSite != null) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (Intrinsics.areEqual(block, block3)) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    block = block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            t = block;
        }
    }

    @Flow
    public final void A(@NotNull BlockStateEvent e10) {
        block20: {
            Nuker y52;
            long l10;
            block23: {
                boolean bl2;
                block22: {
                    BlockState blockState;
                    CallSite callSite;
                    int n10;
                    int n11;
                    int n12;
                    block21: {
                        BlockPos blockPos;
                        block19: {
                            block18: {
                                long l11;
                                long l12 = l11 = b ^ 0x128DD6A546B6L;
                                l10 = l12 ^ 0x2EBD829597A3L;
                                long l13 = l12 ^ 0x575802EA3088L;
                                n12 = (int)(l13 >>> 48);
                                n11 = (int)(l13 << 16 >>> 48);
                                n10 = (int)(l13 << 32 >>> 32);
                                CallSite callSite2 = ReflectionInterop.a("A", (long)-479330688261534726L, (long)l11);
                                Intrinsics.checkNotNullParameter(e10, "e");
                                callSite = callSite2;
                                try {
                                    BlockData f12;
                                    try {
                                        if (callSite != null || (f12 = C) == null) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    blockPos = f12.x();
                                    break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            blockPos = null;
                        }
                        try {
                            try {
                                try {
                                    if (!Intrinsics.areEqual(blockPos, e10.getPos())) break block20;
                                    blockState = e10.getState();
                                    if (callSite != null) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (blockState == null) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            BlockState blockState2 = e10.getState();
                            blockState = blockState2;
                            Intrinsics.checkNotNull(blockState2);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                bl2 = blockState.isAir();
                                if (callSite != null) break block22;
                                if (!bl2) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            y52 = this;
                            if (callSite != null) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = y52.I((short)n12, (char)n11, n10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl2) break block20;
                    C = null;
                    y52 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            y52.Y(l10);
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void r(@Nullable PlayerUpdateEvent e) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [73[DOLOOP]], but top level block is 21[TRYBLOCK]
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
    public final synchronized void d(long var1Fixall) {
        block27: {
            block25: {
                block26: {
                    block22: {
                        block24: {
                            block23: {
                                block20: {
                                    block21: {
                                        block19: {
                                            EnumHolder135 = var1Fixall = Nuker.b ^ var1Fixall;
                                            var3_2 = EnumHolder135 ^ 113726926496442L;
                                            var5_3 = EnumHolder135 ^ 47758916010162L;
                                            var7_4 = EnumHolder135 ^ 76808402840850L;
                                            var9_5 = EnumHolder135 ^ 16239135564198L;
                                            Proxy = EnumHolder135 ^ 113566777368001L;
                                            var11_6 = (int)(Proxy >>> 48);
                                            var12_7 = (int)(Proxy << 16 >>> 48);
                                            var13_8 = (int)(Proxy << 32 >>> 32);
                                            var14_9 = EnumHolder135 ^ 49578618541007L;
                                            var16_10 = EnumHolder135 ^ 64964600758533L;
                                            var18_11 = ReflectionInterop.a("A", (long)3377710033459649603L, (long)var1Fixall);
                                            try {
                                                try {
                                                    if (Nuker.C == null) break block19;
                                                    ShaderManager = Mc.H((short)((short)var11_6), (short)((short)var12_7), (int)var13_8).options.attackKey.isPressed();
                                                    if (var1Fixall <= 0L || var18_11 != null) break block20;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!ShaderManager) break block21;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        return;
                                    }
                                    ShaderManager = this.Z(var14_9);
                                }
                                try {
                                    try {
                                        try {
                                            if (!ShaderManager) break block22;
                                            EnumHolder136 = SpeedMine.m;
                                            EnumHolder137 = var18_11;
                                            if (var1Fixall >= 0L) {
                                                if (EnumHolder137 != null) break block23;
                                            }
                                            ** GOTO lbl66
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                        if (EnumHolder136.N7(var3_2) == EnumHolder148.DAMAGE) break block22;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = SpeedMine.m;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var18_11;
lbl66:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 != null) break block24;
                                    if (EnumHolder136.V(var9_5)) break block22;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder136 = SpeedMine.m;
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                        }
                        v12 = Nuker.C;
                        Intrinsics.checkNotNull(v12);
                        v13 = Nuker.C;
                        Intrinsics.checkNotNull(v13);
                        EnumHolder136.a(var16_10, v12.x(), v13.Z());
                        return;
                    }
                    try {
                        try {
                            v14 = Mc.r(var5_3);
                            if (var18_11 != null) break block25;
                            if (v14.getCurrentGameMode() != GameMode.CREATIVE) break block26;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        v16 = Mc.r(var5_3);
                        v17 = Nuker.C;
                        Intrinsics.checkNotNull(v17);
                        v18 = v17.x();
                        v19 = Nuker.C;
                        Intrinsics.checkNotNull(v19);
                        v20 = v16.attackBlock(v18, v19.Z());
                        break block27;
                    }
                    catch (NumberFormatException v21) {
                        throw new NumberFormatException();
                    }
                }
                v14 = Mc.r(var5_3);
            }
            v22 = Nuker.C;
            Intrinsics.checkNotNull(v22);
            v23 = v22.x();
            v24 = Nuker.C;
            Intrinsics.checkNotNull(v24);
            v20 = v14.updateBlockBreakingProgress(v23, v24.Z());
        }
        Mc.f(var7_4).swingHand(Hand.MAIN_HAND);
    }

    @Flow
    public final void l(@NotNull Render3DEvent event) {
        BlockPos blockPos;
        long l10;
        long l11;
        long l12;
        block9: {
            BlockData f12;
            block10: {
                long l13;
                long l14 = l13 = b ^ 0x134BCE028524L;
                l12 = l14 ^ 0x2283C3D7A8A6L;
                l11 = l14 ^ 0x660C60397FEDL;
                long l15 = l14 ^ 0x569E1A4DF31AL;
                int n10 = (int)(l15 >>> 48);
                int n11 = (int)(l15 << 16 >>> 48);
                int n12 = (int)(l15 << 32 >>> 32);
                l10 = l14 ^ 0x62A02EE0F22L;
                long cfr_ignored_0 = 0x33796A5BF265A9ADL ^ l13;
                Intrinsics.checkNotNullParameter(event, "event");
                blockPos = null;
                CallSite callSite = ReflectionInterop.a("A", (long)4236500221017557096L, (long)l13);
                try {
                    try {
                        try {
                            if (this.I((short)n10, (char)n11, n12)) break block9;
                            f12 = C;
                            if (callSite != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (f12 == null) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    BlockData f13 = C;
                    f12 = f13;
                    Intrinsics.checkNotNull(f13);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            blockPos = f12.x();
        }
        try {
            if (blockPos != null) {
                ProjectionUtil.B(ProjectionUtil.A, new Box(blockPos), RenderUtil.E.e(l12, ColorPalette.I.O(), 1.0f), null, 4, null, l10);
                ProjectionUtil.Y(ProjectionUtil.A, new Box(blockPos), RenderUtil.E.e(l12, ColorPalette.I.O(), 0.5f), null, 4, null, l11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    private final BlockData e(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [44[DOLOOP], 46[DOLOOP]], but top level block is 5[TRYBLOCK]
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
     * Enabled aggressive block sorting
     */
    private final boolean y(long l10, BlockPos blockPos) {
        char c10;
        long l11 = (l10 = b ^ l10) ^ 0x6FB03A98829BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Iterator iterator2 = EnumHolder61.O.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)-4261457404502313345L, (long)l10);
        block0: while (true) {
            if (!iterator2.hasNext()) {
                return false;
            }
            Direction direction = (Direction)iterator2.next();
            c10 = (char)n10;
            block1: while (true) {
                boolean bl2 = Intrinsics.areEqual(Mc.i(c10, n11, (short)n12).getBlockState(blockPos.offset(direction)).getBlock(), Blocks.LAVA);
                do {
                    if (!bl2) continue block0;
                    c10 = '\u0001';
                    if (l10 <= 0L) continue block1;
                } while (callSite != null);
                break;
            }
            break;
        }
        return c10 != 0;
    }

    private final void Y(long l10) {
        block10: {
            BlockData f12;
            block11: {
                long l11 = l10 = b ^ l10;
                long l12 = l11 ^ 0x6F7A244BA3CCL;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 48);
                int n12 = (int)(l12 << 32 >>> 32);
                long l13 = l11 ^ 0x74C506E38722L;
                int n13 = (int)(l13 >>> 56);
                long l14 = l13 << 8 >>> 8;
                long l15 = l11 ^ 0x77EEE421E1AEL;
                CallSite callSite = ReflectionInterop.a("A", (long)-3392053488924663218L, (long)l10);
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (t == null && this.L((byte)n13, l14) == EnumHolder154.Select) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.attackKey.isPressed()) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f12 = C;
                            if (callSite != null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (f12 != null) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f12 = this.e(l15);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            C = f12;
        }
    }

    /*
     * Exception decompiling
     */
    private final boolean p(Block var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[TRYBLOCK]], but top level block is 19[SWITCH]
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

    private static final Unit C() {
        return Unit.INSTANCE;
    }

    private static final Packet G(BlockPos blockPos, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, blockPos, Direction.UP, n10);
    }

    private static final Packet E(BlockPos blockPos, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, blockPos, Direction.UP, n10);
    }

    public static final EnumHolder28 o(long a10, Nuker $this) {
        long l10 = (a10 = b ^ a10) ^ 0x7D5C845D8D3BL;
        int n10 = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        return $this.W((short)n10, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Nuker.b = KeyCombiner.a(8539502702736051525L, 1288828185414798435L, MethodHandles.lookup().lookupClass()).a(258194077297790L);
                        EnumHolder135 = var20 = Nuker.b ^ 82295452548495L;
                        var22Fixall = EnumHolder135 ^ 33984863645182L;
                        var24_2 = EnumHolder135 ^ 2250895913875L;
                        var26_3 = EnumHolder135 ^ 12793289761995L;
                        var28_4 = EnumHolder135 ^ 120481277681455L;
                        var30_5 = EnumHolder135 ^ 63292022858552L;
                        Proxy = EnumHolder135 ^ 42906800519155L;
                        var32_6 = (int)(Proxy >>> 56);
                        var33_7 = (int)(Proxy << 8 >>> 32);
                        var34_8 = (int)(Proxy << 40 >>> 40);
                        ShaderManager = EnumHolder135 ^ 108419114602506L;
                        var35_9 = (int)(ShaderManager >>> 32);
                        var36_10 = (int)(ShaderManager << 32 >>> 48);
                        var37_11 = (int)(ShaderManager << 48 >>> 48);
                        Nuker.g = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)-9056746562020050688L, (long)var20);
                        var11_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_13] = (byte)(var20 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_14 = new String[46];
                        var16_15 = 0;
                        var15_16 = "\u00d00\u0091'\u00b4\u00f2\u00ebRg\u00c8\u009e\u00a3)k\u0088&\u0015)\u00b7X\u00e1=\u00aai8_u\u0013K\u001e(;\u00b1\u00c9\u0004\u00c2\u00f0\u001e\u00c7\u0003\u00d0GM\u0013\u008ay\u0012k\u00a1\u00ba\u0087J\u00f5|]x\u00e9\u00ac\u008aP3\u0013J\u0005\u0015Q*!\u008a\u009d\u0016 X\u00a0/t\u0083\u00b3\u0090\u00e9\u00f0\u0010\u0011\u00c9\u0098\u00bc\u00a7\u0093\u0005\u00e4J\u0088\u00da\u00d2\u00fb\u00e7\u00f1\u00f3\u0010\u00f2s\u00a8\u0012C\u001e\u00fe\u0019\u00bc\u00fd\u00d8\u00935\u0013^| \u0082\u00df\u00a5O\u00ef\u00d5\u00fdf\u008a\u00cb?\u00beB#\"\u000b\u00e5b\u00acb\u00a9\u00de\u00e9\u00c3\u00aa\u00ee\u001f,L\u00ef\u00ba\u00d9\u0018\u00de\u00ffk\u00abM'\u000e.\u00e6u\b+\u00d9\u0001\nZ\u0084`Z\u00d7\u00b1\u00fe\u00bd\u0018(s\u00b7\u008dT\u008c\u001doQ\u00eaj\u000f?r\u00fa\u0086\u00d4k\u0092\u00eb\u00bf\u00db\u00be\u00faDc3a\u00b7\u0016\u00b9\u0091\u00e1\u008f\u0091\u00d8\u00eee\u00c2\u00d8\u00a3\u0010W,V\u00ff\u00ed\u0006\u00df\u0092\u0005\u00181'F\u00d5G\n(\u00edn\u008e\u00c8\u00ed\u00e5\u0094r\u00f3\u00ef\u001f8\u00c0 5DD\u000e\u001bM\u00e5x\u0092Z\u00c1\u00c7\u000e\u00c1B\nS\u00939kLgyy\u0012+ 4\u00da\u009d\u00c3\u00f2F\u00dad\u0013\u001dV\u0015\u00bd\u00ed\u00c9\u0001\u001dkC\u00cdl\u0002k\u000f\u00cf\u00a7\u00ec6\u00d2\u00865\u001d\u0010#\u00a6\u009e\u00bdS\u009d~\u00a1\\`\u00d6\u0010\u000b\u00c2^\u00f9\u0010*.b\u00d3#\u009e\u00b6\u009b?\u00c9\u00d7\u0017\n\u00ac\u0002\u00b6 \u0089\f{M\u00891H\u00e5G\u001f=LY\u00eb\u00cf\u00c4\u00ab\u0083\u00b0C\u00b1\u008f\u00a5W\u00b3\u00bcl\u0090\u00db_\u009e\u00f1 \u0094\u00c7\u00cbK\u009dh+mj\u00c5\u00eb\u00cc\u001a\u008f\u00bco\u00fd\u00e5\u00a9`(\u00b5\u0081\u00b1\u0088\u00ab\u00957 \u008f}\f\u0018(\u00de\u00cbZ\u0092__Yo\u00d8\u00b1\u00ed\u00b3\u00d1\u00a7A\u001a\u00d5\u0088\u00aae\u00a3\u00b3\u00b3(~\u0010\u0003\u00bc\u0082[\u0096\u00d7\u00ad%\u00a77\u00c1o\u0099\u009c?jV\u00b7\u00ce\u00ac\u00de\u00f2\u00fc\u00d6\u00bf\u00bf\u00e1\u00da\u0082\u00f5\u00dc8\u00a1Sr\u00a5\r\u00d0\u0010\u009e.:\u00fc\u008e\u00bb(~\u000293\u00e8\u00a0\u0094\u00aa-\u0010\u008f\u00c3*/\u00c7\u00a2_!Oy\u0093\u00ff\u008akN1(\u0000W\u001f\u00b5\u00f5\u0005U~BY/\u00a4~\r@*C\u00f2\u00a3d\u00f2\u00db\u0082G\u00be\u00c4\u0099`z\u00ad\u00a2\u00e9\u008b\u001c\u000er\u001c\u00b4\u00fc| \u00fcRj6\u00e7\u0082\u00aa\u001d\u00d6\u00ff\u009a\u00936\u00daA\u00d7DCqPG\u0019\u00aa\u00bd\u0010\u00c9\u00b9\u00b1\u001a\u008eN\u00ca\u0010_\u008f\u00b7?\u00c5\u00fbbH\u00c8\u00fc\u00c5L\u00b47\u0001\u00eb\u0018\u00ad\u00da\u0083\u00fb\u00fc{\u00c5K/\u00afl\u001d\u0084\u0014\r\u00e4~\u00ac\"*\u00fdhU\u00ad\u0018]s0\u009e\u00ffi\u00a0\u0017\u009d\u00ab/\u001a\u00b9\u0094\u00d7\u00e3>\\\u008e\u0097\u00c79\u00f6c\u0018K\u00c3\u00bc_\u0013\u00e9D\u00ddm\u00cd\u0096\u00e0\u0098zN\u0089R\u008e\u008b\u00c7\u00e7\u00de?F\u0010\u00bc\u001b\u00b3m\u00b4\u00bcjIy\u00caY.\u00adVmU \u00aea\u00c9\u000b\u001e\u00a9\u00890\u00d0Ey!!]\u00d2\u000f[\u00b4\u00c8O\u0082\u00a2HP\u00ba\u00c5J\u008fy m\u00e0(s+L\u0097R?\u00a0\u00c6\u00d4|\u00b8\u00b3\u00f6\u00b7\u00eb\u001c*\u0010\u00b5:\u009aK\u009eJ\u00c4\u00fc\u0085F\u009c\u00b0\u008d\u00bf\u00f4|I\u0001\u0080\niN\u0018\n\u00be\u0086\u00ac\u0018\u00a0\u00f3,\u009e#\u0082Q\u001c\u00da\u00c0\u00fd\u00a8\u00fd\u00e3\u00ad\u001b\u0099\u00ba\"\u0018\u00be\u00a4X\u00cc\u0082\u0092\u0014s\u00d4\u00de\u009aZ\u0011\u00e4\u008f\\L9\bJ5\\\u00aa\u00ee\u0010\u00f3\u00ba\u00e3\u00dc\u008e^W\rD2\u00b6c\u009c\u009c\u0018\u00f2\u0018\u0088\u0001@\u000f\u00a2\u0091\u00e4\u00e4\u00cf;x6\u0080\u00c7\u00e0T\u00b8\u00af\u00cf\u00c9] \u0007: \u0097S1 y\u00aa\u00c0\u0097\u00ff\u00f9\u001e]\u00e0\u00c5\u00b5\n\u00bfJ\u00d0\u00f2\u008a\u00e7;\u008cS\u0090J\u00edg\u00c8\u000f\u00f5\u0018\u00a6\u009c\u00f3^\u00df\u0006X\u00b9\u0007\u000e\"If\u0000+\u00f6|\u0000\u000064kQ\u001a\u0018\u009aVr\u008d\u00eaK\u0007\u00cd\u00c2)\u00a0\u00bf/\u00b8\u00d6\u0000\u00e2\u008c;&\u00e3d\u00f9\u007f\u0018\u00a2\u0005\u00eb\u0015\u001b\u0084t`\f\u00c0\u00fe\u00ad\u0013\u0000\n\u0082\u0019\u008c\u0013fn+\u0091\u009a\u0010\u00fb\u00100ew\u00d8U\u0018vszCq\u00fe\u00c7G8/H9wg\u00a5C\u00d4<\u00ebc~\u0081\u00fe\u0095\u008d\u009f\u00aa\u00f5mY\u00e4\u0012\u00f8^S.\u00db\u00ab4\u00d5f\u00dd\u00a2\u00b2\r\u00a4)\u00b7\u00a31\u00b9\u00ef\u00b7\u0016\u0018\u0089\u00e7\"\u00e5g\u0083\u0080\u0003y\u00a8\u0010zWR\u00c4\u00f6\u00a0I\u00a89k\u00f8\u00b7\u007f`\u00c4\u00f1\u0010\u00ea\u009c<\u00fa\u00a31@]\u0018\u0084\"6\u00a3\u0018\u00f8\u00d7 \u00c7\u00f5\u00e4\u0003a\u00e9@\u000e\u008dk\u00f0\u00b3\u008bs\u00af#A\u00d3\u008b\u00e0\u00ad$\u008b\u009b( \u0089\u00fcD\u00f2\u0016\u00fe\u0018\u00d0\u00b4a\u00d7\u00c5\u00e2\u00ad\u00af\u009e\u0098\u00eb\u008a\u0017\u00b5\u009c\u00e497\u009d\u0010\u0015\u00fb\u008e\u00a8\u0018\u0083\u001b\u00bf\u00a2KR\u00cc\u001b\u0014\u00ec\u00f1\u0016\u0000-\\+\u00cc\u0004\u00b7C\u001c\u0014`\u00e58?3\u009e\u00c1\u008dbI|<7=_\u008c~u\u00da\u00af\u00f0]\u0012y\u00f8\u0092j\u00aa \u008b\u00e1\u00af/\u009d\u0004mMxr\u00d4[\u0003k4\u001a\u00c4D0i\u001bT\u00c4\u0090\u00a8t\u001d0m\u00ab CkGH\u00a8\u0018n\u00b5\u00aaF\u0019c\"\u00d1\u0085tV!\u00b4Cf_\u0000\u001f\u0082b\u0097\u009d\u0094\u00d8^\u00e6";
                        var17_17 = "\u00d00\u0091'\u00b4\u00f2\u00ebRg\u00c8\u009e\u00a3)k\u0088&\u0015)\u00b7X\u00e1=\u00aai8_u\u0013K\u001e(;\u00b1\u00c9\u0004\u00c2\u00f0\u001e\u00c7\u0003\u00d0GM\u0013\u008ay\u0012k\u00a1\u00ba\u0087J\u00f5|]x\u00e9\u00ac\u008aP3\u0013J\u0005\u0015Q*!\u008a\u009d\u0016 X\u00a0/t\u0083\u00b3\u0090\u00e9\u00f0\u0010\u0011\u00c9\u0098\u00bc\u00a7\u0093\u0005\u00e4J\u0088\u00da\u00d2\u00fb\u00e7\u00f1\u00f3\u0010\u00f2s\u00a8\u0012C\u001e\u00fe\u0019\u00bc\u00fd\u00d8\u00935\u0013^| \u0082\u00df\u00a5O\u00ef\u00d5\u00fdf\u008a\u00cb?\u00beB#\"\u000b\u00e5b\u00acb\u00a9\u00de\u00e9\u00c3\u00aa\u00ee\u001f,L\u00ef\u00ba\u00d9\u0018\u00de\u00ffk\u00abM'\u000e.\u00e6u\b+\u00d9\u0001\nZ\u0084`Z\u00d7\u00b1\u00fe\u00bd\u0018(s\u00b7\u008dT\u008c\u001doQ\u00eaj\u000f?r\u00fa\u0086\u00d4k\u0092\u00eb\u00bf\u00db\u00be\u00faDc3a\u00b7\u0016\u00b9\u0091\u00e1\u008f\u0091\u00d8\u00eee\u00c2\u00d8\u00a3\u0010W,V\u00ff\u00ed\u0006\u00df\u0092\u0005\u00181'F\u00d5G\n(\u00edn\u008e\u00c8\u00ed\u00e5\u0094r\u00f3\u00ef\u001f8\u00c0 5DD\u000e\u001bM\u00e5x\u0092Z\u00c1\u00c7\u000e\u00c1B\nS\u00939kLgyy\u0012+ 4\u00da\u009d\u00c3\u00f2F\u00dad\u0013\u001dV\u0015\u00bd\u00ed\u00c9\u0001\u001dkC\u00cdl\u0002k\u000f\u00cf\u00a7\u00ec6\u00d2\u00865\u001d\u0010#\u00a6\u009e\u00bdS\u009d~\u00a1\\`\u00d6\u0010\u000b\u00c2^\u00f9\u0010*.b\u00d3#\u009e\u00b6\u009b?\u00c9\u00d7\u0017\n\u00ac\u0002\u00b6 \u0089\f{M\u00891H\u00e5G\u001f=LY\u00eb\u00cf\u00c4\u00ab\u0083\u00b0C\u00b1\u008f\u00a5W\u00b3\u00bcl\u0090\u00db_\u009e\u00f1 \u0094\u00c7\u00cbK\u009dh+mj\u00c5\u00eb\u00cc\u001a\u008f\u00bco\u00fd\u00e5\u00a9`(\u00b5\u0081\u00b1\u0088\u00ab\u00957 \u008f}\f\u0018(\u00de\u00cbZ\u0092__Yo\u00d8\u00b1\u00ed\u00b3\u00d1\u00a7A\u001a\u00d5\u0088\u00aae\u00a3\u00b3\u00b3(~\u0010\u0003\u00bc\u0082[\u0096\u00d7\u00ad%\u00a77\u00c1o\u0099\u009c?jV\u00b7\u00ce\u00ac\u00de\u00f2\u00fc\u00d6\u00bf\u00bf\u00e1\u00da\u0082\u00f5\u00dc8\u00a1Sr\u00a5\r\u00d0\u0010\u009e.:\u00fc\u008e\u00bb(~\u000293\u00e8\u00a0\u0094\u00aa-\u0010\u008f\u00c3*/\u00c7\u00a2_!Oy\u0093\u00ff\u008akN1(\u0000W\u001f\u00b5\u00f5\u0005U~BY/\u00a4~\r@*C\u00f2\u00a3d\u00f2\u00db\u0082G\u00be\u00c4\u0099`z\u00ad\u00a2\u00e9\u008b\u001c\u000er\u001c\u00b4\u00fc| \u00fcRj6\u00e7\u0082\u00aa\u001d\u00d6\u00ff\u009a\u00936\u00daA\u00d7DCqPG\u0019\u00aa\u00bd\u0010\u00c9\u00b9\u00b1\u001a\u008eN\u00ca\u0010_\u008f\u00b7?\u00c5\u00fbbH\u00c8\u00fc\u00c5L\u00b47\u0001\u00eb\u0018\u00ad\u00da\u0083\u00fb\u00fc{\u00c5K/\u00afl\u001d\u0084\u0014\r\u00e4~\u00ac\"*\u00fdhU\u00ad\u0018]s0\u009e\u00ffi\u00a0\u0017\u009d\u00ab/\u001a\u00b9\u0094\u00d7\u00e3>\\\u008e\u0097\u00c79\u00f6c\u0018K\u00c3\u00bc_\u0013\u00e9D\u00ddm\u00cd\u0096\u00e0\u0098zN\u0089R\u008e\u008b\u00c7\u00e7\u00de?F\u0010\u00bc\u001b\u00b3m\u00b4\u00bcjIy\u00caY.\u00adVmU \u00aea\u00c9\u000b\u001e\u00a9\u00890\u00d0Ey!!]\u00d2\u000f[\u00b4\u00c8O\u0082\u00a2HP\u00ba\u00c5J\u008fy m\u00e0(s+L\u0097R?\u00a0\u00c6\u00d4|\u00b8\u00b3\u00f6\u00b7\u00eb\u001c*\u0010\u00b5:\u009aK\u009eJ\u00c4\u00fc\u0085F\u009c\u00b0\u008d\u00bf\u00f4|I\u0001\u0080\niN\u0018\n\u00be\u0086\u00ac\u0018\u00a0\u00f3,\u009e#\u0082Q\u001c\u00da\u00c0\u00fd\u00a8\u00fd\u00e3\u00ad\u001b\u0099\u00ba\"\u0018\u00be\u00a4X\u00cc\u0082\u0092\u0014s\u00d4\u00de\u009aZ\u0011\u00e4\u008f\\L9\bJ5\\\u00aa\u00ee\u0010\u00f3\u00ba\u00e3\u00dc\u008e^W\rD2\u00b6c\u009c\u009c\u0018\u00f2\u0018\u0088\u0001@\u000f\u00a2\u0091\u00e4\u00e4\u00cf;x6\u0080\u00c7\u00e0T\u00b8\u00af\u00cf\u00c9] \u0007: \u0097S1 y\u00aa\u00c0\u0097\u00ff\u00f9\u001e]\u00e0\u00c5\u00b5\n\u00bfJ\u00d0\u00f2\u008a\u00e7;\u008cS\u0090J\u00edg\u00c8\u000f\u00f5\u0018\u00a6\u009c\u00f3^\u00df\u0006X\u00b9\u0007\u000e\"If\u0000+\u00f6|\u0000\u000064kQ\u001a\u0018\u009aVr\u008d\u00eaK\u0007\u00cd\u00c2)\u00a0\u00bf/\u00b8\u00d6\u0000\u00e2\u008c;&\u00e3d\u00f9\u007f\u0018\u00a2\u0005\u00eb\u0015\u001b\u0084t`\f\u00c0\u00fe\u00ad\u0013\u0000\n\u0082\u0019\u008c\u0013fn+\u0091\u009a\u0010\u00fb\u00100ew\u00d8U\u0018vszCq\u00fe\u00c7G8/H9wg\u00a5C\u00d4<\u00ebc~\u0081\u00fe\u0095\u008d\u009f\u00aa\u00f5mY\u00e4\u0012\u00f8^S.\u00db\u00ab4\u00d5f\u00dd\u00a2\u00b2\r\u00a4)\u00b7\u00a31\u00b9\u00ef\u00b7\u0016\u0018\u0089\u00e7\"\u00e5g\u0083\u0080\u0003y\u00a8\u0010zWR\u00c4\u00f6\u00a0I\u00a89k\u00f8\u00b7\u007f`\u00c4\u00f1\u0010\u00ea\u009c<\u00fa\u00a31@]\u0018\u0084\"6\u00a3\u0018\u00f8\u00d7 \u00c7\u00f5\u00e4\u0003a\u00e9@\u000e\u008dk\u00f0\u00b3\u008bs\u00af#A\u00d3\u008b\u00e0\u00ad$\u008b\u009b( \u0089\u00fcD\u00f2\u0016\u00fe\u0018\u00d0\u00b4a\u00d7\u00c5\u00e2\u00ad\u00af\u009e\u0098\u00eb\u008a\u0017\u00b5\u009c\u00e497\u009d\u0010\u0015\u00fb\u008e\u00a8\u0018\u0083\u001b\u00bf\u00a2KR\u00cc\u001b\u0014\u00ec\u00f1\u0016\u0000-\\+\u00cc\u0004\u00b7C\u001c\u0014`\u00e58?3\u009e\u00c1\u008dbI|<7=_\u008c~u\u00da\u00af\u00f0]\u0012y\u00f8\u0092j\u00aa \u008b\u00e1\u00af/\u009d\u0004mMxr\u00d4[\u0003k4\u001a\u00c4D0i\u001bT\u00c4\u0090\u00a8t\u001d0m\u00ab CkGH\u00a8\u0018n\u00b5\u00aaF\u0019c\"\u00d1\u0085tV!\u00b4Cf_\u0000\u001f\u0082b\u0097\u009d\u0094\u00d8^\u00e6".length();
                        var14_18 = 24;
                        var13_19 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_19;
                            ReflectionUtil157 = var15_16.substring(EnumHolder137, EnumHolder137 + var14_18);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = Nuker.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            var15_16 = "\u009d\u0003(u\u00f0\u0007\u0007:oM\u00fd\u009d\u00f1\u00daU\u0084\u0095P\u0095\u00e1\u00c8\u00b4\u00a3\u00b9 \u00e3A\r\u00b5tx+h>\u00f1E\u00d4=K\u00fa\u00b9a\u00dcX\u00d4\u00fc9C\u0010D\u0018C\u00a5\u001fD\u00c18";
                            var17_17 = "\u009d\u0003(u\u00f0\u0007\u0007:oM\u00fd\u009d\u00f1\u00daU\u0084\u0095P\u0095\u00e1\u00c8\u00b4\u00a3\u00b9 \u00e3A\r\u00b5tx+h>\u00f1E\u00d4=K\u00fa\u00b9a\u00dcX\u00d4\u00fc9C\u0010D\u0018C\u00a5\u001fD\u00c18".length();
                            var14_18 = 24;
                            var13_19 = -1;
lbl51:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_19;
                                ReflectionUtil157 = var15_16.substring(ItemUtil10, ItemUtil10 + var14_18);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl56:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = Nuker.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_20 = var11_12.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl68:
                        // 1 sources

                        ** continue;
                    }
                }
                Nuker.e = var18_14;
                Nuker.f = new String[46];
                Nuker.n = new HashMap<K, V>(13);
                var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                    v12 = v12;
                    v12[var1_22] = (byte)(var20 << var1_22 * 8 >>> 56);
                }
                var0_21.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_23 = new long[17];
                var3_24 = 0;
                var4_25 = "\u00d6\u00b1\u00e3\u00b4\u001cB\u00ce\u00f0K\u0085\u00e1H\u00ddOP\u00d4-p2k\u00ea%*\u00ed\u00ad\u00c3,\u00d4\u0081\u000b\u00ba\u00cb/\u00df&|&S\r\u00a9\u00b8:G2D\u00a3\u00e8\u009f\u0080\u0094\u0082\u00b5OUE9\u00a88\u00b8\u00e4Kdg\u0002LF\u0002\u0011\u00f7\u00da\u001e\u00e5w\u008af\u00aa\u00db\u00f8\u00fa\u0090\u0091\u00ead\u0099\u009eD;\u00d4\u00cd\u00a9\u009f\u00e7F\u009c\u001b\u0006:\u0082\u00be\u00d2]\u00f6C_\u00c1!H\u00ad/\u009f\u008f\u0013\u00d9\u0096\u00eb\u00da\u00dbF!\u00ba";
                var5_26 = "\u00d6\u00b1\u00e3\u00b4\u001cB\u00ce\u00f0K\u0085\u00e1H\u00ddOP\u00d4-p2k\u00ea%*\u00ed\u00ad\u00c3,\u00d4\u0081\u000b\u00ba\u00cb/\u00df&|&S\r\u00a9\u00b8:G2D\u00a3\u00e8\u009f\u0080\u0094\u0082\u00b5OUE9\u00a88\u00b8\u00e4Kdg\u0002LF\u0002\u0011\u00f7\u00da\u001e\u00e5w\u008af\u00aa\u00db\u00f8\u00fa\u0090\u0091\u00ead\u0099\u009eD;\u00d4\u00cd\u00a9\u009f\u00e7F\u009c\u001b\u0006:\u0082\u00be\u00d2]\u00f6C_\u00c1!H\u00ad/\u009f\u008f\u0013\u00d9\u0096\u00eb\u00da\u00dbF!\u00ba".length();
                var2_27 = 0;
                while (true) {
                    var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                    v13 = var6_23;
                    v14 = var3_24++;
                    v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    var4_25 = "\u0002\\\u00d8\u00c3\u00a6\u00b0\u00b7\u0010\u00b4\u008ey\u0086\u00e2)\u001f\u0095";
                    var5_26 = "\u0002\\\u00d8\u00c3\u00a6\u00b0\u00b7\u0010\u00b4\u008ey\u0086\u00e2)\u001f\u0095".length();
                    var2_27 = 0;
                    while (true) {
                        var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                        v13 = var6_23;
                        v14 = var3_24++;
                        v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl108:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    break block21;
                    break;
                }
            }
            var8_29 = v15;
            var10_30 = var0_21.doFinal(new byte[]{(byte)(var8_29 >>> 56), (byte)(var8_29 >>> 48), (byte)(var8_29 >>> 40), (byte)(var8_29 >>> 32), (byte)(var8_29 >>> 24), (byte)(var8_29 >>> 16), (byte)(var8_29 >>> 8), (byte)var8_29});
            v17 = ((long)var10_30[0] & 255L) << 56 | ((long)var10_30[1] & 255L) << 48 | ((long)var10_30[WatermarkWidget] & 255L) << 40 | ((long)var10_30[3] & 255L) << 32 | ((long)var10_30[4] & 255L) << 24 | ((long)var10_30[5] & 255L) << 16 | ((long)var10_30[6] & 255L) << 8 | (long)var10_30[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl121:
                // 1 sources

                ** continue;
            }
        }
        Nuker.k = var6_23;
        Nuker.m = new Integer[17];
        2171230014305708963L ^ var20;
        var38_31 = new KProperty[10];
        6208568547727369562L ^ var20;
        8016000866811256198L ^ var20;
        var38_31[0] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "filter", "getFilter()Lsu/catlean/EnumHolder154;", 0));
        5652108668730589922L ^ var20;
        4647302765140782987L ^ var20;
        var38_31[1] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "sort", "getSort()Lsu/catlean/EnumHolder28;", 0));
        1299854817435438263L ^ var20;
        3991453157312130111L ^ var20;
        var38_31[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Nuker.class, "selectedBlocks", "getSelectedBlocks()Lsu/catlean/J05z9;", 0));
        8371402998381112931L ^ var20;
        6064963461424775410L ^ var20;
        var38_31[3] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "delay", "getDelay()I", 0));
        7535196890327263412L ^ var20;
        448279946272067501L ^ var20;
        var38_31[4] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "range", "getRange()F", 0));
        3657933587633255520L ^ var20;
        8071279494058558381L ^ var20;
        var38_31[5] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "yawAngle", "getYawAngle()I", 0));
        4353389950567840370L ^ var20;
        6072904516322091412L ^ var20;
        3641284772541244291L ^ var20;
        var38_31[6] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "ignoreWalls", "getIgnoreWalls()Z", 0));
        8771990877586061268L ^ var20;
        2311737721283854876L ^ var20;
        9210353748686320184L ^ var20;
        var38_31[7] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "flatten", "getFlatten()Z", 0));
        213632579672948993L ^ var20;
        1964728345316219791L ^ var20;
        8364688080374948558L ^ var20;
        var38_31[8] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "creative", "getCreative()Z", 0));
        2833882958406480797L ^ var20;
        8617189948493388638L ^ var20;
        6779162250276981762L ^ var20;
        var38_31[9] = Reflection.property1(new PropertyReference1Impl(Nuker.class, "avoidLava", "getAvoidLava()Z", 0));
        Nuker.V = var38_31;
        Nuker.l = new Nuker(var24_2);
        1920150723483538321L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.A = SettingFactory.M((ModuleApi)Nuker.l, "filter", EnumHolder154.Select, null, null, 12, null, var26_3);
        2813055803370530093L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.S = SettingFactory.M((ModuleApi)Nuker.l, "sort", EnumHolder28.FOV, null, null, 12, null, var26_3);
        7663770273743179651L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.s = SettingFactory.K(Nuker.l, var35_9, "blocks", new J05z9(null, (byte)var32_6, 1, var33_7, null, var34_8), null, (short)var36_10, null, (char)var37_11, 12, null);
        5141868577008515827L ^ var20;
        88898042290923066L ^ var20;
        881145910312653527L ^ var20;
        7259588217051941066L ^ var20;
        Nuker.v = SettingFactory.o(Nuker.l, "delay", 25, new IntRange(0, 1000), var22Fixall, null, null, 24, null);
        843917544199950433L ^ var20;
        6270834566394016779L ^ var20;
        Nuker.O = SettingFactory.g(Nuker.l, "range", 4.2f, RangesKt.rangeTo(3.0f, 7.0f), null, null, 24, var28_4, null);
        4368905501946813217L ^ var20;
        5255281818144669657L ^ var20;
        2512145264020483817L ^ var20;
        6270834566394016779L ^ var20;
        Nuker.i = SettingFactory.o(Nuker.l, "degrees-per-tick", 35, new IntRange(5, 180), var22Fixall, null, null, 24, null);
        2729142428347141238L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.o = SettingFactory.R(Nuker.l, "ignore-walls", false, null, null, 12, var30_5, null);
        3832278543494358293L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.r = SettingFactory.R(Nuker.l, "flatten", false, null, null, 12, var30_5, null);
        230313367054372024L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.J = SettingFactory.R(Nuker.l, "creative", false, null, null, 12, var30_5, null);
        2726189271114924325L ^ var20;
        2539881049055851829L ^ var20;
        Nuker.c = SettingFactory.R(Nuker.l, "avoid-lava", false, null, null, 12, var30_5, null);
        Nuker.L = new ReflectionUtil84();
    }

    public static void f(ModuleBase[] k9Array) {
        K = k9Array;
    }

    public static ModuleBase[] h() {
        return K;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5BB9;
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
                throw new RuntimeException("su/catlean/Nuker", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            Nuker.f[n11] = Nuker.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Nuker.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Nuker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x360D;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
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
                throw new RuntimeException("su/catlean/Nuker", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Nuker.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Nuker.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Nuker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Nuker.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Nuker.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

