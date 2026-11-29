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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.AirBlock;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.EnumHolder69;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Internal39;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AntiKnockBack
extends ModuleBase {
    @NotNull
    public static final AntiKnockBack Y;
    static final KProperty[] W;
    @NotNull
    private static final LambdaFn41 v;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final LambdaFn33 f;
    @NotNull
    private static final LambdaFn33 s;
    private static boolean N;
    private static boolean n;
    private static int V;
    private static String[] m;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map i;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map q;
    private static final long[] r;
    private static final Long[] t;
    private static final Map u;

    private AntiKnockBack(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6561D0BCC94AL;
        long cfr_ignored_0 = 0x684897FB72BB104L ^ l10;
        super(l11, "anti-knock-back", CategoryRegistry.E(), null, 4, null);
    }

    private final EnumHolder69 s(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x3BC5EEBE96D0L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (EnumHolder69)((Object)v.k((short)n11, this, W[0], (short)n12, n13));
    }

    private final boolean i(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x3EEE8D5B125AL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n12, this, W[1], (short)n13, n14);
    }

    private final void n(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x40EC1580E3FCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        O.P(this, n10, W[1], (short)n11, bl2, (short)n12);
    }

    private final boolean P(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x30A9B3A016C9L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n12, this, W[WatermarkWidget], (short)n13, n14);
    }

    private final void Z(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x2D0C6A475C2DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, W[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6452A4F36750L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, W[3], (short)n11, n12);
    }

    private final void m(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x20DAC81CFD10L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, W[3], (short)n11, bl2, (short)n12);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76CD68274A0AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, W[4], (short)n11, n12);
    }

    private final void B(boolean bl2, long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x3A0E52987622L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        X.P(this, n10, W[4], (short)n11, bl2, (short)n12);
    }

    private final boolean c(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x97327DB58A4L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)o.k((short)n11, this, W[5], (short)n12, n13);
    }

    private final void P(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x22848CCC5BA7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, W[5], (short)n11, bl2, (short)n12);
    }

    private final boolean G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3CB0E2CF4E78L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, W[AntiKnockBack.c("b", (int)11221, (long)(0x1682D7E9C7F10984L ^ l10))], (short)n11, n12);
    }

    private final void k(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x14FC2EB7AF72L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        w.P(this, n10, W[AntiKnockBack.c("b", (int)4512, (long)(0x59F95BD8D481E2EDL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x10847E26B7C9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3D73036199C98D31L ^ l10;
        return (Boolean)g.k((short)n10, this, W[7], (short)n11, n12);
    }

    private final void H(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5E019A5D21D0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        g.P(this, n10, W[AntiKnockBack.c("b", (int)2201, (long)(0xF28A1352CE87578L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean C(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0xEFB069B5CB8L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n12, this, W[AntiKnockBack.c("b", (int)25169, (long)(0xEEFE4DAB75352CDL ^ l10))], (short)n13, n14);
    }

    private final void w(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5354ACFB49E1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        d.P(this, n10, W[AntiKnockBack.c("b", (int)29399, (long)(0x7ECE05D5A41DE70AL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final float I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1750C02CAE82L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n10, this, W[AntiKnockBack.c("b", (int)13145, (long)(0x386C116F12FC71FAL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void m(short s10, short s11, float f10, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x50F8E1970FAFL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        f.P(this, n11, W[AntiKnockBack.c("b", (int)14796, (long)(0x6B4A71786E2DEA5AL ^ l10))], (short)n12, Float.valueOf(f10), (short)n13);
    }

    private final float T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5232306F5EF5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, W[AntiKnockBack.c("b", (int)6435, (long)(0x7DC06D8F79E2ABFEL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void J(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x5176D774E82BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, W[AntiKnockBack.c("b", (int)20730, (long)(0x2E70770F4B9BE4ECL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void D(ReceivePacket var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [11[TRYBLOCK]], but top level block is 39[SWITCH]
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
    private final boolean b(char var1Fixall, char var2_2, int var3_3) {
        block56: {
            block57: {
                block54: {
                    block55: {
                        block52: {
                            block50: {
                                block51: {
                                    block46: {
                                        block47: {
                                            block48: {
                                                block49: {
                                                    EnumHolder135 = var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 48 >>> 16 | (long)var3_3 << 32 >>> 32) ^ AntiKnockBack.b;
                                                    var6_5 = EnumHolder135 ^ 8995316178851L;
                                                    Proxy = EnumHolder135 ^ 124800403381165L;
                                                    var8_6 = (int)(Proxy >>> 48);
                                                    var9_7 = (int)(Proxy << 16 >>> 32);
                                                    var10_8 = (int)(Proxy << 48 >>> 48);
                                                    var11_9 = EnumHolder135 ^ 19355424480792L;
                                                    var13_10 = EnumHolder135 ^ 39698354005522L;
                                                    ShaderManager = EnumHolder135 ^ 126725290684178L;
                                                    var15_11 = (int)(ShaderManager >>> 32);
                                                    var16_12 = (int)(ShaderManager << 32 >>> 48);
                                                    var17_13 = (int)(ShaderManager << 48 >>> 48);
                                                    var18_14 = EnumHolder135 ^ 44068381708554L;
                                                    Internal36 = EnumHolder135 ^ 43996288564899L;
                                                    var20_15 = (int)(Internal36 >>> 56);
                                                    var21_16 = (int)(Internal36 << 8 >>> 32);
                                                    var22_17 = (int)(Internal36 << 40 >>> 40);
                                                    ReflectionUtil156 = EnumHolder135 ^ 19624701587662L;
                                                    var23_18 = ReflectionUtil156 >>> 32;
                                                    var25_19 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                    EnumHolder136 = BlockPos.ofFloored((Position)((Position)this.W(var18_14, (Entity)Mc.f(var11_9))));
                                                    3845444736562501333L ^ var4_4;
                                                    Intrinsics.checkNotNullExpressionValue(EnumHolder136, "containing(...)");
                                                    var27_20 = EnumHolder136;
                                                    var26_21 = false;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        EnumHolder137 = Mc.i((char)var8_6, var9_7, (short)var10_8).getBlockState(var27_20).getBlock() instanceof AirBlock;
                                                                        if (var26_21) break block46;
                                                                        if (EnumHolder137) break block47;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    RenderUtil08 = this.G(var13_10);
                                                                    if (var26_21) break block48;
                                                                }
                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (!RenderUtil08) break block49;
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            EnumHolder137 = Mc.f(var11_9).isOnGround();
                                                            v11 = var26_21;
                                                            if (var3_3 > 0) {
                                                                if (v11) break block46;
                                                            }
                                                            ** GOTO lbl90
                                                        }
                                                        catch (NoWhenBranchMatchedException v12) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (!EnumHolder137) break block47;
                                                    }
                                                    catch (NoWhenBranchMatchedException v13) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                RenderUtil08 = true;
                                            }
                                            return RenderUtil08;
                                        }
                                        EnumHolder137 = this.r(var6_5);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v11 = var26_21;
lbl90:
                                                    // WatermarkWidget sources

                                                    if (v11) break block50;
                                                    if (!EnumHolder137) break block51;
                                                }
                                                catch (NoWhenBranchMatchedException v14) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                EnumHolder137 = MovementEngine.v.Y(var15_11, (short)var16_12, (short)var17_13);
                                                v15 = var26_21;
                                                if (var3_3 >= 0) {
                                                    if (v15) break block50;
                                                }
                                                ** GOTO lbl129
                                            }
                                            catch (NoWhenBranchMatchedException v16) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (EnumHolder137) break block51;
                                        }
                                        catch (NoWhenBranchMatchedException v17) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        AntiKnockBack.n = true;
                                        return true;
                                    }
                                    catch (NoWhenBranchMatchedException v18) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                EnumHolder137 = Mc.f(var11_9).isTouchingWater();
                            }
                            try {
                                block53: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v15 = var26_21;
lbl129:
                                                        // WatermarkWidget sources

                                                        if (v15) break block52;
                                                        if (EnumHolder137) break block53;
                                                    }
                                                    catch (NoWhenBranchMatchedException v19) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    EnumHolder137 = Mc.f(var11_9).isSubmergedInWater();
                                                    v20 = var26_21;
                                                    if (var2_2 >= '\u0000') {
                                                        if (v20) break block52;
                                                    }
                                                    ** GOTO lbl177
                                                }
                                                catch (NoWhenBranchMatchedException v21) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (var2_2 <= '\u0000') break block52;
                                                if (EnumHolder137) break block53;
                                            }
                                            catch (NoWhenBranchMatchedException v22) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            EnumHolder137 = Mc.f(var11_9).isInLava();
                                            if (var26_21) break block54;
                                        }
                                        catch (NoWhenBranchMatchedException v23) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (!EnumHolder137) break block55;
                                    }
                                    catch (NoWhenBranchMatchedException v24) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                EnumHolder137 = this.P((byte)var20_15, var21_16, var22_17);
                            }
                            catch (NoWhenBranchMatchedException v25) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            try {
                                v20 = var26_21;
lbl177:
                                // WatermarkWidget sources

                                if (var1Fixall >= '\u0000') {
                                    if (v20) break block54;
                                    if (!EnumHolder137) break block55;
                                }
                                ** GOTO lbl199
                            }
                            catch (NoWhenBranchMatchedException v26) {
                                throw new NoWhenBranchMatchedException();
                            }
                            return false;
                        }
                        catch (NoWhenBranchMatchedException v27) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EnumHolder137 = this.r(var6_5);
                }
                try {
                    try {
                        try {
                            try {
                                v20 = var26_21;
lbl199:
                                // WatermarkWidget sources

                                if (v20) break block56;
                                if (EnumHolder137) break block57;
                            }
                            catch (NoWhenBranchMatchedException v28) {
                                throw new NoWhenBranchMatchedException();
                            }
                            EnumHolder137 = this.c(var23_18, var25_19);
                            if (var26_21) break block56;
                        }
                        catch (NoWhenBranchMatchedException v29) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (EnumHolder137) break block57;
                    }
                    catch (NoWhenBranchMatchedException v30) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return true;
                }
                catch (NoWhenBranchMatchedException v31) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            EnumHolder137 = false;
        }
        return EnumHolder137;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow(priority=-10)
    private final void T(PlayerUpdateEvent var1Fixall) {
        block50: {
            block49: {
                block44: {
                    block45: {
                        block47: {
                            block48: {
                                block46: {
                                    block42: {
                                        block43: {
                                            block40: {
                                                block41: {
                                                    block38: {
                                                        EnumHolder135 = var2_2 = AntiKnockBack.b ^ 85379621900898L;
                                                        Proxy = EnumHolder135 ^ 24728610706296L;
                                                        var4_3 = (int)(Proxy >>> 48);
                                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                                        var7_6 = EnumHolder135 ^ 130181642311373L;
                                                        var9_7 = EnumHolder135 ^ 18332972740222L;
                                                        var11_8 = EnumHolder135 ^ 139279304161107L;
                                                        ShaderManager = EnumHolder135 ^ 22803195094983L;
                                                        var13_9 = (int)(ShaderManager >>> 32);
                                                        var14_10 = (int)(ShaderManager << 32 >>> 48);
                                                        var15_11 = (int)(ShaderManager << 48 >>> 48);
                                                        Internal36 = EnumHolder135 ^ 75399182726767L;
                                                        var16_12 = (int)(Internal36 >>> 32);
                                                        var17_13 = Internal36 << 32 >>> 32;
                                                        var19_14 = EnumHolder135 ^ 87860929911263L;
                                                        ReflectionUtil156 = EnumHolder135 ^ 72260113478373L;
                                                        var21_15 = (int)(ReflectionUtil156 >>> 32);
                                                        var22_16 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                        var23_17 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                        EnumHolder136 = EnumHolder135 ^ 87958256236150L;
                                                        var24_18 = (int)(EnumHolder136 >>> 56);
                                                        var25_19 = (int)(EnumHolder136 << 8 >>> 32);
                                                        var26_20 = (int)(EnumHolder136 << 40 >>> 40);
                                                        var27_21 = EnumHolder135 ^ 139382887484167L;
                                                        var29_22 = EnumHolder135 ^ 95581734754074L;
                                                        var31_23 = true;
                                                        try {
                                                            block39: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            EnumHolder137 = Mc.f(var7_6).isTouchingWater();
                                                                            if (!var31_23) break block38;
                                                                            if (EnumHolder137 != 0) break block39;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        EnumHolder137 = Mc.f(var7_6).isSubmergedInWater();
                                                                        if (!var31_23) break block40;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (EnumHolder137 == 0) break block41;
                                                                }
                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            EnumHolder137 = this.P((byte)var24_18, var25_19, var26_20);
                                                        }
                                                        catch (NoWhenBranchMatchedException v10) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        if (!var31_23) break block40;
                                                        if (EnumHolder137 == 0) break block41;
                                                    }
                                                    catch (NoWhenBranchMatchedException v11) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    return;
                                                }
                                                EnumHolder137 = MovementEngine.v.Y(var13_9, (short)var14_10, (short)var15_11);
                                            }
                                            try {
                                                try {
                                                    if (!var31_23) break block42;
                                                    if (EnumHolder137 == 0) break block43;
                                                }
                                                catch (NoWhenBranchMatchedException v12) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                AntiKnockBack.n = false;
                                            }
                                            catch (NoWhenBranchMatchedException v13) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        EnumHolder137 = Internal39.H[this.s(var16_12, var17_13).ordinal()];
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (!var31_23) break block44;
                                                                if (EnumHolder137 != 4) break block45;
                                                            }
                                                            catch (NoWhenBranchMatchedException v14) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            EnumHolder137 = (int)AntiKnockBack.N;
                                                            if (!var31_23) break block44;
                                                        }
                                                        catch (NoWhenBranchMatchedException v15) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (EnumHolder137 == 0) break block45;
                                                    }
                                                    catch (NoWhenBranchMatchedException v16) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v17 = Mc.f(var7_6).isCrawling();
                                                    if (!var31_23) break block46;
                                                }
                                                catch (NoWhenBranchMatchedException v18) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!v17) {
                                                }
                                                ** GOTO lbl-1000
                                            }
                                            catch (NoWhenBranchMatchedException v19) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v20 = this;
                                            if (var31_23) {
                                            }
                                            ** GOTO lbl158
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v17 = v20.i(var21_15, (short)var22_16, var23_17);
                                    }
                                    catch (NoWhenBranchMatchedException v22) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                if (v17) lbl-1000:
                                // WatermarkWidget sources

                                {
                                    v20 = this;
lbl158:
                                    // WatermarkWidget sources

                                    v23 = BlockPos.ofFloored((Position)((Position)v20.W(var19_14, (Entity)Mc.f(var7_6))));
                                } else {
                                    v23 = Mc.f(var7_6).getBlockPos().up();
                                }
                                var34_24 = v23;
                                Intrinsics.checkNotNull(var34_24);
                                var33_25 = var34_24;
                                try {
                                    try {
                                        v24 = Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(var33_25);
                                        if (!var31_23) break block47;
                                        if (!v24) break block48;
                                    }
                                    catch (NoWhenBranchMatchedException v25) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    VN0csc.G((Packet)new PlayerMoveC2SPacket.Full(Mc.f(var7_6).getX(), Mc.f(var7_6).getY(), Mc.f(var7_6).getZ(), MovementEngine.v.V(var27_21), MovementEngine.v.C(var29_22), Mc.f(var7_6).isOnGround(), Mc.f((long)var7_6).horizontalCollision), var11_8);
                                    VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, G(int ), (I)Lnet/minecraft/network/packet/Packet;)(), var9_7);
                                }
                                catch (NoWhenBranchMatchedException v26) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            v24 = false;
                        }
                        AntiKnockBack.N = v24;
                    }
                    EnumHolder137 = AntiKnockBack.V;
                }
                try {
                    if (!var31_23) break block49;
                    if (EnumHolder137 <= 0) break block50;
                }
                catch (NoWhenBranchMatchedException v27) {
                    throw new NoWhenBranchMatchedException();
                }
                EnumHolder137 = AntiKnockBack.V;
            }
            var32_26 = EnumHolder137;
            AntiKnockBack.V = var32_26 + -1;
        }
    }

    @Flow
    private final void k(SendPacket sendPacket) {
        block11: {
            SendPacket sendPacket2;
            block13: {
                boolean bl2;
                block12: {
                    boolean bl3;
                    block10: {
                        long l10 = b ^ 0x462861529BB1L;
                        long l11 = l10 ^ 0x645C3242DEA5L;
                        bl3 = false;
                        try {
                            bl2 = this.r(l11);
                            if (bl3) break block10;
                            if (!bl2) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = n;
                    }
                    try {
                        try {
                            try {
                                if (bl3) break block12;
                                if (!bl2) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            sendPacket2 = sendPacket;
                            if (bl3) break block13;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = sendPacket2.getPacket() instanceof PlayerMoveC2SPacket;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (!bl2) break block11;
                sendPacket2 = sendPacket;
            }
            sendPacket2.cancel();
        }
    }

    public final void m(long l10) {
        block3: {
            boolean bl2;
            block2: {
                long l11 = (l10 = b ^ l10) ^ 0x39933C884ADFL;
                int n10 = (int)(l11 >>> 32);
                int n11 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-2049512830329361278L, (long)l10);
                try {
                    bl2 = this.C(n10, n11);
                    if (callSite == false) break block2;
                    if (!bl2) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = false;
            }
            n = bl2;
        }
    }

    @Override
    public void n(long l10) {
        V = 0;
    }

    private static final boolean h() {
        boolean bl2;
        long l10 = b ^ 0x67CE1C7CDBC8L;
        long l11 = l10 ^ 0x6EFBDFF4BFC5L;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        try {
            bl2 = Y.s(n10, l12) == EnumHolder69.GrimNew;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean f() {
        long l10 = b ^ 0x62ED57172FB8L;
        long l11 = l10 ^ 0x596E5DFA85C1L;
        long l12 = l11 >>> 32;
        int n10 = (int)(l11 << 32 >>> 32);
        return Y.c(l12, n10);
    }

    private static final boolean A() {
        long l10 = b ^ 0x4D2ACFF3357AL;
        long l11 = l10 ^ 0x6F5E9CE3706EL;
        return Y.r(l11);
    }

    private static final boolean Y() {
        boolean bl2;
        long l10 = b ^ 0x5E92F350D9BFL;
        long l11 = l10 ^ 0x57A730D8BDB2L;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        try {
            bl2 = Y.s(n10, l12) == EnumHolder69.Custom;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean M() {
        boolean bl2;
        long l10 = b ^ 0x204DD9E5995DL;
        long l11 = l10 ^ 0x29781A6DFD50L;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        try {
            bl2 = Y.s(n10, l12) == EnumHolder69.Custom;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final Packet G(int n10) {
        BlockPos blockPos;
        PlayerActionC2SPacket.Action action;
        PlayerActionC2SPacket playerActionC2SPacket;
        PlayerActionC2SPacket playerActionC2SPacket2;
        block4: {
            long l10;
            block3: {
                long l11;
                long l12 = l11 = b ^ 0x22A75042FAECL;
                l10 = l12 ^ 0x1967E8C1FE43L;
                long l13 = l12 ^ 0x20E919CE7151L;
                long l14 = l12 ^ 0x2EB9F02F1A6BL;
                int n11 = (int)(l14 >>> 32);
                int n12 = (int)(l14 << 32 >>> 48);
                int n13 = (int)(l14 << 48 >>> 48);
                try {
                    PlayerActionC2SPacket playerActionC2SPacket3;
                    playerActionC2SPacket2 = playerActionC2SPacket3;
                    playerActionC2SPacket = playerActionC2SPacket3;
                    action = PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK;
                    if (Mc.f(l10).isCrawling() || Y.i(n11, (short)n12, n13)) {
                    }
                    break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                blockPos = BlockPos.ofFloored((Position)((Position)Y.W(l13, (Entity)Mc.f(l10))));
                break block4;
            }
            blockPos = Mc.f(l10).getBlockPos().up();
        }
        playerActionC2SPacket2(action, blockPos, Direction.DOWN, n10);
        return (Packet)playerActionC2SPacket;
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
                                AntiKnockBack.b = KeyCombiner.a(-4324336493072852515L, 5306425907606040409L, MethodHandles.lookup().lookupClass()).a(61065434676752L);
                                EnumHolder135 = var31 = AntiKnockBack.b ^ 135020318225858L;
                                var33Fixall = EnumHolder135 ^ 84691847713844L;
                                var35_2 = EnumHolder135 ^ 47518641582032L;
                                var37_3 = EnumHolder135 ^ 139861894386631L;
                                var39_4 = EnumHolder135 ^ 80756771203060L;
                                AntiKnockBack.i = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (Object)new String[4], (long)-950335908825244429L, (long)var31);
                                var22_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Proxy = SecretKeyFactory.getInstance("DES");
                                ShaderManager = new byte[8];
                                Internal36 = ShaderManager;
                                ShaderManager[0] = (byte)(var31 >>> 56);
                                for (var23_6 = 1; var23_6 < 8; ++var23_6) {
                                    Internal36 = Internal36;
                                    Internal36[var23_6] = (byte)(var31 << var23_6 * 8 >>> 56);
                                }
                                var22_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                                var29_7 = new String[37];
                                var27_8 = 0;
                                var26_9 = "fr\u00a2\u00b9\u009a*\u001c\u00d7\u0088\u0088\u00c5+\u0002EUh{\u00b0\u008e\u0016A\u0011\u0005 p\u009c\u00ddP|\u00e5\u00ea\u00f3\u0018!\u0003\u0087\u00ec\u00d0T\u0097\u001e\u00a2\u0013\u00cb\u0013_\u0081\u009aV\u00bb\u0000\u00abw\u00dfI\u0006v\u0018Z, \u0091\u0083b\u00d8`\u00d5N\u00ff>\u00e8\u00b4scJ\u00d0\u008d\u00c5\u00d9\u0091\u00d46 \u0097o\u00f7\u00a07Y\u00a6Y\u0087\u00ad5r\u0088\u00ffFA\u00cd\u00dc\u00f1*\u00bep\u0005\u007f?\u008d\u0003\u008am\u0082o\u0095\u0018\u00f12U\u0085\u00c6.\n\u00d1\u00baQ\u00ec@o\u00a3\u00bch\u00bd\u0012\u00e2\u00c31\u00d08[(p \u00c5\u00b1_](\u00f5\u00ea\u00ecBs\u00e1\"D\u00ba\u00b5\u00b8\u00fc\u0083Yi\u00ad\u00b0e\r\"Je\u00a3\u00d2\"\u00e4\b\u00da\u009f\u0090.\u00c0\u0005 M\u00dc\u00daeC[\u000bLR<UN\u00f8S\u0003\u0086\u00b9\u00c7\u009d\n\u001f~;\u00d6\u000f<\u0003\u0098\u00ef\u00d2\u00ae\f(\u00d1\u00f0\u008d\u00bd\u0016Kg\u00ea\u00ef\u00f1\u00e5\u0095y\u00fd\u00c52\t\u00ec\u009bm\u001f\u0007\u00d6\u0087\u0000\u00d6]gV\u00c3\u00a2QB\u00a6;\u00e3\u00a4\u0011p\u0003(:\u00a2t\u001eV\u00de{\u00dcE\u00e7\u0083\u009f\u008d^TM\u00f1\n\u0011 \u009e\u00ab~U\u000e\u001b\u00e4w4\u009c\u008b\u00e8\u00ce\u00ae\u00fea\u00acDP\u00dc\u0010jA_\u00d7\u00a9FLl\u0014tS\u00b9\u0080\u009bJ\u00ba(\u0081s\u000e\u00d94\u00be\u00b2sa\u00f4j\u0003\u00e8\u00fd\u00d5\u00f8\u00fbio\u00b9J\u00db\u00d4 ?k:\u00a9P\u0092\u0001\u00c5\u00a2\u0019^\u00fa\t\u0013u\u00a9 \u00da\u00f1\u00f0\b*qoA0\u00b0S}uQ\u0097\u00b4*\u00b4\u001e\u0080XjMF\u00ad\u0017\u00c46\u00bc\u001b\u0086\u009a\u0018\u00afB\u00e5\u00f1\u00f0T[\b!\u00bc%\u00c4V\u0094=\u00ec\u00a8D\u00e4/\u00ec\u00fc_` \u00f4Rt\u000eM\u0010z\u008c\u00e3\u0083\u00db^\u00dek\u00e1\u0091\u0087\u00e4\u009c\u0088\u0096\u0081'T6\u0003\u00f1\u00b0n2Fq \u00d9r\u00ff}/\u00a6\u0086J=\u00e0\u0083v=\u00a5\u00d2\u0004\n\bN\u00f0j\u00a4A\u00f3\u0012kX\u0002\u009aV\u00e8\u00d9\u0010\u00ae\u00b2\u00d8\u00a9\u00e7[\u00b9H\u00bf\u00a6\u00c9#\u00bf$&r \u00fe\u00dc\u00ad\u00de\u00cc\u00f2O-\u00c8\u0010i\u00d3\u00d6Zz\u00db g\u00bd\u00ac\u00a8\u0097S\u0015)\u0092\u00a7\u0016\u008a\u00990\u00888q\u0080\u0001\u00bf\u00eclwcPSMz\u0084& e\u00ac\u00a8h\u00d6$FJB\u00d4{0\u0018{\u001e\nRh\u00cc\u0098\u00e1\u00bc\u00e9\u00bf_P\u00e9\u00bb\u00b3?\u00cf\rC:}q\u00f6\rq\u008b\u00f1 \u0097\u00a1]\u00ef2\u00f7\u0091\u00e1\u00b3\u00d1\u00aa\u0088.\r[\u00f2\u001e\u008bU\u00f3\u0084\u008b\u009bQNL\u0089\u001fI\u00d2r=(\u00a6\u0081\u00e52\u00f3]\u00d4%\u00e5/\u00f3\u0081t\u0084\u0019\u00bc\u009a\u008c\u0002X\u00d8\u0017T\u00efV\u00a9\u00d4\u0016\u0015\u00ae\u0017\u00c9\u00bfd\u00c8\u00f9\u00d6)by L.\u00d9\u00fb\u009b\u001au|\u00eb3\u001f\u0088I\u00c9\u0085G\u009a\u00ec\u00a6'[\u0093\u00c5\u0090\u00a1\\\u0099\u0096\u00fdJ\u00f0'\u0018;\u00a3l\u000e\u00b3~\u00d8\u00cdE\u0094o\u00c0\u0016\u00db\u0090\u00dfm\u00d0\u0097\u00d4\u00c9,\u00f3\u00d9 \u00b7F\u00d7\u00de\u00c6\u00b5\u0091D\u00bc\u00ebz9h\u00f8.S\u00e2|\u00e9\u00e3\u009ccf\u0083\u00c5z\u009d\u00fe-/\u0018s\u0018\u0085MX\u00b1\u00b31_wC7M\b=\u00d0\u00e7o\u00fb\r\u00e4;Q\u00bd\u00e7* \u00e6\u00d3R\u00fa\u0003_\u00960\u009c\u00dc\u00ce^\u0089\u0012\u00dd|\\\u0015j9\\\n\u00d6\u00c0;\u008b'29\u00a2\u0002\u0003\u00a0\u00cdJ\u00ba\u001e\u00a7\u008a;\u00a6\u0099\u00c8.\u00fc\u00a9\u00d9A\u00ca\u0081\u0082\u00a1\u00c12\u001c\u00ac\u00d4!\u00bf\u00e9\u00a0\u00822A\u008b]\u00d2\u00a9\u00f0f\\J\u00d1\u009dO\\f\u0084-\u00ef\u00f7\u00bb\u00fc\u00ec\u0091q\u0015\u009a&O\u0084\u00c6w\u00c5\u00b4\u00e1\u00ff\u008e/\u00e6\u0016\u00db\u007fQP\u009b\u0017O%cl\u009f\u00dd]\u0013P?y&Q\u00bc\u0080\u00dc\u00d0\u00fe|@\u0018\"\u00f0VI/>X\u0013\u0082V\u00996#\u0015\u00f6#R\u0000)\u001d\u00ca\u00b9\u00f1G\r\u00a1\u00b6D\u00ee\u0095\u00a6\u00e2\u00dcW\u000e\u00e3\u00e2)\u0002\u00981\u0098\u008a\r\u00c2s\u001fT\u00ee]N\u00ecX:5\u00e4\u00eb\u00c7?0r+RVR\u0010|\u0000\u00c4C\u00aa\u00bd2y\u00cctxB\u00b9\r\u008f\u008a d\u001f\u00e2\u00eb+i\u009aK\u00fe\u0088\u00f0\u007fp\u00e6okE\u00e1h\u00aec\t?\"I\u0099g\u0002:7\u0094\u0086\u0018\u001b]\f\u00f72-\u00cc\u00a9\r\u00d2\u00efaHpl\u00f0\u00dbOQ\r\u00d9k\u00b5\u00e3(\u00f6\u0007\u00e7\u00a32\u00a9\u0082\"\u0011\u00e12\u0097P\u00aa\u00e6\u0082\u007f\u009d\u0005\u00a7c\u00b3\u00cd&C\u0081`d\u00fe\u00bay\u00ee\u00d2\u00d0\u00a2\u001d\u00e6\u00ef\u0094L \u000e\u0089\u00d47\u00e4\u00e6\u00e7n\u00a2\u007f\u008f\u00f9\u0087{\u001e %\u001b\u00e0\u00d0\u00a5\u00df\u0084\u00d2\u00ccJA\u0081\u001cJ\u0001\u009e u\u00c2\u0093C\u009aU6\u0012D\u00d5G\u000eKs\u00d6\u00e8\u00ca\u00c5&OBFSTR\u00f2Fn\u001fMzU2\u0005>a \u00c9\u00f4\u00b3!\u00c8\u00dd\u00f2/\u00a2]P\u00b5S\u0011\u0004\u0091\u008e\u000b6\u00da\u009f\u0088\u00acYBr\u00efw|\u00f3\u00e48(\u00dd\u00f9\u0001(\u00f2\u000f\u00db[R\u00ff\u00e3\u00a1r@\u008b\u00f2\u001d\u00ed,\u00817\u00c0\u00a6k\u00ceZ}\u00ca%\u00c1D\u00b1\\;\u00b2\t$\u00fe\u00d0\u00f5\u0018\u0092\u0001\u0013\u00c6\u00b5\u0090\u0013\u00c3\u00a2\u008eC\u000f\u001e\u00a7\u00b4\u00b8\u009ew\u00db\u00b8\u00fd\u0019\u00fd\u00fc";
                                var28_10 = "fr\u00a2\u00b9\u009a*\u001c\u00d7\u0088\u0088\u00c5+\u0002EUh{\u00b0\u008e\u0016A\u0011\u0005 p\u009c\u00ddP|\u00e5\u00ea\u00f3\u0018!\u0003\u0087\u00ec\u00d0T\u0097\u001e\u00a2\u0013\u00cb\u0013_\u0081\u009aV\u00bb\u0000\u00abw\u00dfI\u0006v\u0018Z, \u0091\u0083b\u00d8`\u00d5N\u00ff>\u00e8\u00b4scJ\u00d0\u008d\u00c5\u00d9\u0091\u00d46 \u0097o\u00f7\u00a07Y\u00a6Y\u0087\u00ad5r\u0088\u00ffFA\u00cd\u00dc\u00f1*\u00bep\u0005\u007f?\u008d\u0003\u008am\u0082o\u0095\u0018\u00f12U\u0085\u00c6.\n\u00d1\u00baQ\u00ec@o\u00a3\u00bch\u00bd\u0012\u00e2\u00c31\u00d08[(p \u00c5\u00b1_](\u00f5\u00ea\u00ecBs\u00e1\"D\u00ba\u00b5\u00b8\u00fc\u0083Yi\u00ad\u00b0e\r\"Je\u00a3\u00d2\"\u00e4\b\u00da\u009f\u0090.\u00c0\u0005 M\u00dc\u00daeC[\u000bLR<UN\u00f8S\u0003\u0086\u00b9\u00c7\u009d\n\u001f~;\u00d6\u000f<\u0003\u0098\u00ef\u00d2\u00ae\f(\u00d1\u00f0\u008d\u00bd\u0016Kg\u00ea\u00ef\u00f1\u00e5\u0095y\u00fd\u00c52\t\u00ec\u009bm\u001f\u0007\u00d6\u0087\u0000\u00d6]gV\u00c3\u00a2QB\u00a6;\u00e3\u00a4\u0011p\u0003(:\u00a2t\u001eV\u00de{\u00dcE\u00e7\u0083\u009f\u008d^TM\u00f1\n\u0011 \u009e\u00ab~U\u000e\u001b\u00e4w4\u009c\u008b\u00e8\u00ce\u00ae\u00fea\u00acDP\u00dc\u0010jA_\u00d7\u00a9FLl\u0014tS\u00b9\u0080\u009bJ\u00ba(\u0081s\u000e\u00d94\u00be\u00b2sa\u00f4j\u0003\u00e8\u00fd\u00d5\u00f8\u00fbio\u00b9J\u00db\u00d4 ?k:\u00a9P\u0092\u0001\u00c5\u00a2\u0019^\u00fa\t\u0013u\u00a9 \u00da\u00f1\u00f0\b*qoA0\u00b0S}uQ\u0097\u00b4*\u00b4\u001e\u0080XjMF\u00ad\u0017\u00c46\u00bc\u001b\u0086\u009a\u0018\u00afB\u00e5\u00f1\u00f0T[\b!\u00bc%\u00c4V\u0094=\u00ec\u00a8D\u00e4/\u00ec\u00fc_` \u00f4Rt\u000eM\u0010z\u008c\u00e3\u0083\u00db^\u00dek\u00e1\u0091\u0087\u00e4\u009c\u0088\u0096\u0081'T6\u0003\u00f1\u00b0n2Fq \u00d9r\u00ff}/\u00a6\u0086J=\u00e0\u0083v=\u00a5\u00d2\u0004\n\bN\u00f0j\u00a4A\u00f3\u0012kX\u0002\u009aV\u00e8\u00d9\u0010\u00ae\u00b2\u00d8\u00a9\u00e7[\u00b9H\u00bf\u00a6\u00c9#\u00bf$&r \u00fe\u00dc\u00ad\u00de\u00cc\u00f2O-\u00c8\u0010i\u00d3\u00d6Zz\u00db g\u00bd\u00ac\u00a8\u0097S\u0015)\u0092\u00a7\u0016\u008a\u00990\u00888q\u0080\u0001\u00bf\u00eclwcPSMz\u0084& e\u00ac\u00a8h\u00d6$FJB\u00d4{0\u0018{\u001e\nRh\u00cc\u0098\u00e1\u00bc\u00e9\u00bf_P\u00e9\u00bb\u00b3?\u00cf\rC:}q\u00f6\rq\u008b\u00f1 \u0097\u00a1]\u00ef2\u00f7\u0091\u00e1\u00b3\u00d1\u00aa\u0088.\r[\u00f2\u001e\u008bU\u00f3\u0084\u008b\u009bQNL\u0089\u001fI\u00d2r=(\u00a6\u0081\u00e52\u00f3]\u00d4%\u00e5/\u00f3\u0081t\u0084\u0019\u00bc\u009a\u008c\u0002X\u00d8\u0017T\u00efV\u00a9\u00d4\u0016\u0015\u00ae\u0017\u00c9\u00bfd\u00c8\u00f9\u00d6)by L.\u00d9\u00fb\u009b\u001au|\u00eb3\u001f\u0088I\u00c9\u0085G\u009a\u00ec\u00a6'[\u0093\u00c5\u0090\u00a1\\\u0099\u0096\u00fdJ\u00f0'\u0018;\u00a3l\u000e\u00b3~\u00d8\u00cdE\u0094o\u00c0\u0016\u00db\u0090\u00dfm\u00d0\u0097\u00d4\u00c9,\u00f3\u00d9 \u00b7F\u00d7\u00de\u00c6\u00b5\u0091D\u00bc\u00ebz9h\u00f8.S\u00e2|\u00e9\u00e3\u009ccf\u0083\u00c5z\u009d\u00fe-/\u0018s\u0018\u0085MX\u00b1\u00b31_wC7M\b=\u00d0\u00e7o\u00fb\r\u00e4;Q\u00bd\u00e7* \u00e6\u00d3R\u00fa\u0003_\u00960\u009c\u00dc\u00ce^\u0089\u0012\u00dd|\\\u0015j9\\\n\u00d6\u00c0;\u008b'29\u00a2\u0002\u0003\u00a0\u00cdJ\u00ba\u001e\u00a7\u008a;\u00a6\u0099\u00c8.\u00fc\u00a9\u00d9A\u00ca\u0081\u0082\u00a1\u00c12\u001c\u00ac\u00d4!\u00bf\u00e9\u00a0\u00822A\u008b]\u00d2\u00a9\u00f0f\\J\u00d1\u009dO\\f\u0084-\u00ef\u00f7\u00bb\u00fc\u00ec\u0091q\u0015\u009a&O\u0084\u00c6w\u00c5\u00b4\u00e1\u00ff\u008e/\u00e6\u0016\u00db\u007fQP\u009b\u0017O%cl\u009f\u00dd]\u0013P?y&Q\u00bc\u0080\u00dc\u00d0\u00fe|@\u0018\"\u00f0VI/>X\u0013\u0082V\u00996#\u0015\u00f6#R\u0000)\u001d\u00ca\u00b9\u00f1G\r\u00a1\u00b6D\u00ee\u0095\u00a6\u00e2\u00dcW\u000e\u00e3\u00e2)\u0002\u00981\u0098\u008a\r\u00c2s\u001fT\u00ee]N\u00ecX:5\u00e4\u00eb\u00c7?0r+RVR\u0010|\u0000\u00c4C\u00aa\u00bd2y\u00cctxB\u00b9\r\u008f\u008a d\u001f\u00e2\u00eb+i\u009aK\u00fe\u0088\u00f0\u007fp\u00e6okE\u00e1h\u00aec\t?\"I\u0099g\u0002:7\u0094\u0086\u0018\u001b]\f\u00f72-\u00cc\u00a9\r\u00d2\u00efaHpl\u00f0\u00dbOQ\r\u00d9k\u00b5\u00e3(\u00f6\u0007\u00e7\u00a32\u00a9\u0082\"\u0011\u00e12\u0097P\u00aa\u00e6\u0082\u007f\u009d\u0005\u00a7c\u00b3\u00cd&C\u0081`d\u00fe\u00bay\u00ee\u00d2\u00d0\u00a2\u001d\u00e6\u00ef\u0094L \u000e\u0089\u00d47\u00e4\u00e6\u00e7n\u00a2\u007f\u008f\u00f9\u0087{\u001e %\u001b\u00e0\u00d0\u00a5\u00df\u0084\u00d2\u00ccJA\u0081\u001cJ\u0001\u009e u\u00c2\u0093C\u009aU6\u0012D\u00d5G\u000eKs\u00d6\u00e8\u00ca\u00c5&OBFSTR\u00f2Fn\u001fMzU2\u0005>a \u00c9\u00f4\u00b3!\u00c8\u00dd\u00f2/\u00a2]P\u00b5S\u0011\u0004\u0091\u008e\u000b6\u00da\u009f\u0088\u00acYBr\u00efw|\u00f3\u00e48(\u00dd\u00f9\u0001(\u00f2\u000f\u00db[R\u00ff\u00e3\u00a1r@\u008b\u00f2\u001d\u00ed,\u00817\u00c0\u00a6k\u00ceZ}\u00ca%\u00c1D\u00b1\\;\u00b2\t$\u00fe\u00d0\u00f5\u0018\u0092\u0001\u0013\u00c6\u00b5\u0090\u0013\u00c3\u00a2\u008eC\u000f\u001e\u00a7\u00b4\u00b8\u009ew\u00db\u00b8\u00fd\u0019\u00fd\u00fc".length();
                                var25_11 = 32;
                                var24_12 = -1;
lbl26:
                                // WatermarkWidget sources

                                while (true) {
                                    ReflectionUtil156 = ++var24_12;
                                    EnumHolder136 = var26_9.substring(ReflectionUtil156, ReflectionUtil156 + var25_11);
                                    EnumHolder137 = -1;
                                    break block21;
                                    break;
                                }
lbl31:
                                // 1 sources

                                while (true) {
                                    var29_7[var27_8++] = AntiKnockBack.b(var30_13).intern();
                                    if ((var24_12 += var25_11) < var28_10) {
                                        var25_11 = var26_9.charAt(var24_12);
                                        ** continue;
                                    }
                                    var26_9 = "\u00f6v~'\u0084\\\u0098\u00d7w\u0018\u00c3\u00fdg\u00cd :)\u0098\u00a1\u00c0|O\u00ecWi\f<VnEF\u00e5\u0018\u00fd\u00a4\u00da\u00e5&\u00d0wv\u0097p\u00d5\u008c\u00e43U}sB\u00b9\u00c1\u00a2C\u000e\u007f";
                                    var28_10 = "\u00f6v~'\u0084\\\u0098\u00d7w\u0018\u00c3\u00fdg\u00cd :)\u0098\u00a1\u00c0|O\u00ecWi\f<VnEF\u00e5\u0018\u00fd\u00a4\u00da\u00e5&\u00d0wv\u0097p\u00d5\u008c\u00e43U}sB\u00b9\u00c1\u00a2C\u000e\u007f".length();
                                    var25_11 = 32;
                                    var24_12 = -1;
lbl40:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ReflectionUtil157 = ++var24_12;
                                        EnumHolder136 = var26_9.substring(ReflectionUtil157, ReflectionUtil157 + var25_11);
                                        EnumHolder137 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl45:
                                // 1 sources

                                while (true) {
                                    var29_7[var27_8++] = AntiKnockBack.b(var30_13).intern();
                                    if ((var24_12 += var25_11) < var28_10) {
                                        var25_11 = var26_9.charAt(var24_12);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_13 = var22_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                            switch (EnumHolder137) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl57:
                                // 1 sources

                                ** continue;
                            }
                        }
                        AntiKnockBack.c = var29_7;
                        AntiKnockBack.e = new String[37];
                        AntiKnockBack.q = new HashMap<K, V>(13);
                        var11_14 = Cipher.getInstance("DES/CBC/NoPadding");
                        RenderUtil08 = SecretKeyFactory.getInstance("DES");
                        ItemUtil10 = new byte[8];
                        v10 = ItemUtil10;
                        ItemUtil10[0] = (byte)(var31 >>> 56);
                        for (var12_15 = 1; var12_15 < 8; ++var12_15) {
                            v10 = v10;
                            v10[var12_15] = (byte)(var31 << var12_15 * 8 >>> 56);
                        }
                        var11_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                        var17_16 = new long[13];
                        var14_17 = 0;
                        var15_18 = "I\u008f\u00f7\u00bf=\\\u00fbN\u008e\u00e0u\u00c3a\u00dc\u00db\u00b3ehf\u00e1\u00a9\u00c1\u00cd\u007f\u0002me\u00ca\u009f\u00cf\u00b7\u009e\u009a\u008b}?\u0084oi\u00b73n\u001a\u0084\u00cdb\u0000\u00a1\u001fE\u00ac\u00a2R\u00b2\u00da\u00e5)\u00f2\u009dE:\u001eP\u009c\u00d6\u009c\u00e0\u001ex\u00b6\u00f4]f\u000e5_\u00dc\u00d5c\u00f354\u00f7\u00e0>d\u00f1o";
                        var16_19 = "I\u008f\u00f7\u00bf=\\\u00fbN\u008e\u00e0u\u00c3a\u00dc\u00db\u00b3ehf\u00e1\u00a9\u00c1\u00cd\u007f\u0002me\u00ca\u009f\u00cf\u00b7\u009e\u009a\u008b}?\u0084oi\u00b73n\u001a\u0084\u00cdb\u0000\u00a1\u001fE\u00ac\u00a2R\u00b2\u00da\u00e5)\u00f2\u009dE:\u001eP\u009c\u00d6\u009c\u00e0\u001ex\u00b6\u00f4]f\u000e5_\u00dc\u00d5c\u00f354\u00f7\u00e0>d\u00f1o".length();
                        var13_20 = 0;
                        while (true) {
                            var18_21 = var15_18.substring(var13_20, var13_20 += 8).getBytes("ISO-8859-1");
                            v11 = var17_16;
                            v12 = var14_17++;
                            v13 = ((long)var18_21[0] & 255L) << 56 | ((long)var18_21[1] & 255L) << 48 | ((long)var18_21[WatermarkWidget] & 255L) << 40 | ((long)var18_21[3] & 255L) << 32 | ((long)var18_21[4] & 255L) << 24 | ((long)var18_21[5] & 255L) << 16 | ((long)var18_21[6] & 255L) << 8 | (long)var18_21[7] & 255L;
                            v14 = -1;
                            break block23;
                            break;
                        }
lbl84:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_20 < var16_19) ** continue;
                            var15_18 = "\u00ad;\u0090\u00c5<5B\u00fb\u0012U\u0081\u00d8\u000f\u008cs\u0002";
                            var16_19 = "\u00ad;\u0090\u00c5<5B\u00fb\u0012U\u0081\u00d8\u000f\u008cs\u0002".length();
                            var13_20 = 0;
                            while (true) {
                                var18_21 = var15_18.substring(var13_20, var13_20 += 8).getBytes("ISO-8859-1");
                                v11 = var17_16;
                                v12 = var14_17++;
                                v13 = ((long)var18_21[0] & 255L) << 56 | ((long)var18_21[1] & 255L) << 48 | ((long)var18_21[WatermarkWidget] & 255L) << 40 | ((long)var18_21[3] & 255L) << 32 | ((long)var18_21[4] & 255L) << 24 | ((long)var18_21[5] & 255L) << 16 | ((long)var18_21[6] & 255L) << 8 | (long)var18_21[7] & 255L;
                                v14 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl97:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_20 < var16_19) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_22 = v13;
                    var21_23 = var11_14.doFinal(new byte[]{(byte)(var19_22 >>> 56), (byte)(var19_22 >>> 48), (byte)(var19_22 >>> 40), (byte)(var19_22 >>> 32), (byte)(var19_22 >>> 24), (byte)(var19_22 >>> 16), (byte)(var19_22 >>> 8), (byte)var19_22});
                    v15 = ((long)var21_23[0] & 255L) << 56 | ((long)var21_23[1] & 255L) << 48 | ((long)var21_23[WatermarkWidget] & 255L) << 40 | ((long)var21_23[3] & 255L) << 32 | ((long)var21_23[4] & 255L) << 24 | ((long)var21_23[5] & 255L) << 16 | ((long)var21_23[6] & 255L) << 8 | (long)var21_23[7] & 255L;
                    switch (v14) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl110:
                        // 1 sources

                        ** continue;
                    }
                }
                AntiKnockBack.k = var17_16;
                AntiKnockBack.l = new Integer[13];
                AntiKnockBack.u = new HashMap<K, V>(13);
                var0_24 = Cipher.getInstance("DES/CBC/NoPadding");
                v16 = SecretKeyFactory.getInstance("DES");
                v17 = new byte[8];
                v18 = v17;
                v17[0] = (byte)(var31 >>> 56);
                for (var1_25 = 1; var1_25 < 8; ++var1_25) {
                    v18 = v18;
                    v18[var1_25] = (byte)(var31 << var1_25 * 8 >>> 56);
                }
                var0_24.init(WatermarkWidget, (Key)v16.generateSecret(new DESKeySpec(v18)), new IvParameterSpec(new byte[8]));
                var6_26 = new long[WatermarkWidget];
                var3_27 = 0;
                var4_28 = "\u00de\u0006\u0081=\u0002\u00e1S\u00bbs\u00a1\u00b8o_\u001b\u0003<";
                var5_29 = "\u00de\u0006\u0081=\u0002\u00e1S\u00bbs\u00a1\u00b8o_\u001b\u0003<".length();
                var2_30 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl132:
                // 1 sources

                while (true) {
                    var6_26[v19] = ((long)var10_33[0] & 255L) << 56 | ((long)var10_33[1] & 255L) << 48 | ((long)var10_33[WatermarkWidget] & 255L) << 40 | ((long)var10_33[3] & 255L) << 32 | ((long)var10_33[4] & 255L) << 24 | ((long)var10_33[5] & 255L) << 16 | ((long)var10_33[6] & 255L) << 8 | (long)var10_33[7] & 255L;
                    if (var2_30 < var5_29) ** continue;
                    break block26;
                    break;
                }
            }
            var7_31 = var4_28.substring(var2_30, var2_30 += 8).getBytes("ISO-8859-1");
            v19 = var3_27++;
            var8_32 = ((long)var7_31[0] & 255L) << 56 | ((long)var7_31[1] & 255L) << 48 | ((long)var7_31[WatermarkWidget] & 255L) << 40 | ((long)var7_31[3] & 255L) << 32 | ((long)var7_31[4] & 255L) << 24 | ((long)var7_31[5] & 255L) << 16 | ((long)var7_31[6] & 255L) << 8 | (long)var7_31[7] & 255L;
            var10_33 = var0_24.doFinal(new byte[]{(byte)(var8_32 >>> 56), (byte)(var8_32 >>> 48), (byte)(var8_32 >>> 40), (byte)(var8_32 >>> 32), (byte)(var8_32 >>> 24), (byte)(var8_32 >>> 16), (byte)(var8_32 >>> 8), (byte)var8_32});
            ** while (true)
        }
        AntiKnockBack.r = var6_26;
        AntiKnockBack.t = new Long[WatermarkWidget];
        6740709971982394526L ^ var31;
        var41_34 = new KProperty[11];
        1119140697794491019L ^ var31;
        48827282885476502L ^ var31;
        var41_34[0] = Reflection.property1(new PropertyReference1Impl(AntiKnockBack.class, "mode", "getMode()Lsu/catlean/EnumHolder69;", 0));
        2837605425471964062L ^ var31;
        3209347869164074363L ^ var31;
        var41_34[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "oldBreak", "getOldBreak()Z", 0));
        681817208022659505L ^ var31;
        2570348387672861732L ^ var31;
        var41_34[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "pauseInWater", "getPauseInWater()Z", 0));
        4173359630354417992L ^ var31;
        5958548518585494291L ^ var31;
        var41_34[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "explosions", "getExplosions()Z", 0));
        2407328834386488770L ^ var31;
        4030059817328821408L ^ var31;
        var41_34[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "cc", "getCc()Z", 0));
        4383854853836197419L ^ var31;
        3772404688492135398L ^ var31;
        var41_34[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "onlyWalls", "getOnlyWalls()Z", 0));
        6483291654205144127L ^ var31;
        6945420752169481061L ^ var31;
        7437360544001549941L ^ var31;
        var41_34[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "onlyGround", "getOnlyGround()Z", 0));
        4427902380717521730L ^ var31;
        6389742606499834932L ^ var31;
        6077991241136573074L ^ var31;
        var41_34[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "notMoving", "getNotMoving()Z", 0));
        1076333944152068047L ^ var31;
        8035098891844260565L ^ var31;
        6452407608460460297L ^ var31;
        var41_34[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "ignoreRotations", "getIgnoreRotations()Z", 0));
        7731037669398565973L ^ var31;
        7598432799446514534L ^ var31;
        2321705425542294931L ^ var31;
        var41_34[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "vertical", "getVertical()F", 0));
        3346225331508854119L ^ var31;
        4582556974796924684L ^ var31;
        2603976885255956124L ^ var31;
        var41_34[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiKnockBack.class, "horizontal", "getHorizontal()F", 0));
        AntiKnockBack.W = var41_34;
        AntiKnockBack.Y = new AntiKnockBack(var39_4);
        9193067093304152909L ^ var31;
        2598507236989189199L ^ var31;
        AntiKnockBack.v = SettingFactory.M((ModuleApi)AntiKnockBack.Y, "mode", EnumHolder69.GrimNew, null, null, 12, null, var33Fixall);
        5646190728704148772L ^ var31;
        AntiKnockBack.O = SettingFactory.R(AntiKnockBack.Y, "old-break", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 4, var37_3, null);
        5304060791157057293L ^ var31;
        262763983530406219L ^ var31;
        AntiKnockBack.K = SettingFactory.R(AntiKnockBack.Y, "pause-in-liquids", false, null, null, 12, var37_3, null);
        4869584704104744529L ^ var31;
        262763983530406219L ^ var31;
        AntiKnockBack.x = SettingFactory.R(AntiKnockBack.Y, "explosions", true, null, null, 12, var37_3, null);
        3881331705826919785L ^ var31;
        262763983530406219L ^ var31;
        AntiKnockBack.X = SettingFactory.R(AntiKnockBack.Y, "pause-HighJump-flag", false, null, null, 12, var37_3, null);
        4548887505270025265L ^ var31;
        262763983530406219L ^ var31;
        AntiKnockBack.o = SettingFactory.R(AntiKnockBack.Y, "only-walls", false, null, null, 12, var37_3, null);
        9197881053206259219L ^ var31;
        AntiKnockBack.w = SettingFactory.R(AntiKnockBack.Y, "only-ground", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 4, var37_3, null);
        3034983036646274883L ^ var31;
        262763983530406219L ^ var31;
        AntiKnockBack.g = SettingFactory.R(AntiKnockBack.Y, "not-moving", false, null, null, 12, var37_3, null);
        4802526311710353174L ^ var31;
        AntiKnockBack.d = SettingFactory.R(AntiKnockBack.Y, "ignore-rotations", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Ljava/lang/Boolean;)(), 4, var37_3, null);
        323052325044364095L ^ var31;
        1076333944152068047L ^ var31;
        AntiKnockBack.f = SettingFactory.g(AntiKnockBack.Y, "vertical", 0.0f, RangesKt.rangeTo(0.0f, 100.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), 8, var35_2, null);
        3382450581529044918L ^ var31;
        1076333944152068047L ^ var31;
        AntiKnockBack.s = SettingFactory.g(AntiKnockBack.Y, "horizontal", 0.0f, RangesKt.rangeTo(0.0f, 100.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 8, var35_2, null);
    }

    public static void g(String[] stringArray) {
        m = stringArray;
    }

    public static String[] J() {
        return m;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5954;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiKnockBack", exception);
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
            AntiKnockBack.e[n11] = AntiKnockBack.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiKnockBack.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiKnockBack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1EFE;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiKnockBack", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiKnockBack.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiKnockBack.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiKnockBack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B42;
        if (t[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = r[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])u.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    u.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiKnockBack", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AntiKnockBack.t[n11] = l13;
        }
        return t[n11];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = AntiKnockBack.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AntiKnockBack" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiKnockBack.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiKnockBack.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AntiKnockBack.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

