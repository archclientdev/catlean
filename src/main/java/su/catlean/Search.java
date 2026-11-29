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

import com.google.common.collect.Lists;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.BlockStateEvent;
import su.catlean.ReflectionUtil12;
import su.catlean.Comparator05;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil79;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.J05z9;
import su.catlean.WorldUtil05;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil158;
import su.catlean.EntityUtil28;
import su.catlean.Comparator21;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn31;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;
import su.catlean.LambdaFn43;

public final class Search
extends ModuleBase {
    @NotNull
    public static final Search w;
    static final KProperty[] z;
    @NotNull
    private static final LambdaFn40 l;
    @NotNull
    private static final LambdaFn31 I;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final LambdaFn29 m;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final LambdaFn43 N;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final ArrayList i;
    private static final ExecutorService P;
    @NotNull
    private static final ReflectionUtil84 T;
    private static long K;
    private static boolean u;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map k;

    private Search(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ b;
        long l11 = l10 ^ 0x37B41F102CAL;
        long cfr_ignored_0 = 0x1B10DEE01FBCEE6DL ^ l10;
        super(l11, "search", CategoryRegistry.W(), null, 4, null);
    }

    private final J05z9 p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76A127C30286L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)l.k((short)n10, this, z[0], (short)n11, n12);
    }

    private final void W(J05z9 kq2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2D8A2E0DB34L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        l.P(this, n10, z[0], (short)n11, kq2, (short)n12);
    }

    private final ReflectionUtil158 e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x77D787574EE6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ReflectionUtil158)I.k((short)n10, this, z[1], (short)n11, n12);
    }

    private final void Y(ReflectionUtil158 vh2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5F68D58B95C2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        I.P(this, n10, z[1], (short)n11, vh2, (short)n12);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xA4C99DA9AB5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, z[WatermarkWidget], (short)n11, n12);
    }

    private final int s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x71C4FF1C3609L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)m.k((short)n10, this, z[3], (short)n11, n12)).intValue();
    }

    private final boolean c(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x1A44B30C620FL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n11, this, z[4], (short)n12, n13);
    }

    private final Color k(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ b;
        long l11 = l10 ^ 0x76DC53F4DA75L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Color)N.k((short)n12, this, z[5], (short)n13, n14);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xCDF526F52D8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, z[Search.c("z", (int)63, (long)(0x2564D11E26753D55L ^ l10))], (short)n11, n12);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x52E2515BCC87L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, z[Search.c("z", (int)13963, (long)(0x3E193FC1276795B6L ^ l10))], (short)n11, n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5DE5D5E5F66BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, z[Search.c("z", (int)13453, (long)(0x65272BAA72872D5AL ^ l10))], (short)n11, n12);
    }

    @Override
    public void n(long l10) {
        i.clear();
        K = System.currentTimeMillis();
        u = true;
    }

    @Flow
    public final void T(@NotNull PlayerUpdateEvent e10) {
        long l10 = b ^ 0x1D851C82827EL;
        try {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (u) {
                P.submit(Search::V);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void a(@NotNull BlockStateEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        P.submit(() -> Search.z(e10));
    }

    @Flow
    public final void D(@NotNull AfterReceivePacket e10) {
        block5: {
            Packet<?> packet;
            block4: {
                long l10 = b ^ 0x1F6C8E373195L;
                CallSite callSite = ReflectionInterop.a("A", (long)-7749420257640852950L, (long)l10);
                Intrinsics.checkNotNullParameter(e10, "e");
                CallSite callSite2 = callSite;
                try {
                    try {
                        packet = e10.getPacket();
                        if (callSite2 != null) break block4;
                        if (!(packet instanceof ChunkDataS2CPacket)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Packet<?> packet2 = e10.getPacket();
                    packet = packet2;
                    long cfr_ignored_0 = 0xEC95967721981A9L ^ l10;
                    Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket");
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ChunkDataS2CPacket chunkDataS2CPacket = (ChunkDataS2CPacket)packet;
            P.submit(() -> Search.K(chunkDataS2CPacket));
        }
    }

    private final void U() {
        u = false;
        P.submit(Search::R);
    }

    /*
     * Exception decompiling
     */
    private final List X(ChunkPos var1Fixall, long var2_2) {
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

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    public final void F(@NotNull Render3DEvent e) {
        block80: {
            block86: {
                block70: {
                    block69: {
                        block67: {
                            block68: {
                                block65: {
                                    block66: {
                                        EnumHolder135 = var2_2 = Search.b ^ 22003985016784L;
                                        Proxy = EnumHolder135 ^ 62915185906844L;
                                        var4_3 = (int)(Proxy >>> 32);
                                        var5_4 = (int)(Proxy << 32 >>> 40);
                                        var6_5 = (int)(Proxy << 56 >>> 56);
                                        ShaderManager = EnumHolder135 ^ 126612512375919L;
                                        var7_6 = (int)(ShaderManager >>> 48);
                                        var8_7 = (int)(ShaderManager << 16 >>> 32);
                                        var9_8 = (int)(ShaderManager << 48 >>> 48);
                                        var10_9 = EnumHolder135 ^ 46369757480917L;
                                        var12_10 = EnumHolder135 ^ 21150957978074L;
                                        var14_11 = EnumHolder135 ^ 127617702877578L;
                                        Internal36 = EnumHolder135 ^ 54623891829001L;
                                        var16_12 = (int)(Internal36 >>> 48);
                                        var17_13 = (int)(Internal36 << 16 >>> 48);
                                        var18_14 = (int)(Internal36 << 32 >>> 32);
                                        var19_15 = EnumHolder135 ^ 47329612728078L;
                                        var21_16 = EnumHolder135 ^ 82659499210689L;
                                        var23_17 = EnumHolder135 ^ 105775475363465L;
                                        var25_18 = EnumHolder135 ^ 95897520120580L;
                                        var27_19 = EnumHolder135 ^ 135337832014694L;
                                        var29_20 = EnumHolder135 ^ 49201121169336L;
                                        ReflectionUtil156 = EnumHolder135 ^ 66596318636327L;
                                        var31_21 = (int)(ReflectionUtil156 >>> 48);
                                        var32_22 = (int)(ReflectionUtil156 << 16 >>> 32);
                                        var33_23 = (int)(ReflectionUtil156 << 48 >>> 48);
                                        var34_24 = EnumHolder135 ^ 122614524661829L;
                                        var36_25 = EnumHolder135 ^ 46945709706952L;
                                        var38_26 = EnumHolder135 ^ 89217641503723L;
                                        EnumHolder136 = EnumHolder135 ^ 66759588542210L;
                                        var40_27 = (int)(EnumHolder136 >>> 48);
                                        var41_28 = (int)(EnumHolder136 << 16 >>> 48);
                                        var42_29 = (int)(EnumHolder136 << 32 >>> 32);
                                        EnumHolder137 = EnumHolder135 ^ 88164093382520L;
                                        var43_30 = (int)(EnumHolder137 >>> 32);
                                        var44_31 = (int)(EnumHolder137 << 32 >>> 40);
                                        var45_32 = (int)(EnumHolder137 << 56 >>> 56);
                                        ReflectionUtil157 = ReflectionInterop.a("A", (long)4769747664413328495L, (long)var2_2);
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        var46_33 = ReflectionUtil157;
                                        try {
                                            try {
                                                try {
                                                    RenderUtil08 = Search.i.isEmpty();
                                                    if (var46_33 != null) break block65;
                                                    if (RenderUtil08 == 0) break block66;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                RenderUtil08 = this.e(var38_26).L().isEmpty();
                                                if (var46_33 != null) break block65;
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                            if (RenderUtil08 == 0) break block66;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        return;
                                    }
                                    RenderUtil08 = 0;
                                }
                                var47_34 = RenderUtil08;
                                try {
                                    try {
                                        try {
                                            try {
                                                v12 = ReflectionUtil12.a.z();
                                                if (var46_33 != null) break block67;
                                                3371989157715293952L ^ var2_2;
                                                if (v12 >= 8) break block68;
                                            }
                                            catch (NumberFormatException v13) {
                                                throw new NumberFormatException();
                                            }
                                            v12 = Mc.f((long)var12_10).age;
                                            if (var46_33 != null) break block67;
                                        }
                                        catch (NumberFormatException v14) {
                                            throw new NumberFormatException();
                                        }
                                        414078173413452111L ^ var2_2;
                                        if (v12 <= 100) break block68;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                    this.l(var4_3, var5_4, (byte)var6_5);
                                    return;
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                            }
                            v12 = (int)this.d(var14_11);
                        }
                        try {
                            try {
                                if (var46_33 != null) break block69;
                                if (v12 != 0) break block70;
                            }
                            catch (NumberFormatException v17) {
                                throw new NumberFormatException();
                            }
                            v12 = (int)this.w(var27_19);
                        }
                        catch (NumberFormatException v18) {
                            throw new NumberFormatException();
                        }
                    }
                    if (v12 == 0) break block86;
                }
                v19 = Lists.newArrayList((Iterable)Search.i);
                4971957070584190780L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v19, "newArrayList(...)");
                var49_35 = CollectionsKt.filterNotNull(v19);
                var50_36 = false;
                var48_39 = CollectionsKt.sortedWith(var49_35, new Comparator05()).iterator();
                block54: while (true) {
                    v20 = var48_39.hasNext();
                    block55: while (v20) {
                        var49_35 = (ReflectionUtil79)var48_39.next();
                        var51_40 = var49_35.c();
                        var52_41 = false;
                        var50_37 = CollectionsKt.sortedWith(var51_40, new Comparator21()).iterator();
                        while (true) {
                            block77: {
                                block78: {
                                    block75: {
                                        block76: {
                                            block74: {
                                                block72: {
                                                    block73: {
                                                        block71: {
                                                            v21 = var50_37.hasNext();
                                                            do {
                                                                if (v21 == 0) continue block54;
                                                                var51_40 = (WorldUtil05)var50_37.next();
                                                                v21 = var47_34;
                                                            } while (var46_33 != null);
                                                            if (var46_33 != null) continue block55;
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var46_33 != null) break block71;
                                                                        if (v21 <= this.s(var25_18)) ** GOTO lbl181
                                                                    }
                                                                    catch (NumberFormatException v22) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v23 = this.Y(var29_20);
                                                                    if (var46_33 != null) break block71;
                                                                }
                                                                catch (NumberFormatException v24) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v23 != 0) continue;
                                                            }
                                                            catch (NumberFormatException v25) {
                                                                throw new NumberFormatException();
                                                            }
lbl181:
                                                            // WatermarkWidget sources

                                                            2614827928673807333L ^ var2_2;
                                                            cfr_temp_0 = var51_40.W().toCenterPos().distanceTo(this.W(var36_25, (Entity)Mc.f(var12_10))) - (double)((((Number)Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).options.getViewDistance().getValue()).intValue() + 4) * 16);
                                                            v23 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        }
                                                        try {
                                                            if (v23 > 0 && var46_33 == null) continue;
                                                        }
                                                        catch (NumberFormatException v26) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var52_42 = new Box(var51_40.W());
                                                        try {
                                                            try {
                                                                v27 = this;
                                                                if (var46_33 != null) break block72;
                                                                if (v27.c((short)var40_27, (short)var41_28, var42_29)) {
                                                                }
                                                                break block73;
                                                            }
                                                            catch (NumberFormatException v28) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v29 = RenderUtil.E.e(var34_24, var51_40.x(), 0.5f);
                                                            break block74;
                                                        }
                                                        catch (NumberFormatException v30) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v27 = this;
                                                }
                                                v29 = v27.k(var43_30, var44_31, (byte)var45_32);
                                            }
                                            var53_44 = v29;
                                            try {
                                                try {
                                                    v31 = this.d(var14_11);
                                                    if (var46_33 != null) break block75;
                                                    if (!v31) break block76;
                                                }
                                                catch (NumberFormatException v32) {
                                                    throw new NumberFormatException();
                                                }
                                                ProjectionUtil.Y(ProjectionUtil.A, var52_42, var53_44, null, 4, null, var19_15);
                                            }
                                            catch (NumberFormatException v33) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v31 = this.w(var27_19);
                                    }
                                    try {
                                        try {
                                            if (var46_33 != null) break block77;
                                            if (!v31) break block78;
                                        }
                                        catch (NumberFormatException v34) {
                                            throw new NumberFormatException();
                                        }
                                        ProjectionUtil.B(ProjectionUtil.A, var52_42, RenderUtil.E.e(var34_24, var53_44, (float)var53_44.getAlpha() * WatermarkWidget.0f), null, 4, null, var21_16);
                                    }
                                    catch (NumberFormatException v35) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v31 = this.I(var10_9);
                            }
                            if (v31) {
                                6360470556123085196L ^ var2_2;
                                Intrinsics.checkNotNullExpressionValue(new Vec3d(0.0, 0.0, 75.0).rotateX(-((float)Math.toRadians(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getPitch()))).rotateY(-((float)Math.toRadians(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getYaw()))).add(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getCameraPos()), "add(...)");
                                v36 = (short)var31_21;
                                v37 = var51_40.W().toCenterPos();
                                1994733886083818517L ^ var2_2;
                                Intrinsics.checkNotNullExpressionValue(v37, "getCenter(...)");
                                7288836698090531388L ^ var2_2;
                                ProjectionUtil.P(ProjectionUtil.A, v36, var32_22, var54_46, v37, var53_44, null, true, (short)var33_23, 8, null);
                            }
                            ++var47_34;
                            if (var46_33 != null) break block54;
                        }
                    }
                    break;
                }
                v38 = Mc.i((char)var7_6, var8_7, (short)var9_8).getEntities();
                6943847682134685781L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v38, "entitiesForRendering(...)");
                var49_35 = v38;
                var50_36 = false;
                var51_40 = var49_35;
                var52_43 = new ArrayList<E>();
                var53_45 = false;
                var54_46 = var51_40.iterator();
                while (var54_46.hasNext()) {
                    block79: {
                        var55_47 = var54_46.next();
                        var56_48 = (Entity)var55_47;
                        var57_49 = false;
                        try {
                            try {
                                v39 = Search.w.e(var38_26).L().contains(var56_48.getType());
                                if (var46_33 == null) {
                                    if (var46_33 != null) break block79;
                                }
                                ** GOTO lbl317
                            }
                            catch (NumberFormatException v40) {
                                throw new NumberFormatException();
                            }
                            if (!v39) continue;
                        }
                        catch (NumberFormatException v41) {
                            throw new NumberFormatException();
                        }
                        var52_43.add(var55_47);
                    }
                    if (var46_33 == null) continue;
                    break;
                }
                var48_39 = ((List)var52_43).iterator();
                block59: while (true) {
                    v39 = var48_39.hasNext();
                    while (v39) {
                        block84: {
                            block85: {
                                block82: {
                                    block83: {
                                        block81: {
                                            v42 = var48_39.next();
                                            2074707753463829980L ^ var2_2;
                                            Intrinsics.checkNotNullExpressionValue(v42, "next(...)");
                                            var49_35 = (Entity)v42;
                                            try {
                                                try {
                                                    if (var46_33 != null) break block80;
                                                    if (!Intrinsics.areEqual(var49_35, Mc.f(var12_10))) break block81;
                                                }
                                                catch (NumberFormatException v43) {
                                                    throw new NumberFormatException();
                                                }
                                                if (var46_33 == null) continue block59;
                                            }
                                            catch (NumberFormatException v44) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        var50_38 = ProjectionUtil.A.N((Entity)var49_35, var23_17);
                                        try {
                                            try {
                                                v39 = this.d(var14_11);
                                                if (var46_33 != null) break block82;
                                                if (!v39) break block83;
                                            }
                                            catch (NumberFormatException v45) {
                                                throw new NumberFormatException();
                                            }
                                            ProjectionUtil.Y(ProjectionUtil.A, var50_38, this.k(var43_30, var44_31, (byte)var45_32), null, 4, null, var19_15);
                                        }
                                        catch (NumberFormatException v46) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v39 = this.w(var27_19);
                                }
                                try {
                                    try {
                                        if (var46_33 != null) break block84;
                                        if (v39) {
                                        }
                                        break block85;
                                    }
                                    catch (NumberFormatException v47) {
                                        throw new NumberFormatException();
                                    }
                                    ProjectionUtil.B(ProjectionUtil.A, var50_38, RenderUtil.E.e(var34_24, this.k(var43_30, var44_31, (byte)var45_32), (float)this.k(var43_30, var44_31, (byte)var45_32).getAlpha() * WatermarkWidget.0f), null, 4, null, var21_16);
                                }
                                catch (NumberFormatException v48) {
                                    throw new NumberFormatException();
                                }
                            }
                            v39 = this.I(var10_9);
                        }
                        if (var46_33 != null) continue;
                        if (!v39) continue block59;
                        9038851626878195423L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(new Vec3d(0.0, 0.0, 75.0).rotateX(-((float)Math.toRadians(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getPitch()))).rotateY(-((float)Math.toRadians(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getYaw()))).add(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).gameRenderer.getCamera().getCameraPos()), "add(...)");
                        v49 = (short)var31_21;
                        v50 = var50_38.getCenter();
                        1091121871876541924L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v50, "getCenter(...)");
                        7288836698090531388L ^ var2_2;
                        ProjectionUtil.P(ProjectionUtil.A, v49, var32_22, (Vec3d)var51_40, v50, this.k(var43_30, var44_31, (byte)var45_32), null, true, (short)var33_23, 8, null);
                        if (var46_33 != null) break block59;
                        continue block59;
                    }
                    break;
                }
            }
            Search.K = System.currentTimeMillis();
        }
    }

    private final boolean s(long l10, Block block) {
        long l11 = (l10 = b ^ l10) ^ 0x39D497A1A60BL;
        return this.p(l11).G().contains(block);
    }

    private static final boolean j() {
        long l10 = b ^ 0x4B30CFB41ABBL;
        long l11 = l10 ^ 0x738C7B5872D3L;
        return w.Y(l11);
    }

    private static final boolean T() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x1113920B9F22L;
                long l11 = l10 ^ 0x39A70C310FF0L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 48);
                int n12 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)4234378889820208285L, (long)l10);
                try {
                    bl2 = w.c((short)n10, (short)n11, n12);
                    if (callSite != null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final void V() {
        w.U();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable AutoArmor fully structure code
     */
    private static final void z(BlockStateEvent var0) {
        var1Fixall = Search.b ^ 84905418830639L;
        var4_2 = Search.i;
        synchronized (var4_2) {
            block14: {
                var3_3 = ReflectionInterop.a("A", (long)-7579886920877289328L, (long)var1Fixall);
                var5_4 = false;
                var6_6 = var0.getPos().getX() >> 4;
                var7_8 = var0.getPos().getZ() >> 4;
                var8_9 = Search.i;
                var9_10 = false;
                block9: for (T var11_12 : var8_9) {
                    EnumHolder135 = var11_12;
                    do {
                        block13: {
                            block15: {
                                var12_13 = EnumHolder135;
                                var13_14 = false;
                                Proxy = var12_13.a();
                                ShaderManager = var7_8;
                                if (var3_3 != null) break block15;
                                if (Proxy != ShaderManager) ** GOTO lbl-1000
                                try {
                                    block16: {
                                        Proxy = var12_13.u();
                                        if (var3_3 != null) break block13;
                                        break block16;
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = var6_6;
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (Proxy == ShaderManager) {
                                Proxy = 1;
                            } else lbl-1000:
                            // WatermarkWidget sources

                            {
                                Proxy = 0;
                            }
                        }
                        if (Proxy == 0) continue block9;
                        EnumHolder135 = var11_12;
                    } while (var3_3 != null);
                    break block14;
                }
                EnumHolder135 = null;
            }
            try {
                EnumHolder136 = EnumHolder135;
                if (EnumHolder136 == null) ** GOTO lbl58
                EnumHolder136.S(true);
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
lbl58:
            // WatermarkWidget sources

            var5_5 = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable AutoArmor fully structure code
     */
    private static final void K(ChunkDataS2CPacket var0) {
        var1Fixall = Search.b ^ 90029502498168L;
        var4_2 = Search.i;
        synchronized (var4_2) {
            block14: {
                var3_3 = ReflectionInterop.a("A", (long)-6874241425200191801L, (long)var1Fixall);
                var5_4 = false;
                var6_6 = Search.i;
                var7_8 = false;
                block9: for (T var9_10 : var6_6) {
                    EnumHolder135 = var9_10;
                    do {
                        block13: {
                            block15: {
                                var10_11 = EnumHolder135;
                                var11_12 = false;
                                Proxy = var10_11.a();
                                ShaderManager = var0.getChunkZ();
                                if (var3_3 != null) break block15;
                                if (Proxy != ShaderManager) ** GOTO lbl-1000
                                try {
                                    block16: {
                                        Proxy = var10_11.u();
                                        if (var3_3 != null) break block13;
                                        break block16;
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = var0.getChunkZ();
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (Proxy == ShaderManager) {
                                Proxy = 1;
                            } else lbl-1000:
                            // WatermarkWidget sources

                            {
                                Proxy = 0;
                            }
                        }
                        if (Proxy == 0) continue block9;
                        EnumHolder135 = var9_10;
                    } while (var3_3 != null);
                    break block14;
                }
                EnumHolder135 = null;
            }
            try {
                EnumHolder136 = EnumHolder135;
                if (EnumHolder136 == null) ** GOTO lbl56
                EnumHolder136.S(true);
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
lbl56:
            // WatermarkWidget sources

            var5_5 = Unit.INSTANCE;
        }
    }

    private static final boolean j(int n10, int n11, ReflectionUtil79 i92) {
        double d10;
        block2: {
            block3: {
                long l10 = b ^ 0x3F2B3CFB348DL;
                long l11 = l10 ^ 0x1A8612E5E254L;
                int n12 = (int)(l11 >>> 48);
                int n13 = (int)(l11 << 16 >>> 48);
                int n14 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-7967809941570988238L, (long)l10);
                long cfr_ignoredFixall = 0x515C685C9746930FL ^ l10;
                Intrinsics.checkNotNullParameter(i92, "it");
                CallSite callSite2 = callSite;
                try {
                    long cfr_ignored_2 = 0x20B0E634D8B2DE57L ^ l10;
                    double d11 = Math.hypot((double)n10 - (double)i92.u(), (double)n11 - (double)i92.a()) - (double)((((Number)Mc.H((short)((short)n12), (short)((short)n13), (int)n14).options.getViewDistance().getValue()).intValue() + 4) * 16);
                    d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                    if (callSite2 != null) break block2;
                    if (d10 <= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                d10 = 1.0;
                break block2;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    private static final boolean j(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable AutoArmor fully structure code
     */
    private static final void R() {
        EnumHolder135 = var0 = Search.b ^ 29995412980453L;
        var2Fixall = EnumHolder135 ^ 31303819601135L;
        var4_2 = EnumHolder135 ^ 129393295048691L;
        var6_3 = EnumHolder135 ^ 132095463035418L;
        var8_4 = EnumHolder135 ^ 84166387533169L;
        var10_5 = EnumHolder135 ^ 14636328829688L;
        var13_6 = Search.i;
        synchronized (var13_6) {
            block38: {
                var12_7 = ReflectionInterop.a("A", (long)2811516645376352602L, (long)var0);
                var14_8 = false;
                6035061867479035019L ^ var0;
                var15_10 = Search.T.a(var8_4, 1500);
                for (ChunkPos var17_13 : EntityUtil28.o.j(var4_2)) {
                    block46: {
                        block45: {
                            block47: {
                                block56: {
                                    block55: {
                                        block43: {
                                            block44: {
                                                block41: {
                                                    block42: {
                                                        block52: {
                                                            block51: {
                                                                block50: {
                                                                    block40: {
                                                                        var18_14 = Search.i;
                                                                        var19_15 = 0;
                                                                        if (var12_7 != null) break block38;
                                                                        block34: for (T var21_18 : var18_14) {
                                                                            Proxy = var21_18;
                                                                            do {
                                                                                block39: {
                                                                                    block48: {
                                                                                        var22_19 = Proxy;
                                                                                        var23_20 = false;
                                                                                        ShaderManager = var22_19.a();
                                                                                        Internal36 = var17_13.z;
                                                                                        if (var12_7 != null) break block48;
                                                                                        if (ShaderManager != Internal36) ** GOTO lbl-1000
                                                                                        try {
                                                                                            block49: {
                                                                                                ShaderManager = var22_19.u();
                                                                                                if (var12_7 != null) break block39;
                                                                                                break block49;
                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            Internal36 = var17_13.x;
                                                                                        }
                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    if (ShaderManager == Internal36) {
                                                                                        ShaderManager = 1;
                                                                                    } else lbl-1000:
                                                                                    // WatermarkWidget sources

                                                                                    {
                                                                                        ShaderManager = 0;
                                                                                    }
                                                                                }
                                                                                if (ShaderManager == 0) continue block34;
                                                                                Proxy = var21_18;
                                                                            } while (var12_7 != null);
                                                                            break block40;
                                                                        }
                                                                        Proxy = null;
                                                                    }
                                                                    var24_21 = Proxy;
                                                                    EnumHolder137 = var24_21;
                                                                    if (var12_7 != null) break block41;
                                                                    if (EnumHolder137 == null) ** GOTO lbl115
                                                                    break block50;
                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                RenderUtil08 = var15_10;
                                                                if (var12_7 != null) break block42;
                                                                break block51;
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            if (!RenderUtil08) ** GOTO lbl115
                                                            break block52;
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            block53: {
                                                                EnumHolder137 = var24_21;
                                                                if (var12_7 != null) break block41;
                                                                break block53;
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            RenderUtil08 = EnumHolder137.c().isEmpty();
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    if (!RenderUtil08) ** GOTO lbl115
                                                    try {
                                                        block54: {
                                                            Search.i.remove(var24_21);
                                                            if (var12_7 == null) break block43;
                                                            break block54;
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        EnumHolder137 = var24_21;
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    if (var12_7 != null) break block44;
                                                    if (EnumHolder137 == null) break block43;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder137 = var24_21;
                                            }
                                            try {
                                                if (!EnumHolder137.W() && var12_7 == null) continue;
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        var18_14 = Search.w.X(var17_13, var6_3);
                                        if (var12_7 != null) break block45;
                                        if (var24_21 == null) break block47;
                                        break block55;
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v18 = (int)var24_21.W();
                                    if (var12_7 != null) break block46;
                                    break block56;
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    block57: {
                                        if (v18 == 0) break block47;
                                        break block57;
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Search.i.remove(var24_21);
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                            }
                            7288839735275818761L ^ var0;
                            Search.i.add(new ReflectionUtil79(var17_13.x, var17_13.z, (List)var18_14, false, 8, null, var10_5));
                            var19_15 = (int)Mc.f(var2Fixall).getX() >> 4;
                        }
                        v18 = (int)Mc.f(var2Fixall).getZ() >> 4;
                    }
                    var20_17 = v18;
                    Search.i.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, j(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<ReflectionUtil79, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, j(int int su.catlean.ReflectionUtil79 ), (Lsu/catlean/ReflectionUtil79;)Ljava/lang/Boolean;)((int)var19_15, (int)var20_17)));
                    if (var12_7 == null) continue;
                }
                Search.u = true;
            }
            var14_9 = Unit.INSTANCE;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Search.b = KeyCombiner.a(-1403920628200556708L, 6550202486000560174L, MethodHandles.lookup().lookupClass()).a(24412431238131L);
                        EnumHolder135 = var20 = Search.b ^ 137823234838534L;
                        Proxy = EnumHolder135 ^ 45069525207472L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 40);
                        var24_3 = (int)(Proxy << 56 >>> 56);
                        var25_4 = EnumHolder135 ^ 109016960588384L;
                        var27_5 = EnumHolder135 ^ 87267060134599L;
                        var29_6 = EnumHolder135 ^ 75173068166310L;
                        ShaderManager = EnumHolder135 ^ 99818497507437L;
                        var31_7 = (int)(ShaderManager >>> 56);
                        var32_8 = (int)(ShaderManager << 8 >>> 32);
                        var33_9 = (int)(ShaderManager << 40 >>> 40);
                        Internal36 = EnumHolder135 ^ 34452086220692L;
                        var34_10 = (int)(Internal36 >>> 32);
                        var35_11 = (int)(Internal36 << 32 >>> 48);
                        var36_12 = (int)(Internal36 << 48 >>> 48);
                        var37_13 = EnumHolder135 ^ 125429302274436L;
                        var39_14 = EnumHolder135 ^ 95974072297898L;
                        Search.e = new HashMap<K, V>(13);
                        var11_15 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_16 = 1; var12_16 < 8; ++var12_16) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_16] = (byte)(var20 << var12_16 * 8 >>> 56);
                        }
                        var11_15.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_17 = new String[39];
                        var16_18 = 0;
                        var15_19 = "\u00d9W\u00b7\u001d\u00e0\u00d1\r\u0081j\\\u00a7\u00f6\u0099\u009bL-\u0081\u0013J\u00e0\u00fdu\u0093\u0013\u00ce,\u00fa\u00be\u00dfG\u001a1\u0018J\u00cbqvS\u0087\u00b22\u0087J\u00d8\u0097<\u000b\u001f\u0086'\u008at S\u00ba\u00dac\u0018\u0094\u0093\u00cb\u00e0!e\t#\u00d8_E\bH\u009e\u0087o\u00cas\u00cf\u00b8\u0095\u00c2\u00a1\u00d2(\u00fe\u00e7\u00ab\u0092\Translator-\u00cd\u00f88\u00ab\u00bb\u00ba\u00f7\u009d'\u00e3\u00ad\u00d6\u00b3T~\u007f\u00e7\u00faI\u00f0\u00d9\u00d4@B\u0001v\u008bA9\u00bf+O<8\u00f6\u00843n\u0095\u00cfW5s\u00f4i\u00eb\u00edV0\u00ed\u00db\n\u00b2.\u0016\u00ce`\u00ac\u00e9\u00b6&rn\u00ab\u00ce\u0099\u009e\u00d7\u00a8\u008f\u00a3\u008aAU]D?[\u00c3\u00b2\u00e09\u0002\u00d5\u00e5\u00d02\u00d6_\t\u0010Zg5\u000fX\u00db\u00b47\u00b4\u00ae\u00f52\u0016\u00e2[{\u0018\u0019>\u00bco\u00d4\u00e3\u0095w\u00e7\u00a1\u00bb\u001f\u00c8 j\u008f\u00fc\u0098\u00f8o\u00bf\u00d0\u009b\u00be\u0010\u00cc\u00d3<\u00f2\u0011\u0082\u0012\u001d\u00de\u00fb~3\u00bf\u00c5\u00c0\u00f5@\u0004C\u00c9+\u00b8\u00ad\u00d6-iX<-\u00cd+:\u001d8\u00cb\u00ddf\u0004\u00fd\u00fa\u0013\u00eb\u0012\u0080 \"\u00b2s\u00be\u00cb\u0004\u009a\"\u0013_\u00aar$l\u00f2*+\u00d9\u0019\u00e3\u00f0\u00a1\u00c2\u00a6\u00f6n\u00d8\u00ef|\u0086\u00ad\u00be\u00d7@xg\u0010\u0000\u00dduF7\u0082\u00f4\u00f5\u00e4\u0016\u00e2\b\u0015\u00cd`\u0080\u0010\u00f0I4H\u0089x\u0003.\u00f4`V\u00e1\u00b7\u00ee3\u00f5\u00a8\u00cc\u000e\u009ap+\u00e9ee6\u00e2\u00b6N\u0091\u0001\u0083\u0001 \u00a1\u00a5\u00af\rZ\u0015=\u0012\u00c4O\u00fa\u00eeN\u0082\u00ed\u0018T\u0090U\u0088\u00a5\u00aa\u00c0Mt\u0093<\u00c5\u00d2\u001d\u0093r\u00a3\u00c0\u00bd~e\u00fb\u008bI'\u0002\u0096\u0002'l\u00dc\u0001w\u0088\u00db]\u00be\u00d5}\u00ad9\u00b0\u00ffd\u008dX\u00c5d;T\u00fa\u00a8\u00e2N\u00f0\u001e\u00c6Z\u00ab\\K\u00d4\u00e5DW\u0080(\u00a3\u00e90:\u0095\u00bf\u0016J\u00aa\u00fa\u00e1\u00bdT\u0017\u00c0\u0090_\u0013\u0091J;\u009d\u00a9\u0015\u00b8\u0094)\u0012SO\u00a1\u008b\u00d8\u00c0\u00ad\u00b0\u0016\u00fb\u00e3T\u00f8\u008a\u0012\u0010\u00d4\u00a3n,\u0010\u008fb\u00da\u00a9\t\bb=\u00f3\u00e7S\u00caN\u00a6E\u00c6b\\\u00dc\u0010\u007fji\u0013\u0007\u00c7\u00ee\u0018\u00af\u0001a\u00bf\u00e8\u00bc\u0013\u00a8 \u007fg\u00bd\u00cd`\u0012\u00e2\u001c\u0092h<\u00d6\u00ee\u00b1\u00a5\u00d7\u0080\u00e45\u00f4\u00bbs\u00c4JT\u00bap\u00dc\u00cb+\u009f\u00b4\u0010\u00e7\u00c6\u0085\u00c3\u000fB8\u00a5d\u0017Y\u0090fT\u00be\u00fa0\u0000\u008d\u008e\u00eb\u0001\u00e4K\u00c34\u00c62-t\u0014\u00bd4\u009dw\r\u00d1\u000b\b\u00fe'#\\\u00ceqa\u00ac8\u00f9^\u00f2w\u0011\u0082AQ\u00cf\u0015\u0005P\u008f \u00ac{\u00ec\u0010\u00fe\u00a8\u0013W[\u00d2\u0001\u000e=\u00d6\u00b1\u0097Y\u0092\u000b\u00b1 E\u00db\b\u00d4\u00a2\u00ce]\u00e8\u00c3\u0016\u0092\u00ab\u00a8\u0011k}\u0016UX:\u00bdx\u00ea\u0097\u0086\u0007\u009bz1\u001f\u00fa\u00d2H\u00d4vr\u00fa\u00b3Y\u00dc\u00ab{\u00b5o\u00a0\u00b4V\"(U\u0086\u00d3\u008d\u0015Iq\u00d0WQ\u00e1\u00b1i\u00c85PJ\u00c5\u00ac\u00c9?\u00bab\u00cf\u0097\u0017\u00bc[\u0085\u00bbc\u00bb\u00d9t\u001c\u001d\u00e05\u00ee\u0087=kj\u00dd\rFm\u0002\u001d\u00c0\u00a3ya\u0014\u00a84(\u009b\u0086\u00c21\u00db\u00f87\u00e1\u00fc\u008cf\u0004\u00f3\u000b\u00f18\u00ac\u00ad\u001e\u00f5\u00d5`r1\u00f9\u008b\u00c8@\u00b9:\u001d\u00ba\u0092\u00e1Z\u00bc\u00be \t*\u0018\u0013%\u0095G@\u001d\u00d5\u009d\u00d9\u00b0RZ7\u00d0l\u00a8U3.\u0016\u00a8\u0016p\u00d2\u0018\\\u00abiO\u00ecSr\u00d2C\u008c\u00eeq\u00ca[\u0015v\u00a2\u0087\u00cf\u0007\u0085\u0085\u00b0\u009b \u00f0\u000f\u0002\rv\u00d0*\u00ff\"\u00e3\u0005\u00fe\u0082\u00fb\u00b8\b\AutoEz\u00c0\u00a4\u00e6\"x\u00e9\u0005\u00c7<\u001b|\u00f9\u0019\\ N\u00c5\u0093\u000f}\u00bd/\u001f4\u0098V\u00d3W\u00a9\u001c\u0000m\u0012^\u00a4\u00ad{U\u0087ci\u00cc\u00f2g\u0007a\u00cd\u0018\u001dEUh\u008e\u00f26\u00d6\u00ca\u00ebx\u00d2&W\u00ee6\u009aD\u00c7\u00a0\u00c0eo\u000b\u0010\u00e5\u00e40\u0014/iE\u00a8\u00c6\u008c\u00a2oe\u00f1\u00fe,\u0010\u001ab\u00dc\u00c0g\u00bf\u00efV~%\u00a5\u00eb\u00be\r\u00c7d\u0018y\u00f0{V\u0087\u0082_\u00c0\u008c\u00b2\u00da\t\u00b6\u00d1\u00d6;\u00c2\u00df\u00a3\u00cc\u00d5\u00ba1+\u0018\u0094\"\t\u00fd\u00f2+\u00fd\n7\u00dc.\\\u001d\u0000\u00a4M\u00f1\u00dap\u0081 \u0097+L\u0018\u00f3R\u00cc\u000e\u00fb\u0011\u00f7\u00d3\u0093\u008fo\u00c7\u00d6\u0081;L\u0085Nw\u00c5\u0081$:S\u0010\u0097\u00a3\u00bb\u00e5\u00cb\u00d6\u001a}V\tFwI*\u00f6\u0006 q\u008a\u00a8\u00e7\u000e\u00d1]\u007f\u00a4\u00c1)\u00ef\u0006`\u0085\u0016=\u00ca\u001f\u00f7.\u0084\u00eb\u00ffpEu\u0006\u0081\u008a\u00c2\u0098\u0010\u00e2&<Qj\u00d6tZ\u00cap\u00a9\u0002\u00d2\u00c3\u00e5=\u0010\u00af9v|=@\u009aB\u00b4m\u0093\u00e6l\u0004f\u000b F\u00ef\u00fcu.7\u00e5\u0014\u00fd\u0015\r\u00055\u009c\u00b6\u00c1\u0087A\u00bd\u00aec\u00eb\u00f4\\\u00b3m\u009c\u00cf\u0080\u00be\u0014\u00a1\u0010\u009f\u00bc\u008c\u008a4\f\u0014\u00ee\u00b7f\u00bd\u00a2vy\u00c7\u0089 \u0091\u0080c\u00ef\u009b\u00f94\u00a2\u008eh\u00a6`\u00fad\u008fe$\u00c7\u00f7\u00e1e\u0018\u00dc0\u00bb\u0086|u\u00946\u0001\u00b7";
                        var17_20 = "\u00d9W\u00b7\u001d\u00e0\u00d1\r\u0081j\\\u00a7\u00f6\u0099\u009bL-\u0081\u0013J\u00e0\u00fdu\u0093\u0013\u00ce,\u00fa\u00be\u00dfG\u001a1\u0018J\u00cbqvS\u0087\u00b22\u0087J\u00d8\u0097<\u000b\u001f\u0086'\u008at S\u00ba\u00dac\u0018\u0094\u0093\u00cb\u00e0!e\t#\u00d8_E\bH\u009e\u0087o\u00cas\u00cf\u00b8\u0095\u00c2\u00a1\u00d2(\u00fe\u00e7\u00ab\u0092\Translator-\u00cd\u00f88\u00ab\u00bb\u00ba\u00f7\u009d'\u00e3\u00ad\u00d6\u00b3T~\u007f\u00e7\u00faI\u00f0\u00d9\u00d4@B\u0001v\u008bA9\u00bf+O<8\u00f6\u00843n\u0095\u00cfW5s\u00f4i\u00eb\u00edV0\u00ed\u00db\n\u00b2.\u0016\u00ce`\u00ac\u00e9\u00b6&rn\u00ab\u00ce\u0099\u009e\u00d7\u00a8\u008f\u00a3\u008aAU]D?[\u00c3\u00b2\u00e09\u0002\u00d5\u00e5\u00d02\u00d6_\t\u0010Zg5\u000fX\u00db\u00b47\u00b4\u00ae\u00f52\u0016\u00e2[{\u0018\u0019>\u00bco\u00d4\u00e3\u0095w\u00e7\u00a1\u00bb\u001f\u00c8 j\u008f\u00fc\u0098\u00f8o\u00bf\u00d0\u009b\u00be\u0010\u00cc\u00d3<\u00f2\u0011\u0082\u0012\u001d\u00de\u00fb~3\u00bf\u00c5\u00c0\u00f5@\u0004C\u00c9+\u00b8\u00ad\u00d6-iX<-\u00cd+:\u001d8\u00cb\u00ddf\u0004\u00fd\u00fa\u0013\u00eb\u0012\u0080 \"\u00b2s\u00be\u00cb\u0004\u009a\"\u0013_\u00aar$l\u00f2*+\u00d9\u0019\u00e3\u00f0\u00a1\u00c2\u00a6\u00f6n\u00d8\u00ef|\u0086\u00ad\u00be\u00d7@xg\u0010\u0000\u00dduF7\u0082\u00f4\u00f5\u00e4\u0016\u00e2\b\u0015\u00cd`\u0080\u0010\u00f0I4H\u0089x\u0003.\u00f4`V\u00e1\u00b7\u00ee3\u00f5\u00a8\u00cc\u000e\u009ap+\u00e9ee6\u00e2\u00b6N\u0091\u0001\u0083\u0001 \u00a1\u00a5\u00af\rZ\u0015=\u0012\u00c4O\u00fa\u00eeN\u0082\u00ed\u0018T\u0090U\u0088\u00a5\u00aa\u00c0Mt\u0093<\u00c5\u00d2\u001d\u0093r\u00a3\u00c0\u00bd~e\u00fb\u008bI'\u0002\u0096\u0002'l\u00dc\u0001w\u0088\u00db]\u00be\u00d5}\u00ad9\u00b0\u00ffd\u008dX\u00c5d;T\u00fa\u00a8\u00e2N\u00f0\u001e\u00c6Z\u00ab\\K\u00d4\u00e5DW\u0080(\u00a3\u00e90:\u0095\u00bf\u0016J\u00aa\u00fa\u00e1\u00bdT\u0017\u00c0\u0090_\u0013\u0091J;\u009d\u00a9\u0015\u00b8\u0094)\u0012SO\u00a1\u008b\u00d8\u00c0\u00ad\u00b0\u0016\u00fb\u00e3T\u00f8\u008a\u0012\u0010\u00d4\u00a3n,\u0010\u008fb\u00da\u00a9\t\bb=\u00f3\u00e7S\u00caN\u00a6E\u00c6b\\\u00dc\u0010\u007fji\u0013\u0007\u00c7\u00ee\u0018\u00af\u0001a\u00bf\u00e8\u00bc\u0013\u00a8 \u007fg\u00bd\u00cd`\u0012\u00e2\u001c\u0092h<\u00d6\u00ee\u00b1\u00a5\u00d7\u0080\u00e45\u00f4\u00bbs\u00c4JT\u00bap\u00dc\u00cb+\u009f\u00b4\u0010\u00e7\u00c6\u0085\u00c3\u000fB8\u00a5d\u0017Y\u0090fT\u00be\u00fa0\u0000\u008d\u008e\u00eb\u0001\u00e4K\u00c34\u00c62-t\u0014\u00bd4\u009dw\r\u00d1\u000b\b\u00fe'#\\\u00ceqa\u00ac8\u00f9^\u00f2w\u0011\u0082AQ\u00cf\u0015\u0005P\u008f \u00ac{\u00ec\u0010\u00fe\u00a8\u0013W[\u00d2\u0001\u000e=\u00d6\u00b1\u0097Y\u0092\u000b\u00b1 E\u00db\b\u00d4\u00a2\u00ce]\u00e8\u00c3\u0016\u0092\u00ab\u00a8\u0011k}\u0016UX:\u00bdx\u00ea\u0097\u0086\u0007\u009bz1\u001f\u00fa\u00d2H\u00d4vr\u00fa\u00b3Y\u00dc\u00ab{\u00b5o\u00a0\u00b4V\"(U\u0086\u00d3\u008d\u0015Iq\u00d0WQ\u00e1\u00b1i\u00c85PJ\u00c5\u00ac\u00c9?\u00bab\u00cf\u0097\u0017\u00bc[\u0085\u00bbc\u00bb\u00d9t\u001c\u001d\u00e05\u00ee\u0087=kj\u00dd\rFm\u0002\u001d\u00c0\u00a3ya\u0014\u00a84(\u009b\u0086\u00c21\u00db\u00f87\u00e1\u00fc\u008cf\u0004\u00f3\u000b\u00f18\u00ac\u00ad\u001e\u00f5\u00d5`r1\u00f9\u008b\u00c8@\u00b9:\u001d\u00ba\u0092\u00e1Z\u00bc\u00be \t*\u0018\u0013%\u0095G@\u001d\u00d5\u009d\u00d9\u00b0RZ7\u00d0l\u00a8U3.\u0016\u00a8\u0016p\u00d2\u0018\\\u00abiO\u00ecSr\u00d2C\u008c\u00eeq\u00ca[\u0015v\u00a2\u0087\u00cf\u0007\u0085\u0085\u00b0\u009b \u00f0\u000f\u0002\rv\u00d0*\u00ff\"\u00e3\u0005\u00fe\u0082\u00fb\u00b8\b\AutoEz\u00c0\u00a4\u00e6\"x\u00e9\u0005\u00c7<\u001b|\u00f9\u0019\\ N\u00c5\u0093\u000f}\u00bd/\u001f4\u0098V\u00d3W\u00a9\u001c\u0000m\u0012^\u00a4\u00ad{U\u0087ci\u00cc\u00f2g\u0007a\u00cd\u0018\u001dEUh\u008e\u00f26\u00d6\u00ca\u00ebx\u00d2&W\u00ee6\u009aD\u00c7\u00a0\u00c0eo\u000b\u0010\u00e5\u00e40\u0014/iE\u00a8\u00c6\u008c\u00a2oe\u00f1\u00fe,\u0010\u001ab\u00dc\u00c0g\u00bf\u00efV~%\u00a5\u00eb\u00be\r\u00c7d\u0018y\u00f0{V\u0087\u0082_\u00c0\u008c\u00b2\u00da\t\u00b6\u00d1\u00d6;\u00c2\u00df\u00a3\u00cc\u00d5\u00ba1+\u0018\u0094\"\t\u00fd\u00f2+\u00fd\n7\u00dc.\\\u001d\u0000\u00a4M\u00f1\u00dap\u0081 \u0097+L\u0018\u00f3R\u00cc\u000e\u00fb\u0011\u00f7\u00d3\u0093\u008fo\u00c7\u00d6\u0081;L\u0085Nw\u00c5\u0081$:S\u0010\u0097\u00a3\u00bb\u00e5\u00cb\u00d6\u001a}V\tFwI*\u00f6\u0006 q\u008a\u00a8\u00e7\u000e\u00d1]\u007f\u00a4\u00c1)\u00ef\u0006`\u0085\u0016=\u00ca\u001f\u00f7.\u0084\u00eb\u00ffpEu\u0006\u0081\u008a\u00c2\u0098\u0010\u00e2&<Qj\u00d6tZ\u00cap\u00a9\u0002\u00d2\u00c3\u00e5=\u0010\u00af9v|=@\u009aB\u00b4m\u0093\u00e6l\u0004f\u000b F\u00ef\u00fcu.7\u00e5\u0014\u00fd\u0015\r\u00055\u009c\u00b6\u00c1\u0087A\u00bd\u00aec\u00eb\u00f4\\\u00b3m\u009c\u00cf\u0080\u00be\u0014\u00a1\u0010\u009f\u00bc\u008c\u008a4\f\u0014\u00ee\u00b7f\u00bd\u00a2vy\u00c7\u0089 \u0091\u0080c\u00ef\u009b\u00f94\u00a2\u008eh\u00a6`\u00fad\u008fe$\u00c7\u00f7\u00e1e\u0018\u00dc0\u00bb\u0086|u\u00946\u0001\u00b7".length();
                        var14_21 = 32;
                        var13_22 = -1;
lbl41:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_22;
                            RenderUtil08 = var15_19.substring(ReflectionUtil157, ReflectionUtil157 + var14_21);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_17[var16_18++] = Search.b(var19_23).intern();
                            if ((var13_22 += var14_21) < var17_20) {
                                var14_21 = var15_19.charAt(var13_22);
                                ** continue;
                            }
                            var15_19 = "\u00e5\u00eb\u00f0\u0015\u0003\u00a6b\u00b6?}]>\u0016j\u0082\u00caZ\u00dcw\u00e34\u0004C\u00cd\u009b2Iw\u0014\u00b6a\u00ac\u00a5l<.\u0094\u00af\"\u008e\u0018\u00c4<OHYq\u000f7\u00cb\u00dd{\u001c\u009dw\u00e0kO`\u00cb;\u009b\u00d0\u00ee$";
                            var17_20 = "\u00e5\u00eb\u00f0\u0015\u0003\u00a6b\u00b6?}]>\u0016j\u0082\u00caZ\u00dcw\u00e34\u0004C\u00cd\u009b2Iw\u0014\u00b6a\u00ac\u00a5l<.\u0094\u00af\"\u008e\u0018\u00c4<OHYq\u000f7\u00cb\u00dd{\u001c\u009dw\u00e0kO`\u00cb;\u009b\u00d0\u00ee$".length();
                            var14_21 = 40;
                            var13_22 = -1;
lbl55:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_22;
                                RenderUtil08 = var15_19.substring(v10, v10 + var14_21);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl60:
                        // 1 sources

                        while (true) {
                            var18_17[var16_18++] = Search.b(var19_23).intern();
                            if ((var13_22 += var14_21) < var17_20) {
                                var14_21 = var15_19.charAt(var13_22);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_23 = var11_15.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl72:
                        // 1 sources

                        ** continue;
                    }
                }
                Search.c = var18_17;
                Search.d = new String[39];
                Search.k = new HashMap<K, V>(13);
                var0_24 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_25 = 1; var1_25 < 8; ++var1_25) {
                    v13 = v13;
                    v13[var1_25] = (byte)(var20 << var1_25 * 8 >>> 56);
                }
                var0_24.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_26 = new long[19];
                var3_27 = 0;
                var4_28 = "y\u0099{\u00d4\u009eL\u00b0\u0017\u0016sHs\u0003y\u000erp\u00a5\u00b6$\u00fe\u008e\u00f1\u0002\u0099\u0012s\u0004\u009e,AW\u00a3 \u00f6~w\u008c\u009a?\u00e3\u000e$\u00e9'\u0082\u00ecA(\u0081R\u00d1b\u00adT\u008e\u00c1\u00e7!\u0010\u00b0\u00bb5\u0092\u008d\u009fS\u0083b\u0004\u00ac=\u0082\u00f8\u0018\u00edy.\u001a\u00e3=\u0087=\u00ef\u00c7e\u00ccI\u0005\u0098i\u00915h5\u0090Q\u00cf:e\u009ct\u00df\u0093s\u00fb\u0016\u0084\u00a6v`\u00bb,\u001dv\u00b8(\u009e!\u00ceY=\u00d7zu\u00b4\u00fb@\u00edMB\u00e0\tC\u00e3\u00e9";
                var5_29 = "y\u0099{\u00d4\u009eL\u00b0\u0017\u0016sHs\u0003y\u000erp\u00a5\u00b6$\u00fe\u008e\u00f1\u0002\u0099\u0012s\u0004\u009e,AW\u00a3 \u00f6~w\u008c\u009a?\u00e3\u000e$\u00e9'\u0082\u00ecA(\u0081R\u00d1b\u00adT\u008e\u00c1\u00e7!\u0010\u00b0\u00bb5\u0092\u008d\u009fS\u0083b\u0004\u00ac=\u0082\u00f8\u0018\u00edy.\u001a\u00e3=\u0087=\u00ef\u00c7e\u00ccI\u0005\u0098i\u00915h5\u0090Q\u00cf:e\u009ct\u00df\u0093s\u00fb\u0016\u0084\u00a6v`\u00bb,\u001dv\u00b8(\u009e!\u00ceY=\u00d7zu\u00b4\u00fb@\u00edMB\u00e0\tC\u00e3\u00e9".length();
                var2_30 = 0;
                while (true) {
                    var7_31 = var4_28.substring(var2_30, var2_30 += 8).getBytes("ISO-8859-1");
                    v14 = var6_26;
                    v15 = var3_27++;
                    v16 = ((long)var7_31[0] & 255L) << 56 | ((long)var7_31[1] & 255L) << 48 | ((long)var7_31[WatermarkWidget] & 255L) << 40 | ((long)var7_31[3] & 255L) << 32 | ((long)var7_31[4] & 255L) << 24 | ((long)var7_31[5] & 255L) << 16 | ((long)var7_31[6] & 255L) << 8 | (long)var7_31[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_30 < var5_29) ** continue;
                    var4_28 = "x*\rA\u0015\u00b6\u00f4}\u00d7\u00a5\u00c5>;\u00a2N\u0088";
                    var5_29 = "x*\rA\u0015\u00b6\u00f4}\u00d7\u00a5\u00c5>;\u00a2N\u0088".length();
                    var2_30 = 0;
                    while (true) {
                        var7_31 = var4_28.substring(var2_30, var2_30 += 8).getBytes("ISO-8859-1");
                        v14 = var6_26;
                        v15 = var3_27++;
                        v16 = ((long)var7_31[0] & 255L) << 56 | ((long)var7_31[1] & 255L) << 48 | ((long)var7_31[WatermarkWidget] & 255L) << 40 | ((long)var7_31[3] & 255L) << 32 | ((long)var7_31[4] & 255L) << 24 | ((long)var7_31[5] & 255L) << 16 | ((long)var7_31[6] & 255L) << 8 | (long)var7_31[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl112:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_30 < var5_29) ** continue;
                    break block21;
                    break;
                }
            }
            var8_32 = v16;
            var10_33 = var0_24.doFinal(new byte[]{(byte)(var8_32 >>> 56), (byte)(var8_32 >>> 48), (byte)(var8_32 >>> 40), (byte)(var8_32 >>> 32), (byte)(var8_32 >>> 24), (byte)(var8_32 >>> 16), (byte)(var8_32 >>> 8), (byte)var8_32});
            v18 = ((long)var10_33[0] & 255L) << 56 | ((long)var10_33[1] & 255L) << 48 | ((long)var10_33[WatermarkWidget] & 255L) << 40 | ((long)var10_33[3] & 255L) << 32 | ((long)var10_33[4] & 255L) << 24 | ((long)var10_33[5] & 255L) << 16 | ((long)var10_33[6] & 255L) << 8 | (long)var10_33[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl125:
                // 1 sources

                ** continue;
            }
        }
        Search.f = var6_26;
        Search.g = new Integer[19];
        9126500161623991357L ^ var20;
        var46_34 = new KProperty[9];
        193844894242035567L ^ var20;
        1417270678761673041L ^ var20;
        var46_34[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Search.class, "selectedBlocks", "getSelectedBlocks()Lsu/catlean/J05z9;", 0));
        478987946091047088L ^ var20;
        3529326155215421086L ^ var20;
        var46_34[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Search.class, "selectedEntities", "getSelectedEntities()Lsu/catlean/ReflectionUtil158;", 0));
        5682765538029015181L ^ var20;
        3560654292725366095L ^ var20;
        var46_34[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Search.class, "limit", "getLimit()Z", 0));
        2703437926919714949L ^ var20;
        6132676877042316257L ^ var20;
        var46_34[3] = Reflection.property1(new PropertyReference1Impl(Search.class, "limitCount", "getLimitCount()I", 0));
        252467852896029395L ^ var20;
        377726535761839129L ^ var20;
        var46_34[4] = Reflection.property1(new PropertyReference1Impl(Search.class, "mapColor", "getMapColor()Z", 0));
        1319111203792938040L ^ var20;
        1817033702899882909L ^ var20;
        var46_34[5] = Reflection.property1(new PropertyReference1Impl(Search.class, "color", "getColor()Ljava/awt/Color;", 0));
        1012401314381716308L ^ var20;
        5348846634817361751L ^ var20;
        4738735691900849954L ^ var20;
        var46_34[6] = Reflection.property1(new PropertyReference1Impl(Search.class, "tracers", "getTracers()Z", 0));
        6762688670034002196L ^ var20;
        6704196170433342730L ^ var20;
        8586794060269855083L ^ var20;
        var46_34[7] = Reflection.property1(new PropertyReference1Impl(Search.class, "fill", "getFill()Z", 0));
        7288881390534647274L ^ var20;
        2126727542484764299L ^ var20;
        6724440027473259236L ^ var20;
        var46_34[8] = Reflection.property1(new PropertyReference1Impl(Search.class, "outline", "getOutline()Z", 0));
        Search.z = var46_34;
        Search.w = new Search(var22Fixall, var23_2, (byte)var24_3);
        1567895581874034471L ^ var20;
        8681135672852754351L ^ var20;
        Search.l = SettingFactory.K(Search.w, var34_10, "blocks", new J05z9(null, (byte)var31_7, 1, var32_8, null, var33_9), null, (short)var35_11, null, (char)var36_12, 12, null);
        175180700788948773L ^ var20;
        192626443652550093L ^ var20;
        var41_35 = null;
        var42_36 = 12;
        var43_37 = null;
        var44_38 = null;
        var45_39 = new ReflectionUtil158(null, 1, null, var27_5);
        Search.I = SettingFactory.d(Search.w, "entities", var39_14, var45_39, var44_38, var43_37, var42_36, var41_35);
        4443469630679523950L ^ var20;
        192626443652550093L ^ var20;
        Search.W = SettingFactory.R(Search.w, "limit", true, null, null, 12, var29_6, null);
        3968050842373768488L ^ var20;
        1686177387326408664L ^ var20;
        5022016553913733905L ^ var20;
        7288881390534647274L ^ var20;
        Search.m = SettingFactory.o(Search.w, "limit-count", 50, new IntRange(1, 2048), var25_4, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), 8, null);
        7701086649644298634L ^ var20;
        192626443652550093L ^ var20;
        Search.x = SettingFactory.R(Search.w, "map-color", false, null, null, 12, var29_6, null);
        1851840626455784567L ^ var20;
        9179388159389364460L ^ var20;
        1848580053934365863L ^ var20;
        Search.N = SettingFactory.F(Search.w, "color", new Color(170, 0, 0, 120), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), 4, var37_13, null);
        8444516791045481468L ^ var20;
        192626443652550093L ^ var20;
        Search.n = SettingFactory.R(Search.w, "tracers", false, null, null, 12, var29_6, null);
        4569147411785195885L ^ var20;
        192626443652550093L ^ var20;
        Search.o = SettingFactory.R(Search.w, "fill", true, null, null, 12, var29_6, null);
        5631655809667065415L ^ var20;
        192626443652550093L ^ var20;
        Search.X = SettingFactory.R(Search.w, "outline", true, null, null, 12, var29_6, null);
        Search.i = new ArrayList<E>();
        Search.P = Executors.newSingleThreadExecutor();
        Search.T = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1BC2;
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
                throw new RuntimeException("su/catlean/Search", exception);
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
            Search.d[n11] = Search.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Search.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Search" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D67;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Search", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Search.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Search.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Search" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Search.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Search.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

