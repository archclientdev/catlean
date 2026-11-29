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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.LightMapUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.XRayBlockEvent;
import su.catlean.ItemUtil;
import su.catlean.ItemUtil05;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.VN0csc;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.J05z9;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;

public final class XRay
extends ModuleBase {
    @NotNull
    public static final XRay s;
    static final /* synthetic */ KProperty[] g;
    @NotNull
    private static final LambdaFn40 y;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final LambdaFn29 U;
    @NotNull
    private static final LambdaFn29 R;
    @NotNull
    private static final LambdaFn29 W;
    @NotNull
    private static final ReflectionUtil84 c;
    @NotNull
    private static final ArrayList k;
    @Nullable
    private static BlockPos m;
    @NotNull
    private static Box Q;
    private static boolean V;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map n;

    private XRay(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1A654F99F3E5L;
        super(l11, (String)((Object)XRay.b("j", (int)24904, (long)(0x7812192A350D8EBL ^ l10))), CategoryRegistry.W(), null, 4, null);
    }

    private final J05z9 y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x37F6CC24A94DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)y.k((short)n10, this, g[0], (short)n11, n12);
    }

    private final void u(long l10, J05z9 kq2) {
        long l11 = (l10 = b ^ l10) ^ 0x3ABD21096F68L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        y.P(this, n10, g[0], (short)n11, kq2, (short)n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x620EB578BFE6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, g[1], (short)n11, n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6B206E87AD51L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, g[WatermarkWidget], (short)n11, n12);
    }

    private final int Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x82BAACB3A3EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, g[3], (short)n11, n12)).intValue();
    }

    private final int W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1EB4DC6A0396L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)U.k((short)n10, this, g[4], (short)n11, n12)).intValue();
    }

    private final int R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2E603220D31DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)R.k((short)n10, this, g[5], (short)n11, n12)).intValue();
    }

    private final int U(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x121E7E954A22L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n12, this, g[XRay.c("q", (int)15240, (long)(0x2553B2C57BF85D1FL ^ l10))], (short)n13, n14)).intValue();
    }

    @Flow
    private final void q(PlayerUpdateEvent playerUpdateEvent) {
        boolean bl2;
        block8: {
            long l10;
            block9: {
                long l11;
                long l12 = l11 = b ^ 0x503BFCFF485BL;
                l10 = l12 ^ 0xC564B10560L;
                long l13 = l12 ^ 0xA890D9B46EDL;
                long l14 = l12 ^ 0x49A18ACB40A6L;
                CallSite callSite = ReflectionInterop.a("A", (long)-834134351574049336L, (long)l11);
                GofraState.INSTANCE.setXray(true);
                CallSite callSite2 = callSite;
                try {
                    try {
                        try {
                            try {
                                bl2 = this.h(l10);
                                if (callSite2 != null) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-818314936020703015L, (long)l11);
                            }
                            bl2 = V;
                            if (callSite2 != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-818314936020703015L, (long)l11);
                        }
                        if (bl2) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-818314936020703015L, (long)l11);
                    }
                    k.clear();
                    k.addAll(this.H(l14));
                    Q = this.u(l13);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-818314936020703015L, (long)l11);
                }
            }
            bl2 = this.h(l10);
        }
        V = bl2;
    }

    @Flow
    private final void h(XRayBlockEvent xRayBlockEvent) {
        long l10 = b ^ 0x9CC7692381BL;
        long l11 = l10 ^ 0xCCA9780638BL;
        try {
            if (this.y(l11).G().contains(xRayBlockEvent.getBlock())) {
                xRayBlockEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8870794867782215527L, (long)l10);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Override
    public void n(long l10) {
        MinecraftClient minecraftClient;
        block9: {
            long l11;
            int n10;
            int n11;
            int n12;
            block10: {
                CallSite callSite;
                block8: {
                    long l12 = l10;
                    long l13 = l12 ^ 0x7F190925D143L;
                    n12 = (int)(l13 >>> 48);
                    n11 = (int)(l13 << 16 >>> 48);
                    n10 = (int)(l13 << 32 >>> 32);
                    l11 = l12 ^ 0x3F23FB31690L;
                    callSite = ReflectionInterop.a("A", (long)-6747864033912550402L, (long)l10);
                    try {
                        try {
                            minecraftClient = Mc.H((short)n12, (short)n11, n10);
                            if (callSite != null) break block8;
                            if (minecraftClient.player == null) return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6732168181836759313L, (long)l10);
                        }
                        minecraftClient = Mc.H((short)n12, (short)n11, n10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6732168181836759313L, (long)l10);
                    }
                }
                try {
                    try {
                        if (callSite != null) break block9;
                        if (minecraftClient.world != null) break block10;
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6732168181836759313L, (long)l10);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6732168181836759313L, (long)l10);
                }
            }
            k.clear();
            k.addAll(this.H(l11));
            GofraState.INSTANCE.setXray(true);
            minecraftClient = Mc.H((short)n12, (short)n11, n10);
        }
        minecraftClient.worldRenderer.reload();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Override
    public void a(long l10) {
        MinecraftClient minecraftClient;
        block9: {
            int n10;
            int n11;
            int n12;
            block10: {
                CallSite callSite;
                block8: {
                    long l11 = l10 ^ 0x2C622F204869L;
                    n12 = (int)(l11 >>> 48);
                    n11 = (int)(l11 << 16 >>> 48);
                    n10 = (int)(l11 << 32 >>> 32);
                    callSite = ReflectionInterop.a("A", (long)4283088252166443732L, (long)l10);
                    try {
                        try {
                            minecraftClient = Mc.H((short)n12, (short)n11, n10);
                            if (callSite != null) break block8;
                            if (minecraftClient.player == null) return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4303431122557806533L, (long)l10);
                        }
                        minecraftClient = Mc.H((short)n12, (short)n11, n10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4303431122557806533L, (long)l10);
                    }
                }
                try {
                    try {
                        if (callSite != null) break block9;
                        if (minecraftClient.world != null) break block10;
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4303431122557806533L, (long)l10);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4303431122557806533L, (long)l10);
                }
            }
            minecraftClient = Mc.H((short)n12, (short)n11, n10);
        }
        minecraftClient.worldRenderer.reload();
        GofraState.INSTANCE.setXray(false);
    }

    @Flow
    private final void V(MoveEvent moveEvent) {
        block10: {
            boolean bl2;
            long l10;
            block11: {
                block12: {
                    CallSite callSite;
                    block9: {
                        l10 = b ^ 0x1A70951A3DCCL;
                        long l11 = l10 ^ 0x4A8E0D5470F7L;
                        callSite = ReflectionInterop.a("A", (long)-9080447132684572577L, (long)l10);
                        try {
                            try {
                                bl2 = this.h(l11);
                                if (callSite != null) break block9;
                                if (!bl2) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-9136808938804372146L, (long)l10);
                            }
                            bl2 = ((Collection)k).isEmpty();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-9136808938804372146L, (long)l10);
                        }
                    }
                    try {
                        if (callSite != null) break block11;
                        if (bl2) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-9136808938804372146L, (long)l10);
                    }
                    bl2 = true;
                    break block11;
                }
                bl2 = false;
            }
            try {
                if (bl2) {
                    moveEvent.setZ(0.0);
                    moveEvent.setX(0.0);
                    moveEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-9136808938804372146L, (long)l10);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow
    private final void z(Render3DEvent render3DEvent) {
        BlockPos blockPos;
        BlockPos blockPos2;
        int n10;
        ArrayList arrayList;
        long l10;
        long l11;
        long l12;
        long l13;
        block31: {
            int n11;
            int n12;
            ItemStack itemStack;
            long l14;
            block29: {
                block30: {
                    boolean bl2;
                    CallSite callSite;
                    block27: {
                        long l15;
                        long l16;
                        block28: {
                            int n13;
                            int n14;
                            int n15;
                            block26: {
                                long l17;
                                int n16;
                                int n17;
                                int n18;
                                long l18;
                                block23: {
                                    boolean bl3;
                                    block24: {
                                        block25: {
                                            long l19 = l13 = b ^ 0x26EE9482253CL;
                                            long l20 = l19 ^ 0x76100CCC6807L;
                                            l12 = l19 ^ 0x610D5EDD9AC1L;
                                            l16 = l19 ^ 0x1C35137FEDDFL;
                                            l11 = l19 ^ 0xFB9BA75F761L;
                                            l18 = l19 ^ 0x2106FCC37699L;
                                            l15 = l19 ^ 0x31F9A0703B5FL;
                                            l10 = l19 ^ 0x69C76524BB5FL;
                                            long l21 = l19 ^ 0x3CA02B7C9281L;
                                            n18 = (int)(l21 >>> 32);
                                            n17 = (int)(l21 << 32 >>> 40);
                                            n16 = (int)(l21 << 56 >>> 56);
                                            l17 = l19 ^ 0x391C639DACDAL;
                                            long l22 = l19 ^ 0x3BF516A41C67L;
                                            n15 = (int)(l22 >>> 56);
                                            n14 = (int)(l22 << 8 >>> 32);
                                            n13 = (int)(l22 << 40 >>> 40);
                                            l14 = l19 ^ 0x65CAB3B64F25L;
                                            callSite = ReflectionInterop.a("A", (long)-7418561154407518033L, (long)l13);
                                            try {
                                                if (!this.h(l20)) {
                                                    return;
                                                }
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                            }
                                            try {
                                                try {
                                                    if (m == null) break block23;
                                                    bl3 = ((Collection)k).isEmpty();
                                                    if (callSite != null) break block24;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                                }
                                                if (bl3) break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                            }
                                            bl3 = true;
                                            break block24;
                                        }
                                        bl3 = false;
                                    }
                                    try {
                                        if (bl3) {
                                            BlockPos blockPos3 = m;
                                            Intrinsics.checkNotNull(blockPos3);
                                            ProjectionUtil.B(ProjectionUtil.A, new Box(blockPos3), ColorPalette.I.Z(l18, 0), null, 4, null, l17);
                                        }
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                    }
                                }
                                try {
                                    ProjectionUtil.B(ProjectionUtil.A, Q, ColorPalette.I.Z(l18, 0), null, 4, null, l17);
                                    bl2 = k.isEmpty();
                                    if (callSite != null) break block26;
                                    if (bl2) {
                                        return;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                }
                                ItemStack itemStack2 = Mc.f(l12).getMainHandStack();
                                long cfr_ignored_0 = 0x7A9624E602FC1336L ^ l13;
                                Intrinsics.checkNotNullExpressionValue(itemStack2, "getMainHandItem(...)");
                                itemStack = itemStack2;
                                bl2 = ItemUtil05.U(n18, itemStack, n17, (byte)n16);
                            }
                            try {
                                try {
                                    if (callSite != null) break block27;
                                    if (!bl2) break block28;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                                }
                                ItemUtil.I.W((byte)n15, Mc.f(l12).getInventory().getSelectedSlot() % XRay.c("q", (int)1437, (long)(0x7B0ED6A763C4C33CL ^ l13)) + 1, n14, n13);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                            }
                        }
                        bl2 = EnumHolder20.a(l15, this.Y(l16));
                    }
                    try {
                        try {
                            try {
                                if (!bl2) return;
                                arrayList = k;
                                n12 = k.size() - 1;
                                n11 = 1;
                                if (callSite != null) break block29;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                            }
                            if (n12 > n11) break block30;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                        }
                        n10 = 0;
                        break block31;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7366846430747851330L, (long)l13);
                    }
                }
                n12 = 0;
                n11 = k.size() - 1;
            }
            itemStack = null;
            int n19 = 4;
            boolean bl4 = false;
            int n20 = n11;
            int n21 = n12;
            n10 = ReflectionUtil69.R(l14, n21, n20, bl4, n19, itemStack);
        }
        Object e10 = arrayList.remove(n10);
        long cfr_ignoredFixall = 0x10F958F06F69F59BL ^ l13;
        Intrinsics.checkNotNullExpressionValue(e10, "removeAt(...)");
        BlockPos blockPos4 = blockPos2 = (blockPos = (BlockPos)e10);
        ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.r(l11);
        boolean bl5 = false;
        m = blockPos4;
        clientPlayerInteractionManager.attackBlock(blockPos2, Mc.f(l12).getHorizontalFacing());
        Mc.r(l11).cancelBlockBreaking();
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l10);
    }

    @Flow
    private final void I(LightMapUpdateEvent lightMapUpdateEvent) {
        lightMapUpdateEvent.cancel();
    }

    private final Box u(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x2B6A0BE20CBCL;
        long l13 = l11 ^ 0x7019DEAB9281L;
        long l14 = l11 ^ 0x40CD30E1420AL;
        long l15 = l11 ^ 0x4C67921E0BBEL;
        int n10 = (int)(l15 >>> 32);
        int n11 = (int)(l15 << 32 >>> 48);
        int n12 = (int)(l15 << 48 >>> 48);
        return new Box(Mc.f(l12).getX() - (double)this.W(l14), Mc.f(l12).getY() - (double)this.U(n10, n11, (short)n12), Mc.f(l12).getZ() - (double)this.W(l14), Mc.f(l12).getX() + (double)this.W(l14), Mc.f(l12).getY() + (double)this.R(l13), Mc.f(l12).getZ() + (double)this.W(l14));
    }

    /*
     * Exception decompiling
     */
    private final ArrayList H(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [35[DOLOOP], 36[DOLOOP]], but top level block is 11[TRYBLOCK]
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

    private static final boolean I() {
        long l10 = b ^ 0x611355CD3768L;
        long l11 = l10 ^ 0x31EDCD837A53L;
        return s.h(l11);
    }

    private static final boolean s() {
        long l10 = b ^ 0x247F41C51710L;
        long l11 = l10 ^ 0x7481D98B5A2BL;
        return s.h(l11);
    }

    private static final boolean J() {
        long l10 = b ^ 0x5CB450FC004BL;
        long l11 = l10 ^ 0xC4AC8B24D70L;
        return s.h(l11);
    }

    private static final boolean m() {
        long l10 = b ^ 0x52A57518D6E4L;
        long l11 = l10 ^ 0x25BED569BDFL;
        return s.h(l11);
    }

    private static final boolean L() {
        long l10 = b ^ 0x7C78D6A15E65L;
        long l11 = l10 ^ 0x2C864EEF135EL;
        return s.h(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        XRay.b = KeyCombiner.a(-2870143143608198447L, 2097804106301913533L, MethodHandles.lookup().lookupClass()).a(18546041510942L);
                        EnumHolder135 = var20 = XRay.b ^ 129541811572318L;
                        var22Fixall = EnumHolder135 ^ 47769277701583L;
                        Proxy = EnumHolder135 ^ 114778021579331L;
                        var24_2 = (int)(Proxy >>> 48);
                        var25_3 = (int)(Proxy << 16 >>> 32);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 13240375939849L;
                        ShaderManager = EnumHolder135 ^ 95665493221435L;
                        var29_6 = (int)(ShaderManager >>> 32);
                        var30_7 = (int)(ShaderManager << 32 >>> 48);
                        var31_8 = (int)(ShaderManager << 48 >>> 48);
                        var32_9 = EnumHolder135 ^ 63134580565703L;
                        XRay.f = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[27];
                        var16_13 = 0;
                        var15_14 = "\u00cd\u0010\u00a3\u00f2\u00f9*.\u0004\u0004\u00900\u0096\u00af\u0095\u0007\u00ad\u0010\u0086\u00e7\u00b1\u00c7x\u0091xi\u00c3\u00a7\u0093\u008eoR\u00a2V\u0018g\u00e3\u009a#\u00c0\u0010\u001dLh\b\u0090\u0096\u00a6\u009ac\u0087G\u0006\u00be\u008a\u00adpk\u00a9\u0010i\u001f4\u00f7\u0010\u001c\u00963\u00e1\u00a1\u0080\u0012\f?`\u00f3\u0010L=7\u00d2\u00fbB\u009a\u00abS\u00b0\u0016M\u0092\u008e\u0094\u0085\u0018\u0001^\u00ac\u0019\u009fa\u000e\u00a0\u00ac\u00ed\u00f0\u00cd\u00a8\u001bi\u0088_}\u0098\u00ef@\u00b9\u0007\u00a2(@\u00ee?ME\u00cc\u008ce\u00b4\u00a5\u00eb\u00eck)+\u009b\u008b;\u00e5 Z|\u00b8J\"\u00a3\u00a0\u0088\u00d3\u0081\u00a5\u00ac\u00d93u\u0093E\u009d\u00a6! z\u0019\rQy\u00dbY\u008a\u00fe\u00b9\u00b9\u0083\u00f9\u00ad\u00a1\u009f\u000b\u009dpe\u00e6Pn\u008c)C\u00ffD\u00d4\u00a22\u00a7 \u0017\u0006\u00e4!;.s\u00c2\u00ca\u0013z\u0099\u0082\u00cc\u0016\u007f\u0099x\u00e6\u00e6&\u00faf^\u008eJ\u0005\u00b8\u00a8\b\u00dbx\u0010\u00f7\u00eb\u00e4\u00aeO\u008a[\u0082\u00eb]\u00f8\u00a3)+\u0082\u008e\u0018\u00f8kf\u00dfo <bS\u00d4\u001b\u00f3?D\u00189\u00fb\u00a1A\u00a7u{\u0093\u00b7\u0018\u00eb\u0092\u008f*!*\u00a7\u00ed\u008d_\t\u0016\u00c0\u00f9\u00f7T\u0098cAR\u00a4\u0090\u00a3\u0098(DZ\u00f51\u00de\u00e2;p\b\u00a59\u008e\u001b\u0002*yiR0\u00b5\u0096\u001a\u008c\u00d4\u0002\u00e6\u00eb\n\u0089\u00d4\u0016}\u0007\u00c5Xj\u00961\u00db\u00c1 /\u001f3\u0001r\u0005\u00b2\u0010hK\u00c8\u00a6\u0014\u00bf\u001cv0M]\u0085\u00a8iz\t%\u00dbX\\4Z\u001cZ \u00a0zO=\u00a7l\u009b\u00ec\u0080iSC|\u00c8\u009a\u00b5D\u00b4\u0084c~~\u0019%\u00d8\u0000L\u00e3\u0010\u00d3\u00ff\u00b3\u0010\u0090\u00c4,\u00e1\u00fb\u00c8\u00e8\u00dc\u0091\u00ff\u00e8\u00d4\u001e\u00bf`h $\u0092\u001do\u0095\u00a7\u00a6\t\u00dc\u00fdX\u00a6\u00fe\u0094brG\u00d6\u00c5\u0017\u00b7_/h\u00e1oPW\u00c4\u0018\u00dd\u008e\u0018b\u008c\u00ea\u00e9.:\u00e5\u00ba'(Z\r\u0014eF^cuQ\\v\u00e8KM@%\u000fR\u00aa\u00b1\u00ac\u00d8\u009e(\u00c6\u0083\u008f\u00b9\u00bbz\u00bco\u00b1}\u00ab\f\u00b4\u00f8CI\u0095,{}\u00d5\u00fd%\u00d2o\u0090\u00fd\u00a1s\u00c7\u00c5\u00ab\u00fbwy\u00a8\u00e2<\u00e3\u001f\u00b2\u001f\u0095<\u00d6Q\u00f5{p\u00c0\u000f\u0097V^X\u0010\u00d0\u008dB\u00efX\u00dc\u00e2\u00f8\u00df\u00b6a\u00fe\u000f\u00f4\u0015\" \u00ac\u00cc1\u00f4\u00854\u00e9\u0097\u0088]\r\u00fa\u00c0\u00f5\u0083\u00dc\u0099-\u0097\u00c7y-\u00bc\u0097\u0081\u00e1\u00e1\u00f1^\u00bc\u00a4\u00fd\u0010\u00a7\u00c3\u00f0\u00da>\u00cc\u0083G[\u0097\u00b8s\u00c8\u00ab\u00f8y \u00d1%\u00c1\u00f5\u00e8\u00f8\u00c1 fFd6\u00ae\u0098\u0018R\u00dd\u00caH\u00bc-\u00049\u00b3>\n_\u00f9\u00e7\u001c$\u00c3\u0010v\u00aed\u0013\u00fc\u00f4`\"%\u00eb\u00d9\u00e7\u00a3(+\u0089\u0010\u00ae\u00bb\u00ba\u0090i\u00e0q\u0098<\r\"\u008a\u008er\u0000\u00dd";
                        var17_15 = "\u00cd\u0010\u00a3\u00f2\u00f9*.\u0004\u0004\u00900\u0096\u00af\u0095\u0007\u00ad\u0010\u0086\u00e7\u00b1\u00c7x\u0091xi\u00c3\u00a7\u0093\u008eoR\u00a2V\u0018g\u00e3\u009a#\u00c0\u0010\u001dLh\b\u0090\u0096\u00a6\u009ac\u0087G\u0006\u00be\u008a\u00adpk\u00a9\u0010i\u001f4\u00f7\u0010\u001c\u00963\u00e1\u00a1\u0080\u0012\f?`\u00f3\u0010L=7\u00d2\u00fbB\u009a\u00abS\u00b0\u0016M\u0092\u008e\u0094\u0085\u0018\u0001^\u00ac\u0019\u009fa\u000e\u00a0\u00ac\u00ed\u00f0\u00cd\u00a8\u001bi\u0088_}\u0098\u00ef@\u00b9\u0007\u00a2(@\u00ee?ME\u00cc\u008ce\u00b4\u00a5\u00eb\u00eck)+\u009b\u008b;\u00e5 Z|\u00b8J\"\u00a3\u00a0\u0088\u00d3\u0081\u00a5\u00ac\u00d93u\u0093E\u009d\u00a6! z\u0019\rQy\u00dbY\u008a\u00fe\u00b9\u00b9\u0083\u00f9\u00ad\u00a1\u009f\u000b\u009dpe\u00e6Pn\u008c)C\u00ffD\u00d4\u00a22\u00a7 \u0017\u0006\u00e4!;.s\u00c2\u00ca\u0013z\u0099\u0082\u00cc\u0016\u007f\u0099x\u00e6\u00e6&\u00faf^\u008eJ\u0005\u00b8\u00a8\b\u00dbx\u0010\u00f7\u00eb\u00e4\u00aeO\u008a[\u0082\u00eb]\u00f8\u00a3)+\u0082\u008e\u0018\u00f8kf\u00dfo <bS\u00d4\u001b\u00f3?D\u00189\u00fb\u00a1A\u00a7u{\u0093\u00b7\u0018\u00eb\u0092\u008f*!*\u00a7\u00ed\u008d_\t\u0016\u00c0\u00f9\u00f7T\u0098cAR\u00a4\u0090\u00a3\u0098(DZ\u00f51\u00de\u00e2;p\b\u00a59\u008e\u001b\u0002*yiR0\u00b5\u0096\u001a\u008c\u00d4\u0002\u00e6\u00eb\n\u0089\u00d4\u0016}\u0007\u00c5Xj\u00961\u00db\u00c1 /\u001f3\u0001r\u0005\u00b2\u0010hK\u00c8\u00a6\u0014\u00bf\u001cv0M]\u0085\u00a8iz\t%\u00dbX\\4Z\u001cZ \u00a0zO=\u00a7l\u009b\u00ec\u0080iSC|\u00c8\u009a\u00b5D\u00b4\u0084c~~\u0019%\u00d8\u0000L\u00e3\u0010\u00d3\u00ff\u00b3\u0010\u0090\u00c4,\u00e1\u00fb\u00c8\u00e8\u00dc\u0091\u00ff\u00e8\u00d4\u001e\u00bf`h $\u0092\u001do\u0095\u00a7\u00a6\t\u00dc\u00fdX\u00a6\u00fe\u0094brG\u00d6\u00c5\u0017\u00b7_/h\u00e1oPW\u00c4\u0018\u00dd\u008e\u0018b\u008c\u00ea\u00e9.:\u00e5\u00ba'(Z\r\u0014eF^cuQ\\v\u00e8KM@%\u000fR\u00aa\u00b1\u00ac\u00d8\u009e(\u00c6\u0083\u008f\u00b9\u00bbz\u00bco\u00b1}\u00ab\f\u00b4\u00f8CI\u0095,{}\u00d5\u00fd%\u00d2o\u0090\u00fd\u00a1s\u00c7\u00c5\u00ab\u00fbwy\u00a8\u00e2<\u00e3\u001f\u00b2\u001f\u0095<\u00d6Q\u00f5{p\u00c0\u000f\u0097V^X\u0010\u00d0\u008dB\u00efX\u00dc\u00e2\u00f8\u00df\u00b6a\u00fe\u000f\u00f4\u0015\" \u00ac\u00cc1\u00f4\u00854\u00e9\u0097\u0088]\r\u00fa\u00c0\u00f5\u0083\u00dc\u0099-\u0097\u00c7y-\u00bc\u0097\u0081\u00e1\u00e1\u00f1^\u00bc\u00a4\u00fd\u0010\u00a7\u00c3\u00f0\u00da>\u00cc\u0083G[\u0097\u00b8s\u00c8\u00ab\u00f8y \u00d1%\u00c1\u00f5\u00e8\u00f8\u00c1 fFd6\u00ae\u0098\u0018R\u00dd\u00caH\u00bc-\u00049\u00b3>\n_\u00f9\u00e7\u001c$\u00c3\u0010v\u00aed\u0013\u00fc\u00f4`\"%\u00eb\u00d9\u00e7\u00a3(+\u0089\u0010\u00ae\u00bb\u00ba\u0090i\u00e0q\u0098<\r\"\u008a\u008er\u0000\u00dd".length();
                        var14_16 = 16;
                        var13_17 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_17;
                            ReflectionUtil157 = var15_14.substring(EnumHolder137, EnumHolder137 + var14_16);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = XRay.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u0098\u00e6\u00fa\u00e7e\u00b6\u00bd\u00837\u00d0Q\u0086\u00c4\u00bd>\u00f6 |bo\u00f8\u00edF,9]:S\u0090\u0085G\u00a5\u00df)T\u0095Y-\u00f6\u008f \u00fc\u0090\u00e2\u00das\u0011\u00dfc";
                            var17_15 = "\u0098\u00e6\u00fa\u00e7e\u00b6\u00bd\u00837\u00d0Q\u0086\u00c4\u00bd>\u00f6 |bo\u00f8\u00edF,9]:S\u0090\u0085G\u00a5\u00df)T\u0095Y-\u00f6\u008f \u00fc\u0090\u00e2\u00das\u0011\u00dfc".length();
                            var14_16 = 16;
                            var13_17 = -1;
lbl48:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_17;
                                ReflectionUtil157 = var15_14.substring(ItemUtil10, ItemUtil10 + var14_16);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl53:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = XRay.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl65:
                        // 1 sources

                        ** continue;
                    }
                }
                XRay.d = var18_12;
                XRay.e = new String[27];
                XRay.n = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v12 = v12;
                    v12[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[12];
                var3_22 = 0;
                var4_23 = "\u00a8\u00b1\u0004\u00d1\u0012\u008c\u00d6\u0003c\u00cf1\u0086\u00b6!\rD\u00d0\u00e8\u00e4\u00c2#\u00d0{h\u0016=W\u00d0O~\u00bb)c\u00e2\"\u00a5\u009d\u00a7\u00ed*\u00ca\u00eeXu\u00dc\t\u00de\u00028\u0003+\u001b\u00e4\u0015\u00d1\u00b5\u00a2W\u009b;\u00f6\u00ec\u00a6\u0016\u008b\u00d5\u0087\u00d3t\u00f4q%Zd\u0087\u00d7\u00f6A8\u00b6";
                var5_24 = "\u00a8\u00b1\u0004\u00d1\u0012\u008c\u00d6\u0003c\u00cf1\u0086\u00b6!\rD\u00d0\u00e8\u00e4\u00c2#\u00d0{h\u0016=W\u00d0O~\u00bb)c\u00e2\"\u00a5\u009d\u00a7\u00ed*\u00ca\u00eeXu\u00dc\t\u00de\u00028\u0003+\u001b\u00e4\u0015\u00d1\u00b5\u00a2W\u009b;\u00f6\u00ec\u00a6\u0016\u008b\u00d5\u0087\u00d3t\u00f4q%Zd\u0087\u00d7\u00f6A8\u00b6".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v13 = var6_21;
                    v14 = var3_22++;
                    v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "\u001c\u00b5\u000f\u00b0\u0016\u008e\u001e4\u0082n\u00d0ml8\u000f\t";
                    var5_24 = "\u001c\u00b5\u000f\u00b0\u0016\u008e\u001e4\u0082n\u00d0ml8\u000f\t".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v13 = var6_21;
                        v14 = var3_22++;
                        v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl105:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v15;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v17 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl118:
                // 1 sources

                ** continue;
            }
        }
        XRay.i = var6_21;
        XRay.l = new Integer[12];
        var34_29 = new KProperty[XRay.c("q", (int)1623, (long)(3707873919294532501L ^ var20))];
        1509285779366708385L ^ var20;
        var34_29[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(XRay.class, (String)XRay.b("j", (int)24565, (long)(4180853295294233981L ^ var20)), "getSelectedBlocks()Lsu/catlean/J05z9;", 0));
        3568589674866546904L ^ var20;
        7567886202887920506L ^ var20;
        var34_29[1] = Reflection.property1(new PropertyReference1Impl(XRay.class, "brutForce", "getBrutForce()Z", 0));
        405520271135530476L ^ var20;
        3478145843604480904L ^ var20;
        var34_29[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(XRay.class, "fast", "getFast()Z", 0));
        3167440317666961759L ^ var20;
        6957088836917053371L ^ var20;
        var34_29[3] = Reflection.property1(new PropertyReference1Impl(XRay.class, "delay", "getDelay()I", 0));
        2654938478121290393L ^ var20;
        1631376954332208740L ^ var20;
        var34_29[4] = Reflection.property1(new PropertyReference1Impl(XRay.class, "radius", "getRadius()I", 0));
        7657207687409520192L ^ var20;
        var34_29[5] = Reflection.property1(new PropertyReference1Impl(XRay.class, (String)XRay.b("j", (int)3394, (long)(8982007790052929481L ^ var20)), "getUp()I", 0));
        5361922700309036786L ^ var20;
        6332870078983123577L ^ var20;
        var34_29[XRay.c("q", (int)22335, (long)(3344798795975637759L ^ var20))] = Reflection.property1(new PropertyReference1Impl(XRay.class, "down", "getDown()I", 0));
        XRay.g = var34_29;
        XRay.s = new XRay(var32_9);
        v18 = XRay.s;
        4918145197379411246L ^ var20;
        var34_29 = new Block[3];
        4676072689766213252L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_ORE, "DIAMOND_ORE");
        4326000909230980418L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Blocks.DEEPSLATE_DIAMOND_ORE, "DEEPSLATE_DIAMOND_ORE");
        7773323366643946344L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Blocks.ANCIENT_DEBRIS, "ANCIENT_DEBRIS");
        XRay.y = SettingFactory.K(v18, var29_6, "blocks", new J05z9((short)var24_2, var25_3, CollectionsKt.mutableListOf(var34_29), (char)var26_4), null, (short)var30_7, null, (char)var31_8, (int)XRay.c("q", (int)5337, (long)(4672570094754658580L ^ var20)), null);
        3451149349642095344L ^ var20;
        XRay.Y = SettingFactory.R(XRay.s, "deobfuscator", false, null, null, (int)XRay.c("q", (int)30836, (long)(5371303669965329850L ^ var20)), var27_5, null);
        5765505012590516412L ^ var20;
        XRay.P = SettingFactory.R(XRay.s, "fast", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 4, var27_5, null);
        2311433313080735262L ^ var20;
        XRay.v = SettingFactory.o(XRay.s, "delay", (int)XRay.c("q", (int)20556, (long)(6889309104980802947L ^ var20)), new IntRange(1, (int)XRay.c("q", (int)29881, (long)(7785722853095217525L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), (int)XRay.c("q", (int)5300, (long)(7601917303601494385L ^ var20)), null);
        882763200678646787L ^ var20;
        XRay.U = SettingFactory.o(XRay.s, "radius", 5, new IntRange(1, (int)XRay.c("q", (int)15213, (long)(4046267859733534379L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), (int)XRay.c("q", (int)5300, (long)(7601917303601494385L ^ var20)), null);
        882763200678646787L ^ var20;
        XRay.R = SettingFactory.o(XRay.s, "radius", 5, new IntRange(1, (int)XRay.c("q", (int)11773, (long)(8349774856156004409L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), (int)XRay.c("q", (int)5300, (long)(7601917303601494385L ^ var20)), null);
        2785388499760360727L ^ var20;
        XRay.W = SettingFactory.o(XRay.s, "down", 5, new IntRange(1, (int)XRay.c("q", (int)18899, (long)(7874347490962482196L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), (int)XRay.c("q", (int)5300, (long)(7601917303601494385L ^ var20)), null);
        XRay.c = new ReflectionUtil84();
        XRay.k = new ArrayList<E>();
        XRay.Q = new Box(BlockPos.ORIGIN);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x513B;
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
                throw new RuntimeException("su/catlean/XRay", exception);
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
            XRay.e[n11] = XRay.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = XRay.a(n10, l10);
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
            throw new RuntimeException("su/catlean/XRay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E6C;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/XRay", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            XRay.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = XRay.b(n10, l10);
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
            throw new RuntimeException("su/catlean/XRay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(XRay.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(XRay.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

