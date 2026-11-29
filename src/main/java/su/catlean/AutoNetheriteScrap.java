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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder58;
import su.catlean.ItemUtil07;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.GuiMove;
import su.catlean.EnumHolder86;
import su.catlean.InteractUtil;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.ServerPlayers;
import su.catlean.EnumHolder135;
import su.catlean.InputManager;
import su.catlean.LambdaFn30;
import su.catlean.BooleanSetting;

public final class AutoNetheriteScrap
extends ModuleBase {
    @NotNull
    public static final AutoNetheriteScrap A;
    static final KProperty[] x;
    @NotNull
    private static final LambdaFn30 T;
    @NotNull
    private static final LambdaFn30 t;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static ReflectionUtil84 O;
    @NotNull
    private static ReflectionUtil84 P;
    private static boolean s;
    @NotNull
    private static List q;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AutoNetheriteScrap(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x67AAA61DB170L;
        super(l11, (String)((Object)AutoNetheriteScrap.b("x", (int)32078, (long)(0x71A9EE53BCC1F62L ^ l10))), CategoryRegistry.Q(), null, 4, null);
    }

    private final Bind U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4C9E330DAEE3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)T.k((short)n10, this, x[0], (short)n11, n12);
    }

    private final Bind f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xC66A4F735EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)t.k((short)n10, this, x[1], (short)n11, n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3DBFA84159BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, x[WatermarkWidget], (short)n11, n12);
    }

    private final boolean v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3CCB7CBF1FB2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n10, this, x[3], (short)n11, n12);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void l(InputEvent inputEvent) {
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        long l10;
        block35: {
            long l11;
            block36: {
                CallSite callSite;
                long l12;
                long l13;
                block33: {
                    block34: {
                        long l14;
                        int n15;
                        int n16;
                        int n17;
                        long l15;
                        block31: {
                            long l16;
                            block32: {
                                long l17;
                                block30: {
                                    InputEvent inputEvent2;
                                    int n18;
                                    int n19;
                                    int n20;
                                    block28: {
                                        long l18 = l10 = b ^ 0x51059F3405EL;
                                        l15 = l18 ^ 0xCD95C92C63EL;
                                        l13 = l18 ^ 0x7B7E47C81C60L;
                                        l16 = l18 ^ 0xB2B087AAD31L;
                                        l11 = l18 ^ 0x37261E8AC1DDL;
                                        long l19 = l18 ^ 0x18A6008883F3L;
                                        n20 = (int)(l19 >>> 48);
                                        n19 = (int)(l19 << 16 >>> 48);
                                        n18 = (int)(l19 << 32 >>> 32);
                                        l12 = l18 ^ 0x5D0F465C73A1L;
                                        long l20 = l18 ^ 0x5B8D075027C6L;
                                        n17 = (int)(l20 >>> 32);
                                        n16 = (int)(l20 << 32 >>> 48);
                                        n15 = (int)(l20 << 48 >>> 48);
                                        l14 = l18 ^ 0x194BDE84E10L;
                                        l17 = l18 ^ 0x54C0CEAF46C2L;
                                        long l21 = l18 ^ 0x595C436A009EL;
                                        n14 = (int)(l21 >>> 48);
                                        n13 = (int)(l21 << 16 >>> 32);
                                        n12 = (int)(l21 << 48 >>> 48);
                                        callSite = ReflectionInterop.a("A", (long)-1149038418021485866L, (long)l10);
                                        try {
                                            block29: {
                                                try {
                                                    try {
                                                        try {
                                                            inputEvent2 = inputEvent;
                                                            if (callSite != null) break block28;
                                                            if (inputEvent2.getKey() == this.U(l13).y()) break block29;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                                        }
                                                        inputEvent2 = inputEvent;
                                                        if (callSite != null) break block28;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                                    }
                                                    if (inputEvent2.getKey() != this.f(l11).y()) return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                                }
                                            }
                                            inputEvent2 = inputEvent;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                        }
                                    }
                                    try {
                                        try {
                                            if (inputEvent2.getAction() == InputEvent.Action.Press && Mc.H((short)((short)n20), (short)((short)n19), (int)n18).currentScreen == null) break block30;
                                            return;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                        }
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                    }
                                }
                                try {
                                    try {
                                        n11 = O.C((int)AutoNetheriteScrap.c("r", (int)21784, (long)(0x6BAFB57882899ECDL ^ l10)), l17);
                                        if (callSite != null) break block31;
                                        if (n11 != 0) break block32;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                    }
                                    ItemUtil07.F(this, n17, n16, ItemUtil07.r(this, (String)((Object)AutoNetheriteScrap.b("x", (int)2878, (long)(0x573B86176999B239L ^ l10))), new Object[0], false, 4, l15, null), false, WatermarkWidget, null, n15);
                                    return;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                }
                            }
                            n11 = this.v(l16);
                        }
                        try {
                            try {
                                try {
                                    if (callSite != null) break block33;
                                    if (n11 == 0) break block34;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                                }
                                if (ServerPlayers.q(ServerPlayers.c, 1.5f, EnumHolder113.DISTANCE, false, false, (int)AutoNetheriteScrap.c("r", (int)11842, (long)(0x14B2A67FD9F56599L ^ l10)), null, l14) != null) break block34;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                            }
                            ItemUtil07.F(this, n17, n16, ItemUtil07.r(this, (String)((Object)AutoNetheriteScrap.b("x", (int)19590, (long)(0x81B77982AF77599L ^ l10))), new Object[0], false, 4, l15, null), false, WatermarkWidget, null, n15);
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                        }
                    }
                    n11 = inputEvent.getKey();
                }
                try {
                    try {
                        n10 = this.U(l13).y();
                        if (callSite != null) break block35;
                        if (n11 != n10) break block36;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                    }
                    this.e(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
                }
            }
            int n10 = inputEvent.getKey();
            n10 = this.f(l11).y();
        }
        try {
            if (n11 != n10) return;
            this.V((char)n14, n13, (short)n12);
            return;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1122045119507483615L, (long)l10);
        }
    }

    @Flow
    private final void u(PlayerUpdateEvent playerUpdateEvent) {
        block25: {
            boolean bl2;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            long l13;
            long l14;
            block23: {
                long l15 = l14 = b ^ 0xEA5DD04B92CL;
                long l16 = l15 ^ 0x1EA5873124DL;
                l13 = l15 ^ 0x1DC625C08EB6L;
                long l17 = l15 ^ 0x519ADC074FE7L;
                n15 = (int)(l17 >>> 48);
                n14 = (int)(l17 << 16 >>> 32);
                n13 = (int)(l17 << 48 >>> 48);
                long l18 = l15 ^ 0xB6C140F2C19L;
                n12 = (int)(l18 >>> 32);
                n11 = (int)(l18 << 32 >>> 56);
                n10 = (int)(l18 << 40 >>> 40);
                l12 = l15 ^ 0x31810E820A52L;
                l11 = l15 ^ 0x4B8609A2D949L;
                l10 = l15 ^ 0x31E299304C99L;
                long l19 = l15 ^ 0x5F754A58BFB0L;
                callSite = ReflectionInterop.a("A", (long)684476843477863332L, (long)l14);
                try {
                    block24: {
                        try {
                            try {
                                try {
                                    bl2 = s;
                                    if (callSite != null) break block23;
                                    if (bl2) break block24;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                                }
                                bl2 = this.m(l16);
                                if (callSite != null) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                            }
                            if (!bl2) break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                        }
                    }
                    bl2 = P.C((int)AutoNetheriteScrap.c("r", (int)25753, (long)(0x122A7454DA95D638L ^ l14)), l19);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                }
            }
            if (bl2) {
                int n16;
                int n17;
                BlockPos blockPos;
                block27: {
                    block28: {
                        int n18;
                        block26: {
                            BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)Mc.f(l12).getEyePos())).up();
                            Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)AutoNetheriteScrap.b("x", (int)30133, (long)(0x35BC84B54982B5DBL ^ l14))));
                            blockPos = blockPos2;
                            try {
                                try {
                                    n18 = Intrinsics.areEqual(Mc.i((char)n15, n14, (short)n13).getBlockState(blockPos.up()).getBlock(), Blocks.OBSIDIAN);
                                    if (callSite != null) break block26;
                                    if (n18 == 0) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                                }
                                n18 = this.I(l11);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                            }
                        }
                        n17 = n18;
                        try {
                            try {
                                n16 = n17;
                                if (callSite != null) break block27;
                                if (n16 != -1) break block28;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                            }
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                        }
                    }
                    n16 = this.K(l10) ? 1 : 0;
                }
                if (n16 == 0) {
                    LambdaFn25 rx2;
                    block29: {
                        LambdaFn25 rx3 = InteractUtil.o(InteractUtil.j, blockPos, n17, EnumHolder122.Strict, n12, EnumHolder86.Normal, EnumHolder135.NONE, 4.0f, 0.0f, (int)AutoNetheriteScrap.c("r", (int)18012, (long)(0x39749BFA6F2674FEL ^ l14)), EnumHolder58.Alternative, null, false, (int)AutoNetheriteScrap.c("r", (int)6819, (long)(0x128009520DA9A80FL ^ l14)), (byte)n11, n10, null);
                        try {
                            rx2 = rx3;
                            if (callSite != null) break block29;
                            if (rx2 == null) break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                        }
                        rx2 = rx3;
                    }
                    LambdaFn25 rx4 = rx2;
                    boolean bl3 = false;
                    try {
                        InputManager.Z.l(l13, rx4);
                        P.a();
                        s = false;
                        if (callSite != null) {
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)657448979637488979L, (long)l14);
                    }
                }
            }
        }
    }

    private final int I(long l10) {
        int n10;
        block4: {
            block5: {
                long l11 = (l10 = b ^ l10) ^ 0x66AEC196526DL;
                SearchInvResult s12 = ItemUtil.I.r(l11, q);
                CallSite callSite = ReflectionInterop.a("A", (long)7008381029884421017L, (long)l10);
                try {
                    try {
                        n10 = s12.y();
                        if (callSite != null) break block4;
                        if (n10 == 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6999366946078467438L, (long)l10);
                    }
                    return s12.I();
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6999366946078467438L, (long)l10);
                }
            }
            n10 = -1;
        }
        return n10;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean K(long l10) {
        int n10;
        block8: {
            long l12 = l10 = b ^ l10;
            l12 = l12 ^ 0x2E846C37B20AL;
            int n11 = (int)(l12 >>> 48);
            int n12 = (int)(l12 << 16 >>> 32);
            int n13 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x4E9FBEB2F7BFL;
            CallSite callSite = ReflectionInterop.a("A", (long)-823385711913044407L, (long)l10);
            BlockPos blockPos = BlockPos.ofFloored((Position)((Position)Mc.f(l13).getEyePos())).up();
            Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)AutoNetheriteScrap.b("x", (int)4904, (long)(0x607B7328FA5E2EB1L ^ l10))));
            BlockPos blockPos2 = blockPos;
            CallSite callSite2 = callSite;
            CallSite callSite3 = AutoNetheriteScrap.c("r", (int)9088, (long)(0x72DE712E33AEECCBL ^ l10));
            block2: while (true) {
                void var10_9;
                reference v42 = var10_9;
                block3: while (v42 < AutoNetheriteScrap.c("r", (int)13006, (long)(0x6ECA852B491E7D88L ^ l10))) {
                    CallSite callSite4;
                    n10 = AutoNetheriteScrap.c("r", (int)32728, (long)(0x17B2FBBC63E83095L ^ l10));
                    if (callSite2 != null) break block8;
                    int n14 = n10;
                    block4: while (true) {
                        int n15 = n14;
                        block5: while (n15 < AutoNetheriteScrap.c("r", (int)13006, (long)(0x6ECA852B491E7D88L ^ l10))) {
                            v42 = AutoNetheriteScrap.c("r", (int)32728, (long)(0x17B2FBBC63E83095L ^ l10));
                            CallSite callSite5 = callSite2;
                            block6: while (callSite5 == null) {
                                for (reference var12_11 = v14691; var12_11 < AutoNetheriteScrap.c("r", (int)13006, (long)(0x6ECA852B491E7D88L ^ l10)); ++var12_11) {
                                    boolean bl2;
                                    block9: {
                                        n15 = q.contains(Mc.i((char)n11, n12, (short)n13).getBlockState(blockPos2.add((int)var10_9, n14, (int)var12_11)).getBlock()) ? 1 : 0;
                                        if (callSite2 != null) continue block5;
                                        try {
                                            callSite5 = callSite2;
                                            if (l10 < 0L) continue block6;
                                            if (callSite5 != null) break block9;
                                            if (n15 == 0) continue;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-796357289701494594L, (long)l10);
                                        }
                                        bl2 = true;
                                    }
                                    return bl2;
                                }
                                ++n14;
                                callSite4 = callSite2;
                                if (l10 <= 0L) continue block2;
                                if (callSite4 == null) continue block4;
                            }
                            continue block3;
                        }
                        break;
                    }
                    {
                        ++var10_9;
                        if (l10 <= 0L) break block2;
                        callSite4 = callSite2;
                        if (callSite4 == null) continue block2;
                        break;
                    }
                }
                break;
            }
            n10 = false;
        }
        return n10 != 0;
    }

    private final void e(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x1860119392EL;
        long l13 = l11 ^ 0x4AAF2C36C24BL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 32);
        int n12 = (int)(l13 << 48 >>> 48);
        this.V((char)n10, n11, (short)n12);
        s = true;
        LambdaFn01.K(LambdaFn01.V, (int)AutoNetheriteScrap.c("r", (int)7861, (long)(0x10756936D07B17BDL ^ l10)), (byte)0, false, AutoNetheriteScrap::w, (int)AutoNetheriteScrap.c("r", (int)13006, (long)(0x6ECAE2731285BBC2L ^ l10)), l12, null);
    }

    private final void V(char c10, int n10, short s10) {
        block13: {
            block11: {
                int n11;
                long l10;
                int n12;
                long l11;
                long l12;
                block12: {
                    SearchInvResult s12;
                    CallSite callSite;
                    long l13;
                    int n13;
                    block9: {
                        int n14;
                        int n15;
                        int n16;
                        block10: {
                            long l14 = l12 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
                            long l15 = l14 ^ 0x4D7FCC5B61CCL;
                            long l16 = l14 ^ 0x759F9C263CAL;
                            n16 = (int)(l16 >>> 32);
                            n15 = (int)(l16 << 32 >>> 48);
                            n14 = (int)(l16 << 48 >>> 48);
                            l11 = l14 ^ 0x2D94E01F42CAL;
                            long l17 = l14 ^ 0xAFE52C208F8L;
                            n12 = (int)(l17 >>> 32);
                            l10 = l17 << 32 >>> 32;
                            long l18 = l14 ^ 0x3FF0D8E349D2L;
                            long l19 = l14 ^ 0x6E071227F5F0L;
                            long l20 = l14 ^ 0x5AF3753A1E64L;
                            n13 = (int)(l20 >>> 48);
                            l13 = l20 << 16 >>> 16;
                            SearchInvResult s13 = ItemUtil.I.J(l15, AutoNetheriteScrap::k);
                            callSite = ReflectionInterop.a("A", (long)4749006249992373052L, (long)l12);
                            try {
                                try {
                                    s12 = s13;
                                    if (callSite != null) break block9;
                                    if (s12.y()) {
                                    }
                                    break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4721925566643635659L, (long)l12);
                                }
                                ItemUtil.I.T(l18, s13.I());
                                EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n13, (int)AutoNetheriteScrap.c("r", (int)18332, (long)(0x3F4373AEE30A3DACL ^ l12)), l13, null);
                                Mc.f(l11).swingHand(Hand.MAIN_HAND);
                                ItemUtil.I.q(l19);
                                O.a();
                                return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4721925566643635659L, (long)l12);
                            }
                        }
                        s12 = ItemUtil.I.q(n16, (short)n15, (char)n14, AutoNetheriteScrap::b);
                    }
                    SearchInvResult s14 = s12;
                    try {
                        try {
                            if (s10 >= 0) break block11;
                            n11 = s14.y();
                            if (callSite != null) break block12;
                            if (n11 == 0) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4721925566643635659L, (long)l12);
                        }
                        GuiMove.t.A(true);
                        EntityUtil17.G(s14.I(), Mc.f(l11).getInventory().getSelectedSlot(), n12, SlotActionType.SWAP, false, (int)AutoNetheriteScrap.c("r", (int)31029, (long)(0x3E461726C8880303L ^ l12)), l10, null);
                        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n13, (int)AutoNetheriteScrap.c("r", (int)13006, (long)(0x6ECAE62017B3C8FDL ^ l12)), l13, null);
                        Mc.f(l11).swingHand(Hand.MAIN_HAND);
                        n11 = s14.I();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4721925566643635659L, (long)l12);
                    }
                }
                EntityUtil17.G(n11, Mc.f(l11).getInventory().getSelectedSlot(), n12, SlotActionType.SWAP, false, (int)AutoNetheriteScrap.c("r", (int)2892, (long)(0x10E654862F7170L ^ l12)), l10, null);
                GuiMove.t.A(false);
            }
            O.a();
        }
    }

    private static final void w() {
        s = false;
    }

    private static final boolean k(ItemStack itemStack) {
        long l10 = b ^ 0xEDA64818EDFL;
        Intrinsics.checkNotNullParameter(itemStack, (String)((Object)AutoNetheriteScrap.b("x", (int)17661, (long)(0x115F01798AB8B372L ^ l10))));
        return Intrinsics.areEqual(itemStack.getItem(), Items.NETHERITE_SCRAP);
    }

    private static final boolean b(ItemStack itemStack) {
        long l10 = b ^ 0x63A4BBDB528AL;
        Intrinsics.checkNotNullParameter(itemStack, (String)((Object)AutoNetheriteScrap.b("x", (int)1759, (long)(0x5DE52AD82B20AD02L ^ l10))));
        return Intrinsics.areEqual(itemStack.getItem(), Items.NETHERITE_SCRAP);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoNetheriteScrap.b = KeyCombiner.a(7262412763636555241L, 5607884324134033586L, MethodHandles.lookup().lookupClass()).a(141501931186584L);
                        EnumHolder135 = var20 = AutoNetheriteScrap.b ^ 23465171969280L;
                        Proxy = EnumHolder135 ^ 119355877785161L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 39730178674444L;
                        var25_4 = (int)(ShaderManager >>> 48);
                        var26_5 = (int)(ShaderManager << 16 >>> 32);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 29405385294528L;
                        var28_7 = (int)(Internal36 >>> 32);
                        var29_8 = (int)(Internal36 << 32 >>> 48);
                        var30_9 = (int)(Internal36 << 48 >>> 48);
                        var31_10 = EnumHolder135 ^ 22316627686612L;
                        AutoNetheriteScrap.e = new HashMap<K, V>(13);
                        var11_11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_12 = 1; var12_12 < 8; ++var12_12) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_12] = (byte)(var20 << var12_12 * 8 >>> 56);
                        }
                        var11_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_13 = new String[24];
                        var16_14 = 0;
                        var15_15 = "\u00fb\u00a4\u00a0\u00cf\u00afF\u00d8\u00c83z\u00aeJ\u00b3\u00ea\u00a2\u00d8\u00d0\u00b2(\u00c4\u0002\u0004\u0095*]I\u001aG\u00b2z\u00a6\u00c4p\u00d7U\u00b0\u00cc\\\u00f39(OR\u00df^H\u00d5k!+[c\u00c0\u00e3W=0\u00d8P\u00003\u0098\u0090\u00ce\u00abD\u00fc\u0090\u009e]\u00ce\u008d\u000b\n\u00ae\u00ee\u00ba\u00ebeM\u00ad\u0010m\u00c6{'`\u00cf\u00e5!\u0002\u009ak]\u0004\"\u0088c(U\u00de\u0016\u00a9=\u00f4z\u00ab7\u0085\u00c9W\u001a\u008f\u00a8\u0000\u00a3\r\u0095\u00be\u0097S\u0000\u00c4\u00e0\u00aa\u0010R ]E\u00ffz\u0017\u008f\u00f1*\u00dd\u00d76 \u00fcJL/\u00d4\u00bb_\u00a5\b7\u0086\u00bf\u001d\u0086\u009d\u0013\u00e2@5 \u0082\u00b1\u00df~1\u00d8\u00d4\u001fo\u00ce\u0087\u0000\u0010\u00ed\u00d2C\u00e2\u000et\u0087\u0087\u00e6\u00ach\u00c8{](\u00fa\u0018\u0019O\u00b7\u00b9`\u000f\u000fV\u0091P3\u00b3\u00d8\u00e8\u0013\u000bl\u00a8[\u0012Y\u00e2\u00c3<\u0018\u000e\u001f\u00a7\u00aa\u0084\u00df\u00b6\u00bb'\t\u00f9\u00cf\u00f9Mp\u00eaf\u00c8Sn\u00b6\u00dbWP E\u0001d*,LOx\u001fN\u0097I}G\u00da\u008c\u0004U[\u00aet\u00a3\u00d6/V\u008fb\u00c1\u0003s\u00b5z \u00e0\u001e#\u00d8\u00aa\u0011\u00c3\u0000]t^\u00a6In\u00e8\u0094\u008f\u00dd\u00e9\u00d6\u0096\u00d7b\u00ea{\u00b7\\\u00b5\u00a2\r\u00c4\u0081\u0018\u008c\u0080\u00cbY\u009a\u00b5\u0089e<\u00e9b\\\u00fd\u00b6\u00ac\u008a\u00c2\u0087\u00c4\u00cd\u0010\u00f7\u00d3\u0080\u0018\u00ad\u001a\u00cf\u00f6\u00d1\u008b\u00d0e\u0010\u0004\u009d\u00e8%\u00c0\u00e9-j\u00df\u00a6\u009c\u008b\u0087\u0012\u00b4\u0010\u00913*L2]\u00b24\u0092\u00fbi\u0001\u00be\u00fcO> \f7]b'\u0016`_\u00e1^\u00de\u00df\u001e\u00ec\u00e8G\u0017\bw\tIr\u00d9C\u0000\u00f6\u00b8\u00d7\u00d9t\t\u00d8@\u00da\u0082\u0018\b\u00ab\u00ea\u0007\u0088[\u00cai)t\u00a2X\u009c\u00e1mD\u00d4PJ\u00ad*-&u\u00cbJ\u00eb\u00cea\u00fb\f\u00b6\u009e;qR\u0081s\u00b2\u00e1i\u00cb-7v{\u00ae\u00bb\u00c6\u0015\u008a*\u00da\u00e8\u00eb\u0017Y\u0012\u008c\u00bfq\u0018'p\u00bf\b\u00f8\t\u00fc;\u00c4b\u00ff\u000b\u008bXf\u00bb\u00b1\u00cf\b\u0084-\u00e86\b \u000f\u0085\u0011\u00a79\u00a5\u0096\u00c0\u00dbT\u00f6\u00ddB\u00ff$_\u00b9\u00fb.\u0018\u00a0\u00c2\u00c86\u00ad8\u00cb\u000e\u00af@\u00a2n\u0018\u0099D\u00b5\u00a8\u0018WG\u00a5C48\u00c6\u00de\u00cbIz\u0086\u00c49\u00favZ\u00c9` \u007f\u00aa\r\u00dd\u00f7\u00c3\u008c6\u008e\u00de\u00ab'\u00f6\u00a4\u00cf\u008e\u00f3\u001a ]\u001c\u001d\u000e\u00e6\u008c\u00bfmGf\u00ac\u0013\u008c\u0018\u00e9,\u0001\u0085\u00fa\u00bfi1\u00a4\u0085Hx\u00a3\u0089;\u008c\u00be\u0013\u009e98M_\u00ad\u00180\u009c\u0090\u00a7it%O\u008f\u00b7\u00cf\u00c3\u00be\u009by\u00e5U\u00ba\u00be\u00fev\u00a5&\u00ef(0F\u00f3r\u00d7X_\u00a6IW5fo\u0019\u00e5\u00ec\u00b0\u00a8\u00ecu\u0093\u00c1\u00a8\u001c\u0089\u00f1\u0093\u0096zAq\u0080$!Q\u00c6\u00a286\u008d";
                        var17_16 = "\u00fb\u00a4\u00a0\u00cf\u00afF\u00d8\u00c83z\u00aeJ\u00b3\u00ea\u00a2\u00d8\u00d0\u00b2(\u00c4\u0002\u0004\u0095*]I\u001aG\u00b2z\u00a6\u00c4p\u00d7U\u00b0\u00cc\\\u00f39(OR\u00df^H\u00d5k!+[c\u00c0\u00e3W=0\u00d8P\u00003\u0098\u0090\u00ce\u00abD\u00fc\u0090\u009e]\u00ce\u008d\u000b\n\u00ae\u00ee\u00ba\u00ebeM\u00ad\u0010m\u00c6{'`\u00cf\u00e5!\u0002\u009ak]\u0004\"\u0088c(U\u00de\u0016\u00a9=\u00f4z\u00ab7\u0085\u00c9W\u001a\u008f\u00a8\u0000\u00a3\r\u0095\u00be\u0097S\u0000\u00c4\u00e0\u00aa\u0010R ]E\u00ffz\u0017\u008f\u00f1*\u00dd\u00d76 \u00fcJL/\u00d4\u00bb_\u00a5\b7\u0086\u00bf\u001d\u0086\u009d\u0013\u00e2@5 \u0082\u00b1\u00df~1\u00d8\u00d4\u001fo\u00ce\u0087\u0000\u0010\u00ed\u00d2C\u00e2\u000et\u0087\u0087\u00e6\u00ach\u00c8{](\u00fa\u0018\u0019O\u00b7\u00b9`\u000f\u000fV\u0091P3\u00b3\u00d8\u00e8\u0013\u000bl\u00a8[\u0012Y\u00e2\u00c3<\u0018\u000e\u001f\u00a7\u00aa\u0084\u00df\u00b6\u00bb'\t\u00f9\u00cf\u00f9Mp\u00eaf\u00c8Sn\u00b6\u00dbWP E\u0001d*,LOx\u001fN\u0097I}G\u00da\u008c\u0004U[\u00aet\u00a3\u00d6/V\u008fb\u00c1\u0003s\u00b5z \u00e0\u001e#\u00d8\u00aa\u0011\u00c3\u0000]t^\u00a6In\u00e8\u0094\u008f\u00dd\u00e9\u00d6\u0096\u00d7b\u00ea{\u00b7\\\u00b5\u00a2\r\u00c4\u0081\u0018\u008c\u0080\u00cbY\u009a\u00b5\u0089e<\u00e9b\\\u00fd\u00b6\u00ac\u008a\u00c2\u0087\u00c4\u00cd\u0010\u00f7\u00d3\u0080\u0018\u00ad\u001a\u00cf\u00f6\u00d1\u008b\u00d0e\u0010\u0004\u009d\u00e8%\u00c0\u00e9-j\u00df\u00a6\u009c\u008b\u0087\u0012\u00b4\u0010\u00913*L2]\u00b24\u0092\u00fbi\u0001\u00be\u00fcO> \f7]b'\u0016`_\u00e1^\u00de\u00df\u001e\u00ec\u00e8G\u0017\bw\tIr\u00d9C\u0000\u00f6\u00b8\u00d7\u00d9t\t\u00d8@\u00da\u0082\u0018\b\u00ab\u00ea\u0007\u0088[\u00cai)t\u00a2X\u009c\u00e1mD\u00d4PJ\u00ad*-&u\u00cbJ\u00eb\u00cea\u00fb\f\u00b6\u009e;qR\u0081s\u00b2\u00e1i\u00cb-7v{\u00ae\u00bb\u00c6\u0015\u008a*\u00da\u00e8\u00eb\u0017Y\u0012\u008c\u00bfq\u0018'p\u00bf\b\u00f8\t\u00fc;\u00c4b\u00ff\u000b\u008bXf\u00bb\u00b1\u00cf\b\u0084-\u00e86\b \u000f\u0085\u0011\u00a79\u00a5\u0096\u00c0\u00dbT\u00f6\u00ddB\u00ff$_\u00b9\u00fb.\u0018\u00a0\u00c2\u00c86\u00ad8\u00cb\u000e\u00af@\u00a2n\u0018\u0099D\u00b5\u00a8\u0018WG\u00a5C48\u00c6\u00de\u00cbIz\u0086\u00c49\u00favZ\u00c9` \u007f\u00aa\r\u00dd\u00f7\u00c3\u008c6\u008e\u00de\u00ab'\u00f6\u00a4\u00cf\u008e\u00f3\u001a ]\u001c\u001d\u000e\u00e6\u008c\u00bfmGf\u00ac\u0013\u008c\u0018\u00e9,\u0001\u0085\u00fa\u00bfi1\u00a4\u0085Hx\u00a3\u0089;\u008c\u00be\u0013\u009e98M_\u00ad\u00180\u009c\u0090\u00a7it%O\u008f\u00b7\u00cf\u00c3\u00be\u009by\u00e5U\u00ba\u00be\u00fev\u00a5&\u00ef(0F\u00f3r\u00d7X_\u00a6IW5fo\u0019\u00e5\u00ec\u00b0\u00a8\u00ecu\u0093\u00c1\u00a8\u001c\u0089\u00f1\u0093\u0096zAq\u0080$!Q\u00c6\u00a286\u008d".length();
                        var14_17 = 40;
                        var13_18 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_18;
                            RenderUtil08 = var15_15.substring(ReflectionUtil157, ReflectionUtil157 + var14_17);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = AutoNetheriteScrap.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            var15_15 = "\u0017\u00c7\u00a7\u00f7\u00e2S\u00fe\u0013\u00e0\u00cc$\u00c9\u00b0C\u0014\u0099\u00f6'-\u00c5\u000e\u000eR\u00b3\u00ed\"\u00f9?\u0097\u00b9\u0088\u0086*\u00e3\u000e\u00c1-\u00c0_!u`\u00a0[/\u001d\u0002E \u00b7\u00ae\u00932\u00d8\u009a\u00b0\u008e\u00bdt\u0015\u00e1\u00ee\u000f~$w\u0098\u00b8G<\u001b-D<\u0007\u001e\u00f6F\u001f\u00b7U";
                            var17_16 = "\u0017\u00c7\u00a7\u00f7\u00e2S\u00fe\u0013\u00e0\u00cc$\u00c9\u00b0C\u0014\u0099\u00f6'-\u00c5\u000e\u000eR\u00b3\u00ed\"\u00f9?\u0097\u00b9\u0088\u0086*\u00e3\u000e\u00c1-\u00c0_!u`\u00a0[/\u001d\u0002E \u00b7\u00ae\u00932\u00d8\u009a\u00b0\u008e\u00bdt\u0015\u00e1\u00ee\u000f~$w\u0098\u00b8G<\u001b-D<\u0007\u001e\u00f6F\u001f\u00b7U".length();
                            var14_17 = 48;
                            var13_18 = -1;
lbl51:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_18;
                                RenderUtil08 = var15_15.substring(v10, v10 + var14_17);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl56:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = AutoNetheriteScrap.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_19 = var11_11.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl68:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoNetheriteScrap.c = var18_13;
                AutoNetheriteScrap.d = new String[24];
                AutoNetheriteScrap.i = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v13 = v13;
                    v13[var1_21] = (byte)(var20 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[15];
                var3_23 = 0;
                var4_24 = "Y\u009e\u00bb\u0082J\u00ad\u00b5\u001c\u00ce\u00a4\u00d5\u00e1\u00da\u00de\u001d\u00e1\u0094i:qJ\u00ab@\u001d\u000f\u00b4\u00f9\u00a9\u0017\u008e#\u00b9\u0019yO\u00b0wl\u00ef\u0095P\u0097\u00b7P\u0019\u0019&\u00c0A1V\u0002\u00bc \u001cb\u00cc\u008b\u00d7[\u00de{\u0014\u00be\u00d2\u00fc9\u0089\u0093:\u009e\u001c5\u0006z\u001b/[\u00ef\u00c1\u008f\u00a0\u00d6\u00fc\u009d^p\u00cfHS\u00b3\u00d2@\u00c9\u00ea(\u00c9\u00d2\u00cb`~%K\u0098";
                var5_25 = "Y\u009e\u00bb\u0082J\u00ad\u00b5\u001c\u00ce\u00a4\u00d5\u00e1\u00da\u00de\u001d\u00e1\u0094i:qJ\u00ab@\u001d\u000f\u00b4\u00f9\u00a9\u0017\u008e#\u00b9\u0019yO\u00b0wl\u00ef\u0095P\u0097\u00b7P\u0019\u0019&\u00c0A1V\u0002\u00bc \u001cb\u00cc\u008b\u00d7[\u00de{\u0014\u00be\u00d2\u00fc9\u0089\u0093:\u009e\u001c5\u0006z\u001b/[\u00ef\u00c1\u008f\u00a0\u00d6\u00fc\u009d^p\u00cfHS\u00b3\u00d2@\u00c9\u00ea(\u00c9\u00d2\u00cb`~%K\u0098".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v14 = var6_22;
                    v15 = var3_23++;
                    v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "\u00bb`nm\u0007\u001f/\u00cb\u0096\u00b4\u00fe\u00d0>\u00cf\u0014\u00df";
                    var5_25 = "\u00bb`nm\u0007\u001f/\u00cb\u0096\u00b4\u00fe\u00d0>\u00cf\u0014\u00df".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v14 = var6_22;
                        v15 = var3_23++;
                        v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl108:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    break block21;
                    break;
                }
            }
            var8_28 = v16;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v18 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl121:
                // 1 sources

                ** continue;
            }
        }
        AutoNetheriteScrap.f = var6_22;
        AutoNetheriteScrap.g = new Integer[15];
        var40_30 = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AutoNetheriteScrap.class, (String)AutoNetheriteScrap.b("x", (int)9472, (long)(3385352624158030170L ^ var20)), (String)AutoNetheriteScrap.b("x", (int)11815, (long)(1316529782496277116L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(AutoNetheriteScrap.class, (String)AutoNetheriteScrap.b("x", (int)12800, (long)(6282556631647858244L ^ var20)), (String)AutoNetheriteScrap.b("x", (int)20395, (long)(688034855149229032L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(AutoNetheriteScrap.class, (String)AutoNetheriteScrap.b("x", (int)21184, (long)(6812072647627001500L ^ var20)), (String)AutoNetheriteScrap.b("x", (int)30286, (long)(2006292151275285019L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(AutoNetheriteScrap.class, (String)AutoNetheriteScrap.b("x", (int)14742, (long)(7159790359717488068L ^ var20)), (String)AutoNetheriteScrap.b("x", (int)20073, (long)(2708694145803833919L ^ var20)), 0))};
        AutoNetheriteScrap.x = var40_30;
        AutoNetheriteScrap.A = new AutoNetheriteScrap((short)var25_4, var26_5, var27_6);
        var33_31 = null;
        var34_32 = AutoNetheriteScrap.c("r", (int)1125, (long)(8730287663716428522L ^ var20));
        var35_33 = null;
        var36_34 = null;
        var37_35 = new Bind(0, var28_7, (char)var29_8, false, (char)var30_9, false, (int)AutoNetheriteScrap.c("r", (int)1807, (long)(5084469731867126158L ^ var20)), null);
        var38_36 = AutoNetheriteScrap.b("x", (int)26791, (long)(1822600589483996391L ^ var20));
        var39_37 = AutoNetheriteScrap.A;
        AutoNetheriteScrap.T = SettingFactory.b(var22Fixall, var39_37, (String)var38_36, (char)var23_2, var37_35, var36_34, var35_33, (int)var34_32, var33_31, (short)var24_3);
        var33_31 = null;
        var34_32 = AutoNetheriteScrap.c("r", (int)11842, (long)(1491454782160453831L ^ var20));
        var35_33 = null;
        var36_34 = null;
        var37_35 = new Bind(0, var28_7, (char)var29_8, false, (char)var30_9, false, (int)AutoNetheriteScrap.c("r", (int)16153, (long)(8882004195167654303L ^ var20)), null);
        var38_36 = AutoNetheriteScrap.b("x", (int)21961, (long)(5884661231112243610L ^ var20));
        var39_37 = AutoNetheriteScrap.A;
        AutoNetheriteScrap.t = SettingFactory.b(var22Fixall, var39_37, (String)var38_36, (char)var23_2, var37_35, var36_34, var35_33, (int)var34_32, var33_31, (short)var24_3);
        AutoNetheriteScrap.C = SettingFactory.R(AutoNetheriteScrap.A, (String)AutoNetheriteScrap.b("x", (int)1390, (long)(7137750362076289321L ^ var20)), true, null, null, (int)AutoNetheriteScrap.c("r", (int)11842, (long)(1491454782160453831L ^ var20)), var31_10, null);
        AutoNetheriteScrap.B = SettingFactory.R(AutoNetheriteScrap.A, (String)AutoNetheriteScrap.b("x", (int)30504, (long)(2176392077109521262L ^ var20)), false, null, null, (int)AutoNetheriteScrap.c("r", (int)11842, (long)(1491454782160453831L ^ var20)), var31_10, null);
        AutoNetheriteScrap.O = new ReflectionUtil84();
        AutoNetheriteScrap.P = new ReflectionUtil84();
        var40_30 = new Block[5];
        Intrinsics.checkNotNullExpressionValue(Blocks.COAL_BLOCK, (String)AutoNetheriteScrap.b("x", (int)30528, (long)(2393220320934980382L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_ORE, (String)AutoNetheriteScrap.b("x", (int)20452, (long)(681518251982083001L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_BLOCK, (String)AutoNetheriteScrap.b("x", (int)3073, (long)(5509812038370136132L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.EMERALD_ORE, (String)AutoNetheriteScrap.b("x", (int)2409, (long)(8986784085268469046L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.ANCIENT_DEBRIS, (String)AutoNetheriteScrap.b("x", (int)31676, (long)(8170175303737075693L ^ var20)));
        AutoNetheriteScrap.q = CollectionsKt.listOf(var40_30);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4821;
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
                throw new RuntimeException("su/catlean/AutoNetheriteScrap", exception);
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
            AutoNetheriteScrap.d[n11] = AutoNetheriteScrap.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoNetheriteScrap.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoNetheriteScrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3AF2;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/AutoNetheriteScrap", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoNetheriteScrap.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoNetheriteScrap.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoNetheriteScrap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoNetheriteScrap.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoNetheriteScrap.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

