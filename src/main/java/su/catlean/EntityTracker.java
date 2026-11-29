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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.TrackedPosition;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.KeyCombiner;
import su.catlean.AntiKnockBack;
import su.catlean.Aura;
import su.catlean.PacketUtil03;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityTracker {
    @NotNull
    public static final EntityTracker V;
    @NotNull
    private static final ConcurrentLinkedQueue D;
    @NotNull
    private static final ConcurrentLinkedQueue e;
    @Nullable
    private static PlayerEntity O;
    @Nullable
    private static Vec3d K;
    @Nullable
    private static Vec3d S;
    private static long c;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    private EntityTracker() {
    }

    @Nullable
    public final PlayerEntity b() {
        return O;
    }

    public final void j(@Nullable PlayerEntity playerEntity) {
        O = playerEntity;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void M(long a, @NotNull Render3DEvent event) {
        block20: {
            block22: {
                block21: {
                    block18: {
                        block19: {
                            block15: {
                                block17: {
                                    block16: {
                                        EnumHolder135 = a = EntityTracker.a ^ a;
                                        var4_3 = EnumHolder135 ^ 66670457738959L;
                                        var6_4 = EnumHolder135 ^ 108019441124133L;
                                        var8_5 = EnumHolder135 ^ 71437974942173L;
                                        Proxy = ReflectionInterop.a("A", (long)4337800990977192126L, (long)a);
                                        Intrinsics.checkNotNullParameter(event, (String)EntityTracker.a("z", (int)31357, (long)(2816887602802557817L ^ a)));
                                        var10_6 = Proxy;
                                        try {
                                            try {
                                                if (EntityTracker.O == null) break block15;
                                                ShaderManager = EntityTracker.K;
                                                Internal36 = var10_6;
                                                if (a >= 0L) {
                                                    if (Internal36 == null) break block16;
                                                }
                                                ** GOTO lbl34
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            if (ShaderManager == null) break block15;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        ShaderManager = EntityTracker.S;
                                    }
                                    try {
                                        try {
                                            if (a <= 0L) break block17;
                                            Internal36 = var10_6;
lbl34:
                                            // WatermarkWidget sources

                                            if (Internal36 == null) break block17;
                                            if (ShaderManager == null) break block15;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = EntityTracker.O;
                                        Intrinsics.checkNotNull(ReflectionUtil157);
                                        ShaderManager = AntiKnockBack.Y.W(var8_5, (Entity)ReflectionUtil157);
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    ItemUtil10 = EntityTracker.K;
                                    Intrinsics.checkNotNull(ItemUtil10);
                                    cfr_temp_0 = ShaderManager.squaredDistanceTo(ItemUtil10) - 1.0;
                                    v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var10_6 == null) break block18;
                                    if (v10 >= 0) break block19;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            return;
                        }
                        v10 = (double)false;
                    }
                    var11_7 = v10;
                    var11_7 = (int)((double)System.currentTimeMillis() / WatermarkWidget.0 % (double)EntityTracker.b("z", (int)21741, (long)(7560400902686464225L ^ a)));
                    try {
                        try {
                            v12 = var11_7;
                            if (a <= 0L) break block20;
                            v13 /* !! */  = EntityTracker.b("z", (int)2195, (long)(6191441945156748446L ^ a));
                            if (var10_6 == null) break block21;
                            if (v12 < v13 /* !! */ ) break block22;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                        v15 = EntityTracker.b("z", (int)20526, (long)(7546567522709199905L ^ a));
                        v13 /* !! */  = (CallSite)var11_7;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                v12 = v15 - v13 /* !! */ ;
                break block20;
            }
            v12 = var11_7;
        }
        var11_7 = v12;
        v17 = EntityTracker.S;
        Intrinsics.checkNotNull(v17);
        v18 = EntityTracker.K;
        Intrinsics.checkNotNull(v18);
        var12_8 = ProjectionUtil.A.J(v17, v18, RangesKt.coerceIn((float)(Mc.Z() - EntityTracker.c) / 100.0f, 0.0f, 1.0f), var6_4);
        var13_9 = false;
        v19 = event.getStack();
        v20 = EntityTracker.O;
        Intrinsics.checkNotNull(v20);
        ProjectionUtil.A.m(v19, var12_8, v20, (float)var11_7 / 360.0f, true, var4_3);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void a(@NotNull ReceivePacket e, long a) {
        block132: {
            block133: {
                block131: {
                    block130: {
                        block129: {
                            block127: {
                                block126: {
                                    block128: {
                                        block121: {
                                            block134: {
                                                block122: {
                                                    block124: {
                                                        block123: {
                                                            block125: {
                                                                block120: {
                                                                    block119: {
                                                                        block118: {
                                                                            block117: {
                                                                                block115: {
                                                                                    block116: {
                                                                                        block107: {
                                                                                            block114: {
                                                                                                block113: {
                                                                                                    block112: {
                                                                                                        block111: {
                                                                                                            block110: {
                                                                                                                block109: {
                                                                                                                    block108: {
                                                                                                                        block106: {
                                                                                                                            block103: {
                                                                                                                                block104: {
                                                                                                                                    block105: {
                                                                                                                                        EnumHolder135 = a = EntityTracker.a ^ a;
                                                                                                                                        Proxy = EnumHolder135 ^ 120475161832715L;
                                                                                                                                        var4_3 = (int)(Proxy >>> 48);
                                                                                                                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                                                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                                                        var7_6 = EnumHolder135 ^ 14884708083902L;
                                                                                                                                        var9_7 = EnumHolder135 ^ 117941854932336L;
                                                                                                                                        var11_8 = EnumHolder135 ^ 57206493112236L;
                                                                                                                                        var13_9 = ReflectionInterop.a("A", (long)-1566263129822353713L, (long)a);
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            ShaderManager = e;
                                                                                                                                                            if (var13_9 == null) break block103;
                                                                                                                                                            Intrinsics.checkNotNullParameter(ShaderManager, "e");
                                                                                                                                                            if (!EntityTracker.D.isEmpty()) break block104;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException Internal36) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        if (!EntityTracker.e.isEmpty()) break block104;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    EnumHolder136 = EntityTracker.O;
                                                                                                                                                    if (a < 0L || var13_9 == null) break block105;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                if (EnumHolder136 != null) {
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl57
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            RenderUtil08 = EntityTracker.O;
                                                                                                                                            EnumHolder136 = RenderUtil08;
                                                                                                                                            Intrinsics.checkNotNull(RenderUtil08);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (EnumHolder136.isAlive()) break block104;
lbl57:
                                                                                                                                        // WatermarkWidget sources

                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                ShaderManager = e;
                                                                                                                            }
                                                                                                                            var15_11 = var14_10 = ShaderManager.getPacket();
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v11 = var15_11 instanceof ChatMessageC2SPacket;
                                                                                                                                    v12 = var13_9;
                                                                                                                                    if (a >= 0L) {
                                                                                                                                        if (v12 == null) break block106;
                                                                                                                                        if (v11) break block107;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl89
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v13) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                v11 = var15_11 instanceof GameMessageS2CPacket;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v14) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v12 = var13_9;
lbl89:
                                                                                                                                // WatermarkWidget sources

                                                                                                                                if (a >= 0L) {
                                                                                                                                    if (v12 == null) break block108;
                                                                                                                                    if (v11) break block107;
                                                                                                                                }
                                                                                                                                ** GOTO lbl108
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v15) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            v11 = var15_11 instanceof WorldTimeUpdateS2CPacket;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v16) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v12 = var13_9;
lbl108:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (a >= 0L) {
                                                                                                                                if (v12 == null) break block109;
                                                                                                                                if (v11) break block107;
                                                                                                                            }
                                                                                                                            ** GOTO lbl127
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v17) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v11 = var15_11 instanceof CommandExecutionC2SPacket;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v18) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v12 = var13_9;
lbl127:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (a > 0L) {
                                                                                                                            if (v12 == null) break block110;
                                                                                                                            if (v11) break block107;
                                                                                                                        }
                                                                                                                        ** GOTO lbl146
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    v11 = var15_11 instanceof PlaySoundS2CPacket;
                                                                                                                }
                                                                                                                catch (NumberFormatException v20) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v12 = var13_9;
lbl146:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (a > 0L) {
                                                                                                                        if (v12 == null) break block111;
                                                                                                                        if (v11) break block107;
                                                                                                                    }
                                                                                                                    ** GOTO lbl165
                                                                                                                }
                                                                                                                catch (NumberFormatException v21) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v11 = var15_11 instanceof StopSoundS2CPacket;
                                                                                                            }
                                                                                                            catch (NumberFormatException v22) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                v12 = var13_9;
lbl165:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (a >= 0L) {
                                                                                                                    if (v12 == null) break block112;
                                                                                                                    if (v11) break block107;
                                                                                                                }
                                                                                                                ** GOTO lbl184
                                                                                                            }
                                                                                                            catch (NumberFormatException v23) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v11 = var15_11 instanceof OverlayMessageS2CPacket;
                                                                                                        }
                                                                                                        catch (NumberFormatException v24) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v12 = var13_9;
lbl184:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (a > 0L) {
                                                                                                                if (v12 == null) break block113;
                                                                                                                if (v11) break block107;
                                                                                                            }
                                                                                                            ** GOTO lbl203
                                                                                                        }
                                                                                                        catch (NumberFormatException v25) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v11 = var15_11 instanceof HealthUpdateS2CPacket;
                                                                                                    }
                                                                                                    catch (NumberFormatException v26) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        v12 = var13_9;
lbl203:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (a >= 0L) {
                                                                                                            if (v12 == null) break block114;
                                                                                                            if (v11) break block107;
                                                                                                        }
                                                                                                        ** GOTO lbl221
                                                                                                    }
                                                                                                    catch (NumberFormatException v27) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v11 = var15_11 instanceof BossBarS2CPacket;
                                                                                                }
                                                                                                catch (NumberFormatException v28) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                v12 = var13_9;
lbl221:
                                                                                                // WatermarkWidget sources

                                                                                                if (a >= 0L) {
                                                                                                    if (v12 == null) break block115;
                                                                                                    if (!v11) break block116;
                                                                                                }
                                                                                                ** GOTO lbl239
                                                                                            }
                                                                                            catch (NumberFormatException v29) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    v11 = var15_11 instanceof PlayerPositionLookS2CPacket;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (a < 0L) break block117;
                                                                                        v12 = var13_9;
lbl239:
                                                                                        // WatermarkWidget sources

                                                                                        if (v12 == null) break block117;
                                                                                        if (!v11) {
                                                                                        }
                                                                                        ** GOTO lbl256
                                                                                    }
                                                                                    catch (NumberFormatException v30) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v11 = var15_11 instanceof DisconnectS2CPacket;
                                                                                }
                                                                                catch (NumberFormatException v31) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (!v11) break block118;
lbl256:
                                                                                // WatermarkWidget sources

                                                                                this.o();
                                                                                return;
                                                                            }
                                                                            catch (NumberFormatException v32) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        var15_11 = null;
                                                                        try {
                                                                            try {
                                                                                v33 = var14_10 instanceof EntityS2CPacket;
                                                                                if (var13_9 == null) break block119;
                                                                                if (!v33) break block120;
                                                                            }
                                                                            catch (NumberFormatException v34) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v33 = Intrinsics.areEqual(((EntityS2CPacket)var14_10).getEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5)), EntityTracker.O);
                                                                        }
                                                                        catch (NumberFormatException v35) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    if (v33) {
                                                                        var16_12 = new TrackedPosition();
                                                                        v36 = EntityTracker.K;
                                                                        Intrinsics.checkNotNull(v36);
                                                                        var16_12.setPos(v36);
                                                                        var15_11 = var16_12.withDelta((long)((EntityS2CPacket)var14_10).getDeltaX(), (long)((EntityS2CPacket)var14_10).getDeltaY(), (long)((EntityS2CPacket)var14_10).getDeltaZ());
                                                                        EntityTracker.c = Mc.Z();
                                                                    } else {
                                                                        return;
                                                                    }
                                                                }
                                                                try {
                                                                    v37 = var14_10 instanceof EntityPositionS2CPacket;
                                                                    if (var13_9 == null) break block121;
                                                                    if (!v37) break block122;
                                                                }
                                                                catch (NumberFormatException v38) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var16_12 = EntityTracker.O;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var16_12 == null) break block123;
                                                                            v39 = ((EntityPositionS2CPacket)var14_10).entityId();
                                                                            if (var13_9 == null) break block124;
                                                                        }
                                                                        catch (NumberFormatException v40) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (v39 != var16_12.getId()) break block125;
                                                                    }
                                                                    catch (NumberFormatException v41) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v39 = 1;
                                                                    break block124;
                                                                }
                                                                catch (NumberFormatException v42) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v39 = 0;
                                                            break block124;
                                                        }
                                                        v39 = 0;
                                                    }
                                                    if (v39 == 0) ** GOTO lbl336
                                                    v43 = var14_10;
                                                    if (a <= 0L) break block134;
                                                    var15_11 = v43.change().position();
                                                    try {
                                                        if (var13_9 != null) break block122;
lbl336:
                                                        // WatermarkWidget sources

                                                        return;
                                                    }
                                                    catch (NumberFormatException v44) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v43 = var14_10;
                                            }
                                            v37 = v43 instanceof EntityPositionSyncS2CPacket;
                                        }
                                        if (!v37) break block129;
                                        var16_12 = EntityTracker.O;
                                        try {
                                            try {
                                                try {
                                                    if (var16_12 == null) break block126;
                                                    v45 = ((EntityPositionSyncS2CPacket)var14_10).id();
                                                    if (var13_9 == null) break block127;
                                                }
                                                catch (NumberFormatException v46) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v45 != var16_12.getId()) break block128;
                                            }
                                            catch (NumberFormatException v47) {
                                                throw new NumberFormatException();
                                            }
                                            v45 = 1;
                                            break block127;
                                        }
                                        catch (NumberFormatException v48) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v45 = 0;
                                    break block127;
                                }
                                v45 = 0;
                            }
                            if (v45 == 0) ** GOTO lbl381
                            var15_11 = ((EntityPositionSyncS2CPacket)var14_10).values().position();
                            try {
                                if (a < 0L || var13_9 != null) break block129;
lbl381:
                                // WatermarkWidget sources

                                return;
                            }
                            catch (NumberFormatException v49) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v50 = var15_11;
                                if (a <= 0L || var13_9 == null) break block130;
                                if (v50 == null) break block131;
                            }
                            catch (NumberFormatException v51) {
                                throw new NumberFormatException();
                            }
                            EntityTracker.S = EntityTracker.K;
                            v50 = var15_11;
                        }
                        catch (NumberFormatException v52) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    EntityTracker.K = v50;
                                    if (var13_9 == null) break block132;
                                    if (EntityTracker.O == null) break block131;
                                }
                                catch (NumberFormatException v53) {
                                    throw new NumberFormatException();
                                }
                                if (a < 0L) break block132;
                                v54 = AntiKnockBack.Y.W(var11_8, (Entity)Mc.f(var7_6)).squaredDistanceTo((Vec3d)var15_11);
                                v55 = AntiKnockBack.Y.W(var11_8, (Entity)Mc.f(var7_6));
                                v56 = EntityTracker.O;
                                Intrinsics.checkNotNull(v56);
                                cfr_temp_0 = v54 - v55.squaredDistanceTo(AntiKnockBack.Y.W(var11_8, (Entity)v56));
                                v57 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                if (var13_9 == null) break block133;
                            }
                            catch (NumberFormatException v58) {
                                throw new NumberFormatException();
                            }
                            if (v57 > 0) break block131;
                        }
                        catch (NumberFormatException v59) {
                            throw new NumberFormatException();
                        }
                        this.T(true);
                        return;
                    }
                    catch (NumberFormatException v60) {
                        throw new NumberFormatException();
                    }
                }
                v57 = EntityTracker.D.add(new PacketUtil03(var9_7, (Packet)var14_10, Mc.Z()));
            }
            e.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void p(int var1Fixall, short var2_2, int var3_3) {
        block28: {
            block29: {
                block26: {
                    block27: {
                        block30: {
                            block23: {
                                block25: {
                                    block24: {
                                        block22: {
                                            EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ EntityTracker.a;
                                            var6_5 = EnumHolder135 ^ 10917531974202L;
                                            var8_6 = EnumHolder135 ^ 97509396548597L;
                                            var10_7 = ReflectionInterop.a("A", (long)439927053826345622L, (long)var4_4);
                                            try {
                                                try {
                                                    Proxy = Aura.B;
                                                    if (var10_7 == null) break block22;
                                                    if (!Proxy.Z(var6_5)) break block23;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                Proxy = Aura.B;
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                ReflectionUtil156 = Proxy.hL();
                                                EnumHolder136 = var10_7;
                                                if (var1Fixall >= 0) {
                                                    if (EnumHolder136 == null) break block24;
                                                    if (ReflectionUtil156 == null) break block23;
                                                }
                                                ** GOTO lbl46
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil156 = Aura.B.hL();
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            EnumHolder136 = var10_7;
lbl46:
                                            // WatermarkWidget sources

                                            if (EnumHolder136 == null) break block25;
                                            if (!(ReflectionUtil156 instanceof PlayerEntity)) break block23;
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        ItemUtil10 = Aura.B.hL();
                                        ReflectionUtil156 = ItemUtil10;
                                        Intrinsics.checkNotNull(ItemUtil10, (String)EntityTracker.a("z", (int)12638, (long)(349248789118481014L ^ var4_4)));
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v11 = (PlayerEntity)ReflectionUtil156;
                                break block30;
                            }
                            v11 = null;
                        }
                        var11_8 = v11;
                        try {
                            try {
                                v12 = var11_8;
                                v13 = var10_7;
                                if (var1Fixall > 0) {
                                    if (v13 == null) break block26;
                                    if (v12 != null) break block27;
                                }
                                ** GOTO lbl93
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            this.o();
                            return;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                    }
                    v12 = var11_8;
                }
                try {
                    try {
                        v13 = var10_7;
lbl93:
                        // WatermarkWidget sources

                        if (v13 == null) break block28;
                        if (Intrinsics.areEqual(v12, EntityTracker.O)) break block29;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    this.o();
                    EntityTracker.K = AntiKnockBack.Y.W(var8_6, (Entity)var11_8);
                }
                catch (NumberFormatException v17) {
                    throw new NumberFormatException();
                }
            }
            v12 = var11_8;
        }
        EntityTracker.O = v12;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void Q(long var1Fixall) {
        block24: {
            block25: {
                block22: {
                    block20: {
                        block21: {
                            block18: {
                                EnumHolder135 = var1Fixall = EntityTracker.a ^ var1Fixall;
                                Proxy = EnumHolder135 ^ 100980804070234L;
                                var3_2 = (int)(Proxy >>> 48);
                                var4_3 = (int)(Proxy << 16 >>> 48);
                                var5_4 = (int)(Proxy << 32 >>> 32);
                                var6_5 = EnumHolder135 ^ 94365184013085L;
                                var8_6 = ReflectionInterop.a("A", (long)-2777323254022367752L, (long)var1Fixall);
                                try {
                                    block19: {
                                        try {
                                            try {
                                                try {
                                                    if (var8_6 == null) break block18;
                                                    if (Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).world == null) break block19;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).player;
                                                ReflectionUtil156 = var8_6;
                                                if (var1Fixall > 0L) {
                                                    if (ReflectionUtil156 == null) break block20;
                                                }
                                                ** GOTO lbl55
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            if (Internal36 != null) break block21;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EntityTracker.D.clear();
                                    EntityTracker.O = null;
                                    EntityTracker.K = null;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            return;
                        }
                        Internal36 = EntityTracker.O;
                    }
                    try {
                        try {
                            if (var1Fixall <= 0L) break block22;
                            ReflectionUtil156 = var8_6;
lbl55:
                            // WatermarkWidget sources

                            if (ReflectionUtil156 == null) break block22;
                            if (Internal36 != null) {
                            }
                            ** GOTO lbl83
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        ItemUtil10 = EntityTracker.O;
                        Internal36 = ItemUtil10;
                        Intrinsics.checkNotNull(ItemUtil10);
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block23: {
                        try {
                            if (!Internal36.isAlive()) break block23;
                            EntityTracker.n(this, var6_5, false, 1, null);
                            if (var1Fixall <= 0L) break block24;
                            if (var8_6 != null) break block25;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    this.o();
                }
                catch (NumberFormatException v12) {
                    throw new NumberFormatException();
                }
            }
            EntityTracker.e.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, X(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<Packet, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, y(net.minecraft.network.packet.Packet ), (Lnet/minecraft/network/packet/Packet;)Ljava/lang/Boolean;)()));
        }
    }

    public final void T(boolean clear) {
        D.removeIf(arg_0 -> EntityTracker.o(arg_0 -> EntityTracker.j(clear, arg_0), arg_0));
    }

    /*
     * WARNING - void declaration
     */
    public static void n(EntityTracker a82, long l10, boolean bl2, int n10, Object object) {
        boolean bl3;
        block3: {
            boolean bl4;
            block2: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)4774812952752754383L, (long)l10);
                try {
                    void var4_4;
                    bl4 = var4_4 & 1;
                    if (callSite == null) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        a82.T(bl3);
    }

    public final void o() {
        D.removeIf(arg_0 -> EntityTracker.W(EntityTracker::o, arg_0));
        O = null;
        K = null;
    }

    private static final boolean y(Packet packet) {
        long l10 = a ^ 0x2B1841136CD4L;
        long l11 = l10 ^ 0x13342FBCCB03L;
        EntityTracker a82 = V;
        try {
            Object object = a82;
            boolean bl2 = false;
            long cfr_ignored_0 = 0x6FFDF1C4C364D6F4L ^ l10;
            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>");
            packet.apply((PacketListener)Mc.Y(l11));
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        return true;
    }

    private static final boolean X(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean j(boolean n10, PacketUtil03 p22) {
        int n11;
        block13: {
            int n12;
            block14: {
                int n13;
                String string;
                block10: {
                    block12: {
                        block11: {
                            long l10 = a ^ 0x11AB06B206EEL;
                            long l11 = l10 ^ 0xD0635817BFFL;
                            string = "r8rjlb";
                            try {
                                try {
                                    try {
                                        n13 = n10;
                                        if (string == null) break block10;
                                        if (n13 != 0) break block11;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    long l12 = p22.N() - (Mc.Z() - (long)Aura.B.hm(l11));
                                    n13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                                    if (string == null) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n13 > 0) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n13 = 1;
                        break block10;
                    }
                    n13 = 0;
                }
                int n14 = n12 = n13;
                boolean bl2 = false;
                try {
                    try {
                        n11 = n14;
                        if (string == null) break block13;
                        if (n11 == 0) break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    e.add(p22.o());
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n11 = n12;
        }
        return n11 != 0;
    }

    private static final boolean o(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean o(PacketUtil03 p22) {
        long l10 = a ^ 0x408FDDE738C1L;
        long l11 = l10 ^ 0x78A3B3489F16L;
        EntityTracker a82 = V;
        try {
            Object object = a82;
            boolean bl2 = false;
            Packet packet = p22.o();
            long cfr_ignored_0 = 0x73F5FDB61E991A5BL ^ l10;
            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener>");
            packet.apply((PacketListener)Mc.Y(l11));
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        return true;
    }

    private static final boolean W(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EntityTracker.a = KeyCombiner.a(7451426667558597437L, 4040646155419368373L, MethodHandles.lookup().lookupClass()).a(157869103582907L);
                        var20 = EntityTracker.a ^ 39804972493356L;
                        EntityTracker.f = new HashMap<K, V>(13);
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
                        var18_3 = new String[6];
                        var16_4 = 0;
                        var15_5 = "u\u0000\u00ef\u0000f\u00a6~\u00109\u001a=\u00ab\u00a9\u00a0\u00a4\u00858\u00a1\u00e0G\u0003\u0004z\u00dc\u00d1\u001d\u00f2\u009ay\u00bd\u00cf\u00b9\u0085(5\u00a9\u00b6\u00e6A\u0081\bx\u0006\u00f1N\u008c\u00f3\u00c5\u00ba\u00e0\u00fdG}\u0006\u0080\u00c9\u00eb\u00d666\u0016\u00c8Ck\u008d\u000bV\u00b9B\u00d09\u00ec\u000f\u00e0[YWH\u0082us\u00f1T;\u00ef\u009b/\u00ca^)\u00b1\u008f>6h\u00b9\u00b6li\u00cdMW\u00f2@q\u009c`\u00c4\u0093.F\u00e9.OL\u00b1\u00f8hv\u008b\u00e6$\u0011\u00e3d\u00d1\\\u008a\u00b5\u00ea\u00f7x\u0019tD\u00df\u00aft\u009b\u00cb\u00c8Y\u00a4\u00d6f\u00fa,R\u00f3d(\u00f2\u00a4\f\u0094\u00b2\u00fe\u00dd\u00f0\u00c5^u9>\u00a0\u00a9\u00bdb\u0099\u00d6\u00ab\u0094J\u00e4\u00e1\u00c9\u00ea\u0097s\u00d8gv\u00f8\u001f\u00f2JDL\u00dfbye\u00a4R]K4\u0093\u00be\u00afTs\u00eb\u00d6'S\u0085\u008a\u00c7Hk(\u001f6\u0007r3-\u00da\u0097\u000e\u00068\u00ab\u008e\u0011^\u00c4\u00f8\u007faq^\u00d7\u00c8\u00cf\u00c4\u0099DE\u00fbq3.\u008f\u001ec?\u0010\u00a7\u0001\u00a2\n\u001a\u0004n\u0013\u00a9\u008a\u00d2\u00ab&J\u00d6x2\u00ad\u00b5\u001b\u00cd|hg\r4mOM,ER\u00a1\u00e2\u0099DN/8\u00fd\u00e2C\u00d2\u0092\u00dad\u00a2v\u00a88\u0086\u00f1\u00c5\u00a9\u00fb\u00b9~\u009c\u009e\u00af\u0089;,^\\\"\u0014\u00ca/Nx\u00ff\u00e9\u00d6!\u00e3\u0095qT\u00b5h\u0082\u00ab\u0091\u00da\u0091a\u0088\u00fd\u0098\u00ed\t\u0096\u00a4#e\u00d3\u0085\u009an\u0092$j,\u00b5\u00f2";
                        var17_6 = "u\u0000\u00ef\u0000f\u00a6~\u00109\u001a=\u00ab\u00a9\u00a0\u00a4\u00858\u00a1\u00e0G\u0003\u0004z\u00dc\u00d1\u001d\u00f2\u009ay\u00bd\u00cf\u00b9\u0085(5\u00a9\u00b6\u00e6A\u0081\bx\u0006\u00f1N\u008c\u00f3\u00c5\u00ba\u00e0\u00fdG}\u0006\u0080\u00c9\u00eb\u00d666\u0016\u00c8Ck\u008d\u000bV\u00b9B\u00d09\u00ec\u000f\u00e0[YWH\u0082us\u00f1T;\u00ef\u009b/\u00ca^)\u00b1\u008f>6h\u00b9\u00b6li\u00cdMW\u00f2@q\u009c`\u00c4\u0093.F\u00e9.OL\u00b1\u00f8hv\u008b\u00e6$\u0011\u00e3d\u00d1\\\u008a\u00b5\u00ea\u00f7x\u0019tD\u00df\u00aft\u009b\u00cb\u00c8Y\u00a4\u00d6f\u00fa,R\u00f3d(\u00f2\u00a4\f\u0094\u00b2\u00fe\u00dd\u00f0\u00c5^u9>\u00a0\u00a9\u00bdb\u0099\u00d6\u00ab\u0094J\u00e4\u00e1\u00c9\u00ea\u0097s\u00d8gv\u00f8\u001f\u00f2JDL\u00dfbye\u00a4R]K4\u0093\u00be\u00afTs\u00eb\u00d6'S\u0085\u008a\u00c7Hk(\u001f6\u0007r3-\u00da\u0097\u000e\u00068\u00ab\u008e\u0011^\u00c4\u00f8\u007faq^\u00d7\u00c8\u00cf\u00c4\u0099DE\u00fbq3.\u008f\u001ec?\u0010\u00a7\u0001\u00a2\n\u001a\u0004n\u0013\u00a9\u008a\u00d2\u00ab&J\u00d6x2\u00ad\u00b5\u001b\u00cd|hg\r4mOM,ER\u00a1\u00e2\u0099DN/8\u00fd\u00e2C\u00d2\u0092\u00dad\u00a2v\u00a88\u0086\u00f1\u00c5\u00a9\u00fb\u00b9~\u009c\u009e\u00af\u0089;,^\\\"\u0014\u00ca/Nx\u00ff\u00e9\u00d6!\u00e3\u0095qT\u00b5h\u0082\u00ab\u0091\u00da\u0091a\u0088\u00fd\u0098\u00ed\t\u0096\u00a4#e\u00d3\u0085\u009an\u0092$j,\u00b5\u00f2".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = EntityTracker.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00e2\u00f1\u00b6\u0081h\u0091c\u00b8\u00ea\u00af\u00e7\u00c7\u0014\u00f5\u0014\u00af\u00f7(Z$\u00beH\u00be1\u00f7\u00c5\u00d0\u00a9\u00048\u0010<\u0010\u00e6e|WatermarkWidget\u00d8\u00ad\u00bb\u00faQ\u00bd\u0081\u00c7\u009a\u0099mF3n2\u00eb\u00ab\u0080\u00c8\u00b9\u00c6\u0000\u001do\u0017E\u0096\u00d2\u00e7\u0084\u0092H\u00d2Vs\u00f4J_\u00dd\u00ee\u0006\u0092(Y\u00f3\u00c9\u00cfZ\u00a7\u00c6e\u00e1\u00f0\u0083\u00be~1%=J?\u00ac\u00b8e\u00fe -\u00b0@\u00ce\u0007)\u00b1~\u000e\u00d3\u00f4#\u00d2(0\u00c2[\u0084\u00f6\u0089\u0018\u00a2dT\u00dd\u00d8\u00d3\u00b8\u00e1\u00d9\u0019\u00a2z\u0005L\u0017\u00b1\u00d4\u00cb\u009cp\u00e4\u0087\u00f5\t\u00de\u00bc\u00cc\u00b3ZDm\u00a1\u0003\u008d\u00f7+\u00ab$c\u00c5\u00a0\u00ab\u0095\u001f\u00a6\u00bc\u001d\u007f\u00a1\f\u00d8\u0018\u00f31\u00edy\u00b4\u0087g\u0000\u00f29txI!\u0094J\u00eeGO\u009f\u00c4\u0087\u009cR\u00acg\u00c2!#V\u00acU\u00c1#b\u00eb\u009f\u0080\u0097\u0013\u00b6\u00f3\u00d1?\u00cdf]N\u00d6R\u00f9\u00c5\u00dfD\u00a2U\u00d7\u00ba\u0017\u00f4\u000eBvH/\u00a5u\u00fa\u0088\u001f\u0013\u0000j\u00be\u00f0,s\u00e5\u00e0i\u0001\u00e4\u0092A\u0080 *\u0000\u00dc\u00c2G\u0011\u00ce\u00d1jp\u0002\u008a;\u00f2T\u00a1\u00a2\u00fb\u00ca\u00ba}\u00d0~\u00fd\u00d9\u00eb|\u00adG\u0001jk\r{ \u0012|\u00f4\u00a1\u00b0\u00cdEz\u009f\u00d8$\u00b2\u00c0\u00a0\u0080\u009f\u0005|\u00ec/R]E\u00fc\u0099\u009d\u008aa\u00b8.\u0089\u00a3f\u008e|\u00f6\u00f5\u00e7O\u00ba\u008fKw\u0016_\u00aa\u00a9\u0084";
                            var17_6 = "\u00e2\u00f1\u00b6\u0081h\u0091c\u00b8\u00ea\u00af\u00e7\u00c7\u0014\u00f5\u0014\u00af\u00f7(Z$\u00beH\u00be1\u00f7\u00c5\u00d0\u00a9\u00048\u0010<\u0010\u00e6e|WatermarkWidget\u00d8\u00ad\u00bb\u00faQ\u00bd\u0081\u00c7\u009a\u0099mF3n2\u00eb\u00ab\u0080\u00c8\u00b9\u00c6\u0000\u001do\u0017E\u0096\u00d2\u00e7\u0084\u0092H\u00d2Vs\u00f4J_\u00dd\u00ee\u0006\u0092(Y\u00f3\u00c9\u00cfZ\u00a7\u00c6e\u00e1\u00f0\u0083\u00be~1%=J?\u00ac\u00b8e\u00fe -\u00b0@\u00ce\u0007)\u00b1~\u000e\u00d3\u00f4#\u00d2(0\u00c2[\u0084\u00f6\u0089\u0018\u00a2dT\u00dd\u00d8\u00d3\u00b8\u00e1\u00d9\u0019\u00a2z\u0005L\u0017\u00b1\u00d4\u00cb\u009cp\u00e4\u0087\u00f5\t\u00de\u00bc\u00cc\u00b3ZDm\u00a1\u0003\u008d\u00f7+\u00ab$c\u00c5\u00a0\u00ab\u0095\u001f\u00a6\u00bc\u001d\u007f\u00a1\f\u00d8\u0018\u00f31\u00edy\u00b4\u0087g\u0000\u00f29txI!\u0094J\u00eeGO\u009f\u00c4\u0087\u009cR\u00acg\u00c2!#V\u00acU\u00c1#b\u00eb\u009f\u0080\u0097\u0013\u00b6\u00f3\u00d1?\u00cdf]N\u00d6R\u00f9\u00c5\u00dfD\u00a2U\u00d7\u00ba\u0017\u00f4\u000eBvH/\u00a5u\u00fa\u0088\u001f\u0013\u0000j\u00be\u00f0,s\u00e5\u00e0i\u0001\u00e4\u0092A\u0080 *\u0000\u00dc\u00c2G\u0011\u00ce\u00d1jp\u0002\u008a;\u00f2T\u00a1\u00a2\u00fb\u00ca\u00ba}\u00d0~\u00fd\u00d9\u00eb|\u00adG\u0001jk\r{ \u0012|\u00f4\u00a1\u00b0\u00cdEz\u009f\u00d8$\u00b2\u00c0\u00a0\u0080\u009f\u0005|\u00ec/R]E\u00fc\u0099\u009d\u008aa\u00b8.\u0089\u00a3f\u008e|\u00f6\u00f5\u00e7O\u00ba\u008fKw\u0016_\u00aa\u00a9\u0084".length();
                            var14_7 = 128;
                            var13_8 = -1;
lbl34:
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
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = EntityTracker.a(var19_9).intern();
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
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityTracker.b = var18_3;
                EntityTracker.d = new String[6];
                EntityTracker.i = new HashMap<K, V>(13);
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
                var4_14 = "#\u00a8\u00e6\u00c4\u00cem\u0094a\u0083ee]\u009d\u00ecF\u00c0^\u00ba\u00b7\u0094\u008e\u008d7\u00da";
                var5_15 = "#\u00a8\u00e6\u00c4\u00cem\u0094a\u0083ee]\u009d\u00ecF\u00c0^\u00ba\u00b7\u0094\u008e\u008d7\u00da".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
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
        EntityTracker.g = var6_12;
        EntityTracker.h = new Integer[3];
        EntityTracker.V = new EntityTracker();
        v11 = Queues.newConcurrentLinkedQueue();
        961569249101647752L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v11, "newConcurrentLinkedQueue(...)");
        EntityTracker.D = v11;
        v12 = Queues.newConcurrentLinkedQueue();
        7991675002066093052L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v12, "newConcurrentLinkedQueue(...)");
        EntityTracker.e = v12;
        EntityTracker.c = Mc.Z();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x45C1;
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
                throw new RuntimeException("su/catlean/EntityTracker", exception);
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
            EntityTracker.d[n11] = EntityTracker.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityTracker.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityTracker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x30C8;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/EntityTracker", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityTracker.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityTracker.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityTracker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTracker.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTracker.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

