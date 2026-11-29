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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.Notifications;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder17;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.EnumHolder47;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.EnumHolder76;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ElytraRecast;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder137;
import su.catlean.EnumHolder145;
import su.catlean.LambdaFn30;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class ElytraSwap
extends ModuleBase {
    @NotNull
    public static final ElytraSwap P;
    static final KProperty[] W;
    @NotNull
    private static final LambdaFn41 Y;
    @NotNull
    private static final LambdaFn30 e;
    @NotNull
    private static final LambdaFn30 w;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn41 M;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final BooleanSetting b;
    private static boolean o;
    private static boolean X;
    private static int f;
    @NotNull
    private static final Item[] l;
    private static boolean i;
    private static final long c;
    private static final String[] k;
    private static final String[] m;
    private static final Map n;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;

    private ElytraSwap(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x5AFA281622DEL;
        super(l11, (String)((Object)ElytraSwap.b("b", (int)18443, (long)(0x70F2C234FE9E081FL ^ l10))), CategoryRegistry.b(), null, 4, null);
    }

    private final EnumHolder145 C(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1A165C249306L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder145)((Object)Y.k((short)n10, this, W[0], (short)n11, n12));
    }

    private final Bind u(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x74892336BAB0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)e.k((short)n10, this, W[1], (short)n11, n12);
    }

    private final Bind m(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x188F3A94709DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)w.k((short)n10, this, W[WatermarkWidget], (short)n11, n12);
    }

    private final boolean W(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x640FDEE47E34L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, W[3], (short)n11, n12);
    }

    private final EnumHolder17 Y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2F0923953C27L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder17)((Object)d.k((short)n10, this, W[4], (short)n11, n12));
    }

    private final EnumHolder47 L(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2831AAF8F23AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder47)((Object)M.k((short)n10, this, W[5], (short)n11, n12));
    }

    private final EnumHolder76 c(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x53AE953DA598L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder76)((Object)g.k((short)n10, this, W[ElytraSwap.c("n", (int)13642, (long)(0x14B999B8F0C6901CL ^ l10))], (short)n11, n12));
    }

    private final boolean T(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x2147A1EF2F45L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n13, this, W[ElytraSwap.c("n", (int)13718, (long)(0x2258AAA5C9501A10L ^ l10))], (short)n14, n15);
    }

    public final boolean V() {
        return o;
    }

    public final void x(boolean bl2) {
        o = bl2;
    }

    @Override
    public void n(long l10) {
        block6: {
            Object object;
            ElytraSwap tk2;
            int n10;
            long l11;
            block7: {
                block8: {
                    long l12 = l10;
                    long l13 = l12 ^ 0x1206BD8AF164L;
                    long l14 = l12 ^ 0x7F190925D143L;
                    int n11 = (int)(l14 >>> 48);
                    int n12 = (int)(l14 << 16 >>> 48);
                    int n13 = (int)(l14 << 32 >>> 32);
                    long l15 = l12 ^ 0xCA889415F2DL;
                    l11 = l15 >>> 32;
                    n10 = (int)(l15 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-6747717414248349767L, (long)l10);
                    try {
                        try {
                            try {
                                if (Mc.H((short)((short)n11), (short)((short)n12), (int)n13).player == null) break block6;
                                tk2 = this;
                                object = callSite;
                                if (l10 < 0L) break block7;
                                if (object != false) break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6753116151207997190L, (long)l10);
                            }
                            if (tk2.C(l13) != EnumHolder145.ENABLE) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6753116151207997190L, (long)l10);
                        }
                        tk2 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6753116151207997190L, (long)l10);
                    }
                }
                object = true;
            }
            ElytraSwap.C(tk2, (boolean)object, false, WatermarkWidget, l11, n10, null);
        }
    }

    @Flow
    private final void n(PlayerUpdateEvent playerUpdateEvent) {
        block19: {
            int n10;
            block24: {
                block25: {
                    CallSite callSite;
                    long l10;
                    long l11;
                    block23: {
                        long l12;
                        block22: {
                            block20: {
                                block21: {
                                    block18: {
                                        long l13 = l11 = c ^ 0xE4DA71E8452L;
                                        l10 = l13 ^ 0x67A5A3B94D7L;
                                        l12 = l13 ^ 0x6926E85EB57DL;
                                        long l14 = l13 ^ 0x1DFA2BC759CAL;
                                        int n11 = (int)(l14 >>> 32);
                                        int n12 = (int)(l14 << 32 >>> 48);
                                        int n13 = (int)(l14 << 48 >>> 48);
                                        callSite = ReflectionInterop.a("A", (long)-5280894500715861164L, (long)l11);
                                        try {
                                            try {
                                                n10 = this.T(n11, n12, n13);
                                                if (callSite != false) break block18;
                                                if (n10 == 0) break block19;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                                            }
                                            n10 = MovementEngine.v.e();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                                        }
                                    }
                                    try {
                                        try {
                                            if (callSite != false) break block20;
                                            if (n10 <= ElytraSwap.c("n", (int)27136, (long)(0x4C949A5594992F61L ^ l11))) break block21;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                                        }
                                        X = true;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                                    }
                                }
                                n10 = Mc.f(l12).isGliding() ? 1 : 0;
                            }
                            try {
                                if (callSite != false) break block22;
                                if (n10 != 0) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                            }
                            n10 = X ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite != false) break block23;
                                if (n10 == 0) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                            }
                            n10 = Intrinsics.areEqual(Mc.f(l12).getInventory().getStack((int)ElytraSwap.c("n", (int)12440, (long)(0x6ADD54F9D97975E9L ^ l11))).getItem(), Items.ELYTRA) ? 1 : 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != false) break block24;
                            if (n10 == 0) break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                        }
                        this.n(l10, false, true);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5285774544038181865L, (long)l11);
                    }
                }
                n10 = 0;
            }
            X = n10;
        }
    }

    @Flow
    private final void s(AfterSendPacket afterSendPacket) {
        block19: {
            boolean bl2;
            block22: {
                block21: {
                    ElytraSwap tk2;
                    CallSite callSite;
                    long l10;
                    long l11;
                    long l12;
                    block20: {
                        Packet<?> packet;
                        long l13;
                        block18: {
                            long l14 = l12 = c ^ 0x552C074895F6L;
                            l11 = l14 ^ 0x2E92A6C89EC5L;
                            l13 = l14 ^ 0x7DCA765AF42DL;
                            l10 = l14 ^ 0x3D3F49A191FL;
                            callSite = ReflectionInterop.a("A", (long)-6408018569332622608L, (long)l12);
                            try {
                                try {
                                    packet = afterSendPacket.getPacket();
                                    if (callSite != false) break block18;
                                    if (!(packet instanceof ClientCommandC2SPacket)) break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                                }
                                packet = afterSendPacket.getPacket();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (((ClientCommandC2SPacket)packet).getMode() != ClientCommandC2SPacket.Mode.START_FALL_FLYING) break block19;
                                    tk2 = this;
                                    if (callSite != false) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                                }
                                if (tk2.C(l13) != EnumHolder145.BIND) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                            }
                            tk2 = this;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    bl2 = tk2.W(l10);
                                    if (callSite != false) break block22;
                                    if (!bl2) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                                }
                                bl2 = o;
                                if (callSite != false) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                            }
                            if (bl2) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                        }
                        this.b(l11);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6412717473491364429L, (long)l12);
                    }
                }
                bl2 = false;
            }
            o = bl2;
        }
    }

    @Flow
    private final void n(InputEvent inputEvent) {
        block23: {
            int n10;
            long l10;
            long l11;
            block28: {
                int n11;
                long l12;
                block27: {
                    CallSite callSite;
                    long l13;
                    block25: {
                        block26: {
                            InputEvent inputEvent2;
                            int n12;
                            long l14;
                            long l15;
                            block24: {
                                long l16 = l11 = c ^ 0x6226FA97D7CCL;
                                l13 = l16 ^ 0x4859ED35558CL;
                                l10 = l16 ^ 0x19985B17DCFFL;
                                long l17 = l16 ^ 0x4AC08B85B617L;
                                l12 = l16 ^ 0x54DB5D7E6E3L;
                                long l18 = l16 ^ 0x27DF3F2A9630L;
                                int n13 = (int)(l18 >>> 48);
                                int n14 = (int)(l18 << 16 >>> 48);
                                int n15 = (int)(l18 << 32 >>> 32);
                                l15 = l16 ^ 0x245FF4979FA1L;
                                long l19 = l16 ^ 0x546EBF4E185EL;
                                l14 = l19 >>> 32;
                                n12 = (int)(l19 << 32 >>> 32);
                                callSite = ReflectionInterop.a("A", (long)-1934276227119630134L, (long)l11);
                                try {
                                    try {
                                        try {
                                            try {
                                                if (this.C(l17) != EnumHolder145.BIND || Mc.H((short)((short)n13), (short)((short)n14), (int)n15).currentScreen != null) break block23;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                                            }
                                            inputEvent2 = inputEvent;
                                            if (callSite != false) break block24;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                                        }
                                        if (inputEvent2.getAction() != InputEvent.Action.Press) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                                    }
                                    inputEvent2 = inputEvent;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                                }
                            }
                            try {
                                try {
                                    n10 = inputEvent2.getKey();
                                    n11 = this.u(l15).y();
                                    if (callSite != false) break block25;
                                    if (n10 != n11) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                                }
                                ElytraSwap.C(this, false, false, WatermarkWidget, l14, n12, null);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                            }
                        }
                        n10 = this.m(l13).y();
                        n11 = -1;
                    }
                    try {
                        try {
                            try {
                                if (callSite != false) break block27;
                                if (n10 == n11) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                            }
                            n10 = inputEvent.getKey();
                            if (callSite != false) break block28;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                        }
                        n11 = this.m(l13).y();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                    }
                }
                try {
                    if (n10 != n11) break block23;
                    n10 = Mc.f(l12).isGliding() ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
                }
            }
            try {
                if (n10 != 0) {
                    this.b(l10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1928872810818300023L, (long)l11);
            }
        }
    }

    private final void b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2227BF3601E2L;
        LambdaFn01.K(LambdaFn01.V, 0, (byte)ElytraSwap.c("n", (int)2804, (long)(0x66E207B0CA0473D5L ^ l10)), false, ElytraSwap::R, 5, l11, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int H(long l10) {
        int n10;
        long l11 = (l10 = c ^ l10) ^ 0x38127E037589L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        Item[] itemArray = l;
        int n14 = 0;
        int n15 = itemArray.length;
        CallSite callSite = ReflectionInterop.a("A", (long)-5835128338749018938L, (long)l10);
        block6: while (true) {
            CallSite callSite2;
            if (n14 >= n15) return -1;
            Item item = itemArray[n14];
            Item[] itemArray2 = new Item[]{item};
            SearchInvResult s12 = ItemUtil.I.Q(n11, (short)n12, itemArray2, n13);
            try {
                try {
                    try {
                        callSite2 = callSite;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5832656813512041028L, (long)l10);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5832656813512041028L, (long)l10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5832656813512041028L, (long)l10);
            }
            do {
                if (l10 >= 0L) {
                    if (callSite2 != false) {
                        int n16 = s12.y() ? 1 : 0;
                        if (callSite == false) return n16;
                        if (n16 != 0) {
                            return s12.I();
                        }
                        ++n14;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) continue block6;
                n10 = 5;
            } while (l10 < 0L);
            break;
        }
        ReflectionInterop.a("A", (Object)new int[n10], (long)-5768963766424671157L, (long)l10);
        return -1;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final int G(long var1Fixall) {
        EnumHolder135 = var1Fixall = ElytraSwap.c ^ var1Fixall;
        Proxy = EnumHolder135 ^ 136523045156741L;
        var3_2 = (int)(Proxy >>> 48);
        var4_3 = (int)(Proxy << 16 >>> 48);
        var5_4 = (int)(Proxy << 32 >>> 32);
        ShaderManager = EnumHolder135 ^ 55804956403418L;
        var6_5 = (int)(ShaderManager >>> 32);
        var7_6 = ShaderManager << 32 >>> 32;
        var10_7 = -1;
        var11_8 = -1;
        var12_9 = 0;
        var9_10 = ReflectionInterop.a("A", (long)4937448939594204998L, (long)var1Fixall);
        while (var12_9 < ElytraSwap.c("n", (int)10210, (long)(8607541031987515558L ^ var1Fixall))) {
            block38: {
                block32: {
                    block33: {
                        block39: {
                            block41: {
                                block40: {
                                    block36: {
                                        block35: {
                                            block34: {
                                                block31: {
                                                    block30: {
                                                        try {
                                                            try {
                                                                if (var1Fixall <= 0L) break block30;
                                                                Internal36 = (short)var3_2;
lbl21:
                                                                // WatermarkWidget sources

                                                                while (true) {
                                                                    ReflectionUtil156 = Mc.H((short)Internal36, (short)((short)var4_3), (int)var5_4).player;
                                                                    if (ReflectionUtil156 == null || (ReflectionUtil156 = ReflectionUtil156.getInventory()) == null) break block30;
                                                                    break;
                                                                }
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)4939920546469164604L, (long)var1Fixall);
                                                            }
                                                            EnumHolder137 = ReflectionUtil156.getStack(var12_9);
                                                            break block31;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)4939920546469164604L, (long)var1Fixall);
                                                        }
                                                    }
                                                    EnumHolder137 = null;
                                                }
                                                var13_11 = EnumHolder137;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var9_10 == false) break block32;
                                                                if (var13_11 == null) break block33;
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)4939920546469164604L, (long)var1Fixall);
                                                            }
                                                            ItemUtil10 = Intrinsics.areEqual(var13_11.getItem(), Items.ELYTRA);
                                                            v10 = var9_10;
                                                            if (var1Fixall > 0L) {
                                                                if (v10 == false) break block34;
                                                            }
                                                            ** GOTO lbl63
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw ReflectionInterop.a("A", (Object)v11, (long)4939920546469164604L, (long)var1Fixall);
                                                        }
                                                        if (ItemUtil10 == 0) break block33;
                                                    }
                                                    catch (NumberFormatException v12) {
                                                        throw ReflectionInterop.a("A", (Object)v12, (long)4939920546469164604L, (long)var1Fixall);
                                                    }
                                                    ItemUtil10 = ElytraRecast.N.O(var6_5, var7_6, var13_11);
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw ReflectionInterop.a("A", (Object)v13, (long)4939920546469164604L, (long)var1Fixall);
                                                }
                                            }
                                            try {
                                                v10 = var9_10;
lbl63:
                                                // WatermarkWidget sources

                                                if (v10 == false) break block35;
                                                if (ItemUtil10 == 0) break block33;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw ReflectionInterop.a("A", (Object)v14, (long)4939920546469164604L, (long)var1Fixall);
                                            }
                                            ItemUtil10 = 0;
                                        }
                                        var14_12 = ItemUtil10;
                                        Intrinsics.checkNotNullExpressionValue(EnchantmentHelper.getEnchantments((ItemStack)var13_11), (String)ElytraSwap.b("b", (int)128, (long)(1697526689930558530L ^ var1Fixall)));
                                        v15 = var15_13.getEnchantments();
                                        Intrinsics.checkNotNullExpressionValue(v15, (String)ElytraSwap.b("b", (int)12335, (long)(7460339101591768293L ^ var1Fixall)));
                                        var16_14 = v15;
                                        var17_15 = false;
                                        for (T var19_17 : var16_14) {
                                            block37: {
                                                var20_18 = (RegistryEntry)var19_17;
                                                var21_19 = false;
                                                try {
                                                    try {
                                                        v16 = var9_10;
                                                        if (var1Fixall >= 0L) {
                                                            if (v16 == false) break block36;
                                                            if (var9_10 == false) break block37;
                                                        }
                                                        ** GOTO lbl106
                                                    }
                                                    catch (NumberFormatException v17) {
                                                        throw ReflectionInterop.a("A", (Object)v17, (long)4939920546469164604L, (long)var1Fixall);
                                                    }
                                                    v18 = var20_18;
                                                    if (v18 == null) break block37;
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw ReflectionInterop.a("A", (Object)v19, (long)4939920546469164604L, (long)var1Fixall);
                                                }
                                                var22_20 = v18;
                                                var23_21 = false;
                                                var14_12 += var15_13.getLevel(var22_20);
                                            }
                                            if (var9_10 != false) continue;
                                            break;
                                        }
                                        if (var1Fixall > 0L) {
                                            // empty if block
                                        }
                                    }
                                    try {
                                        v16 = var9_10;
lbl106:
                                        // WatermarkWidget sources

                                        if (var1Fixall < 0L) break block38;
                                        if (v16 == false) break block32;
                                        if (var14_12 <= var11_8) break block33;
                                    }
                                    catch (NumberFormatException v20) {
                                        throw ReflectionInterop.a("A", (Object)v20, (long)4939920546469164604L, (long)var1Fixall);
                                    }
                                    var11_8 = var14_12;
                                    try {
                                        try {
                                            v21 = var12_9;
                                            if (var1Fixall < 0L) break block39;
                                            v22 = ElytraSwap.c("n", (int)7901, (long)(7623519790007888260L ^ var1Fixall));
                                            if (var9_10 == false) break block40;
                                            if (v21 >= v22) break block41;
                                        }
                                        catch (NumberFormatException v23) {
                                            throw ReflectionInterop.a("A", (Object)v23, (long)4939920546469164604L, (long)var1Fixall);
                                        }
                                        v24 = var12_9;
                                        v22 = ElytraSwap.c("n", (int)14134, (long)(1834179877061329013L ^ var1Fixall));
                                    }
                                    catch (NumberFormatException v25) {
                                        throw ReflectionInterop.a("A", (Object)v25, (long)4939920546469164604L, (long)var1Fixall);
                                    }
                                }
                                v21 = v24 + v22;
                                break block39;
                            }
                            v21 = var12_9;
                        }
                        var10_7 = v21;
                    }
                    ++var12_9;
                }
                v16 = var9_10;
            }
            if (v16 != false) continue;
        }
        Internal36 = var10_7;
        ** while (var1Fixall <= 0L)
lbl143:
        // 1 sources

        return Internal36;
    }

    private final void n(long l10, boolean bl2, boolean bl3) {
        long l11 = (l10 = c ^ l10) ^ 0x51AEE3931A54L;
        LambdaFn01.K(LambdaFn01.V, 0, (byte)ElytraSwap.c("n", (int)26628, (long)(0x23D44559F7A80A90L ^ l10)), false, () -> ElytraSwap.V(bl2, bl3), 5, l11, null);
    }

    /*
     * WARNING - void declaration
     */
    static void C(ElytraSwap tk2, boolean bl2, boolean bl3, int n10, long l10, int n11, Object object) {
        block8: {
            boolean bl4;
            void var8_8;
            block10: {
                block9: {
                    boolean bl5;
                    CallSite callSite;
                    void var10_9;
                    block7: {
                        boolean bl6;
                        block6: {
                            void var6_6;
                            void var4_5;
                            var8_8 = (var4_5 << 32 | (long)var6_6 << 32 >>> 32) ^ c;
                            var10_9 = var8_8 ^ 0x28CC0D3AEC32L;
                            callSite = ReflectionInterop.a("A", (long)-3581682706463142520L, (long)var8_8);
                            try {
                                void var3_4;
                                bl6 = var3_4 & WatermarkWidget;
                                if (callSite == false) break block6;
                                if (!bl6) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3584857912204575502L, (long)var8_8);
                            }
                            bl6 = false;
                        }
                        bl5 = bl6;
                    }
                    try {
                        try {
                            tk2.n((long)var10_9, bl2, bl5);
                            if (ReflectionInterop.a("A", (long)-3583231131917825233L, (long)var8_8) != null) break block8;
                            if (callSite == false) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3584857912204575502L, (long)var8_8);
                        }
                        bl4 = false;
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3584857912204575502L, (long)var8_8);
                    }
                }
                bl4 = true;
            }
            ReflectionInterop.a("A", (boolean)bl4, (long)-3589695383548529689L, (long)var8_8);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void W(long var1Fixall, int var3_2, boolean var4_3) {
        block42: {
            block43: {
                block41: {
                    block39: {
                        block34: {
                            block33: {
                                block35: {
                                    block32: {
                                        EnumHolder135 = var1Fixall = ElytraSwap.c ^ var1Fixall;
                                        var5_4 = EnumHolder135 ^ 39431896608731L;
                                        var7_5 = EnumHolder135 ^ 103861918277139L;
                                        var9_6 = EnumHolder135 ^ 123018603668437L;
                                        Proxy = EnumHolder135 ^ 48720303716241L;
                                        var11_7 = (int)(Proxy >>> 32);
                                        var12_8 = Proxy << 32 >>> 32;
                                        ShaderManager = EnumHolder135 ^ 133163554952225L;
                                        var14_9 = (int)(ShaderManager >>> 32);
                                        var15_10 = ShaderManager << 32 >>> 32;
                                        Internal36 = EnumHolder135 ^ 11368373592404L;
                                        var17_11 = (int)(Internal36 >>> 48);
                                        var18_12 = (int)(Internal36 << 16 >>> 32);
                                        var19_13 = (int)(Internal36 << 48 >>> 48);
                                        var20_14 = EnumHolder135 ^ 97048207947897L;
                                        var22_15 = EnumHolder135 ^ 47089871064119L;
                                        var24_16 = ReflectionInterop.a("A", (long)-7072822681994510278L, (long)var1Fixall);
                                        try {
                                            try {
                                                try {
                                                    ReflectionUtil156 /* !! */  = ElytraSwap.c("n", (int)14134, (long)(1834179112444811568L ^ var1Fixall));
                                                    EnumHolder136 /* !! */  = var3_2;
                                                    if (var24_16 != false) break block32;
                                                    if (ReflectionUtil156 /* !! */  > EnumHolder136 /* !! */ ) break block33;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-7076527899164184711L, (long)var1Fixall);
                                                }
                                                ReflectionUtil156 /* !! */  = (CallSite)var3_2;
                                                if (var24_16 != false) break block34;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-7076527899164184711L, (long)var1Fixall);
                                            }
                                            EnumHolder136 /* !! */  = (int)ElytraSwap.c("n", (int)29673, (long)(5930673678123212256L ^ var1Fixall));
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-7076527899164184711L, (long)var1Fixall);
                                        }
                                    }
                                    try {
                                        if (ReflectionUtil156 /* !! */  >= EnumHolder136 /* !! */ ) break block35;
                                        ReflectionUtil156 /* !! */  = (CallSite)true;
                                        break block34;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-7076527899164184711L, (long)var1Fixall);
                                    }
                                }
                                ReflectionUtil156 /* !! */  = (CallSite)false;
                                break block34;
                            }
                            ReflectionUtil156 /* !! */  = (CallSite)false;
                        }
                        try {
                            block40: {
                                try {
                                    try {
                                        block36: {
                                            try {
                                                block37: {
                                                    block38: {
                                                        try {
                                                            try {
                                                                if (ReflectionUtil156 /* !! */  == false) break block36;
                                                                if (var1Fixall < 0L) break block37;
                                                                if (this.c(var20_14) != EnumHolder76.DEFAULT) break block38;
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw ReflectionInterop.a("A", (Object)v10, (long)-7076527899164184711L, (long)var1Fixall);
                                                            }
                                                            EntityUtil17.K((int)ElytraSwap.c("n", (int)13642, (long)(1493461458086091584L ^ var1Fixall)), var3_2 - ElytraSwap.c("n", (int)14134, (long)(1834179112444811568L ^ var1Fixall)), SlotActionType.SWAP, true, var11_7, var12_8);
                                                            v11 /* !! */  = var24_16;
                                                            if (var1Fixall > 0L) {
                                                                if (v11 /* !! */  == false) break block39;
                                                            }
                                                            ** GOTO lbl111
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw ReflectionInterop.a("A", (Object)v12, (long)-7076527899164184711L, (long)var1Fixall);
                                                        }
                                                    }
                                                    ItemUtil.I(ItemUtil.I, var3_2 - ElytraSwap.c("n", (int)14134, (long)(1834179112444811568L ^ var1Fixall)), 0, WatermarkWidget, var22_15, null);
                                                }
                                                v11 /* !! */  = var24_16;
                                                if (var1Fixall >= 0L) {
                                                    if (v11 /* !! */  == false) break block39;
                                                }
                                                ** GOTO lbl111
                                            }
                                            catch (NumberFormatException v13) {
                                                throw ReflectionInterop.a("A", (Object)v13, (long)-7076527899164184711L, (long)var1Fixall);
                                            }
                                        }
                                        if (var1Fixall <= 0L) break block39;
                                        if (this.L(var5_4) != EnumHolder47.DEFAULT) break block40;
                                    }
                                    catch (NumberFormatException v14) {
                                        throw ReflectionInterop.a("A", (Object)v14, (long)-7076527899164184711L, (long)var1Fixall);
                                    }
                                    EntityUtil17.G(var3_2, 0, var14_9, null, false, (int)ElytraSwap.c("n", (int)29277, (long)(1276764906016939091L ^ var1Fixall)), var15_10, null);
                                    EntityUtil17.G((int)ElytraSwap.c("n", (int)13642, (long)(1493461458086091584L ^ var1Fixall)), 0, var14_9, null, false, (int)ElytraSwap.c("n", (int)15722, (long)(8701255090779968358L ^ var1Fixall)), var15_10, null);
                                    EntityUtil17.G(var3_2, 0, var14_9, null, true, (int)ElytraSwap.c("n", (int)13642, (long)(1493461458086091584L ^ var1Fixall)), var15_10, null);
                                    v11 /* !! */  = var24_16;
                                    if (var1Fixall >= 0L) {
                                        if (v11 /* !! */  == false) break block39;
                                    }
                                    ** GOTO lbl111
                                }
                                catch (NumberFormatException v15) {
                                    throw ReflectionInterop.a("A", (Object)v15, (long)-7076527899164184711L, (long)var1Fixall);
                                }
                            }
                            EntityUtil17.G(var3_2, (int)ElytraSwap.c("n", (int)23365, (long)(555693658167588166L ^ var1Fixall)), var14_9, SlotActionType.SWAP, false, (int)ElytraSwap.c("n", (int)19058, (long)(7547992028818121847L ^ var1Fixall)), var15_10, null);
                            EntityUtil17.G((int)ElytraSwap.c("n", (int)13642, (long)(1493461458086091584L ^ var1Fixall)), (int)ElytraSwap.c("n", (int)23365, (long)(555693658167588166L ^ var1Fixall)), var14_9, SlotActionType.SWAP, false, (int)ElytraSwap.c("n", (int)19058, (long)(7547992028818121847L ^ var1Fixall)), var15_10, null);
                            EntityUtil17.K(var3_2, (int)ElytraSwap.c("n", (int)23365, (long)(555693658167588166L ^ var1Fixall)), SlotActionType.SWAP, true, var11_7, var12_8);
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)-7076527899164184711L, (long)var1Fixall);
                        }
                    }
                    try {
                        try {
                            v11 /* !! */  = (CallSite)var4_3;
lbl111:
                            // 4 sources

                            v17 = var24_16;
                            if (var1Fixall >= 0L) {
                                if (v17 != false) break block41;
                                if (v11 /* !! */  == false) break block42;
                            }
                            ** GOTO lbl127
                        }
                        catch (NumberFormatException v18) {
                            throw ReflectionInterop.a("A", (Object)v18, (long)-7076527899164184711L, (long)var1Fixall);
                        }
                        v11 /* !! */  = (CallSite)this.W(var9_6);
                    }
                    catch (NumberFormatException v19) {
                        throw ReflectionInterop.a("A", (Object)v19, (long)-7076527899164184711L, (long)var1Fixall);
                    }
                }
                try {
                    try {
                        v17 = var24_16;
lbl127:
                        // WatermarkWidget sources

                        if (v17 != false) break block43;
                        if (v11 /* !! */  == false) break block42;
                    }
                    catch (NumberFormatException v20) {
                        throw ReflectionInterop.a("A", (Object)v20, (long)-7076527899164184711L, (long)var1Fixall);
                    }
                    v11 /* !! */  = (CallSite)Mc.f((long)var7_5).age;
                }
                catch (NumberFormatException v21) {
                    throw ReflectionInterop.a("A", (Object)v21, (long)-7076527899164184711L, (long)var1Fixall);
                }
            }
            ElytraSwap.f = (int)v11 /* !! */ ;
            this.K((short)var17_11, var18_12, (short)var19_13);
        }
    }

    private final void K(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x6AD28A9604B9L;
        LambdaFn01.K(LambdaFn01.V, -1, (byte)ElytraSwap.c("n", (int)26628, (long)(0x23D47E259EAD147DL ^ l10)), false, ElytraSwap::f, 4, l11, null);
    }

    private static final boolean S() {
        boolean bl2;
        long l10 = c ^ 0x1E6A4133C461L;
        long l11 = l10 ^ 0x368C3021A5BAL;
        try {
            bl2 = P.C(l11) == EnumHolder145.BIND;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-678292943687121884L, (long)l10);
        }
        return bl2;
    }

    private static final boolean y() {
        boolean bl2;
        long l10 = c ^ 0x514C5C29A5B3L;
        long l11 = l10 ^ 0x79AA2D3BC468L;
        try {
            bl2 = P.C(l11) == EnumHolder145.BIND;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7546776168033524234L, (long)l10);
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        long l10 = c ^ 0x43951EC889B3L;
        long l11 = l10 ^ 0x6B736FDAE868L;
        try {
            bl2 = P.C(l11) == EnumHolder145.BIND;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4952721720233735690L, (long)l10);
        }
        return bl2;
    }

    private static final boolean U() {
        boolean bl2;
        long l10 = c ^ 0x677AE8F52C5DL;
        long l11 = l10 ^ 0x4F9C99E74D86L;
        try {
            bl2 = P.C(l11) == EnumHolder145.BIND;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2209650284478000152L, (long)l10);
        }
        return bl2;
    }

    private static final boolean h() {
        boolean bl2;
        long l10 = c ^ 0x4DEC2C9913FDL;
        long l11 = l10 ^ 0x650A5D8B7226L;
        try {
            bl2 = P.C(l11) == EnumHolder145.BIND;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2380833753326605240L, (long)l10);
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final void R() {
        block27: {
            block28: {
                block26: {
                    block24: {
                        block25: {
                            block22: {
                                EnumHolder135 = var0 = ElytraSwap.c ^ 105408847579862L;
                                var2Fixall = EnumHolder135 ^ 8320295699261L;
                                var4_2 = EnumHolder135 ^ 62350705736697L;
                                var6_3 = EnumHolder135 ^ 63796786412355L;
                                Proxy = EnumHolder135 ^ 81967562445435L;
                                var8_4 = (int)(Proxy >>> 32);
                                var9_5 = Proxy << 32 >>> 32;
                                var11_6 = EnumHolder135 ^ 53322494220903L;
                                ShaderManager = EnumHolder135 ^ 97910936006431L;
                                var13_7 = (int)(ShaderManager >>> 32);
                                var14_8 = (int)(ShaderManager << 32 >>> 48);
                                var15_9 = (int)(ShaderManager << 48 >>> 48);
                                Internal36 = EnumHolder135 ^ 136377691824806L;
                                var16_10 = (int)(Internal36 >>> 32);
                                var17_11 = (int)(Internal36 << 32 >>> 48);
                                var18_12 = (int)(Internal36 << 48 >>> 48);
                                ReflectionUtil156 = EnumHolder135 ^ 126460954827254L;
                                var19_13 = (int)(ReflectionUtil156 >>> 32);
                                var20_14 = (int)(ReflectionUtil156 << 32 >>> 40);
                                var21_15 = (int)(ReflectionUtil156 << 56 >>> 56);
                                EnumHolder136 = EnumHolder135 ^ 132913085017702L;
                                var22_16 = (int)(EnumHolder136 >>> 48);
                                var23_17 = (int)(EnumHolder136 << 16 >>> 48);
                                var24_18 = (int)(EnumHolder136 << 32 >>> 32);
                                var25_19 = EnumHolder135 ^ 72736987235372L;
                                var27_20 = EnumHolder135 ^ 135406722092227L;
                                EnumHolder137 = EnumHolder135 ^ 87766357501783L;
                                var29_21 = (int)(EnumHolder137 >>> 48);
                                var30_22 = EnumHolder137 << 16 >>> 16;
                                ReflectionUtil157 = ReflectionInterop.a("A", (long)-5174020255614212656L, (long)var0);
                                var34_23 = new Item[1];
                                8106355288975217203L ^ var0;
                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, "FIREWORK_ROCKET");
                                var33_24 = ItemUtil.I.b((Item[])var34_23, var2Fixall);
                                var32_25 = ReflectionUtil157;
                                var35_26 = new Item[1];
                                7418983478522162761L ^ var0;
                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, "FIREWORK_ROCKET");
                                var34_23 = ItemUtil.I.Q(var16_10, (short)var17_11, var35_26, var18_12);
                                try {
                                    block23: {
                                        try {
                                            try {
                                                ItemUtil.I.f(var19_13, var20_14, (byte)var21_15);
                                                RenderUtil08 = var33_24.y();
                                                if (var32_25 != false) break block22;
                                                if (RenderUtil08 == 0) break block23;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5178724379198403949L, (long)var0);
                                            }
                                            var33_24.t(var6_3);
                                            if (var32_25 == false) break block24;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw ReflectionInterop.a("A", (Object)v10, (long)-5178724379198403949L, (long)var0);
                                        }
                                    }
                                    RenderUtil08 = var34_23.y();
                                }
                                catch (NumberFormatException v11) {
                                    throw ReflectionInterop.a("A", (Object)v11, (long)-5178724379198403949L, (long)var0);
                                }
                            }
                            try {
                                try {
                                    if (var32_25 != false) break block25;
                                    if (RenderUtil08 != 0) {
                                    }
                                    ** GOTO lbl88
                                }
                                catch (NumberFormatException v12) {
                                    throw ReflectionInterop.a("A", (Object)v12, (long)-5178724379198403949L, (long)var0);
                                }
                                RenderUtil08 = var34_23.I();
                            }
                            catch (NumberFormatException v13) {
                                throw ReflectionInterop.a("A", (Object)v13, (long)-5178724379198403949L, (long)var0);
                            }
                        }
                        try {
                            EntityUtil17.K(RenderUtil08, Mc.f(var4_2).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var8_4, var9_5);
                            if (var32_25 == false) break block24;
lbl88:
                            // WatermarkWidget sources

                            2002079332240730187L ^ var0;
                            ItemUtil07.F(ElytraSwap.P, var13_7, var14_8, ItemUtil07.P(ElytraSwap.P, (short)var22_16, (short)var23_17, var24_18, "no-fireworks", new Object[0], true), false, WatermarkWidget, null, var15_9);
                            return;
                        }
                        catch (NumberFormatException v14) {
                            throw ReflectionInterop.a("A", (Object)v14, (long)-5178724379198403949L, (long)var0);
                        }
                    }
                    try {
                        try {
                            EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var29_21, (int)ElytraSwap.c("n", (int)13642, (long)(1493419964523183786L ^ var0)), var30_22, null);
                            VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var11_6);
                            if (var32_25 != false) break block26;
                            if (ElytraSwap.P.Y(var25_19) != EnumHolder17.SILENT) break block27;
                        }
                        catch (NumberFormatException v15) {
                            throw ReflectionInterop.a("A", (Object)v15, (long)-5178724379198403949L, (long)var0);
                        }
                        ItemUtil.I.q(var27_20);
                    }
                    catch (NumberFormatException v16) {
                        throw ReflectionInterop.a("A", (Object)v16, (long)-5178724379198403949L, (long)var0);
                    }
                }
                try {
                    try {
                        v17 = var33_24.y();
                        if (var32_25 != false) break block28;
                        if (v17 != 0) break block27;
                    }
                    catch (NumberFormatException v18) {
                        throw ReflectionInterop.a("A", (Object)v18, (long)-5178724379198403949L, (long)var0);
                    }
                    v17 = var34_23.I();
                }
                catch (NumberFormatException v19) {
                    throw ReflectionInterop.a("A", (Object)v19, (long)-5178724379198403949L, (long)var0);
                }
            }
            EntityUtil17.K(v17, Mc.f(var4_2).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var8_4, var9_5);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final void V(boolean var0, boolean var1Fixall) {
        block53: {
            block56: {
                block59: {
                    block60: {
                        block63: {
                            block58: {
                                block57: {
                                    block55: {
                                        block47: {
                                            block48: {
                                                block51: {
                                                    block52: {
                                                        block62: {
                                                            block50: {
                                                                block49: {
                                                                    EnumHolder135 = var2_2 = ElytraSwap.c ^ 54253691863476L;
                                                                    Proxy = EnumHolder135 ^ 136582666446301L;
                                                                    var4_3 = (int)(Proxy >>> 32);
                                                                    var5_4 = (int)(Proxy << 32 >>> 40);
                                                                    var6_5 = (int)(Proxy << 56 >>> 56);
                                                                    var7_6 = EnumHolder135 ^ 33222174917864L;
                                                                    var9_7 = EnumHolder135 ^ 106452738835845L;
                                                                    var11_8 = EnumHolder135 ^ 94818437443739L;
                                                                    ShaderManager = EnumHolder135 ^ 89344016203335L;
                                                                    var13_9 = (int)(ShaderManager >>> 32);
                                                                    var14_10 = (int)(ShaderManager << 32 >>> 48);
                                                                    var15_11 = (int)(ShaderManager << 48 >>> 48);
                                                                    var16_12 = EnumHolder135 ^ 34055503519149L;
                                                                    Internal36 = EnumHolder135 ^ 61045149131901L;
                                                                    var18_13 = (int)(Internal36 >>> 32);
                                                                    var19_14 = (int)(Internal36 << 32 >>> 48);
                                                                    var20_15 = (int)(Internal36 << 48 >>> 48);
                                                                    ReflectionUtil156 = EnumHolder135 ^ 24651935081732L;
                                                                    var21_16 = (int)(ReflectionUtil156 >>> 48);
                                                                    var22_17 = (int)(ReflectionUtil156 << 16 >>> 48);
                                                                    var23_18 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                                    var24_19 = EnumHolder135 ^ 66110968278888L;
                                                                    var26_20 = EnumHolder135 ^ 124534341652670L;
                                                                    var28_21 = ReflectionInterop.a("A", (long)3695308094076432523L, (long)var2_2);
                                                                    try {
                                                                        EnumHolder136 = Intrinsics.areEqual(Mc.f(var11_8).getInventory().getStack((int)ElytraSwap.c("n", (int)23763, (long)(7875885676704767071L ^ var2_2))).getItem(), Items.ELYTRA);
                                                                        if (var28_21 == false) break block47;
                                                                        if (EnumHolder136 != 0) {
                                                                        }
                                                                        ** GOTO lbl124
                                                                    }
                                                                    catch (NumberFormatException EnumHolder137) {
                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)3693821498215875057L, (long)var2_2);
                                                                    }
                                                                    var29_22 = ElytraSwap.P.H(var24_19);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    ReflectionUtil157 = var29_22;
                                                                                    if (var28_21 == false) break block48;
                                                                                    if (ReflectionUtil157 != -1) {
                                                                                    }
                                                                                    ** GOTO lbl98
                                                                                }
                                                                                catch (NumberFormatException RenderUtil08) {
                                                                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)3693821498215875057L, (long)var2_2);
                                                                                }
                                                                                ItemUtil10 = ElytraSwap.P;
                                                                                2923125755573672500L ^ var2_2;
                                                                                v10 = ItemUtil07.r(ElytraSwap.P, "done-chestplate", new Object[0], false, 4, var9_7, null);
                                                                                v11 = EnumHolder137.SUCCESS;
                                                                                v12 = 0;
                                                                                v13 = Mc.f(var11_8).getInventory();
                                                                                v14 = var29_22;
                                                                                v15 = ElytraSwap.c("n", (int)5013, (long)(5662004458233418512L ^ var2_2));
                                                                                if (var28_21 == false) break block49;
                                                                            }
                                                                            catch (NumberFormatException v16) {
                                                                                throw ReflectionInterop.a("A", (Object)v16, (long)3693821498215875057L, (long)var2_2);
                                                                            }
                                                                            if (v14 < v15) break block50;
                                                                        }
                                                                        catch (NumberFormatException v17) {
                                                                            throw ReflectionInterop.a("A", (Object)v17, (long)3693821498215875057L, (long)var2_2);
                                                                        }
                                                                        v14 = var29_22;
                                                                        v15 = ElytraSwap.c("n", (int)14134, (long)(1834188142488352696L ^ var2_2));
                                                                    }
                                                                    catch (NumberFormatException v18) {
                                                                        throw ReflectionInterop.a("A", (Object)v18, (long)3693821498215875057L, (long)var2_2);
                                                                    }
                                                                }
                                                                v19 = v14 - v15;
                                                                break block62;
                                                            }
                                                            v19 = var29_22;
                                                        }
                                                        try {
                                                            try {
                                                                ItemUtil07.i(ItemUtil10, v10, v11, v12, v13.getStack(v19).copy(), 4, var26_20, null);
                                                                ElytraSwap.P.W(var16_12, var29_22, false);
                                                                Notifications.e.v(true);
                                                                if (var28_21 == false) break block51;
                                                                if (!var0) break block52;
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw ReflectionInterop.a("A", (Object)v20, (long)3693821498215875057L, (long)var2_2);
                                                            }
                                                            ElytraSwap.P.l(var4_3, var5_4, (byte)var6_5);
                                                        }
                                                        catch (NumberFormatException v21) {
                                                            throw ReflectionInterop.a("A", (Object)v21, (long)3693821498215875057L, (long)var2_2);
                                                        }
                                                    }
                                                    Notifications.e.v(false);
                                                }
                                                try {
                                                    if (var28_21 != false) break block53;
lbl98:
                                                    // WatermarkWidget sources

                                                    ReflectionUtil157 = (int)var0;
                                                }
                                                catch (NumberFormatException v22) {
                                                    throw ReflectionInterop.a("A", (Object)v22, (long)3693821498215875057L, (long)var2_2);
                                                }
                                            }
                                            try {
                                                try {
                                                    block54: {
                                                        try {
                                                            if (ReflectionUtil157 == 0) break block54;
                                                            8465449132827425604L ^ var2_2;
                                                            ElytraSwap.P.K(var13_9, (char)var14_10, (short)var15_11, ItemUtil07.r(ElytraSwap.P, "no-chestplate", new Object[0], false, 4, var9_7, null));
                                                            if (var28_21 != false) break block53;
                                                        }
                                                        catch (NumberFormatException v23) {
                                                            throw ReflectionInterop.a("A", (Object)v23, (long)3693821498215875057L, (long)var2_2);
                                                        }
                                                    }
                                                    186495728757990914L ^ var2_2;
                                                    ItemUtil07.F(ElytraSwap.P, var18_13, var19_14, ItemUtil07.r(ElytraSwap.P, "no-chestplate", new Object[0], false, 4, var9_7, null), false, WatermarkWidget, null, var20_15);
                                                    if (var28_21 != false) break block53;
                                                }
                                                catch (NumberFormatException v24) {
                                                    throw ReflectionInterop.a("A", (Object)v24, (long)3693821498215875057L, (long)var2_2);
                                                }
lbl124:
                                                // WatermarkWidget sources

                                                EnumHolder136 = var1Fixall;
                                            }
                                            catch (NumberFormatException v25) {
                                                throw ReflectionInterop.a("A", (Object)v25, (long)3693821498215875057L, (long)var2_2);
                                            }
                                        }
                                        try {
                                            try {
                                                if (var28_21 == false) break block55;
                                                if (EnumHolder136 != 0) break block53;
                                            }
                                            catch (NumberFormatException v26) {
                                                throw ReflectionInterop.a("A", (Object)v26, (long)3693821498215875057L, (long)var2_2);
                                            }
                                            EnumHolder136 = ElytraSwap.P.G(var7_6);
                                        }
                                        catch (NumberFormatException v27) {
                                            throw ReflectionInterop.a("A", (Object)v27, (long)3693821498215875057L, (long)var2_2);
                                        }
                                    }
                                    var29_22 = EnumHolder136;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v28 = var29_22;
                                                    if (var28_21 == false) break block56;
                                                    if (v28 != -1) {
                                                    }
                                                    ** GOTO lbl201
                                                }
                                                catch (NumberFormatException v29) {
                                                    throw ReflectionInterop.a("A", (Object)v29, (long)3693821498215875057L, (long)var2_2);
                                                }
                                                v30 = ElytraSwap.P;
                                                7776045563820796495L ^ var2_2;
                                                v31 = ItemUtil07.r(ElytraSwap.P, "done-elytra", new Object[0], false, 4, var9_7, null);
                                                v32 = EnumHolder137.SUCCESS;
                                                v33 = 0;
                                                v34 = Mc.f(var11_8).getInventory();
                                                v35 = var29_22;
                                                v36 = ElytraSwap.c("n", (int)14134, (long)(1834188142488352696L ^ var2_2));
                                                if (var28_21 == false) break block57;
                                            }
                                            catch (NumberFormatException v37) {
                                                throw ReflectionInterop.a("A", (Object)v37, (long)3693821498215875057L, (long)var2_2);
                                            }
                                            if (v35 < v36) break block58;
                                        }
                                        catch (NumberFormatException v38) {
                                            throw ReflectionInterop.a("A", (Object)v38, (long)3693821498215875057L, (long)var2_2);
                                        }
                                        v35 = var29_22;
                                        v36 = ElytraSwap.c("n", (int)14134, (long)(1834188142488352696L ^ var2_2));
                                    }
                                    catch (NumberFormatException v39) {
                                        throw ReflectionInterop.a("A", (Object)v39, (long)3693821498215875057L, (long)var2_2);
                                    }
                                }
                                v40 = v35 - v36;
                                break block63;
                            }
                            v40 = var29_22;
                        }
                        try {
                            try {
                                ItemUtil07.i(v30, v31, v32, v33, v34.getStack(v40).copy(), 4, var26_20, null);
                                ElytraSwap.P.W(var16_12, var29_22, true);
                                Notifications.e.v(true);
                                if (var28_21 == false) break block59;
                                if (!var0) break block60;
                            }
                            catch (NumberFormatException v41) {
                                throw ReflectionInterop.a("A", (Object)v41, (long)3693821498215875057L, (long)var2_2);
                            }
                            ElytraSwap.P.l(var4_3, var5_4, (byte)var6_5);
                        }
                        catch (NumberFormatException v42) {
                            throw ReflectionInterop.a("A", (Object)v42, (long)3693821498215875057L, (long)var2_2);
                        }
                    }
                    Notifications.e.v(false);
                }
                try {
                    if (var28_21 != false) break block53;
lbl201:
                    // WatermarkWidget sources

                    v28 = (int)var0;
                }
                catch (NumberFormatException v43) {
                    throw ReflectionInterop.a("A", (Object)v43, (long)3693821498215875057L, (long)var2_2);
                }
            }
            try {
                block61: {
                    try {
                        if (v28 == 0) break block61;
                        7260409847477468355L ^ var2_2;
                        ElytraSwap.P.K(var13_9, (char)var14_10, (short)var15_11, ItemUtil07.P(ElytraSwap.P, (short)var21_16, (short)var22_17, var23_18, "no-elytra", new Object[0], true));
                        if (var28_21 != false) break block53;
                    }
                    catch (NumberFormatException v44) {
                        throw ReflectionInterop.a("A", (Object)v44, (long)3693821498215875057L, (long)var2_2);
                    }
                }
                8223621562028658917L ^ var2_2;
                ItemUtil07.F(ElytraSwap.P, var18_13, var19_14, ItemUtil07.P(ElytraSwap.P, (short)var21_16, (short)var22_17, var23_18, "no-elytra", new Object[0], true), false, WatermarkWidget, null, var20_15);
            }
            catch (NumberFormatException v45) {
                throw ReflectionInterop.a("A", (Object)v45, (long)3693821498215875057L, (long)var2_2);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final void f() {
        block18: {
            block16: {
                block19: {
                    block20: {
                        EnumHolder135 = var0 = ElytraSwap.c ^ 12922081203915L;
                        var2Fixall = EnumHolder135 ^ 119485575948260L;
                        Proxy = EnumHolder135 ^ 86008560490295L;
                        var4_2 = (int)(Proxy >>> 48);
                        var5_3 = (int)(Proxy << 16 >>> 48);
                        var6_4 = (int)(Proxy << 32 >>> 32);
                        ShaderManager = EnumHolder135 ^ 62170661345443L;
                        var7_5 = (int)(ShaderManager >>> 48);
                        var8_6 = (int)(ShaderManager << 16 >>> 32);
                        var9_7 = (int)(ShaderManager << 48 >>> 48);
                        var10_8 = ReflectionInterop.a("A", (long)7221352356901447668L, (long)var0);
                        try {
                            try {
                                block17: {
                                    try {
                                        try {
                                            try {
                                                Internal36 = Intrinsics.areEqual(Mc.f(var2Fixall).getInventory().getStack((int)ElytraSwap.c("n", (int)12440, (long)(7700400500128655216L ^ var0))).getItem(), Items.ELYTRA);
                                                if (var10_8 == false) break block16;
                                                if (Internal36) {
                                                }
                                                ** GOTO lbl56
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)7222697946227971726L, (long)var0);
                                            }
                                            if (!Mc.f(var2Fixall).isGliding()) break block17;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)7222697946227971726L, (long)var0);
                                        }
                                        Mc.H((short)((short)var4_2), (short)((short)var5_3), (int)var6_4).options.jumpKey.setPressed(false);
                                        if (var10_8 != false) break block18;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)7222697946227971726L, (long)var0);
                                    }
                                }
                                ReflectionUtil157 = Mc.H((short)((short)var4_2), (short)((short)var5_3), (int)var6_4).options.jumpKey;
                                RenderUtil08 = (Mc.f((long)var2Fixall).age - ElytraSwap.f) % WatermarkWidget;
                                if (var10_8 == false) break block19;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)7222697946227971726L, (long)var0);
                            }
                            if (RenderUtil08) break block20;
                        }
                        catch (NumberFormatException v10) {
                            throw ReflectionInterop.a("A", (Object)v10, (long)7222697946227971726L, (long)var0);
                        }
                        RenderUtil08 = true;
                        break block19;
                    }
                    RenderUtil08 = false;
                }
                try {
                    ReflectionUtil157.setPressed(RenderUtil08);
                    ElytraSwap.P.K((short)var7_5, var8_6, (short)var9_7);
                    if (var10_8 != false) break block18;
lbl56:
                    // WatermarkWidget sources

                    Internal36 = Mc.f(var2Fixall).isOnGround();
                }
                catch (NumberFormatException v11) {
                    throw ReflectionInterop.a("A", (Object)v11, (long)7222697946227971726L, (long)var0);
                }
            }
            try {
                if (Internal36) {
                    Mc.H((short)((short)var4_2), (short)((short)var5_3), (int)var6_4).options.jumpKey.setPressed(true);
                    ElytraSwap.P.K((short)var7_5, var8_6, (short)var9_7);
                }
            }
            catch (NumberFormatException v12) {
                throw ReflectionInterop.a("A", (Object)v12, (long)7222697946227971726L, (long)var0);
            }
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
                        ElytraSwap.c = KeyCombiner.a(-8236524162170247877L, 1783591633508757347L, MethodHandles.lookup().lookupClass()).a(137956468931253L);
                        EnumHolder135 = var20 = ElytraSwap.c ^ 134411392238973L;
                        Proxy = EnumHolder135 ^ 100787145432165L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 50137757491436L;
                        var25_4 = (int)(ShaderManager >>> 32);
                        var26_5 = (int)(ShaderManager << 32 >>> 48);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        var28_7 = EnumHolder135 ^ 19099282280715L;
                        Internal36 = EnumHolder135 ^ 129856579894495L;
                        var30_8 = (int)(Internal36 >>> 48);
                        var31_9 = (int)(Internal36 << 16 >>> 32);
                        var32_10 = (int)(Internal36 << 48 >>> 48);
                        var33_11 = EnumHolder135 ^ 38947234797304L;
                        ElytraSwap.n = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)-638936117881312491L, (long)var20);
                        var11_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_13] = (byte)(var20 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_14 = new String[42];
                        var16_15 = 0;
                        var15_16 = "2_A#l!xV'\u008dFX\u00db\u00aa(\u00bc\u00d7\u00b3\u00c4\u009d\u00cf\u0000\u00d7\u0014\u001caj\u00b9xL9aB\u0080\u00c1\u00b7,\u00c3\u0005\u0089\u00a2\u00e0\u0099\u00cc\u00a1@\u008a`F\u00be\u0082\u00db\tH\u00b1\u00d3\u0018\u0088\u00b56\u00a3\u00a9:b8\u0011\u00e7\u00a7\u008bASD8\tyl\u00df\u00a4\u0016z\u00be(1\u0095G\u009f)mI\u0017\u00e5\u001eR\u00c3\u0001k^\u00ef\u0085=\u001d\u0093n\u0013\u0089\u00c1'\u00d6\u00cd\u00e9X\u0085*!F\u00f1\u00c7n\u00e7B]\u008a(\u00db\u0002\u00d8X\u00d3\u00e9\u00af\u00ba_\u0081\u0080r\u0002\u00aed\u00ef\u00cd\u001em\u00af\u0083\u0011\u00a3\u00af\u00c5\u0006h\u00fd\u001b{\u0012\u0005\u0088\u00ef\u00dc9C\u00f6m\u00e0\u0018\u000eJ9/\u00e1y\u009a\u0092|\u008aU\u00d0\u0088\u00b3\u0086\u00ef0o\u0089\u00d5\u00e2\u00c9GO \u00dd7\u008a\u009d\u009ai;\u001b\u00c3\u0098\u00b2\u00ed6\u00a6\u00be\u0016\u000b{\u0017f\u00cd\u009e\u00a6\u00f7\u00c9J\u0010'\u00eb\u009b\u0099F xH\u00e7c\u0083']\u00f2o\u00e1\u0010\u00f4_\u00c4\u00ac\u0099\u00a2\u009f_\u0083\u0012T.\u0085g\u0018\u00b9\u00c5\u00c5k\u00ffS\u0010\u00b6\u00d1\u00c4\u00e0\u0098\u001e\u00f53\u00b2p\u0012\u0006\u00fa\u009d\u00f9\u0092 5\u00f5%\u00a0\u001c\u00f1\u00c5\u008c:\u00e8V\u00f3\u009d\u00ccYg\u00f7D\u008an\u0016\u00ceG\b\u007f\u00ff\u008d\u009d\u00defx! \u00ad\u00cb\u00d8\u0086\u00ae\u009a&\u00aa\u00fd?q[\u00c0Z\u00bb\u00a6t\u0088\u00a9eW\u001f&\u00cb\u00ed\u00023\u0084GNL\u00bd \u0088?t\u00cb\u0004B_\u00b1~?\u0005{\fk\u0005\u00daw\u0082P\u00d5\u001a\u00af\u009e\u0003\u00b9\u001d|\u00ed\u0011\r\\\u00b9 g\u0093[\u00df\u00af\u0013\u00cfzV\u00ef\u00c5\u00e9O\u00d6\u00bfO\u009em\u0087@\u009f\u000bQ0\u00133\u00d7\u00a8\u00cc\u0091\u00e5\u00aa(9Cy\"i\u00e7\u00a5u]:\u001e\u0080\u0085Jb\u0098\u00a5x\u00d7i|]\u00a7\u00d5\u00d2\u0080m\u0010 +d:\f\u00f5+\u00c1z/r\u0092 DId\u00b9\u00f4\u009b\u00c6:\u0017\u00eb\u0001\u0004\u0091\u0099i\u0090u\u00de\u001f&\u00f3\u00ac\u0013\u00a6{m\u00f0\u00d9\u00f0Z\u00d2\u0099 R\u00ae\u00ca\u00e5\u00f47\u0095\u00ded\u00af|\u008b\u000bW\u00d6\u00c3e\u0010\u00e1e \u00c5QK\u0005\u00c74\n\u00bf\u00c6\u00ee\u0093 \u001d\u0097|\u00d7\"\u00ab\u001f\u00f7\u008c\u00c4+\u00e9R}<\u00ea+^n\u0098Xc2\u00ffW'\u00af\u00b3\u00da\u00a3hS(+#\"\u00815\u0080\u0082\u00fe(b\\\u00e6\u0018\u00ca0!\u00e3\u00965\u001cs\u00df\u0090\u00e6\u00c5\u00da\u00d5(\u00f0\u00ef[>\u00b0\u00ca\u0097]\u009d\\\u009d\u009e(uG1b{\u0089V\u0006|\u00e7\u001c\u0015RpU\u00c9\u001f9\u0087jn\u00fd`\u00f1\u00bb\u00b6o\u0006+\u00c0\u00a6\u00ed\u00d0[\u00c0[\u00f5\u00e4\u0093\u00db0\u00a2\u00aep2\u0011\u00bc\u00d7\u00f2C\"\u00ba\u00c4R\u0005@+}\u008b\u00e1\u00a9g\u00d8)\u000b\u009dI+\OBFSTR\f8y\u0019&\u00d86\u00c8\u00f2R9\u00a1\u00d5\u001a\n\u00a0U\u00a1* \u00e4O\u009a-\u00e2\u0014^\u00ce=\u0005d\u0096d\u009f\u0080\u0098\u00e9\u000eA\u00de)\u00ed F\u00a6\u0085MdV\u009c\u00eb \u0018\u00c0\u008a\u0087\u0002\u001a\u00be\u00ef\u00dak\u00a4\u00b6\n|-\u00de#<sG\u0018\f.\u00c0\u00f8(\u0014\by\u00bfrF\u00e4T.\u00c7\u00a8\u00ff9\u008e \u00ad\u0083\u00edl\u00aae\u00e7.\u0083\u00d8\u00df<\u00a9vU\u00f9H\u00f6 \u00be\u00a0\"jNZ0^\u008e\u00c99\u00d2}\u008d\u00ef\u000e\u0002l\u0003\u00ac\u00cc\u00ef+\u0083\u0012V\u00b8\u008a\u00d8\u0090|\u0092\u008d}\u0087\u00c0\u0086\u00bb#E\u00c3\u00f0V\u00eai_\u00c0u\u0010\u00f4Du\u00c6\u00aa\u0011@Y\u008dL<\\=\b[\u00c2\u00b8\u00b5\u0005Z\u00a2]\u00db\u00c1\u00b6\u00a4\u008cc\u000f\u0093\u00cc/$\u00c9r\u00b4)\u00ebc\u00a8\u00ffk\u00c0J+78\u00b4\u0090\u00dc\u0091\u0086\u00ee\u0000\u00beI\u0010\u0099\u00bf\u0005\u000f7L\u0082\u00fd\u00ad\u00af\u00c1\u00f8\u00ff|\u0010D\u008ay\u0086\u0014\u00bb\u00d6\u0019_\u0017M\u008cITT\u00e1(:\u00b5\u00bc5\u00dag\u00b9\u00c4\u001cc\u00b1\u00a6-Uj\u00e3o\u00d7\u007f\u008a\u00f8\u0015\u00c9\u00f7\u00e9\u0015D%u\u00db\u00ab4c\u00e0\u0018\u009e,'\u0018\u000e \u00ed\u00e3\u00e8.\u000e\u00f6\u00bc\u00bd(\u00e8\u008c\u00b4| c\u00c2\u001bN\u00ef\u00fdQ\u00d1\u0002\u00a0\u00f7O}\u0092\u00a2jz\u00df\u0018\u0000w<\u00d7\u001d\u00f3@\u0000\u00d6\u00ae]\f&\u00d2B\u00b9\u00c1\u00bcD\u0086\u00b7\u0089@\u0012 *F\u00e4v\u00e7\u00ef\u00f4\u001b\u009e#\u00e2\u0085\u0018\u00ae\u0085\u00bb\u00e6D\u00a0\u00ef\u00c9\u00e8\b\u007f\rE\u0015=H\u00b6\u00c3:(\u00df\"/\u00cf[*\u00a5<\u00fd\u0002\u00fe\u00f79\u00e2\u00f0\u00ebb\u00e8\u00a0(\u0007k\u00b5 \u0007\u009e\u00ae\u008fm\u00da\u00af\u001a\u00fd_\u00da\u0011\u000f(\u00c2^ \u0088\u00f8\u00bb\u00a0\u00e5\u00cd=\u00fc\u0084\u00c6(\u00c8{%\u00a0\u0095\u008du\u0097?>s%\u008d\u0095\u0004'\u009d\u001eB6p@\u008b\u00da\u0004=\u00f7c\u00ca\u000fL\u0081k\u007f\u00ac\u0098Q\u00fd\u0080\u00df\u00d0m\u0017\u000eFR:\u0082u\u0013x\u0086/\u0080\u008c?z\u0016U\u0084\u00d3\u00d5\u0003\u00ca\u00c2V(uG\u00e3\u0019\u00a0\u00cc\u00b4\u00f8\u00ea\u009f\u009f\u00cb\u0010\\\u00fe(\u0096~T \u00e7\u00af\u0094\u00a7\u0081\u000et\u00cd\u00bd@\u00d2\u00a9x2&\u00c56\u0001\u008b\u008a@jW\u00bb| \u0098\u0098$\u00f4\u008d\u00d30~\u00de\u001ef\u001b5Q\u0016\u00e9e\u00d6\u00e4\u00d0\u00a6\u0082\u0085A\u00cd\u009e\u00cc<0\u00f0\u008c\u00d5<\u00c7o\u00ba\u0002\u00ca\u009f\u00ee\u00a80\u00ac\u0084\u00ee\u008e\u00d33\u0005\u00c4;\u009f\u00d8\u00e8\u009f \u00eb\u001a\u00f9\u00ec\u00d9\u00f4\u009fm\b\u009e\u00ae\u00d0\u00aew\u00ae\u00db\u0004\u0083\u00904\u00baO4D\nT\u00c11\u001b\u00a9\u008f\u00e8\u0018\u00ceo\u000e5\r\u00bf\u00973${t\u0016\u00d00\u00c4C`\u00b1q\t\u00ael\u0099\u0096@!\u00d9\u007f\u00b0\u000b\u001b\u001br\nc1o\u00eb\u00a9i\u00e0S\u00a6\u0016\u00ba@\u00fc\"\u0093h\u00e3K\u00af.K\u0017\u00d9\u00cb\u00cb=c!\u0093\u00bcj\u00f7\u00c4\u00bf\u00fc\u00e9\u0012\u008f\u007f\u00ab^4\f\u0088\u009e\u00a1\u00a9\u00f0\u0087\u00f8Sh\u0094LW \u001a\u00ed\u00eb\u0089$q\u008dAA4\u00d4\u00c7p\u007f\u00a8\u00b2\u00e2\u0016r\u0001$f\u00dd.9\u00bf\u001bm\u00d4@\u00b2\u00b0H\u00ce|\u0003\u00da\u00f2\u00ee\u00b9\u00b5\u00ca\u00dc \u00a5|\u0010\u00ee\u00a0\u009a\u001e\u00cc\u00dc\u00bd\u00d3\u00f5KW\u00d3Q&\u008d\u00ac\u00fd\u0097iT\u008aM#\u00bel>1l\u008c8\u00cfc\u00d6\u00b4z\u00a7l\u001bh\u00ac:K\u009b\u00f9\u00c9\u00b2\u00c09;\u009e\u00e4PB\u0005W\u00a1'* m\u00de2\u00ed\u00d3\u0007\u00f8\u00f8v?\u00e0k\u00f5m\u0014\u00b1\u0090\u00f3\u00d7\u001e\u00ebURD|D\u00cb;\u00cb\u00e9\u0086\u0090";
                        var17_17 = "2_A#l!xV'\u008dFX\u00db\u00aa(\u00bc\u00d7\u00b3\u00c4\u009d\u00cf\u0000\u00d7\u0014\u001caj\u00b9xL9aB\u0080\u00c1\u00b7,\u00c3\u0005\u0089\u00a2\u00e0\u0099\u00cc\u00a1@\u008a`F\u00be\u0082\u00db\tH\u00b1\u00d3\u0018\u0088\u00b56\u00a3\u00a9:b8\u0011\u00e7\u00a7\u008bASD8\tyl\u00df\u00a4\u0016z\u00be(1\u0095G\u009f)mI\u0017\u00e5\u001eR\u00c3\u0001k^\u00ef\u0085=\u001d\u0093n\u0013\u0089\u00c1'\u00d6\u00cd\u00e9X\u0085*!F\u00f1\u00c7n\u00e7B]\u008a(\u00db\u0002\u00d8X\u00d3\u00e9\u00af\u00ba_\u0081\u0080r\u0002\u00aed\u00ef\u00cd\u001em\u00af\u0083\u0011\u00a3\u00af\u00c5\u0006h\u00fd\u001b{\u0012\u0005\u0088\u00ef\u00dc9C\u00f6m\u00e0\u0018\u000eJ9/\u00e1y\u009a\u0092|\u008aU\u00d0\u0088\u00b3\u0086\u00ef0o\u0089\u00d5\u00e2\u00c9GO \u00dd7\u008a\u009d\u009ai;\u001b\u00c3\u0098\u00b2\u00ed6\u00a6\u00be\u0016\u000b{\u0017f\u00cd\u009e\u00a6\u00f7\u00c9J\u0010'\u00eb\u009b\u0099F xH\u00e7c\u0083']\u00f2o\u00e1\u0010\u00f4_\u00c4\u00ac\u0099\u00a2\u009f_\u0083\u0012T.\u0085g\u0018\u00b9\u00c5\u00c5k\u00ffS\u0010\u00b6\u00d1\u00c4\u00e0\u0098\u001e\u00f53\u00b2p\u0012\u0006\u00fa\u009d\u00f9\u0092 5\u00f5%\u00a0\u001c\u00f1\u00c5\u008c:\u00e8V\u00f3\u009d\u00ccYg\u00f7D\u008an\u0016\u00ceG\b\u007f\u00ff\u008d\u009d\u00defx! \u00ad\u00cb\u00d8\u0086\u00ae\u009a&\u00aa\u00fd?q[\u00c0Z\u00bb\u00a6t\u0088\u00a9eW\u001f&\u00cb\u00ed\u00023\u0084GNL\u00bd \u0088?t\u00cb\u0004B_\u00b1~?\u0005{\fk\u0005\u00daw\u0082P\u00d5\u001a\u00af\u009e\u0003\u00b9\u001d|\u00ed\u0011\r\\\u00b9 g\u0093[\u00df\u00af\u0013\u00cfzV\u00ef\u00c5\u00e9O\u00d6\u00bfO\u009em\u0087@\u009f\u000bQ0\u00133\u00d7\u00a8\u00cc\u0091\u00e5\u00aa(9Cy\"i\u00e7\u00a5u]:\u001e\u0080\u0085Jb\u0098\u00a5x\u00d7i|]\u00a7\u00d5\u00d2\u0080m\u0010 +d:\f\u00f5+\u00c1z/r\u0092 DId\u00b9\u00f4\u009b\u00c6:\u0017\u00eb\u0001\u0004\u0091\u0099i\u0090u\u00de\u001f&\u00f3\u00ac\u0013\u00a6{m\u00f0\u00d9\u00f0Z\u00d2\u0099 R\u00ae\u00ca\u00e5\u00f47\u0095\u00ded\u00af|\u008b\u000bW\u00d6\u00c3e\u0010\u00e1e \u00c5QK\u0005\u00c74\n\u00bf\u00c6\u00ee\u0093 \u001d\u0097|\u00d7\"\u00ab\u001f\u00f7\u008c\u00c4+\u00e9R}<\u00ea+^n\u0098Xc2\u00ffW'\u00af\u00b3\u00da\u00a3hS(+#\"\u00815\u0080\u0082\u00fe(b\\\u00e6\u0018\u00ca0!\u00e3\u00965\u001cs\u00df\u0090\u00e6\u00c5\u00da\u00d5(\u00f0\u00ef[>\u00b0\u00ca\u0097]\u009d\\\u009d\u009e(uG1b{\u0089V\u0006|\u00e7\u001c\u0015RpU\u00c9\u001f9\u0087jn\u00fd`\u00f1\u00bb\u00b6o\u0006+\u00c0\u00a6\u00ed\u00d0[\u00c0[\u00f5\u00e4\u0093\u00db0\u00a2\u00aep2\u0011\u00bc\u00d7\u00f2C\"\u00ba\u00c4R\u0005@+}\u008b\u00e1\u00a9g\u00d8)\u000b\u009dI+\OBFSTR\f8y\u0019&\u00d86\u00c8\u00f2R9\u00a1\u00d5\u001a\n\u00a0U\u00a1* \u00e4O\u009a-\u00e2\u0014^\u00ce=\u0005d\u0096d\u009f\u0080\u0098\u00e9\u000eA\u00de)\u00ed F\u00a6\u0085MdV\u009c\u00eb \u0018\u00c0\u008a\u0087\u0002\u001a\u00be\u00ef\u00dak\u00a4\u00b6\n|-\u00de#<sG\u0018\f.\u00c0\u00f8(\u0014\by\u00bfrF\u00e4T.\u00c7\u00a8\u00ff9\u008e \u00ad\u0083\u00edl\u00aae\u00e7.\u0083\u00d8\u00df<\u00a9vU\u00f9H\u00f6 \u00be\u00a0\"jNZ0^\u008e\u00c99\u00d2}\u008d\u00ef\u000e\u0002l\u0003\u00ac\u00cc\u00ef+\u0083\u0012V\u00b8\u008a\u00d8\u0090|\u0092\u008d}\u0087\u00c0\u0086\u00bb#E\u00c3\u00f0V\u00eai_\u00c0u\u0010\u00f4Du\u00c6\u00aa\u0011@Y\u008dL<\\=\b[\u00c2\u00b8\u00b5\u0005Z\u00a2]\u00db\u00c1\u00b6\u00a4\u008cc\u000f\u0093\u00cc/$\u00c9r\u00b4)\u00ebc\u00a8\u00ffk\u00c0J+78\u00b4\u0090\u00dc\u0091\u0086\u00ee\u0000\u00beI\u0010\u0099\u00bf\u0005\u000f7L\u0082\u00fd\u00ad\u00af\u00c1\u00f8\u00ff|\u0010D\u008ay\u0086\u0014\u00bb\u00d6\u0019_\u0017M\u008cITT\u00e1(:\u00b5\u00bc5\u00dag\u00b9\u00c4\u001cc\u00b1\u00a6-Uj\u00e3o\u00d7\u007f\u008a\u00f8\u0015\u00c9\u00f7\u00e9\u0015D%u\u00db\u00ab4c\u00e0\u0018\u009e,'\u0018\u000e \u00ed\u00e3\u00e8.\u000e\u00f6\u00bc\u00bd(\u00e8\u008c\u00b4| c\u00c2\u001bN\u00ef\u00fdQ\u00d1\u0002\u00a0\u00f7O}\u0092\u00a2jz\u00df\u0018\u0000w<\u00d7\u001d\u00f3@\u0000\u00d6\u00ae]\f&\u00d2B\u00b9\u00c1\u00bcD\u0086\u00b7\u0089@\u0012 *F\u00e4v\u00e7\u00ef\u00f4\u001b\u009e#\u00e2\u0085\u0018\u00ae\u0085\u00bb\u00e6D\u00a0\u00ef\u00c9\u00e8\b\u007f\rE\u0015=H\u00b6\u00c3:(\u00df\"/\u00cf[*\u00a5<\u00fd\u0002\u00fe\u00f79\u00e2\u00f0\u00ebb\u00e8\u00a0(\u0007k\u00b5 \u0007\u009e\u00ae\u008fm\u00da\u00af\u001a\u00fd_\u00da\u0011\u000f(\u00c2^ \u0088\u00f8\u00bb\u00a0\u00e5\u00cd=\u00fc\u0084\u00c6(\u00c8{%\u00a0\u0095\u008du\u0097?>s%\u008d\u0095\u0004'\u009d\u001eB6p@\u008b\u00da\u0004=\u00f7c\u00ca\u000fL\u0081k\u007f\u00ac\u0098Q\u00fd\u0080\u00df\u00d0m\u0017\u000eFR:\u0082u\u0013x\u0086/\u0080\u008c?z\u0016U\u0084\u00d3\u00d5\u0003\u00ca\u00c2V(uG\u00e3\u0019\u00a0\u00cc\u00b4\u00f8\u00ea\u009f\u009f\u00cb\u0010\\\u00fe(\u0096~T \u00e7\u00af\u0094\u00a7\u0081\u000et\u00cd\u00bd@\u00d2\u00a9x2&\u00c56\u0001\u008b\u008a@jW\u00bb| \u0098\u0098$\u00f4\u008d\u00d30~\u00de\u001ef\u001b5Q\u0016\u00e9e\u00d6\u00e4\u00d0\u00a6\u0082\u0085A\u00cd\u009e\u00cc<0\u00f0\u008c\u00d5<\u00c7o\u00ba\u0002\u00ca\u009f\u00ee\u00a80\u00ac\u0084\u00ee\u008e\u00d33\u0005\u00c4;\u009f\u00d8\u00e8\u009f \u00eb\u001a\u00f9\u00ec\u00d9\u00f4\u009fm\b\u009e\u00ae\u00d0\u00aew\u00ae\u00db\u0004\u0083\u00904\u00baO4D\nT\u00c11\u001b\u00a9\u008f\u00e8\u0018\u00ceo\u000e5\r\u00bf\u00973${t\u0016\u00d00\u00c4C`\u00b1q\t\u00ael\u0099\u0096@!\u00d9\u007f\u00b0\u000b\u001b\u001br\nc1o\u00eb\u00a9i\u00e0S\u00a6\u0016\u00ba@\u00fc\"\u0093h\u00e3K\u00af.K\u0017\u00d9\u00cb\u00cb=c!\u0093\u00bcj\u00f7\u00c4\u00bf\u00fc\u00e9\u0012\u008f\u007f\u00ab^4\f\u0088\u009e\u00a1\u00a9\u00f0\u0087\u00f8Sh\u0094LW \u001a\u00ed\u00eb\u0089$q\u008dAA4\u00d4\u00c7p\u007f\u00a8\u00b2\u00e2\u0016r\u0001$f\u00dd.9\u00bf\u001bm\u00d4@\u00b2\u00b0H\u00ce|\u0003\u00da\u00f2\u00ee\u00b9\u00b5\u00ca\u00dc \u00a5|\u0010\u00ee\u00a0\u009a\u001e\u00cc\u00dc\u00bd\u00d3\u00f5KW\u00d3Q&\u008d\u00ac\u00fd\u0097iT\u008aM#\u00bel>1l\u008c8\u00cfc\u00d6\u00b4z\u00a7l\u001bh\u00ac:K\u009b\u00f9\u00c9\u00b2\u00c09;\u009e\u00e4PB\u0005W\u00a1'* m\u00de2\u00ed\u00d3\u0007\u00f8\u00f8v?\u00e0k\u00f5m\u0014\u00b1\u0090\u00f3\u00d7\u001e\u00ebURD|D\u00cb;\u00cb\u00e9\u0086\u0090".length();
                        var14_18 = 56;
                        var13_19 = -1;
lbl39:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_19;
                            RenderUtil08 = var15_16.substring(ReflectionUtil157, ReflectionUtil157 + var14_18);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = ElytraSwap.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            var15_16 = " BU\u00de\u00b49O\t\u00e3o\u00f6\u00efj\u0089\u007f\u0093\u0002\u000f\u0013ap\u009e\u001e\u0093\u0014)83\u00fe&6\u0001 \u00f4cq\n\u00a6\u00e92\u0098\u00d5\u00ebw\u00d7\u0013O\u00aa\u0010\"\u008a3\u00c5\u001a\u00cdK\u0089\u00f3\u00c5Q\u00d1\u00c7\u00f3\u00e5\u00cc";
                            var17_17 = " BU\u00de\u00b49O\t\u00e3o\u00f6\u00efj\u0089\u007f\u0093\u0002\u000f\u0013ap\u009e\u001e\u0093\u0014)83\u00fe&6\u0001 \u00f4cq\n\u00a6\u00e92\u0098\u00d5\u00ebw\u00d7\u0013O\u00aa\u0010\"\u008a3\u00c5\u001a\u00cdK\u0089\u00f3\u00c5Q\u00d1\u00c7\u00f3\u00e5\u00cc".length();
                            var14_18 = 32;
                            var13_19 = -1;
lbl53:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_19;
                                RenderUtil08 = var15_16.substring(v10, v10 + var14_18);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl58:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = ElytraSwap.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_20 = var11_12.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl70:
                        // 1 sources

                        ** continue;
                    }
                }
                ElytraSwap.k = var18_14;
                ElytraSwap.m = new String[42];
                ElytraSwap.t = new HashMap<K, V>(13);
                var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                    v13 = v13;
                    v13[var1_22] = (byte)(var20 << var1_22 * 8 >>> 56);
                }
                var0_21.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_23 = new long[20];
                var3_24 = 0;
                var4_25 = "\u0013\u00ee\u0001a\u00d2B8\u00f2Qj\u00da\u0081W\u009e?S\b\u008a'\u00ef\u009ef\u007f\u00b7\u00d4\u00aap\u00a4\u00fe\u0016;\u00a5?\u0012{\u00d7;\u0089X\u0086/[%Y\u00e0\u00fd\u00dac;g\u0019\u00f3G~\u00b55F\u00ac\u00dc#\u00bf\u0003t\u00f0\u00d0\u00e6<\u0018\u00a1i\u00a4b\u00ed]\u00a9\u00f4\u00b8S\u00f2`\u00e8\u0010\u00e4\u00ff\u008bOLs\u00a8\u00a0\u00f8\n\u00d3\u00c59be\u00bf.8mm\u00c8\u00df\u00fa$\u007f\u0013UE\u0096\u00cf\u00b2\u00edY\u00a3\u001d\u00e4\u00f5RH6\u00f6\u00fd\u00ff*\u001do\u00d0o\u00bb\u00b96-\u00db\u001f\u0011\u00cd\u009a~Z\u00ff{\u00cb";
                var5_26 = "\u0013\u00ee\u0001a\u00d2B8\u00f2Qj\u00da\u0081W\u009e?S\b\u008a'\u00ef\u009ef\u007f\u00b7\u00d4\u00aap\u00a4\u00fe\u0016;\u00a5?\u0012{\u00d7;\u0089X\u0086/[%Y\u00e0\u00fd\u00dac;g\u0019\u00f3G~\u00b55F\u00ac\u00dc#\u00bf\u0003t\u00f0\u00d0\u00e6<\u0018\u00a1i\u00a4b\u00ed]\u00a9\u00f4\u00b8S\u00f2`\u00e8\u0010\u00e4\u00ff\u008bOLs\u00a8\u00a0\u00f8\n\u00d3\u00c59be\u00bf.8mm\u00c8\u00df\u00fa$\u007f\u0013UE\u0096\u00cf\u00b2\u00edY\u00a3\u001d\u00e4\u00f5RH6\u00f6\u00fd\u00ff*\u001do\u00d0o\u00bb\u00b96-\u00db\u001f\u0011\u00cd\u009a~Z\u00ff{\u00cb".length();
                var2_27 = 0;
                while (true) {
                    var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                    v14 = var6_23;
                    v15 = var3_24++;
                    v16 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_27 < var5_26) ** continue;
                    var4_25 = "{\u00d0\u00fe7\u00e4\u00e9\u00fa\b\u00e8\u0007\u0007\u00ae\u0006\u00f1\u00fa]";
                    var5_26 = "{\u00d0\u00fe7\u00e4\u00e9\u00fa\b\u00e8\u0007\u0007\u00ae\u0006\u00f1\u00fa]".length();
                    var2_27 = 0;
                    while (true) {
                        var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                        v14 = var6_23;
                        v15 = var3_24++;
                        v16 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_27 < var5_26) ** continue;
                    break block21;
                    break;
                }
            }
            var8_29 = v16;
            var10_30 = var0_21.doFinal(new byte[]{(byte)(var8_29 >>> 56), (byte)(var8_29 >>> 48), (byte)(var8_29 >>> 40), (byte)(var8_29 >>> 32), (byte)(var8_29 >>> 24), (byte)(var8_29 >>> 16), (byte)(var8_29 >>> 8), (byte)var8_29});
            v18 = ((long)var10_30[0] & 255L) << 56 | ((long)var10_30[1] & 255L) << 48 | ((long)var10_30[WatermarkWidget] & 255L) << 40 | ((long)var10_30[3] & 255L) << 32 | ((long)var10_30[4] & 255L) << 24 | ((long)var10_30[5] & 255L) << 16 | ((long)var10_30[6] & 255L) << 8 | (long)var10_30[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl123:
                // 1 sources

                ** continue;
            }
        }
        ElytraSwap.r = var6_23;
        ElytraSwap.s = new Integer[20];
        var42_31 = new KProperty[ElytraSwap.c("n", (int)17514, (long)(7920349841588371497L ^ var20))];
        1770519116598848060L ^ var20;
        2790788015520801713L ^ var20;
        var42_31[0] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "mode", "getMode()Lsu/catlean/EnumHolder145;", 0));
        1299626401275160688L ^ var20;
        5359440158415598286L ^ var20;
        var42_31[1] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "switchButton", "getSwitchButton()Lsu/catlean/Bind;", 0));
        8889006185680757231L ^ var20;
        3025093865593446355L ^ var20;
        var42_31[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "fireWorkButton", "getFireWorkButton()Lsu/catlean/Bind;", 0));
        7051141443955293898L ^ var20;
        2057061094003555626L ^ var20;
        var42_31[3] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "startFireWork", "getStartFireWork()Z", 0));
        65113326049345260L ^ var20;
        883336205055628221L ^ var20;
        var42_31[4] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "fireWorkMode", "getFireWorkMode()Lsu/catlean/EnumHolder17;", 0));
        9137451318602617407L ^ var20;
        4760353262022773845L ^ var20;
        var42_31[5] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "swapMode", "getSwapMode()Lsu/catlean/EnumHolder47;", 0));
        1140672107552035303L ^ var20;
        4073148452114184394L ^ var20;
        var42_31[ElytraSwap.c("n", (int)2578, (long)(3258019910431936083L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "hotBarSwapMode", "getHotBarSwapMode()Lsu/catlean/EnumHolder76;", 0));
        3627523376655785621L ^ var20;
        7307326735046033520L ^ var20;
        var42_31[ElytraSwap.c("n", (int)23365, (long)(555767198286831367L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraSwap.class, "swapOnLand", "getSwapOnLand()Z", 0));
        ElytraSwap.W = var42_31;
        ElytraSwap.P = new ElytraSwap((short)var30_8, var31_9, (char)var32_10);
        6410771959323758608L ^ var20;
        ElytraSwap.Y = SettingFactory.M((ModuleApi)ElytraSwap.P, "mode", EnumHolder145.ENABLE, null, null, (int)ElytraSwap.c("n", (int)13016, (long)(518110122143561351L ^ var20)), null, var28_7);
        696814805915685092L ^ var20;
        var35_32 = null;
        var36_33 = 4;
        var37_34 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)();
        var38_35 = null;
        var39_36 = new Bind(0, var25_4, (char)var26_5, false, (char)var27_6, false, (int)ElytraSwap.c("n", (int)23365, (long)(555767198286831367L ^ var20)), null);
        var40_37 = "switch-button";
        var41_38 = ElytraSwap.P;
        ElytraSwap.e = SettingFactory.b(var22Fixall, var41_38, var40_37, (char)var23_2, var39_36, var38_35, var37_34, var36_33, var35_32, (short)var24_3);
        6788255835805437816L ^ var20;
        var35_32 = null;
        var36_33 = 4;
        var37_34 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)();
        var38_35 = null;
        var39_36 = new Bind(0, var25_4, (char)var26_5, false, (char)var27_6, false, (int)ElytraSwap.c("n", (int)23365, (long)(555767198286831367L ^ var20)), null);
        var40_37 = "fire-work-button";
        var41_38 = ElytraSwap.P;
        ElytraSwap.w = SettingFactory.b(var22Fixall, var41_38, var40_37, (char)var23_2, var39_36, var38_35, var37_34, var36_33, var35_32, (short)var24_3);
        7019248648392836749L ^ var20;
        ElytraSwap.q = SettingFactory.R(ElytraSwap.P, "start-fire-work", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 4, var33_11, null);
        2741920229306648405L ^ var20;
        ElytraSwap.d = SettingFactory.M((ModuleApi)ElytraSwap.P, "fire-work-mode", EnumHolder17.SILENT, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 4, null, var28_7);
        3707416209908864130L ^ var20;
        ElytraSwap.M = SettingFactory.M((ModuleApi)ElytraSwap.P, "swap-mode", EnumHolder47.ALT, null, null, (int)ElytraSwap.c("n", (int)22554, (long)(4263011247159696454L ^ var20)), null, var28_7);
        6610145302736403042L ^ var20;
        ElytraSwap.g = SettingFactory.M((ModuleApi)ElytraSwap.P, "hotbar-swap-mode", EnumHolder76.DEFAULT, null, null, (int)ElytraSwap.c("n", (int)22554, (long)(4263011247159696454L ^ var20)), null, var28_7);
        ElytraSwap.b = SettingFactory.R(ElytraSwap.P, (String)ElytraSwap.b("b", (int)17636, (long)(8768983572371950347L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 4, var33_11, null);
        var42_31 = new Item[ElytraSwap.c("n", (int)13642, (long)(1493387938367680769L ^ var20))];
        205016568237181425L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.NETHERITE_CHESTPLATE, "NETHERITE_CHESTPLATE");
        2614106754770106190L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.DIAMOND_CHESTPLATE, "DIAMOND_CHESTPLATE");
        4016662156664416554L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.CHAINMAIL_CHESTPLATE, "CHAINMAIL_CHESTPLATE");
        1810308194237165316L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.IRON_CHESTPLATE, "IRON_CHESTPLATE");
        4157090048934893462L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.GOLDEN_CHESTPLATE, "GOLDEN_CHESTPLATE");
        4024795836665067416L ^ var20;
        Intrinsics.checkNotNullExpressionValue(Items.LEATHER_CHESTPLATE, "LEATHER_CHESTPLATE");
        ElytraSwap.l = var42_31;
    }

    public static void c(boolean bl2) {
        i = bl2;
    }

    public static boolean j() {
        return i;
    }

    public static boolean x() {
        boolean bl2 = ElytraSwap.j();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ElytraSwap.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x799E;
        if (m[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])n.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraSwap", exception);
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
            ElytraSwap.m[n11] = ElytraSwap.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraSwap.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraSwap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7215;
        if (s[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = r[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraSwap", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraSwap.s[n11] = n12;
        }
        return s[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraSwap.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraSwap" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraSwap.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraSwap.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

