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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.BlockState;
import net.minecraft.block.IceBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.EntityPushEvent;
import su.catlean.api.event.events.player.PushOutOfBlocksEvent;
import su.catlean.api.event.events.world.WaterPushEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class NoPush
extends ModuleBase {
    @NotNull
    public static final NoPush y;
    static final KProperty[] I;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting s;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting B;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private NoPush(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76601EE74471L;
        long cfr_ignored_0 = 0x37A50558BD0C868FL ^ l10;
        super(l11, "no-push", CategoryRegistry.E(), null, 4, null);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x546C829D11A0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, I[0], (short)n11, n12);
    }

    private final void G(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x20373851E971L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        r.P(this, n10, I[0], (short)n11, bl2, (short)n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x34EC30E20E93L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)s.k((short)n10, this, I[1], (short)n11, n12);
    }

    private final void D(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x57024A323CB9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, I[1], (short)n11, bl2, (short)n12);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2DE76F249189L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, I[WatermarkWidget], (short)n11, n12);
    }

    private final void c(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x6124EEB33A55L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, I[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    private final boolean P(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x69B3EAF80DFDL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n12, this, I[3], (short)n13, n14);
    }

    private final void b(char c10, char c11, boolean bl2, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x315C9314A2F5L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        B.P(this, n11, I[3], (short)n12, bl2, (short)n13);
    }

    @Flow
    private final void y(ReceivePacket receivePacket) {
        block20: {
            Entity entity;
            long l10;
            block23: {
                byte by2;
                int n10;
                int n11;
                int n12;
                long l11;
                block22: {
                    boolean bl2;
                    block21: {
                        block19: {
                            long l13 = l11 = b ^ 0x3C3C13A583D8L;
                            l13 = l13 ^ 0x677FD46B7CF8L;
                            int n13 = (int)(l13 >>> 32);
                            int n14 = (int)(l13 << 32 >>> 56);
                            int n15 = (int)(l13 << 40 >>> 40);
                            long l14 = l12 ^ 0x69E8107E1953L;
                            n12 = (int)(l14 >>> 48);
                            n11 = (int)(l14 << 16 >>> 32);
                            n10 = (int)(l14 << 48 >>> 48);
                            l10 = l12 ^ 0x9F3C2FB5CE6L;
                            bl2 = false;
                            try {
                                try {
                                    by2 = receivePacket.getPacket() instanceof EntityStatusS2CPacket;
                                    if (bl2) break block19;
                                    if (by2 == 0) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                by2 = this.P(n13, (byte)n14, n15);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (bl2) break block21;
                                if (by2 == 0) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            by2 = ((EntityStatusS2CPacket)receivePacket.getPacket()).getStatus();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (bl2) break block22;
                                long cfr_ignored_0 = 0x4174697D57CB4519L ^ l11;
                                if (by2 != 31) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            entity = ((EntityStatusS2CPacket)receivePacket.getPacket()).getEntity((World)Mc.i((char)n12, n11, (short)n10));
                            if (bl2) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        by2 = entity instanceof FishingBobberEntity;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (by2 == 0) break block20;
                    Entity entity = ((EntityStatusS2CPacket)receivePacket.getPacket()).getEntity((World)Mc.i((char)n12, n11, (short)n10));
                    entity = entity;
                    long cfr_ignoredFixall = 0x71AB3FD14033328AL ^ l11;
                    Intrinsics.checkNotNull(entity2, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.projectile.FishingHook");
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            FishingBobberEntity fishingBobberEntity = (FishingBobberEntity)entity;
            try {
                if (Intrinsics.areEqual(fishingBobberEntity.getHookedEntity(), Mc.f(l10))) {
                    receivePacket.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void X(WaterPushEvent waterPushEvent) {
        WaterPushEvent waterPushEvent2;
        block21: {
            Vec3d vec3d;
            long l10;
            block22: {
                MinecraftClient minecraftClient;
                boolean bl2;
                long l11;
                block20: {
                    long l12 = l10 = b ^ 0x6CF8E6FCB11CL;
                    l11 = l12 ^ 0x482B5FD45DACL;
                    long l13 = l12 ^ 0x7BA5BD5F1EF1L;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 48);
                    int n12 = (int)(l13 << 32 >>> 32);
                    long l14 = l12 ^ 0x73EFA4EED248L;
                    bl2 = false;
                    try {
                        try {
                            try {
                                if (!this.A(l14)) return;
                                minecraftClient = Mc.H((short)n10, (short)n11, n12);
                                if (bl2) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (minecraftClient.world == null) return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        minecraftClient = Mc.H((short)n10, (short)n11, n12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (minecraftClient.player == null) {
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                BlockPos.Mutable mutable = new BlockPos.Mutable();
                Vec3d vec3d2 = Vec3d.ZERO;
                long cfr_ignored_0 = 0x9471E47A92244EEL ^ l10;
                Intrinsics.checkNotNullExpressionValue(vec3d2, "ZERO");
                vec3d = vec3d2;
                try {
                    waterPushEvent2 = waterPushEvent;
                    if (bl2) break block21;
                    if (!((Boolean)waterPushEvent2.getState().get((Property)FlowableFluid.FALLING)).booleanValue()) break block22;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Iterator iterator2 = Direction.Type.HORIZONTAL.iterator();
                long cfr_ignoredFixall = 0x7483BD0E951B5C9FL ^ l10;
                Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
                Iterator iterator3 = iterator2;
                while (iterator3.hasNext()) {
                    block23: {
                        Object e10 = iterator3.next();
                        long cfr_ignored_2 = 0x36E65D43E5F0DD4DL ^ l10;
                        Intrinsics.checkNotNullExpressionValue(e10, "next(...)");
                        Direction direction = (Direction)e10;
                        try {
                            try {
                                try {
                                    try {
                                        mutable.set((Vec3i)waterPushEvent.getPos(), direction);
                                        if (bl2) return;
                                        if (bl2) break;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (this.H(waterPushEvent.getFluid(), (BlockPos)mutable, direction, l11)) break block23;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Fluid fluid = waterPushEvent.getFluid();
                                BlockPos blockPos = mutable.up();
                                long cfr_ignored_3 = 0x21D0F301AED5E9B3L ^ l10;
                                Intrinsics.checkNotNullExpressionValue(blockPos, "above(...)");
                                if (this.H(fluid, blockPos, direction, l11)) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) continue;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    Vec3d vec3d3 = vec3d.normalize().add(0.0, -6.0, 0.0);
                    long cfr_ignored_4 = 0x510CA6DCAE7B7E42L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(vec3d3, "add(...)");
                    vec3d = vec3d3;
                    break;
                }
            }
            Vec3d vec3d4 = vec3d.normalize();
            long cfr_ignored_5 = 0x61D2BEE93F8CEE18L ^ l10;
            Intrinsics.checkNotNullExpressionValue(vec3d4, "normalize(...)");
            waterPushEvent.setVec(vec3d4);
            waterPushEvent2 = waterPushEvent;
        }
        waterPushEvent2.cancel();
    }

    @Flow
    private final void A(PushOutOfBlocksEvent pushOutOfBlocksEvent) {
        long l10 = b ^ 0x1FE265BF6716L;
        long l11 = l10 ^ 0x797ECA14846BL;
        try {
            if (this.Y(l11)) {
                pushOutOfBlocksEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void G(EntityPushEvent entityPushEvent) {
        long l10 = b ^ 0x11CDEEC493F5L;
        long l11 = l10 ^ 0x17D1F3106FBBL;
        try {
            if (this.u(l11)) {
                entityPushEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final boolean H(Fluid fluid, BlockPos blockPos, Direction direction, long l10) {
        boolean bl2;
        block8: {
            char c10;
            BlockState blockState;
            int n10;
            int n11;
            block11: {
                int n12;
                block12: {
                    BlockState blockState2;
                    block13: {
                        CallSite callSite;
                        block10: {
                            block9: {
                                long l11 = (l10 = b ^ l10) ^ 0x3510912BAB0FL;
                                n12 = (int)(l11 >>> 48);
                                n11 = (int)(l11 << 16 >>> 32);
                                n10 = (int)(l11 << 48 >>> 48);
                                blockState2 = Mc.i((char)n12, n11, (short)n10).getBlockState(blockPos);
                                callSite = ReflectionInterop.a("A", (long)-1414961514546859712L, (long)l10);
                                boolean bl3 = false;
                                try {
                                    bl2 = Mc.i((char)n12, n11, (short)n10).getFluidState(blockPos).getFluid().matchesType(fluid);
                                    if (callSite == false) break block8;
                                    if (!bl2) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = false;
                                break block8;
                            }
                            try {
                                if (l10 < 0L || direction != Direction.UP) break block10;
                                bl2 = true;
                                break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                blockState = blockState2;
                                c10 = callSite;
                                if (l10 < 0L) break block11;
                                if (c10 == false) break block12;
                                if (!(blockState.getBlock() instanceof IceBlock)) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = false;
                            break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    blockState = blockState2;
                }
                c10 = (char)n12;
            }
            bl2 = blockState.isSideSolidFullSquare((BlockView)Mc.i(c10, n11, (short)n10), blockPos, direction);
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        NoPush.b = KeyCombiner.a(-2781036399524093562L, 6196766194745331312L, MethodHandles.lookup().lookupClass()).a(40510724126764L);
                        EnumHolder135 = var20 = NoPush.b ^ 65051711275311L;
                        var22Fixall = EnumHolder135 ^ 30329965174306L;
                        var24_2 = EnumHolder135 ^ 53728387005627L;
                        NoPush.f = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[20];
                        var16_6 = 0;
                        var15_7 = "\u00ab\u0092\u00b8\u00c54\u000f}p\u00dboE\u00ca:\u00fb\u00e3*\u00e4\u00c7,\u00ea4\u0015\u0092\u00e1 \u00d9\u00fd\u000e\u007fj\u00b0\u00be\u001f\u00e1\u0004\u001eBD\u00c16u\u00c8t\u00a9\u00ffoV\u00da\u00b8xK\u00ff7\u00b3\u0094\u0003\u00c4(\u009eA0\u00f8\u008c\u00effT\u0011\u00ce\u00f0\u00f7]?tR\u00ba&\u00c0\u008c\u00939[\u00fd\u00e5;mh\u00862\u00d2\u00f2\u0002.\u0099\\h:g\u00cb\u0018\u00fd\u00a4\u001a\u00e7?b\u000b\u00fa#p\u001f\u0016\u00d0@#-w-\u00c1\u00f8`\u0000\u00bep B\u001d\u00cb1G\u00c8\u00ea\u00d6o\u00bcO\u00c3I\u00c6\u00f5\u00f0z\u00cbX@=i\u0085\n\u0099&\u0084\b\u0018\u00b5\u00f5I 9\u00c4\u001f\u00f6M\u00bd\u009d_3\u00d0\u0083\u00a0\u0095\u001c\u00d6\u00b1\u001c\u0001\u00c4#\"\u00fb\u00fcZ\u0092\u00a1\u00ddL\u0088\u00a4\u00e8\u0085\u0010\u000f\u0089H\u008d3\u00f9L\u00b7>\u00a1H\u00fb @\u001f\u00ff\u0010\u00f8q\u0019\u00aa\u00cf\u009fq$?\u00e7\u0011?\u00bd\u0096\u00a7\u00c8\u0010\r\u008d\u0093\u00a9\u000b\u008dX\u00e7&\u008e{\u00eb:\u0081\u00f8W\u0010\u009d\n)\u0006\u0091ds\u00ffk\u00d2T9\u00cc5^\u00fc g\u00a5VX\u00a8\u00d1\u00e3C?\u00b5\u001b\u00da0\u0097\u00f3CbX=\u0085F\u0097uaC\u00d1\u000e\u0011\u0080\u0016=\u00c5\u0080\u009d^\u0006\u0086\u001f\u009b\u00f6\u00ab\u00ef\u00a4Q\u001e\u00a1\u00ed3\u00af>\u00fa\u001d\u00b8h\u0088\u00d4\\\u00fd_\u0080\u0099^jAJ?\u009d\u0001\u0013\u00a7\u00c7\u00e5\u00a9\u00b2s\u00d5\bD\u000b\u00a2\u00d7\u00da\u00bd\u00b1T\u00e2os\u0004\u00a8\u00e6\u00ef\u00a1\u00ea\u00c7)\u00f7\u0099\u00c7\u0085\u00d9\u0093\u00f81\u00f8\u00d8\u00a9G#\u00d3\u00b7\u001c9q\u0005Z\u0086\u00f8\u00d9\u00c9S\u00eb@\u008e\u00d2\u00b1l\u0004v\u00a91\u00f5\u00d9N\u00cf\u00a2\u001c\u00b9\u0089\u001d\u0018\u0082hg<\u0086\u00a6)\u00e2\u0010a\\\u00c9\u00c9\u00a1\u00a0'f\u00a1\u00cb` \u00ff5[\u00ccW\u0000\"n\u0096\u00c6\u0081<\u00a2\u00b0\u0098\u00af%a}K\u00cc'\u00b6\u00c1\u00e2=\u00a1\u001d\u0092\u00a1p\u0086\u0010\u00cb\u00ff\u008d\u00c3]\u00d0\u00f0\u0093]\u00e1\u008e\u00ce\u0089V\u00c7\u00e0\u0010G\u00deP\u00c7\u00fe\u0012\rU\u00be\u00e8]&v\u00ce\u0015\u00b2 \u00aam\u001c|X\u00cd\u00ab\u00c6Z\u008e]\u00e8\u00b5 sz\u001c\u0018;\u00ccR\u00bei\u00edL\u0015?T\u00c7i\u00f0\u00d6\u0018^\u00e0\u00e4W\u00d2\u00f6\u00a5)@\\\u00fd\u00cf\n\u00f6\u00bb/\u00d7\u00c7\u00ad\u00b4\u00a4Y%\u0081\u0018\u00eaf\u00e6\u00fb\u00c2B\u00d5\u0015\u00bf\u00e1\u009e\u0019\u00db\u001d\u00b8%\u009c\u00c3\u00aa\u0086t\u0087\u009a\b";
                        var17_8 = "\u00ab\u0092\u00b8\u00c54\u000f}p\u00dboE\u00ca:\u00fb\u00e3*\u00e4\u00c7,\u00ea4\u0015\u0092\u00e1 \u00d9\u00fd\u000e\u007fj\u00b0\u00be\u001f\u00e1\u0004\u001eBD\u00c16u\u00c8t\u00a9\u00ffoV\u00da\u00b8xK\u00ff7\u00b3\u0094\u0003\u00c4(\u009eA0\u00f8\u008c\u00effT\u0011\u00ce\u00f0\u00f7]?tR\u00ba&\u00c0\u008c\u00939[\u00fd\u00e5;mh\u00862\u00d2\u00f2\u0002.\u0099\\h:g\u00cb\u0018\u00fd\u00a4\u001a\u00e7?b\u000b\u00fa#p\u001f\u0016\u00d0@#-w-\u00c1\u00f8`\u0000\u00bep B\u001d\u00cb1G\u00c8\u00ea\u00d6o\u00bcO\u00c3I\u00c6\u00f5\u00f0z\u00cbX@=i\u0085\n\u0099&\u0084\b\u0018\u00b5\u00f5I 9\u00c4\u001f\u00f6M\u00bd\u009d_3\u00d0\u0083\u00a0\u0095\u001c\u00d6\u00b1\u001c\u0001\u00c4#\"\u00fb\u00fcZ\u0092\u00a1\u00ddL\u0088\u00a4\u00e8\u0085\u0010\u000f\u0089H\u008d3\u00f9L\u00b7>\u00a1H\u00fb @\u001f\u00ff\u0010\u00f8q\u0019\u00aa\u00cf\u009fq$?\u00e7\u0011?\u00bd\u0096\u00a7\u00c8\u0010\r\u008d\u0093\u00a9\u000b\u008dX\u00e7&\u008e{\u00eb:\u0081\u00f8W\u0010\u009d\n)\u0006\u0091ds\u00ffk\u00d2T9\u00cc5^\u00fc g\u00a5VX\u00a8\u00d1\u00e3C?\u00b5\u001b\u00da0\u0097\u00f3CbX=\u0085F\u0097uaC\u00d1\u000e\u0011\u0080\u0016=\u00c5\u0080\u009d^\u0006\u0086\u001f\u009b\u00f6\u00ab\u00ef\u00a4Q\u001e\u00a1\u00ed3\u00af>\u00fa\u001d\u00b8h\u0088\u00d4\\\u00fd_\u0080\u0099^jAJ?\u009d\u0001\u0013\u00a7\u00c7\u00e5\u00a9\u00b2s\u00d5\bD\u000b\u00a2\u00d7\u00da\u00bd\u00b1T\u00e2os\u0004\u00a8\u00e6\u00ef\u00a1\u00ea\u00c7)\u00f7\u0099\u00c7\u0085\u00d9\u0093\u00f81\u00f8\u00d8\u00a9G#\u00d3\u00b7\u001c9q\u0005Z\u0086\u00f8\u00d9\u00c9S\u00eb@\u008e\u00d2\u00b1l\u0004v\u00a91\u00f5\u00d9N\u00cf\u00a2\u001c\u00b9\u0089\u001d\u0018\u0082hg<\u0086\u00a6)\u00e2\u0010a\\\u00c9\u00c9\u00a1\u00a0'f\u00a1\u00cb` \u00ff5[\u00ccW\u0000\"n\u0096\u00c6\u0081<\u00a2\u00b0\u0098\u00af%a}K\u00cc'\u00b6\u00c1\u00e2=\u00a1\u001d\u0092\u00a1p\u0086\u0010\u00cb\u00ff\u008d\u00c3]\u00d0\u00f0\u0093]\u00e1\u008e\u00ce\u0089V\u00c7\u00e0\u0010G\u00deP\u00c7\u00fe\u0012\rU\u00be\u00e8]&v\u00ce\u0015\u00b2 \u00aam\u001c|X\u00cd\u00ab\u00c6Z\u008e]\u00e8\u00b5 sz\u001c\u0018;\u00ccR\u00bei\u00edL\u0015?T\u00c7i\u00f0\u00d6\u0018^\u00e0\u00e4W\u00d2\u00f6\u00a5)@\\\u00fd\u00cf\n\u00f6\u00bb/\u00d7\u00c7\u00ad\u00b4\u00a4Y%\u0081\u0018\u00eaf\u00e6\u00fb\u00c2B\u00d5\u0015\u00bf\u00e1\u009e\u0019\u00db\u001d\u00b8%\u009c\u00c3\u00aa\u0086t\u0087\u009a\b".length();
                        var14_9 = 24;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = NoPush.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "j\u0097L\u00826\u00f5\u00a8\u00ed\u0095:\u00dbg\u009b\u00a4\b\u0085A/\u00d2\u0012\u00a9\u00a1\u00cf\u00e0\u008a\u00d1\u00e6\u000b\u009e\u00d84H\u0018\u0090F\u001aw\u0002\u00f9\u00a3\u00895\u00c7\u0015\u00b2\u0018\u00ad\u00f0c5\u009d\u008cP\u00e8\u00ed\u00d2\u008c";
                            var17_8 = "j\u0097L\u00826\u00f5\u00a8\u00ed\u0095:\u00dbg\u009b\u00a4\b\u0085A/\u00d2\u0012\u00a9\u00a1\u00cf\u00e0\u008a\u00d1\u00e6\u000b\u009e\u00d84H\u0018\u0090F\u001aw\u0002\u00f9\u00a3\u00895\u00c7\u0015\u00b2\u0018\u00ad\u00f0c5\u009d\u008cP\u00e8\u00ed\u00d2\u008c".length();
                            var14_9 = 32;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = NoPush.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                NoPush.c = var18_5;
                NoPush.d = new String[20];
                NoPush.k = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[3];
                var3_15 = 0;
                var4_16 = "|\u00e9\u00e0hs\r[\u00e5Z\u008c\u008e\u00ab\u00e4\b\u0012\u0003\u00b4\u00c4l\u00b1\u00f8\u00d2?$";
                var5_17 = "|\u00e9\u00e0hs\r[\u00e5Z\u008c\u008e\u00ab\u00e4\b\u0012\u0003\u00b4\u00c4l\u00b1\u00f8\u00d2?$".length();
                var2_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var2_18 < var5_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
            v11 = var3_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        NoPush.g = var6_14;
        NoPush.i = new Integer[3];
        var26_22 = new KProperty[4];
        3411028472649105316L ^ var20;
        4512455647387504494L ^ var20;
        var26_22[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoPush.class, "blocks", "getBlocks()Z", 0));
        739954641008033402L ^ var20;
        7936035636923086538L ^ var20;
        var26_22[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoPush.class, "entities", "getEntities()Z", 0));
        7616606377585194687L ^ var20;
        7077619017761061096L ^ var20;
        var26_22[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoPush.class, "water", "getWater()Z", 0));
        8120443037676150030L ^ var20;
        2507131074338407035L ^ var20;
        var26_22[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoPush.class, "fishingHook", "getFishingHook()Z", 0));
        NoPush.I = var26_22;
        NoPush.y = new NoPush(var22Fixall);
        798722622573705246L ^ var20;
        5820565227218684710L ^ var20;
        NoPush.r = SettingFactory.R(NoPush.y, "blocks", true, null, null, 12, var24_2, null);
        1904018675874868478L ^ var20;
        8178789673083856378L ^ var20;
        NoPush.s = SettingFactory.R(NoPush.y, "entities", true, null, null, 12, var24_2, null);
        3553507832746109029L ^ var20;
        8178789673083856378L ^ var20;
        NoPush.e = SettingFactory.R(NoPush.y, "liquids", true, null, null, 12, var24_2, null);
        8463631858506974191L ^ var20;
        8178789673083856378L ^ var20;
        NoPush.B = SettingFactory.R(NoPush.y, "fishing-hook", true, null, null, 12, var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3D19;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/NoPush", exception);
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
            NoPush.d[n11] = NoPush.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoPush.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoPush" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4395;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/NoPush", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoPush.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NoPush.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NoPush" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoPush.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoPush.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

