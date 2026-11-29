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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.WorldUtil02;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder118;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class Blocker
extends AutoActionBase {
    @NotNull
    public static final Blocker K;
    static final KProperty[] W;
    @NotNull
    private static final LambdaFn33 P;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static List e;
    private static final long c;
    private static final String[] k;
    private static final String[] q;
    private static final Map s;
    private static final long[] y;
    private static final Integer[] z;
    private static final Map A;

    private Blocker(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6DE5F746155L;
        long cfr_ignored_0 = 0x68DB4517519A41ECL ^ l10;
        long cfr_ignoredFixall = 0x7584A2D3C7646E55L ^ l10;
        super("blocker", CategoryRegistry.N(), l11, 200, false);
    }

    private final float J(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x42D013EAA930L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, W[0], (short)n11, n12)).floatValue();
    }

    private final void Q(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2BDC538D4BCCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        P.P(this, n10, W[0], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6FF0FD2BFF23L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, W[1], (short)n11, n12);
    }

    private final void u(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6070E8AE58F9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        m.P(this, n10, W[1], (short)n11, bl2, (short)n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2B8B80D51DA9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n10, this, W[WatermarkWidget], (short)n11, n12);
    }

    private final void Q(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0x109A8603751CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, W[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    @Flow
    private final void P(AfterReceivePacket afterReceivePacket) {
        block29: {
            int n10;
            BlockPos blockPos;
            BlockBreakingProgressS2CPacket blockBreakingProgressS2CPacket;
            String string;
            long l10;
            long l11;
            block33: {
                block31: {
                    long l12;
                    block32: {
                        List list;
                        block30: {
                            Packet<?> packet;
                            long l13;
                            long l14;
                            int n11;
                            int n12;
                            int n13;
                            long l15;
                            block28: {
                                long l16 = l11 = c ^ 0x53153C6B46FCL;
                                l15 = l16 ^ 0x1693BFA9D86BL;
                                l10 = l16 ^ 0x3C941826AEB6L;
                                long l17 = l16 ^ 0x4782A6F60114L;
                                n13 = (int)(l17 >>> 48);
                                n12 = (int)(l17 << 16 >>> 32);
                                n11 = (int)(l17 << 48 >>> 48);
                                l14 = l16 ^ 0x2F1D4EA65779L;
                                l12 = l16 ^ 0x4A6E9188A988L;
                                l13 = l16 ^ 0xE15EC764B02L;
                                string = "gSun7";
                                try {
                                    try {
                                        packet = afterReceivePacket.getPacket();
                                        if (string == null) break block28;
                                        if (!(packet instanceof BlockBreakingProgressS2CPacket)) break block29;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    Packet<?> packet2 = afterReceivePacket.getPacket();
                                    packet = packet2;
                                    long cfr_ignored_0 = 0x1402327E408CB203L ^ l11;
                                    Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket");
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            blockBreakingProgressS2CPacket = (BlockBreakingProgressS2CPacket)packet;
                            list = this.i((short)n13, n12, (short)n11);
                            BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)this.W(l14, (Entity)Mc.f(l15))));
                            long cfr_ignoredFixall = 0x73B7C500518637FCL ^ l11;
                            Intrinsics.checkNotNullExpressionValue(blockPos2, "containing(...)");
                            blockPos = blockPos2;
                            try {
                                try {
                                    n10 = blockBreakingProgressS2CPacket.getProgress();
                                    if (string == null) break block30;
                                    if (n10 != 0) break block29;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n10 = this.I(l13) ? 1 : 0;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (string == null) break block31;
                                        if (n10 == 0) break block32;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = list.contains(blockBreakingProgressS2CPacket.getPos()) ? 1 : 0;
                                    if (string == null) break block31;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n10 == 0) break block32;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            BlockPos blockPos3 = blockBreakingProgressS2CPacket.getPos();
                            long cfr_ignored_2 = 0x16917C6D87D804E0L ^ l11;
                            Intrinsics.checkNotNullExpressionValue(blockPos3, "getPos(...)");
                            long cfr_ignored_3 = 0x448323B9656420EL ^ l11;
                            e.add(new WorldUtil02(blockPos3, 0, false, l10, 6, null));
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = this.t(l12) ? 1 : 0;
                }
                try {
                    try {
                        if (string == null) break block33;
                        if (n10 == 0) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = Intrinsics.areEqual(blockBreakingProgressS2CPacket.getPos(), blockPos.up(WatermarkWidget)) ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                block34: {
                    try {
                        try {
                            try {
                                if (string == null) break block29;
                                if (n10 != 0) break block34;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = Intrinsics.areEqual(blockBreakingProgressS2CPacket.getPos(), blockPos.up(3)) ? 1 : 0;
                            if (string == null) break block29;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (n10 == 0) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                BlockPos blockPos4 = blockBreakingProgressS2CPacket.getPos();
                long cfr_ignored_4 = 0x12CA215F1BD223ABL ^ l11;
                Intrinsics.checkNotNullExpressionValue(blockPos4, "getPos(...)");
                n10 = e.add(new WorldUtil02(blockPos4, 0, true, l10, WatermarkWidget, null)) ? 1 : 0;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void y(PlayerUpdateEvent playerUpdateEvent) {
        block5: {
            int n10;
            long l10;
            long l11 = l10 = c ^ 0x26996B2764C1L;
            long l12 = l11 ^ 0x56B955FB3F2CL;
            long l13 = l11 ^ 0x2D98A4F613BAL;
            long l14 = l11 ^ 0x4C2618FAF67CL;
            int n11 = (int)(l14 >>> 32);
            int n12 = (int)(l14 << 32 >>> 56);
            int n13 = (int)(l14 << 40 >>> 40);
            Iterator iterator2 = e.iterator();
            String string = "gSun7";
            while (iterator2.hasNext()) {
                WorldUtil02 gg2;
                block6: {
                    gg2 = (WorldUtil02)iterator2.next();
                    int n14 = gg2.Y();
                    try {
                        try {
                            gg2.Q(n14 + 1);
                            float f10 = (float)gg2.Y() / 40.0f - this.J(l12);
                            n10 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                            if (string == null) break block5;
                            if (string == null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (n10 <= 0) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignoredFixall = 0x482F30B2C60C8FEL ^ l10;
                    AutoActionBase.X(this, this.p(gg2.W(), l13, gg2.A()), false, n11, (byte)n12, n13, gg2.A(), null, false, 26, null);
                }
                long cfr_ignored_2 = 0x5BF3D3CC00B6184EL ^ l10;
                gg2.Q(Math.max(150, gg2.Y()));
                if (string != null) continue;
            }
            n10 = e.removeIf(arg_0 -> Blocker.I(Blocker::f, arg_0));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List p(BlockPos blockPos, long l10, boolean bl2) {
        List list;
        List list2;
        block14: {
            CallSite callSite;
            block13: {
                block12: {
                    l10 = c ^ l10;
                    list2 = new ArrayList();
                    callSite = ReflectionInterop.a("A", (long)8503921145952466914L, (long)l10);
                    try {
                        boolean bl3;
                        try {
                            bl3 = bl2;
                            if (callSite == null) break block12;
                            if (!bl3) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        BlockPos blockPos2 = blockPos.up();
                        Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)Blocker.c("u", (int)12031, (long)(0x15062AE651241B7CL ^ l10))));
                        bl3 = list2.add(blockPos2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (callSite != null) break block14;
            }
            block6: for (Direction direction : EnumHolder118.f) {
                try {
                    do {
                        if (l10 > 0L) {
                            list = list2;
                            if (callSite == null) return list;
                            BlockPos blockPos3 = blockPos.offset(direction);
                            Intrinsics.checkNotNullExpressionValue(blockPos3, (String)((Object)Blocker.c("u", (int)6415, (long)(0x4AD0D12DBE7BAC85L ^ l10))));
                            list.add(blockPos3);
                        }
                        if (callSite != null) continue block6;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
        list = list2;
        return list;
    }

    /*
     * WARNING - void declaration
     */
    private final List i(short s10, int n10, short s11) {
        List list;
        void var16_23;
        Iterable iterable;
        Iterable iterable2;
        BlockPos blockPos;
        String string;
        List list2;
        int n11;
        int n12;
        int n13;
        long l10;
        block17: {
            Object object;
            long l11 = l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ c;
            long l12 = l11 ^ 0x554B29E0057L;
            n13 = (int)(l12 >>> 48);
            n12 = (int)(l12 << 16 >>> 32);
            n11 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x654F601B45E2L;
            long l14 = l11 ^ 0x5CC19114CAF0L;
            list2 = new ArrayList();
            string = "gSun7";
            BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)this.W(l14, (Entity)Mc.f(l13))));
            long cfr_ignored_0 = 0x4E6A358A7EA65746L ^ l10;
            Intrinsics.checkNotNullExpressionValue(blockPos2, "containing(...)");
            blockPos = blockPos2;
            iterable2 = EnumHolder118.f;
            boolean bl2 = false;
            iterable = iterable2;
            Collection collection = new ArrayList();
            boolean bl3 = false;
            Iterator iterator2 = iterable.iterator();
            block12: while (iterator2.hasNext()) {
                object = iterator2;
                if (s11 < 0) {
                    if (string == null) break block17;
                    object = object.next();
                }
                do {
                    boolean bl4;
                    Object object2;
                    block20: {
                        block19: {
                            Direction direction;
                            Direction directioPhaseWidget;
                            block18: {
                                object2 = object;
                                Direction direction3 = (Direction)object2;
                                boolean bl5 = false;
                                try {
                                    try {
                                        directioPhaseWidget = direction3;
                                        direction = Direction.UP;
                                        if (n10 <= 0 || string == null) break block18;
                                        if (directioPhaseWidget == direction) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    directioPhaseWidget = direction3;
                                    direction = Direction.DOWN;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (directioPhaseWidget == direction) break block19;
                                bl4 = true;
                                break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl4 = false;
                    }
                    if (!bl4) continue block12;
                    collection.add(object2);
                    if (string != null) continue block12;
                    object = (List)collection;
                } while (n10 <= 0);
            }
            Iterator iterator3 = var16_23 = object.iterator();
        }
        block14: while (var16_23.hasNext()) {
            list = var16_23.next();
            do {
                block21: {
                    boolean bl6;
                    BlockPos blockPos3;
                    block22: {
                        iterable2 = (Direction)list;
                        long cfr_ignoredFixall = 0x65C13E6BCD3465B2L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(blockPos.offset((Direction)iterable2), "relative(...)");
                        long cfr_ignored_2 = 0x62AC3CB0A331C085L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)n13, n12, (short)n11).getBlockState(blockPos3), "getBlockState(...)");
                        try {
                            try {
                                try {
                                    bl6 = Intrinsics.areEqual(iterable.getBlock(), Blocks.OBSIDIAN);
                                    if (string == null) break block21;
                                    if (bl6) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (s11 > 0) break block21;
                                bl6 = Intrinsics.areEqual(iterable.getBlock(), Blocks.ENDER_CHEST);
                                if (string == null) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl6) continue block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl6 = list2.add(blockPos3);
                }
                if (string != null) continue block14;
                list = list2;
            } while (s10 < 0);
        }
        return list;
    }

    private static final boolean f(WorldUtil02 gg2) {
        int n10;
        block4: {
            block5: {
                long l10 = c ^ 0x69B23683B06CL;
                long cfr_ignored_0 = 0x5318E737EFDC7A48L ^ l10;
                Intrinsics.checkNotNullParameter(gg2, "it");
                String string = "gSun7";
                try {
                    try {
                        n10 = gg2.Y();
                        if (string == null) break block4;
                        long cfr_ignoredFixall = 0x4102693D3A30A39BL ^ l10;
                        if (n10 <= 200) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean I(Function1 function1, Object object) {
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
                        Blocker.c = KeyCombiner.a(207577605658632596L, 9189394259879840710L, MethodHandles.lookup().lookupClass()).a(255578579714075L);
                        EnumHolder135 = var20 = Blocker.c ^ 111376130810662L;
                        var22Fixall = EnumHolder135 ^ 11850478750101L;
                        var24_2 = EnumHolder135 ^ 82424317715212L;
                        var26_3 = EnumHolder135 ^ 34037639257883L;
                        Blocker.s = new HashMap<K, V>(13);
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
                        var18_6 = new String[20];
                        var16_7 = 0;
                        var15_8 = "\u00c2\u00d0\u00b8q\u0089\u00b6\u00e1\u00ee\u0093\u00dagC\u0013YM'(I\u00ce\"\u00cb\u00012\u00ac\u00cfR\u00e6\u00d6Q\u0094\u0010x\u0092\u00a8\u00b6A\u00a3/w\u00ab\u00f5\u00da\u00c9\u00ec+\u001c\u0018v\u0092/\u00be8\u00c4\u0091\u00ae`\u0005\u00b0\u0080G.i\u00c4\u0018\u00a4\u001b\u00a5\u009ba=\u00e2\u00b6F\r\u00e1\u009a-\u00b8&:\u0096H\u0085x09\u00d4\u00c2C\u008b/.no\u00a1D\u00e8x\u00e3\u00b4\u00b7k\f4Z[\u00fd\u001f\u0084\fH\u00e3\u00a5\u0015\u0007\u00be\u00ecg_\u00dc\f9\u00ee.\u00ee\u001b~\u00c6\u00a5\u00b0\u00f0x+\u009d\u00b9!\u00c1'\u00e5my\b)?:\u00924:\u00ac\u00f0\u00e6\u00cf\u00dc\t\u00a0\u0095\u00ee\u00dc\u00d8Fh\u00ff\u00af\u00e7\u0005\u00ffu\u00d6A\u00fb\u0017c/\u0015\u009b\u00be\u001c9\u0011T/\u00160B\u00e6\u00ff\u0005\u0003\u0084\u00bbY~\u00b9\u00da\u00ca\u00c8\u00eb5T\u00cdQ+\u00f50\u0094\u00a4vU'\u00c7z`<\u00f5\u0019\u00c0s\u00a0\u00a4!\u00cc[\u0007\u00d5n\u0014\u00b5\u00c4z\u0005\u009f2@z\u0018)\u00f1<\u0014I\u00ae^\u0096;cu\u00a4\u00e6\u00e1\u00bc\u00ee\u0006\u0083\u00af\u00a1\u0081#w\u009d r\u0011\u00b803\r\u00de\u008d\u00a0\u00c6O\u00bdKu\u0018\t\u00ac\u00f7\u00ca\u00dc\u0085\u00895g\u0087\n\u00b1\u00da\u0017\u0083\u001c\u0002 Yd\u00ca-|\u008a$\u009e\u0013Q\\\u0015\u0087P\u00a9\b\u00e1#\u00e4:\u00a09\u00ad|\u00d2:tB\u00fc\u00fc.\u00b9\u0010\u0094\u0082\u008ew\u008a\u0083\u00bet\u0010Xl1\u000bO\b\u00a9 \u0013\u00c1`\u0080Z\u00ff\u0081[\u0016\u00b2\u00a0.\u00c1\u00ebS\u0095\u00b2ns\u00d5$\u0094\u00c3;WatermarkWidget\u0084x\u00dc*}\u00d3\u00a9(\u00eev3\u00a7\u00c3\u008d\u00a0\u0095\u0088\u0018A\u0012\u00c1c\u009fCk\u00a3\u008d\u0082\u00f6\u00c1\u0093Z\u00a5\u001d\t\u00a4m\tL\u001e\u00b0\u00a2H\u009a\u00f4\u0004;\u00fb ,-\u00a4\u00d7\u00dbe\u00ea\u0090\u0092\u00a7\u00a8\u00f8S\u0094-/\u00a7n\u0012\u00b7\n\u0015\u00e7\u00c8.\u001f\u0090$\u00cf\u001e\u00f2\u00eb \u0086L\u00e2)A\u00b2\u00d9\u00aa\u008f\u00a9*\u0001$\u001d\"x\u00af\u00a8\u00e5q\u00d9\u008e\u0082\u00b7\u00deo3\u0089\u0081\u0086\u008fZ\u0010'\u00cd $\u0091\u0080\u0002\u009e}|\u001cY\u0018\u00b8/\u0097 \u00d0\u00c6\u0016+\u00b7\u0086\u0085\u001a\u008b\u0088&E\u00bb\u0018\u00cb\u00c8@\u001d'\u009bJ\u009b\u00f0\u00b5\u00ae\u000f\u00df\u009b\u009d1M\u0018\u0018\u00be\u00d4\u00a2\u008b\u009e\u00dd\u0093\u00a2\u00f6\u001a\u00cduh\u00f2\u00ee\u0014\u0081\u00d5p%\u00db\u0092\u0014\u00c1\u0010\u0089\b\u00e4\u007f:\u00f0\u00bc|Q\u008a\u0097bp\u0088d\u00f0 pS\u0004\u0015\u0013\u00d9YE\u0012d\u00b2S\u00f1\u00ca\u00a3\u0004fN\u00cf\u00af\u00af\u00e5\u0092\u00d3\u000e\u00dcE\u0018NY\u00f5\u009a _\u0099\u00edW\u00f7Q\u00dc\u0005\u009b\u0085\u00f5\u00bb\u000e\u00b0\u00ab\u009b6\t\u0089\u00e8st\u00a0m\u00c6}\u00dby\u00f8\u00d6\u008e) >\u00c1\u00bf\u00e6\u00e95\u00d6\u001c7\u00bff%`\u00b3\u00a7\u00a9\u00c3\u000e\u00dd\u00a9\u00bf8\u009a>:\r\u00c2C%O\u00c7K";
                        var17_9 = "\u00c2\u00d0\u00b8q\u0089\u00b6\u00e1\u00ee\u0093\u00dagC\u0013YM'(I\u00ce\"\u00cb\u00012\u00ac\u00cfR\u00e6\u00d6Q\u0094\u0010x\u0092\u00a8\u00b6A\u00a3/w\u00ab\u00f5\u00da\u00c9\u00ec+\u001c\u0018v\u0092/\u00be8\u00c4\u0091\u00ae`\u0005\u00b0\u0080G.i\u00c4\u0018\u00a4\u001b\u00a5\u009ba=\u00e2\u00b6F\r\u00e1\u009a-\u00b8&:\u0096H\u0085x09\u00d4\u00c2C\u008b/.no\u00a1D\u00e8x\u00e3\u00b4\u00b7k\f4Z[\u00fd\u001f\u0084\fH\u00e3\u00a5\u0015\u0007\u00be\u00ecg_\u00dc\f9\u00ee.\u00ee\u001b~\u00c6\u00a5\u00b0\u00f0x+\u009d\u00b9!\u00c1'\u00e5my\b)?:\u00924:\u00ac\u00f0\u00e6\u00cf\u00dc\t\u00a0\u0095\u00ee\u00dc\u00d8Fh\u00ff\u00af\u00e7\u0005\u00ffu\u00d6A\u00fb\u0017c/\u0015\u009b\u00be\u001c9\u0011T/\u00160B\u00e6\u00ff\u0005\u0003\u0084\u00bbY~\u00b9\u00da\u00ca\u00c8\u00eb5T\u00cdQ+\u00f50\u0094\u00a4vU'\u00c7z`<\u00f5\u0019\u00c0s\u00a0\u00a4!\u00cc[\u0007\u00d5n\u0014\u00b5\u00c4z\u0005\u009f2@z\u0018)\u00f1<\u0014I\u00ae^\u0096;cu\u00a4\u00e6\u00e1\u00bc\u00ee\u0006\u0083\u00af\u00a1\u0081#w\u009d r\u0011\u00b803\r\u00de\u008d\u00a0\u00c6O\u00bdKu\u0018\t\u00ac\u00f7\u00ca\u00dc\u0085\u00895g\u0087\n\u00b1\u00da\u0017\u0083\u001c\u0002 Yd\u00ca-|\u008a$\u009e\u0013Q\\\u0015\u0087P\u00a9\b\u00e1#\u00e4:\u00a09\u00ad|\u00d2:tB\u00fc\u00fc.\u00b9\u0010\u0094\u0082\u008ew\u008a\u0083\u00bet\u0010Xl1\u000bO\b\u00a9 \u0013\u00c1`\u0080Z\u00ff\u0081[\u0016\u00b2\u00a0.\u00c1\u00ebS\u0095\u00b2ns\u00d5$\u0094\u00c3;WatermarkWidget\u0084x\u00dc*}\u00d3\u00a9(\u00eev3\u00a7\u00c3\u008d\u00a0\u0095\u0088\u0018A\u0012\u00c1c\u009fCk\u00a3\u008d\u0082\u00f6\u00c1\u0093Z\u00a5\u001d\t\u00a4m\tL\u001e\u00b0\u00a2H\u009a\u00f4\u0004;\u00fb ,-\u00a4\u00d7\u00dbe\u00ea\u0090\u0092\u00a7\u00a8\u00f8S\u0094-/\u00a7n\u0012\u00b7\n\u0015\u00e7\u00c8.\u001f\u0090$\u00cf\u001e\u00f2\u00eb \u0086L\u00e2)A\u00b2\u00d9\u00aa\u008f\u00a9*\u0001$\u001d\"x\u00af\u00a8\u00e5q\u00d9\u008e\u0082\u00b7\u00deo3\u0089\u0081\u0086\u008fZ\u0010'\u00cd $\u0091\u0080\u0002\u009e}|\u001cY\u0018\u00b8/\u0097 \u00d0\u00c6\u0016+\u00b7\u0086\u0085\u001a\u008b\u0088&E\u00bb\u0018\u00cb\u00c8@\u001d'\u009bJ\u009b\u00f0\u00b5\u00ae\u000f\u00df\u009b\u009d1M\u0018\u0018\u00be\u00d4\u00a2\u008b\u009e\u00dd\u0093\u00a2\u00f6\u001a\u00cduh\u00f2\u00ee\u0014\u0081\u00d5p%\u00db\u0092\u0014\u00c1\u0010\u0089\b\u00e4\u007f:\u00f0\u00bc|Q\u008a\u0097bp\u0088d\u00f0 pS\u0004\u0015\u0013\u00d9YE\u0012d\u00b2S\u00f1\u00ca\u00a3\u0004fN\u00cf\u00af\u00af\u00e5\u0092\u00d3\u000e\u00dcE\u0018NY\u00f5\u009a _\u0099\u00edW\u00f7Q\u00dc\u0005\u009b\u0085\u00f5\u00bb\u000e\u00b0\u00ab\u009b6\t\u0089\u00e8st\u00a0m\u00c6}\u00dby\u00f8\u00d6\u008e) >\u00c1\u00bf\u00e6\u00e95\u00d6\u001c7\u00bff%`\u00b3\u00a7\u00a9\u00c3\u000e\u00dd\u00a9\u00bf8\u009a>:\r\u00c2C%O\u00c7K".length();
                        var14_10 = 16;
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
                            var18_6[var16_7++] = Blocker.c(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u001c;<\u001dO\u00cbl\u00ad\u00ef\u00a3\u007fX-\u00e0I\u008bOY}\u00c4\u00f5D\u00f1y(\u00b0\u00b6\u00b8O\u0014\u00c5%\u0087Z8/\u00e7|\u00ccb\u00cax\u00b7\u00b3\u00d8%jN\u00a5\u00f3\u00c7\u0098D\u00e0\u0010\u00a2\u00ae\u00b80E|\u00e2\u00f7\u001b_";
                            var17_9 = "\u001c;<\u001dO\u00cbl\u00ad\u00ef\u00a3\u007fX-\u00e0I\u008bOY}\u00c4\u00f5D\u00f1y(\u00b0\u00b6\u00b8O\u0014\u00c5%\u0087Z8/\u00e7|\u00ccb\u00cax\u00b7\u00b3\u00d8%jN\u00a5\u00f3\u00c7\u0098D\u00e0\u0010\u00a2\u00ae\u00b80E|\u00e2\u00f7\u001b_".length();
                            var14_10 = 24;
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
                            var18_6[var16_7++] = Blocker.c(var19_12).intern();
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
                Blocker.k = var18_6;
                Blocker.q = new String[20];
                Blocker.A = new HashMap<K, V>(13);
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
                var6_15 = new long[8];
                var3_16 = 0;
                var4_17 = "$MessageAppend[\u0090\u0007\u00ee\u001f\u00d5*\u00b0[\u00ae\u007f\u00deT\u008e\u00a0}it&/%\u00c4\u000e\u0094\u00b1\u00e4~\u00d9\u0094\u0086B\u00e5\u0090\u00a6U\u00e6\u00001\u00b7-\u00052\u001a\u00ee\u0095";
                var5_18 = "$MessageAppend[\u0090\u0007\u00ee\u001f\u00d5*\u00b0[\u00ae\u007f\u00deT\u008e\u00a0}it&/%\u00c4\u000e\u0094\u00b1\u00e4~\u00d9\u0094\u0086B\u00e5\u0090\u00a6U\u00e6\u00001\u00b7-\u00052\u001a\u00ee\u0095".length();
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
                    var4_17 = "\u00a2\u00d3\u00fd\\+\u00db\u00f01\u0004gC\u00a5\u00d66\u00b4Z";
                    var5_18 = "\u00a2\u00d3\u00fd\\+\u00db\u00f01\u0004gC\u00a5\u00d66\u00b4Z".length();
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
        Blocker.y = var6_15;
        Blocker.z = new Integer[8];
        var28_23 = new KProperty[3];
        5263911789044647098L ^ var20;
        2432934239517187043L ^ var20;
        var28_23[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blocker.class, "triggerProgress", "getTriggerProgress()F", 0));
        4374111980697990212L ^ var20;
        8651543598069709778L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blocker.class, "surround", "getSurround()Z", 0));
        8208188736062729494L ^ var20;
        1151098085666396169L ^ var20;
        var28_23[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blocker.class, "head", "getHead()Z", 0));
        Blocker.W = var28_23;
        Blocker.K = new Blocker(var22Fixall);
        2786554357482912006L ^ var20;
        272803478462160168L ^ var20;
        Blocker.P = SettingFactory.g(Blocker.K, "trigger-progress", 0.8f, RangesKt.rangeTo(0.0f, 0.9f), null, null, 24, var24_2, null);
        5559005523045488396L ^ var20;
        5234475729113316927L ^ var20;
        Blocker.m = SettingFactory.R(Blocker.K, "surround", true, null, null, 12, var26_3, null);
        2348629822898727911L ^ var20;
        164436742507652705L ^ var20;
        Blocker.B = SettingFactory.R(Blocker.K, "head", true, null, null, 12, var26_3, null);
        Blocker.e = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x42FC;
        if (q[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])s.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Blocker", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = k[n11].getBytes("ISO-8859-1");
            Blocker.q[n11] = Blocker.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Blocker.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Blocker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7DC3;
        if (z[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = y[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])A.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    A.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Blocker", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Blocker.z[n11] = n12;
        }
        return z[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Blocker.e(n10, l10);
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
            throw new RuntimeException("su/catlean/Blocker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Blocker.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Blocker.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

