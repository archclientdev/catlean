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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVectorEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Blink;
import su.catlean.GuiMove;
import su.catlean.EntityUtil23;
import su.catlean.ReflectionUtil98;
import su.catlean.Criticals;
import su.catlean.Aura;
import su.catlean.ElytraTarget;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class MaceElytraTarget
extends ModuleBase {
    @NotNull
    public static final MaceElytraTarget Q;
    static final KProperty[] C;
    @NotNull
    private static final LambdaFn29 K;
    @NotNull
    private static final LambdaFn29 R;
    @NotNull
    private static final LambdaFn29 m;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final LambdaFn33 f;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final LambdaFn33 B;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn33 n;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 c;
    @NotNull
    private static final LambdaFn33 i;
    @NotNull
    private static final LambdaFn33 g;
    @NotNull
    private static final LambdaFn33 l;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn33 T;
    @NotNull
    private static final LambdaFn33 q;
    @NotNull
    private static final LambdaFn33 b;
    @NotNull
    private static final LambdaFn33 r;
    @NotNull
    private static final LambdaFn33 W;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final LambdaFn33 P;
    @NotNull
    private static final n s;
    @NotNull
    private static final n L;
    @NotNull
    private static final n V;
    @NotNull
    private static HashMap y;
    private static boolean O;
    private static int S;
    private static final long e;
    private static final String[] t;
    private static final String[] v;
    private static final Map U;
    private static final long[] CrystalDamageCalc;
    private static final Integer[] UniformBuffer;
    private static final Map EnumHolder53;

    private MaceElytraTarget(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x4F8105539E92L;
        super(l11, (String)((Object)MaceElytraTarget.b("n", (int)7029, (long)(0x31250157BD119365L ^ l10))), CategoryRegistry.c(), null, 4, null);
    }

    private final int P(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x111BF5276F0FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n10, this, C[0], (short)n11, n12)).intValue();
    }

    private final int M(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x7B30AF293190L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)R.k((short)n10, this, C[1], (short)n11, n12)).intValue();
    }

    private final int vB(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0xE77E0901A36L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)m.k((short)n10, this, C[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final boolean vv(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2D73164E7ED0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, C[3], (short)n11, n12);
    }

    private final boolean K(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ e;
        long l12 = l11 ^ 0x19FCB2B8D962L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, C[4], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x65EB477035DCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, C[5], (short)n11, n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x14103EA17F5CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, C[MaceElytraTarget.c("g", (int)27472, (long)(0x14F303EC1158CE06L ^ l10))], (short)n11, n12);
    }

    private final boolean ve(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1515AFE1D8C5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)J.k((short)n10, this, C[MaceElytraTarget.c("g", (int)31225, (long)(0x325AEA228F847B3EL ^ l10))], (short)n11, n12);
    }

    private final boolean c(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ e;
        long l11 = l10 ^ 0x58FDF301D6F0L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n11, this, C[MaceElytraTarget.c("g", (int)7795, (long)(0x7A06D340B71D12B8L ^ l10))], (short)n12, n13);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x7DB68905EB15L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, C[MaceElytraTarget.c("g", (int)4313, (long)(0xCFC3B5C536621D7L ^ l10))], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x329516B1DD7EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, C[MaceElytraTarget.c("g", (int)6363, (long)(0x52D97B474F469FB8L ^ l10))], (short)n11, n12);
    }

    private final float x(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x19B73876CBF8L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n11, this, C[MaceElytraTarget.c("g", (int)24125, (long)(0x790E3A896C1B4FE0L ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float s(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2FE23DF6C8FFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, C[MaceElytraTarget.c("g", (int)7321, (long)(0x34C87F1655E60E54L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float H(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2077A8672A8FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, C[MaceElytraTarget.c("g", (int)11676, (long)(0x2C5B392A8426DD24L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float vc(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ e;
        long l11 = l10 ^ 0x10B6FFAD6762L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n11, this, C[MaceElytraTarget.c("g", (int)8718, (long)(0x740B53A973289F68L ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float w(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x41752FD4A6E0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, C[MaceElytraTarget.c("g", (int)5551, (long)(0x1B4E27207966E95AL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float vs(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ e;
        long l11 = l10 ^ 0x6574C4945E90L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n11, this, C[MaceElytraTarget.c("g", (int)6602, (long)(0x629F838B35099D48L ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float vJ(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x7C4277530937L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n11, this, C[MaceElytraTarget.c("g", (int)932, (long)(0x403B5B72EB3050AFL ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float vx(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x96639E266F7L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n13, this, C[MaceElytraTarget.c("g", (int)14504, (long)(0x47AF4DD583C4845FL ^ l10))], (short)n14, n15)).floatValue();
    }

    private final float A(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x5B415412F3D6L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n12, this, C[MaceElytraTarget.c("g", (int)23915, (long)(0x1C623DA43691F488L ^ l10))], (short)n13, n14)).floatValue();
    }

    private final float V(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x5CD3915A1258L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)g.k((short)n10, this, C[MaceElytraTarget.c("g", (int)20239, (long)(0x18A7A8438A850740L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float T(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x6F5E5C483FD7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)l.k((short)n10, this, C[MaceElytraTarget.c("g", (int)7167, (long)(0x4BA2679857EA7E30L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float vO(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ e;
        long l12 = l11 ^ 0x15D3E8874F94L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, C[MaceElytraTarget.c("g", (int)20893, (long)(0x36F460FEEB6EC407L ^ l11))], (short)n11, n12)).floatValue();
    }

    private final float u(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x31554C0C4B30L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n10, this, C[MaceElytraTarget.c("g", (int)4106, (long)(0x3F8802698E108105L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float vg(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x493C3930742CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)q.k((short)n10, this, C[MaceElytraTarget.c("g", (int)27408, (long)(0x5F64E7DFB81EC51AL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float Q(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x23DACDFFD6EBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)b.k((short)n10, this, C[MaceElytraTarget.c("g", (int)29248, (long)(0x374ABD25F5667E95L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float vR(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x68BAC8683ABL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)r.k((short)n11, this, C[MaceElytraTarget.c("g", (int)27934, (long)(0x4B45B71EA651B4B8L ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float b(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x538C0A4F8CD8L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n13, this, C[MaceElytraTarget.c("g", (int)2424, (long)(0x5E7312CEDB88DFACL ^ l10))], (short)n14, n15)).floatValue();
    }

    private final float i(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x55F26A1A775L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, C[MaceElytraTarget.c("g", (int)7402, (long)(0x59D652D5FD65E1AEL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float U(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x9E817DEEBC3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, C[MaceElytraTarget.c("g", (int)26731, (long)(0x19C375DA5BE8598AL ^ l10))], (short)n11, n12)).floatValue();
    }

    @Flow(priority=-10)
    private final void n(PlayerUpdateEvent playerUpdateEvent) {
        block101: {
            MaceElytraTarget oo2;
            long l10;
            block100: {
                int n10;
                block98: {
                    CallSite callSite;
                    long l11;
                    long l12;
                    block99: {
                        int n11;
                        long l13;
                        long l14;
                        long l15;
                        long l16;
                        block94: {
                            int n12;
                            block95: {
                                block97: {
                                    KeyBinding keyBinding;
                                    long l17;
                                    block96: {
                                        int n13;
                                        int n14;
                                        int n15;
                                        block90: {
                                            block91: {
                                                block93: {
                                                    block92: {
                                                        block88: {
                                                            long l18;
                                                            block89: {
                                                                block85: {
                                                                    block87: {
                                                                        block86: {
                                                                            block84: {
                                                                                int n16;
                                                                                SearchInvResult s12;
                                                                                block83: {
                                                                                    block80: {
                                                                                        block82: {
                                                                                            block81: {
                                                                                                block79: {
                                                                                                    int n17;
                                                                                                    long l19;
                                                                                                    block78: {
                                                                                                        block77: {
                                                                                                            Aura od2;
                                                                                                            block76: {
                                                                                                                int n18;
                                                                                                                int n19;
                                                                                                                int n20;
                                                                                                                int n21;
                                                                                                                long l20;
                                                                                                                block74: {
                                                                                                                    long l21;
                                                                                                                    block75: {
                                                                                                                        long l22 = l12 = e ^ 0xFE2557070C6L;
                                                                                                                        l16 = l22 ^ 0x34AC3F7B8A2DL;
                                                                                                                        l20 = l22 ^ 0x5C600D18F4F0L;
                                                                                                                        long l23 = l22 ^ 0x163EB586FAFEL;
                                                                                                                        n15 = (int)(l23 >>> 48);
                                                                                                                        n14 = (int)(l23 << 16 >>> 48);
                                                                                                                        n13 = (int)(l23 << 32 >>> 32);
                                                                                                                        l15 = l22 ^ 0x1F771FC4BF7EL;
                                                                                                                        long l24 = l22 ^ 0x7011FF315372L;
                                                                                                                        n21 = (int)(l24 >>> 32);
                                                                                                                        n20 = (int)(l24 << 32 >>> 48);
                                                                                                                        n19 = (int)(l24 << 48 >>> 48);
                                                                                                                        l10 = l22 ^ 0x3B62332C7BA4L;
                                                                                                                        l14 = l22 ^ 0x4622D76FB38BL;
                                                                                                                        l17 = l22 ^ 0x1CEDDB4B82F6L;
                                                                                                                        l21 = l22 ^ 0x18EB84953F15L;
                                                                                                                        l19 = l22 ^ 0xD22CE74053FL;
                                                                                                                        l13 = l22 ^ 0x2A08BF2297F0L;
                                                                                                                        l11 = l22 ^ 0x2807D7A75ADEL;
                                                                                                                        l18 = l22 ^ 0x58F93F36B7C7L;
                                                                                                                        callSite = ReflectionInterop.a("A", (long)-8513961084960280225L, (long)l12);
                                                                                                                        try {
                                                                                                                            n18 = S;
                                                                                                                            if (callSite == null) break block74;
                                                                                                                            if (n18 <= 0) break block75;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                                        }
                                                                                                                        int n22 = S;
                                                                                                                        S = n22 + -1;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    n18 = ItemUtil.I.p(l21);
                                                                                                                }
                                                                                                                n11 = n18;
                                                                                                                Item[] itemArray = new Item[1];
                                                                                                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)((Object)MaceElytraTarget.b("n", (int)23807, (long)(0x452616391EA0D95EL ^ l12))));
                                                                                                                s12 = ItemUtil.I.Q(n21, (short)n20, itemArray, n19);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        od2 = Aura.B;
                                                                                                                        if (callSite == null) break block76;
                                                                                                                        if (!od2.Z(l20)) break block77;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                                    }
                                                                                                                    od2 = Aura.B;
                                                                                                                }
                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                if (od2.hL() == null) break block77;
                                                                                                                n17 = 1;
                                                                                                                break block78;
                                                                                                            }
                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                            }
                                                                                                        }
                                                                                                        n17 = 0;
                                                                                                    }
                                                                                                    int n23 = n17;
                                                                                                    try {
                                                                                                        try {
                                                                                                            n16 = n23;
                                                                                                            if (callSite == null) break block79;
                                                                                                            if (n16 == 0) break block80;
                                                                                                        }
                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                        }
                                                                                                        Vec3d vec3d = Mc.f(l16).getEyePos();
                                                                                                        Entity entity = Aura.B.hL();
                                                                                                        Intrinsics.checkNotNull(entity);
                                                                                                        double d10 = vec3d.distanceTo(this.W(l19, entity)) - 4.0;
                                                                                                        n16 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (callSite == null) break block81;
                                                                                                        if (n16 >= 0) break block80;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                    }
                                                                                                    double d11 = Mc.f((long)l16).getVelocity().y - -1.0;
                                                                                                    n16 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (callSite == null) break block82;
                                                                                                    if (n16 >= 0) break block80;
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                                }
                                                                                                n16 = EntityUtil23.V.Z();
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            if (callSite == null) break block83;
                                                                                            if (n16 > 0) break block80;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                        }
                                                                                        n16 = 1;
                                                                                        break block83;
                                                                                    }
                                                                                    n16 = 0;
                                                                                }
                                                                                n12 = n16;
                                                                                try {
                                                                                    try {
                                                                                        n10 = n11;
                                                                                        if (callSite == null) break block84;
                                                                                        if (n10 < 0) break block85;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                    }
                                                                                    n10 = s12.y() ? 1 : 0;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (callSite == null) break block86;
                                                                                    if (n10 == 0) break block85;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                                }
                                                                                n10 = Mc.f(l16).isTouchingWater() ? 1 : 0;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (callSite == null) break block87;
                                                                                if (n10 != 0) break block85;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                            }
                                                                            n10 = Mc.f(l16).isInLava() ? 1 : 0;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (callSite == null) break block88;
                                                                        if (n10 == 0) break block89;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            n10 = this.j(l18) ? 1 : 0;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (callSite == null) break block90;
                                                                                if (n10 == 0) break block91;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                            }
                                                                            n10 = Mc.f(l16).isUsingItem() ? 1 : 0;
                                                                            if (callSite == null) break block90;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                        }
                                                                        if (n10 == 0) break block91;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                    }
                                                                    n10 = Mc.f(l16).getMainHandStack().getComponents().contains(DataComponentTypes.FOOD) ? 1 : 0;
                                                                    if (callSite == null) break block92;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                                }
                                                                if (n10 != 0) break block93;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                            }
                                                            n10 = Mc.f(l16).getMainHandStack().getComponents().contains(DataComponentTypes.POTION_CONTENTS) ? 1 : 0;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                        }
                                                    }
                                                    try {
                                                        if (callSite == null) break block90;
                                                        if (n10 == 0) break block91;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                    }
                                                }
                                                return;
                                            }
                                            n10 = Mc.f(l16).isOnGround() ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (callSite == null) break block94;
                                                        if (n10 == 0) break block95;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                    }
                                                    keyBinding = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).options.jumpKey;
                                                    if (callSite == null) break block96;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                                }
                                                if (keyBinding.isPressed()) break block97;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                            }
                                            keyBinding = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).options.jumpKey;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                        }
                                    }
                                    keyBinding.setPressed(true);
                                    LambdaFn01.K(LambdaFn01.V, 3, (byte)0, false, MaceElytraTarget::L, (int)MaceElytraTarget.c("g", (int)15295, (long)(0x47D1AE2176131B51L ^ l12)), l17, null);
                                }
                                return;
                            }
                            n10 = n12;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (callSite == null) break block98;
                                                if (n10 != 0) break block99;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                            }
                                            n10 = Mc.f(l16).isGliding() ? 1 : 0;
                                            if (callSite == null) break block98;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                        }
                                        if (n10 != 0) break block99;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                    }
                                    n10 = L.z(this.M(l14), l13) ? 1 : 0;
                                    if (callSite == null) break block98;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                                }
                                if (n10 == 0) break block99;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                            }
                            this.x(n11, l15);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                        }
                    }
                    try {
                        oo2 = this;
                        if (callSite == null) break block100;
                        n10 = oo2.ve(l11) ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8557153631863477190L, (long)l12);
                    }
                }
                if (n10 == 0) break block101;
                oo2 = this;
            }
            oo2.W(l10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void W(long var1Fixall) {
        block39: {
            block40: {
                block35: {
                    block36: {
                        block37: {
                            block38: {
                                block32: {
                                    block34: {
                                        block33: {
                                            block30: {
                                                block31: {
                                                    block29: {
                                                        EnumHolder135 = var1Fixall = MaceElytraTarget.e ^ var1Fixall;
                                                        Proxy = EnumHolder135 ^ 93571925399612L;
                                                        var3_2 = Proxy >>> 16;
                                                        var5_3 = (int)(Proxy << 48 >>> 48);
                                                        var6_4 = EnumHolder135 ^ 121591180587952L;
                                                        var8_5 = EnumHolder135 ^ 76246890973544L;
                                                        var10_6 = EnumHolder135 ^ 103341992472145L;
                                                        var12_7 = EnumHolder135 ^ 107296028458894L;
                                                        var14_8 = EnumHolder135 ^ 90763472071878L;
                                                        ShaderManager = EnumHolder135 ^ 52938313177193L;
                                                        var16_9 = (int)(ShaderManager >>> 56);
                                                        var17_10 = ShaderManager << 8 >>> 8;
                                                        var19_11 = EnumHolder135 ^ 10935165513640L;
                                                        var22_12 = ReflectionInterop.a("A", (long)764807593042440730L, (long)var1Fixall);
                                                        try {
                                                            try {
                                                                if (var22_12 == null || (Internal36 = Aura.B.hL()) != null) break block29;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)755359990108450687L, (long)var1Fixall);
                                                            }
                                                            return;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)755359990108450687L, (long)var1Fixall);
                                                        }
                                                    }
                                                    EnumHolder137 = Aura.B.hL();
                                                    Intrinsics.checkNotNull(EnumHolder137);
                                                    ReflectionUtil157 = EnumHolder137.getEyePos().add(0.0, (double)this.P(var10_6), 0.0);
                                                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)MaceElytraTarget.b("n", (int)15531, (long)(5149120246371760731L ^ var1Fixall)));
                                                    var21_13 = ReflectionUtil157;
                                                    var23_14 = Rotation.g.Q((byte)var16_9, var17_10, var21_13);
                                                    try {
                                                        RenderUtil08 = Mc.f(var8_5).getY();
                                                        ItemUtil10 = Aura.B.hL();
                                                        Intrinsics.checkNotNull(ItemUtil10);
                                                        cfr_temp_0 = RenderUtil08 - ItemUtil10.getY() - (double)this.P(var10_6);
                                                        v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        if (var22_12 == null) break block30;
                                                        if (v10 <= 0) break block31;
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw ReflectionInterop.a("A", (Object)v11, (long)755359990108450687L, (long)var1Fixall);
                                                    }
                                                    v10 = (double)true;
                                                    break block30;
                                                }
                                                v10 = (double)false;
                                            }
                                            var24_15 = v10;
                                            try {
                                                try {
                                                    try {
                                                        v12 = EntityUtil23.V.Z();
                                                        if (var22_12 == null) break block32;
                                                        if (v12 > 0) break block33;
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)755359990108450687L, (long)var1Fixall);
                                                    }
                                                    v12 = (int)MaceElytraTarget.V.s(var14_8, (int)MaceElytraTarget.c("g", (int)14183, (long)(2187900526207669471L ^ var1Fixall)));
                                                    if (var22_12 == null) break block32;
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw ReflectionInterop.a("A", (Object)v14, (long)755359990108450687L, (long)var1Fixall);
                                                }
                                                if (v12 != 0) break block34;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw ReflectionInterop.a("A", (Object)v15, (long)755359990108450687L, (long)var1Fixall);
                                            }
                                        }
                                        v12 = 1;
                                        break block32;
                                    }
                                    v12 = 0;
                                }
                                var25_16 = v12;
                                try {
                                    try {
                                        try {
                                            try {
                                                v16 = var25_16;
                                                v17 = var22_12;
                                                if (var1Fixall > 0L) {
                                                    if (v17 == null) break block35;
                                                    if (v16 == 0) break block36;
                                                }
                                                ** GOTO lbl114
                                            }
                                            catch (NumberFormatException v18) {
                                                throw ReflectionInterop.a("A", (Object)v18, (long)755359990108450687L, (long)var1Fixall);
                                            }
                                            v19 = MaceElytraTarget.O;
                                            if (var22_12 == null) break block37;
                                        }
                                        catch (NumberFormatException v20) {
                                            throw ReflectionInterop.a("A", (Object)v20, (long)755359990108450687L, (long)var1Fixall);
                                        }
                                        if (!v19) {
                                        }
                                        break block38;
                                    }
                                    catch (NumberFormatException v21) {
                                        throw ReflectionInterop.a("A", (Object)v21, (long)755359990108450687L, (long)var1Fixall);
                                    }
                                    ElytraTarget.S.k(var19_11, this.vv(var12_7), this.K(var3_2, (short)var5_3));
                                }
                                catch (NumberFormatException v22) {
                                    throw ReflectionInterop.a("A", (Object)v22, (long)755359990108450687L, (long)var1Fixall);
                                }
                            }
                            v19 = true;
                        }
                        MaceElytraTarget.O = v19;
                    }
                    v16 = (int)var24_15;
                }
                try {
                    try {
                        if (var1Fixall < 0L) break block39;
                        v17 = var22_12;
lbl114:
                        // WatermarkWidget sources

                        if (v17 == null) break block39;
                        if (v16 == 0) break block40;
                    }
                    catch (NumberFormatException v23) {
                        throw ReflectionInterop.a("A", (Object)v23, (long)755359990108450687L, (long)var1Fixall);
                    }
                    MaceElytraTarget.O = false;
                }
                catch (NumberFormatException v24) {
                    throw ReflectionInterop.a("A", (Object)v24, (long)755359990108450687L, (long)var1Fixall);
                }
            }
            v16 = (int)MaceElytraTarget.O;
        }
        try {
            if (v16 != 0) {
                InputManager.Z.j(var6_4, var23_14, (int)MaceElytraTarget.c("g", (int)5143, (long)(3955458914014738316L ^ var1Fixall)));
            }
        }
        catch (NumberFormatException v25) {
            throw ReflectionInterop.a("A", (Object)v25, (long)755359990108450687L, (long)var1Fixall);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void x(int var1Fixall, long var2_2) {
        block9: {
            block10: {
                block8: {
                    EnumHolder135 = var2_2 = MaceElytraTarget.e ^ var2_2;
                    var4_3 = EnumHolder135 ^ 116196504289744L;
                    var6_4 = EnumHolder135 ^ 86478363804505L;
                    Proxy = ReflectionInterop.a("A", (long)-3582894561867319616L, (long)var2_2);
                    GuiMove.t.A(true);
                    var8_5 = Proxy;
                    try {
                        try {
                            if (var8_5 == null) break block8;
                            if (var1Fixall >= MaceElytraTarget.c("g", (int)29835, (long)(3199627148569580532L ^ var2_2))) {
                            }
                            ** GOTO lbl24
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-3557359931191710811L, (long)var2_2);
                        }
                        this.P(var6_4, var1Fixall - MaceElytraTarget.c("g", (int)8206, (long)(3597238514494195555L ^ var2_2)));
                    }
                    catch (NumberFormatException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-3557359931191710811L, (long)var2_2);
                    }
                }
                try {
                    if (var2_2 <= 0L) break block9;
                    if (var8_5 != null) break block10;
lbl24:
                    // WatermarkWidget sources

                    this.b(var1Fixall, var4_3);
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-3557359931191710811L, (long)var2_2);
                }
            }
            GuiMove.t.A(false);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void b(int var1Fixall, long var2_2) {
        block18: {
            block19: {
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                EnumHolder135 = var2_2 = MaceElytraTarget.e ^ var2_2;
                                Proxy = EnumHolder135 ^ 90399639479767L;
                                var4_3 = Proxy >>> 16;
                                var6_4 = (int)(Proxy << 48 >>> 48);
                                var7_5 = EnumHolder135 ^ 73071283401859L;
                                ShaderManager = EnumHolder135 ^ 111186120982193L;
                                var9_6 = (int)(ShaderManager >>> 32);
                                var10_7 = ShaderManager << 32 >>> 32;
                                var12_8 = EnumHolder135 ^ 82184200967453L;
                                var14_9 = EnumHolder135 ^ 76676378584707L;
                                var16_10 = EnumHolder135 ^ 102055867509086L;
                                var18_11 = EnumHolder135 ^ 112942247871077L;
                                var20_12 = EnumHolder135 ^ 16353853313603L;
                                var22_13 = EnumHolder135 ^ 105395318129641L;
                                Internal36 = ReflectionInterop.a("A", (long)-615265431516016655L, (long)var2_2);
                                EntityUtil17.G(var1Fixall, 0, var9_6, null, false, (int)MaceElytraTarget.c("g", (int)2875, (long)(6695888214858913150L ^ var2_2)), var10_7, null);
                                var24_14 = Internal36;
                                try {
                                    try {
                                        EntityUtil17.G((int)MaceElytraTarget.c("g", (int)27472, (long)(1509575184127538446L ^ var2_2)), 0, var9_6, null, false, (int)MaceElytraTarget.c("g", (int)8718, (long)(8361849986003434590L ^ var2_2)), var10_7, null);
                                        ReflectionUtil156 = this.t(var22_13);
                                        if (var24_14 == null) break block14;
                                        if (ReflectionUtil156 != 0) break block15;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-607822375717891436L, (long)var2_2);
                                    }
                                    EntityUtil17.G(var1Fixall, 0, var9_6, null, true, (int)MaceElytraTarget.c("g", (int)27472, (long)(1509575184127538446L ^ var2_2)), var10_7, null);
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-607822375717891436L, (long)var2_2);
                                }
                            }
                            ElytraSwap.P.x(true);
                            Mc.f(var7_5).startGliding();
                            VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var7_5), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var12_8);
                            ReflectionUtil156 = (int)MaceElytraTarget.s.z(this.vB(var14_9), var16_10);
                        }
                        try {
                            try {
                                ReflectionUtil157 = var24_14;
                                if (var2_2 > 0L) {
                                    if (ReflectionUtil157 == null) break block16;
                                    if (ReflectionUtil156 != 0) {
                                    }
                                    break block17;
                                }
                                ** GOTO lbl61
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-607822375717891436L, (long)var2_2);
                            }
                            ElytraTarget.S.k(var20_12, this.vv(var18_11), this.K(var4_3, (short)var6_4));
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-607822375717891436L, (long)var2_2);
                        }
                    }
                    ReflectionUtil156 = this.t(var22_13);
                }
                try {
                    try {
                        ReflectionUtil157 = var24_14;
lbl61:
                        // WatermarkWidget sources

                        if (ReflectionUtil157 == null) break block18;
                        if (ReflectionUtil156 != 0) break block19;
                    }
                    catch (NumberFormatException v10) {
                        throw ReflectionInterop.a("A", (Object)v10, (long)-607822375717891436L, (long)var2_2);
                    }
                    EntityUtil17.G(var1Fixall, 0, var9_6, null, false, (int)MaceElytraTarget.c("g", (int)8718, (long)(8361849986003434590L ^ var2_2)), var10_7, null);
                }
                catch (NumberFormatException v11) {
                    throw ReflectionInterop.a("A", (Object)v11, (long)-607822375717891436L, (long)var2_2);
                }
            }
            EntityUtil17.G((int)MaceElytraTarget.c("g", (int)27472, (long)(1509575184127538446L ^ var2_2)), 0, var9_6, null, false, (int)MaceElytraTarget.c("g", (int)8718, (long)(8361849986003434590L ^ var2_2)), var10_7, null);
            ReflectionUtil156 = var1Fixall;
        }
        EntityUtil17.G(ReflectionUtil156, 0, var9_6, null, true, (int)MaceElytraTarget.c("g", (int)27472, (long)(1509575184127538446L ^ var2_2)), var10_7, null);
    }

    private final void P(long l10, int n10) {
        int n11;
        long l11;
        int n12;
        block5: {
            block6: {
                long l13 = l10 = e ^ l10;
                l13 = l13 ^ 0x753F051D275EL;
                long l14 = l13 >>> 16;
                int n13 = (int)(l13 << 48 >>> 48);
                long l15 = l12 ^ 0x657DF098F60AL;
                long l16 = l12 ^ 0x174458431F88L;
                n12 = (int)(l16 >>> 32);
                l11 = l16 << 32 >>> 32;
                long l17 = l12 ^ 0x6DB7CB61D794L;
                long l18 = l12 ^ 0x62B45735E40AL;
                long l19 = l12 ^ 0x7BD970C1EBD7L;
                long l20 = l12 ^ 0x41B0A1EB80ECL;
                long l21 = l12 ^ 0x29D766E510CAL;
                EntityUtil17.K((int)MaceElytraTarget.c("g", (int)27472, (long)(0x14F331A908D1B787L ^ l10)), n10, SlotActionType.SWAP, true, n12, l11);
                ElytraSwap.P.x(true);
                CallSite callSite = ReflectionInterop.a("A", (long)-720852668266705544L, (long)l10);
                Mc.f(l15).startGliding();
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l15), ClientCommandC2SPacket.Mode.START_FALL_FLYING), l17);
                CallSite callSite2 = callSite;
                try {
                    try {
                        n11 = s.z(this.vB(l18), l19);
                        if (callSite2 == null) break block5;
                        if (n11 != false) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-785398963666284515L, (long)l10);
                    }
                    ElytraTarget.S.k(l21, this.vv(l20), this.K(l14, (short)n13));
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-785398963666284515L, (long)l10);
                }
            }
            n11 = MaceElytraTarget.c("g", (int)27472, (long)(0x14F331A908D1B787L ^ l10));
        }
        EntityUtil17.K(n11, n10, SlotActionType.SWAP, true, n12, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void T(FireWorkVelocityEvent var1Fixall) {
        block39: {
            block46: {
                block45: {
                    block42: {
                        block43: {
                            block44: {
                                block40: {
                                    block41: {
                                        block37: {
                                            block38: {
                                                block36: {
                                                    block35: {
                                                        block34: {
                                                            block47: {
                                                                block33: {
                                                                    block32: {
                                                                        EnumHolder135 = var2_2 = MaceElytraTarget.e ^ 61578699649446L;
                                                                        var4_3 = EnumHolder135 ^ 101731810056340L;
                                                                        var6_4 = EnumHolder135 ^ 3637880245069L;
                                                                        var8_5 = EnumHolder135 ^ 118211205674384L;
                                                                        var10_6 = EnumHolder135 ^ 131150260971630L;
                                                                        var12_7 = EnumHolder135 ^ 62003540631045L;
                                                                        Proxy = ReflectionInterop.a("A", (long)5240046346849071167L, (long)var2_2);
                                                                        var1Fixall.cancel();
                                                                        var14_8 = Proxy;
                                                                        try {
                                                                            try {
                                                                                ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                                if (var14_8 == null) break block32;
                                                                                Internal36 = Mc.f(var6_4).getRotationVector();
                                                                                Intrinsics.checkNotNullExpressionValue(Internal36, (String)MaceElytraTarget.b("n", (int)17844, (long)(8734638858836836611L ^ var2_2)));
                                                                                if (!ShaderManager.call(Internal36)) break block33;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5214840710567669082L, (long)var2_2);
                                                                            }
                                                                            ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder136) {
                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5214840710567669082L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    EnumHolder137 = ShaderManager.getVector();
                                                                    break block47;
                                                                }
                                                                ReflectionUtil157 = Mc.f(var6_4).getRotationVector();
                                                                EnumHolder137 = ReflectionUtil157;
                                                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)MaceElytraTarget.b("n", (int)32691, (long)(5205059910069566313L ^ var2_2)));
                                                            }
                                                            var15_9 = EnumHolder137;
                                                            try {
                                                                try {
                                                                    RenderUtil08 = this;
                                                                    if (var14_8 == null) break block34;
                                                                    if (!RenderUtil08.I(var12_7)) break block35;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5214840710567669082L, (long)var2_2);
                                                                }
                                                                RenderUtil08 = this;
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw ReflectionInterop.a("A", (Object)v10, (long)5214840710567669082L, (long)var2_2);
                                                            }
                                                        }
                                                        RenderUtil08.p(var4_3);
                                                    }
                                                    var16_10 = Math.abs((float)Math.toDegrees(-Math.atan2(var15_9.y, Math.hypot(var15_9.x, var15_9.z))));
                                                    try {
                                                        try {
                                                            v11 = Blink.B.Z(var8_5);
                                                            if (var14_8 == null) break block36;
                                                            if (!v11) {
                                                            }
                                                            ** GOTO lbl71
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw ReflectionInterop.a("A", (Object)v12, (long)5214840710567669082L, (long)var2_2);
                                                        }
                                                        v11 = this.S(var10_6);
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)5214840710567669082L, (long)var2_2);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var14_8 == null) break block37;
                                                        if (v11) break block38;
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw ReflectionInterop.a("A", (Object)v14, (long)5214840710567669082L, (long)var2_2);
                                                    }
lbl71:
                                                    // WatermarkWidget sources

                                                    v15 = 0.1f;
                                                    break block39;
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw ReflectionInterop.a("A", (Object)v16, (long)5214840710567669082L, (long)var2_2);
                                                }
                                            }
                                            v11 = this.I(var12_7);
                                        }
                                        try {
                                            v17 = v11 != false ? MaceElytraTarget.y : ElytraTarget.S.C();
                                        }
                                        catch (NumberFormatException v18) {
                                            throw ReflectionInterop.a("A", (Object)v18, (long)5214840710567669082L, (long)var2_2);
                                        }
                                        var19_11 = ((Map)v17).entrySet();
                                        var20_12 = var19_11.iterator();
                                        try {
                                            try {
                                                v19 = var20_12;
                                                if (var14_8 == null) break block40;
                                                if (v19.hasNext()) break block41;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw ReflectionInterop.a("A", (Object)v20, (long)5214840710567669082L, (long)var2_2);
                                            }
                                            v21 = null;
                                            break block42;
                                        }
                                        catch (NumberFormatException v22) {
                                            throw ReflectionInterop.a("A", (Object)v22, (long)5214840710567669082L, (long)var2_2);
                                        }
                                    }
                                    v19 = var20_12.next();
                                }
                                var21_13 /* !! */  = v19;
                                try {
                                    try {
                                        v23 = var20_12;
                                        if (var14_8 == null) break block43;
                                        if (v23.hasNext()) break block44;
                                    }
                                    catch (NumberFormatException v24) {
                                        throw ReflectionInterop.a("A", (Object)v24, (long)5214840710567669082L, (long)var2_2);
                                    }
                                    v21 = var21_13 /* !! */ ;
                                    break block42;
                                }
                                catch (NumberFormatException v25) {
                                    throw ReflectionInterop.a("A", (Object)v25, (long)5214840710567669082L, (long)var2_2);
                                }
                            }
                            v23 = var21_13 /* !! */ ;
                        }
                        var22_14 = (Map.Entry)v23;
                        var23_16 = false;
                        var22_15 = Math.abs(var16_10 - ((Number)var22_14.getKey()).floatValue());
                        do {
                            var23_17 = var20_12.next();
                            var24_19 = (Map.Entry)var23_17;
                            var25_20 = false;
                            var24_18 = Math.abs(var16_10 - ((Number)var24_19.getKey()).floatValue());
                            if (Float.compare(var22_15, var24_18) <= 0) continue;
                            var21_13 /* !! */  = var23_17;
                            var22_15 = var24_18;
                        } while (var20_12.hasNext());
                        v21 = var21_13 /* !! */ ;
                    }
                    try {
                        try {
                            v26 /* !! */  = (Map.Entry)v21;
                            if (var14_8 == null) break block45;
                            v27 = v26 /* !! */ ;
                            if (v26 /* !! */  == null) break block46;
                        }
                        catch (NumberFormatException v28) {
                            throw ReflectionInterop.a("A", (Object)v28, (long)5214840710567669082L, (long)var2_2);
                        }
                        v26 /* !! */  = v27.getValue();
                    }
                    catch (NumberFormatException v29) {
                        throw ReflectionInterop.a("A", (Object)v29, (long)5214840710567669082L, (long)var2_2);
                    }
                }
                v15 = ((Number)v26 /* !! */ ).floatValue();
                break block39;
            }
            v15 = 0.1f;
        }
        var17_21 = v15;
        var18_22 = 1.5f;
        var1Fixall.setVelocity(Mc.f(var6_4).getVelocity().add(var15_9.x * (double)var17_21 + (var15_9.x * (double)var18_22 - Mc.f((long)var6_4).getVelocity().x) * 0.5, var15_9.y * (double)var17_21 + (var15_9.y * (double)var18_22 - Mc.f((long)var6_4).getVelocity().y) * 0.5, var15_9.z * (double)var17_21 + (var15_9.z * (double)var18_22 - Mc.f((long)var6_4).getVelocity().z) * 0.5));
    }

    @Flow
    private final void S(SetPoseEvent setPoseEvent) {
        setPoseEvent.cancel();
        setPoseEvent.setPose(EntityPose.STANDING);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void m(ReceivePacket var1Fixall) {
        block43: {
            block50: {
                block49: {
                    block48: {
                        block47: {
                            block46: {
                                block45: {
                                    block44: {
                                        block42: {
                                            var2_2 = MaceElytraTarget.e ^ 31339936646917L;
                                            var4_3 = ReflectionInterop.a("A", (long)9086934610629854876L, (long)var2_2);
                                            try {
                                                try {
                                                    EnumHolder135 = var1Fixall.getPacket();
                                                    if (var4_3 == null) break block42;
                                                    if (!(EnumHolder135 instanceof PlaySoundS2CPacket)) break block43;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw ReflectionInterop.a("A", (Object)Proxy, (long)9150735544524708857L, (long)var2_2);
                                                }
                                                EnumHolder135 = var1Fixall.getPacket();
                                            }
                                            catch (NumberFormatException ShaderManager) {
                                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)9150735544524708857L, (long)var2_2);
                                            }
                                        }
                                        Internal36 = ((PlaySoundS2CPacket)EnumHolder135).getSound();
                                        Intrinsics.checkNotNullExpressionValue(Internal36, (String)MaceElytraTarget.b("n", (int)8142, (long)(5838199431242509816L ^ var2_2)));
                                        var5_4 = Internal36;
                                        try {
                                            try {
                                                ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA);
                                                if (var4_3 == null) break block44;
                                                if (!ReflectionUtil156) {
                                                }
                                                ** GOTO lbl113
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)9150735544524708857L, (long)var2_2);
                                            }
                                            ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE);
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)9150735544524708857L, (long)var2_2);
                                        }
                                    }
                                    try {
                                        try {
                                            if (var4_3 == null) break block45;
                                            if (!ReflectionUtil156) {
                                            }
                                            ** GOTO lbl113
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)9150735544524708857L, (long)var2_2);
                                        }
                                        ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND);
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)9150735544524708857L, (long)var2_2);
                                    }
                                }
                                try {
                                    try {
                                        if (var4_3 == null) break block46;
                                        if (!ReflectionUtil156) {
                                        }
                                        ** GOTO lbl113
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)9150735544524708857L, (long)var2_2);
                                    }
                                    ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_GOLD);
                                }
                                catch (NumberFormatException v10) {
                                    throw ReflectionInterop.a("A", (Object)v10, (long)9150735544524708857L, (long)var2_2);
                                }
                            }
                            try {
                                try {
                                    if (var4_3 == null) break block47;
                                    if (!ReflectionUtil156) {
                                    }
                                    ** GOTO lbl113
                                }
                                catch (NumberFormatException v11) {
                                    throw ReflectionInterop.a("A", (Object)v11, (long)9150735544524708857L, (long)var2_2);
                                }
                                ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_IRON);
                            }
                            catch (NumberFormatException v12) {
                                throw ReflectionInterop.a("A", (Object)v12, (long)9150735544524708857L, (long)var2_2);
                            }
                        }
                        try {
                            try {
                                if (var4_3 == null) break block48;
                                if (!ReflectionUtil156) {
                                }
                                ** GOTO lbl113
                            }
                            catch (NumberFormatException v13) {
                                throw ReflectionInterop.a("A", (Object)v13, (long)9150735544524708857L, (long)var2_2);
                            }
                            ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC);
                        }
                        catch (NumberFormatException v14) {
                            throw ReflectionInterop.a("A", (Object)v14, (long)9150735544524708857L, (long)var2_2);
                        }
                    }
                    try {
                        try {
                            if (var4_3 == null) break block49;
                            if (!ReflectionUtil156) {
                            }
                            ** GOTO lbl113
                        }
                        catch (NumberFormatException v15) {
                            throw ReflectionInterop.a("A", (Object)v15, (long)9150735544524708857L, (long)var2_2);
                        }
                        ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_CHAIN);
                    }
                    catch (NumberFormatException v16) {
                        throw ReflectionInterop.a("A", (Object)v16, (long)9150735544524708857L, (long)var2_2);
                    }
                }
                try {
                    try {
                        if (var4_3 == null) break block50;
                        if (!ReflectionUtil156) {
                        }
                        ** GOTO lbl113
                    }
                    catch (NumberFormatException v17) {
                        throw ReflectionInterop.a("A", (Object)v17, (long)9150735544524708857L, (long)var2_2);
                    }
                    ReflectionUtil156 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER);
                }
                catch (NumberFormatException v18) {
                    throw ReflectionInterop.a("A", (Object)v18, (long)9150735544524708857L, (long)var2_2);
                }
            }
            try {
                if (!ReflectionUtil156) break block43;
lbl113:
                // 8 sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException v19) {
                throw ReflectionInterop.a("A", (Object)v19, (long)9150735544524708857L, (long)var2_2);
            }
        }
    }

    @Flow
    private final void b(SendPacket sendPacket) {
        block20: {
            Object object;
            block25: {
                long l10;
                block26: {
                    block24: {
                        CallSite callSite;
                        block23: {
                            block22: {
                                long l11;
                                block21: {
                                    long l12;
                                    block19: {
                                        long l13 = l10 = e ^ 0x481524DC000BL;
                                        long l14 = l13 ^ 0x60DA29A967C5L;
                                        l11 = l13 ^ 0x31C678539998L;
                                        l12 = l13 ^ 0xE4F587C4DD1L;
                                        callSite = ReflectionInterop.a("A", (long)-498471877235375726L, (long)l10);
                                        try {
                                            try {
                                                object = sendPacket.getPacket() instanceof PlayerInteractEntityC2SPacket;
                                                if (callSite == null) break block19;
                                                if (object != 0) {
                                                }
                                                break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                            }
                                            object = Criticals.B.o(l14, (PlayerInteractEntityC2SPacket)sendPacket.getPacket());
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                        }
                                    }
                                    try {
                                        try {
                                            if (callSite == null) break block21;
                                            if (object == 0) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                        }
                                        object = this.f(l12);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                    }
                                }
                                try {
                                    try {
                                        if (callSite == null) break block22;
                                        if (object == 0) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                    }
                                    object = Intrinsics.areEqual(Criticals.B.n((PlayerInteractEntityC2SPacket)sendPacket.getPacket(), l11), Aura.B.hL());
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                }
                            }
                            try {
                                try {
                                    if (callSite == null) break block23;
                                    if (object == 0) break block24;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                                }
                                double d10 = MovementEngine.v.s() - 3.0;
                                object = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                            }
                        }
                        try {
                            if (callSite == null) break block25;
                            if (object >= 0) break block26;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-435822308075430665L, (long)l10);
                        }
                    }
                    return;
                }
                object = MaceElytraTarget.c("g", (int)31225, (long)(0x325ACF44B902A9CCL ^ l10));
            }
            S = object;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean f(long var1Fixall) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        EnumHolder135 = var1Fixall = MaceElytraTarget.e ^ var1Fixall;
                        var3_2 = EnumHolder135 ^ 119701874789081L;
                        var5_3 = EnumHolder135 ^ 61033735933904L;
                        var7_4 = EnumHolder135 ^ 104791636521229L;
                        Proxy = EnumHolder135 ^ 112979955323158L;
                        var9_5 = (int)(Proxy >>> 48);
                        var10_6 = (int)(Proxy << 16 >>> 48);
                        var11_7 = (int)(Proxy << 32 >>> 32);
                        var12_8 = ReflectionInterop.a("A", (long)5486887027186906274L, (long)var1Fixall);
                        try {
                            try {
                                ShaderManager = this.Z(var7_4);
                                if (var12_8 == null) break block11;
                                if (!ShaderManager) break block12;
                            }
                            catch (NumberFormatException Internal36) {
                                throw ReflectionInterop.a("A", (Object)Internal36, (long)5531512375242959303L, (long)var1Fixall);
                            }
                            ShaderManager = this.c((short)var9_5, (short)var10_6, var11_7);
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5531512375242959303L, (long)var1Fixall);
                        }
                    }
                    try {
                        try {
                            EnumHolder136 = var12_8;
                            if (var1Fixall >= 0L) {
                                if (EnumHolder136 == null) break block13;
                                if (!ShaderManager) break block12;
                            }
                            ** GOTO lbl47
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)5531512375242959303L, (long)var1Fixall);
                        }
                        ReflectionUtil157 = Mc.f(var5_3).getMainHandStack();
                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)MaceElytraTarget.b("n", (int)26498, (long)(2015236059918247815L ^ var1Fixall)));
                        RenderUtil08 = Enchantments.WIND_BURST;
                        Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)MaceElytraTarget.b("n", (int)17917, (long)(8600625157903582658L ^ var1Fixall)));
                        ShaderManager = su.catlean.ItemUtil03.Q(ReflectionUtil157, var3_2, RenderUtil08);
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5531512375242959303L, (long)var1Fixall);
                    }
                }
                try {
                    EnumHolder136 = var12_8;
lbl47:
                    // WatermarkWidget sources

                    if (EnumHolder136 == null) break block14;
                    if (!ShaderManager) break block12;
                }
                catch (NumberFormatException v10) {
                    throw ReflectionInterop.a("A", (Object)v10, (long)5531512375242959303L, (long)var1Fixall);
                }
                ShaderManager = true;
                break block14;
            }
            ShaderManager = false;
        }
        return ShaderManager;
    }

    private final void p(long l10) {
        long l11 = l10 = e ^ l10;
        long l12 = l11 ^ 0x47A0C94BD0D8L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x3C96353E0981L;
        long l14 = l11 ^ 0x19BEBBF8847BL;
        long l15 = l11 ^ 0x60A3EA0A2A39L;
        int n13 = (int)(l15 >>> 48);
        int n14 = (int)(l15 << 16 >>> 32);
        int n15 = (int)(l15 << 48 >>> 48);
        long l16 = l11 ^ 0x4F6D9716AFD6L;
        int n16 = (int)(l16 >>> 32);
        int n17 = (int)(l16 << 32 >>> 48);
        int n18 = (int)(l16 << 48 >>> 48);
        long l17 = l11 ^ 0x5D94B28D85EEL;
        long l18 = l11 ^ 0x55DDA4695722L;
        long l19 = l11 ^ 0x3F3B50A6F5E5L;
        long l20 = l11 ^ 0x40320C033156L;
        long l21 = l11 ^ 0x15098A87C8CDL;
        long l22 = l11 ^ 0x3303A0AFEBF1L;
        long l23 = l11 ^ 0x556A52FE8F6L;
        int n19 = (int)(l23 >>> 32);
        int n20 = (int)(l23 << 32 >>> 48);
        int n21 = (int)(l23 << 48 >>> 48);
        long l24 = l11 ^ 0x93275DE6C9AL;
        int n22 = (int)(l24 >>> 48);
        long l25 = l24 << 16 >>> 16;
        long l26 = l11 ^ 0x1587A4BB45F9L;
        int n23 = (int)(l26 >>> 32);
        int n24 = (int)(l26 << 32 >>> 48);
        int n25 = (int)(l26 << 48 >>> 48);
        long l27 = l11 ^ 0x1A6A31DFA0A5L;
        int n26 = (int)(l27 >>> 48);
        int n27 = (int)(l27 << 16 >>> 32);
        int n28 = (int)(l27 << 48 >>> 48);
        long l28 = l11 ^ 0xC5762F4446CL;
        int n29 = (int)(l28 >>> 48);
        int n30 = (int)(l28 << 16 >>> 48);
        int n31 = (int)(l28 << 32 >>> 32);
        long l29 = l11 ^ 0x2DB4D155683EL;
        long l30 = l11 ^ 0x799559CD7D9EL;
        int n32 = (int)(l30 >>> 48);
        int n33 = (int)(l30 << 16 >>> 48);
        int n34 = (int)(l30 << 32 >>> 32);
        long l31 = l11 ^ 0x73BFC1111CD9L;
        Pair[] pairArray = new Pair[MaceElytraTarget.c("g", (int)11, (long)(0x4FB3D2755B1781EFL ^ l10))];
        pairArray[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(this.x(n19, (short)n20, (short)n21)));
        pairArray[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(this.s(l22)));
        pairArray[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(this.H(l13)));
        pairArray[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(this.vc((char)n29, (char)n30, n31)));
        pairArray[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(this.w(l17)));
        pairArray[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(this.vs((char)n32, (short)n33, n34)));
        pairArray[MaceElytraTarget.c("g", (int)27472, (long)(0x14F3418B222D6AB5L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(this.vJ((char)n13, n14, (char)n15)));
        pairArray[MaceElytraTarget.c("g", (int)757, (long)(0x239EAC23B11030CL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(this.vx(n23, n24, n25)));
        pairArray[MaceElytraTarget.c("g", (int)22635, (long)(0x597D3AFBC34D98BL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(this.A(n10, n11, (short)n12)));
        pairArray[MaceElytraTarget.c("g", (int)23333, (long)(0x10A9DF9B1AE3DADAL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(this.V(l20)));
        pairArray[MaceElytraTarget.c("g", (int)6363, (long)(0x52D91FA554239929L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(this.T(l31)));
        pairArray[MaceElytraTarget.c("g", (int)25040, (long)(0x4338AAEAC2BFE00BL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(this.vO((char)n22, l25)));
        pairArray[MaceElytraTarget.c("g", (int)23574, (long)(0x746669C86AEEDDFCL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(this.u(l29)));
        pairArray[MaceElytraTarget.c("g", (int)18121, (long)(0x1870E2624F19C738L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(this.vg(l18)));
        pairArray[MaceElytraTarget.c("g", (int)8718, (long)(0x740B1568815123E5L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(this.Q(l19)));
        pairArray[MaceElytraTarget.c("g", (int)10645, (long)(0x6EF18C4AFA63A849L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(this.vR((char)n26, n27, (char)n28)));
        pairArray[MaceElytraTarget.c("g", (int)24560, (long)(0x2AB27B269BA2DE03L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(this.b(n16, n17, n18)));
        pairArray[MaceElytraTarget.c("g", (int)13621, (long)(0x385F977F496BB4C9L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(this.i(l14)));
        pairArray[MaceElytraTarget.c("g", (int)32086, (long)(0x76C0F4101CE47C8FL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(this.U(l21)));
        y = MapsKt.hashMapOf(pairArray);
    }

    private static final boolean vS() {
        long l10 = e ^ 0x1ED12FE7BDCCL;
        long l11 = l10 ^ 0x152149F31C1L;
        return Q.vv(l11);
    }

    private static final boolean R() {
        long l10 = e ^ 0xC27E71BBA71L;
        long l11 = l10 ^ 0x2BC265CC9069L;
        return Q.ve(l11);
    }

    private static final boolean r() {
        long l10 = e ^ 0x7797DE39C36FL;
        long l11 = l10 ^ 0x38D17A0ADAA7L;
        return Q.S(l11);
    }

    private static final boolean va() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x2E7C172C5A50L;
                    long l12 = l11 ^ 0x613AB31F4398L;
                    long l13 = l11 ^ 0x2E192CAB75F3L;
                    callSite = ReflectionInterop.a("A", (long)-6679273521770832951L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6653853485017512276L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6653853485017512276L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6653853485017512276L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean y() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x4D16F6F8EA75L;
                    long l12 = l11 ^ 0x25052CBF3BDL;
                    long l13 = l11 ^ 0x4D73CD7FC5D6L;
                    callSite = ReflectionInterop.a("A", (long)1399237896899783660L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1408959179680249481L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1408959179680249481L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1408959179680249481L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean m() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x33CBBD7EF742L;
                    long l12 = l11 ^ 0x7C8D194DEE8AL;
                    long l13 = l11 ^ 0x33AE86F9D8E1L;
                    callSite = ReflectionInterop.a("A", (long)1034818190628091611L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1061404985245035454L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1061404985245035454L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1061404985245035454L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean v() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x325E60FFC4E0L;
                    long l12 = l11 ^ 0x7D18C4CCDD28L;
                    long l13 = l11 ^ 0x323B5B78EB43L;
                    callSite = ReflectionInterop.a("A", (long)4467122490509804921L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4402514515013064732L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4402514515013064732L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4402514515013064732L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean e() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x2BBF756EBE9L;
                    long l12 = l11 ^ 0x4DFD5365F221L;
                    long l13 = l11 ^ 0x2DECCD1C44AL;
                    callSite = ReflectionInterop.a("A", (long)1366658701655009904L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1302084849845401365L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1302084849845401365L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1302084849845401365L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean vw() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x6AA3C92F59BEL;
                    long l12 = l11 ^ 0x25E56D1C4076L;
                    long l13 = l11 ^ 0x6AC6F2A8761DL;
                    callSite = ReflectionInterop.a("A", (long)-6872439425491642329L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6897676943353035454L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6897676943353035454L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6897676943353035454L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean vq() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x648110C78ED2L;
                    long l12 = l11 ^ 0x2BC7B4F4971AL;
                    long l13 = l11 ^ 0x64E42B40A171L;
                    callSite = ReflectionInterop.a("A", (long)8632343733910015819L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8586826819328709166L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8586826819328709166L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8586826819328709166L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Y() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x3AD9766F93C5L;
                    long l12 = l11 ^ 0x759FD25C8A0DL;
                    long l13 = l11 ^ 0x3ABC4DE8BC66L;
                    callSite = ReflectionInterop.a("A", (long)7699854347020964444L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7655511504896823097L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7655511504896823097L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7655511504896823097L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean vi() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x7F83D3DE0A3CL;
                    long l12 = l11 ^ 0x30C577ED13F4L;
                    long l13 = l11 ^ 0x7FE6E859259FL;
                    callSite = ReflectionInterop.a("A", (long)-927136924754310235L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-881418559157496128L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-881418559157496128L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-881418559157496128L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x231B98245A6DL;
                    long l12 = l11 ^ 0x6C5D3C1743A5L;
                    long l13 = l11 ^ 0x237EA3A375CEL;
                    callSite = ReflectionInterop.a("A", (long)-6668853061430715404L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6659188987816491375L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6659188987816491375L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6659188987816491375L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean vQ() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x5CD102A3BFFDL;
                    long l12 = l11 ^ 0x1397A690A635L;
                    long l13 = l11 ^ 0x5CB43924905EL;
                    callSite = ReflectionInterop.a("A", (long)5107933771938840164L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5045633774495638273L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5045633774495638273L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5045633774495638273L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean h() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x25FD8B8B953BL;
                    long l12 = l11 ^ 0x6ABB2FB88CF3L;
                    long l13 = l11 ^ 0x2598B00CBA98L;
                    callSite = ReflectionInterop.a("A", (long)7792775052546184354L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837327695299905991L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837327695299905991L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7837327695299905991L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean vl() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x325680BF54EFL;
                    long l12 = l11 ^ 0x7D10248C4D27L;
                    long l13 = l11 ^ 0x3233BB387B4CL;
                    callSite = ReflectionInterop.a("A", (long)-5912830261623630474L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5974060464385406957L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5974060464385406957L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5974060464385406957L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x47DC08CA56AFL;
                    long l12 = l11 ^ 0x89AACF94F67L;
                    long l13 = l11 ^ 0x47B9334D790CL;
                    callSite = ReflectionInterop.a("A", (long)-5786811340709734602L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5811989729718089133L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5811989729718089133L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5811989729718089133L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean v3() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x54EF3685E7FL;
                    long l12 = l11 ^ 0x4A08575B47B7L;
                    long l13 = l11 ^ 0x52BC8EF71DCL;
                    callSite = ReflectionInterop.a("A", (long)-6385718153289572378L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6374870902050569597L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6374870902050569597L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6374870902050569597L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean J() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x3CC3AB76B9L;
                    long l12 = l11 ^ 0x4F7A67986F71L;
                    long l13 = l11 ^ 0x59F82C591AL;
                    callSite = ReflectionInterop.a("A", (long)-8095402444904040672L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8123950832727201211L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8123950832727201211L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8123950832727201211L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean k() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x3D100B529037L;
                    long l12 = l11 ^ 0x7256AF6189FFL;
                    long l13 = l11 ^ 0x3D7530D5BF94L;
                    callSite = ReflectionInterop.a("A", (long)7577701590930526638L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7624542416165899467L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7624542416165899467L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7624542416165899467L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0x7A062720C109L;
                    long l12 = l11 ^ 0x35408313D8C1L;
                    long l13 = l11 ^ 0x7A631CA7EEAAL;
                    callSite = ReflectionInterop.a("A", (long)4041734808636866704L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4103227829033229813L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4103227829033229813L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4103227829033229813L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean v2() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = e ^ 0xFCE5A52F2B1L;
                    long l12 = l11 ^ 0x4088FE61EB79L;
                    long l13 = l11 ^ 0xFAB61D5DD12L;
                    callSite = ReflectionInterop.a("A", (long)841985854784402216L, (long)l10);
                    try {
                        try {
                            bl2 = Q.S(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)813429903561584205L, (long)l10);
                        }
                        bl2 = Q.I(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)813429903561584205L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)813429903561584205L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final void L() {
        long l10;
        long l11 = l10 = e ^ 0x2BC433543945L;
        long l12 = l11 ^ 0x4B28A4D7610CL;
        long l13 = l11 ^ 0x3218D3A2B37DL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            if (!RenderUtil01.O((int)MaceElytraTarget.c("g", (int)22601, (long)(0x127B490C36093133L ^ l10)), l12)) {
                Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey.setPressed(false);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4558269293632870983L, (long)l10);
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
                        MaceElytraTarget.e = KeyCombiner.a(3398328395101426504L, 6924153855416064242L, MethodHandles.lookup().lookupClass()).a(244722926639810L);
                        EnumHolder135 = var20 = MaceElytraTarget.e ^ 56399614615787L;
                        var22Fixall = EnumHolder135 ^ 18989222164076L;
                        var24_2 = EnumHolder135 ^ 108019663553725L;
                        Proxy = EnumHolder135 ^ 47584233630062L;
                        var26_3 = (int)(Proxy >>> 48);
                        var27_4 = (int)(Proxy << 16 >>> 32);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 59638320265386L;
                        var31_7 = EnumHolder135 ^ 46270280508677L;
                        MaceElytraTarget.U = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[98];
                        var16_11 = 0;
                        var15_12 = "R.\u00d0M\u001f\u00ef5w\u00e9\u00d9\u00f6\r\u00a4\u009f\u0012\u0080z\u00ea\u00c8X\u0013\u00a0\u00f0\u000f_\u00db\u0096\u0014`\u001fH\u009f\u00b6\u0089Yv\u00ac\u00d5VD \u00c4\u00c8\u00c0\u0017\u0010\u0093?\u0001Q\u00de\u00e1\u00a1&a\u00c1\u00f5M4O\u0017\u001a\u00e1\u0002\u00afJ\u00fe'\u0012\f\u00b1\u0087\u0089 \b~ U\u00b6\u00e1\u00be\u00beb\u0011I\u00f9Gf\u0087\u00dc`\u00ecq\u00f6\u009a 3\\j\u0095\u009a\u00f0B6b\u00ed\u0018g\u0085\u008d\b\u00bdwhP\u00fd\u009e\u00e4\u00f1\u00b7\u00c2\u00a1 \u0084\u00bc\u0090M;h\u0094]\u0018'\u0005\u00cfo\u0006P\u0084\u00192\u00a1%Xv\u00ad7\u009a\u00f3 \u00db\u00bd\u000bL\u00afI\u0018}\u00bc\u009fB\u008a\u00fc\u00cd\u00d1]\u008c\u00ba\u0086Y\u009b\u00f8\u00de\f\u001e\u00eb\u0010\u0003E\u00f3\u00ce \u00d6N\u00a3\u009b2\u00e4\u008d\u00dag\u00d9Ws\u00efJ\u00ab?\u00a2\u00e8\u0018\u00e5\u00cez\u0095qnD\u0011\u00d9G\u00ad_m \u008d\u0093\u00bf\u0002\u00e3\u00a7V\u00a69\"\u00e9n\u00ad\u00ff_\u0090k\u00c23\u0097>\u00aa\u0098\u00d3\u00a6\u00ae\u00c7\u00ab\u0099\u00beD\u001c x8\u00a8$]P\t=F6\u0001R\u00c5#*A\u001c.n\u009d\u00fc9_\u00ac\u0015\u00dd}\u00b1P2t\u0083\u0018\u00fapP\u00af6g\u0016\u008aV\u00e7S;\u00f8'\u0084\u00b5\u0014]\u009e\u00d8h\u009a\u00b5\u00f5 \u00c0\u00ab\u0005*\u0095\u00e4\u00d9wk\u00b3g\u00e3\u00c6\u001a5F\u001f\u00a0Q\u00a4\u001c\u00a2\u0080\u00fb\u00d9\u008f\u00fb`\u0093\u009c\u00a61\u0018k5\u00e6\u00ee\u0004\u001c\u0000q\u00d4J\u0012\u00db\u00f4\u00a0\u0084h\u0005q(\u00de\u0092\u00e0\u00b1N \u00af\u0080\"\u001a\u00a8\\\u00ff\u00a7\u00c3\u0085K\f\u00bb\u008f\u00f8\u00df\u00f0\u00b7\u00cf\u00b3]+\u008b\u00de\u0014A\u001e\u00c2M\u008a\u00f7L\u0018\u009dHX\u00e8\u00d3\u00aaO^\u00ec\u0003F\u001ey\u00ac\t<\u000f\u00c8<\u00c7U\u0003\u00de\u00b5\u0018I\u00ee2/6\u00f7\u00b5\u000e\u0017\u00a8-l\u0081b\u00c9\u0089\u0095\u00b9\u00a0\u00ec\u0094\u00b4\u00df\u00c2\u0018X\u00f5\u00a8\u00a0\u0086\\\u00eeR3M\u00b7\u0098\u0016\u008en*v\"o\u00a1N\u00a2\t\u009d \u00af4{\u00d6\u0092V\u00dbv\u00c8=\u00a5\u00fe\u008b,8HJl\u0017D\u007f0p\u0085,YT\u008b\u001b\u0099\u00c1\u00bb p\u0001\u0080\u00d4\u00b0*\u00d4\u00e6\u00f3\u007f\u001c\b\u00bd\u0094\u0001\u00df\u00db\u0018f\u008bA\u0011\u00d5\u008f\u00a1\u0095\u00ed'\f\u00ea\u00ff\u008e p\u00ef\u00cd@\u00f9\u0003i\u00bcOj\\C\u00ff\u00ba\u00dbl\u00b2\u00de\u00f1\u000b\u00d9\u00a3\u0095\u0093\u000e]\\\u008e*\u00cf\u00b2\u0004\u0018\u00ad\u0005\rC\u00c4\u00f7C=\u0010I8E\u00b5\u00a8m\u008e\u008e\u001c\u00cf\u0080\u0090\u00fa\u00a5\u00cc .\u00c1D[S*\t\u00d2\u000b\u001e\u00ea\u0081\u00db\u00d2\u00ce\u00bd\u0081T*\u00b8\u00ae\u00b2\u00a6\u00fa\u001d\u00da\u001db\u00f2\u00e3\u0089\u000b\u0018\u00fc\u00e2\u00c1@\u00cd\u00e2\u000f\u00e1\u0002\u00a9\u0087\u00ca\u00bd\u00e1\u0099\u00a2\u00bdl\u000f\u00d5<C\u000f\u00d8 `\u0001]u\u00adJ\u00bay\u00e5\u0011N66\u00a4m\u0005\u008e\u0002a\u0084!\u0082\u00e5\u00bf\u00b4D\u00bdYu\u00dd$\u00e2\u0018\u00c0\u00e6\u00a6iW\u0083|\u00b7\u00e5s\u00fb $t\u0081lrFvPq6\u00a6$ \u00069\u00b8\u00fc\u0085\u00e7\u00e5\u00bbl\u00a3\u00c1Z1\u00ba//\u00c2F\u00ae\u00c9\u000b\u00bb\u00e6\u00f6\u00b4Av\u0003\u00fd1~\u00e2 \u00c3\u00cb]Y\u00ddp\u009e\b[\u00b2\u008b\u00a8\u0092\n\u00acz:\u0010\\\u00f6\u00f9\u0092cN\u00df\u00a2\u00b2L\u00ce\u0090\u00eb\u00d3(\u00f1\u00cf\u00c0+8G\u001f.\u00e5\u0097^DN\\i\u00f9&r\u00a4\u00ab\u00d8C-|y\r\u0007R\u0005\u00a2{*2W\u001f\u0097\u0096dZ^ \u00ac\u00f7+*\u00e9\u0099$\u00f2\u0087\u00f2\u00c2I\u008c\u0094\u00c3\u00d0\u00afUSR\u0001l\u00fc\u0088\u00d6L\u0095\u0085p|\u001a\u0002 \u00fbT\u00b9z]\u00c8\u00f6\u00df\u00f9\u00cb\u00dc\u00c4\u0083^\u00d8\u0085\u00e8\u00c8\u00ee\u00cf\u001c\u00a8\n\u00f1\u00f4\u0015\u00eb\u00a9\u0086\u0007P= +\u00e0\u00ff\u00b0h\u00ce\u00f4\u001f\u00b9\u00ac\u009c\u00b5^a\u00ec\u0013\u00fa\u0091\u0017\u00fd\u00f0ek\u00cc\u00c0>\u0017\u00a4\u007fsw\u00ba\u0018\u00bd\u0089\u0094|k\u00c4Z#@H\u00ccUD\u00f7IY\\\u0014\u00c0D\u0094\u0080\u009b\\ \u00d7\\\u00b3\u00dc\u00dd\u00d9\u00e7\u00e2\u0093\u00f2\u001b\u00e8\u0091\u0019J\u00000P(\u00f4I]\u001a\u001e!K45lLg\r\u0018\u0080\u001a\u001bc\r\u00ebRIi\u00b9J\u001c\u00b8\OBFSTR\\\r\u00a8\u00a5s\u00f4z\u00dd\u000e\u0018\u0089+!\u0014p\u00f2\u0003z\u009a\u00fd\u00eb\u00b1R\u0094\u0015\u00fe\u00f9\u00af1\u0014\u0015S.\u00c9 \u0015\u00ed\u00fe\u00a3\u0081u\u00c9l\u0084\u00f0v\u0095\f\u0016\u009dIHQ\u00a5\u00f0\u00ce8V\u00ed{.\u00808\u001c[:] \u00df\u00a0_\u00eelJ\u00ce\u001a\u0098\u00a2\u00f4\u00bf\u00b9\u00d6NsN\u00a4'\u00d7Mj\u00db\u00b2G',O@t\u00cc\u00d6\u0018&\u0091\u009c+Z\u00c2\u00f9\u00fe\t\u00e7\\\tY\r\u00a9\u0012E\u0094\u00c5V\u00ee\u00f3\u001d! \u00b2\u00c8$T\b\u009f\u00c3I\u008d\u00f0\u009c\"\u00b1\u00b90\u00a7\u00a7\u0082W\u00fej\u0002\u008e\u00d5\u0013Q>r-\u00b5D\u00ce\u0010\u0007\u0005\u00fc\u0086\u0089\u0091\u0084\u008a\u00e0\u0097\u00dacQ\\\u00d5L 5\u0082\u00b8g\u00b9\u0088\u0084\u0011\u00d8\u00c8\u008a\u0018\u0010Z_N\u008a)\u00071\u0015\u0019\u0082\\#1\u0000Ey/\u00c5\u001a(x\u00c1\u00f9\u00ad\u00c3\u00ec\u0081\u00cf\u0096\u00e9$\u0081\u00bf\u00e0\u008e\u00ae\u00c0K\u00a3\u00a4eG\u0000\u00f9\u0080Z\u0080k\u00dd\u00a2#\u00efP\t&\u00d6\u00f7\u00ec@e\u0018^\u0094\u00b2\u0001\u00b2\u00f8\u0094\u00fd2v6\u00b8n)b\u00adp\u00c2\u009eL\u0098\u0088Bx \f#\u00f4\"\u0088{\u00bd\u00ea\u0013\b\u00f7\u00c2\u00a4\u00f0\u0003\u0092\u00a6xKE\n\u00e90\u0097\u00a2u\u0016B\u00a7\u0088\u00c0\u00c4\u00108\u00dfS\u00a7\u009e\u00da:>\u0018[/\u00e6\u0089\u00ea\u00ec\u0014(N\u00ffW\u0081\u00da5Ra\"\u00c6\u00fdx\u00cf\u00d2>\u00e7#\u00e2\u0096\u00816\u00c1\u0096\u0089\u0081\u009d\u00a6\u00b5\u00a04\u0015\u0084D\u0095\u0004\u00a7\u00b3\u00dd\u00e3\u008d\u0018u\u00da\u0015\u00a5N\r\u0015\u0019\u00f3\u00d5\u00f37\u00f1@\u0011_\u0083\u00ce\u00a1J\u0086v?\u00a3\u0018\u00f5\u00c6\u00d8z2S!\u00f2oB\u00af\u00ac\u001c\u0010G\\R\n\u0081H\u00c4\u00a7\u00beR(R\u00e4z\u0014\u00c3#\u00a8y\u00a9g\u0091\u00e9\u00ea\u00fd\u0002E8`\u00ff\u001a\u00cc\u008b\u00f8\u008f\u00ae\u00ce\u00a4\u0093\u0019\u00eb\u00f2\u0099J\u00bb\u00b6\u0003Q\u00ea\u0085@ \u0085'\u00ab\u0006$\u0006;\u0090\u00a9Gw\u00faf\u00d8\u00a2\u00cb'\u001bCyRtS\u00cd@}\u00f8\u00d5\u00fa\u009d+\u00e8 \u00be\u007f+m6\u000f\u00b8\u00f5)q\u0007\u0080=\u00a3\u00ee\u0018\u00c6t\u0086\u00f1x\u00a8y\u00f1\u00b8 \u00f9\u0017\u0001\u00ca\u00a1P\u0018=\u0003\u0080\u00c29\u0019:\\'\u00e0\u0000\"\u00fa\u00059\u00d6\u0002\u00faJ\u00c8\u00c3\u00a68B\u0018\u001f\u00dfH\u00c5Y4\u00b4\u00be\u00d0\u0014z\u00e0D\u00b6c\u0090W\u00ae\u0087\u001f\u00c0\u00db\u008f\u00e5 \u00eb\u009b\u00bd\u0010\u00aa\n\u0099X\u00f9\u008e\u00ef1P\u0096\u00c3\u00cc\u0001\u00d1s\u00c4z\u00d2(0\\)\u009f\u0011\u0004\u00b2\u00efm(TapeMouse\u0010\u0083\u0081\u00eenvC\u00daO\u00d9\u0099.\u00e8l\u00e1\u0089\u000fB\u0080\u00bc\u00ef-\u00bb/#k(X\u00de\u00016h?\u00f0\u009b\u008aB\u00af\u0010\u00a7\u00d4_/\u00b8A\u009a\u0011\u00fbK\u00a5\u00da\u00f4z\u00deC \u00c2\u008cB+\u0016X\u00d0\u00bd-\u001an\u00c0+\u0019.\u008d\u001f\u00f18\u00bf\u001a\u00c3K\u0095uG{G}@\u00b8%\u0018\u00c9\u00f4\u001c\u00b4\u00fc\u00fb\u00b5j]\u00b6\u00e8*%\u00a8L\u0016\u00b8\u00f3\u00f9S_\u0011<\u00d3 [X*P?\u0081kY\r;Z\u0018\u00c4\u0094\u008d\u00caCW=A\u001a\u008eI\u00ac6ddWU8?\u001a(\u00dc\u001b@WatermarkWidget\u00e6\u008cdG\u00ae\u00a18ygmuNV\u00dfcV\u00d0\u00c0\u00fb\u00a1[\u00d5^\u0000\u00cc{\u0084\u00ab,\u0002jV\u0094\u000ft\u0017(\u00e7\u0006\u0012\u00a9+[~)t\u0002\u001d\u00c4|\u0000\u0094\u0087\u00db0=\u001d\u00a4}HLI\f<\u0082\u007f\u00f3|ND\u008eB\u00daU\u00d2\u0001\r \u00d2\u0011)\u00b1\u0093\u001c\u0092\"\u008c^b\u00d0A\u00d0/\u00b6\u00a9]L\u00b7\u009d\u00d9\u00dfW%\u00c6\r}\u00cfL_I06\u00c8\u00a2\u0006\u00ebm\u0095\u00b9\u00cd\u0080\u0006\u00ae\u0081\f\u00e7\u00b3\u00e8\u0084\u007f\u00ceU\u00c8\u00ba\u009b\u00e65\u00ed9;3\u0003(\u00a2D\u00ec&-\u00c3\u00dd\u00c9G\u00a1\u00b9z\u0081\u0011k!(Z\u00f7-\u00a1\u0081\u0080\u00e1i\t\u00ef\u0006\u00a8\u00d4h\u00b8\u00b8\u00159VB.\u00b5\u00892\u00b9\u00fd\u00a6\u0013\u00df\\\u00bc\u0002\u009abj\u00fa\u00062\u00af< o\u008f^|\u00e0\u00c0\u00bcGwk\u00c8]e \u00b8\u008f^,\u00d0\u00caJ8\u0084k>hy\u008a\u009e\u008b\u00d5V l\u00c1\u00bc\u00f3\u008dC(+m\u000fwz\u0093\u00b9^\u00d9\u00f9\u00e6\u00bd\u00c9\u00de\u0093\u00c0\u00c3\u0094'\u0002l\u00a7n\u008f\u0082\u0018\u00a0A@kj/rk\u00c8\u00bf\u00f0\u0096\u00efA\u0001kc;\u0082\u00bf\u00fb\u00ec.H(J\u0096\u00dbBn\u0093\u00f7J\u00ab<c}\u00f0\u008c\f\u0082\u00bd\u00ce%\u0097\u00e2I\u0014\u00fd/X\u00cf\u007f\u00be\u00aa\u00ad!f\u00d0\u0097\u00ea]x\u00b6\u00c3 \u0006\u0099\u00c5\u00a5f9\u000e\u00ecA\u00f1\u00c9or\u00fd!\u000b0N!\u008d\u0092#\u008bDD\u00b0\u00fe\u00c9/ah\u008f\u0018Ov\u00c3\u00ac&\u000fMDtS\u00ff\u0001\u00c2\u00e9\u00134\u00a81:\"\u009c\u0003\u0014\u00d6(~\u0091\u0093\u00aa\u00a3\u00b6\u000b8}\u00a6\u00cd}[\u00c7,\u0090@\u00a6y[\u0011I\u0080\u00e5\u00983\u0019\u00b4\u00b7e\u00fd2\u001c\u00a6&\u00032d+\u00a3 F\u001e\u0089\u009e{!5\u00bd\u00b3\u000b\u009eq\u00faz\u008a\u00ba\u009c\u00ab#\u00dd\u00e7w\u00ca\u0095\u00b5\u001a[\u00da\u00ad \u00e4\"\u0018\u00ff\u00c3\u00b2\u009f\u00d8E\u0012 e\u0000[\u00c7\u00b3tIOq\u00eb 0\u00ce\u00d9\u00c2\n\u0018\t\u0003\u008a\u008c\u00fc8\u00ec4*\u00e6\u00ddWZ\u0007X\u00fa\u0014\u00d4\u00b6\u0093\u009c\u00e9\u00d0d \u00d7\u00ed-\u0099\u00ca\u00c7E\u00aec\u001c\u0096\u000b0%\u00e9\u00d9\u00b0)\u0086cb|v-\u0086\u0014\u009dh\u00b5Lo\u00c9\u0018\u0086\u00a5\u00a3\u00bf\u0014\rP\u00cb\u0088\u0091G\u0001N]\u00ecf\u00c5\u00beN\u00bd\u00c0\u00e5\u00ab\u0095\u0018I)\u00c9\u000f\u0092\u0019\u008c\u00b0\u0096\u00c0G\u00bb9\u00171\\\u001d\"T\\cl\u00a0L \u00d5\u00a4|\u00ad\u001b\u001d\u00d0\u00c6V\u00da\u00d4\u00a1\u0000\u009e\u001a/\u0018}y\u0003\u00b8&\u00aa\u00da3\u00be\u00b3\u00aa;\u0006\f\u000f v\u00f4\u00a7\u00eb\u00fax\u00bd\u00efb\u00be\u00e0|OYcT\u000b\u0005\u0097\u0019\u00b20\u00f5\u0085\u0090\u00ee?\u00b9\u00b4e]\u00b68\u0093\u008e\u0005\u009a\u00a4\u00c2x\u00e3\u00d4\u00de\u0094l\u00c9\u000b0\u00e8O\u00c3\u0006B\u00ad\u00ed\u0017\u0002\u00a0\u007f\u00b1\u00ab\u00d5\u0083?p]\u0087\u00a9[\u0007Q\u0010\u00b9\u0080\u00a1`\u0092\u0082\u0000\u00ca\u00f55w\u00a4\u000b\u0014\u0011\u0000\u00ba\u0018\u00ef\u0087\u00a31\u00dct\u000e\u00cc\u00b2\u00d2\u00b9\\\u00c5\u00d6-\u00a4\u00e0:+J\u009e\u0016\u001a\u00fb \u00d0j8W\u0082 \u008fe\u0005\u00fc\u0015L\u000ek\u00a3\u000e\u000b\u0006;\u00fa\u00db\u00ea%\u00de\u00f8\u0095\u00cd\u008e\u00ee\u00f0\u0095\u00f8\u0018r\u0080\u00139\u0011\u00b0\u0011~\u00b3\u00d3\u00c6\\\u00ec\u00c0k'\u00ab\u0000n\u00e5\u001a\u00e2Q\u00ad \u00c3v\u00a5\u001b\u001bIZL\u00b0\u00b3\u00de\u00da\u001fSv\u00f2O\u0000\u00c6V7\u00a7\u00b3\b\u00e5\u00f0\u00db\u00a9: 3\u0096 \u00c6\u0006\u00d5\u00c5O&\u00e3/\u00d31\u00f3\u00a3\u00c0\u0010\u00a5\u000b\u00c3\u008ff\u00c3-E\u0018\u00e4=\t\u00c8\u0098>\Notifier\u008b \u00f06X7V\u00b4\u0091[\u00ad\u0088\u00deN\u00ce\u00fa4Y\u00aeW\u0011\u0010\u00c4\f\u00d5\u00ea\u008aR\u00da\u00d6[\u00a5\u00dd\u008e(\u009ad\u00e4+\u0019\u00cd\u0085\u00fc\u00dc\u0098\u00ce\u00f8\u00ce\u00b11\u00c1^\u00d6\f\u0016\u009e\fP\u0006yT\u0082\u00d5\u00d5\u00126\u00a9E\u00feLC\u00f8{e1\u0018\u009a\u0011Pt\u00d8ZdYg\u00bc\u00e9*\u00f2\u009c(+G\u00e4r\u00bdd\u00e4@\u009f \u00cb\n\u009a\u007f6\u0084\u0084\u00cb=\u0083\u00b5N\u00eb\u00c9c0!\u00da\u00a8\u00c5|\u00df'V+\u00e2\u00c7r\u0017f\u00caq(z\u0089\u00ac\u0083\u00016\u00b3\u00c8\u00e12c\u0097\u009a\u00faBP~\u00f8(\u00ec\u0001\u001a\u00ee7\u0095-%\u00f6\u0096G\u00a8\u00ca\u00f7\u0091\u00ed\u00fb\u008e\u00e3h\\\u0018\u00fe`\u00b6{x\u00d9?\u00a0\u00df\u00b7;\u00a3\u00a3\u00a3\u001c\u00db\u00f6\u0088%U\u0006\u0019Y\u00bb \u0018\u001a5\n\u00f6T\f\u00a2;\u009c!Q\u00a6f\u00b48\u00f0\u00b2\u00de\u00ef\u0088\u00a7w!\u0087\u00f5\u00af\u00c9\u00c3\u0084A\u00a8 \u0001\u00dd\u00de\u008f/\u0087\u001cq\u008a\u00a9\u00df\u0005\u00ab\u008c7\u001a/16\u00cb\u00af\u0019\u00ea7\u0085\u00a9\u00a8si\u00c5\u00d6Q \u001f`>\u0011\u00c8\u0016\n\u0016\u009a\u0014C\u009b\u001f\u009f\u0012\u00d5\u00d6g\u0098\u0011\u00cb\u00b8\u00db\u0086,\u00a7Ni\u00aa\u00fd\u00b5\u00cd \u00ad\u00d7\u008d\u0002t\u00ff\u0007L8\u0096O+\u0090g\u009c\u00f6B\u00c9\u00f8'~h\u00a5\u0007Dc\u008f(N\u000e\u00beO\u0010\u00dc\u00d2\u00ee\u00b6\u00eaj\u00b5d8e|\u0002m\u00bd\u00b5\u00940\u00fc\u00d4\u0004NYRF\u00f4c\u00a1T\u00ae\u00c7\u0092C7!\u00d1\u00d8N\u00c4\u00be\u00b8\u0084\u00bb\u00db\u00c3\u0086a\u00fd\u00873Q\u0087\b\u00d8V\u0011Lm\u00cd\u00d9\u00b9\u00bd\u00ea\u00a7\u008cZ";
                        var17_13 = "R.\u00d0M\u001f\u00ef5w\u00e9\u00d9\u00f6\r\u00a4\u009f\u0012\u0080z\u00ea\u00c8X\u0013\u00a0\u00f0\u000f_\u00db\u0096\u0014`\u001fH\u009f\u00b6\u0089Yv\u00ac\u00d5VD \u00c4\u00c8\u00c0\u0017\u0010\u0093?\u0001Q\u00de\u00e1\u00a1&a\u00c1\u00f5M4O\u0017\u001a\u00e1\u0002\u00afJ\u00fe'\u0012\f\u00b1\u0087\u0089 \b~ U\u00b6\u00e1\u00be\u00beb\u0011I\u00f9Gf\u0087\u00dc`\u00ecq\u00f6\u009a 3\\j\u0095\u009a\u00f0B6b\u00ed\u0018g\u0085\u008d\b\u00bdwhP\u00fd\u009e\u00e4\u00f1\u00b7\u00c2\u00a1 \u0084\u00bc\u0090M;h\u0094]\u0018'\u0005\u00cfo\u0006P\u0084\u00192\u00a1%Xv\u00ad7\u009a\u00f3 \u00db\u00bd\u000bL\u00afI\u0018}\u00bc\u009fB\u008a\u00fc\u00cd\u00d1]\u008c\u00ba\u0086Y\u009b\u00f8\u00de\f\u001e\u00eb\u0010\u0003E\u00f3\u00ce \u00d6N\u00a3\u009b2\u00e4\u008d\u00dag\u00d9Ws\u00efJ\u00ab?\u00a2\u00e8\u0018\u00e5\u00cez\u0095qnD\u0011\u00d9G\u00ad_m \u008d\u0093\u00bf\u0002\u00e3\u00a7V\u00a69\"\u00e9n\u00ad\u00ff_\u0090k\u00c23\u0097>\u00aa\u0098\u00d3\u00a6\u00ae\u00c7\u00ab\u0099\u00beD\u001c x8\u00a8$]P\t=F6\u0001R\u00c5#*A\u001c.n\u009d\u00fc9_\u00ac\u0015\u00dd}\u00b1P2t\u0083\u0018\u00fapP\u00af6g\u0016\u008aV\u00e7S;\u00f8'\u0084\u00b5\u0014]\u009e\u00d8h\u009a\u00b5\u00f5 \u00c0\u00ab\u0005*\u0095\u00e4\u00d9wk\u00b3g\u00e3\u00c6\u001a5F\u001f\u00a0Q\u00a4\u001c\u00a2\u0080\u00fb\u00d9\u008f\u00fb`\u0093\u009c\u00a61\u0018k5\u00e6\u00ee\u0004\u001c\u0000q\u00d4J\u0012\u00db\u00f4\u00a0\u0084h\u0005q(\u00de\u0092\u00e0\u00b1N \u00af\u0080\"\u001a\u00a8\\\u00ff\u00a7\u00c3\u0085K\f\u00bb\u008f\u00f8\u00df\u00f0\u00b7\u00cf\u00b3]+\u008b\u00de\u0014A\u001e\u00c2M\u008a\u00f7L\u0018\u009dHX\u00e8\u00d3\u00aaO^\u00ec\u0003F\u001ey\u00ac\t<\u000f\u00c8<\u00c7U\u0003\u00de\u00b5\u0018I\u00ee2/6\u00f7\u00b5\u000e\u0017\u00a8-l\u0081b\u00c9\u0089\u0095\u00b9\u00a0\u00ec\u0094\u00b4\u00df\u00c2\u0018X\u00f5\u00a8\u00a0\u0086\\\u00eeR3M\u00b7\u0098\u0016\u008en*v\"o\u00a1N\u00a2\t\u009d \u00af4{\u00d6\u0092V\u00dbv\u00c8=\u00a5\u00fe\u008b,8HJl\u0017D\u007f0p\u0085,YT\u008b\u001b\u0099\u00c1\u00bb p\u0001\u0080\u00d4\u00b0*\u00d4\u00e6\u00f3\u007f\u001c\b\u00bd\u0094\u0001\u00df\u00db\u0018f\u008bA\u0011\u00d5\u008f\u00a1\u0095\u00ed'\f\u00ea\u00ff\u008e p\u00ef\u00cd@\u00f9\u0003i\u00bcOj\\C\u00ff\u00ba\u00dbl\u00b2\u00de\u00f1\u000b\u00d9\u00a3\u0095\u0093\u000e]\\\u008e*\u00cf\u00b2\u0004\u0018\u00ad\u0005\rC\u00c4\u00f7C=\u0010I8E\u00b5\u00a8m\u008e\u008e\u001c\u00cf\u0080\u0090\u00fa\u00a5\u00cc .\u00c1D[S*\t\u00d2\u000b\u001e\u00ea\u0081\u00db\u00d2\u00ce\u00bd\u0081T*\u00b8\u00ae\u00b2\u00a6\u00fa\u001d\u00da\u001db\u00f2\u00e3\u0089\u000b\u0018\u00fc\u00e2\u00c1@\u00cd\u00e2\u000f\u00e1\u0002\u00a9\u0087\u00ca\u00bd\u00e1\u0099\u00a2\u00bdl\u000f\u00d5<C\u000f\u00d8 `\u0001]u\u00adJ\u00bay\u00e5\u0011N66\u00a4m\u0005\u008e\u0002a\u0084!\u0082\u00e5\u00bf\u00b4D\u00bdYu\u00dd$\u00e2\u0018\u00c0\u00e6\u00a6iW\u0083|\u00b7\u00e5s\u00fb $t\u0081lrFvPq6\u00a6$ \u00069\u00b8\u00fc\u0085\u00e7\u00e5\u00bbl\u00a3\u00c1Z1\u00ba//\u00c2F\u00ae\u00c9\u000b\u00bb\u00e6\u00f6\u00b4Av\u0003\u00fd1~\u00e2 \u00c3\u00cb]Y\u00ddp\u009e\b[\u00b2\u008b\u00a8\u0092\n\u00acz:\u0010\\\u00f6\u00f9\u0092cN\u00df\u00a2\u00b2L\u00ce\u0090\u00eb\u00d3(\u00f1\u00cf\u00c0+8G\u001f.\u00e5\u0097^DN\\i\u00f9&r\u00a4\u00ab\u00d8C-|y\r\u0007R\u0005\u00a2{*2W\u001f\u0097\u0096dZ^ \u00ac\u00f7+*\u00e9\u0099$\u00f2\u0087\u00f2\u00c2I\u008c\u0094\u00c3\u00d0\u00afUSR\u0001l\u00fc\u0088\u00d6L\u0095\u0085p|\u001a\u0002 \u00fbT\u00b9z]\u00c8\u00f6\u00df\u00f9\u00cb\u00dc\u00c4\u0083^\u00d8\u0085\u00e8\u00c8\u00ee\u00cf\u001c\u00a8\n\u00f1\u00f4\u0015\u00eb\u00a9\u0086\u0007P= +\u00e0\u00ff\u00b0h\u00ce\u00f4\u001f\u00b9\u00ac\u009c\u00b5^a\u00ec\u0013\u00fa\u0091\u0017\u00fd\u00f0ek\u00cc\u00c0>\u0017\u00a4\u007fsw\u00ba\u0018\u00bd\u0089\u0094|k\u00c4Z#@H\u00ccUD\u00f7IY\\\u0014\u00c0D\u0094\u0080\u009b\\ \u00d7\\\u00b3\u00dc\u00dd\u00d9\u00e7\u00e2\u0093\u00f2\u001b\u00e8\u0091\u0019J\u00000P(\u00f4I]\u001a\u001e!K45lLg\r\u0018\u0080\u001a\u001bc\r\u00ebRIi\u00b9J\u001c\u00b8\OBFSTR\\\r\u00a8\u00a5s\u00f4z\u00dd\u000e\u0018\u0089+!\u0014p\u00f2\u0003z\u009a\u00fd\u00eb\u00b1R\u0094\u0015\u00fe\u00f9\u00af1\u0014\u0015S.\u00c9 \u0015\u00ed\u00fe\u00a3\u0081u\u00c9l\u0084\u00f0v\u0095\f\u0016\u009dIHQ\u00a5\u00f0\u00ce8V\u00ed{.\u00808\u001c[:] \u00df\u00a0_\u00eelJ\u00ce\u001a\u0098\u00a2\u00f4\u00bf\u00b9\u00d6NsN\u00a4'\u00d7Mj\u00db\u00b2G',O@t\u00cc\u00d6\u0018&\u0091\u009c+Z\u00c2\u00f9\u00fe\t\u00e7\\\tY\r\u00a9\u0012E\u0094\u00c5V\u00ee\u00f3\u001d! \u00b2\u00c8$T\b\u009f\u00c3I\u008d\u00f0\u009c\"\u00b1\u00b90\u00a7\u00a7\u0082W\u00fej\u0002\u008e\u00d5\u0013Q>r-\u00b5D\u00ce\u0010\u0007\u0005\u00fc\u0086\u0089\u0091\u0084\u008a\u00e0\u0097\u00dacQ\\\u00d5L 5\u0082\u00b8g\u00b9\u0088\u0084\u0011\u00d8\u00c8\u008a\u0018\u0010Z_N\u008a)\u00071\u0015\u0019\u0082\\#1\u0000Ey/\u00c5\u001a(x\u00c1\u00f9\u00ad\u00c3\u00ec\u0081\u00cf\u0096\u00e9$\u0081\u00bf\u00e0\u008e\u00ae\u00c0K\u00a3\u00a4eG\u0000\u00f9\u0080Z\u0080k\u00dd\u00a2#\u00efP\t&\u00d6\u00f7\u00ec@e\u0018^\u0094\u00b2\u0001\u00b2\u00f8\u0094\u00fd2v6\u00b8n)b\u00adp\u00c2\u009eL\u0098\u0088Bx \f#\u00f4\"\u0088{\u00bd\u00ea\u0013\b\u00f7\u00c2\u00a4\u00f0\u0003\u0092\u00a6xKE\n\u00e90\u0097\u00a2u\u0016B\u00a7\u0088\u00c0\u00c4\u00108\u00dfS\u00a7\u009e\u00da:>\u0018[/\u00e6\u0089\u00ea\u00ec\u0014(N\u00ffW\u0081\u00da5Ra\"\u00c6\u00fdx\u00cf\u00d2>\u00e7#\u00e2\u0096\u00816\u00c1\u0096\u0089\u0081\u009d\u00a6\u00b5\u00a04\u0015\u0084D\u0095\u0004\u00a7\u00b3\u00dd\u00e3\u008d\u0018u\u00da\u0015\u00a5N\r\u0015\u0019\u00f3\u00d5\u00f37\u00f1@\u0011_\u0083\u00ce\u00a1J\u0086v?\u00a3\u0018\u00f5\u00c6\u00d8z2S!\u00f2oB\u00af\u00ac\u001c\u0010G\\R\n\u0081H\u00c4\u00a7\u00beR(R\u00e4z\u0014\u00c3#\u00a8y\u00a9g\u0091\u00e9\u00ea\u00fd\u0002E8`\u00ff\u001a\u00cc\u008b\u00f8\u008f\u00ae\u00ce\u00a4\u0093\u0019\u00eb\u00f2\u0099J\u00bb\u00b6\u0003Q\u00ea\u0085@ \u0085'\u00ab\u0006$\u0006;\u0090\u00a9Gw\u00faf\u00d8\u00a2\u00cb'\u001bCyRtS\u00cd@}\u00f8\u00d5\u00fa\u009d+\u00e8 \u00be\u007f+m6\u000f\u00b8\u00f5)q\u0007\u0080=\u00a3\u00ee\u0018\u00c6t\u0086\u00f1x\u00a8y\u00f1\u00b8 \u00f9\u0017\u0001\u00ca\u00a1P\u0018=\u0003\u0080\u00c29\u0019:\\'\u00e0\u0000\"\u00fa\u00059\u00d6\u0002\u00faJ\u00c8\u00c3\u00a68B\u0018\u001f\u00dfH\u00c5Y4\u00b4\u00be\u00d0\u0014z\u00e0D\u00b6c\u0090W\u00ae\u0087\u001f\u00c0\u00db\u008f\u00e5 \u00eb\u009b\u00bd\u0010\u00aa\n\u0099X\u00f9\u008e\u00ef1P\u0096\u00c3\u00cc\u0001\u00d1s\u00c4z\u00d2(0\\)\u009f\u0011\u0004\u00b2\u00efm(TapeMouse\u0010\u0083\u0081\u00eenvC\u00daO\u00d9\u0099.\u00e8l\u00e1\u0089\u000fB\u0080\u00bc\u00ef-\u00bb/#k(X\u00de\u00016h?\u00f0\u009b\u008aB\u00af\u0010\u00a7\u00d4_/\u00b8A\u009a\u0011\u00fbK\u00a5\u00da\u00f4z\u00deC \u00c2\u008cB+\u0016X\u00d0\u00bd-\u001an\u00c0+\u0019.\u008d\u001f\u00f18\u00bf\u001a\u00c3K\u0095uG{G}@\u00b8%\u0018\u00c9\u00f4\u001c\u00b4\u00fc\u00fb\u00b5j]\u00b6\u00e8*%\u00a8L\u0016\u00b8\u00f3\u00f9S_\u0011<\u00d3 [X*P?\u0081kY\r;Z\u0018\u00c4\u0094\u008d\u00caCW=A\u001a\u008eI\u00ac6ddWU8?\u001a(\u00dc\u001b@WatermarkWidget\u00e6\u008cdG\u00ae\u00a18ygmuNV\u00dfcV\u00d0\u00c0\u00fb\u00a1[\u00d5^\u0000\u00cc{\u0084\u00ab,\u0002jV\u0094\u000ft\u0017(\u00e7\u0006\u0012\u00a9+[~)t\u0002\u001d\u00c4|\u0000\u0094\u0087\u00db0=\u001d\u00a4}HLI\f<\u0082\u007f\u00f3|ND\u008eB\u00daU\u00d2\u0001\r \u00d2\u0011)\u00b1\u0093\u001c\u0092\"\u008c^b\u00d0A\u00d0/\u00b6\u00a9]L\u00b7\u009d\u00d9\u00dfW%\u00c6\r}\u00cfL_I06\u00c8\u00a2\u0006\u00ebm\u0095\u00b9\u00cd\u0080\u0006\u00ae\u0081\f\u00e7\u00b3\u00e8\u0084\u007f\u00ceU\u00c8\u00ba\u009b\u00e65\u00ed9;3\u0003(\u00a2D\u00ec&-\u00c3\u00dd\u00c9G\u00a1\u00b9z\u0081\u0011k!(Z\u00f7-\u00a1\u0081\u0080\u00e1i\t\u00ef\u0006\u00a8\u00d4h\u00b8\u00b8\u00159VB.\u00b5\u00892\u00b9\u00fd\u00a6\u0013\u00df\\\u00bc\u0002\u009abj\u00fa\u00062\u00af< o\u008f^|\u00e0\u00c0\u00bcGwk\u00c8]e \u00b8\u008f^,\u00d0\u00caJ8\u0084k>hy\u008a\u009e\u008b\u00d5V l\u00c1\u00bc\u00f3\u008dC(+m\u000fwz\u0093\u00b9^\u00d9\u00f9\u00e6\u00bd\u00c9\u00de\u0093\u00c0\u00c3\u0094'\u0002l\u00a7n\u008f\u0082\u0018\u00a0A@kj/rk\u00c8\u00bf\u00f0\u0096\u00efA\u0001kc;\u0082\u00bf\u00fb\u00ec.H(J\u0096\u00dbBn\u0093\u00f7J\u00ab<c}\u00f0\u008c\f\u0082\u00bd\u00ce%\u0097\u00e2I\u0014\u00fd/X\u00cf\u007f\u00be\u00aa\u00ad!f\u00d0\u0097\u00ea]x\u00b6\u00c3 \u0006\u0099\u00c5\u00a5f9\u000e\u00ecA\u00f1\u00c9or\u00fd!\u000b0N!\u008d\u0092#\u008bDD\u00b0\u00fe\u00c9/ah\u008f\u0018Ov\u00c3\u00ac&\u000fMDtS\u00ff\u0001\u00c2\u00e9\u00134\u00a81:\"\u009c\u0003\u0014\u00d6(~\u0091\u0093\u00aa\u00a3\u00b6\u000b8}\u00a6\u00cd}[\u00c7,\u0090@\u00a6y[\u0011I\u0080\u00e5\u00983\u0019\u00b4\u00b7e\u00fd2\u001c\u00a6&\u00032d+\u00a3 F\u001e\u0089\u009e{!5\u00bd\u00b3\u000b\u009eq\u00faz\u008a\u00ba\u009c\u00ab#\u00dd\u00e7w\u00ca\u0095\u00b5\u001a[\u00da\u00ad \u00e4\"\u0018\u00ff\u00c3\u00b2\u009f\u00d8E\u0012 e\u0000[\u00c7\u00b3tIOq\u00eb 0\u00ce\u00d9\u00c2\n\u0018\t\u0003\u008a\u008c\u00fc8\u00ec4*\u00e6\u00ddWZ\u0007X\u00fa\u0014\u00d4\u00b6\u0093\u009c\u00e9\u00d0d \u00d7\u00ed-\u0099\u00ca\u00c7E\u00aec\u001c\u0096\u000b0%\u00e9\u00d9\u00b0)\u0086cb|v-\u0086\u0014\u009dh\u00b5Lo\u00c9\u0018\u0086\u00a5\u00a3\u00bf\u0014\rP\u00cb\u0088\u0091G\u0001N]\u00ecf\u00c5\u00beN\u00bd\u00c0\u00e5\u00ab\u0095\u0018I)\u00c9\u000f\u0092\u0019\u008c\u00b0\u0096\u00c0G\u00bb9\u00171\\\u001d\"T\\cl\u00a0L \u00d5\u00a4|\u00ad\u001b\u001d\u00d0\u00c6V\u00da\u00d4\u00a1\u0000\u009e\u001a/\u0018}y\u0003\u00b8&\u00aa\u00da3\u00be\u00b3\u00aa;\u0006\f\u000f v\u00f4\u00a7\u00eb\u00fax\u00bd\u00efb\u00be\u00e0|OYcT\u000b\u0005\u0097\u0019\u00b20\u00f5\u0085\u0090\u00ee?\u00b9\u00b4e]\u00b68\u0093\u008e\u0005\u009a\u00a4\u00c2x\u00e3\u00d4\u00de\u0094l\u00c9\u000b0\u00e8O\u00c3\u0006B\u00ad\u00ed\u0017\u0002\u00a0\u007f\u00b1\u00ab\u00d5\u0083?p]\u0087\u00a9[\u0007Q\u0010\u00b9\u0080\u00a1`\u0092\u0082\u0000\u00ca\u00f55w\u00a4\u000b\u0014\u0011\u0000\u00ba\u0018\u00ef\u0087\u00a31\u00dct\u000e\u00cc\u00b2\u00d2\u00b9\\\u00c5\u00d6-\u00a4\u00e0:+J\u009e\u0016\u001a\u00fb \u00d0j8W\u0082 \u008fe\u0005\u00fc\u0015L\u000ek\u00a3\u000e\u000b\u0006;\u00fa\u00db\u00ea%\u00de\u00f8\u0095\u00cd\u008e\u00ee\u00f0\u0095\u00f8\u0018r\u0080\u00139\u0011\u00b0\u0011~\u00b3\u00d3\u00c6\\\u00ec\u00c0k'\u00ab\u0000n\u00e5\u001a\u00e2Q\u00ad \u00c3v\u00a5\u001b\u001bIZL\u00b0\u00b3\u00de\u00da\u001fSv\u00f2O\u0000\u00c6V7\u00a7\u00b3\b\u00e5\u00f0\u00db\u00a9: 3\u0096 \u00c6\u0006\u00d5\u00c5O&\u00e3/\u00d31\u00f3\u00a3\u00c0\u0010\u00a5\u000b\u00c3\u008ff\u00c3-E\u0018\u00e4=\t\u00c8\u0098>\Notifier\u008b \u00f06X7V\u00b4\u0091[\u00ad\u0088\u00deN\u00ce\u00fa4Y\u00aeW\u0011\u0010\u00c4\f\u00d5\u00ea\u008aR\u00da\u00d6[\u00a5\u00dd\u008e(\u009ad\u00e4+\u0019\u00cd\u0085\u00fc\u00dc\u0098\u00ce\u00f8\u00ce\u00b11\u00c1^\u00d6\f\u0016\u009e\fP\u0006yT\u0082\u00d5\u00d5\u00126\u00a9E\u00feLC\u00f8{e1\u0018\u009a\u0011Pt\u00d8ZdYg\u00bc\u00e9*\u00f2\u009c(+G\u00e4r\u00bdd\u00e4@\u009f \u00cb\n\u009a\u007f6\u0084\u0084\u00cb=\u0083\u00b5N\u00eb\u00c9c0!\u00da\u00a8\u00c5|\u00df'V+\u00e2\u00c7r\u0017f\u00caq(z\u0089\u00ac\u0083\u00016\u00b3\u00c8\u00e12c\u0097\u009a\u00faBP~\u00f8(\u00ec\u0001\u001a\u00ee7\u0095-%\u00f6\u0096G\u00a8\u00ca\u00f7\u0091\u00ed\u00fb\u008e\u00e3h\\\u0018\u00fe`\u00b6{x\u00d9?\u00a0\u00df\u00b7;\u00a3\u00a3\u00a3\u001c\u00db\u00f6\u0088%U\u0006\u0019Y\u00bb \u0018\u001a5\n\u00f6T\f\u00a2;\u009c!Q\u00a6f\u00b48\u00f0\u00b2\u00de\u00ef\u0088\u00a7w!\u0087\u00f5\u00af\u00c9\u00c3\u0084A\u00a8 \u0001\u00dd\u00de\u008f/\u0087\u001cq\u008a\u00a9\u00df\u0005\u00ab\u008c7\u001a/16\u00cb\u00af\u0019\u00ea7\u0085\u00a9\u00a8si\u00c5\u00d6Q \u001f`>\u0011\u00c8\u0016\n\u0016\u009a\u0014C\u009b\u001f\u009f\u0012\u00d5\u00d6g\u0098\u0011\u00cb\u00b8\u00db\u0086,\u00a7Ni\u00aa\u00fd\u00b5\u00cd \u00ad\u00d7\u008d\u0002t\u00ff\u0007L8\u0096O+\u0090g\u009c\u00f6B\u00c9\u00f8'~h\u00a5\u0007Dc\u008f(N\u000e\u00beO\u0010\u00dc\u00d2\u00ee\u00b6\u00eaj\u00b5d8e|\u0002m\u00bd\u00b5\u00940\u00fc\u00d4\u0004NYRF\u00f4c\u00a1T\u00ae\u00c7\u0092C7!\u00d1\u00d8N\u00c4\u00be\u00b8\u0084\u00bb\u00db\u00c3\u0086a\u00fd\u00873Q\u0087\b\u00d8V\u0011Lm\u00cd\u00d9\u00b9\u00bd\u00ea\u00a7\u008cZ".length();
                        var14_14 = 40;
                        var13_15 = -1;
lbl30:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl35:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = MaceElytraTarget.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "K\u00a3zz\u0005\u009bB\u00a9 .\u00a1.\u001d\u0080\u00f0-jvd\u00d0\u0018V\u008b\b S\u00f5\u00b4x\u00d92\u00a1\u00e4\u0001k\u00dfb\u0097\u0013\u0098K.\u0094\u00b8*\u00fc\u00ca\u00df\u00d1\u00dd\u00c6\u00a3\u009e\u0092\u0001\u00c3R";
                            var17_13 = "K\u00a3zz\u0005\u009bB\u00a9 .\u00a1.\u001d\u0080\u00f0-jvd\u00d0\u0018V\u008b\b S\u00f5\u00b4x\u00d92\u00a1\u00e4\u0001k\u00dfb\u0097\u0013\u0098K.\u0094\u00b8*\u00fc\u00ca\u00df\u00d1\u00dd\u00c6\u00a3\u009e\u0092\u0001\u00c3R".length();
                            var14_14 = 24;
                            var13_15 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_15;
                                EnumHolder137 = var15_12.substring(RenderUtil08, RenderUtil08 + var14_14);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = MaceElytraTarget.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl61:
                        // 1 sources

                        ** continue;
                    }
                }
                MaceElytraTarget.t = var18_10;
                MaceElytraTarget.v = new String[98];
                MaceElytraTarget.gb = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v11 = v11;
                    v11[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[56];
                var3_20 = 0;
                var4_21 = "''\u0090\u00b4}\u00b7\r\u0093z\u0082pN\u0097H\u001a\u00bc\u00a5\u00c3u\u00b7b\u008d<\r5\u00c3\u001aN\u00f7=\u0098\t\u008d.\u00d5\u00a1\u00b2\u008c\u008c\u00e4V\u00b4r\u0001\u00ecE\u00ec62\t\u00ea>\u009cj0]\u00dc0\u00b92n\u009f\u00dc7\u00a9r\u00ef%D\u00e7\u00ab\u009dG\u00c2\u00d1$\f\u00be=p\u00d9\u00d6F\u00ccp\u0006D\u00ad_{\u00864\u00c8\u00be`*\u0094\u00ec6\u00904\u00d6\u0091\u009d\u0012\u00b3\u00b2|\u00dd\u009b\u0012) \u00b3\u0086\u00ef\u00e8\u00d7\u00b4\u00bd'\u00ae|{\u001f13\u009a\n\u0092\u0002\u00b0\u00ce&Z\u00f0T\u00860\u00ab\u00000\u009d\u0083x\u008e\u00cd\u0080\u00cd\u00fa.\u0099.\u00d1Mq!\u0017\u0095\u0007p\u009a\u00f1%\u0013\u00b3\u00bf\u0001\u00f3\u001b2\u0091$\u001dD*\u00ee<jh\u00a6(\u001fz\u000e\u000bf\u0019\u00f6|e\UI}\u00c9\\\u00e3\u0086\u0016n\u00b4\u00cb\u00e3\u00aa\u00e8\u0013\u00f7.\u00c7\u00f1\u00f7\u00fd\u00d0^%\u001a\u00d62i\u00b0el\"\u00f3\u00a2\u00d0_\u00ccl\u00b6\u0007\u0083\u0000q\u00b4\u00b2\bK\u00a6\u00f8\u00bc;%5F\u00d7,\u00e3\u00d4\u00d1\u00cb\u00f5\u00d7\u00fe\u0083\t\u00da\u00ad\u0007\u009dx1\u0016\u00b0\u0002q\u00afq\u00d5'\u00cd\b\u0003\u0097M\u000f\u0010]\u0001\u00f2\u00d32\u00d3\u00e7\u00ae\u001e\u001aW\u00c7{K\u00ecs\u00cbF\u00cfM\u00e0c\u00ca\u00c2\u0093\u00e3\u0089\u009c\u00b3\OBFSTR\u0017}_\u00f2\u00ec\u00da\u0004\u00eb\u0005\u00cc\u00b8\u00b2\u00d7H`\u00e7\u00fd\u008c\u00b6\u00ce\u00b4\u00f1\u00d8\u0093\u00f3\u001c;\u008a\u0000#\u00d6\u00c9\u00e0\u008ea\u0084{\u00c8\u00d0\u00fdARU\u0083\u009f\u00c1\u00a8\u00ad\u0084I\u00f8\u00f25\u00bc\u00189-\u00ae=\u0002Xc2\u0091B\u00e4\u0096\u00a5\u00ab\u009fgdHy.\u00eb\u0094\u00f1\u00b0\u00e4a\u00036w\u00dfK;\u0000\u00d3\u00ad\u00ed\u0002\u00ec\u00d4\b~\u00c5\u0088\u00f5=\u00d6\u001c1\u00ea\u00cc\u00aa{\u00d7\u00b8\u001c\u00c3\u00afm\u0007,0\u00a9\u0002\u00b8\b^WM0";
                var5_22 = "''\u0090\u00b4}\u00b7\r\u0093z\u0082pN\u0097H\u001a\u00bc\u00a5\u00c3u\u00b7b\u008d<\r5\u00c3\u001aN\u00f7=\u0098\t\u008d.\u00d5\u00a1\u00b2\u008c\u008c\u00e4V\u00b4r\u0001\u00ecE\u00ec62\t\u00ea>\u009cj0]\u00dc0\u00b92n\u009f\u00dc7\u00a9r\u00ef%D\u00e7\u00ab\u009dG\u00c2\u00d1$\f\u00be=p\u00d9\u00d6F\u00ccp\u0006D\u00ad_{\u00864\u00c8\u00be`*\u0094\u00ec6\u00904\u00d6\u0091\u009d\u0012\u00b3\u00b2|\u00dd\u009b\u0012) \u00b3\u0086\u00ef\u00e8\u00d7\u00b4\u00bd'\u00ae|{\u001f13\u009a\n\u0092\u0002\u00b0\u00ce&Z\u00f0T\u00860\u00ab\u00000\u009d\u0083x\u008e\u00cd\u0080\u00cd\u00fa.\u0099.\u00d1Mq!\u0017\u0095\u0007p\u009a\u00f1%\u0013\u00b3\u00bf\u0001\u00f3\u001b2\u0091$\u001dD*\u00ee<jh\u00a6(\u001fz\u000e\u000bf\u0019\u00f6|e\UI}\u00c9\\\u00e3\u0086\u0016n\u00b4\u00cb\u00e3\u00aa\u00e8\u0013\u00f7.\u00c7\u00f1\u00f7\u00fd\u00d0^%\u001a\u00d62i\u00b0el\"\u00f3\u00a2\u00d0_\u00ccl\u00b6\u0007\u0083\u0000q\u00b4\u00b2\bK\u00a6\u00f8\u00bc;%5F\u00d7,\u00e3\u00d4\u00d1\u00cb\u00f5\u00d7\u00fe\u0083\t\u00da\u00ad\u0007\u009dx1\u0016\u00b0\u0002q\u00afq\u00d5'\u00cd\b\u0003\u0097M\u000f\u0010]\u0001\u00f2\u00d32\u00d3\u00e7\u00ae\u001e\u001aW\u00c7{K\u00ecs\u00cbF\u00cfM\u00e0c\u00ca\u00c2\u0093\u00e3\u0089\u009c\u00b3\OBFSTR\u0017}_\u00f2\u00ec\u00da\u0004\u00eb\u0005\u00cc\u00b8\u00b2\u00d7H`\u00e7\u00fd\u008c\u00b6\u00ce\u00b4\u00f1\u00d8\u0093\u00f3\u001c;\u008a\u0000#\u00d6\u00c9\u00e0\u008ea\u0084{\u00c8\u00d0\u00fdARU\u0083\u009f\u00c1\u00a8\u00ad\u0084I\u00f8\u00f25\u00bc\u00189-\u00ae=\u0002Xc2\u0091B\u00e4\u0096\u00a5\u00ab\u009fgdHy.\u00eb\u0094\u00f1\u00b0\u00e4a\u00036w\u00dfK;\u0000\u00d3\u00ad\u00ed\u0002\u00ec\u00d4\b~\u00c5\u0088\u00f5=\u00d6\u001c1\u00ea\u00cc\u00aa{\u00d7\u00b8\u001c\u00c3\u00afm\u0007,0\u00a9\u0002\u00b8\b^WM0".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v12 = var6_19;
                    v13 = var3_20++;
                    v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl88:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "r\u0014\u00bc\u0092\u00f6\u0005\u00c6'B\u00ac\u00b0(\u00ba\u00c5]\u00da";
                    var5_22 = "r\u0014\u00bc\u0092\u00f6\u0005\u00c6'B\u00ac\u00b0(\u00ba\u00c5]\u00da".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v12 = var6_19;
                        v13 = var3_20++;
                        v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl101:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v14;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v16 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl114:
                // 1 sources

                ** continue;
            }
        }
        MaceElytraTarget.ab = var6_19;
        MaceElytraTarget.fb = new Integer[56];
        var33_27 = new KProperty[MaceElytraTarget.c("g", (int)2573, (long)(8462127706337278688L ^ var20))];
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)10077, (long)(5137647274558714548L ^ var20)), (String)MaceElytraTarget.b("n", (int)19926, (long)(9073976734988638283L ^ var20)), 0));
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)7053, (long)(7764600242063166979L ^ var20)), (String)MaceElytraTarget.b("n", (int)32414, (long)(2409847277751020364L ^ var20)), 0));
        var33_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)8948, (long)(4530945451060492040L ^ var20)), (String)MaceElytraTarget.b("n", (int)14912, (long)(4240195829834117042L ^ var20)), 0));
        var33_27[3] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)3391, (long)(3959561844796053704L ^ var20)), (String)MaceElytraTarget.b("n", (int)25704, (long)(873743164952457611L ^ var20)), 0));
        var33_27[4] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)10309, (long)(2168378046471601546L ^ var20)), (String)MaceElytraTarget.b("n", (int)6221, (long)(4042499252682018252L ^ var20)), 0));
        var33_27[5] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)18770, (long)(8024114561321180341L ^ var20)), (String)MaceElytraTarget.b("n", (int)28711, (long)(6621731441347077559L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)27472, (long)(1509652353299258253L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)18485, (long)(5757782521879174582L ^ var20)), (String)MaceElytraTarget.b("n", (int)21991, (long)(7177859190334029831L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)31225, (long)(3628410473883371820L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)27141, (long)(5076735456020414343L ^ var20)), (String)MaceElytraTarget.b("n", (int)24790, (long)(2057254669499118887L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)32098, (long)(2653597912690600074L ^ var20)), (String)MaceElytraTarget.b("n", (int)10452, (long)(5049227428325326113L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)4313, (long)(935637974847479829L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)16853, (long)(6986410638944244785L ^ var20)), (String)MaceElytraTarget.b("n", (int)15773, (long)(6947510422386927636L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)6363, (long)(5969806077086328849L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)21001, (long)(242620189488154523L ^ var20)), (String)MaceElytraTarget.b("n", (int)5100, (long)(9108064356407658081L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)25040, (long)(4843823370010005811L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)4288, (long)(5990470763826332933L ^ var20)), (String)MaceElytraTarget.b("n", (int)18436, (long)(7549006981174631910L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)23615, (long)(2128836920296442363L ^ var20)), (String)MaceElytraTarget.b("n", (int)3804, (long)(3815256944677247817L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)18121, (long)(1761188072189900288L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)3035, (long)(6902938634010025567L ^ var20)), (String)MaceElytraTarget.b("n", (int)2725, (long)(6251896053909315406L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)8718, (long)(8361786147201897181L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)19881, (long)(7821859806214920226L ^ var20)), (String)MaceElytraTarget.b("n", (int)30990, (long)(6906720820255304921L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)10645, (long)(7994330314769095025L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)26759, (long)(4432598741975153920L ^ var20)), (String)MaceElytraTarget.b("n", (int)7973, (long)(5005008683911301809L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)6602, (long)(7106589857737632015L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)23883, (long)(6394595434016606369L ^ var20)), (String)MaceElytraTarget.b("n", (int)32694, (long)(7441301810485832305L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)13621, (long)(4062117282442823153L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)15304, (long)(1296516637662637616L ^ var20)), (String)MaceElytraTarget.b("n", (int)5812, (long)(1702097729399309137L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)14504, (long)(5165364471201482879L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)3440, (long)(4625537696949623024L ^ var20)), (String)MaceElytraTarget.b("n", (int)9499, (long)(7057049914618441939L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)11, (long)(5743161752301269207L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)27505, (long)(423147140214767287L ^ var20)), (String)MaceElytraTarget.b("n", (int)31631, (long)(5476966648269450831L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)12091, (long)(8727112622594023381L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)9299, (long)(9197222480582832542L ^ var20)), (String)MaceElytraTarget.b("n", (int)21357, (long)(7531910979230893718L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)22794, (long)(2070741113577613764L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)2027, (long)(3001598439283348085L ^ var20)), (String)MaceElytraTarget.b("n", (int)14760, (long)(5960509262746676326L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)14755, (long)(166239157213186391L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)15225, (long)(3124654121484414624L ^ var20)), (String)MaceElytraTarget.b("n", (int)14714, (long)(4794657840539036905L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)19197, (long)(148916842807409205L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)9223, (long)(6729128164295078394L ^ var20)), (String)MaceElytraTarget.b("n", (int)7692, (long)(2029700332536679411L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)4814, (long)(5891094434978521656L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)4244, (long)(8679045319277659405L ^ var20)), (String)MaceElytraTarget.b("n", (int)29700, (long)(2842970965033165264L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)2817, (long)(1826820470184606702L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)16353, (long)(5804827992026802748L ^ var20)), (String)MaceElytraTarget.b("n", (int)10193, (long)(1277234243709006463L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)12785, (long)(9020807469617201414L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)2419, (long)(8321938445909777660L ^ var20)), (String)MaceElytraTarget.b("n", (int)30980, (long)(7531904541603179719L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)19961, (long)(3206342403735371027L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)23943, (long)(8892343824110618715L ^ var20)), (String)MaceElytraTarget.b("n", (int)19669, (long)(7890841121021991206L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)5905, (long)(3383968918770018273L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)8081, (long)(4054186835206851136L ^ var20)), (String)MaceElytraTarget.b("n", (int)27551, (long)(5840866646138568303L ^ var20)), 0));
        var33_27[MaceElytraTarget.c("g", (int)22084, (long)(339535657543050915L ^ var20))] = Reflection.property1(new PropertyReference1Impl(MaceElytraTarget.class, (String)MaceElytraTarget.b("n", (int)26912, (long)(1168890893402324190L ^ var20)), (String)MaceElytraTarget.b("n", (int)9544, (long)(6738991264994488535L ^ var20)), 0));
        MaceElytraTarget.C = var33_27;
        MaceElytraTarget.Q = new MaceElytraTarget(var31_7);
        MaceElytraTarget.K = SettingFactory.o(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)18112, (long)(4983122384834335569L ^ var20)), (int)MaceElytraTarget.c("g", (int)2817, (long)(1826820470184606702L ^ var20)), new IntRange((int)MaceElytraTarget.c("g", (int)2817, (long)(1826820470184606702L ^ var20)), (int)MaceElytraTarget.c("g", (int)16439, (long)(8065395390375997673L ^ var20))), var22Fixall, null, null, (int)MaceElytraTarget.c("g", (int)4814, (long)(5891094434978521656L ^ var20)), null);
        MaceElytraTarget.R = SettingFactory.o(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)24720, (long)(4445635856415798549L ^ var20)), WatermarkWidget, new IntRange(0, (int)MaceElytraTarget.c("g", (int)25490, (long)(1161971469349229380L ^ var20))), var22Fixall, null, null, (int)MaceElytraTarget.c("g", (int)4814, (long)(5891094434978521656L ^ var20)), null);
        MaceElytraTarget.m = SettingFactory.o(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)12526, (long)(4901347602927019264L ^ var20)), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), new IntRange(0, (int)MaceElytraTarget.c("g", (int)13467, (long)(7107879135139644490L ^ var20))), var22Fixall, null, null, (int)MaceElytraTarget.c("g", (int)4814, (long)(5891094434978521656L ^ var20)), null);
        MaceElytraTarget.Y = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)2399, (long)(30769681331346629L ^ var20)), true, null, null, (int)MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20)), var29_6, null);
        MaceElytraTarget.M = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)29733, (long)(1135388842543620595L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vS(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        MaceElytraTarget.A = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)22475, (long)(7288010089057190465L ^ var20)), true, null, null, (int)MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20)), var29_6, null);
        MaceElytraTarget.I = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)29266, (long)(5578577784646641538L ^ var20)), false, null, null, (int)MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20)), var29_6, null);
        MaceElytraTarget.J = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)21732, (long)(5683984992842776907L ^ var20)), true, null, null, (int)MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20)), var29_6, null);
        MaceElytraTarget.w = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)13104, (long)(4688452318836123363L ^ var20)), true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        MaceElytraTarget.z = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)18045, (long)(853002347929834372L ^ var20)), false, null, null, (int)MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20)), var29_6, null);
        MaceElytraTarget.N = SettingFactory.R(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)22367, (long)(7469905637690311364L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        MaceElytraTarget.f = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)10960, (long)(1789325927323107110L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, va(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.d = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)13438, (long)(1061783087360532896L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.B = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)3002, (long)(6507415931805523569L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.o = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)9376, (long)(7430775672904773948L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.u = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)2137, (long)(7368545044343709058L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, e(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.n = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)20647, (long)(2368652769303266685L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vw(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.k = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)23755, (long)(8912633895271827789L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vq(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.c = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)15119, (long)(812810602703482566L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.i = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)6403, (long)(5160535993306107029L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vi(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.g = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)1613, (long)(3756022431444849568L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.l = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)29936, (long)(8023709749238309170L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vQ(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.x = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)25388, (long)(1778953246990972640L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.T = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)24612, (long)(8225395315426276837L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, vl(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.q = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)6701, (long)(7423398062553255911L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.b = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)2681, (long)(3070542049778130847L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v3(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.r = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)13730, (long)(8352227617624809597L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.W = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)5139, (long)(5067468120796643839L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.X = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)9739, (long)(7626983052451672963L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.P = SettingFactory.g(MaceElytraTarget.Q, (String)MaceElytraTarget.b("n", (int)13313, (long)(5877146324060299744L ^ var20)), 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v2(), ()Ljava/lang/Boolean;)(), (int)MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20)), var24_2, null);
        MaceElytraTarget.s = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        MaceElytraTarget.L = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        MaceElytraTarget.V = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        var33_27 = new Pair[MaceElytraTarget.c("g", (int)11, (long)(5743161752301269207L ^ var20))];
        var33_27[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(0.155f));
        var33_27[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(0.16f));
        var33_27[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(0.19f));
        var33_27[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(0.22f));
        var33_27[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(0.22f));
        var33_27[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(0.27f));
        var33_27[MaceElytraTarget.c("g", (int)27472, (long)(1509652353299258253L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(0.28f));
        var33_27[MaceElytraTarget.c("g", (int)31225, (long)(3628410473883371820L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(0.34f));
        var33_27[MaceElytraTarget.c("g", (int)7795, (long)(8792927049197645471L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(0.37f));
        var33_27[MaceElytraTarget.c("g", (int)4313, (long)(935637974847479829L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(0.37f));
        var33_27[MaceElytraTarget.c("g", (int)6363, (long)(5969806077086328849L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(0.34f));
        var33_27[MaceElytraTarget.c("g", (int)25040, (long)(4843823370010005811L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(0.34f));
        var33_27[MaceElytraTarget.c("g", (int)7321, (long)(3803320505668562044L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(0.2f));
        var33_27[MaceElytraTarget.c("g", (int)18121, (long)(1761188072189900288L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(0.18f));
        var33_27[MaceElytraTarget.c("g", (int)8718, (long)(8361786147201897181L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(0.16f));
        var33_27[MaceElytraTarget.c("g", (int)10645, (long)(7994330314769095025L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(0.16f));
        var33_27[MaceElytraTarget.c("g", (int)6602, (long)(7106589857737632015L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(0.13f));
        var33_27[MaceElytraTarget.c("g", (int)13621, (long)(4062117282442823153L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(0.13f));
        var33_27[MaceElytraTarget.c("g", (int)14504, (long)(5165364471201482879L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(0.13f));
        MaceElytraTarget.y = MapsKt.hashMapOf(var33_27);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xDC5;
        if (v[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])U.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    U.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MaceElytraTarget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = t[n11].getBytes("ISO-8859-1");
            MaceElytraTarget.v[n11] = MaceElytraTarget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return v[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MaceElytraTarget.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MaceElytraTarget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x28CA;
        if (UniformBuffer[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = CrystalDamageCalc[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])EnumHolder53.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    EnumHolder53.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MaceElytraTarget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MaceElytraTarget.fb[n11] = n12;
        }
        return UniformBuffer[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MaceElytraTarget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/MaceElytraTarget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MaceElytraTarget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MaceElytraTarget.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

