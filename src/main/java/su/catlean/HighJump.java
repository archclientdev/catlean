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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.client.ScreenEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.JumpEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.SXffI;
import su.catlean.EnumHolder16;
import su.catlean.EnumHolder23;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.ReflectionUtil58;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil85;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.GuiMove;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.ElytraTarget;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.ElytraSwap;
import su.catlean.EntityUtil28;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class HighJump
extends ModuleBase {
    @NotNull
    public static final HighJump M;
    static final KProperty[] e;
    @NotNull
    private static final LambdaFn41 i;
    @NotNull
    private static final LambdaFn33 Q;
    @NotNull
    private static final LambdaFn33 y;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final LambdaFn29 o;
    private static boolean l;
    private static int R;
    @NotNull
    private static n A;
    private static float n;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] k;
    private static final Map m;

    private HighJump(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x54891E91AE13L;
        super(l11, (String)((Object)HighJump.b("y", (int)9253, (long)(0x196451B981E79321L ^ l10))), CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder16 x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x15C82AB6B41DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder16)((Object)i.k((short)n10, this, e[0], (short)n11, n12));
    }

    private final float M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x375F27BEC36FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Q.k((short)n10, this, e[1], (short)n11, n12)).floatValue();
    }

    private final float Q(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4BF92AAA99A5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)y.k((short)n10, this, e[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final boolean c(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2A5655ABC540L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, e[3], (short)n11, n12);
    }

    private final boolean K(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x173DE15B0EE6L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n12, this, e[4], (short)n13, n14);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x42C460C4741BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, e[5], (short)n11, n12);
    }

    private final int W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x12A248142491L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, e[HighJump.c("c", (int)17385, (long)(0x321C8CD2B6C4299EL ^ l10))], (short)n11, n12)).intValue();
    }

    @Override
    public void n(long l10) {
        R = 0;
    }

    @Flow
    private final void h(ScreenEvent screenEvent) {
        block5: {
            boolean bl2;
            block4: {
                long l10 = b ^ 0x589AF3F4B69CL;
                CallSite callSite = ReflectionInterop.a("A", (long)-7541936800411087240L, (long)l10);
                try {
                    try {
                        bl2 = l;
                        if (callSite == null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7499019882987221109L, (long)l10);
                    }
                    screenEvent.cancel();
                    bl2 = false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7499019882987221109L, (long)l10);
                }
            }
            l = bl2;
        }
    }

    @Flow
    private final void D(JumpEvent jumpEvent) {
        block5: {
            long l10;
            block4: {
                long l11;
                long l12 = l11 = b ^ 0x4DC67F84CE30L;
                long l13 = l12 ^ 0x6AFE780488F0L;
                l10 = l12 ^ 0x34CF7818A548L;
                long l14 = l12 ^ 0x4869750CFF82L;
                CallSite callSite = ReflectionInterop.a("A", (long)-1154683829252950316L, (long)l11);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (this.x(l13) != EnumHolder16.VANILLA) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1206344054501738713L, (long)l11);
                    }
                    jumpEvent.cancel();
                    jumpEvent.setY(this.M(l14));
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1206344054501738713L, (long)l11);
                }
            }
            jumpEvent.setXz(this.Q(l10));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow(priority=-10)
    private final void O(PlayerUpdateEvent var1Fixall) {
        block133: {
            block173: {
                block169: {
                    block170: {
                        block167: {
                            block168: {
                                block165: {
                                    block166: {
                                        block161: {
                                            block162: {
                                                block163: {
                                                    block164: {
                                                        block160: {
                                                            block158: {
                                                                block159: {
                                                                    block154: {
                                                                        block155: {
                                                                            block157: {
                                                                                block156: {
                                                                                    block149: {
                                                                                        block150: {
                                                                                            block152: {
                                                                                                block172: {
                                                                                                    block153: {
                                                                                                        block151: {
                                                                                                            block147: {
                                                                                                                block148: {
                                                                                                                    block144: {
                                                                                                                        block146: {
                                                                                                                            block145: {
                                                                                                                                block131: {
                                                                                                                                    block128: {
                                                                                                                                        block129: {
                                                                                                                                            block130: {
                                                                                                                                                block171: {
                                                                                                                                                    block127: {
                                                                                                                                                        block126: {
                                                                                                                                                            EnumHolder135 = var2_2 = HighJump.b ^ 120721164660414L;
                                                                                                                                                            var4_3 = EnumHolder135 ^ 32984741734520L;
                                                                                                                                                            var6_4 = EnumHolder135 ^ 85323602213106L;
                                                                                                                                                            Proxy = EnumHolder135 ^ 30351794734842L;
                                                                                                                                                            var8_5 = (int)(Proxy >>> 32);
                                                                                                                                                            var9_6 = Proxy << 32 >>> 32;
                                                                                                                                                            var11_7 = EnumHolder135 ^ 22752675021843L;
                                                                                                                                                            var13_8 = EnumHolder135 ^ 123535998659080L;
                                                                                                                                                            var15_9 = EnumHolder135 ^ 18379413801004L;
                                                                                                                                                            var17_10 = EnumHolder135 ^ 82409980864638L;
                                                                                                                                                            var19_11 = EnumHolder135 ^ 57425236716886L;
                                                                                                                                                            var21_12 = EnumHolder135 ^ 74670412728889L;
                                                                                                                                                            var23_13 = EnumHolder135 ^ 114781334462220L;
                                                                                                                                                            var25_14 = EnumHolder135 ^ 37747955192085L;
                                                                                                                                                            var27_15 = EnumHolder135 ^ 124621475191476L;
                                                                                                                                                            ShaderManager = EnumHolder135 ^ 25238892190094L;
                                                                                                                                                            var29_16 = (int)(ShaderManager >>> 32);
                                                                                                                                                            var30_17 = (int)(ShaderManager << 32 >>> 40);
                                                                                                                                                            var31_18 = (int)(ShaderManager << 56 >>> 56);
                                                                                                                                                            var32_19 = EnumHolder135 ^ 25558726915600L;
                                                                                                                                                            var34_20 = EnumHolder135 ^ 87183221631932L;
                                                                                                                                                            var36_21 = EnumHolder135 ^ 67003120143560L;
                                                                                                                                                            var38_22 = EnumHolder135 ^ 92618072502805L;
                                                                                                                                                            Internal36 = EnumHolder135 ^ 33410212019227L;
                                                                                                                                                            var40_23 = (int)(Internal36 >>> 48);
                                                                                                                                                            var41_24 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                                            var42_25 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 86628583810378L;
                                                                                                                                                            var43_26 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                            var44_27 = ReflectionUtil156 << 32 >>> 32;
                                                                                                                                                            var46_28 = EnumHolder135 ^ 42857157767524L;
                                                                                                                                                            var48_29 = EnumHolder135 ^ 22825901393350L;
                                                                                                                                                            EnumHolder136 = EnumHolder135 ^ 132274815636887L;
                                                                                                                                                            var50_30 = (int)(EnumHolder136 >>> 32);
                                                                                                                                                            var51_31 = (int)(EnumHolder136 << 32 >>> 48);
                                                                                                                                                            var52_32 = (int)(EnumHolder136 << 48 >>> 48);
                                                                                                                                                            var53_33 = EnumHolder135 ^ 110919081065171L;
                                                                                                                                                            EnumHolder137 = EnumHolder135 ^ 80871359831497L;
                                                                                                                                                            var55_34 = (int)(EnumHolder137 >>> 56);
                                                                                                                                                            var56_35 = EnumHolder137 << 8 >>> 8;
                                                                                                                                                            var58_36 = EnumHolder135 ^ 35444142815862L;
                                                                                                                                                            var60_37 = EnumHolder135 ^ 129115017435427L;
                                                                                                                                                            ReflectionUtil157 = EnumHolder135 ^ 63762706906619L;
                                                                                                                                                            var62_38 = (int)(ReflectionUtil157 >>> 48);
                                                                                                                                                            var63_39 = (int)(ReflectionUtil157 << 16 >>> 32);
                                                                                                                                                            var64_40 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                            var65_41 = EnumHolder135 ^ 18381835237872L;
                                                                                                                                                            RenderUtil08 = EnumHolder135 ^ 96362601929561L;
                                                                                                                                                            var67_42 = (int)(RenderUtil08 >>> 48);
                                                                                                                                                            var68_43 = (int)(RenderUtil08 << 16 >>> 48);
                                                                                                                                                            var69_44 = (int)(RenderUtil08 << 32 >>> 32);
                                                                                                                                                            ItemUtil10 = EnumHolder135 ^ 103540654669250L;
                                                                                                                                                            var70_45 = (int)(ItemUtil10 >>> 32);
                                                                                                                                                            var71_46 = (int)(ItemUtil10 << 32 >>> 48);
                                                                                                                                                            var72_47 = (int)(ItemUtil10 << 48 >>> 48);
                                                                                                                                                            v10 = EnumHolder135 ^ 79192122135173L;
                                                                                                                                                            var73_48 = (int)(v10 >>> 32);
                                                                                                                                                            var74_49 = (int)(v10 << 32 >>> 48);
                                                                                                                                                            var75_50 = (int)(v10 << 48 >>> 48);
                                                                                                                                                            var76_51 = ReflectionInterop.a("A", (long)-3497153819616520614L, (long)var2_2);
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v11 = Mc.f((long)var36_21).getAbilities().flying;
                                                                                                                                                                    if (var76_51 == null) break block126;
                                                                                                                                                                    if (v11) break block127;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v12) {
                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v12, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                                v11 = Mc.f(var36_21).isGliding();
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v13) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v13, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (!v11) break block171;
                                                                                                                                                    }
                                                                                                                                                    return;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v14 = this.x(var17_10);
                                                                                                                                                                v15 = EnumHolder16.GRIM_SHULKER;
                                                                                                                                                                if (var76_51 == null) break block128;
                                                                                                                                                                if (v14 != v15) break block129;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v16) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v16, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            v17 = Mc.f((long)var36_21).age % 5;
                                                                                                                                                            if (var76_51 == null) break block130;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v18, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        if (v17 != 0) break block129;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v19, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    v17 = (int)MovementEngine.v.Y(var70_45, (short)var71_46, (short)var72_47);
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v20) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v20, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            if (v17 == 0) break block129;
                                                                                                                                            var78_52 = EntityUtil28.o.G();
                                                                                                                                            var79_53 = false;
                                                                                                                                            var80_58 = var78_52;
                                                                                                                                            var81_59 = new ArrayList<E>();
                                                                                                                                            var82_60 = false;
                                                                                                                                            for (T var84_64 : var80_58) {
                                                                                                                                                block132: {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v21 = var84_64 instanceof ShulkerBoxBlockEntity;
                                                                                                                                                            if (var76_51 == null) break block131;
                                                                                                                                                            if (var76_51 == null) break block132;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v22) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v22, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        if (v21 == 0) continue;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v23) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v23, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    var81_59.add(var84_64);
                                                                                                                                                }
                                                                                                                                                if (var76_51 != null) continue;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            for (Object var78_52 : (List)var81_59) {
                                                                                                                                                block142: {
                                                                                                                                                    block143: {
                                                                                                                                                        block141: {
                                                                                                                                                            block138: {
                                                                                                                                                                block139: {
                                                                                                                                                                    block140: {
                                                                                                                                                                        block137: {
                                                                                                                                                                            block136: {
                                                                                                                                                                                block135: {
                                                                                                                                                                                    block134: {
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (var76_51 == null) break block133;
                                                                                                                                                                                                    v24 = var78_52.getAnimationStage();
                                                                                                                                                                                                    v25 = ShulkerBoxBlockEntity.AnimationStage.OPENING;
                                                                                                                                                                                                    if (var76_51 == null) break block134;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v26) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v26, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (v24 == v25) break block135;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v27) {
                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v27, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                            v24 = var78_52.getAnimationStage();
                                                                                                                                                                                            v25 = ShulkerBoxBlockEntity.AnimationStage.OPENED;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v28) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v28, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (v24 == v25) break block135;
                                                                                                                                                                                        v29 = true;
                                                                                                                                                                                        break block136;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v30) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v30, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                v29 = false;
                                                                                                                                                                            }
                                                                                                                                                                            var79_53 = v29;
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(new Box(var78_52.getPos()).expand(0.5, 1.0, 0.5), (String)HighJump.b("y", (int)6993, (long)(5088148905149814783L ^ var2_2)));
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(new Box(var78_52.getPos()).expand(1.5, 1.0, 1.5), (String)HighJump.b("y", (int)26048, (long)(6567053635905136993L ^ var2_2)));
                                                                                                                                                                            try {
                                                                                                                                                                                v31 = Color.WHITE;
                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(v31, (String)HighJump.b("y", (int)3001, (long)(5253036792047748875L ^ var2_2)));
                                                                                                                                                                                ProjectionUtil.B(ProjectionUtil.A, (Box)var80_58, v31, null, 4, null, var53_33);
                                                                                                                                                                                v32 = Mc.f(var36_21).getBoundingBox().intersects((Box)var81_59);
                                                                                                                                                                                if (var76_51 == null) break block137;
                                                                                                                                                                                if (!v32) continue;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v33) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v33, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            v32 = var79_53;
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (var76_51 == null) break block138;
                                                                                                                                                                                    if (!v32) break block139;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v34) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v34, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                v32 = Mc.f(var36_21).getBoundingBox().intersects((Box)var81_59);
                                                                                                                                                                                if (var76_51 == null) break block138;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v35) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v35, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            if (!v32) break block139;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v36) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v36, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        v37 = var78_52.getPos();
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v37, (String)HighJump.b("y", (int)19820, (long)(2772563380424901085L ^ var2_2)));
                                                                                                                                                                        var82_61 = InteractUtil.j.C(var58_36, v37, EnumHolder122.Strict);
                                                                                                                                                                        try {
                                                                                                                                                                            if (var76_51 != null) {
                                                                                                                                                                                if (var82_61 == null) continue;
                                                                                                                                                                            }
                                                                                                                                                                            break block140;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v38) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v38, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        InputManager.Z.l(var15_9, new LambdaFn23(Rotation.g.Q((byte)var55_34, var56_35, var82_61.p()), var27_15, 0, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(su.catlean.ReflectionUtil58 net.minecraft.block.entity.ShulkerBoxBlockEntity ), ()Lkotlin/Unit;)((ReflectionUtil58)var82_61, (ShulkerBoxBlockEntity)var78_52), WatermarkWidget, null));
                                                                                                                                                                    }
                                                                                                                                                                    if (var76_51 != null) continue;
                                                                                                                                                                }
                                                                                                                                                                v32 = Mc.f(var36_21).getBoundingBox().intersects((Box)var80_58);
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                if (var76_51 == null) break block141;
                                                                                                                                                                if (!v32) continue;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v39) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v39, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            cfr_temp_0 = this.Q(var48_29) - 0.0f;
                                                                                                                                                            v32 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            if (var76_51 == null) break block142;
                                                                                                                                                            if (v32) break block143;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v40) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v40, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        v32 = true;
                                                                                                                                                        break block142;
                                                                                                                                                    }
                                                                                                                                                    v32 = false;
                                                                                                                                                }
                                                                                                                                                if (v32) {
                                                                                                                                                    var83_63 = new double[WatermarkWidget];
                                                                                                                                                    var83_63[0] = Mc.f((long)var36_21).getVelocity().x;
                                                                                                                                                    var83_63[1] = Mc.f((long)var36_21).getVelocity().z;
                                                                                                                                                    v41 /* !! */  = (double[])var83_63;
                                                                                                                                                } else {
                                                                                                                                                    v41 /* !! */  = MovementEngine.H(MovementEngine.v, this.Q(var48_29), false, 0.0f, 0.0f, 0.0f, (int)HighJump.c("c", (int)141, (long)(6583530819736924791L ^ var2_2)), var46_28, null);
                                                                                                                                                }
                                                                                                                                                var82_62 = v41 /* !! */ ;
                                                                                                                                                Mc.f(var36_21).setVelocity(var82_62[0], (double)this.M(var23_13), var82_62[1]);
                                                                                                                                                VN0csc.G((Packet)new CloseHandledScreenC2SPacket(Mc.f((long)var36_21).currentScreenHandler.syncId), var19_11);
                                                                                                                                                if (var76_51 != null) continue;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v14 = this.x(var17_10);
                                                                                                                                        v15 = EnumHolder16.ELYTRA;
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (v14 != v15) break block133;
                                                                                                                                        v21 = ItemUtil.I.p(var65_41);
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v42) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v42, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                var77_66 = v21;
                                                                                                                                var79_54 = new Item[1];
                                                                                                                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)HighJump.b("y", (int)8314, (long)(941730762310216903L ^ var2_2)));
                                                                                                                                var78_52 = ItemUtil.I.Q(var50_30, (short)var51_31, var79_54, var52_32);
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var76_51 == null) break block144;
                                                                                                                                                if (var77_66 >= 0) {
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl310
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v43) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v43, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            v44 /* !! */  = var78_52.y();
                                                                                                                                            if (var76_51 == null) break block145;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v45) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v45, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        if (v44 /* !! */  != 0) {
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl310
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v46) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v46, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    v44 /* !! */  = Mc.f(var36_21).isTouchingWater();
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v47) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v47, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (var76_51 == null) break block146;
                                                                                                                                    if (v44 /* !! */  == 0) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl310
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v48) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v48, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v44 /* !! */  = Mc.f(var36_21).isInLava();
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v49) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v49, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (var76_51 == null) break block147;
                                                                                                                                if (v44 /* !! */  == 0) break block148;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v50) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v50, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                            }
lbl310:
                                                                                                                            // 4 sources

                                                                                                                            this.l(var29_16, var30_17, (byte)var31_18);
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v51) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v51, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    return;
                                                                                                                }
                                                                                                                InputManager.Z.j(var32_19, new Rotation(Mc.f(var36_21).getYaw(), -90.0f, var21_12, false, SXffI.FORCE, 4, null), 0);
                                                                                                                v44 /* !! */  = HighJump.R;
                                                                                                            }
                                                                                                            try {
                                                                                                                if (var76_51 == null) break block149;
                                                                                                                if (v44 /* !! */  <= this.W(var6_4) - 1) break block150;
                                                                                                            }
                                                                                                            catch (NumberFormatException v52) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v52, (long)-3473378721021110359L, (long)var2_2);
                                                                                                            }
                                                                                                            var79_55 = HighJump.R;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        HighJump.R = var79_55 + 1;
                                                                                                                        v53 = var79_55;
                                                                                                                        if (var76_51 == null) break block151;
                                                                                                                        if (v53 <= this.W(var6_4) + 5) break block152;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v54) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v54, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                    }
                                                                                                                    v55 = GuiMove.t;
                                                                                                                    if (var76_51 == null) break block153;
                                                                                                                }
                                                                                                                catch (NumberFormatException v56) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v56, (long)-3473378721021110359L, (long)var2_2);
                                                                                                                }
                                                                                                                v53 = (int)v55.Z(var38_22);
                                                                                                            }
                                                                                                            catch (NumberFormatException v57) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v57, (long)-3473378721021110359L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        if (v53 == 0) break block172;
                                                                                                        v55 = GuiMove.t;
                                                                                                    }
                                                                                                    try {
                                                                                                        if (v55.A((char)var62_38, var63_39, var64_40) == EnumHolder23.LEGIT) {
                                                                                                            MovementEngine.v.B(var34_20);
                                                                                                        }
                                                                                                    }
                                                                                                    catch (NumberFormatException v58) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v58, (long)-3473378721021110359L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                this.l(var29_16, var30_17, (byte)var31_18);
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        v44 /* !! */  = (int)Mc.f(var36_21).isOnGround();
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (var76_51 == null) break block154;
                                                                                                    if (v44 /* !! */  == 0) break block155;
                                                                                                }
                                                                                                catch (NumberFormatException v59) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v59, (long)-3473378721021110359L, (long)var2_2);
                                                                                                }
                                                                                                v60 = Mc.H((short)((short)var40_23), (short)((short)var41_24), (int)var42_25).options.jumpKey;
                                                                                                if (var76_51 == null) break block156;
                                                                                            }
                                                                                            catch (NumberFormatException v61) {
                                                                                                throw ReflectionInterop.a("A", (Object)v61, (long)-3473378721021110359L, (long)var2_2);
                                                                                            }
                                                                                            if (v60.isPressed()) break block157;
                                                                                        }
                                                                                        catch (NumberFormatException v62) {
                                                                                            throw ReflectionInterop.a("A", (Object)v62, (long)-3473378721021110359L, (long)var2_2);
                                                                                        }
                                                                                        v60 = Mc.H((short)((short)var40_23), (short)((short)var41_24), (int)var42_25).options.jumpKey;
                                                                                    }
                                                                                    catch (NumberFormatException v63) {
                                                                                        throw ReflectionInterop.a("A", (Object)v63, (long)-3473378721021110359L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                v60.setPressed(true);
                                                                                LambdaFn01.K(LambdaFn01.V, 3, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, G(), ()V)(), (int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2)), var11_7, null);
                                                                            }
                                                                            return;
                                                                        }
                                                                        v44 /* !! */  = (int)GuiMove.t.Z(var38_22);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (var76_51 == null) break block158;
                                                                                        if (v44 /* !! */  == 0) break block159;
                                                                                    }
                                                                                    catch (NumberFormatException v64) {
                                                                                        throw ReflectionInterop.a("A", (Object)v64, (long)-3473378721021110359L, (long)var2_2);
                                                                                    }
                                                                                    if (GuiMove.t.A((char)var62_38, var63_39, var64_40) != EnumHolder23.LEGIT) break block159;
                                                                                }
                                                                                catch (NumberFormatException v65) {
                                                                                    throw ReflectionInterop.a("A", (Object)v65, (long)-3473378721021110359L, (long)var2_2);
                                                                                }
                                                                                v44 /* !! */  = (int)MovementEngine.v.Y(var70_45, (short)var71_46, (short)var72_47);
                                                                                if (var76_51 == null) break block158;
                                                                            }
                                                                            catch (NumberFormatException v66) {
                                                                                throw ReflectionInterop.a("A", (Object)v66, (long)-3473378721021110359L, (long)var2_2);
                                                                            }
                                                                            if (v44 /* !! */  == 0) break block159;
                                                                        }
                                                                        catch (NumberFormatException v67) {
                                                                            throw ReflectionInterop.a("A", (Object)v67, (long)-3473378721021110359L, (long)var2_2);
                                                                        }
                                                                        MovementEngine.v.q((char)var67_42, (short)var68_43, var69_44);
                                                                        return;
                                                                    }
                                                                    catch (NumberFormatException v68) {
                                                                        throw ReflectionInterop.a("A", (Object)v68, (long)-3473378721021110359L, (long)var2_2);
                                                                    }
                                                                }
                                                                v44 /* !! */  = (int)HighJump.A.z(4, var25_14);
                                                            }
                                                            try {
                                                                if (var76_51 == null) break block160;
                                                                if (v44 /* !! */  == 0) break block133;
                                                            }
                                                            catch (NumberFormatException v69) {
                                                                throw ReflectionInterop.a("A", (Object)v69, (long)-3473378721021110359L, (long)var2_2);
                                                            }
                                                            v44 /* !! */  = var77_66;
                                                        }
                                                        try {
                                                            v70 /* !! */  = HighJump.c("c", (int)31534, (long)(8975736100916103635L ^ var2_2));
                                                            if (var76_51 == null) break block161;
                                                            if (v44 /* !! */  < v70 /* !! */ ) break block162;
                                                        }
                                                        catch (NumberFormatException v71) {
                                                            throw ReflectionInterop.a("A", (Object)v71, (long)-3473378721021110359L, (long)var2_2);
                                                        }
                                                        GuiMove.t.A(true);
                                                        var79_56 = var77_66 - HighJump.c("c", (int)21348, (long)(8685993912857174427L ^ var2_2));
                                                        try {
                                                            try {
                                                                EntityUtil17.K((int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2)), var79_56, SlotActionType.SWAP, true, var43_26, var44_27);
                                                                ElytraSwap.P.x(true);
                                                                Mc.f(var36_21).startGliding();
                                                                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var36_21), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var19_11);
                                                                v72 /* !! */  = HighJump.R;
                                                                if (var76_51 == null) break block163;
                                                                if (v72 /* !! */  == 0) {
                                                                }
                                                                break block164;
                                                            }
                                                            catch (NumberFormatException v73) {
                                                                throw ReflectionInterop.a("A", (Object)v73, (long)-3473378721021110359L, (long)var2_2);
                                                            }
                                                            ElytraTarget.S.k(var13_8, this.K(var73_48, (char)var74_49, var75_50), this.s(var4_3));
                                                        }
                                                        catch (NumberFormatException v74) {
                                                            throw ReflectionInterop.a("A", (Object)v74, (long)-3473378721021110359L, (long)var2_2);
                                                        }
                                                    }
                                                    v72 /* !! */  = (int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2));
                                                }
                                                EntityUtil17.K(v72 /* !! */ , var79_56, SlotActionType.SWAP, true, var43_26, var44_27);
                                                GuiMove.t.A(false);
                                                break block173;
                                            }
                                            GuiMove.t.A(true);
                                            EntityUtil17.G(var77_66, 0, var8_5, null, false, (int)HighJump.c("c", (int)19795, (long)(7966121433182191533L ^ var2_2)), var9_6, null);
                                            v44 /* !! */  = (int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2));
                                            v70 /* !! */  = (CallSite)false;
                                        }
                                        try {
                                            try {
                                                EntityUtil17.G(v44 /* !! */ , (int)v70 /* !! */ , var8_5, null, false, (int)HighJump.c("c", (int)28982, (long)(404157166289126346L ^ var2_2)), var9_6, null);
                                                v75 = this.c(var60_37);
                                                if (var76_51 == null) break block165;
                                                if (v75 != 0) break block166;
                                            }
                                            catch (NumberFormatException v76) {
                                                throw ReflectionInterop.a("A", (Object)v76, (long)-3473378721021110359L, (long)var2_2);
                                            }
                                            EntityUtil17.G(var77_66, 0, var8_5, null, true, (int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2)), var9_6, null);
                                        }
                                        catch (NumberFormatException v77) {
                                            throw ReflectionInterop.a("A", (Object)v77, (long)-3473378721021110359L, (long)var2_2);
                                        }
                                    }
                                    ElytraSwap.P.x(true);
                                    Mc.f(var36_21).startGliding();
                                    VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var36_21), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var19_11);
                                    v75 = HighJump.R;
                                }
                                try {
                                    try {
                                        if (var76_51 == null) break block167;
                                        if (v75 == 0) {
                                        }
                                        break block168;
                                    }
                                    catch (NumberFormatException v78) {
                                        throw ReflectionInterop.a("A", (Object)v78, (long)-3473378721021110359L, (long)var2_2);
                                    }
                                    ElytraTarget.S.k(var13_8, this.K(var73_48, (char)var74_49, var75_50), this.s(var4_3));
                                }
                                catch (NumberFormatException v79) {
                                    throw ReflectionInterop.a("A", (Object)v79, (long)-3473378721021110359L, (long)var2_2);
                                }
                            }
                            v75 = this.c(var60_37);
                        }
                        try {
                            try {
                                if (var76_51 == null) break block169;
                                if (v75 != 0) break block170;
                            }
                            catch (NumberFormatException v80) {
                                throw ReflectionInterop.a("A", (Object)v80, (long)-3473378721021110359L, (long)var2_2);
                            }
                            EntityUtil17.G(var77_66, 0, var8_5, null, false, (int)HighJump.c("c", (int)28982, (long)(404157166289126346L ^ var2_2)), var9_6, null);
                        }
                        catch (NumberFormatException v81) {
                            throw ReflectionInterop.a("A", (Object)v81, (long)-3473378721021110359L, (long)var2_2);
                        }
                    }
                    EntityUtil17.G((int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2)), 0, var8_5, null, false, (int)HighJump.c("c", (int)28982, (long)(404157166289126346L ^ var2_2)), var9_6, null);
                    v75 = var77_66;
                }
                EntityUtil17.G(v75, 0, var8_5, null, true, (int)HighJump.c("c", (int)11974, (long)(9121148698018372659L ^ var2_2)), var9_6, null);
                GuiMove.t.A(false);
            }
            var79_57 = HighJump.R;
            HighJump.R = var79_57 + 1;
        }
    }

    @Flow
    private final void c(FireWorkVelocityEvent fireWorkVelocityEvent) {
        long l10;
        long l11;
        block4: {
            block5: {
                long l12 = l11 = b ^ 0x3B618C88CC2EL;
                long l13 = l12 ^ 0x1C598B088AEEL;
                l10 = l12 ^ 0x6A5A7B86EE58L;
                CallSite callSite = ReflectionInterop.a("A", (long)-1303849768661715766L, (long)l11);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (this.x(l13) == EnumHolder16.ELYTRA) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1343125064902970055L, (long)l11);
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1343125064902970055L, (long)l11);
                }
            }
            fireWorkVelocityEvent.cancel();
        }
        Vec3d vec3d = Mc.f(l10).getVelocity();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)HighJump.b("y", (int)13271, (long)(0x19B6FA265D70DDE7L ^ l11))));
        Vec3d vec3d2 = vec3d;
        fireWorkVelocityEvent.setVelocity(Mc.f(l10).getVelocity().add(-vec3d2.x * 0.5, 0.1 + (1.5 - vec3d2.y) * 0.5, -vec3d2.z * 0.5));
    }

    @Flow
    private final void z(PreElytraEvent preElytraEvent) {
        block4: {
            long l10;
            block5: {
                long l11;
                long l12 = l11 = b ^ 0x47C2AC401AE3L;
                long l13 = l12 ^ 0x60FAABC05C23L;
                l10 = l12 ^ 0x16F95B4E3895L;
                CallSite callSite = ReflectionInterop.a("A", (long)4263421379731890695L, (long)l11);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (this.x(l13) == EnumHolder16.ELYTRA) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4292280628621091828L, (long)l11);
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4292280628621091828L, (long)l11);
                }
            }
            n = Mc.f(l10).getPitch();
            Mc.f(l10).setPitch(-90.0f);
        }
    }

    @Flow
    private final void F(AfterElytraEvent afterElytraEvent) {
        block4: {
            long l10;
            block5: {
                long l11;
                long l12 = l11 = b ^ 0x2A88CB88BE07L;
                long l13 = l12 ^ 0xDB0CC08F8C7L;
                l10 = l12 ^ 0x7BB33C869C71L;
                CallSite callSite = ReflectionInterop.a("A", (long)-6931362660333058333L, (long)l11);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (this.x(l13) == EnumHolder16.ELYTRA) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6956562549847849200L, (long)l11);
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6956562549847849200L, (long)l11);
                }
            }
            Mc.f(l10).setPitch(n);
        }
    }

    @Flow
    private final void g(SetPoseEvent setPoseEvent) {
        block4: {
            block5: {
                long l10 = b ^ 0x568D124A629L;
                long l11 = l10 ^ 0x2250D6A4E0E9L;
                CallSite callSite = ReflectionInterop.a("A", (long)-8655648542966341939L, (long)l10);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (this.x(l11) == EnumHolder16.ELYTRA) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8693217388618539202L, (long)l10);
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8693217388618539202L, (long)l10);
                }
            }
            setPoseEvent.cancel();
            setPoseEvent.setPose(EntityPose.STANDING);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void l(ReceivePacket var1Fixall) {
        block46: {
            block53: {
                block52: {
                    block51: {
                        block50: {
                            block49: {
                                block48: {
                                    block47: {
                                        block45: {
                                            var2_2 = HighJump.b ^ 23655689379264L;
                                            var4_3 = var2_2 ^ 55782019570432L;
                                            var6_4 = ReflectionInterop.a("A", (long)8937927176407213348L, (long)var2_2);
                                            try {
                                                if (this.x(var4_3) != EnumHolder16.ELYTRA) {
                                                    return;
                                                }
                                            }
                                            catch (NumberFormatException EnumHolder135) {
                                                throw ReflectionInterop.a("A", (Object)EnumHolder135, (long)8985363215436637399L, (long)var2_2);
                                            }
                                            try {
                                                try {
                                                    Proxy = var1Fixall.getPacket();
                                                    if (var6_4 == null) break block45;
                                                    if (!(Proxy instanceof PlaySoundS2CPacket)) break block46;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)8985363215436637399L, (long)var2_2);
                                                }
                                                Proxy = var1Fixall.getPacket();
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)8985363215436637399L, (long)var2_2);
                                            }
                                        }
                                        ReflectionUtil156 = ((PlaySoundS2CPacket)Proxy).getSound();
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)HighJump.b("y", (int)20816, (long)(8460239333106134673L ^ var2_2)));
                                        var7_5 = ReflectionUtil156;
                                        try {
                                            try {
                                                EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA);
                                                if (var6_4 == null) break block47;
                                                if (!EnumHolder136) {
                                                }
                                                ** GOTO lbl121
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)8985363215436637399L, (long)var2_2);
                                            }
                                            EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE);
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)8985363215436637399L, (long)var2_2);
                                        }
                                    }
                                    try {
                                        try {
                                            if (var6_4 == null) break block48;
                                            if (!EnumHolder136) {
                                            }
                                            ** GOTO lbl121
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)8985363215436637399L, (long)var2_2);
                                        }
                                        EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND);
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)8985363215436637399L, (long)var2_2);
                                    }
                                }
                                try {
                                    try {
                                        if (var6_4 == null) break block49;
                                        if (!EnumHolder136) {
                                        }
                                        ** GOTO lbl121
                                    }
                                    catch (NumberFormatException v10) {
                                        throw ReflectionInterop.a("A", (Object)v10, (long)8985363215436637399L, (long)var2_2);
                                    }
                                    EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_GOLD);
                                }
                                catch (NumberFormatException v11) {
                                    throw ReflectionInterop.a("A", (Object)v11, (long)8985363215436637399L, (long)var2_2);
                                }
                            }
                            try {
                                try {
                                    if (var6_4 == null) break block50;
                                    if (!EnumHolder136) {
                                    }
                                    ** GOTO lbl121
                                }
                                catch (NumberFormatException v12) {
                                    throw ReflectionInterop.a("A", (Object)v12, (long)8985363215436637399L, (long)var2_2);
                                }
                                EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_IRON);
                            }
                            catch (NumberFormatException v13) {
                                throw ReflectionInterop.a("A", (Object)v13, (long)8985363215436637399L, (long)var2_2);
                            }
                        }
                        try {
                            try {
                                if (var6_4 == null) break block51;
                                if (!EnumHolder136) {
                                }
                                ** GOTO lbl121
                            }
                            catch (NumberFormatException v14) {
                                throw ReflectionInterop.a("A", (Object)v14, (long)8985363215436637399L, (long)var2_2);
                            }
                            EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC);
                        }
                        catch (NumberFormatException v15) {
                            throw ReflectionInterop.a("A", (Object)v15, (long)8985363215436637399L, (long)var2_2);
                        }
                    }
                    try {
                        try {
                            if (var6_4 == null) break block52;
                            if (!EnumHolder136) {
                            }
                            ** GOTO lbl121
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)8985363215436637399L, (long)var2_2);
                        }
                        EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_CHAIN);
                    }
                    catch (NumberFormatException v17) {
                        throw ReflectionInterop.a("A", (Object)v17, (long)8985363215436637399L, (long)var2_2);
                    }
                }
                try {
                    try {
                        if (var6_4 == null) break block53;
                        if (!EnumHolder136) {
                        }
                        ** GOTO lbl121
                    }
                    catch (NumberFormatException v18) {
                        throw ReflectionInterop.a("A", (Object)v18, (long)8985363215436637399L, (long)var2_2);
                    }
                    EnumHolder136 = Intrinsics.areEqual(var7_5, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER);
                }
                catch (NumberFormatException v19) {
                    throw ReflectionInterop.a("A", (Object)v19, (long)8985363215436637399L, (long)var2_2);
                }
            }
            try {
                if (!EnumHolder136) break block46;
lbl121:
                // 8 sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException v20) {
                throw ReflectionInterop.a("A", (Object)v20, (long)8985363215436637399L, (long)var2_2);
            }
        }
    }

    private static final boolean r() {
        boolean bl2;
        long l10 = b ^ 0x249AB1E18EA5L;
        long l11 = l10 ^ 0x3A2B661C865L;
        try {
            bl2 = M.x(l11) == EnumHolder16.ELYTRA;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5776045580952160334L, (long)l10);
        }
        return bl2;
    }

    private static final boolean u() {
        boolean bl2;
        long l10 = b ^ 0x5E45842B204DL;
        long l11 = l10 ^ 0x797D83AB668DL;
        try {
            bl2 = M.x(l11) == EnumHolder16.ELYTRA;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)89834475104180570L, (long)l10);
        }
        return bl2;
    }

    private static final boolean H() {
        boolean bl2;
        long l10 = b ^ 0x3389215F62A9L;
        long l11 = l10 ^ 0x14B126DF2469L;
        try {
            bl2 = M.x(l11) == EnumHolder16.ELYTRA;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4889583416437070782L, (long)l10);
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = b ^ 0x6D2E896CD8D8L;
        long l11 = l10 ^ 0x4A168EEC9E18L;
        try {
            bl2 = M.x(l11) == EnumHolder16.ELYTRA;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-456529796463271473L, (long)l10);
        }
        return bl2;
    }

    private static final Unit K(ReflectionUtil58 fy2, ShulkerBoxBlockEntity shulkerBoxBlockEntity) {
        long l10;
        long l11 = l10 = b ^ 0x5788348CF127L;
        long l12 = l11 ^ 0x6807272ABEF1L;
        long l13 = l11 ^ 0x6B3C382D351L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, new BlockHitResult(fy2.p(), fy2.s(), shulkerBoxBlockEntity.getPos(), false));
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        l = true;
        return Unit.INSTANCE;
    }

    private static final void G() {
        long l10;
        long l11 = l10 = b ^ 0x39FDC1516227L;
        long l12 = l11 ^ 0x3364CBD7E2F3L;
        long l13 = l11 ^ 0x4A54BCA23082L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            if (!RenderUtil01.O((int)HighJump.c("c", (int)23690, (long)(0x65A4DAC1A95022E3L ^ l10)), l12)) {
                Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey.setPressed(false);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4851854829738351408L, (long)l10);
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
                        HighJump.b = KeyCombiner.a(-1392414259150724776L, 5637292118441099141L, MethodHandles.lookup().lookupClass()).a(255519421190072L);
                        EnumHolder135 = var20 = HighJump.b ^ 139671104426791L;
                        var22Fixall = EnumHolder135 ^ 61009485929789L;
                        var24_2 = EnumHolder135 ^ 122749675356423L;
                        var26_3 = EnumHolder135 ^ 137786846750280L;
                        var28_4 = EnumHolder135 ^ 37619559355400L;
                        var30_5 = EnumHolder135 ^ 74800827936748L;
                        Proxy = EnumHolder135 ^ 14837840888383L;
                        var32_6 = (int)(Proxy >>> 48);
                        var33_7 = (int)(Proxy << 16 >>> 32);
                        var34_8 = (int)(Proxy << 48 >>> 48);
                        var35_9 = EnumHolder135 ^ 17609459176443L;
                        HighJump.f = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[30];
                        var16_13 = 0;
                        var15_14 = "0\u00f2J3\u00deU\u00c9\u00db\u00fd\u0085\u00fc\u00c0sbH\u00a4zJ\u008b\u001a\u001f\u0006Fj\u00ee\r\u000f\u0010J\u00f9\u0097|(\u0093\u00ae\u00f4\u00f4\u00ac\u00e6[\u0000\u00b3X\u0097\u0087\u00cdS4+(\u00d5\u0088\u00ac\u00c1\u00fc\u0002\u00c5\u00ab5\u00f1\f\u00ce\u0098\u00e4\u0003\u0007\u00ed\u00c7\u00a6ya,P\u0018\u00aa1\u009a\u00dd`\u00c5@)\u00f3\u00fb;z\u00c7M\u00fb\u000b\u0003\u00acBV\u00d26m\u0093\u0010`\u0093v\u00f3^.\u00e2\u00e9a\u00bd\u00d6dh\u00caN\u00d9(z\u008f\u009c\u0082\u008c\u000b\u009f\u0012\u00b1?\u00a3\u00b7\u00a2U\u0010\u00cbH\u00d3\u00e1\u000b\u00a4\u0090a\u00b3rY6\u0011\u00db\u009c\u0098\u00e5c\u008a\u00864\u00a3lU\u00b9 \u00ce\u00d3\u001f\u0005)\r\u0081\u00b9\u00b59\u00b24\u009b\u00f0s1\u00bd,G\u00e2\u0093\u0012\u007fy\u00e1\u00a5\u0004\u008a5L\u00bc\u008b \f\u0001\u00a9\u00e3\u00fe$(\u0018t\u0093\u00eb0c\u00a8\u00cdd^?\u00f2J\u00afn\u00fa\u00f2\u00f5%\u00e5\u001d\r\u001am\u00b5(u)\u00d0<\u00d14<\u00cd\u00c3\u00b5\u0002F\u00ef\u0019{Af\u00c5\u00a5e\u00f5\u0013\u0081\u009e\u008f\u00beY\u00e5\u00f7\u00b9\u00a2F\u00a5S?\u00dejp+\u0081(\u0012\u0093\u00eaM\u00b6mu\u00c0d\u00b9[\u0097xb\u001d\u00ae\u00fffe\u0006\u00b5f\u0092\u00d0P\u009b\\\u0005\u0086\u0093\u009c\u00ca\u0093\u00c16\u00dd\u00e2=\u00ad\u00f1 \u0013\u0015\u001e\u001eG\u00a8\u0080\u00f0\u00df\u0000\u00de\u009ez\u00e2\u00fe\u00d4\u00f2\u00e2\f\u0080#7X,\u00db\u00a05Y\u009e\u008f\u00d8M \u0098\u007f\u00e5\u00a4\u00e4s\u00da\u00e4\u0098\u00b1\u0082\u00a3\u00ca8\u00fc\u00eexl\u00d5\u00b7\u001b\u001e}S\u00d8=\u00e7\u00c1\u00ac\u00f3O5\u0010\u00a5\u00fa\u00deL\u008fF\u00a3\u00a4\u0007l}<\u00ce\u0098\u0086%\u0018\u00f6^\u00a2\u00f8\u0085^\u00e7\u00ee\u00ef\u00f1\u00be\u00c3\u0099^h\u00a9m\u00f0\u00fe\u00f2\u00e1~\u00ca$ {]\u00c8Z\u00d4\u00f0\u0001\u00c1\u00a0Q\u00a3D\ra.\\KM\u00fe\u00cf\u0094RD\u00188\rZ\u0080]63\u0093(\u00c4\u00c4\u00ac+:\u00e2\u00e6\u0080\u00ce\u00d5\u0088\u00db\u00a5z3\u0090\u00c04\u00b6\u001a\u00del@BoxShrinker\u00e7\u00fd\u00ec\u00c92\u00db\u0015\u00dbf\u00c97Q{\u00caS(\u00cb\u00a3\u00e7x\u00b3^\u0017B\u0013jcCZ\u00baM(\u00ca\u00d2O\u0095\u00e5\u00ba\u00e9\u00d7\u001cY\u00e7oy\u00bdB\u00e9r\u00fc\u000eb\u00005\u00f9\u00a5(\u008eXg \u00e8\u0001\u0086\u0089\u0092t8\u00c4TD\u00c7O\t\u00dad\u008ap\u0018\u00dc\u00ef\u00bd\u0093\u00bf\u00cdsZ\u00cc\u00ac\u00d5\u00d98udI\u00e9\u0097\u00185\u00b8\u00a3M&\u000fU!\u0086<}4\u00ec\u0091\u0010C\u00ces\u00cf\u00b0\u00ad\u00dfP\u00c1(\u00db\u00b2O\u0005\u001bQ\u00c1\u00a3\u00e0\u00da\u009c\u008b\u0012|\u00d4a6\u008c8)m\u00f5\u00c1\u009a13\u0096j\u0001\u00dbU\u00d8\u00d7Y\u009c\u00ab\u00b3$\u0007) \u009d>%\u00d7\u0006)h1\u00aaVp\u0005\u0087}\u00c7[J\u0097\u0091\\\u008a\u00fd\t\u001e\b'NkK#\u00f8\u0005\u0010Cx\u0086gS\u00cb\u0017\u00a5\u00d1\u00a1\u0092\u00fdbhCJ(\u00cc\u00dc\u0011\u00a8\u00ca\u00c4\u00cd\u001cXS\u001d\bYW<\u001720w\u0017\u00e1\u00e5\u0017!-\u00da\u00c2\u00a0\u001b\u000e\u0018\u0082\u00f7\u00de\u0017\u001d!TQ\u00d9\u0010\u00f5\u0091\u009d\u00e5I\rao\u00be\u00c2v\u00aa\u00b0\u0013\u00f5\u00f6 \u00f1\u00fer\u0091 \u00d2\u000fUo\u00f8:\u0003:\u009b7\u00c1\u00a6T\u00bd\u00da\u0093\u00a2dK\u00f1\u00dc\u00ac\u00c1\u00cf@\u0084\u00aa\u0018\u000bw_\u0012$\u00f9\u0084:H\\R#S\u00fd\u00c2\u00b8\u00eah\u00f1\u008b\t7V\u00b6\u0018\u0017\u000b\u00e1\u00b6\u0005`\u0019\u00c7.\u00ee\u0004I\u00da\u0080'\\\u00cc\u00fb\u00caw\u00fc\u0090\u00f7\u00a08*\u009a\u0012\u00c4i\u00e4\u0014\u007f\u00b6R'\u0005\u007f\u00d0\u00d2:?\u00a9#\u00b7Q\u00b3dAo\u00f7PqH\u00b9\u00f4\u00fbE\u00f2\u00b9\u00ad\u00e2\u0017\u00deR\u00fb\u00a6x\u00cai\u00a1\u00a8>y\u00c6\u00a9\u00f74\u009e\u0003H q\u00ba\u0013\u00e0\rp+\u00a0\u009ab1\\\u00dc\u00dc\u00a3k\u001f\u00a3\u00895qH?\u008dgY]w\u00bb\u0012\u00de\t";
                        var17_15 = "0\u00f2J3\u00deU\u00c9\u00db\u00fd\u0085\u00fc\u00c0sbH\u00a4zJ\u008b\u001a\u001f\u0006Fj\u00ee\r\u000f\u0010J\u00f9\u0097|(\u0093\u00ae\u00f4\u00f4\u00ac\u00e6[\u0000\u00b3X\u0097\u0087\u00cdS4+(\u00d5\u0088\u00ac\u00c1\u00fc\u0002\u00c5\u00ab5\u00f1\f\u00ce\u0098\u00e4\u0003\u0007\u00ed\u00c7\u00a6ya,P\u0018\u00aa1\u009a\u00dd`\u00c5@)\u00f3\u00fb;z\u00c7M\u00fb\u000b\u0003\u00acBV\u00d26m\u0093\u0010`\u0093v\u00f3^.\u00e2\u00e9a\u00bd\u00d6dh\u00caN\u00d9(z\u008f\u009c\u0082\u008c\u000b\u009f\u0012\u00b1?\u00a3\u00b7\u00a2U\u0010\u00cbH\u00d3\u00e1\u000b\u00a4\u0090a\u00b3rY6\u0011\u00db\u009c\u0098\u00e5c\u008a\u00864\u00a3lU\u00b9 \u00ce\u00d3\u001f\u0005)\r\u0081\u00b9\u00b59\u00b24\u009b\u00f0s1\u00bd,G\u00e2\u0093\u0012\u007fy\u00e1\u00a5\u0004\u008a5L\u00bc\u008b \f\u0001\u00a9\u00e3\u00fe$(\u0018t\u0093\u00eb0c\u00a8\u00cdd^?\u00f2J\u00afn\u00fa\u00f2\u00f5%\u00e5\u001d\r\u001am\u00b5(u)\u00d0<\u00d14<\u00cd\u00c3\u00b5\u0002F\u00ef\u0019{Af\u00c5\u00a5e\u00f5\u0013\u0081\u009e\u008f\u00beY\u00e5\u00f7\u00b9\u00a2F\u00a5S?\u00dejp+\u0081(\u0012\u0093\u00eaM\u00b6mu\u00c0d\u00b9[\u0097xb\u001d\u00ae\u00fffe\u0006\u00b5f\u0092\u00d0P\u009b\\\u0005\u0086\u0093\u009c\u00ca\u0093\u00c16\u00dd\u00e2=\u00ad\u00f1 \u0013\u0015\u001e\u001eG\u00a8\u0080\u00f0\u00df\u0000\u00de\u009ez\u00e2\u00fe\u00d4\u00f2\u00e2\f\u0080#7X,\u00db\u00a05Y\u009e\u008f\u00d8M \u0098\u007f\u00e5\u00a4\u00e4s\u00da\u00e4\u0098\u00b1\u0082\u00a3\u00ca8\u00fc\u00eexl\u00d5\u00b7\u001b\u001e}S\u00d8=\u00e7\u00c1\u00ac\u00f3O5\u0010\u00a5\u00fa\u00deL\u008fF\u00a3\u00a4\u0007l}<\u00ce\u0098\u0086%\u0018\u00f6^\u00a2\u00f8\u0085^\u00e7\u00ee\u00ef\u00f1\u00be\u00c3\u0099^h\u00a9m\u00f0\u00fe\u00f2\u00e1~\u00ca$ {]\u00c8Z\u00d4\u00f0\u0001\u00c1\u00a0Q\u00a3D\ra.\\KM\u00fe\u00cf\u0094RD\u00188\rZ\u0080]63\u0093(\u00c4\u00c4\u00ac+:\u00e2\u00e6\u0080\u00ce\u00d5\u0088\u00db\u00a5z3\u0090\u00c04\u00b6\u001a\u00del@BoxShrinker\u00e7\u00fd\u00ec\u00c92\u00db\u0015\u00dbf\u00c97Q{\u00caS(\u00cb\u00a3\u00e7x\u00b3^\u0017B\u0013jcCZ\u00baM(\u00ca\u00d2O\u0095\u00e5\u00ba\u00e9\u00d7\u001cY\u00e7oy\u00bdB\u00e9r\u00fc\u000eb\u00005\u00f9\u00a5(\u008eXg \u00e8\u0001\u0086\u0089\u0092t8\u00c4TD\u00c7O\t\u00dad\u008ap\u0018\u00dc\u00ef\u00bd\u0093\u00bf\u00cdsZ\u00cc\u00ac\u00d5\u00d98udI\u00e9\u0097\u00185\u00b8\u00a3M&\u000fU!\u0086<}4\u00ec\u0091\u0010C\u00ces\u00cf\u00b0\u00ad\u00dfP\u00c1(\u00db\u00b2O\u0005\u001bQ\u00c1\u00a3\u00e0\u00da\u009c\u008b\u0012|\u00d4a6\u008c8)m\u00f5\u00c1\u009a13\u0096j\u0001\u00dbU\u00d8\u00d7Y\u009c\u00ab\u00b3$\u0007) \u009d>%\u00d7\u0006)h1\u00aaVp\u0005\u0087}\u00c7[J\u0097\u0091\\\u008a\u00fd\t\u001e\b'NkK#\u00f8\u0005\u0010Cx\u0086gS\u00cb\u0017\u00a5\u00d1\u00a1\u0092\u00fdbhCJ(\u00cc\u00dc\u0011\u00a8\u00ca\u00c4\u00cd\u001cXS\u001d\bYW<\u001720w\u0017\u00e1\u00e5\u0017!-\u00da\u00c2\u00a0\u001b\u000e\u0018\u0082\u00f7\u00de\u0017\u001d!TQ\u00d9\u0010\u00f5\u0091\u009d\u00e5I\rao\u00be\u00c2v\u00aa\u00b0\u0013\u00f5\u00f6 \u00f1\u00fer\u0091 \u00d2\u000fUo\u00f8:\u0003:\u009b7\u00c1\u00a6T\u00bd\u00da\u0093\u00a2dK\u00f1\u00dc\u00ac\u00c1\u00cf@\u0084\u00aa\u0018\u000bw_\u0012$\u00f9\u0084:H\\R#S\u00fd\u00c2\u00b8\u00eah\u00f1\u008b\t7V\u00b6\u0018\u0017\u000b\u00e1\u00b6\u0005`\u0019\u00c7.\u00ee\u0004I\u00da\u0080'\\\u00cc\u00fb\u00caw\u00fc\u0090\u00f7\u00a08*\u009a\u0012\u00c4i\u00e4\u0014\u007f\u00b6R'\u0005\u007f\u00d0\u00d2:?\u00a9#\u00b7Q\u00b3dAo\u00f7PqH\u00b9\u00f4\u00fbE\u00f2\u00b9\u00ad\u00e2\u0017\u00deR\u00fb\u00a6x\u00cai\u00a1\u00a8>y\u00c6\u00a9\u00f74\u009e\u0003H q\u00ba\u0013\u00e0\rp+\u00a0\u009ab1\\\u00dc\u00dc\u00a3k\u001f\u00a3\u00895qH?\u008dgY]w\u00bb\u0012\u00de\t".length();
                        var14_16 = 32;
                        var13_17 = -1;
lbl32:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_17;
                            EnumHolder137 = var15_14.substring(EnumHolder136, EnumHolder136 + var14_16);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl37:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = HighJump.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "N\u00aa\r\u00f9\u0093\u0007\u00fd\u007f\u0099\u009f\\b\u0095M\u00bbG\u00b1\u00e4x\u00af\u0018\u00ec\u00c9\u008b9-\u0018\u001e\u008f\u00cc\u009e%\u00fd7\u0086',\u00e3\u00b3\u009dJ\u00e8;\u00c9\u00ea?X\u00c1\u0088\u00b3\u00b9\u0085\u009ci\u00c7A\u0010\u00fdl\u00d1\u00c0\u008b\u00117w\u0099Y\u00c1\u00bf{\u0005\u0081\u00c6";
                            var17_15 = "N\u00aa\r\u00f9\u0093\u0007\u00fd\u007f\u0099\u009f\\b\u0095M\u00bbG\u00b1\u00e4x\u00af\u0018\u00ec\u00c9\u008b9-\u0018\u001e\u008f\u00cc\u009e%\u00fd7\u0086',\u00e3\u00b3\u009dJ\u00e8;\u00c9\u00ea?X\u00c1\u0088\u00b3\u00b9\u0085\u009ci\u00c7A\u0010\u00fdl\u00d1\u00c0\u008b\u00117w\u0099Y\u00c1\u00bf{\u0005\u0081\u00c6".length();
                            var14_16 = 56;
                            var13_17 = -1;
lbl46:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_17;
                                EnumHolder137 = var15_14.substring(RenderUtil08, RenderUtil08 + var14_16);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl51:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = HighJump.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl63:
                        // 1 sources

                        ** continue;
                    }
                }
                HighJump.c = var18_12;
                HighJump.d = new String[30];
                HighJump.m = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v11 = v11;
                    v11[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[14];
                var3_22 = 0;
                var4_23 = "\u00cc\u00bd!w\u00cc\u00fd\u008f\u0004\u00ae<\u00ea\u00d6Z>\u00a0\u00c9M/\u00e98]{l\u0085\u00fc!`\u00df\u001e\u00f1`\u00a4\u00a5\u00bag\u00cfkD\u008b\u0016g1y%\u00ed\u00b2\u00f8\u0001\u000bv\u0080A\u00b9\u0092\u008a\u00a8\u008a)U\u00c4B\u008c\u0087\u00b3\u00bf\u00f9\u008er\u00fa\u00b2U\u00b2)\u00f5\u0081\u00c0\u000ei\u001f\u009bn<\u0089B\u0089C \u00a3az\u00e6\u00d9\u00d4\u00f4\u0084\u00de";
                var5_24 = "\u00cc\u00bd!w\u00cc\u00fd\u008f\u0004\u00ae<\u00ea\u00d6Z>\u00a0\u00c9M/\u00e98]{l\u0085\u00fc!`\u00df\u001e\u00f1`\u00a4\u00a5\u00bag\u00cfkD\u008b\u0016g1y%\u00ed\u00b2\u00f8\u0001\u000bv\u0080A\u00b9\u0092\u008a\u00a8\u008a)U\u00c4B\u008c\u0087\u00b3\u00bf\u00f9\u008er\u00fa\u00b2U\u00b2)\u00f5\u0081\u00c0\u000ei\u001f\u009bn<\u0089B\u0089C \u00a3az\u00e6\u00d9\u00d4\u00f4\u0084\u00de".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v12 = var6_21;
                    v13 = var3_22++;
                    v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl90:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "\u00e9)\u009e\u0082Qt\u00e2T\u00cb\u009e\u00c9Z\n\f\u00d9\u0080";
                    var5_24 = "\u00e9)\u009e\u0082Qt\u00e2T\u00cb\u009e\u00c9Z\n\f\u00d9\u0080".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v12 = var6_21;
                        v13 = var3_22++;
                        v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl103:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v14;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v16 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl116:
                // 1 sources

                ** continue;
            }
        }
        HighJump.g = var6_21;
        HighJump.k = new Integer[14];
        var37_29 = new KProperty[HighJump.c("c", (int)22240, (long)(5210836132146043278L ^ var20))];
        var37_29[0] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)591, (long)(4060722968830587750L ^ var20)), (String)HighJump.b("y", (int)14941, (long)(4243350630971935612L ^ var20)), 0));
        var37_29[1] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)12066, (long)(956132374854966815L ^ var20)), (String)HighJump.b("y", (int)21854, (long)(5960590679105266804L ^ var20)), 0));
        var37_29[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)22722, (long)(5403583958806784502L ^ var20)), (String)HighJump.b("y", (int)22890, (long)(5505964015766956118L ^ var20)), 0));
        var37_29[3] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)1822, (long)(5554553949930337851L ^ var20)), (String)HighJump.b("y", (int)15511, (long)(6975402004026756516L ^ var20)), 0));
        var37_29[4] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)27994, (long)(7107961644943170678L ^ var20)), (String)HighJump.b("y", (int)20055, (long)(7926004228339302253L ^ var20)), 0));
        var37_29[5] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)5719, (long)(943434533888468837L ^ var20)), (String)HighJump.b("y", (int)7940, (long)(9132245940666740259L ^ var20)), 0));
        var37_29[HighJump.c("c", (int)11974, (long)(9121133562007167402L ^ var20))] = Reflection.property1(new PropertyReference1Impl(HighJump.class, (String)HighJump.b("y", (int)21422, (long)(8631721636266992270L ^ var20)), (String)HighJump.b("y", (int)17493, (long)(4256200574729188718L ^ var20)), 0));
        HighJump.e = var37_29;
        HighJump.M = new HighJump(var26_3);
        HighJump.i = SettingFactory.M((ModuleApi)HighJump.M, (String)HighJump.b("y", (int)20661, (long)(6660737978364584323L ^ var20)), EnumHolder16.VANILLA, null, null, (int)HighJump.c("c", (int)9203, (long)(1774913307112942748L ^ var20)), null, var28_4);
        HighJump.Q = SettingFactory.g(HighJump.M, (String)HighJump.b("y", (int)5109, (long)(1628960481777394395L ^ var20)), 0.42f, RangesKt.rangeTo(0.1f, 20.0f), null, null, (int)HighJump.c("c", (int)24191, (long)(7360630102885683479L ^ var20)), var30_5, null);
        HighJump.y = ReflectionUtil85.j(SettingFactory.g(HighJump.M, (String)HighJump.b("y", (int)25672, (long)(4070546633322616183L ^ var20)), 0.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, (int)HighJump.c("c", (int)18957, (long)(4285208968810448239L ^ var20)), var30_5, null), 0.0f, var24_2, (String)HighJump.b("y", (int)14138, (long)(523608294587303445L ^ var20)));
        HighJump.z = SettingFactory.R(HighJump.M, (String)HighJump.b("y", (int)19643, (long)(1266102771549633930L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, var35_9, null);
        HighJump.P = SettingFactory.R(HighJump.M, (String)HighJump.b("y", (int)6017, (long)(7076374876679546540L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Ljava/lang/Boolean;)(), 4, var35_9, null);
        HighJump.X = SettingFactory.R(HighJump.M, (String)HighJump.b("y", (int)6182, (long)(8659923095283771667L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 4, var35_9, null);
        HighJump.o = SettingFactory.o(HighJump.M, (String)HighJump.b("y", (int)20306, (long)(8862006639495708268L ^ var20)), WatermarkWidget, new IntRange(1, (int)HighJump.c("c", (int)28406, (long)(2438048555306770839L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), (int)HighJump.c("c", (int)2296, (long)(5930754325984348053L ^ var20)), null);
        HighJump.A = new ReflectionUtil98((char)var32_6, var33_7, (char)var34_8);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x266;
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
                throw new RuntimeException("su/catlean/HighJump", exception);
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
            HighJump.d[n11] = HighJump.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HighJump.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HighJump" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C3F;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/HighJump", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HighJump.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HighJump.b(n10, l10);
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
            throw new RuntimeException("su/catlean/HighJump" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HighJump.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HighJump.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

