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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder07;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.api.event.events.player.EventPostPlayerTravel;
import su.catlean.api.event.events.player.FixVelocityEvent;
import su.catlean.api.event.events.player.JumpEvent;
import su.catlean.api.event.events.player.KeyboardInputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PostInteractItemEvent;
import su.catlean.api.event.events.player.PostSyncEvent;
import su.catlean.api.event.events.player.PreInteractItemEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.render.LookRenderEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.FireWorkVectorEvent;
import su.catlean.SXffI;
import su.catlean.AimModuleBase;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.V513Cb;
import su.catlean.KeyCombiner;
import su.catlean.MoveFix;
import su.catlean.AntiKnockBack;
import su.catlean.ElytraRecast;
import su.catlean.FreeLook;
import su.catlean.mixins.accessors.ClientInputAccessor;
import su.catlean.Aura;
import su.catlean.MaceElytraTarget;
import su.catlean.ElytraTarget;
import su.catlean.ProjectionUtil;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.LambdaFn24;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.FreeCam;
import su.catlean.IClientService;

public final class InputManager
implements IClientService {
    @NotNull
    public static final InputManager Z;
    @NotNull
    private static ArrayList E;
    @NotNull
    private static ArrayList o;
    @NotNull
    private static Rotation D;
    @Nullable
    private static Rotation u;
    @Nullable
    private static Rotation b;
    @Nullable
    private static Rotation q;
    @Nullable
    private static Rotation j;
    @Nullable
    private static LambdaFn25 Q;
    @Nullable
    private static LambdaFn25 h;
    private static float p;
    private static float k;
    private static float s;
    private static int[] J;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private InputManager() {
    }

    @Nullable
    public final Rotation n() {
        return b;
    }

    public final void P(@Nullable Rotation qq2) {
        b = qq2;
    }

    @Nullable
    public final Rotation M() {
        return q;
    }

    public final void d(@Nullable Rotation qq2) {
        q = qq2;
    }

    public final void l(long a10, @NotNull LambdaFn25 sequence) {
        long l10 = (a10 = a ^ a10) ^ 0x1564B67EE74FL;
        Intrinsics.checkNotNullParameter(sequence, (String)((Object)InputManager.a("c", (int)14303, (long)(0x2F8C54A091E1FDDFL ^ a10))));
        AntiKnockBack.Y.m(l10);
        E.add(sequence);
    }

    public final void o(@NotNull LambdaFn25 sequence, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x67E94AC19434L;
        Intrinsics.checkNotNullParameter(sequence, (String)((Object)InputManager.a("c", (int)7573, (long)(0xDB10DF6D01CA4E8L ^ a10))));
        AntiKnockBack.Y.m(l10);
        o.add(sequence);
    }

    public final void j(long a10, @NotNull Rotation rotation, int priority) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x4086376BCA8BL;
        long l12 = l10 ^ 0x12ED26C61973L;
        Intrinsics.checkNotNullParameter(rotation, (String)((Object)InputManager.a("c", (int)21103, (long)(0x4A808576559B6650L ^ a10))));
        AntiKnockBack.Y.m(l12);
        E.add(new LambdaFn25(l11, rotation, priority, InputManager::U));
    }

    public static void W(InputManager x72, Rotation qq2, long l10, int n10, int n11, Object object) {
        long l11;
        block3: {
            Object object2;
            block2: {
                l11 = (l10 = a ^ l10) ^ 0x1B4DEAEE3789L;
                CallSite callSite = ReflectionInterop.a("A", (long)5634204383597886740L, (long)l10);
                try {
                    object2 = n11 & WatermarkWidget;
                    if (callSite != false) break block2;
                    if (object2 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                object2 = InputManager.b("y", (int)21814, (long)(0x5C1E3CEBB3F5048EL ^ l10));
            }
            n10 = object2;
        }
        x72.j(l11, qq2, n10);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final Rotation b(boolean clientSide, long a) {
        block30: {
            block31: {
                block29: {
                    block26: {
                        block27: {
                            block28: {
                                block24: {
                                    block25: {
                                        EnumHolder135 = a = InputManager.a ^ a;
                                        var4_3 = EnumHolder135 ^ 3706106996843L;
                                        var6_4 = EnumHolder135 ^ 136644576489114L;
                                        var8_5 = EnumHolder135 ^ 13177912047009L;
                                        var10_6 = EnumHolder135 ^ 19101807527430L;
                                        var12_7 = EnumHolder135 ^ 39406205659580L;
                                        var15_8 = InputManager.E;
                                        var14_9 = ReflectionInterop.a("A", (long)-1447751594545771866L, (long)a);
                                        var16_10 = false;
                                        var17_11 = var15_8.iterator();
                                        try {
                                            try {
                                                Proxy = var17_11;
                                                if (var14_9 == false) break block24;
                                                if (Proxy.hasNext()) break block25;
                                            }
                                            catch (NumberFormatException ShaderManager) {
                                                throw new NumberFormatException();
                                            }
                                            Internal36 = null;
                                            break block26;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Proxy = var17_11.next();
                                }
                                var18_12 /* !! */  = Proxy;
                                try {
                                    try {
                                        EnumHolder136 = var17_11;
                                        if (var14_9 == false) break block27;
                                        if (EnumHolder136.hasNext()) break block28;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    Internal36 = var18_12 /* !! */ ;
                                    break block26;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder136 = var18_12 /* !! */ ;
                        }
                        var19_13 = (LambdaFn25)EnumHolder136;
                        var20_15 = false;
                        var19_14 = var19_13.W();
                        block18: while (true) {
                            var20_16 = var17_11.next();
                            var21_18 = (LambdaFn25)var20_16;
                            var22_19 = false;
                            var21_17 = var21_18.W();
                            if (var19_14 >= var21_17) ** GOTO lbl63
                            var18_12 /* !! */  = var20_16;
                            do {
                                RenderUtil08 /* !! */  = var19_14 = var21_17;
lbl63:
                                // WatermarkWidget sources

                                do {
                                    if (var17_11.hasNext()) continue block18;
                                    RenderUtil08 /* !! */  = (int)var14_9;
                                } while (a < 0L);
                            } while (RenderUtil08 /* !! */  == 0);
                            break;
                        }
                        Internal36 = var18_12 /* !! */ ;
                    }
                    try {
                        try {
                            try {
                                ItemUtil10 = (LambdaFn25)Internal36;
                                if (a > 0L) {
                                    ItemUtil10 = ItemUtil10;
                                    if (ItemUtil10 != null) {
                                        v10 = ItemUtil10.B();
                                        v11 = v10;
                                        ItemUtil10 = v10;
                                        if (a <= 0L || var14_9 == false) break block29;
                                    }
                                }
                                ** GOTO lbl107
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                            if (v11 != null) {
                            }
                            ** GOTO lbl107
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                        v14 = ItemUtil10.I(var10_6);
                        v11 = v14;
                        ItemUtil10 = v14;
                    }
                    catch (NumberFormatException v15) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (v11 != null) break block30;
lbl107:
                        // 3 sources

                        if (!clientSide) break block31;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    ItemUtil10 = new Rotation(Mc.f(var4_3).getYaw(), Mc.f(var4_3).getPitch(), var6_4, false, null, (int)InputManager.b("y", (int)4179, (long)(6029908818868856018L ^ a)), null);
                    break block30;
                }
                catch (NumberFormatException v17) {
                    throw new NumberFormatException();
                }
            }
            ItemUtil10 = new Rotation(MovementEngine.v.V(var8_5), MovementEngine.v.C(var12_7), var6_4, false, null, (int)InputManager.b("y", (int)4179, (long)(6029908818868856018L ^ a)), null);
        }
        return ItemUtil10;
    }

    /*
     * WARNING - void declaration
     */
    public static Rotation x(InputManager x72, boolean bl2, int n10, long l10, Object object) {
        boolean bl3;
        long l11;
        block3: {
            boolean bl4;
            block2: {
                long l12;
                l11 = (l12 = a ^ l12) ^ 0x6437BE334BFCL;
                CallSite callSite = ReflectionInterop.a("A", (long)2733031315875337929L, (long)l12);
                try {
                    void var2_3;
                    bl4 = var2_3 & 1;
                    if (callSite != false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        return x72.b(bl3, l11);
    }

    @Flow(priority=20)
    private final void b(PlayerUpdateEvent playerUpdateEvent) {
        block5: {
            block4: {
                long l10 = a ^ 0x6C0575E85716L;
                int n10 = 0;
                try {
                    LambdaFn25 rx2;
                    try {
                        rx2 = h;
                        if (n10 != 0) break block4;
                        if (rx2 == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    LambdaFn25 rx3 = h;
                    Intrinsics.checkNotNull(rx3);
                    rx2 = rx3.D().invoke();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            h = null;
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow(priority=-20)
    private final void H(PlayerUpdateEvent playerUpdateEvent) {
        block52: {
            block69: {
                LambdaFn25 rx2;
                block68: {
                    boolean bl2;
                    long l10;
                    block66: {
                        int n10;
                        block67: {
                            long l11;
                            block55: {
                                Object v25;
                                block63: {
                                    void var15_21;
                                    Iterator iterator2;
                                    Iterator iterator3;
                                    block64: {
                                        void var15_20;
                                        block65: {
                                            boolean bl3;
                                            block61: {
                                                block62: {
                                                    boolean bl4;
                                                    boolean bl5;
                                                    Iterable iterable;
                                                    block58: {
                                                        float f10;
                                                        block56: {
                                                            block57: {
                                                                float f11;
                                                                long l12;
                                                                block53: {
                                                                    block54: {
                                                                        LambdaFn25 rx3;
                                                                        block51: {
                                                                            Iterator iterator4;
                                                                            block48: {
                                                                                Iterator iterator5;
                                                                                Iterator iterator6;
                                                                                block49: {
                                                                                    block50: {
                                                                                        Iterator iterator7;
                                                                                        block46: {
                                                                                            block47: {
                                                                                                long l13;
                                                                                                long l14 = l13 = a ^ 0x5EDF569596A7L;
                                                                                                l10 = l14 ^ 0x444F208224FEL;
                                                                                                l12 = l14 ^ 0x6264DC8C11B6L;
                                                                                                l11 = l14 ^ 0x706545CF3FDBL;
                                                                                                o.removeIf(arg_0 -> InputManager.s(InputManager::H, arg_0));
                                                                                                n10 = 37;
                                                                                                Iterable iterable2 = E;
                                                                                                boolean bl6 = false;
                                                                                                iterator6 = iterable2.iterator();
                                                                                                try {
                                                                                                    try {
                                                                                                        iterator7 = iterator6;
                                                                                                        if (n10 == 0) break block46;
                                                                                                        if (iterator7.hasNext()) break block47;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    iterator4 = null;
                                                                                                    break block48;
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            iterator7 = iterator6.next();
                                                                                        }
                                                                                        iterator3 = iterator7;
                                                                                        try {
                                                                                            try {
                                                                                                iterator5 = iterator6;
                                                                                                if (n10 == 0) break block49;
                                                                                                if (iterator5.hasNext()) break block50;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            iterator4 = iterator3;
                                                                                            break block48;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    iterator5 = iterator3;
                                                                                }
                                                                                LambdaFn25 rx4 = (LambdaFn25)((Object)iterator5);
                                                                                boolean bl7 = false;
                                                                                int n11 = rx4.W();
                                                                                block38: while (true) {
                                                                                    Object t10 = iterator6.next();
                                                                                    LambdaFn25 rx5 = (LambdaFn25)t10;
                                                                                    boolean bl8 = false;
                                                                                    boolean bl9 = true;
                                                                                    do {
                                                                                        block71: {
                                                                                            int n12;
                                                                                            int n13;
                                                                                            block70: {
                                                                                                if (!bl9 || (bl9 = false)) break block70;
                                                                                                n13 = rx5.W();
                                                                                                if (n12 >= n13) break block71;
                                                                                                iterator3 = t10;
                                                                                            }
                                                                                            n12 = n13;
                                                                                        }
                                                                                        if (iterator6.hasNext()) continue block38;
                                                                                    } while (n10 == 0);
                                                                                    break;
                                                                                }
                                                                                iterator4 = iterator3;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    rx3 = Q = (LambdaFn25)((Object)iterator4);
                                                                                    if (n10 == 0) break block51;
                                                                                    if (rx3 == null) break block52;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                LambdaFn25 rx6 = Q;
                                                                                rx3 = rx6;
                                                                                Intrinsics.checkNotNull(rx6);
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            Rotation qq2 = u = rx3.B();
                                                                            Intrinsics.checkNotNull(qq2);
                                                                            float f12 = qq2.M() - Mc.f(l12).getYaw();
                                                                            f11 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                                                                            if (n10 == 0) break block53;
                                                                            if (f11 != false) break block54;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        f11 = 1.0f;
                                                                        break block53;
                                                                    }
                                                                    f11 = 0.0f;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (f11 == false) break block55;
                                                                        Rotation qq3 = u;
                                                                        Intrinsics.checkNotNull(qq3);
                                                                        float f13 = qq3.C() - Mc.f(l12).getPitch();
                                                                        f10 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                                                                        if (n10 == 0) break block56;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (f10 != false) break block57;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                f10 = 1.0f;
                                                                break block56;
                                                            }
                                                            f10 = 0.0f;
                                                        }
                                                        if (f10 == false) break block55;
                                                        iterable = E;
                                                        bl5 = false;
                                                        iterator3 = iterable;
                                                        Collection collection = new ArrayList();
                                                        boolean bl10 = false;
                                                        Iterator iterator8 = iterator3.iterator();
                                                        while (iterator8.hasNext()) {
                                                            boolean bl11;
                                                            Object t11;
                                                            block59: {
                                                                block60: {
                                                                    t11 = iterator8.next();
                                                                    LambdaFn25 rx7 = (LambdaFn25)t11;
                                                                    boolean bl12 = false;
                                                                    try {
                                                                        try {
                                                                            bl4 = Intrinsics.areEqual(rx7, Q);
                                                                            if (n10 == 0) break block58;
                                                                            if (n10 == 0) break block59;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (bl4) break block60;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    bl11 = true;
                                                                    break block59;
                                                                }
                                                                bl11 = false;
                                                            }
                                                            if (!bl11) continue;
                                                            collection.add(t11);
                                                            if (n10 != 0) continue;
                                                            break;
                                                        }
                                                        iterable = (List)collection;
                                                        bl4 = false;
                                                    }
                                                    bl5 = bl4;
                                                    iterator3 = iterable.iterator();
                                                    try {
                                                        try {
                                                            bl3 = iterator3.hasNext();
                                                            if (n10 == 0) break block61;
                                                            if (bl3) break block62;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v25 = null;
                                                        break block63;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                Object t12 = iterator3.next();
                                                try {
                                                    iterator2 = iterator3;
                                                    if (n10 == 0) break block64;
                                                    bl3 = iterator2.hasNext();
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (bl3) break block65;
                                                v25 = var15_20;
                                                break block63;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        iterator2 = var15_20;
                                    }
                                    LambdaFn25 rx8 = (LambdaFn25)((Object)iterator2);
                                    boolean bl13 = false;
                                    int n14 = rx8.W();
                                    block41: while (true) {
                                        Object t13 = iterator3.next();
                                        LambdaFn25 rx9 = (LambdaFn25)t13;
                                        boolean bl14 = false;
                                        boolean bl15 = true;
                                        do {
                                            block73: {
                                                int n15;
                                                block72: {
                                                    if (!bl15 || (bl15 = false)) break block72;
                                                    n15 = rx9.W();
                                                    if (n14 >= n15) break block73;
                                                    Object t14 = t13;
                                                }
                                                n14 = n15;
                                            }
                                            if (iterator3.hasNext()) continue block41;
                                        } while (n10 == 0);
                                        break;
                                    }
                                    v25 = var15_21;
                                }
                                LambdaFn25 rx10 = v25;
                                if (rx10 != null) {
                                    LambdaFn25 rx11 = rx10;
                                    boolean bl16 = false;
                                    u = rx11.B();
                                }
                            }
                            try {
                                try {
                                    Rotation qq4 = u;
                                    Intrinsics.checkNotNull(qq4);
                                    u = qq4.I(l11);
                                    bl2 = Q instanceof LambdaFn23;
                                    if (n10 == 0) break block66;
                                    if (!bl2) break block67;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                LambdaFn25 rx12 = Q;
                                Intrinsics.checkNotNull(rx12);
                                rx12.D().invoke();
                                Q = null;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            rx2 = Q;
                            if (n10 == 0) break block68;
                            bl2 = rx2 instanceof LambdaFn24;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!bl2) break block69;
                        LambdaFn25 rx13 = Q;
                        Intrinsics.checkNotNull(rx13);
                        LambdaFn25 rx14 = Q;
                        Intrinsics.checkNotNull(rx14);
                        int n16 = rx14.W();
                        LambdaFn25 rx15 = Q;
                        Intrinsics.checkNotNull(rx15);
                        rx2 = new LambdaFn25(l10, rx13.B(), n16, rx15.D());
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                h = rx2;
                Q = null;
            }
            E.clear();
        }
    }

    @Flow(priority=20)
    private final void C(PreSyncEvent preSyncEvent) {
        block5: {
            Rotation qq2;
            block4: {
                long l10;
                long l11 = l10 = a ^ 0x79F5F971177BL;
                long l12 = l11 ^ 0x454E7368906AL;
                long l13 = l11 ^ 0x3A579D29569BL;
                long cfr_ignored_0 = 0x2733C0CB04F72CB1L ^ l10;
                D = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l13, false, null, 12, null);
                q = b;
                int n10 = 37;
                try {
                    try {
                        b = null;
                        qq2 = u;
                        if (n10 == 0) break block4;
                        if (qq2 == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ClientPlayerEntity clientPlayerEntity = Mc.f(l12);
                    Rotation qq3 = u;
                    Intrinsics.checkNotNull(qq3);
                    clientPlayerEntity.setYaw(qq3.M());
                    ClientPlayerEntity clientPlayerEntity2 = Mc.f(l12);
                    Rotation qq4 = u;
                    Intrinsics.checkNotNull(qq4);
                    clientPlayerEntity2.setPitch(qq4.C());
                    qq2 = u;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            b = qq2;
            u = null;
        }
    }

    @Flow(priority=-20)
    private final void Y(PostSyncEvent postSyncEvent) {
        block4: {
            long l10;
            block5: {
                long l11 = a ^ 0x5A76968253FAL;
                l10 = l11 ^ 0x66CD1C9BD4EBL;
                int n10 = 37;
                try {
                    try {
                        if (n10 == 0) break block4;
                        if (Q == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    LambdaFn25 rx2 = Q;
                    Intrinsics.checkNotNull(rx2);
                    rx2.D().invoke();
                    Q = null;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Mc.f(l10).setYaw(D.M());
            Mc.f(l10).setPitch(D.C());
        }
    }

    @Flow
    private final void v(LookRenderEvent lookRenderEvent) {
        block6: {
            Rotation qq2;
            long l10;
            block5: {
                long l11 = a ^ 0x382084993172L;
                l10 = l11 ^ 0xF599E94A1BCL;
                int n10 = 37;
                try {
                    qq2 = b;
                    if (n10 == 0) break block5;
                    if (qq2 == null) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                qq2 = q;
            }
            try {
                if (qq2 != null) {
                    p = lookRenderEvent.getBodyYaw();
                    Rotation qq3 = q;
                    Intrinsics.checkNotNull(qq3);
                    float f10 = qq3.M();
                    Rotation qq4 = b;
                    Intrinsics.checkNotNull(qq4);
                    lookRenderEvent.setBodyYaw(MathHelper.wrapDegrees((float)RenderUtil.E.i(f10, qq4.M(), ProjectionUtil.A.s(l10))));
                    lookRenderEvent.setYaw(0.0f);
                    Rotation qq5 = q;
                    Intrinsics.checkNotNull(qq5);
                    float f11 = qq5.C();
                    Rotation qq6 = b;
                    Intrinsics.checkNotNull(qq6);
                    lookRenderEvent.setPitch(MathHelper.wrapDegrees((float)RenderUtil.E.i(f11, qq6.C(), ProjectionUtil.A.s(l10))));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void L(JumpEvent jumpEvent) {
        block8: {
            block6: {
                long l10;
                long l11 = l10 = a ^ 0xB63B87E4B30L;
                long l12 = l11 ^ 0x1C0438A73547L;
                long l13 = l11 ^ 0x64F0CED0735FL;
                long l14 = l11 ^ 0xEF7109E5122L;
                int n10 = (int)(l14 >>> 32);
                int n11 = (int)(l14 << 32 >>> 48);
                int n12 = (int)(l14 << 48 >>> 48);
                int n13 = 0;
                try {
                    block7: {
                        try {
                            try {
                                if (n13 != 0) break block6;
                                if (this.N(n10, (char)n11, n12)) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!this.V(l12)) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    jumpEvent.setYaw(this.C(l13));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            jumpEvent.cancel();
        }
    }

    @Flow
    private final void p(FixVelocityEvent fixVelocityEvent) {
        block6: {
            block5: {
                long l10;
                long l11 = l10 = a ^ 0x4DAF7BBB6933L;
                long l12 = l11 ^ 0x5AC8FB621744L;
                long l13 = l11 ^ 0x1E5DA54FF6E0L;
                long l14 = l11 ^ 0x223C0D15515CL;
                int n10 = 37;
                try {
                    try {
                        if (n10 == 0) break block5;
                        if (this.V(l12)) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    fixVelocityEvent.setVelocity(this.R(this.C(l14), l13, fixVelocityEvent.getMovementInput(), fixVelocityEvent.getSpeed()));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            fixVelocityEvent.cancel();
        }
    }

    @Flow
    private final void W(KeyboardInputEvent keyboardInputEvent) {
        long l10;
        long l11 = l10 = a ^ 0x77933A03822AL;
        long l12 = l11 ^ 0x4B28B01A053BL;
        long l13 = l11 ^ 0x60F4BADAFC5DL;
        if (this.V(l13)) {
            boolean bl2;
            PlayerInput playerInput;
            PlayerInput playerInput2;
            float f10 = Mc.f((long)l12).input.getMovementInput().y;
            float f11 = Mc.f((long)l12).input.getMovementInput().x;
            float f12 = Mc.f(l12).getYaw();
            Rotation qq2 = u;
            Intrinsics.checkNotNull(qq2);
            float f13 = (f12 - qq2.M()) * ((float)Math.PI / 180);
            float f14 = (float)Math.cos(f13);
            float f15 = (float)Math.sin(f13);
            float f16 = MathKt.roundToInt(f10 * f14 + f11 * f15);
            float f17 = MathKt.roundToInt(f11 * f14 - f10 * f15);
            try {
                PlayerInput playerInput3;
                Input input = Mc.f((long)l12).input;
                long cfr_ignored_0 = 0x539470E98C95CCC6L ^ l10;
                Intrinsics.checkNotNull(input, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientInputAccessor");
                ((ClientInputAccessor)input).setMoveVector(new Vec2f(f17, f16));
                Input input2 = Mc.f((long)l12).input;
                playerInput2 = playerInput3;
                playerInput = playerInput3;
                bl2 = f16 > 0.0f;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            playerInput2(bl2, f16 < 0.0f, f17 > 0.0f, f17 < 0.0f, Mc.f((long)l12).input.playerInput.jump(), Mc.f((long)l12).input.playerInput.sneak(), V513Cb.f.n() ? false : Mc.f((long)l12).input.playerInput.sprint());
            input2.playerInput = playerInput;
        }
    }

    @Flow
    private final void T(PreInteractItemEvent preInteractItemEvent) {
        long l10;
        long l11 = l10 = a ^ 0x5CB706E11B25L;
        long l12 = l11 ^ 0x600C8CF89C34L;
        long l13 = l11 ^ 0x2E311957F144L;
        k = Mc.f(l12).getYaw();
        s = Mc.f(l12).getPitch();
        Rotation qq2 = this.b(true, l13);
        Mc.f(l12).setYaw(qq2.M());
        Mc.f(l12).setPitch(qq2.C());
    }

    @Flow
    private final void u(PostInteractItemEvent postInteractItemEvent) {
        long l10 = a ^ 0x7AF3BA74A92EL;
        long l11 = l10 ^ 0x4648306D2E3FL;
        Mc.f(l11).setYaw(k);
        Mc.f(l11).setPitch(s);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean V(long var1Fixall) {
        block35: {
            block30: {
                block34: {
                    block33: {
                        block32: {
                            block31: {
                                EnumHolder135 = var1Fixall = InputManager.a ^ var1Fixall;
                                var3_2 = EnumHolder135 ^ 112972577864829L;
                                var5_3 = EnumHolder135 ^ 15888295920288L;
                                Proxy = EnumHolder135 ^ 69922833909448L;
                                var7_4 = (int)(Proxy >>> 48);
                                var8_5 = (int)(Proxy << 16 >>> 32);
                                var9_6 = (int)(Proxy << 48 >>> 48);
                                var10_7 = 0;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (InputManager.u == null || !MoveFix.J.Z(var5_3)) break block30;
                                                    }
                                                    catch (NumberFormatException ShaderManager) {
                                                        throw new NumberFormatException();
                                                    }
                                                    Internal36 = InputManager.u;
                                                    Intrinsics.checkNotNull(Internal36);
                                                    if (Internal36.o() == SXffI.FORCE) break block30;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                if (MoveFix.J.s((short)var7_4, var8_5, (short)var9_6) == EnumHolder07.FOCUS) break block30;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = Mc.f(var3_2).isRiding();
                                            ReflectionUtil157 = var10_7;
                                            if (var1Fixall >= 0L) {
                                                if (ReflectionUtil157 != 0) break block31;
                                            }
                                            ** GOTO lbl65
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        if (EnumHolder137) break block30;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder137 = Mc.f(var3_2).isSwimming();
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    ReflectionUtil157 = var10_7;
lbl65:
                                    // WatermarkWidget sources

                                    if (var1Fixall > 0L) {
                                        if (ReflectionUtil157 != 0) break block32;
                                        if (EnumHolder137) break block30;
                                    }
                                    ** GOTO lbl84
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = FreeCam.N.Z(var5_3);
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var10_7;
lbl84:
                                // WatermarkWidget sources

                                if (var1Fixall > 0L) {
                                    if (ReflectionUtil157 != 0) break block33;
                                    if (EnumHolder137) break block30;
                                }
                                ** GOTO lbl103
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = FreeLook.i.Z(var5_3);
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            ReflectionUtil157 = var10_7;
lbl103:
                            // WatermarkWidget sources

                            if (var1Fixall >= 0L) {
                                if (ReflectionUtil157 != 0) break block34;
                                if (EnumHolder137) break block30;
                            }
                            ** GOTO lbl121
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        EnumHolder137 = ElytraRecast.N.Z(var5_3);
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    ReflectionUtil157 = var10_7;
lbl121:
                    // WatermarkWidget sources

                    if (ReflectionUtil157 != 0) break block35;
                    if (EnumHolder137) break block30;
                }
                catch (NumberFormatException v17) {
                    throw new NumberFormatException();
                }
                EnumHolder137 = true;
                break block35;
            }
            EnumHolder137 = false;
        }
        return EnumHolder137;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean N(int var1Fixall, char var2_2, int var3_3) {
        block57: {
            block50: {
                block56: {
                    block55: {
                        block51: {
                            block52: {
                                EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ InputManager.a;
                                var6_5 = EnumHolder135 ^ 127871148759064L;
                                var8_6 = EnumHolder135 ^ 31337692358341L;
                                Proxy = EnumHolder135 ^ 49937678344877L;
                                var10_7 = (int)(Proxy >>> 48);
                                var11_8 = (int)(Proxy << 16 >>> 32);
                                var12_9 = (int)(Proxy << 48 >>> 48);
                                var13_10 = 0;
                                try {
                                    block53: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (InputManager.u == null) break block50;
                                                            ShaderManager = MoveFix.J.Z(var8_6);
                                                            if (var13_10 != 0) break block51;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (var1Fixall <= 0) break block51;
                                                        if (!ShaderManager) {
                                                        }
                                                        ** GOTO lbl152
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ShaderManager = MoveFix.J.Z(var8_6);
                                                    EnumHolder136 = var13_10;
                                                    if (var1Fixall > 0) {
                                                        if (EnumHolder136 != 0) break block52;
                                                    }
                                                    ** GOTO lbl79
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                if (var3_3 < 0) break block52;
                                                if (!ShaderManager) break block53;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            if (MoveFix.J.s((short)var10_7, var11_8, (short)var12_9) != EnumHolder07.FOCUS) {
                                            }
                                            ** GOTO lbl152
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = ElytraTarget.S.Z(var8_6);
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                block54: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            EnumHolder136 = var13_10;
lbl79:
                                                                            // WatermarkWidget sources

                                                                            if (EnumHolder136 != 0) break block51;
                                                                            if (ShaderManager) break block54;
                                                                        }
                                                                        catch (NumberFormatException v10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ShaderManager = MaceElytraTarget.Q.Z(var8_6);
                                                                        if (var13_10 != 0) break block51;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (var3_3 <= 0) break block51;
                                                                    if (ShaderManager) break block54;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v13 = InputManager.u;
                                                                Intrinsics.checkNotNull(v13);
                                                                if (v13.o() == SXffI.FORCE) break block54;
                                                            }
                                                            catch (NumberFormatException v14) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ShaderManager = Mc.f(var6_5).isRiding();
                                                            if (var13_10 != 0) break block51;
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (var1Fixall <= 0) break block51;
                                                        if (ShaderManager) break block54;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ShaderManager = Mc.f(var6_5).isGliding();
                                                    if (var13_10 != 0) break block51;
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                                if (var1Fixall < 0) break block51;
                                                if (ShaderManager) break block54;
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            ShaderManager = Mc.f(var6_5).isSwimming();
                                            v19 = var13_10;
                                            if (var1Fixall > 0) {
                                                if (v19 != 0) break block51;
                                            }
                                            ** GOTO lbl163
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                        if (!ShaderManager) break block50;
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ShaderManager = FreeCam.N.Z(var8_6);
                            }
                            catch (NumberFormatException v22) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v19 = var13_10;
lbl163:
                                // WatermarkWidget sources

                                if (var2_2 > '\u0000') {
                                    if (v19 != 0) break block55;
                                    if (ShaderManager) break block50;
                                }
                                ** GOTO lbl182
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                            ShaderManager = FreeLook.i.Z(var8_6);
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            v19 = var13_10;
lbl182:
                            // WatermarkWidget sources

                            if (var1Fixall > 0) {
                                if (v19 != 0) break block56;
                                if (ShaderManager) break block50;
                            }
                            ** GOTO lbl200
                        }
                        catch (NumberFormatException v25) {
                            throw new NumberFormatException();
                        }
                        ShaderManager = ElytraRecast.N.Z(var8_6);
                    }
                    catch (NumberFormatException v26) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    v19 = var13_10;
lbl200:
                    // WatermarkWidget sources

                    if (v19 != 0) break block57;
                    if (ShaderManager) break block50;
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
                ShaderManager = true;
                break block57;
            }
            ShaderManager = false;
        }
        return ShaderManager;
    }

    @Flow
    private final void F(EventPlayerTravel eventPlayerTravel) {
        block13: {
            float f10;
            ClientPlayerEntity clientPlayerEntity;
            block17: {
                block16: {
                    float f11;
                    ClientPlayerEntity clientPlayerEntity2;
                    int n10;
                    long l10;
                    block15: {
                        block14: {
                            block12: {
                                long l11;
                                long l12 = l11 = a ^ 0x6DD8ACD8156FL;
                                l10 = l12 ^ 0x516326C1927EL;
                                long l13 = l12 ^ 0x2E7AC880548FL;
                                long l14 = l12 ^ 0x684C04380F7DL;
                                int n11 = (int)(l14 >>> 32);
                                int n12 = (int)(l14 << 32 >>> 48);
                                int n13 = (int)(l14 << 48 >>> 48);
                                n10 = 37;
                                try {
                                    try {
                                        if (n10 == 0) break block12;
                                        if (!this.N(n11, (char)n12, n13)) break block13;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    long cfr_ignored_0 = 0x53AED822BB5D1EC7L ^ l11;
                                    j = new Rotation(Mc.f(l10).getYaw(), Mc.f(l10).getPitch(), l13, false, null, 12, null);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                Rotation qq2;
                                try {
                                    clientPlayerEntity2 = Mc.f(l10);
                                    if (n10 == 0 || (qq2 = u) == null) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                f11 = qq2.M();
                                break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        f11 = 0.0f;
                    }
                    try {
                        Rotation qq3;
                        try {
                            clientPlayerEntity2.setYaw(f11);
                            clientPlayerEntity = Mc.f(l10);
                            if (n10 == 0 || (qq3 = u) == null) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = qq3.C();
                        break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f10 = 0.0f;
            }
            clientPlayerEntity.setPitch(f10);
        }
    }

    @Flow
    private final void d(EventPostPlayerTravel eventPostPlayerTravel) {
        block4: {
            long l10;
            long l11 = l10 = a ^ 0x7DB2519BA0FBL;
            long l12 = l11 ^ 0x4109DB8227EAL;
            long l13 = l11 ^ 0x7826F97BBAE9L;
            int n10 = (int)(l13 >>> 32);
            int n11 = (int)(l13 << 32 >>> 48);
            int n12 = (int)(l13 << 48 >>> 48);
            try {
                try {
                    if (!this.N(n10, (char)n11, n12) || j == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                ClientPlayerEntity clientPlayerEntity = Mc.f(l12);
                Rotation qq2 = j;
                Intrinsics.checkNotNull(qq2);
                clientPlayerEntity.setYaw(qq2.M());
                ClientPlayerEntity clientPlayerEntity2 = Mc.f(l12);
                Rotation qq3 = j;
                Intrinsics.checkNotNull(qq3);
                clientPlayerEntity2.setPitch(qq3.C());
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void D(FireWorkVectorEvent fireWorkVectorEvent) {
        block29: {
            boolean bl2;
            long l10;
            long l11;
            block30: {
                int n10;
                long l12;
                long l13;
                block27: {
                    long l14;
                    long l15 = l14 = a ^ 0x5CAFC50A0C4FL;
                    l13 = l15 ^ 0x60144F138B5EL;
                    l12 = l15 ^ 0x8D87D70F583L;
                    l11 = l15 ^ 0x68B692E75694L;
                    l10 = l15 ^ 0x409C52C08A89L;
                    n10 = 0;
                    try {
                        block28: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl2 = MoveFix.J.Z(l12);
                                                if (n10 != 0) break block27;
                                                if (bl2) break block28;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = ElytraTarget.S.Z(l12);
                                            if (n10 != 0) break block27;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (bl2) break block28;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl2 = MaceElytraTarget.Q.Z(l12);
                                    if (n10 != 0) break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl2) break block29;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl2 = Mc.f(l13).isRiding();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block31: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (n10 != 0) break block30;
                                            if (bl2) break block31;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = Mc.f(l13).isGliding();
                                        if (n10 != 0) break block30;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block31;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = Mc.f(l13).isSwimming();
                                if (n10 != 0) break block30;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block29;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = FreeCam.N.Z(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!bl2) {
                    fireWorkVectorEvent.cancel();
                    fireWorkVectorEvent.setVector(MovementEngine.v.b(MovementEngine.v.C(l10), MovementEngine.v.V(l11)));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void B(Render3DEvent render3DEvent) {
        block12: {
            boolean bl2;
            Rotation qq2;
            Rotation qq3;
            long l10;
            long l11;
            block13: {
                Rotation qq4;
                int n10;
                long l12;
                long l13;
                block11: {
                    long l14;
                    long l15 = l14 = a ^ 0x491CB599A43CL;
                    l11 = l15 ^ 0x7E65AF9434F2L;
                    l10 = l15 ^ 0x75A73F80232DL;
                    l13 = l15 ^ 0x1D6B0DE35DF0L;
                    l12 = l15 ^ 0x894456225B5L;
                    qq3 = b;
                    qq2 = q;
                    n10 = 0;
                    try {
                        qq4 = qq3;
                        if (n10 != 0) break block11;
                        if (qq4 == null) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    qq4 = qq2;
                }
                try {
                    try {
                        try {
                            if (qq4 == null) break block12;
                            bl2 = Aura.B.Z(l13);
                            if (n10 != 0) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = AimModuleBase.s.z5(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    Mc.f(l10).setYaw(RenderUtil.E.i(qq2.M(), qq3.M(), ProjectionUtil.A.s(l11)));
                    Mc.f(l10).setPitch(RenderUtil.E.i(qq2.C(), qq3.C(), ProjectionUtil.A.s(l11)));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final float C(long l10) {
        float f10;
        block5: {
            block4: {
                l10 = a ^ l10;
                int n10 = 0;
                try {
                    Rotation qq2;
                    try {
                        if (n10 != 0 || (qq2 = u) == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f10 = qq2.M();
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            f10 = 0.0f;
        }
        return f10;
    }

    public final void I(long a10, float yaw, float pitch) {
        long l10 = (a10 = a ^ a10) ^ 0x21545BDD35E5L;
        ClientPlayerEntity clientPlayerEntity = Mc.f(l10);
        boolean bl2 = false;
        clientPlayerEntity.networkHandler.sendPacket((Packet)new PlayerMoveC2SPacket.Full(clientPlayerEntity.getX(), clientPlayerEntity.getY(), clientPlayerEntity.getZ(), yaw, pitch, clientPlayerEntity.isOnGround(), clientPlayerEntity.horizontalCollision));
    }

    @NotNull
    public final Rotation I(long a10, @NotNull Vec3d to2) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x5138AD32A10CL;
        long l12 = l10 ^ 0x2E21437367FDL;
        long l13 = l10 ^ 0x68B65C3D2E1EL;
        long l14 = l10 ^ 0x599A70C67CC6L;
        long l15 = l10 ^ 0x71B0B0E1A0DBL;
        Intrinsics.checkNotNullParameter(to2, (String)((Object)InputManager.a("c", (int)17091, (long)(0x1B5CCE93FCD42835L ^ a10))));
        double d10 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(to2.z - Mc.f(l11).getZ(), to2.x - Mc.f(l11).getX())) - (double)InputManager.b("y", (int)13060, (long)(0x7FA87B400F0EE0L ^ a10)) - (double)MovementEngine.v.V(l14)));
        double d11 = -Math.toDegrees(Math.atan2(to2.y - (AntiKnockBack.Y.W((long)l13, (Entity)((Entity)Mc.f((long)l11))).y + (double)Mc.f(l11).getEyeHeight(Mc.f(l11).getPose())), Math.hypot(to2.x - Mc.f(l11).getX(), to2.z - Mc.f(l11).getZ()))) - (double)MovementEngine.v.C(l15);
        double d12 = (double)MovementEngine.v.V(l14) + d10;
        double d13 = (double)MovementEngine.v.C(l15) + d11;
        return new Rotation((float)d12, (float)d13, l12, false, null, (int)InputManager.b("y", (int)4179, (long)(0x53AED87930AE2DB5L ^ a10)), null);
    }

    private final Vec3d R(float f10, long l10, Vec3d vec3d, float f11) {
        Vec3d vec3d2;
        double d10;
        block6: {
            double d11;
            block7: {
                l10 = a ^ l10;
                d11 = vec3d.lengthSquared();
                CallSite callSite = ReflectionInterop.a("A", (long)-7036121335426547948L, (long)l10);
                try {
                    try {
                        double d12 = d11 - 1.0E-7;
                        d10 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                        if (callSite == false) break block6;
                        if (d10 >= 0) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Vec3d vec3d3 = Vec3d.ZERO;
                    Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)InputManager.a("c", (int)18730, (long)(0x71064F8C0FB69F0DL ^ l10))));
                    return vec3d3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            double d13 = d11 - 1.0;
            d10 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
        }
        try {
            vec3d2 = d10 > 0 ? vec3d.normalize() : vec3d;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Vec3d vec3d4 = vec3d2.multiply((double)f11);
        Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)InputManager.a("c", (int)519, (long)(0x2A3945B7AA0A5425L ^ l10))));
        Vec3d vec3d5 = vec3d4;
        float f12 = (float)Math.sin(f10 * ((float)Math.PI / 180));
        float f13 = (float)Math.cos(f10 * ((float)Math.PI / 180));
        return new Vec3d(vec3d5.x * (double)f13 - vec3d5.z * (double)f12, vec3d5.y, vec3d5.z * (double)f13 + vec3d5.x * (double)f12);
    }

    private static final Unit U() {
        return Unit.INSTANCE;
    }

    private static final boolean H(LambdaFn25 rx2) {
        boolean bl2;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = a ^ 0x3C9D9871EE6AL;
                long l12 = l11 ^ 0x261268697BL;
                long l13 = l11 ^ 0x6C11392AD985L;
                long cfr_ignored_0 = 0x3712C9F3BD9F379AL ^ l10;
                Intrinsics.checkNotNullParameter(rx2, "it");
                Z.I(l13, rx2.B().M(), rx2.B().C());
                int n10 = 0;
                try {
                    try {
                        rx2.D().invoke();
                        bl2 = rx2.B().l();
                        if (n10 != 0) break block5;
                        if (bl2) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Z.I(l13, Mc.f(l12).getYaw(), Mc.f(l12).getPitch());
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    private static final boolean s(Function1 function1, Object object) {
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
                        InputManager.a = KeyCombiner.a(1955880277496908315L, 6865525216097480555L, MethodHandles.lookup().lookupClass()).a(98020518491579L);
                        var20 = InputManager.a ^ 113329540832312L;
                        var22Fixall = var20 ^ 40342415891928L;
                        InputManager.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[1], (long)-7444075511158315187L, (long)var20);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[8];
                        var16_5 = 0;
                        var15_6 = "\u001b#J\u00ab\u00a2\u009e\u0001IQ\u0017H\u00b5\u00cc\u009b4\u00ce\u0012\u00a8bG\u00ac\u00f6[\u00c3\u0010\u00cb\u0083(\u0000?:\u0096?7a.~\u0001\u00eb}\u00c2\u0088\u0086t\"\u00b9\u00b73^\u0005\u001e\u00df\u0000\u0089\u00815\u0019\u00e6\u00fc\u00cc\u00ba\u00f0\u00a9\u0007\u00b5\u009d\u0086\u0081\u0091\u00bfO\u00f3<-\u00b3\u0010\u00cdU\u00a3\u001a9\u0017CQ\u00a2\u00ff&EF\u008d\u001e\u009ex\u0004@\b\u0015\u00bc\u00ce\u0080ft\u00af\u009aC\u00c4\u00d8\u00a3\u00af\u00c9\u00cd\u00cf\u0098#*\u00ffre\u00efO\f\u00b4\u0081\u0082\u00ea5\u0089\u00a3t\u007fRhK\u00c6\u0099r\u00fe\u00e2\u00f1\u001e\u0087\u00df;\u00e1\u00de\u00cdS0\u00934 \u00abv\u00d3\u00c2\f\u00f3\u00947\u001f\u000b|[u\b\u00da\u00baMD\u00b3\u00c8\u00ff\u0005pT'\u00df@\u0018G\u00c7\u0011`\u0013\u00a0:\u0098\u00a0\u0014\u00d3\u00a5M\u00bd\u00ab\u00ec\u0084\u0087x\u0005P\u00d9~\u00d8 Gmv\u0082\u00ab\u00e8\u00dd%\u008e\u009e\u00cdx\u00b5(\u0090m\u00aca\u00cf?\u008aA\u00ccH\u00ad\u00ab\u00e7\u00ee4\u00af\u00ee\u00a0\u0010\u00a7\u00ae\u00eb\u00cd<\u00d2\u00d3Q\u00fb\u00fa\u000eA\u00d0Y\u009a\u000b";
                        var17_7 = "\u001b#J\u00ab\u00a2\u009e\u0001IQ\u0017H\u00b5\u00cc\u009b4\u00ce\u0012\u00a8bG\u00ac\u00f6[\u00c3\u0010\u00cb\u0083(\u0000?:\u0096?7a.~\u0001\u00eb}\u00c2\u0088\u0086t\"\u00b9\u00b73^\u0005\u001e\u00df\u0000\u0089\u00815\u0019\u00e6\u00fc\u00cc\u00ba\u00f0\u00a9\u0007\u00b5\u009d\u0086\u0081\u0091\u00bfO\u00f3<-\u00b3\u0010\u00cdU\u00a3\u001a9\u0017CQ\u00a2\u00ff&EF\u008d\u001e\u009ex\u0004@\b\u0015\u00bc\u00ce\u0080ft\u00af\u009aC\u00c4\u00d8\u00a3\u00af\u00c9\u00cd\u00cf\u0098#*\u00ffre\u00efO\f\u00b4\u0081\u0082\u00ea5\u0089\u00a3t\u007fRhK\u00c6\u0099r\u00fe\u00e2\u00f1\u001e\u0087\u00df;\u00e1\u00de\u00cdS0\u00934 \u00abv\u00d3\u00c2\f\u00f3\u00947\u001f\u000b|[u\b\u00da\u00baMD\u00b3\u00c8\u00ff\u0005pT'\u00df@\u0018G\u00c7\u0011`\u0013\u00a0:\u0098\u00a0\u0014\u00d3\u00a5M\u00bd\u00ab\u00ec\u0084\u0087x\u0005P\u00d9~\u00d8 Gmv\u0082\u00ab\u00e8\u00dd%\u008e\u009e\u00cdx\u00b5(\u0090m\u00aca\u00cf?\u008aA\u00ccH\u00ad\u00ab\u00e7\u00ee4\u00af\u00ee\u00a0\u0010\u00a7\u00ae\u00eb\u00cd<\u00d2\u00d3Q\u00fb\u00fa\u000eA\u00d0Y\u009a\u000b".length();
                        var14_8 = 24;
                        var13_9 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = InputManager.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = ":\u0010g:\u00da\u00f4\u001b\u00d2*\u0015ER\UI\u009e\u00c1\u00d3\u00e6X\u00f3J[\u00fbGz\u00fcB\u000b\u0097\u00ccT|\u0010^\u001ar\u00c6!=\u00c9\u001b\u00a9\u00fe\u00d5\u00b6\u00a47\u008a\u00c6";
                            var17_7 = ":\u0010g:\u00da\u00f4\u001b\u00d2*\u0015ER\UI\u009e\u00c1\u00d3\u00e6X\u00f3J[\u00fbGz\u00fcB\u000b\u0097\u00ccT|\u0010^\u001ar\u00c6!=\u00c9\u001b\u00a9\u00fe\u00d5\u00b6\u00a47\u008a\u00c6".length();
                            var14_8 = 32;
                            var13_9 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = InputManager.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                InputManager.c = var18_4;
                InputManager.d = new String[8];
                InputManager.i = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[4];
                var3_14 = 0;
                var4_15 = "\u00c0\u009e\u00c3\u0005P\u0007\u00efa\u00f8Y\u00ee\u00bbE*{^";
                var5_16 = "\u00c0\u009e\u00c3\u0005P\u0007\u00efa\u00f8Y\u00ee\u00bbE*{^".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u0095\u008e\u001f8C\u00bfv\u0092\u00f0\u0006 \u00d4\u0017\u00ba\u001d\u00d2";
                    var5_16 = "\u0095\u008e\u001f8C\u00bfv\u0092\u00f0\u0006 \u00d4\u0017\u00ba\u001d\u00d2".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        InputManager.f = var6_13;
        InputManager.g = new Integer[4];
        InputManager.Z = new InputManager();
        InputManager.E = new ArrayList<E>();
        InputManager.o = new ArrayList<E>();
        6029988847125993360L ^ var20;
        InputManager.D = new Rotation(0.0f, 0.0f, var22Fixall, false, null, 12, null);
    }

    public static void H(int[] nArray) {
        J = nArray;
    }

    public static int[] i() {
        return J;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x49F5;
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
                throw new RuntimeException("su/catlean/InputManager", exception);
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
            InputManager.d[n11] = InputManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InputManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/InputManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1EE0;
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
                throw new RuntimeException("su/catlean/InputManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InputManager.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InputManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/InputManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InputManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InputManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

