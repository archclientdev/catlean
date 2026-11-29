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

import com.google.common.collect.Queues;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder20;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.PacketUtil01;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.PacketUtil03;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder101;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.WorldUtil08;
import su.catlean.AirPlace;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Scaffold
extends ModuleBase {
    @NotNull
    public static final Scaffold o;
    static final KProperty[] T;
    @NotNull
    private static final LambdaFn41 J;
    @NotNull
    private static final LambdaFn41 v;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final ReflectionUtil84 i;
    @Nullable
    private static WorldUtil08 s;
    private static int S;
    @Nullable
    private static Rotation R;
    private static boolean t;
    @NotNull
    private static final ConcurrentLinkedQueue c;
    @NotNull
    private static final ConcurrentLinkedQueue W;
    @NotNull
    private static final ReflectionUtil84 m;
    @NotNull
    private static final BlockPos[] I;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] q;
    private static final Map r;

    private Scaffold(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xCBD36C7B850L;
        long cfr_ignored_0 = 0x6A2408C23A1E370FL ^ l10;
        super(l11, "scaffold", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder101 V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5D2B706C2CEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder101)((Object)J.k((short)n10, this, T[0], (short)n11, n12));
    }

    private final c Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5943DB2FF6BDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (c)((Object)v.k((short)n10, this, T[1], (short)n11, n12));
    }

    private final boolean d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4EF83DE3FB3EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, T[WatermarkWidget], (short)n11, n12);
    }

    private final boolean M(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x4C9F83730FD6L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n11, this, T[3], (short)n12, n13);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6C7323E80128L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, T[4], (short)n11, n12);
    }

    private final boolean k(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x73C90A65A98EL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n12, this, T[5], (short)n13, n14);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x561FEE716431L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, T[Scaffold.c("g", (int)9630, (long)(0x5984C986CF4CF05AL ^ l10))], (short)n11, n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4F1CBC4912FDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, T[Scaffold.c("g", (int)22741, (long)(0x5BF44806B87DFBDEL ^ l10))], (short)n11, n12);
    }

    private final boolean G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x9B423B270A4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, T[Scaffold.c("g", (int)5405, (long)(0x4C5D13708909D45AL ^ l10))], (short)n11, n12);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x79FE5B297660L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, T[Scaffold.c("g", (int)15664, (long)(0x3F99BE49EBF1FABBL ^ l10))], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x25843867A4EBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x659FEBD1D433E3EL ^ l10;
        return (Boolean)L.k((short)n10, this, T[10], (short)n11, n12);
    }

    private final boolean C(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x5A99BFB8AF47L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n12, this, T[Scaffold.c("g", (int)31476, (long)(0x2DAC5B0CD0C3E45BL ^ l10))], (short)n13, n14);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x44409FC53L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, T[Scaffold.c("g", (int)327, (long)(0x3E4F17D208D5CCFEL ^ l10))], (short)n11, n12);
    }

    private final boolean b(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5F8F489C49B4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n10, this, T[Scaffold.c("g", (int)14582, (long)(0x59B6E6E90910C0A5L ^ l10))], (short)n11, n12);
    }

    @Override
    public void n(long l10) {
        S = (int)Scaffold.c("g", (int)23517, (long)(0x4C1D12B5BD2EBB6BL ^ l10));
    }

    @Override
    public void a(long l10) {
        block6: {
            block7: {
                long l11 = l10;
                long l12 = l11 ^ 0x555258559A18L;
                long l13 = l11 ^ 0x2C622F204869L;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)4301783557639203055L, (long)l10);
                try {
                    try {
                        try {
                            if (callSite != false) break block6;
                            if (!t) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (l10 < 0L) break block6;
                        if (RenderUtil01.O((int)Scaffold.c("g", (int)31428, (long)(0x10669F42B4FA0344L ^ l10)), l12)) break block7;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey.setPressed(false);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            this.L();
        }
    }

    @Flow(priority=-10)
    private final void H(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = b ^ 0x5FBD11C9EFE5L;
        long l11 = l10 ^ 0x43EF3D3E5B30L;
        int n10 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        this.w((char)n10, l12);
    }

    /*
     * Exception decompiling
     */
    private final void w(char var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [54[TRYBLOCK]], but top level block is 61[SWITCH]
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

    private final boolean S(long l10, int n10) {
        boolean bl2;
        block19: {
            block20: {
                Object object;
                CallSite callSite;
                long l11;
                int n11;
                int n12;
                int n13;
                block17: {
                    block18: {
                        long l13 = l10 = b ^ l10;
                        l13 = l13 ^ 0x34A95F475BD7L;
                        n13 = (int)(l13 >>> 48);
                        n12 = (int)(l13 << 16 >>> 32);
                        n11 = (int)(l13 << 48 >>> 48);
                        l11 = l12 ^ 0x54B28DC21E62L;
                        callSite = ReflectionInterop.a("A", (long)2097405402830022149L, (long)l10);
                        try {
                            try {
                                try {
                                    try {
                                        bl2 = n10;
                                        object = Scaffold.c("g", (int)5548, (long)(0xBE921E19B5C4AF6L ^ l10));
                                        if (callSite == false) break block17;
                                        if (bl2 != object) break block18;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl2 = Mc.f(l11).getOffHandStack().getItem() instanceof BlockItem;
                                    if (callSite == false) break block19;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!bl2) break block20;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Item item = Mc.f(l11).getOffHandStack().getItem();
                            Intrinsics.checkNotNull(item, (String)((Object)Scaffold.b("a", (int)29960, (long)(0x2C9756D23EBE7801L ^ l10))));
                            return Block.isShapeFullCube((VoxelShape)((BlockItem)item).getBlock().getDefaultState().getCollisionShape((BlockView)Mc.i((char)n13, n12, (short)n11), BlockPos.ORIGIN));
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        bl2 = n10;
                        object = callSite;
                        if (l10 < 0L) break block17;
                        if (object == false) break block19;
                        object = -1;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        try {
                            if (l10 >= 0L) {
                                if (bl2 == object) break block20;
                                bl2 = Mc.f(l11).getInventory().getStack(n10).getItem() instanceof BlockItem;
                                object = callSite;
                            }
                            if (object == false) break block19;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!bl2) break block20;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Item item = Mc.f(l11).getInventory().getStack(n10).getItem();
                    Intrinsics.checkNotNull(item, (String)((Object)Scaffold.b("a", (int)24091, (long)(0x4203F8B4E1A5532FL ^ l10))));
                    return Block.isShapeFullCube((VoxelShape)((BlockItem)item).getBlock().getDefaultState().getCollisionShape((BlockView)Mc.i((char)n13, n12, (short)n11), BlockPos.ORIGIN));
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void X(long var1Fixall, BlockHitResult var3_2) {
        block101: {
            block121: {
                block119: {
                    block120: {
                        block122: {
                            block117: {
                                block118: {
                                    block114: {
                                        block116: {
                                            block115: {
                                                block112: {
                                                    block113: {
                                                        block110: {
                                                            block111: {
                                                                block109: {
                                                                    block108: {
                                                                        block107: {
                                                                            block106: {
                                                                                block105: {
                                                                                    block104: {
                                                                                        block103: {
                                                                                            block102: {
                                                                                                block100: {
                                                                                                    block98: {
                                                                                                        block99: {
                                                                                                            EnumHolder135 = var1Fixall = Scaffold.b ^ var1Fixall;
                                                                                                            var4_3 = EnumHolder135 ^ 29408615472309L;
                                                                                                            Proxy = EnumHolder135 ^ 87242054204842L;
                                                                                                            var6_4 = (int)(Proxy >>> 48);
                                                                                                            var7_5 = (int)(Proxy << 16 >>> 32);
                                                                                                            var8_6 = (int)(Proxy << 48 >>> 48);
                                                                                                            var9_7 = EnumHolder135 ^ 48781658978344L;
                                                                                                            var11_8 = EnumHolder135 ^ 51966103468063L;
                                                                                                            var13_9 = EnumHolder135 ^ 72531957208511L;
                                                                                                            ShaderManager = EnumHolder135 ^ 15194652559564L;
                                                                                                            var15_10 = (int)(ShaderManager >>> 48);
                                                                                                            var16_11 = (int)(ShaderManager << 16 >>> 48);
                                                                                                            var17_12 = (int)(ShaderManager << 32 >>> 32);
                                                                                                            var18_13 = EnumHolder135 ^ 78681640814274L;
                                                                                                            var20_14 = EnumHolder135 ^ 82210037740130L;
                                                                                                            var22_15 = EnumHolder135 ^ 123315997551267L;
                                                                                                            var24_16 = EnumHolder135 ^ 80854671622316L;
                                                                                                            var26_17 = EnumHolder135 ^ 72176376866368L;
                                                                                                            var28_18 = EnumHolder135 ^ 140426968209793L;
                                                                                                            var30_19 = EnumHolder135 ^ 43471358007681L;
                                                                                                            var32_20 = EnumHolder135 ^ 122599548200329L;
                                                                                                            var34_21 = EnumHolder135 ^ 11187563612156L;
                                                                                                            Internal36 = EnumHolder135 ^ 85316371155221L;
                                                                                                            var36_22 = (int)(Internal36 >>> 32);
                                                                                                            var37_23 = (int)(Internal36 << 32 >>> 48);
                                                                                                            var38_24 = (int)(Internal36 << 48 >>> 48);
                                                                                                            var39_25 = EnumHolder135 ^ 94179008246299L;
                                                                                                            var41_26 = EnumHolder135 ^ 605376088068L;
                                                                                                            var43_27 = EnumHolder135 ^ 30080805827958L;
                                                                                                            var45_28 = EnumHolder135 ^ 71967253393088L;
                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 96915266364593L;
                                                                                                            var47_29 = (int)(ReflectionUtil156 >>> 48);
                                                                                                            var48_30 = ReflectionUtil156 << 16 >>> 16;
                                                                                                            var50_31 = ReflectionInterop.a("A", (long)4280109493121581176L, (long)var1Fixall);
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                EnumHolder136 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).options.jumpKey.isPressed();
                                                                                                                                if (var50_31 == false) break block98;
                                                                                                                                if (EnumHolder136 == 0) break block99;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                            }
                                                                                                                            cfr_temp_0 = MovementEngine.v.s() - 0.0;
                                                                                                                            EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                            if (var50_31 == false) break block98;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        if (EnumHolder136 > 0) break block99;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    EnumHolder136 = (int)this.h(var4_3);
                                                                                                                    if (var50_31 == false) break block98;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                if (EnumHolder136 == 0) break block99;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v10) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            return;
                                                                                                        }
                                                                                                        EnumHolder136 = this.C(var41_26, true);
                                                                                                    }
                                                                                                    var51_32 = EnumHolder136;
                                                                                                    try {
                                                                                                        try {
                                                                                                            v11 = var51_32;
                                                                                                            v12 = var50_31;
                                                                                                            if (var1Fixall > 0L) {
                                                                                                                if (v12 == false) break block100;
                                                                                                                if (v11 == -1) break block101;
                                                                                                            }
                                                                                                            ** GOTO lbl108
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v13) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                        v11 = (int)Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).options.jumpKey.isPressed();
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v14) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        v12 = var50_31;
lbl108:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (var1Fixall < 0L) ** GOTO lbl128
                                                                                                        if (v12 == false) break block102;
                                                                                                        if (v11 != 0) {
                                                                                                        }
                                                                                                        ** GOTO lbl170
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v15) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    v11 = (int)MovementEngine.v.Y(var36_22, (short)var37_23, (short)var38_24);
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v16) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (var1Fixall <= 0L) break block103;
                                                                                                    v12 = var50_31;
lbl128:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v12 == false) break block103;
                                                                                                    if (v11 == 0) {
                                                                                                    }
                                                                                                    ** GOTO lbl170
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v17) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                v11 = (int)this.d(var43_27);
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v18) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (v11 != 0) {
                                                                                                    v19 = Mc.f(var11_8);
                                                                                                    v20 = Mc.f((long)var11_8).getVelocity().x;
                                                                                                    if (!Scaffold.ReflectionUtil78.a(var28_18, (int)Scaffold.c("g", (int)27981, (long)(6091302282232042610L ^ var1Fixall)))) break block104;
                                                                                                }
                                                                                                ** GOTO lbl170
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v21) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            v22 = -0.28;
                                                                                            break block105;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v23) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                    }
                                                                                    v22 = 0.42;
                                                                                }
                                                                                try {
                                                                                    v19.setVelocity(v20, v22, Mc.f((long)var11_8).getVelocity().z);
                                                                                    v24 /* !! */  = var50_31;
                                                                                    if (var1Fixall >= 0L) {
                                                                                        if (v24 /* !! */  != false) break block106;
                                                                                    }
                                                                                    ** GOTO lbl183
lbl170:
                                                                                    // 4 sources

                                                                                    Scaffold.ReflectionUtil78.a();
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v25) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v26 = Mc.i((char)var6_4, var7_5, (short)var8_6).getBlockState(var3_2.getBlockPos()).getBlock();
                                                                                    Intrinsics.checkNotNullExpressionValue(v26, (String)Scaffold.b("a", (int)27987, (long)(2331748523425646110L ^ var1Fixall)));
                                                                                    v24 /* !! */  = (CallSite)InteractUtil.j.n(var20_14, v26);
lbl183:
                                                                                    // WatermarkWidget sources

                                                                                    v27 = var50_31;
                                                                                    if (var1Fixall >= 0L) {
                                                                                        if (v27 == false) break block107;
                                                                                        if (v24 /* !! */  == false) break block108;
                                                                                    }
                                                                                    ** GOTO lbl202
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v28) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v24 /* !! */  = (CallSite)Mc.f(var11_8).isSneaking();
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v29) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            v27 = var50_31;
lbl202:
                                                                            // WatermarkWidget sources

                                                                            if (v27 == false) break block109;
                                                                            if (v24 /* !! */  != false) break block108;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v30) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        v24 /* !! */  = (CallSite)true;
                                                                        break block109;
                                                                    }
                                                                    v24 /* !! */  = (CallSite)false;
                                                                }
                                                                var52_33 /* !! */  = v24 /* !! */ ;
                                                                try {
                                                                    try {
                                                                        v31 /* !! */  = var52_33 /* !! */ ;
                                                                        v32 = var50_31;
                                                                        if (var1Fixall > 0L) {
                                                                            if (v32 == false) break block110;
                                                                            if (v31 /* !! */  == false) break block111;
                                                                        }
                                                                        ** GOTO lbl240
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v33) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    PacketUtil01.W.x(var45_28, true);
                                                                }
                                                                catch (NoWhenBranchMatchedException v34) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            v31 /* !! */  = (CallSite)var51_32;
                                                        }
                                                        try {
                                                            try {
                                                                v32 = var50_31;
lbl240:
                                                                // WatermarkWidget sources

                                                                if (var1Fixall >= 0L) {
                                                                    if (v32 == false) break block112;
                                                                    v32 = Scaffold.c("g", (int)5548, (long)(858316230295907467L ^ var1Fixall));
                                                                }
                                                                if (v31 /* !! */  == v32) break block113;
                                                            }
                                                            catch (NoWhenBranchMatchedException v35) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            v31 /* !! */  = (CallSite)true;
                                                            break block112;
                                                        }
                                                        catch (NoWhenBranchMatchedException v36) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    v31 /* !! */  = (CallSite)false;
                                                }
                                                var53_34 /* !! */  = v31 /* !! */ ;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v37 = this.R(var9_7);
                                                                            if (var50_31 == false) break block114;
                                                                            if (v37 != 0) {
                                                                            }
                                                                            ** GOTO lbl348
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v38) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        v37 = AirPlace.b.Z(var18_13);
                                                                        if (var50_31 == false) break block114;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v39) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (var1Fixall < 0L) break block114;
                                                                    if (v37 != 0) {
                                                                    }
                                                                    ** GOTO lbl348
                                                                }
                                                                catch (NoWhenBranchMatchedException v40) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                v37 = (int)AirPlace.b.A(var26_17);
                                                                if (var50_31 == false) break block114;
                                                            }
                                                            catch (NoWhenBranchMatchedException v41) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (var1Fixall < 0L) break block114;
                                                            if (v37 != 0) {
                                                            }
                                                            ** GOTO lbl348
                                                        }
                                                        catch (NoWhenBranchMatchedException v42) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (var53_34 /* !! */  == false) break block115;
                                                    }
                                                    catch (NoWhenBranchMatchedException v43) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v44 = Hand.MAIN_HAND;
                                                    break block116;
                                                }
                                                catch (NoWhenBranchMatchedException v45) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            v44 = Hand.OFF_HAND;
                                        }
                                        try {
                                            EntityUtil17.f(v44, 0.0f, 0.0f, (char)var47_29, (int)Scaffold.c("g", (int)24397, (long)(4611650170308666987L ^ var1Fixall)), var48_30, null);
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, g(boolean int ), (I)Lnet/minecraft/network/packet/Packet;)((boolean)var53_34 /* !! */ ), var24_16);
                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var30_19);
                                            VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, Q(boolean net.minecraft.util.hit.BlockHitResult int ), (I)Lnet/minecraft/network/packet/Packet;)((boolean)var53_34 /* !! */ , (BlockHitResult)var3_2), var24_16);
                                            v46 = Mc.f(var11_8);
                                            v47 = var53_34 /* !! */  != false ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                        }
                                        catch (NoWhenBranchMatchedException v48) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        try {
                                            if (var1Fixall > 0L) {
                                                v46.swingHand(v47);
                                                VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var30_19);
                                                v46 = Mc.f(var11_8);
                                                v47 = var53_34 /* !! */  != false ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                            }
                                        }
                                        catch (NoWhenBranchMatchedException v49) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        try {
                                            v46.swingHand(v47);
                                            v50 /* !! */  = (int)var50_31;
                                            if (var1Fixall < 0L) break block117;
                                            if (v50 /* !! */  != 0) break block118;
lbl348:
                                            // 4 sources

                                            v37 = Mc.f(var11_8).getMainHandStack().getCount();
                                        }
                                        catch (NoWhenBranchMatchedException v51) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    var54_35 = v37;
                                    try {
                                        if (var1Fixall >= 0L && this.P(var22_15)) {
                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var30_19);
                                        }
                                    }
                                    catch (NoWhenBranchMatchedException v52) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    try {
                                        v53 = Mc.r(var13_9);
                                        v54 = Mc.f(var11_8);
                                        v55 = var53_34 /* !! */  != false ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                    }
                                    catch (NoWhenBranchMatchedException v56) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    try {
                                        v53.interactBlock(v54, v55, var3_2);
                                        v57 = v58;
                                        v59 = v58;
                                        v60 = var53_34 /* !! */  != false ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                    }
                                    catch (NoWhenBranchMatchedException v61) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v57(v60);
                                    VN0csc.G((Packet)v59, var30_19);
                                    v62 /* !! */  = this.P(var22_15);
                                    v63 = var50_31;
                                    if (var1Fixall <= 0L) ** GOTO lbl408
                                    if (v63 != false) {
                                        try {
                                            if (v62 /* !! */ ) {
                                                VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var30_19);
                                                Mc.f(var11_8).getMainHandStack().setCount(var54_35);
                                            }
                                        }
                                        catch (NoWhenBranchMatchedException v64) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    break block122;
                                }
                                Scaffold.m.a();
                                v50 /* !! */  = var3_2.getBlockPos().getY();
                            }
                            Scaffold.S = v50 /* !! */ ;
                            v62 /* !! */  = var52_33 /* !! */ ;
                        }
                        try {
                            try {
                                v63 = var50_31;
lbl408:
                                // WatermarkWidget sources

                                if (var1Fixall >= 0L) {
                                    if (v63 == false) break block119;
                                    if (!v62 /* !! */ ) break block120;
                                }
                                ** GOTO lbl431
                            }
                            catch (NoWhenBranchMatchedException v65) {
                                throw new NoWhenBranchMatchedException();
                            }
                            PacketUtil01.W.x(var45_28, false);
                        }
                        catch (NoWhenBranchMatchedException v66) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    this.i(var51_32, var32_20);
                    v62 /* !! */  = this.U(var39_25);
                }
                try {
                    try {
                        if (var1Fixall <= 0L) break block121;
                        v63 = var50_31;
lbl431:
                        // WatermarkWidget sources

                        if (v63 == false) break block121;
                        if (!v62 /* !! */ ) break block101;
                    }
                    catch (NoWhenBranchMatchedException v67) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v62 /* !! */  = this.b(var34_21);
                }
                catch (NoWhenBranchMatchedException v68) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (v62 /* !! */ ) {
                    VN0csc.G((Packet)new PlayerMoveC2SPacket.Full(Mc.f(var11_8).getX(), Mc.f(var11_8).getY(), Mc.f(var11_8).getZ(), Mc.f(var11_8).getYaw(), Mc.f(var11_8).getPitch(), Mc.f(var11_8).isOnGround(), Mc.f((long)var11_8).horizontalCollision), var30_19);
                }
            }
            catch (NoWhenBranchMatchedException v69) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final WorldUtil08 D(BlockPos blockPos, long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x16D2DE7A7745L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x265F4BFDE2D9L;
        CallSite callSite = ReflectionInterop.a("A", (long)3601042844184306341L, (long)l10);
        try {
            if (!Mc.i((char)n10, n11, (short)n12).getBlockState(blockPos).isReplaceable()) {
                return null;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        BlockPos[] blockPosArray = I;
        int n13 = 0;
        int n14 = blockPosArray.length;
        while (n13 < n14) {
            CallSite callSite2;
            block8: {
                block9: {
                    block10: {
                        BlockPos blockPos2 = blockPosArray[n13];
                        BlockPos blockPos3 = blockPos.add((Vec3i)blockPos2);
                        Intrinsics.checkNotNullExpressionValue(blockPos3, (String)((Object)Scaffold.b("a", (int)16621, (long)(0x5F8AE5D0E49A6173L ^ l10))));
                        WorldUtil08 sv2 = InteractUtil.j.i(l13, blockPos3);
                        try {
                            WorldUtil08 sv3;
                            try {
                                callSite2 = callSite;
                                if (l10 <= 0L) break block8;
                                if (callSite2 != false) break block9;
                                sv3 = sv2;
                                if (sv3 == null) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            return sv3;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    ++n13;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return null;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean o(ItemStack var1Fixall, int var2_2, long var3_3) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        var5_4 = ((long)var2_2 << 32 | var3_3 << 32 >>> 32) ^ Scaffold.b;
                        var7_5 = ReflectionInterop.a("A", (long)6236762071851337169L, (long)var5_4);
                        try {
                            try {
                                EnumHolder135 = var1Fixall.getItem() instanceof BlockItem;
                                if (var7_5 != false) break block11;
                                if (!EnumHolder135) break block12;
                            }
                            catch (NoWhenBranchMatchedException Proxy) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ShaderManager = var1Fixall.getItem();
                            Intrinsics.checkNotNull(ShaderManager, (String)Scaffold.b("a", (int)24091, (long)(4756871735110605001L ^ var5_4)));
                            EnumHolder135 = ((BlockItem)ShaderManager).getBlock().getDefaultState().isReplaceable();
                        }
                        catch (NoWhenBranchMatchedException Internal36) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            ReflectionUtil156 = var7_5;
                            if (var2_2 > 0) {
                                if (ReflectionUtil156 != false) break block13;
                                if (EnumHolder135) break block12;
                            }
                            ** GOTO lbl45
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        EnumHolder137 = var1Fixall.getItem();
                        Intrinsics.checkNotNull(EnumHolder137, (String)Scaffold.b("a", (int)24091, (long)(4756871735110605001L ^ var5_4)));
                        EnumHolder135 = ((BlockItem)EnumHolder137).getBlock() instanceof FallingBlock;
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    ReflectionUtil156 = var7_5;
lbl45:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 != false) break block14;
                    if (EnumHolder135) break block12;
                }
                catch (NoWhenBranchMatchedException RenderUtil08) {
                    throw new NoWhenBranchMatchedException();
                }
                EnumHolder135 = true;
                break block14;
            }
            EnumHolder135 = false;
        }
        return EnumHolder135;
    }

    /*
     * Exception decompiling
     */
    private final int C(long var1Fixall, boolean var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [4[TRYBLOCK]], but top level block is 17[SWITCH]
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
    @Flow
    private final void n(ReceivePacket var1Fixall) {
        block58: {
            block59: {
                block57: {
                    block55: {
                        block56: {
                            block47: {
                                block54: {
                                    block53: {
                                        block52: {
                                            block51: {
                                                block50: {
                                                    block49: {
                                                        block48: {
                                                            block46: {
                                                                EnumHolder135 = var2_2 = Scaffold.b ^ 54054259173451L;
                                                                var4_3 = EnumHolder135 ^ 35134933862671L;
                                                                var6_4 = EnumHolder135 ^ 42182647742077L;
                                                                var8_5 = 74;
                                                                try {
                                                                    if (!this.P(var6_4)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (NoWhenBranchMatchedException Proxy) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                var9_6 = var1Fixall.getPacket();
                                                                try {
                                                                    try {
                                                                        ShaderManager = var9_6 instanceof ChatMessageC2SPacket;
                                                                        if (var8_5 == 0) break block46;
                                                                        if (ShaderManager) break block47;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException Internal36) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    ShaderManager = var9_6 instanceof GameMessageS2CPacket;
                                                                }
                                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (var8_5 == 0) break block48;
                                                                    if (ShaderManager) break block47;
                                                                }
                                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                ShaderManager = var9_6 instanceof WorldTimeUpdateS2CPacket;
                                                            }
                                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (var8_5 == 0) break block49;
                                                                if (ShaderManager) break block47;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            ShaderManager = var9_6 instanceof CommandExecutionC2SPacket;
                                                        }
                                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var8_5 == 0) break block50;
                                                            if (ShaderManager) break block47;
                                                        }
                                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        ShaderManager = var9_6 instanceof PlaySoundS2CPacket;
                                                    }
                                                    catch (NoWhenBranchMatchedException v10) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var8_5 == 0) break block51;
                                                        if (ShaderManager) break block47;
                                                    }
                                                    catch (NoWhenBranchMatchedException v11) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    ShaderManager = var9_6 instanceof StopSoundS2CPacket;
                                                }
                                                catch (NoWhenBranchMatchedException v12) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var8_5 == 0) break block52;
                                                    if (ShaderManager) break block47;
                                                }
                                                catch (NoWhenBranchMatchedException v13) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                ShaderManager = var9_6 instanceof OverlayMessageS2CPacket;
                                            }
                                            catch (NoWhenBranchMatchedException v14) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var8_5 == 0) break block53;
                                                if (ShaderManager) break block47;
                                            }
                                            catch (NoWhenBranchMatchedException v15) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            ShaderManager = var9_6 instanceof HealthUpdateS2CPacket;
                                        }
                                        catch (NoWhenBranchMatchedException v16) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var8_5 == 0) break block54;
                                            if (ShaderManager) break block47;
                                        }
                                        catch (NoWhenBranchMatchedException v17) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        ShaderManager = var9_6 instanceof BossBarS2CPacket;
                                    }
                                    catch (NoWhenBranchMatchedException v18) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    if (var8_5 == 0) break block55;
                                    if (!ShaderManager) break block56;
                                }
                                catch (NoWhenBranchMatchedException v19) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            return;
                        }
                        ShaderManager = var9_6 instanceof PlayerPositionLookS2CPacket;
                    }
                    try {
                        try {
                            if (var8_5 == 0) break block57;
                            if (!ShaderManager) {
                            }
                            ** GOTO lbl185
                        }
                        catch (NoWhenBranchMatchedException v20) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ShaderManager = var9_6 instanceof DisconnectS2CPacket;
                    }
                    catch (NoWhenBranchMatchedException v21) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (var8_5 == 0) break block58;
                        if (!ShaderManager) break block59;
                    }
                    catch (NoWhenBranchMatchedException v22) {
                        throw new NoWhenBranchMatchedException();
                    }
lbl185:
                    // WatermarkWidget sources

                    this.L();
                    return;
                }
                catch (NoWhenBranchMatchedException v23) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            ShaderManager = Scaffold.c.add(new PacketUtil03(var4_3, var1Fixall.getPacket(), Mc.Z()));
        }
        var1Fixall.cancel();
    }

    @Flow
    private final void Z(PostTasksProcessEvent postTasksProcessEvent) {
        long l10;
        int n10;
        block8: {
            block6: {
                long l11;
                long l12 = l11 = b ^ 0x2AEF8F845E0FL;
                long l13 = l12 ^ 0x7562EF1D59F4L;
                n10 = (int)(l13 >>> 56);
                l10 = l13 << 8 >>> 8;
                long l14 = l12 ^ 0x406DE331EA56L;
                int n11 = (int)(l14 >>> 48);
                int n12 = (int)(l14 << 16 >>> 48);
                int n13 = (int)(l14 << 32 >>> 32);
                int n14 = 74;
                try {
                    block7: {
                        try {
                            try {
                                if (n14 == 0) break block6;
                                if (Mc.H((short)((short)n11), (short)((short)n12), (int)n13).world == null) break block7;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (Mc.H((short)((short)n11), (short)((short)n12), (int)n13).player != null) break block8;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    c.clear();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return;
        }
        Scaffold.u(this, (byte)n10, false, 1, null, l10);
        W.removeIf(arg_0 -> Scaffold.V(Scaffold::i, arg_0));
    }

    private final void z(boolean bl2) {
        c.removeIf(arg_0 -> Scaffold.a(arg_0 -> Scaffold.l(bl2, arg_0), arg_0));
    }

    /*
     * WARNING - void declaration
     */
    static void u(Scaffold ok2, byte by2, boolean bl2, int n10, Object object, long l10) {
        block8: {
            boolean bl3;
            CallSite callSite;
            long l11;
            block7: {
                boolean bl4;
                block6: {
                    void var5_6;
                    l11 = ((long)by2 << 56 | var5_6 << 8 >>> 8) ^ b;
                    callSite = ReflectionInterop.a("A", (long)502188740411741604L, (long)l11);
                    try {
                        void var3_4;
                        bl4 = var3_4 & 1;
                        if (callSite != false) break block6;
                        if (!bl4) break block7;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl4 = false;
                }
                bl3 = bl4;
            }
            try {
                ok2.z(bl3);
                Object object2 = callSite;
                if (by2 >= 0) {
                    if (object2 == false) break block8;
                    object2 = 3;
                }
                ReflectionInterop.a("A", (Object)new int[object2], (long)493096876581504364L, (long)l11);
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void L() {
        c.removeIf(arg_0 -> Scaffold.P(Scaffold::Y, arg_0));
    }

    /*
     * Exception decompiling
     */
    private final void i(int var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [7[CASE]], but top level block is WatermarkWidget[TRYBLOCK]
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

    private static final boolean f() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x284C73636B5FL;
                long l11 = l10 ^ 0x5623DD269654L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 32);
                int n12 = (int)(l11 << 48 >>> 48);
                int n13 = 74;
                try {
                    bl2 = o.M((char)n10, n11, (char)n12);
                    if (n13 == 0) break block2;
                    if (bl2) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final Unit z(Ref.ObjectRef objectRef) {
        long l10 = b ^ 0x299CA3B4EF3BL;
        long l11 = l10 ^ 0x77071411D52EL;
        o.X(l11, (BlockHitResult)objectRef.element);
        return Unit.INSTANCE;
    }

    private static final Unit g(Ref.ObjectRef objectRef) {
        long l10 = b ^ 0x10566E0EF701L;
        long l11 = l10 ^ 0x4ECDD9ABCD14L;
        o.X(l11, (BlockHitResult)objectRef.element);
        return Unit.INSTANCE;
    }

    private static final Unit a(Ref.ObjectRef objectRef) {
        long l10 = b ^ 0x2D1BE59204C1L;
        long l11 = l10 ^ 0x738052373ED4L;
        o.X(l11, (BlockHitResult)objectRef.element);
        return Unit.INSTANCE;
    }

    private static final Packet g(boolean bl2, int n10) {
        Hand hand;
        PlayerInteractItemC2SPacket playerInteractItemC2SPacket;
        PlayerInteractItemC2SPacket playerInteractItemC2SPacket2;
        long l10;
        long l11 = l10 = b ^ 0x8796BD9F21FL;
        long l12 = l11 ^ 0x48CB5065EB5FL;
        long l13 = l11 ^ 0x60E190423742L;
        try {
            PlayerInteractItemC2SPacket playerInteractItemC2SPacket3;
            playerInteractItemC2SPacket2 = playerInteractItemC2SPacket3;
            playerInteractItemC2SPacket = playerInteractItemC2SPacket3;
            hand = bl2 ? Hand.MAIN_HAND : Hand.OFF_HAND;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        playerInteractItemC2SPacket2(hand, n10, MovementEngine.v.V(l12), MovementEngine.v.C(l13));
        return (Packet)playerInteractItemC2SPacket;
    }

    private static final Packet Q(boolean bl2, BlockHitResult blockHitResult, int n10) {
        Hand hand;
        PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket;
        PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket2;
        long l10 = b ^ 0x2D6AD81D1C5CL;
        try {
            PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket3;
            playerInteractBlockC2SPacket2 = playerInteractBlockC2SPacket3;
            playerInteractBlockC2SPacket = playerInteractBlockC2SPacket3;
            hand = bl2 ? Hand.MAIN_HAND : Hand.OFF_HAND;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        playerInteractBlockC2SPacket2(hand, blockHitResult, n10);
        return (Packet)playerInteractBlockC2SPacket;
    }

    private static final boolean X(ItemStack itemStack) {
        long l10 = b ^ 0x4C65DFA6BF75L;
        long l11 = l10 ^ 0x5C18941AE8FBL;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long cfr_ignored_0 = 0xF5D726D7FBDFB8L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return o.o(itemStack, n10, l12);
    }

    private static final boolean c(ItemStack itemStack) {
        long l10 = b ^ 0x6DECACDC1C45L;
        long l11 = l10 ^ 0x7D91E7604BCBL;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long cfr_ignored_0 = 0x371D8D4E44B2C6FEL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return o.o(itemStack, n10, l12);
    }

    private static final boolean i(Packet packet) {
        long l10 = b ^ 0x592F55699AC7L;
        long l11 = l10 ^ 0x713A001ED3BAL;
        Scaffold ok2 = o;
        try {
            Object object = ok2;
            boolean bl2 = false;
            long cfr_ignored_0 = 0x338688E9786F9650L ^ l10;
            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>");
            packet.apply((PacketListener)Mc.Y(l11));
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        return true;
    }

    private static final boolean V(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean l(boolean n10, PacketUtil03 p22) {
        int n11;
        block13: {
            int n12;
            block14: {
                int n13;
                int n14;
                block10: {
                    block12: {
                        block11: {
                            long l10 = b ^ 0x3553B03793AAL;
                            n14 = 74;
                            try {
                                try {
                                    try {
                                        n13 = n10;
                                        if (n14 == 0) break block10;
                                        if (n13 != 0) break block11;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    long cfr_ignoredFixall = 0x260DE5F1C751224DL ^ l10;
                                    long l11 = p22.N() - (Mc.Z() - (long)500);
                                    n13 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                                    if (n14 == 0) break block10;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (n13 > 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        n13 = 1;
                        break block10;
                    }
                    n13 = 0;
                }
                int n15 = n12 = n13;
                boolean bl2 = false;
                try {
                    try {
                        n11 = n15;
                        if (n14 == 0) break block13;
                        if (n11 == 0) break block14;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    W.add(p22.o());
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n11 = n12;
        }
        return n11 != 0;
    }

    private static final boolean a(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean Y(PacketUtil03 p22) {
        long l10 = b ^ 0x2AA467182F4CL;
        long l11 = l10 ^ 0x2B1326F6631L;
        Scaffold ok2 = o;
        try {
            Object object = ok2;
            boolean bl2 = false;
            Packet packet = p22.o();
            long cfr_ignored_0 = 0x1AD62249CC5605DAL ^ l10;
            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>");
            packet.apply((PacketListener)Mc.Y(l11));
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        return true;
    }

    private static final boolean P(Function1 function1, Object object) {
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
                        Scaffold.b = KeyCombiner.a(-2926276645333653874L, 3920486178790751489L, MethodHandles.lookup().lookupClass()).a(49705900301214L);
                        EnumHolder135 = var20 = Scaffold.b ^ 114035933887198L;
                        var22Fixall = EnumHolder135 ^ 39227361991437L;
                        var24_2 = EnumHolder135 ^ 19377500839166L;
                        var26_3 = EnumHolder135 ^ 67987480254962L;
                        Scaffold.k = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[56];
                        var16_7 = 0;
                        var15_8 = "\u00ae\u0096\u00d0\u00a7A\u0090\u00f7\u008aVxf\u0094~\u00fe2\u00c9[\r7U\u00fa\u00c4m50@7\u0005y\u00d8\u00c1\u00ebF\u00ea\u001b\u00dawy4\u00d3\u00be\u00c5\u00e5\u00a3\u0088\u0013\u00d7]\u00f0\u00d5\bj-*\u00af\u0090+\u008fb\u00a9O\u007fg\u00d6\u00ba\u00c80\u00b7\u008d\\\u00ea\u0005\u0015\u0010\u009d-\u0092\\\u009c\u00f2\u001fs\u00ad\u00ec\u00be\u001f\u00e2\u00d2\u00b3\u001d8\u0099\u0087*\u0081\u00d5:k\u00ca^\u00d7o[\u009c\u00d3\u00a2\u00f2\u00fe\u00f6\u000fOX\u00ee\r\u00a6\u00b02\u00b5\n>\u00ae\u00fd80\u00e7\u00ed+\u00d6\u00f8D\u00c6\u0018\u0001\u00edV\u009c\u0010\u001a\u0096\u0004\u0096\u0019\u00d6\u0095\u00c1\u00d9\u00f8\u00e0\u00e4H\u00f7\u00b3\u00a9\u008d\u0006\u00e71N\rd\u0090\u000e-\u0088w\u009a\u00a9~\u00f2\u00bf,\u00e2Q[WatermarkWidget\u00d6\u0017>@\u0013\u00c4)'\u00b0\u00d9\u0016\u00c4\u00b1\u0010\u00e6\u00deP\u00acY\u00a0\u00c1\u0007\u0085\u00da\u009c\u00cf\u00d4\u00e9\u00a2\u00a0 \u00b5*\u00d5\u00de4P\u00bd\u0080\u00b5\u00e4\u00c3\u0006\n\u00a0W=\u00fa\u00a0\u00e3\u008fPq\u00a1-\u00fd|Av\u00e4\u00ea\u0093\u00ad\bO\u00a5r\u00ce\u00c6L\u0088=\u008b\u00c7~\u00ec\u00d78\u0098,:k\u00de'WatermarkWidget\u00ef\u00a7\u0001\u0089\u00fb\u00d89h\u00de\u00ac\u00cf\u009b\u00f80%\u00b3\u00e3\u00d9\u00af\u0014\u00ec\u00bfiX\u0096=dn\u00c65,\nP\u009f\u00168:\u0090\u0091\u008f\u0006\u00c6\f\u009fF\u0092rf\u00d5\u000bo!\u00cf\u00a7\u0095\u00d7\u00c5\nbB9\tD\u00ad\u00fasE\u00b9\u00fe/c>)\u00b9a\u0017!i\txfu\u0090\u00dc\u009d\u0005\u0097\u001c\u00ecT\u00a2u\u00a4W\u00ab\u008ad\u00c8\u000b\u0001\u00f1\u00e7\u00ef\u00e8 \t\u00ed\u00a0\u00bf&\u0013c\u0010\u0003\u00d4baR\u00cdy:\u008b*\u008f\u0006\u00a1w\u00a3\u00a5 C&\u00f2\u00fcO\u0000\u0087LG<\u00d8\u0088\u00e2\u00a3\u00a2\u00a3\u009bd7J\u0015\u0089aa\u001aC\u0013\u00a0WE^K\u0018?\u00d9\u0017.G\u00c8\u00bc\u00a95\u00bc\n\u0081\u00a3]\u00fd\u00b0\u00b3\u00b9\u008f\u000b>\u009e\u00ad\u00e88\u000fp\u001b\u001d\u00bd\u00d4\u00a5\u00f5_\u00be-#&l\u00ba\u00b7D\u00d9\u00a3:\u0095]8\u0092\u00e7\u008a\u0000\"=<3\u00c3\u00a4\u00be\u00b6\u00e4\u00f6\u00b2\u00ccF1\u00ca./\u00d7K\u001c\u008d}\u009a\u0010\u0018\u0001\u00c8\u00c0.\u0018F \u00e6\u00b5?\u00d54d\u00b90\u00ff\u001f\u009al\u0003\r\u00b4\u009c\u00cc\u0087\u001b}l\u00bb \u00c5A\u0005\u000f\u00c5\u0007j\u00be&\u00f7\u00ac\u0097\u0002s\u00dcP@\u00c7\u00a7l\u00f6\u00b9Q6\u00b6d\u008b\u00c3\u00f4\u00f7J\u00d1 \u00cb\u009a\fz\u00ad+k\u0013\u00bd\u00e3Z\u008e\u009bg\u0017\u00a3\u00c3\u0018'\u009b\u0087hV\u000e\u00ae!Q\u00a1\u00d2:6\u00b5 r\u00bc\u00ef\u00a6\u00ea\u00ce%\u00c85q\u00bah\u00c5\u00d1\u0095\u00a2\u00c5\u0016\u0002E\u00b5\u00eaF\u00cd\u0018\u0010V6\u000e{\u00d6e \u0095\u0081\u0087\u001f\u009by\u00edu\u0010\u00885\u009f\u008bk\u008d\u00e0\u0092M\u008d4\u0084)U&\u00f2\u0016\u0097\u0011\u0007r\u0004\u00fa\u0010F\u00f5J\u00c4n\u00a8uK\u00b1\u00d3\u0084w\u00ba:\u00b9\u00b3(\u00e4\u00f3\u00a9\u00fb\u00a7/\u00df\u0084s\u000b\u00e7\u00eaj\u00c6\u00e4Z\u00e1\u00c8\u00f6\u00d6M\u001a3l[\u00ddL\u008ba\u00cawW^sn\u00b7$\u000e5\u00ec \u009b8v\u0090\u0006\u00a2\u00cd4\u00f4\u00f4\u00f5k\u0095R\u0091\u00d8\u00db\b\u001a\u00fa]\u00e1\u0095)\u00b1K\u00c5\u000e\u00d7\u00c11\u00d2  \u00b6\u0096\u00a9H\u009f]S}\u00bb~\u00b8\u0099\u00d9\u008e\u00db\u001b\u00b4\u00c5\n\u00d7\u00c5P\u00a9\u001d)=y;rr\u0088 X\u009b3x@\u009b@\u00a4\u00d1\u00b4\u0089\u0000G\u0097\f{\\\u00bd\u0006\u00d1\t\u001b\u00b9Y\u00bd\u00d1\u00e0\u00a5\u0088\u00fd\u00eb\u00ed \u008aS\u00af\u0089\u0084\u00b1\u00fb\u00e9M\u00d6WDP\u00e8\u00a06\u00d6]CIF\u00f6\u00b3;\u0087\u00801\u009b\u00bb\\\u00d5\t\u00d8\u009d\u0083\u00fbIJ\r/\u00e9@\u00ea\u0007\u0015\u008f\u000f\u0014\u00d9\u00dc\u00a4W\u00d9l\u00a4.\u00e8\u00e8ex\u00d2%\u00e1<ge=\u00177\u0019\u0091\u00b8\u00ee\u0002\u00f8\u00fb\u001f\u00ca-\u00f9\u0086\u0087\u0097\u00c9|\u00b3x\u00cf\u0093\u00cd\u00e0(auf\u00dfNI\u00cf\u0000\u00d4\u00e8\u00d4\u00a9\u008d\u00cep\u009eQ%\u00d6\u0011\u00dbW$\u00c6]g=c\u000b\u00d6\u00e1\u0002\u00e6\u00dfCX\u00cc\u00a9\u00c4]\u0083\u00de/0x1%|\u00bf\u001236\u0082\u00b7(\u0093_\u00dc\u00de\u00bc\u00e6\u00db\u00c7\u00a5X\u009a\r\u00b6\u00dc\u00f8\u00bd\u00a8\u00cb\u007f\u00d0\u009d$\u0097\u00b4\u00f0%Q\u00e6\u0003jKd\u00b2\u00b2\u0013\u00c6\u00cb\u0010$\u00ee\InventoryManager\u0090`\u008c\u0014}P\u00b5\u007f\n@+\u00cc\u008d,g\u0006M\u00e63v\u00c9\u00df\u009e\u00cc\u009eU\u00e8Vi\u00a5\n\u0013TA\u00cc\u0099\u00c0 \u0019\u0085\u001f&\u008e \u00c3\u00dc\u0013\u00cf\u00aa\u00ca\u00ef\u00f4\u00af\u00c6W\u00f9\u00e4\u00ccQ&\u0018p\u00112\u00e0\u00a57s\u00dfwJs\u00fd\u00d8p\u00cb\u0004\u0015f]\u00cb\u00car\u009d\u00f0\u0018\u00c6wK\u00f4\u00e3?\u0094\u00b6\u00bdK\u00b1\u00eb0\u0004u\u00cbom\u0000i\u008e\u00c3?\u00de\u0018LZ~+\u009c\u008c<\u0019\u0090\u00adLa\u00ee\u0018\u00f0\u00ads\u00c4\u008e\u00a8w\u00e4\u001ch\u0018\u00d8\u008a_\u00ec2\u00ecZ\u0002\u00daQ\u00fd\u00b7\u00e40\u00db\u00cbT\u0086$\u0002\u008a\u00b8\u00f5c(b\u00ff\u0000~\u009f\u00fc\u001f\u00fe\u0092\u0089pLb\u0082,\u00d1*_\u00d1\u00cd\u000fn,6%\u00d9\u00b9\u00e4\u00e9\u008a!7\u00a3K\u00fcg\u00c4\u001b\u00e0\u00f98\u008c\u00d0\rW\u00b8\u0012t\u0094\u00f2E\u00f5\u00eaLp\u00a4\u00c8\u00a6\u00adb#YV\u0088\r\u00cb \u00eb\u00afTT\u00a7,\u00ea0\u00dc\u00e3\u00b9\u00de\u0091~\u00c1\u00a6\u00f3\u00c2\u00ces\u00ce\u00ff_\u00fe\u00f8rM\u0019\u00f4\u001fpz\u00d7\u00eb\u00b0\u00ea\u00e8\u00a0\u0084\u00d1\u00f7\u00bdo\u009d;\u00b5\u00c60\u0013s\u00c8a1\u008em\u00f0\u00df8AC`\u0089\u00b7L\u00bc7\u000b&\u00ae\u00e2in?\u00dcP\u00e3\u0082\u0006C\u007f\u00bd\u008f1\f\u00b0\u00f8\u00bb\u00a0\u00ac\r\u00ff\u0084_\u0080\u0014\u00cf'w\u001d\u009d\u00d0\u000b\u0097\u00e6\u0019\u00f5P\u001f\u00a2\u009a\u000ezi\u00bf\u00921\u00fdcK<<ZS\u0099\u0084\u00a0t\u00c2\u0001\u0081\\;zDGt\u00b4\u0099\u0019\u00f2\u00f5\u00f0e8\u001cK\u00cf\u0013\u0010\u00e2\u00b4\u00a3;g\u008bd\u00bfq\u009b}P\u00ab\u00e1\u00cf\u001f\u0018Qip\u00e6\u0087\u00f3\u0006\u00bev\u00af\u001b\u00e5\u00e2\u001c\u00a1O\u0001\u009d\u008f\u0094X\u001a\b\u00e1\u0093\u00d0\u00cd\u0096\u0013S\u00bd%sM\u0010\u0014r\u00a4%G\u00c3G\u00e7\u00ef9if\u0003$V@ \t\u0088.US\u0002\u00e8\u00d9\u00f8q\u008e\u001e|\u008c\u00e7[<K\u00e9^xX\u00b9j\u00cd\u008eX\u0001}\u00df\u001aJ\u0010\u00f7\u00a8\u0005\u000b\u000f\u0094E#\u00a9\u00b0J\u00da\u00a8\u00c0\u0011w\u0010hU[T\u00fd\u0094!\u00aex\u00f2\u00ef\u00b3\u00a9z\u007f\u00d0\u0010\u0002\u00af.\u0084\u00ed\u00bfn\u001dsG\u0006,6\u00b6\u00e2\u007f \u00f4kh\u00ce\u0014\u00dc\u0089\u00dc\u0090\u009c}M\u001d\u00b9\u00d8\u009f\u001aR\u00cc\u0095\u0011M\u00a2\u0099\u00fa)\u00d9\u00d0\u00fb\u000f\u00e9~(\u00cf$I^$\u0019\u00dc\u00d6\u00eb\u00d3e\\\u0015\u00c3\u00d6\u00c1%\u00e1!\u0006\u0014\u00e8#\u00c6\u009a\u00d2\u00c0,\u00b2cf/\u00fd\u00d5y\u00af\u00b96\u009f\u00e2\u0018\u0089\u0015\u00a7I\u00da\u00f2\u00c5\rV\u00e8\u00c76\u009a\u0012\u0081H\u0001\u0092\u00a3\u009a\u00bcJL\u00d4\u0010\u00f9\\\u00d0\u00a7W\u00a0f\u00a9#\u009f\u00b5\u0085F\u00db\u00a5\u00f5xd\u0010^\u00cc7\u00e6jc'h\u00bc\u00c4q>\u00f5\u0006\u00f6It\u00d7\u00e3S\u009b\u00b8o\u0085\u00ee,\u00b9Y\u00f1\u00c3\u00d6\u0007\u00f2\u0092-?\u00c07\u00029\u00b3\u00d0\u0010l~rs\u00d8B:Ryj\u00c7\u0017\u009f(\u00b8\u0017$\u00e77Slo\u00b7;S\u00fa\u0099u\u00d65O\u0088\u00eavC\u0003\u00db\u00a1\u00a1\u00b1D\u00f5=\u009c^\u00af\u0097%\u0019\u00f8\u0010\u009c}\u00b0^0\u00eb\u009c\u00c2Aj5\u00ea\t\u00ed\u00edJ\u0002B\u00c5\u00ca\u00bby\u0013\u00f2 \u00a6\u00f6\u00d85\u007f\u00e5\u0096\u00d4AC\u0007k$n\u0017G\u00e3\u00d7\u0092\u00e2\u00066[\u00e2\u00a8i\u00d9\u0017ln/O\u0018R0\u0016\u00a7\u00b0\u0007\u007f\u00d2\u0085\u00f1\u00ab\u00ad\u00aer\u00db\u00af\u008e\u00f6S\u00b0I/\u00c6\u008c\u0010\u007f\u00ad\u00df\u0015\r\u008a\u00f5 \u00fc\u00e8QR\u00af\u00ed\u00c9\u00d0\u0010\u0090\u00aa`,\u008f\u0015\u0092\u00b3QYd/\u00b9V\u00b6$(\u009f\u0083!\u0083^Gx\t~?\r\u00c4\u00aa\u0019v\u001e\u00bf}]\u00b1\u00da\u00c9\u00b9T\u0086q\u00b1];\u00be\u0006\u00b6f7T\u0002\u00fa\u000f\u00acJ\u0018\u0098\u00cf\u00c0\u0083\n\u00ba\u00c9p\u001f}P0\u001d\u00c4\u0005\u0013d\\\u00a7\u00b1\u0093\u00d3vU E\u008e{\u0080\u00c6v\u0003\u00ec\u00fc\u0002L\u001e\u0011\u000e\u00de\u00b2V{F!m\u00fe\u00bb\u00a6G\u00f2\u00a8D\u00d5\u00ef\u00a7i\u0018~Y\u0085JK\u00d0x\u001c\u00c3p\u0098\u00f7\u00d2\u00ffA\u0017\u0004\u00f2{&mf\u008f\u0007\u0010\u0083z\u00dd\u00c5\u0080\u009a\u00c4\u0080\u00aax\u00c6+;\u008d\u0016\u0090\u0018/\u00a5\u00af\u0099\u00d5x\u0086C\u00c1\u00a8\"^d)\u0012\u009a\"\u001f\u00ce8\u0084\u0016\u00d2\u00ed\u0018\t\u00b5\u0019Q\u00cf\u00a6\u00da}\u00d6\u00b2\u009ck\u00c3\u00ed\u0089\u00f3\u00e8\u000e\u00b0,\u00b1%#{\u0010`\u009f\u00c9\f\u00bdY\u0005\u0016\u00c4\u00c7h\u00ee\u0002V\u001f\u009d \n\u00d30e\u00cb\u00cb\u00dd\u00c2\u00ed\u00f3\u00ec\u001a\u00b5[j\u00f6\u0012~\u00f6W\u00c4\u0011A\u00ceE\u00c5\u00bb,\u00d7|o\u00f20\u00b6\u0017\u00cf\u00d2_\u009a\u00c9\u00d2JVy#Z\u00d34zP\u00947+sN\u00cb0\u00fdL\u00c1\u00b6:\u008a\u00dd\u00d3&\u001f\u00edh\rW\u00df9\u00f6\u0000R\u00a4F\u00862\u008d\u0010\u00b5l\u00a6C\u00de(\u00dc\u001am`\u000e\u0084\u00a1\u001f^\u00eb";
                        var17_9 = "\u00ae\u0096\u00d0\u00a7A\u0090\u00f7\u008aVxf\u0094~\u00fe2\u00c9[\r7U\u00fa\u00c4m50@7\u0005y\u00d8\u00c1\u00ebF\u00ea\u001b\u00dawy4\u00d3\u00be\u00c5\u00e5\u00a3\u0088\u0013\u00d7]\u00f0\u00d5\bj-*\u00af\u0090+\u008fb\u00a9O\u007fg\u00d6\u00ba\u00c80\u00b7\u008d\\\u00ea\u0005\u0015\u0010\u009d-\u0092\\\u009c\u00f2\u001fs\u00ad\u00ec\u00be\u001f\u00e2\u00d2\u00b3\u001d8\u0099\u0087*\u0081\u00d5:k\u00ca^\u00d7o[\u009c\u00d3\u00a2\u00f2\u00fe\u00f6\u000fOX\u00ee\r\u00a6\u00b02\u00b5\n>\u00ae\u00fd80\u00e7\u00ed+\u00d6\u00f8D\u00c6\u0018\u0001\u00edV\u009c\u0010\u001a\u0096\u0004\u0096\u0019\u00d6\u0095\u00c1\u00d9\u00f8\u00e0\u00e4H\u00f7\u00b3\u00a9\u008d\u0006\u00e71N\rd\u0090\u000e-\u0088w\u009a\u00a9~\u00f2\u00bf,\u00e2Q[WatermarkWidget\u00d6\u0017>@\u0013\u00c4)'\u00b0\u00d9\u0016\u00c4\u00b1\u0010\u00e6\u00deP\u00acY\u00a0\u00c1\u0007\u0085\u00da\u009c\u00cf\u00d4\u00e9\u00a2\u00a0 \u00b5*\u00d5\u00de4P\u00bd\u0080\u00b5\u00e4\u00c3\u0006\n\u00a0W=\u00fa\u00a0\u00e3\u008fPq\u00a1-\u00fd|Av\u00e4\u00ea\u0093\u00ad\bO\u00a5r\u00ce\u00c6L\u0088=\u008b\u00c7~\u00ec\u00d78\u0098,:k\u00de'WatermarkWidget\u00ef\u00a7\u0001\u0089\u00fb\u00d89h\u00de\u00ac\u00cf\u009b\u00f80%\u00b3\u00e3\u00d9\u00af\u0014\u00ec\u00bfiX\u0096=dn\u00c65,\nP\u009f\u00168:\u0090\u0091\u008f\u0006\u00c6\f\u009fF\u0092rf\u00d5\u000bo!\u00cf\u00a7\u0095\u00d7\u00c5\nbB9\tD\u00ad\u00fasE\u00b9\u00fe/c>)\u00b9a\u0017!i\txfu\u0090\u00dc\u009d\u0005\u0097\u001c\u00ecT\u00a2u\u00a4W\u00ab\u008ad\u00c8\u000b\u0001\u00f1\u00e7\u00ef\u00e8 \t\u00ed\u00a0\u00bf&\u0013c\u0010\u0003\u00d4baR\u00cdy:\u008b*\u008f\u0006\u00a1w\u00a3\u00a5 C&\u00f2\u00fcO\u0000\u0087LG<\u00d8\u0088\u00e2\u00a3\u00a2\u00a3\u009bd7J\u0015\u0089aa\u001aC\u0013\u00a0WE^K\u0018?\u00d9\u0017.G\u00c8\u00bc\u00a95\u00bc\n\u0081\u00a3]\u00fd\u00b0\u00b3\u00b9\u008f\u000b>\u009e\u00ad\u00e88\u000fp\u001b\u001d\u00bd\u00d4\u00a5\u00f5_\u00be-#&l\u00ba\u00b7D\u00d9\u00a3:\u0095]8\u0092\u00e7\u008a\u0000\"=<3\u00c3\u00a4\u00be\u00b6\u00e4\u00f6\u00b2\u00ccF1\u00ca./\u00d7K\u001c\u008d}\u009a\u0010\u0018\u0001\u00c8\u00c0.\u0018F \u00e6\u00b5?\u00d54d\u00b90\u00ff\u001f\u009al\u0003\r\u00b4\u009c\u00cc\u0087\u001b}l\u00bb \u00c5A\u0005\u000f\u00c5\u0007j\u00be&\u00f7\u00ac\u0097\u0002s\u00dcP@\u00c7\u00a7l\u00f6\u00b9Q6\u00b6d\u008b\u00c3\u00f4\u00f7J\u00d1 \u00cb\u009a\fz\u00ad+k\u0013\u00bd\u00e3Z\u008e\u009bg\u0017\u00a3\u00c3\u0018'\u009b\u0087hV\u000e\u00ae!Q\u00a1\u00d2:6\u00b5 r\u00bc\u00ef\u00a6\u00ea\u00ce%\u00c85q\u00bah\u00c5\u00d1\u0095\u00a2\u00c5\u0016\u0002E\u00b5\u00eaF\u00cd\u0018\u0010V6\u000e{\u00d6e \u0095\u0081\u0087\u001f\u009by\u00edu\u0010\u00885\u009f\u008bk\u008d\u00e0\u0092M\u008d4\u0084)U&\u00f2\u0016\u0097\u0011\u0007r\u0004\u00fa\u0010F\u00f5J\u00c4n\u00a8uK\u00b1\u00d3\u0084w\u00ba:\u00b9\u00b3(\u00e4\u00f3\u00a9\u00fb\u00a7/\u00df\u0084s\u000b\u00e7\u00eaj\u00c6\u00e4Z\u00e1\u00c8\u00f6\u00d6M\u001a3l[\u00ddL\u008ba\u00cawW^sn\u00b7$\u000e5\u00ec \u009b8v\u0090\u0006\u00a2\u00cd4\u00f4\u00f4\u00f5k\u0095R\u0091\u00d8\u00db\b\u001a\u00fa]\u00e1\u0095)\u00b1K\u00c5\u000e\u00d7\u00c11\u00d2  \u00b6\u0096\u00a9H\u009f]S}\u00bb~\u00b8\u0099\u00d9\u008e\u00db\u001b\u00b4\u00c5\n\u00d7\u00c5P\u00a9\u001d)=y;rr\u0088 X\u009b3x@\u009b@\u00a4\u00d1\u00b4\u0089\u0000G\u0097\f{\\\u00bd\u0006\u00d1\t\u001b\u00b9Y\u00bd\u00d1\u00e0\u00a5\u0088\u00fd\u00eb\u00ed \u008aS\u00af\u0089\u0084\u00b1\u00fb\u00e9M\u00d6WDP\u00e8\u00a06\u00d6]CIF\u00f6\u00b3;\u0087\u00801\u009b\u00bb\\\u00d5\t\u00d8\u009d\u0083\u00fbIJ\r/\u00e9@\u00ea\u0007\u0015\u008f\u000f\u0014\u00d9\u00dc\u00a4W\u00d9l\u00a4.\u00e8\u00e8ex\u00d2%\u00e1<ge=\u00177\u0019\u0091\u00b8\u00ee\u0002\u00f8\u00fb\u001f\u00ca-\u00f9\u0086\u0087\u0097\u00c9|\u00b3x\u00cf\u0093\u00cd\u00e0(auf\u00dfNI\u00cf\u0000\u00d4\u00e8\u00d4\u00a9\u008d\u00cep\u009eQ%\u00d6\u0011\u00dbW$\u00c6]g=c\u000b\u00d6\u00e1\u0002\u00e6\u00dfCX\u00cc\u00a9\u00c4]\u0083\u00de/0x1%|\u00bf\u001236\u0082\u00b7(\u0093_\u00dc\u00de\u00bc\u00e6\u00db\u00c7\u00a5X\u009a\r\u00b6\u00dc\u00f8\u00bd\u00a8\u00cb\u007f\u00d0\u009d$\u0097\u00b4\u00f0%Q\u00e6\u0003jKd\u00b2\u00b2\u0013\u00c6\u00cb\u0010$\u00ee\InventoryManager\u0090`\u008c\u0014}P\u00b5\u007f\n@+\u00cc\u008d,g\u0006M\u00e63v\u00c9\u00df\u009e\u00cc\u009eU\u00e8Vi\u00a5\n\u0013TA\u00cc\u0099\u00c0 \u0019\u0085\u001f&\u008e \u00c3\u00dc\u0013\u00cf\u00aa\u00ca\u00ef\u00f4\u00af\u00c6W\u00f9\u00e4\u00ccQ&\u0018p\u00112\u00e0\u00a57s\u00dfwJs\u00fd\u00d8p\u00cb\u0004\u0015f]\u00cb\u00car\u009d\u00f0\u0018\u00c6wK\u00f4\u00e3?\u0094\u00b6\u00bdK\u00b1\u00eb0\u0004u\u00cbom\u0000i\u008e\u00c3?\u00de\u0018LZ~+\u009c\u008c<\u0019\u0090\u00adLa\u00ee\u0018\u00f0\u00ads\u00c4\u008e\u00a8w\u00e4\u001ch\u0018\u00d8\u008a_\u00ec2\u00ecZ\u0002\u00daQ\u00fd\u00b7\u00e40\u00db\u00cbT\u0086$\u0002\u008a\u00b8\u00f5c(b\u00ff\u0000~\u009f\u00fc\u001f\u00fe\u0092\u0089pLb\u0082,\u00d1*_\u00d1\u00cd\u000fn,6%\u00d9\u00b9\u00e4\u00e9\u008a!7\u00a3K\u00fcg\u00c4\u001b\u00e0\u00f98\u008c\u00d0\rW\u00b8\u0012t\u0094\u00f2E\u00f5\u00eaLp\u00a4\u00c8\u00a6\u00adb#YV\u0088\r\u00cb \u00eb\u00afTT\u00a7,\u00ea0\u00dc\u00e3\u00b9\u00de\u0091~\u00c1\u00a6\u00f3\u00c2\u00ces\u00ce\u00ff_\u00fe\u00f8rM\u0019\u00f4\u001fpz\u00d7\u00eb\u00b0\u00ea\u00e8\u00a0\u0084\u00d1\u00f7\u00bdo\u009d;\u00b5\u00c60\u0013s\u00c8a1\u008em\u00f0\u00df8AC`\u0089\u00b7L\u00bc7\u000b&\u00ae\u00e2in?\u00dcP\u00e3\u0082\u0006C\u007f\u00bd\u008f1\f\u00b0\u00f8\u00bb\u00a0\u00ac\r\u00ff\u0084_\u0080\u0014\u00cf'w\u001d\u009d\u00d0\u000b\u0097\u00e6\u0019\u00f5P\u001f\u00a2\u009a\u000ezi\u00bf\u00921\u00fdcK<<ZS\u0099\u0084\u00a0t\u00c2\u0001\u0081\\;zDGt\u00b4\u0099\u0019\u00f2\u00f5\u00f0e8\u001cK\u00cf\u0013\u0010\u00e2\u00b4\u00a3;g\u008bd\u00bfq\u009b}P\u00ab\u00e1\u00cf\u001f\u0018Qip\u00e6\u0087\u00f3\u0006\u00bev\u00af\u001b\u00e5\u00e2\u001c\u00a1O\u0001\u009d\u008f\u0094X\u001a\b\u00e1\u0093\u00d0\u00cd\u0096\u0013S\u00bd%sM\u0010\u0014r\u00a4%G\u00c3G\u00e7\u00ef9if\u0003$V@ \t\u0088.US\u0002\u00e8\u00d9\u00f8q\u008e\u001e|\u008c\u00e7[<K\u00e9^xX\u00b9j\u00cd\u008eX\u0001}\u00df\u001aJ\u0010\u00f7\u00a8\u0005\u000b\u000f\u0094E#\u00a9\u00b0J\u00da\u00a8\u00c0\u0011w\u0010hU[T\u00fd\u0094!\u00aex\u00f2\u00ef\u00b3\u00a9z\u007f\u00d0\u0010\u0002\u00af.\u0084\u00ed\u00bfn\u001dsG\u0006,6\u00b6\u00e2\u007f \u00f4kh\u00ce\u0014\u00dc\u0089\u00dc\u0090\u009c}M\u001d\u00b9\u00d8\u009f\u001aR\u00cc\u0095\u0011M\u00a2\u0099\u00fa)\u00d9\u00d0\u00fb\u000f\u00e9~(\u00cf$I^$\u0019\u00dc\u00d6\u00eb\u00d3e\\\u0015\u00c3\u00d6\u00c1%\u00e1!\u0006\u0014\u00e8#\u00c6\u009a\u00d2\u00c0,\u00b2cf/\u00fd\u00d5y\u00af\u00b96\u009f\u00e2\u0018\u0089\u0015\u00a7I\u00da\u00f2\u00c5\rV\u00e8\u00c76\u009a\u0012\u0081H\u0001\u0092\u00a3\u009a\u00bcJL\u00d4\u0010\u00f9\\\u00d0\u00a7W\u00a0f\u00a9#\u009f\u00b5\u0085F\u00db\u00a5\u00f5xd\u0010^\u00cc7\u00e6jc'h\u00bc\u00c4q>\u00f5\u0006\u00f6It\u00d7\u00e3S\u009b\u00b8o\u0085\u00ee,\u00b9Y\u00f1\u00c3\u00d6\u0007\u00f2\u0092-?\u00c07\u00029\u00b3\u00d0\u0010l~rs\u00d8B:Ryj\u00c7\u0017\u009f(\u00b8\u0017$\u00e77Slo\u00b7;S\u00fa\u0099u\u00d65O\u0088\u00eavC\u0003\u00db\u00a1\u00a1\u00b1D\u00f5=\u009c^\u00af\u0097%\u0019\u00f8\u0010\u009c}\u00b0^0\u00eb\u009c\u00c2Aj5\u00ea\t\u00ed\u00edJ\u0002B\u00c5\u00ca\u00bby\u0013\u00f2 \u00a6\u00f6\u00d85\u007f\u00e5\u0096\u00d4AC\u0007k$n\u0017G\u00e3\u00d7\u0092\u00e2\u00066[\u00e2\u00a8i\u00d9\u0017ln/O\u0018R0\u0016\u00a7\u00b0\u0007\u007f\u00d2\u0085\u00f1\u00ab\u00ad\u00aer\u00db\u00af\u008e\u00f6S\u00b0I/\u00c6\u008c\u0010\u007f\u00ad\u00df\u0015\r\u008a\u00f5 \u00fc\u00e8QR\u00af\u00ed\u00c9\u00d0\u0010\u0090\u00aa`,\u008f\u0015\u0092\u00b3QYd/\u00b9V\u00b6$(\u009f\u0083!\u0083^Gx\t~?\r\u00c4\u00aa\u0019v\u001e\u00bf}]\u00b1\u00da\u00c9\u00b9T\u0086q\u00b1];\u00be\u0006\u00b6f7T\u0002\u00fa\u000f\u00acJ\u0018\u0098\u00cf\u00c0\u0083\n\u00ba\u00c9p\u001f}P0\u001d\u00c4\u0005\u0013d\\\u00a7\u00b1\u0093\u00d3vU E\u008e{\u0080\u00c6v\u0003\u00ec\u00fc\u0002L\u001e\u0011\u000e\u00de\u00b2V{F!m\u00fe\u00bb\u00a6G\u00f2\u00a8D\u00d5\u00ef\u00a7i\u0018~Y\u0085JK\u00d0x\u001c\u00c3p\u0098\u00f7\u00d2\u00ffA\u0017\u0004\u00f2{&mf\u008f\u0007\u0010\u0083z\u00dd\u00c5\u0080\u009a\u00c4\u0080\u00aax\u00c6+;\u008d\u0016\u0090\u0018/\u00a5\u00af\u0099\u00d5x\u0086C\u00c1\u00a8\"^d)\u0012\u009a\"\u001f\u00ce8\u0084\u0016\u00d2\u00ed\u0018\t\u00b5\u0019Q\u00cf\u00a6\u00da}\u00d6\u00b2\u009ck\u00c3\u00ed\u0089\u00f3\u00e8\u000e\u00b0,\u00b1%#{\u0010`\u009f\u00c9\f\u00bdY\u0005\u0016\u00c4\u00c7h\u00ee\u0002V\u001f\u009d \n\u00d30e\u00cb\u00cb\u00dd\u00c2\u00ed\u00f3\u00ec\u001a\u00b5[j\u00f6\u0012~\u00f6W\u00c4\u0011A\u00ceE\u00c5\u00bb,\u00d7|o\u00f20\u00b6\u0017\u00cf\u00d2_\u009a\u00c9\u00d2JVy#Z\u00d34zP\u00947+sN\u00cb0\u00fdL\u00c1\u00b6:\u008a\u00dd\u00d3&\u001f\u00edh\rW\u00df9\u00f6\u0000R\u00a4F\u00862\u008d\u0010\u00b5l\u00a6C\u00de(\u00dc\u001am`\u000e\u0084\u00a1\u001f^\u00eb".length();
                        var14_10 = 24;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Scaffold.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "d\u00ee=\u0014\u0084\u00f1\u00c7\u00c7\u0016\u0095T39'\u00f39\u0010\u0001\u00e2&\u000bpf|\u00cd^\u00041D\u00e29\u0007\u00a5";
                            var17_9 = "d\u00ee=\u0014\u0084\u00f1\u00c7\u00c7\u0016\u0095T39'\u00f39\u0010\u0001\u00e2&\u000bpf|\u00cd^\u00041D\u00e29\u0007\u00a5".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Scaffold.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                Scaffold.d = var18_6;
                Scaffold.e = new String[56];
                Scaffold.r = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[25];
                var3_16 = 0;
                var4_17 = "|\u0099{@\u00e1\u00c9\u00a8\u00cb\\^3\u00d0\b\u00a5\u00d1\u00a6\u00c0j\u0013xV09*D;\u00c4\u00ff\u00aa\u00f6P<\u0013O37\u0086\u00c8\u0099\u0098\u008bc\u00e1\u001b\u0099\u00cb\u0013\u00fbO\u00e9\u00b6\u00e2z\\}\u0010\u00c9\u0005u\u00d8k\u00f9\u00b2\u0017_deb\u00c1\r\u00bb\u001f\u0089\u008bl\u00b5\u0003\u00d3\u001b\u00d2\u00b0\u00e5\u00ef\u00df\u00b2\u008eKf\u00ba\u00db\\\u00e8\u0005\u0090f\u00e5\u00dcLj\u00b3^\u001b*\u0003jpH\u00ac`&\u0017HN$z\u00be8\u00b7\"\u00a8\u00fd\u00d7l\u00fe{\u001a\u0089)u{\u001f\u00c4F\u00b2\u00d8A\u009e\u001e\u00b6\u0005\u00e7,\u00a1\u00186M\u00fd\u00c2M\u00f2\u0080*E1\u00dd\u0086\t@\u00fa\u0010R\u0012\u00e8\u001b#\u00d3\u001c\u00a4:\u0018?.^\u00b2\u00dag76a\u00da\b\u00e8v\u00b7";
                var5_18 = "|\u0099{@\u00e1\u00c9\u00a8\u00cb\\^3\u00d0\b\u00a5\u00d1\u00a6\u00c0j\u0013xV09*D;\u00c4\u00ff\u00aa\u00f6P<\u0013O37\u0086\u00c8\u0099\u0098\u008bc\u00e1\u001b\u0099\u00cb\u0013\u00fbO\u00e9\u00b6\u00e2z\\}\u0010\u00c9\u0005u\u00d8k\u00f9\u00b2\u0017_deb\u00c1\r\u00bb\u001f\u0089\u008bl\u00b5\u0003\u00d3\u001b\u00d2\u00b0\u00e5\u00ef\u00df\u00b2\u008eKf\u00ba\u00db\\\u00e8\u0005\u0090f\u00e5\u00dcLj\u00b3^\u001b*\u0003jpH\u00ac`&\u0017HN$z\u00be8\u00b7\"\u00a8\u00fd\u00d7l\u00fe{\u001a\u0089)u{\u001f\u00c4F\u00b2\u00d8A\u009e\u001e\u00b6\u0005\u00e7,\u00a1\u00186M\u00fd\u00c2M\u00f2\u0080*E1\u00dd\u0086\t@\u00fa\u0010R\u0012\u00e8\u001b#\u00d3\u001c\u00a4:\u0018?.^\u00b2\u00dag76a\u00da\b\u00e8v\u00b7".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "N\\O\u00f5{S\u00e9q\u0090\u00e9'\u0018D\u0004\u00d9\u008a";
                    var5_18 = "N\\O\u00f5{S\u00e9q\u0090\u00e9'\u0018D\u0004\u00d9\u008a".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        Scaffold.l = var6_15;
        Scaffold.q = new Integer[25];
        594238084531703658L ^ var20;
        var28_23 = new KProperty[14];
        7742495936784081907L ^ var20;
        6995429250447954288L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "timing", "getTiming()Lsu/catlean/EnumHolder101;", 0));
        1490283283999393174L ^ var20;
        6739138303215857841L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "autoSwitch", "getAutoSwitch()Lsu/catlean/EnumHolder20;", 0));
        676431043208317911L ^ var20;
        180150232819563462L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "tower", "getTower()Z", 0));
        7489023287917318363L ^ var20;
        2899251460897812501L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "safeWalk", "getSafeWalk()Z", 0));
        4548862715506016041L ^ var20;
        8328443481811832959L ^ var20;
        var28_23[4] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "allowShift", "getAllowShift()Z", 0));
        2352310260249175689L ^ var20;
        3190218243607595622L ^ var20;
        var28_23[5] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "legit", "getLegit()Z", 0));
        4611650292111466528L ^ var20;
        7329014305857998390L ^ var20;
        5463706489344744932L ^ var20;
        var28_23[6] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "saveAngles", "getSaveAngles()Z", 0));
        2554640525600441297L ^ var20;
        3130548130869340288L ^ var20;
        780517000633915154L ^ var20;
        var28_23[7] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "telly", "getTelly()Z", 0));
        1181306080910472962L ^ var20;
        3743926049411435135L ^ var20;
        4764912573015551208L ^ var20;
        var28_23[8] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "clamp", "getClamp()Z", 0));
        7161443084594212335L ^ var20;
        6298400645350142052L ^ var20;
        5687568020486395912L ^ var20;
        var28_23[9] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "airPlace", "getAirPlace()Z", 0));
        6681852288882949116L ^ var20;
        2045948670202061735L ^ var20;
        5232856285354877714L ^ var20;
        var28_23[10] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "grimDelay", "getGrimDelay()Z", 0));
        2409483550255368238L ^ var20;
        1997847755299127526L ^ var20;
        5296654111855064403L ^ var20;
        var28_23[11] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "keepY", "getKeepY()Z", 0));
        4489942977613970990L ^ var20;
        2293978546688861203L ^ var20;
        9025673716273910592L ^ var20;
        var28_23[12] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "rotate", "getRotate()Z", 0));
        8897739577391933658L ^ var20;
        7332241487455138703L ^ var20;
        6863780197316810175L ^ var20;
        var28_23[13] = Reflection.property1(new PropertyReference1Impl(Scaffold.class, "grimSilent", "getGrimSilent()Z", 0));
        Scaffold.T = var28_23;
        Scaffold.o = new Scaffold(var26_3);
        8776286083251563365L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.J = SettingFactory.M((ModuleApi)Scaffold.o, "timing", EnumHolder101.GRIM, null, null, 12, null, var22Fixall);
        6272795138420512376L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.v = SettingFactory.M((ModuleApi)Scaffold.o, "switch", su.catlean.EnumHolder20.Silent, null, null, 12, null, var22Fixall);
        9220000406479061939L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.w = SettingFactory.R(Scaffold.o, "tower", true, null, null, 12, var24_2, null);
        7048692144011509400L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.f = SettingFactory.R(Scaffold.o, "safe-walk", false, null, null, 12, var24_2, null);
        7978401063375783457L ^ var20;
        Scaffold.y = SettingFactory.R(Scaffold.o, "allow-shift", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        6807956520078492401L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.B = SettingFactory.R(Scaffold.o, "legit", true, null, null, 12, var24_2, null);
        8743786070942824033L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.x = SettingFactory.R(Scaffold.o, "save-angles", true, null, null, 12, var24_2, null);
        8284925299453965818L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.g = SettingFactory.R(Scaffold.o, "telly", false, null, null, 12, var24_2, null);
        5752398417157916318L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.u = SettingFactory.R(Scaffold.o, "clamp", true, null, null, 12, var24_2, null);
        1267115661875676366L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.z = SettingFactory.R(Scaffold.o, "air-place", false, null, null, 12, var24_2, null);
        6835277919790996174L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.L = SettingFactory.R(Scaffold.o, "grim-block-fly", false, null, null, 12, var24_2, null);
        1069774979312882164L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.Q = SettingFactory.R(Scaffold.o, "keep-height", false, null, null, 12, var24_2, null);
        4075465819423799186L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.n = SettingFactory.R(Scaffold.o, "rotate", true, null, null, 12, var24_2, null);
        2152078967954808210L ^ var20;
        4489942977613970990L ^ var20;
        Scaffold.K = SettingFactory.R(Scaffold.o, "grim-silent", false, null, null, 12, var24_2, null);
        Scaffold.i = new ReflectionUtil84();
        v16 = Queues.newConcurrentLinkedQueue();
        7674274123133021358L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v16, "newConcurrentLinkedQueue(...)");
        Scaffold.c = v16;
        v17 = Queues.newConcurrentLinkedQueue();
        2371088082499038454L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "newConcurrentLinkedQueue(...)");
        Scaffold.W = v17;
        Scaffold.m = new ReflectionUtil84();
        var28_23 = new BlockPos[Scaffold.c("g", (int)2428, (long)(6192817326988244493L ^ var20))];
        var28_23[0] = new BlockPos(0, 0, 0);
        var28_23[1] = new BlockPos(-1, 0, 0);
        var28_23[WatermarkWidget] = new BlockPos(1, 0, 0);
        var28_23[3] = new BlockPos(0, 0, 1);
        var28_23[4] = new BlockPos(0, 0, -1);
        858317212296030912L ^ var20;
        var28_23[5] = new BlockPos(-WatermarkWidget, 0, 0);
        4611650292111466528L ^ var20;
        var28_23[6] = new BlockPos(WatermarkWidget, 0, 0);
        2554640525600441297L ^ var20;
        var28_23[7] = new BlockPos(0, 0, WatermarkWidget);
        1181306080910472962L ^ var20;
        858317212296030912L ^ var20;
        var28_23[8] = new BlockPos(0, 0, -WatermarkWidget);
        7161443084594212335L ^ var20;
        var28_23[9] = new BlockPos(0, -1, 0);
        6681852288882949116L ^ var20;
        var28_23[10] = new BlockPos(1, -1, 0);
        2409483550255368238L ^ var20;
        var28_23[11] = new BlockPos(-1, -1, 0);
        4489942977613970990L ^ var20;
        var28_23[12] = new BlockPos(0, -1, 1);
        8897739577391933658L ^ var20;
        var28_23[13] = new BlockPos(0, -1, -1);
        Scaffold.I = var28_23;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x117A;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Scaffold", exception);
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
            Scaffold.e[n11] = Scaffold.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Scaffold.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Scaffold" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x433C;
        if (q[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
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
                throw new RuntimeException("su/catlean/Scaffold", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Scaffold.q[n11] = n12;
        }
        return q[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Scaffold.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Scaffold" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Scaffold.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Scaffold.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

