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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder71;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.InteractionManagerAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;
import su.catlean.WorldUtil09;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class BreakEsp
extends ModuleBase {
    @NotNull
    public static final BreakEsp o;
    static final KProperty[] B;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final LambdaFn43 w;
    @NotNull
    private static final LambdaFn43 z;
    @NotNull
    private static final LambdaFn43 M;
    private static float k;
    private static float O;
    @NotNull
    private static final CopyOnWriteArrayList d;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    private BreakEsp(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x472D28CC1658L;
        long cfr_ignored_0 = 0x53F45B2C0870747DL ^ l10;
        super(l11, "break-esp", CategoryRegistry.W(), null, 4, null);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6BCB082B5465L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, B[0], (short)n11, n12);
    }

    private final EnumHolder71 v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x78F6CF85EC82L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder71)((Object)I.k((short)n10, this, B[1], (short)n11, n12));
    }

    private final Color m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7EFD8005A301L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)w.k((short)n10, this, B[WatermarkWidget], (short)n11, n12);
    }

    private final Color A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7D45A2C6D79L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)z.k((short)n10, this, B[3], (short)n11, n12);
    }

    private final Color C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1220BD4AE5B6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)M.k((short)n10, this, B[4], (short)n11, n12);
    }

    @Flow
    private final void z(ReceivePacket receivePacket) {
        block22: {
            int n10;
            String string;
            long l10;
            long l11;
            block23: {
                long l12;
                long l13;
                block21: {
                    long l14 = l11 = b ^ 0x68E1712646A6L;
                    l13 = l14 ^ 0x4447FB7D19B0L;
                    long l15 = l14 ^ 0x31DA543BE01EL;
                    l10 = l14 ^ 0x241F2A143103L;
                    l12 = l14 ^ 0x7DC90A7296A2L;
                    string = "[Ljava.lang.String;@2152fde5";
                    try {
                        try {
                            n10 = this.u(l15);
                            if (string == null) break block21;
                            if (n10 == 0) break block22;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        n10 = receivePacket.getPacket() instanceof BlockBreakingProgressS2CPacket;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (string == null) break block23;
                        if (n10 != 0) {
                        }
                        break block22;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    double d10 = ((BlockBreakingProgressS2CPacket)receivePacket.getPacket()).getPos().toCenterPos().squaredDistanceTo(this.W(l12, (Entity)Mc.f(l13))) - 144.0;
                    n10 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (n10 <= 0) {
                boolean bl2;
                block26: {
                    Iterable iterable;
                    block24: {
                        Iterable iterable2;
                        block25: {
                            iterable2 = d;
                            boolean bl3 = false;
                            try {
                                try {
                                    try {
                                        try {
                                            iterable = iterable2;
                                            if (string == null) break block24;
                                            if (!(iterable instanceof Collection)) break block25;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        iterable = (Collection)iterable2;
                                        if (string == null) break block24;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (!iterable.isEmpty()) break block25;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bl2 = false;
                                break block26;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        iterable = iterable2;
                    }
                    for (Object t10 : iterable) {
                        WorldUtil09 zp2 = (WorldUtil09)t10;
                        boolean bl4 = false;
                        boolean bl5 = Intrinsics.areEqual(zp2.f(), ((BlockBreakingProgressS2CPacket)receivePacket.getPacket()).getPos());
                        while (bl5) {
                            bl5 = true;
                            if (string == null) continue;
                            break block26;
                        }
                    }
                    bl2 = false;
                }
                if (!bl2) {
                    BlockPos blockPos = ((BlockBreakingProgressS2CPacket)receivePacket.getPacket()).getPos();
                    long cfr_ignoredFixall = 0x19DC7B620772F512L ^ l11;
                    Intrinsics.checkNotNullExpressionValue(blockPos, "getPos(...)");
                    long cfr_ignored_2 = 0x36EC40A071F70FFL ^ l11;
                    DefaultConstructorMarker defaultConstructorMarker = null;
                    int n11 = 6;
                    float f10 = 0.0f;
                    float f11 = 0.0f;
                    BlockPos blockPos2 = blockPos;
                    d.add(new WorldUtil09(l10, blockPos2, f11, f10, n11, defaultConstructorMarker));
                }
            }
        }
    }

    @Flow
    private final void h(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = b ^ 0x17D28EF51D61L;
        long l11 = l10 ^ 0x55C0E0062FD7L;
        d.removeIf(arg_0 -> BreakEsp.p(BreakEsp::K, arg_0));
        O = k;
        ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.r(l11);
        long cfr_ignored_0 = 0x4324D1707A44DBE0L ^ l10;
        Intrinsics.checkNotNull(clientPlayerInteractionManager, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.InteractionManagerAccessor");
        k = ((InteractionManagerAccessor)clientPlayerInteractionManager).getCurBlockDamageMP();
    }

    @Flow
    public final void L(@NotNull Render3DEvent e10) {
        Iterable iterable;
        String string;
        long l10;
        long l11;
        long l12;
        block19: {
            boolean bl2;
            block21: {
                HitResult hitResult;
                long l13;
                int n10;
                int n11;
                int n12;
                block20: {
                    int n13;
                    int n14;
                    int n15;
                    block18: {
                        long l14 = l12 = b ^ 0x2D9FF1E482A5L;
                        long l15 = l14 ^ 0x6122A93A9806L;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 32);
                        n10 = (int)(l15 << 48 >>> 48);
                        l13 = l14 ^ 0x6F8D9F17B013L;
                        long l16 = l14 ^ 0x23ABF142AD60L;
                        n15 = (int)(l16 >>> 48);
                        n14 = (int)(l16 << 16 >>> 48);
                        n13 = (int)(l16 << 32 >>> 32);
                        l11 = l14 ^ 0x70232D15B643L;
                        l10 = l14 ^ 0x4E55D5183223L;
                        Intrinsics.checkNotNullParameter(e10, "e");
                        string = "[Ljava.lang.String;@2152fde5";
                        try {
                            try {
                                hitResult = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).crosshairTarget;
                                if (string == null) break block18;
                                if (hitResult == null) break block19;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            hitResult = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).crosshairTarget;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            if (string == null) break block20;
                            if (!(hitResult instanceof BlockHitResult)) break block19;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        HitResult hitResult2 = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).crosshairTarget;
                        hitResult = hitResult2;
                        long cfr_ignored_0 = 0xC9D56DAE5907031L ^ l12;
                        Intrinsics.checkNotNull(hitResult2, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                BlockPos blockPos = ((BlockHitResult)hitResult).getBlockPos();
                long cfr_ignoredFixall = 0x696FAB7ABF5E638AL ^ l12;
                Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
                iterable = blockPos;
                try {
                    try {
                        bl2 = Mc.r(l13).isBreakingBlock();
                        if (string == null) break block21;
                        if (!bl2) break block19;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl2 = Mc.i((char)n12, n11, (short)n10).isAir((BlockPos)iterable);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (!bl2) {
                    this.D((BlockPos)iterable, RangesKt.coerceIn(RenderUtil.E.i(O, k, RenderUtil.E.h(l10)), 0.0f, 1.0f), l11);
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        iterable = d;
        boolean bl3 = false;
        for (Object t10 : iterable) {
            WorldUtil09 zp2 = (WorldUtil09)t10;
            boolean bl4 = false;
            try {
                o.D(zp2.f(), RangesKt.coerceIn(RenderUtil.E.i(zp2.b(), zp2.q(), RenderUtil.E.h(l10)), 0.0f, 1.0f), l11);
                if (string == null) break;
                if (string != null) continue;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            ReflectionInterop.a("A", (Object)new int[1], (long)-2407741813594120914L, (long)l12);
            break;
        }
    }

    private final void D(BlockPos blockPos, float f10, long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x7FB5B0CA59AAL;
        long l13 = l11 ^ 0x4CCF011F3826L;
        long l14 = l11 ^ 0x35E6DB36F65EL;
        long l15 = l11 ^ 0x50DCDA0EA773L;
        long l16 = l11 ^ 0x12F1A6AC931EL;
        int n10 = (int)(l16 >>> 32);
        int n11 = (int)(l16 << 32 >>> 48);
        int n12 = (int)(l16 << 48 >>> 48);
        long l17 = l11 ^ 0x145379E07038L;
        long l18 = l11 ^ 0x74751B3700F7L;
        long l19 = l11 ^ 0x20123C507E91L;
        long l20 = l11 ^ 0x4250C6E09D4L;
        Box box = this.n(blockPos, l20, f10);
        ProjectionUtil.Y(ProjectionUtil.A, box, RenderUtil.E.c(l12, this.m(l13), this.A(l14), f10), null, 4, null, l17);
        ProjectionUtil.B(ProjectionUtil.A, box, RenderUtil.E.e(l15, RenderUtil.E.c(l12, this.m(l13), this.A(l14), f10), 1.0f), null, 4, null, l18);
        String string = (int)(f10 * (float)BreakEsp.c("b", (int)8953, (long)(0xAD98C8D7A3EDEB8L ^ l10))) + "%";
        Vec3d vec3d = box.getCenter();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)BreakEsp.b("x", (int)26730, (long)(0x29898967A2D36D4BL ^ l10))));
        ProjectionUtil.Q(ProjectionUtil.A, string, vec3d, n10, this.C(l19), 0.0f, (char)n11, 0.0f, (short)n12, false, null, (int)BreakEsp.c("b", (int)15954, (long)(0xE6F9E00AFE34214L ^ l10)), null);
    }

    /*
     * Exception decompiling
     */
    private final Box n(BlockPos var1Fixall, long var2_2, float var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    private static final boolean K(WorldUtil09 zp2) {
        long l10 = b ^ 0x2A82B759FEE6L;
        long l11 = l10 ^ 0xB23F64A1090L;
        return zp2.w(l11);
    }

    private static final boolean p(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BreakEsp.b = KeyCombiner.a(5943248804556705186L, 5461376701648549313L, MethodHandles.lookup().lookupClass()).a(76150045179686L);
                        EnumHolder135 = var20 = BreakEsp.b ^ 97551201718961L;
                        var22Fixall = EnumHolder135 ^ 132031036319998L;
                        var24_2 = EnumHolder135 ^ 81527722684173L;
                        var26_3 = EnumHolder135 ^ 80583929290645L;
                        var28_4 = EnumHolder135 ^ 136801015878191L;
                        BreakEsp.f = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[21];
                        var16_8 = 0;
                        var15_9 = "+\u00f0n\u00fd_\u00cd\u0082\u00a0f\fsqu\u00f1L\u007f\u00c4\u00a1\u0005\u009d\u00af*tD\u00061\u000b\u00a7\u00c9e\u00e5Exs\r|f2\u00fe\u008b\u0010*\u00d3\u00d0\u0094\u00e0\u0010\u0007\u0080OZ\u0090\u00b9\u00a9\u008a\u008f\u00c2V\u0017\\\t&\u00bc\u0099|p\u00ea\u0006\u0096y\u00034\u0088G\u009c\u00f2\u00ff|\u00c3\u00ae\u00b7M+X\u008f\u0010\u0088 \u001bY\u0016_\u0081\u00e2uK\u00e3K\rG\u00f5\u00af\u00d0\u00b7j\u001fL\u00182\u0016\u00d1~\u00b9\u00fa\u00a5u-:\u0019\u0016\u00c4e\u0090\u007f\u0017\u00bf\u007f\u00fa\u00f8dB\u0085\u00d0\u00fe\u00c8\u00d7^\u00f8\u008cd\u00ef*\u0086F\u00b1L\u0095%\u00faKP\u00a0)m\u00df\u00a3P\u00b8\u00ed\u009cK\u00eewN\u00f0\u00b1%!\u00f8H\n\u0004\u001e\u00ef\u0013\u00c8\u00ec\u0010\u0080b\u00ef\u00b6|\u00dd$\u00d7\u00fa\u000b\u00fc5\u00d4hV\u00888\u00d3\u00b6P\b\u00c4\u00cf\u0012\u00fe\u00f4\u00cfW\u0080kV@F\u0093B\u00bb\u00ce\u00e7\u0081\"-\u00de\u00fb7\u00a2\u00e5\u009f\u008a5i\u0098\u0087\u001e\u00b0\u009a\u0080\u00ee\fl\u00cbf\u00e2\u0090\u0014\u00bd\u000f\u00b9\u0095\u00e1 \r\u00ea\u0080\u0018\u00c9\u00b2\u00a4\u00c6\u008d\u0014\n>\u007fUd\u00ef\u001a`\u00e4\u00da-F\u0012\u0017x\u008bC\u0083\u00103\u00ccKV\u0000\u0007\u00d8\u00fe\u00f4\u00b5\u00da\u0091\u000f\u00fc\u008b?\u0018\u00f3\u00c5\u00a7w\u00c4\u0004x\u0088\u0095\u00db\\\u0083\u00d3\u0016\u00cc\u0017/\u0093&\u00d7\u00ce]\u0099\u0010\u0018\u009c\u008c\u000e\u0002Q\u0014\u00b1\u008d\u0081\u0013\u009b\u00be\u00eeB\u00aeW\u00aak\u00bd\u00cc\u00ba\u00d0MU\u0010\u0017\u00b6>\u000e:\u00a6\u008d3[\u00ba\u00d4\u00d9q\u0090\u00e3s\u0098\u00d2L\u008d\u008f\u00a1\u00f0\u0014\u0081\u00ee\u000f\u009cG\u00b8\u009dQ\u00a4\u00e0\"\u007f\u00d6\u0083\u00df\u00bb\u0081\u00bd@A\t/n\u00f4\u009fj\u00acn\u009c\u00cb\u00b3J\u0090\u00c3S<OBFSTR\u00979\u0096&\u00dc\u00ff\u00e1\u00e8\u0014\u00a0\u0019\u00db\u00db2\u0090\u0089\u00e7\u0087\u00f1=\u0097VM\u0096p+\u0011\u00b3\u009a\u0091\u00f5\u0080\u00fd\u00e0ay\u0094E\u0082\u00b3O\u0082\u00a9\u009fQ<|Y\u001f\b\u00e5\u00db$/\u0019&l\u0095o\u0000\u00dd\u0005?\u00c2\u00d5\u00ce\u0016\u00c7\u00f5\u00dd\u00bb'\fzL\u00df\u009fg\u00a69\u00a0\u0005\u00b8\u00eb\u00a1\u0011\u00b4w\u0011\u0003P\u00bdtq\u00a9<\u0006\u0016\u008d~\u00072\u00ba~\u001a\u0002x(4V7\u00de\u00e38\u0019\u00fb\fj\u00f3\u001d!\u001bf\u00bb\u00a0\u0013pg\u00e3u\u008by\u009a\u008e\u00d6&K\u0080\u00c92F\b\u0083\u0004Z\u00a6L\u00fc\u0018\u0017;\u00e3\u0015U\u008b\u0000W:I\u0082\u00f8?WatermarkWidget\u00d1\u00f6\u001e\u00d5\u00dd\u00f0*R\u00aa\u00de\u0010Y\u00b4\u00fdL\u008c\u008dP\u00aa,\u008a\u00ec\u008b\u000e>\u008c\u00d4\u0018\u0082\bB\u00ea\u00c0\u0088\u00caE60\u0093\u00aa<\u001ap\u001f\u00f8\u008b?}\u00f3\u00d4\u00b2[0\u00a1\u00da\u00bb0\u00ee\u0092\u001a\u00b8M\u0084la\u000f\t\u00a7,\u0003Cr\u00fbzw,\u00e1'\u00cczap8\u00da\u00b8\u00d3$O\u00ffc\f\u00b9\u00da\u0090\u00c6\u00af]|q\u001f\u0093\u0010t`@\u00d6b\u0003Z\u00df\u008a\u00df\u009c\u0082[\u0082\u00aa\u00008\u00e6d+\u00aeq\u0012\u00f6;^\u0090H\u0082\u00fc\u0018II\u0002.\u00e2n\u00b9\u00e3%\u00f1\\\u00d7\u00df>DC\t\u001e\u00d4\u00ac\u009f\u0014\u00f7\u00b8\u00f3F:\u000e\u0019\u00f8\u00c4\u00a5\u00a1\u00e9Y\u0006\u00c0G\u00b4\u00c9\u0012\t \u0012\u001e\u001f\u00f8\u00c6\t\u00fb\u00da\u009d\u0015\u0017^\u000f\u00e7\u009fp\u00bcF\u009c\u00ce\u0090\u00e4\u00a5\u00caa\u0088\u001d!^\u00a7\u00f9\u00ba\u0018\u009cE\u0005\u0096\u0093\u00cd\u00e4\u0015\u00af\u00fbf\u0082dU\u00d4\u00e3{\u00fe\b\u00ea\u00edf\u0011\u0003";
                        var17_10 = "+\u00f0n\u00fd_\u00cd\u0082\u00a0f\fsqu\u00f1L\u007f\u00c4\u00a1\u0005\u009d\u00af*tD\u00061\u000b\u00a7\u00c9e\u00e5Exs\r|f2\u00fe\u008b\u0010*\u00d3\u00d0\u0094\u00e0\u0010\u0007\u0080OZ\u0090\u00b9\u00a9\u008a\u008f\u00c2V\u0017\\\t&\u00bc\u0099|p\u00ea\u0006\u0096y\u00034\u0088G\u009c\u00f2\u00ff|\u00c3\u00ae\u00b7M+X\u008f\u0010\u0088 \u001bY\u0016_\u0081\u00e2uK\u00e3K\rG\u00f5\u00af\u00d0\u00b7j\u001fL\u00182\u0016\u00d1~\u00b9\u00fa\u00a5u-:\u0019\u0016\u00c4e\u0090\u007f\u0017\u00bf\u007f\u00fa\u00f8dB\u0085\u00d0\u00fe\u00c8\u00d7^\u00f8\u008cd\u00ef*\u0086F\u00b1L\u0095%\u00faKP\u00a0)m\u00df\u00a3P\u00b8\u00ed\u009cK\u00eewN\u00f0\u00b1%!\u00f8H\n\u0004\u001e\u00ef\u0013\u00c8\u00ec\u0010\u0080b\u00ef\u00b6|\u00dd$\u00d7\u00fa\u000b\u00fc5\u00d4hV\u00888\u00d3\u00b6P\b\u00c4\u00cf\u0012\u00fe\u00f4\u00cfW\u0080kV@F\u0093B\u00bb\u00ce\u00e7\u0081\"-\u00de\u00fb7\u00a2\u00e5\u009f\u008a5i\u0098\u0087\u001e\u00b0\u009a\u0080\u00ee\fl\u00cbf\u00e2\u0090\u0014\u00bd\u000f\u00b9\u0095\u00e1 \r\u00ea\u0080\u0018\u00c9\u00b2\u00a4\u00c6\u008d\u0014\n>\u007fUd\u00ef\u001a`\u00e4\u00da-F\u0012\u0017x\u008bC\u0083\u00103\u00ccKV\u0000\u0007\u00d8\u00fe\u00f4\u00b5\u00da\u0091\u000f\u00fc\u008b?\u0018\u00f3\u00c5\u00a7w\u00c4\u0004x\u0088\u0095\u00db\\\u0083\u00d3\u0016\u00cc\u0017/\u0093&\u00d7\u00ce]\u0099\u0010\u0018\u009c\u008c\u000e\u0002Q\u0014\u00b1\u008d\u0081\u0013\u009b\u00be\u00eeB\u00aeW\u00aak\u00bd\u00cc\u00ba\u00d0MU\u0010\u0017\u00b6>\u000e:\u00a6\u008d3[\u00ba\u00d4\u00d9q\u0090\u00e3s\u0098\u00d2L\u008d\u008f\u00a1\u00f0\u0014\u0081\u00ee\u000f\u009cG\u00b8\u009dQ\u00a4\u00e0\"\u007f\u00d6\u0083\u00df\u00bb\u0081\u00bd@A\t/n\u00f4\u009fj\u00acn\u009c\u00cb\u00b3J\u0090\u00c3S<OBFSTR\u00979\u0096&\u00dc\u00ff\u00e1\u00e8\u0014\u00a0\u0019\u00db\u00db2\u0090\u0089\u00e7\u0087\u00f1=\u0097VM\u0096p+\u0011\u00b3\u009a\u0091\u00f5\u0080\u00fd\u00e0ay\u0094E\u0082\u00b3O\u0082\u00a9\u009fQ<|Y\u001f\b\u00e5\u00db$/\u0019&l\u0095o\u0000\u00dd\u0005?\u00c2\u00d5\u00ce\u0016\u00c7\u00f5\u00dd\u00bb'\fzL\u00df\u009fg\u00a69\u00a0\u0005\u00b8\u00eb\u00a1\u0011\u00b4w\u0011\u0003P\u00bdtq\u00a9<\u0006\u0016\u008d~\u00072\u00ba~\u001a\u0002x(4V7\u00de\u00e38\u0019\u00fb\fj\u00f3\u001d!\u001bf\u00bb\u00a0\u0013pg\u00e3u\u008by\u009a\u008e\u00d6&K\u0080\u00c92F\b\u0083\u0004Z\u00a6L\u00fc\u0018\u0017;\u00e3\u0015U\u008b\u0000W:I\u0082\u00f8?WatermarkWidget\u00d1\u00f6\u001e\u00d5\u00dd\u00f0*R\u00aa\u00de\u0010Y\u00b4\u00fdL\u008c\u008dP\u00aa,\u008a\u00ec\u008b\u000e>\u008c\u00d4\u0018\u0082\bB\u00ea\u00c0\u0088\u00caE60\u0093\u00aa<\u001ap\u001f\u00f8\u008b?}\u00f3\u00d4\u00b2[0\u00a1\u00da\u00bb0\u00ee\u0092\u001a\u00b8M\u0084la\u000f\t\u00a7,\u0003Cr\u00fbzw,\u00e1'\u00cczap8\u00da\u00b8\u00d3$O\u00ffc\f\u00b9\u00da\u0090\u00c6\u00af]|q\u001f\u0093\u0010t`@\u00d6b\u0003Z\u00df\u008a\u00df\u009c\u0082[\u0082\u00aa\u00008\u00e6d+\u00aeq\u0012\u00f6;^\u0090H\u0082\u00fc\u0018II\u0002.\u00e2n\u00b9\u00e3%\u00f1\\\u00d7\u00df>DC\t\u001e\u00d4\u00ac\u009f\u0014\u00f7\u00b8\u00f3F:\u000e\u0019\u00f8\u00c4\u00a5\u00a1\u00e9Y\u0006\u00c0G\u00b4\u00c9\u0012\t \u0012\u001e\u001f\u00f8\u00c6\t\u00fb\u00da\u009d\u0015\u0017^\u000f\u00e7\u009fp\u00bcF\u009c\u00ce\u0090\u00e4\u00a5\u00caa\u0088\u001d!^\u00a7\u00f9\u00ba\u0018\u009cE\u0005\u0096\u0093\u00cd\u00e4\u0015\u00af\u00fbf\u0082dU\u00d4\u00e3{\u00fe\b\u00ea\u00edf\u0011\u0003".length();
                        var14_11 = 48;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = BreakEsp.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\r\u00bd\u00e0\u00dc\u00e1l(M\u008d\u0083\u00e5\u00e9\u0015v\u00d4W \u0099\u00efG\u009b.\u00cd\u00c1\u00da\u0019\u00c7\u008b\u0098\u000f\u00da\u00c0\u00fc2P\u00b7\u008bRP\u00e88\u00d7F.\u00eb\u0005\u00c8T\u00d7";
                            var17_10 = "\r\u00bd\u00e0\u00dc\u00e1l(M\u008d\u0083\u00e5\u00e9\u0015v\u00d4W \u0099\u00efG\u009b.\u00cd\u00c1\u00da\u0019\u00c7\u008b\u0098\u000f\u00da\u00c0\u00fc2P\u00b7\u008bRP\u00e88\u00d7F.\u00eb\u0005\u00c8T\u00d7".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = BreakEsp.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                BreakEsp.c = var18_7;
                BreakEsp.e = new String[21];
                BreakEsp.m = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[8];
                var3_17 = 0;
                var4_18 = "\u00b7$\u008c\u0007,\u00fe\u00e5\u00fbp\u00d8\u00e09Ql<\u00b6!\u00c4ZL\\\u00feh\u00c3d\u0019,\u008f\u00cb\u0083W\u0087\u0016\u00a8\u00eb\u00b0\r\u0091>\u000b4\u00c3\u00f8\u00da\u00ad\u00d4\u001bQ";
                var5_19 = "\u00b7$\u008c\u0007,\u00fe\u00e5\u00fbp\u00d8\u00e09Ql<\u00b6!\u00c4ZL\\\u00feh\u00c3d\u0019,\u008f\u00cb\u0083W\u0087\u0016\u00a8\u00eb\u00b0\r\u0091>\u000b4\u00c3\u00f8\u00da\u00ad\u00d4\u001bQ".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "V\u000b\u00f6ffl\u00bf*3D\u0012J\u00fbzx\u00b2";
                    var5_19 = "V\u000b\u00f6ffl\u00bf*3D\u0012J\u00fbzx\u00b2".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        BreakEsp.i = var6_16;
        BreakEsp.l = new Integer[8];
        var30_24 = new KProperty[5];
        6357881892778625357L ^ var20;
        3116584480494045580L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(BreakEsp.class, "external", "getExternal()Z", 0));
        6933835110277226716L ^ var20;
        4336356267614392417L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(BreakEsp.class, "mode", "getMode()Lsu/catlean/EnumHolder71;", 0));
        3127235712457635397L ^ var20;
        4188614267773096771L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(BreakEsp.class, "primary", "getPrimary()Ljava/awt/Color;", 0));
        1419578278431545665L ^ var20;
        8092780893117451304L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(BreakEsp.class, "secondary", "getSecondary()Ljava/awt/Color;", 0));
        6658596676134785264L ^ var20;
        7248690747206596542L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(BreakEsp.class, "text", "getText()Ljava/awt/Color;", 0));
        BreakEsp.B = var30_24;
        BreakEsp.o = new BreakEsp(var26_3);
        2223547706729524981L ^ var20;
        667139391425240482L ^ var20;
        BreakEsp.g = SettingFactory.R(BreakEsp.o, "external", true, null, null, 12, var24_2, null);
        9156608797314957943L ^ var20;
        25090887994837777L ^ var20;
        BreakEsp.I = SettingFactory.M((ModuleApi)BreakEsp.o, "mode", EnumHolder71.SHRINK, null, null, 12, null, var22Fixall);
        5400269251466788352L ^ var20;
        327271231521919222L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        6037821806326514396L ^ var20;
        25090887994837777L ^ var20;
        BreakEsp.w = SettingFactory.F(BreakEsp.o, "primary", new Color(255, 255, 255, 100), null, null, 12, var28_4, null);
        3781753591138503178L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        6037821806326514396L ^ var20;
        25090887994837777L ^ var20;
        BreakEsp.z = SettingFactory.F(BreakEsp.o, "secondary", new Color(255, 255, 255, 100), null, null, 12, var28_4, null);
        6723030772274449441L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        7400297692956054929L ^ var20;
        25090887994837777L ^ var20;
        BreakEsp.M = SettingFactory.F(BreakEsp.o, "text", new Color(255, 255, 255, 255), null, null, 12, var28_4, null);
        BreakEsp.d = new CopyOnWriteArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x31C1;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BreakEsp", exception);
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
            BreakEsp.e[n11] = BreakEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BreakEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BreakEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x48A1;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BreakEsp", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BreakEsp.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BreakEsp.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BreakEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BreakEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BreakEsp.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

