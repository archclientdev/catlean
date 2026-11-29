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
import java.util.Iterator;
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
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import su.catlean.Notifications;
import su.catlean.CDLOFc;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PostSyncEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.FireWorkVectorEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ElytraFreeze;
import su.catlean.Blink;
import su.catlean.GuiMove;
import su.catlean.EntityUtil23;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.EnumHolder123;
import su.catlean.HDhNpc;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class ElytraTarget
extends ModuleBase {
    @NotNull
    public static final ElytraTarget S;
    static final KProperty[] O;
    @NotNull
    private static final LambdaFn33 C;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn29 P;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final LambdaFn29 u;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final LambdaFn33 Y;
    @NotNull
    private static final LambdaFn33 Q;
    @NotNull
    private static final LambdaFn33 AF;
    @NotNull
    private static final LambdaFn33 c;
    @NotNull
    private static final LambdaFn33 s;
    @NotNull
    private static final LambdaFn33 w;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 A6;
    @NotNull
    private static final LambdaFn33 U;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn33 N;
    @NotNull
    private static final LambdaFn33 AQ;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final LambdaFn33 r;
    @NotNull
    private static final LambdaFn33 g;
    @NotNull
    private static final LambdaFn33 y;
    @NotNull
    private static final LambdaFn33 l;
    @NotNull
    private static final LambdaFn33 AD;
    @NotNull
    private static final LambdaFn33 A;
    @NotNull
    private static final n b;
    @NotNull
    private static final n K;
    @NotNull
    private static final n d;
    @NotNull
    private static final n B;
    private static boolean R;
    @Nullable
    private static Rotation m;
    @Nullable
    private static Direction q;
    private static boolean i;
    @Nullable
    private static Box V;
    @Nullable
    private static Box e;
    @Nullable
    private static Vec3d t;
    @NotNull
    private static final HashMap J;
    @NotNull
    private static HashMap AC;
    private static boolean n;
    private static final long CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final String[] EnumHolder53;
    private static final Map ODEWc;
    private static final long[] PolygonRenderPass;
    private static final Integer[] jb;
    private static final Map obfMemberC;

    private ElytraTarget(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x481838BFC322L;
        super(l11, (String)((Object)ElytraTarget.b("f", (int)14948, (long)(0x364141898F15EE06L ^ l10))), CategoryRegistry.c(), null, 4, null);
    }

    private final float UE(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4360D6A11EAFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)C.k((short)n10, this, O[0], (short)n11, n12)).floatValue();
    }

    private final boolean Ut(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x518D5AC57D19L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n12, this, O[1], (short)n13, n14);
    }

    private final int V(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x1077F46E6744L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n11, this, O[WatermarkWidget], (short)n12, n13)).intValue();
    }

    private final boolean e(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x53C69604EAF9L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, O[3], (short)n11, n12);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4056B8C999D0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, O[4], (short)n11, n12);
    }

    private final int P(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x2E1A5963F0E1L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)u.k((short)n11, this, O[5], (short)n12, n13)).intValue();
    }

    private final boolean R(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3A32E9B3D5E5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, O[ElytraTarget.c("a", (int)12626, (long)(0x127326CEF7B01DCL ^ l10))], (short)n11, n12);
    }

    private final boolean Ud(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x19A7FB4E692EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n11, this, O[ElytraTarget.c("a", (int)24554, (long)(0x6482841B135D3AAL ^ l10))], (short)n12, n13);
    }

    private final boolean UN(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x78B30B58BCCFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, O[ElytraTarget.c("a", (int)8291, (long)(0x6154CEA3A92DF9FDL ^ l10))], (short)n11, n12);
    }

    private final boolean L(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x1CADBED33102L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)f.k((short)n10, this, O[ElytraTarget.c("a", (int)25524, (long)(0x6D91273B5DA337D9L ^ l11))], (short)n11, n12);
    }

    private final boolean UY(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2FA45F9EA4D5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, O[ElytraTarget.c("a", (int)26903, (long)(0x511F8E6C8FE9288FL ^ l10))], (short)n11, n12);
    }

    private final boolean UA(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7E989FE093EEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, O[ElytraTarget.c("a", (int)6378, (long)(0x78555A277E046E65L ^ l10))], (short)n11, n12);
    }

    private final float S(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x298FF16B3C64L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Y.k((short)n10, this, O[ElytraTarget.c("a", (int)32459, (long)(0xD82E8DA9CBFA7C6L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float h(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x524AA6F22CFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Q.k((short)n10, this, O[ElytraTarget.c("a", (int)8898, (long)(0x54436FB26D7BEB48L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float U5(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x276881AA5A46L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)AF.k((short)n11, this, O[ElytraTarget.c("a", (int)8745, (long)(0x4C7E1F23934C9D1FL ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float j(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4B8D114FC227L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, O[ElytraTarget.c("a", (int)4795, (long)(0x212297532F32B5DEL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float I(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7DE8DF7FA630L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, O[ElytraTarget.c("a", (int)23389, (long)(0x627F69A91ECF9827L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float Y(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x66FF9E69CBD7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, O[ElytraTarget.c("a", (int)15396, (long)(0x48141A25B36892ADL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float i(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3A03B47447A9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, O[ElytraTarget.c("a", (int)5617, (long)(0x5501AAE3E1B6373AL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float T(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3FF6A0BF0873L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A6.k((short)n10, this, O[ElytraTarget.c("a", (int)11738, (long)(0x26437D9DF843C0D0L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float Uc(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2A08B232130EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)U.k((short)n10, this, O[ElytraTarget.c("a", (int)20742, (long)(0x4D37C8A6115CA74DL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float UD(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6743037D1FA0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, O[ElytraTarget.c("a", (int)27217, (long)(0x3245198CCA0D108DL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float U7(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3347DB517C02L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, O[ElytraTarget.c("a", (int)15123, (long)(0x5BDD08377764A250L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float d(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x45EC9EDE70A9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)AQ.k((short)n10, this, O[ElytraTarget.c("a", (int)20966, (long)(0x5AA548872FFE442BL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float UV(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x472CA449BAECL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, O[ElytraTarget.c("a", (int)12025, (long)(0x1850324E6170717FL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float y(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1531EC02B221L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)r.k((short)n10, this, O[ElytraTarget.c("a", (int)4607, (long)(0xF9D0CACB19846A1L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float UL(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x15896EC7B8EDL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)g.k((short)n11, this, O[ElytraTarget.c("a", (int)8150, (long)(0xB55F7007413425BL ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float c(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0xB56BBACEB56L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)y.k((short)n10, this, O[ElytraTarget.c("a", (int)23170, (long)(0x462EC034C872D4B3L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float t(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1C6944614045L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)l.k((short)n10, this, O[ElytraTarget.c("a", (int)12790, (long)(0x5533F3D9E2AE94D5L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float k(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0xD3F8CC7B5FCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)AD.k((short)n10, this, O[ElytraTarget.c("a", (int)28171, (long)(0x10C51E216A073E84L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float H(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x29E7ED21EFAFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n11, this, O[ElytraTarget.c("a", (int)30182, (long)(0x285C66D16DAF7F1BL ^ l10))], (short)n12, n13)).floatValue();
    }

    @NotNull
    public final HashMap C() {
        return J;
    }

    @Override
    public void a(long l10) {
        block9: {
            block10: {
                Blink kp2;
                int n10;
                int n11;
                int n12;
                block11: {
                    boolean bl2;
                    block8: {
                        long l11 = l10;
                        long l12 = l11 ^ 0x24F4A7C5EDFCL;
                        n12 = (int)(l12 >>> 32);
                        n11 = (int)(l12 << 32 >>> 40);
                        n10 = (int)(l12 << 56 >>> 56);
                        long l13 = l11 ^ 0x663C97BE4667L;
                        CallSite callSite = ReflectionInterop.a("A", (long)4269804588693841379L, (long)l10);
                        try {
                            try {
                                try {
                                    bl2 = i;
                                    if (callSite == null) break block8;
                                    if (!bl2) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4273250762167961740L, (long)l10);
                                }
                                if (l10 < 0L) break block10;
                                kp2 = Blink.B;
                                if (callSite == null) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4273250762167961740L, (long)l10);
                            }
                            bl2 = kp2.Z(l13);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4273250762167961740L, (long)l10);
                        }
                    }
                    try {
                        if (!bl2) break block9;
                        Notifications.e.v(true);
                        kp2 = Blink.B;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4273250762167961740L, (long)l10);
                    }
                }
                kp2.l(n12, n11, (byte)n10);
            }
            Notifications.e.v(false);
        }
    }

    @Flow
    private final void E(PostSyncEvent postSyncEvent) {
        block74: {
            Object object;
            int n10;
            CallSite callSite;
            int n11;
            int n12;
            int n13;
            long l10;
            long l11;
            long l12;
            long l13;
            block73: {
                block71: {
                    long l14;
                    block72: {
                        int n14;
                        int n15;
                        int n16;
                        int n17;
                        long l15;
                        long l16;
                        block69: {
                            block70: {
                                int n18;
                                int n19;
                                int n20;
                                int n21;
                                block67: {
                                    block63: {
                                        block68: {
                                            block66: {
                                                ClientPlayerEntity clientPlayerEntity;
                                                int n22;
                                                long l17;
                                                block65: {
                                                    block64: {
                                                        boolean bl2;
                                                        block62: {
                                                            block60: {
                                                                block61: {
                                                                    long l18 = l13 = CrystalDamageCalc ^ 0x7E71C0CE4E09L;
                                                                    long l19 = l18 ^ 0x4D77B62285E1L;
                                                                    n21 = (int)(l19 >>> 32);
                                                                    n20 = (int)(l19 << 32 >>> 40);
                                                                    n19 = (int)(l19 << 56 >>> 56);
                                                                    long l20 = l18 ^ 0x2A0A0C587AADL;
                                                                    int n23 = (int)(l20 >>> 48);
                                                                    int n24 = (int)(l20 << 16 >>> 32);
                                                                    int n25 = (int)(l20 << 48 >>> 48);
                                                                    long l21 = l18 ^ 0x502C532B8DD6L;
                                                                    l17 = l21 >>> 16;
                                                                    n22 = (int)(l21 << 48 >>> 48);
                                                                    l12 = l18 ^ 0x6773B43A50A7L;
                                                                    l16 = l18 ^ 0x35220460696FL;
                                                                    l15 = l18 ^ 0xFBF86592E7AL;
                                                                    long l22 = l18 ^ 0x3432E6A0001BL;
                                                                    l11 = l18 ^ 0x6FB98FC37139L;
                                                                    l10 = l18 ^ 0x45DC6D72BEA1L;
                                                                    long l23 = l18 ^ 0x23CE747089F8L;
                                                                    n13 = (int)(l23 >>> 32);
                                                                    n12 = (int)(l23 << 32 >>> 48);
                                                                    n11 = (int)(l23 << 48 >>> 48);
                                                                    l14 = l18 ^ 0x70A7AC62B509L;
                                                                    long l24 = l18 ^ 0x552616B6D5FAL;
                                                                    n17 = (int)(l24 >>> 48);
                                                                    n16 = (int)(l24 << 16 >>> 48);
                                                                    n15 = (int)(l24 << 32 >>> 32);
                                                                    callSite = ReflectionInterop.a("A", (long)6006690458666438142L, (long)l13);
                                                                    try {
                                                                        try {
                                                                            bl2 = this.UN(l22);
                                                                            if (callSite == null) break block60;
                                                                            if (!bl2) break block61;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                                        }
                                                                        Blink.B.i((char)n23, n24, (char)n25);
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                                    }
                                                                }
                                                                bl2 = Intrinsics.areEqual(Mc.f(l12).getInventory().getStack((int)ElytraTarget.c("a", (int)2311, (long)(0x5E96D7D74E084C33L ^ l13))).getItem(), Items.ELYTRA);
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (callSite == null) break block62;
                                                                        if (!bl2) break block63;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                                    }
                                                                    clientPlayerEntity = Mc.f(l12);
                                                                    if (callSite == null) break block64;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                                }
                                                                bl2 = clientPlayerEntity.isGliding();
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                            }
                                                        }
                                                        try {
                                                            if (!bl2) break block63;
                                                            clientPlayerEntity = Aura.B.hL();
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (callSite == null) break block65;
                                                            if (clientPlayerEntity == null) break block63;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                        }
                                                        clientPlayerEntity = Aura.B.hL();
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        n18 = clientPlayerEntity instanceof PlayerEntity;
                                                        if (callSite == null) break block66;
                                                        if (n18 == 0) break block63;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                    }
                                                    n18 = this.L(l17, (char)n22) ? 1 : 0;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (callSite == null) break block67;
                                                        if (n18 == 0) break block68;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                    }
                                                    Entity entity = Aura.B.hL();
                                                    long cfr_ignored_0 = 0x7D2F754CFA2E731L ^ l13;
                                                    Intrinsics.checkNotNull(entity, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                                    n18 = ((PlayerEntity)entity).isGliding() ? 1 : 0;
                                                    if (callSite == null) break block67;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                }
                                                if (n18 != 0) break block63;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                            }
                                        }
                                        n18 = 1;
                                        break block67;
                                    }
                                    n18 = 0;
                                }
                                n14 = n18;
                                try {
                                    try {
                                        try {
                                            try {
                                                n10 = n14;
                                                if (callSite == null) break block69;
                                                if (n10 != 0) break block70;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                            }
                                            n10 = Blink.B.Z(l15) ? 1 : 0;
                                            if (callSite == null) break block69;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                        }
                                        if (n10 == 0) break block70;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                    }
                                    Notifications.e.v(true);
                                    Blink.B.l(n21, n20, (byte)n19);
                                    i = false;
                                    Notifications.e.v(false);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                }
                            }
                            n10 = EntityUtil23.V.Z();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (callSite == null) break block71;
                                                    if (n10 != EntityUtil23.V.o()) break block72;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                                }
                                                n10 = this.Ud((short)n17, (short)n16, n15) ? 1 : 0;
                                                if (callSite == null) break block71;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                            }
                                            if (n10 == 0) break block72;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                        }
                                        n10 = ElytraFreeze.R.Z(l15) ? 1 : 0;
                                        if (callSite == null) break block71;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                    }
                                    if (n10 != 0) break block72;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                                }
                                n10 = n14;
                                if (callSite == null) break block71;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                            }
                            if (n10 == 0) break block72;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                        }
                        R = true;
                        m = this.Up(l16);
                        K.S(l10);
                        object = HDhNpc.Z;
                        CallSite callSite2 = ElytraTarget.c("a", (int)1009, (long)(0x6AEE13F906CA46ECL ^ l13));
                        boolean bl3 = false;
                        ((HDhNpc)object).d().execute(new CDLOFc((int)callSite2));
                    }
                    n10 = d.s(l14, 5) ? 1 : 0;
                }
                try {
                    try {
                        if (callSite == null) break block73;
                        if (n10 == 0) break block74;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                    }
                    n10 = Mc.f(l12).isOnGround() ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                }
            }
            if (n10 == 0) {
                boolean bl4;
                block75: {
                    object = new Item[1];
                    try {
                        try {
                            long cfr_ignoredFixall = 0x5F75980ECE62AC7BL ^ l13;
                            Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, "FIREWORK_ROCKET");
                            bl4 = ItemUtil.I.Q(n13, (short)n12, (Item[])object, n11).y();
                            if (callSite == null) break block75;
                            if (!bl4) break block74;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                        }
                        bl4 = Mc.f(l12).checkGliding();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                    }
                }
                try {
                    if (bl4) {
                        ElytraSwap.P.x(true);
                        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l12), ClientCommandC2SPacket.Mode.START_FALL_FLYING), l11);
                        d.S(l10);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6003521978249978001L, (long)l13);
                }
            }
        }
    }

    @Flow(priority=-10)
    private final void F(PlayerUpdateEvent playerUpdateEvent) {
        block39: {
            int n10;
            long l10;
            long l11;
            long l12;
            int n11;
            long l13;
            long l14;
            block40: {
                CallSite callSite;
                int n12;
                long l15;
                block38: {
                    long l16;
                    int n13;
                    int n14;
                    int n15;
                    block34: {
                        long l17;
                        block35: {
                            block37: {
                                block36: {
                                    block32: {
                                        long l18;
                                        block33: {
                                            long l19 = l14 = CrystalDamageCalc ^ 0x3D0FA86A9955L;
                                            long l20 = l19 ^ 0xFC36764FD23L;
                                            long l21 = l19 ^ 0x5C3913588171L;
                                            l13 = l21 >>> 8;
                                            n11 = (int)(l21 << 56 >>> 56);
                                            l17 = l19 ^ 0x240DDC9E87FBL;
                                            long l22 = l19 ^ 0x1F8871320CCCL;
                                            n15 = (int)(l22 >>> 48);
                                            n14 = (int)(l22 << 16 >>> 48);
                                            n13 = (int)(l22 << 32 >>> 32);
                                            l18 = l19 ^ 0x35CD6CEFBE6DL;
                                            l12 = l19 ^ 0x6A205D669FDL;
                                            l11 = l19 ^ 0x4FA93D95F258L;
                                            l16 = l19 ^ 0x33D9C4C66255L;
                                            long l23 = l19 ^ 0x21E5DC3F9B69L;
                                            l15 = l23 >>> 32;
                                            n12 = (int)(l23 << 32 >>> 32);
                                            l10 = l19 ^ 0x68A74AE3613BL;
                                            callSite = ReflectionInterop.a("A", (long)-8935055504461374814L, (long)l14);
                                            try {
                                                try {
                                                    try {
                                                        n10 = R;
                                                        if (callSite == null) break block32;
                                                        if (n10 == 0) break block33;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                                    }
                                                    if (m == null) break block33;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                                }
                                                Rotation qq2 = m;
                                                Intrinsics.checkNotNull(qq2);
                                                InputManager.Z.j(l20, qq2, (int)ElytraTarget.c("a", (int)30096, (long)(0x43B237A4D87F67C2L ^ l14)));
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                            }
                                        }
                                        n10 = this.R(l18);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite == null) break block34;
                                                            if (n10 == 0) break block35;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                                        }
                                                        n10 = Mc.f(l17).isUsingItem();
                                                        if (callSite == null) break block34;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                                    }
                                                    if (n10 == 0) break block35;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                                }
                                                n10 = Mc.f(l17).getMainHandStack().getComponents().contains(DataComponentTypes.FOOD) ? 1 : 0;
                                                if (callSite == null) break block36;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                            }
                                            if (n10 != 0) break block37;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                        }
                                        n10 = Mc.f(l17).getMainHandStack().getComponents().contains(DataComponentTypes.POTION_CONTENTS) ? 1 : 0;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                    }
                                }
                                try {
                                    if (callSite == null) break block34;
                                    if (n10 == 0) break block35;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                                }
                            }
                            return;
                        }
                        n10 = Mc.f(l17).isGliding();
                    }
                    try {
                        try {
                            if (callSite == null) break block38;
                            if (n10 != 0) {
                            }
                            break block39;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                        }
                        n10 = b.s(l16, this.V((char)n15, (short)n14, n13)) ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                    }
                }
                try {
                    try {
                        if (callSite == null) break block40;
                        if (n10 == 0) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                    }
                    float f10 = MovementEngine.v.b() * 72.0f - (float)this.P(l15, n12);
                    n10 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
                }
            }
            try {
                if (n10 < 0) {
                    this.k(l10, this.e(l13, (byte)n11), this.p(l11));
                    b.S(l12);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8931614358506309683L, (long)l14);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void R(FireWorkVelocityEvent var1Fixall) {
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
                                                                        EnumHolder135 = var2_2 = ElytraTarget.ab ^ 5832785938679L;
                                                                        var4_3 = EnumHolder135 ^ 31114787182169L;
                                                                        var6_4 = EnumHolder135 ^ 128094374799492L;
                                                                        var8_5 = EnumHolder135 ^ 26502087974655L;
                                                                        var10_6 = EnumHolder135 ^ 80430778034628L;
                                                                        var12_7 = EnumHolder135 ^ 52664817703245L;
                                                                        Proxy = ReflectionInterop.a("A", (long)6170624295461882624L, (long)var2_2);
                                                                        var1Fixall.cancel();
                                                                        var14_8 = Proxy;
                                                                        try {
                                                                            try {
                                                                                ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                                if (var14_8 == null) break block32;
                                                                                Internal36 = Mc.f(var4_3).getRotationVector();
                                                                                Intrinsics.checkNotNullExpressionValue(Internal36, (String)ElytraTarget.b("f", (int)17211, (long)(2177190460275759975L ^ var2_2)));
                                                                                if (!ShaderManager.call(Internal36)) break block33;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)6174066004050257519L, (long)var2_2);
                                                                            }
                                                                            ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder136) {
                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)6174066004050257519L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    EnumHolder137 = ShaderManager.getVector();
                                                                    break block47;
                                                                }
                                                                ReflectionUtil157 = Mc.f(var4_3).getRotationVector();
                                                                EnumHolder137 = ReflectionUtil157;
                                                                4291741697879887520L ^ var2_2;
                                                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "getLookAngle(...)");
                                                            }
                                                            var15_9 = EnumHolder137;
                                                            try {
                                                                try {
                                                                    RenderUtil08 = this;
                                                                    if (var14_8 == null) break block34;
                                                                    if (!RenderUtil08.UA(var10_6)) break block35;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)6174066004050257519L, (long)var2_2);
                                                                }
                                                                RenderUtil08 = this;
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw ReflectionInterop.a("A", (Object)v10, (long)6174066004050257519L, (long)var2_2);
                                                            }
                                                        }
                                                        RenderUtil08.UX(var12_7);
                                                    }
                                                    var16_10 = Math.abs((float)Math.toDegrees(-Math.atan2(var15_9.y, Math.hypot(var15_9.x, var15_9.z))));
                                                    try {
                                                        try {
                                                            v11 = Blink.B.Z(var6_4);
                                                            if (var14_8 == null) break block36;
                                                            if (!v11) {
                                                            }
                                                            ** GOTO lbl74
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw ReflectionInterop.a("A", (Object)v12, (long)6174066004050257519L, (long)var2_2);
                                                        }
                                                        v11 = this.UY(var8_5);
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)6174066004050257519L, (long)var2_2);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var14_8 == null) break block37;
                                                        if (v11) break block38;
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw ReflectionInterop.a("A", (Object)v14, (long)6174066004050257519L, (long)var2_2);
                                                    }
lbl74:
                                                    // WatermarkWidget sources

                                                    v15 = 0.1f;
                                                    break block39;
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw ReflectionInterop.a("A", (Object)v16, (long)6174066004050257519L, (long)var2_2);
                                                }
                                            }
                                            v11 = this.UA(var10_6);
                                        }
                                        try {
                                            v17 = v11 != false ? ElytraTarget.AC : ElytraTarget.J;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw ReflectionInterop.a("A", (Object)v18, (long)6174066004050257519L, (long)var2_2);
                                        }
                                        var20_11 = ((Map)v17).entrySet();
                                        var21_12 = var20_11.iterator();
                                        try {
                                            try {
                                                v19 = var21_12;
                                                if (var14_8 == null) break block40;
                                                if (v19.hasNext()) break block41;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw ReflectionInterop.a("A", (Object)v20, (long)6174066004050257519L, (long)var2_2);
                                            }
                                            v21 = null;
                                            break block42;
                                        }
                                        catch (NumberFormatException v22) {
                                            throw ReflectionInterop.a("A", (Object)v22, (long)6174066004050257519L, (long)var2_2);
                                        }
                                    }
                                    v19 = var21_12.next();
                                }
                                var22_13 /* !! */  = v19;
                                try {
                                    try {
                                        v23 = var21_12;
                                        if (var14_8 == null) break block43;
                                        if (v23.hasNext()) break block44;
                                    }
                                    catch (NumberFormatException v24) {
                                        throw ReflectionInterop.a("A", (Object)v24, (long)6174066004050257519L, (long)var2_2);
                                    }
                                    v21 = var22_13 /* !! */ ;
                                    break block42;
                                }
                                catch (NumberFormatException v25) {
                                    throw ReflectionInterop.a("A", (Object)v25, (long)6174066004050257519L, (long)var2_2);
                                }
                            }
                            v23 = var22_13 /* !! */ ;
                        }
                        var23_14 = (Map.Entry)v23;
                        var24_16 = false;
                        var23_15 = Math.abs(var16_10 - ((Number)var23_14.getKey()).floatValue());
                        do {
                            var24_17 = var21_12.next();
                            var25_19 = (Map.Entry)var24_17;
                            var26_20 = false;
                            var25_18 = Math.abs(var16_10 - ((Number)var25_19.getKey()).floatValue());
                            if (Float.compare(var23_15, var25_18) <= 0) continue;
                            var22_13 /* !! */  = var24_17;
                            var23_15 = var25_18;
                        } while (var21_12.hasNext());
                        v21 = var22_13 /* !! */ ;
                    }
                    try {
                        try {
                            v26 /* !! */  = (Map.Entry)v21;
                            if (var14_8 == null) break block45;
                            v27 = v26 /* !! */ ;
                            if (v26 /* !! */  == null) break block46;
                        }
                        catch (NumberFormatException v28) {
                            throw ReflectionInterop.a("A", (Object)v28, (long)6174066004050257519L, (long)var2_2);
                        }
                        v26 /* !! */  = v27.getValue();
                    }
                    catch (NumberFormatException v29) {
                        throw ReflectionInterop.a("A", (Object)v29, (long)6174066004050257519L, (long)var2_2);
                    }
                }
                v15 = ((Number)v26 /* !! */ ).floatValue();
                break block39;
            }
            v15 = 0.1f;
        }
        var17_21 = v15;
        var18_22 = 1.5f;
        v30 = Mc.f(var4_3).getVelocity();
        7823448681198354683L ^ var2_2;
        Intrinsics.checkNotNullExpressionValue(v30, "getDeltaMovement(...)");
        var19_23 = v30;
        var1Fixall.setVelocity(var19_23.add(var15_9.x * (double)var17_21 + (var15_9.x * (double)var18_22 - var19_23.x) * 0.5, var15_9.y * (double)var17_21 + (var15_9.y * (double)var18_22 - var19_23.y) * 0.5, var15_9.z * (double)var17_21 + (var15_9.z * (double)var18_22 - var19_23.z) * 0.5));
    }

    @Flow
    private final void p(Render3DEvent render3DEvent) {
        block20: {
            boolean bl2;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            block24: {
                block25: {
                    CallSite callSite;
                    long l15;
                    block23: {
                        long l16;
                        block22: {
                            Entity entity;
                            block21: {
                                Box box;
                                block19: {
                                    long l17 = l15 = CrystalDamageCalc ^ 0x50F878228F7L;
                                    l16 = l17 ^ 0x749F7C15C485L;
                                    l14 = l17 ^ 0x60B50F0FA7C6L;
                                    l13 = l17 ^ 0x5C065168DA01L;
                                    l12 = l17 ^ 0x243AACE1708DL;
                                    l11 = l17 ^ 0x441CCE360042L;
                                    l10 = l17 ^ 0x3056CEBB9FA7L;
                                    callSite = ReflectionInterop.a("A", (long)3864781567742634752L, (long)l15);
                                    try {
                                        box = e;
                                        if (callSite == null) break block19;
                                        if (box == null) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                                    }
                                    box = V;
                                }
                                try {
                                    try {
                                        try {
                                            if (box == null) break block20;
                                            entity = Aura.B.hL();
                                            if (callSite == null) break block21;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                                        }
                                        if (entity == null) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                                    }
                                    entity = Aura.B.hL();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                                }
                            }
                            try {
                                try {
                                    bl2 = entity instanceof PlayerEntity;
                                    if (callSite == null) break block22;
                                    if (!bl2) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                                }
                                Entity entity2 = Aura.B.hL();
                                long cfr_ignoredFixall = 0x12B435D35FBADC9DL ^ l15;
                                Intrinsics.checkNotNull(entity2, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                bl2 = ((PlayerEntity)entity2).isGliding();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                            }
                        }
                        try {
                            try {
                                if (callSite == null) break block23;
                                if (!bl2) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                            }
                            float f10 = this.UE(l16) - 0.0f;
                            bl2 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                        }
                    }
                    try {
                        if (callSite == null) break block24;
                        if (bl2) break block25;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3868222713354733167L, (long)l15);
                    }
                    bl2 = true;
                    break block24;
                }
                bl2 = false;
            }
            if (!bl2) {
                Box box = e;
                Intrinsics.checkNotNull(box);
                Box box2 = V;
                Intrinsics.checkNotNull(box2);
                Box box3 = ProjectionUtil.c(ProjectionUtil.A, box, box2, 0.0f, l10, 4, null);
                ProjectionUtil.Y(ProjectionUtil.A, box3, ColorPalette.I.Z(l13, 0), null, 4, null, l12);
                ProjectionUtil.B(ProjectionUtil.A, box3, RenderUtil.E.e(l14, ColorPalette.I.Z(l13, 0), 1.0f), null, 4, null, l11);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void g(ReceivePacket var1Fixall) {
        block14: {
            block16: {
                block15: {
                    var2_2 = ElytraTarget.ab ^ 18673561432255L;
                    var4_3 = var2_2 ^ 47650166669335L;
                    var6_4 = ReflectionInterop.a("A", (long)-1303119535700036792L, (long)var2_2);
                    try {
                        if (!(var1Fixall.getPacket() instanceof EntityAnimationS2CPacket) || Aura.B.hL() == null) break block14;
                    }
                    catch (NumberFormatException EnumHolder135) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder135, (long)-1304172641713152473L, (long)var2_2);
                    }
                    var7_5 = var1Fixall.getPacket();
                    try {
                        try {
                            Proxy = ((EntityAnimationS2CPacket)var7_5).getEntityId();
                            if (var6_4 == null) break block15;
                            ShaderManager = Aura.B.hL();
                            Intrinsics.checkNotNull(ShaderManager);
                            if (Proxy != ShaderManager.getId()) break block14;
                        }
                        catch (NumberFormatException Internal36) {
                            throw ReflectionInterop.a("A", (Object)Internal36, (long)-1304172641713152473L, (long)var2_2);
                        }
                        Proxy = ((EntityAnimationS2CPacket)var7_5).getAnimationId();
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-1304172641713152473L, (long)var2_2);
                    }
                }
                try {
                    try {
                        if (var6_4 == null) break block16;
                        if (Proxy != 0) {
                        }
                        ** GOTO lbl41
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-1304172641713152473L, (long)var2_2);
                    }
                    Proxy = ((EntityAnimationS2CPacket)var7_5).getAnimationId();
                }
                catch (NumberFormatException EnumHolder137) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-1304172641713152473L, (long)var2_2);
                }
            }
            try {
                if (Proxy != 3) break block14;
lbl41:
                // WatermarkWidget sources

                ElytraTarget.B.S(var4_3);
            }
            catch (NumberFormatException ReflectionUtil157) {
                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-1304172641713152473L, (long)var2_2);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void k(long a, boolean offhand, boolean alt) {
        block77: {
            block79: {
                block83: {
                    block81: {
                        block80: {
                            block69: {
                                block78: {
                                    block76: {
                                        block75: {
                                            block72: {
                                                block73: {
                                                    block70: {
                                                        block71: {
                                                            block67: {
                                                                EnumHolder135 = a = ElytraTarget.ab ^ a;
                                                                var5_4 = EnumHolder135 ^ 30047723340448L;
                                                                var7_5 = EnumHolder135 ^ 40063858637412L;
                                                                var9_6 = EnumHolder135 ^ 84371049317561L;
                                                                var11_7 = EnumHolder135 ^ 42609958451934L;
                                                                Proxy = EnumHolder135 ^ 94874499290086L;
                                                                var13_8 = (int)(Proxy >>> 32);
                                                                var14_9 = Proxy << 32 >>> 32;
                                                                ShaderManager = EnumHolder135 ^ 3413069967446L;
                                                                var16_10 = (int)(ShaderManager >>> 32);
                                                                var17_11 = ShaderManager << 32 >>> 32;
                                                                Internal36 = EnumHolder135 ^ 106437212971835L;
                                                                var19_12 = (int)(Internal36 >>> 32);
                                                                var20_13 = (int)(Internal36 << 32 >>> 48);
                                                                var21_14 = (int)(Internal36 << 48 >>> 48);
                                                                ReflectionUtil156 = EnumHolder135 ^ 139123930594498L;
                                                                var22_15 = (int)(ReflectionUtil156 >>> 56);
                                                                var23_16 = (int)(ReflectionUtil156 << 8 >>> 32);
                                                                var24_17 = (int)(ReflectionUtil156 << 40 >>> 40);
                                                                EnumHolder136 = EnumHolder135 ^ 110118709669883L;
                                                                var25_18 = (int)(EnumHolder136 >>> 48);
                                                                var26_19 = (int)(EnumHolder136 << 16 >>> 48);
                                                                var27_20 = (int)(EnumHolder136 << 32 >>> 32);
                                                                var28_21 = EnumHolder135 ^ 114228584729950L;
                                                                EnumHolder137 = EnumHolder135 ^ 38546209436856L;
                                                                var30_22 = (int)(EnumHolder137 >>> 32);
                                                                var31_23 = (int)(EnumHolder137 << 32 >>> 48);
                                                                var32_24 = (int)(EnumHolder137 << 48 >>> 48);
                                                                ReflectionUtil157 = EnumHolder135 ^ 122899481434219L;
                                                                var33_25 = (int)(ReflectionUtil157 >>> 32);
                                                                var34_26 = (int)(ReflectionUtil157 << 32 >>> 40);
                                                                var35_27 = (int)(ReflectionUtil157 << 56 >>> 56);
                                                                RenderUtil08 = EnumHolder135 ^ 91360617735882L;
                                                                var36_28 = (int)(RenderUtil08 >>> 48);
                                                                var37_29 = RenderUtil08 << 16 >>> 16;
                                                                ItemUtil10 = ReflectionInterop.a("A", (long)-459562711504705731L, (long)a);
                                                                var41_30 = new Item[1];
                                                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)ElytraTarget.b("f", (int)10234, (long)(4837067620372894615L ^ a)));
                                                                var40_31 = ItemUtil.I.b((Item[])var41_30, var5_4);
                                                                var39_32 = ItemUtil10;
                                                                var42_33 = new Item[1];
                                                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)ElytraTarget.b("f", (int)29363, (long)(6878644856409228984L ^ a)));
                                                                var41_30 = ItemUtil.I.Q(var19_12, (short)var20_13, var42_33, var21_14);
                                                                try {
                                                                    block68: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v10 = offhand;
                                                                                    if (var39_32 == null) break block67;
                                                                                    if (!v10) break block68;
                                                                                }
                                                                                catch (NumberFormatException v11) {
                                                                                    throw ReflectionInterop.a("A", (Object)v11, (long)-462876331485263278L, (long)a);
                                                                                }
                                                                                v12 = Blink.B.Z(var9_6);
                                                                                v13 = var39_32;
                                                                                if (a > 0L) {
                                                                                    if (v13 == null) break block69;
                                                                                }
                                                                                ** GOTO lbl198
                                                                            }
                                                                            catch (NumberFormatException v14) {
                                                                                throw ReflectionInterop.a("A", (Object)v14, (long)-462876331485263278L, (long)a);
                                                                            }
                                                                            if (a < 0L) break block69;
                                                                            if (v12 != 0) {
                                                                            }
                                                                            ** GOTO lbl187
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw ReflectionInterop.a("A", (Object)v15, (long)-462876331485263278L, (long)a);
                                                                        }
                                                                    }
                                                                    ItemUtil.I.f(var33_25, var34_26, (byte)var35_27);
                                                                    v10 = var40_31.y();
                                                                }
                                                                catch (NumberFormatException v16) {
                                                                    throw ReflectionInterop.a("A", (Object)v16, (long)-462876331485263278L, (long)a);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        v17 = var39_32;
                                                                        if (a >= 0L) {
                                                                            if (v17 == null) break block70;
                                                                            if (!v10) break block71;
                                                                        }
                                                                        ** GOTO lbl111
                                                                    }
                                                                    catch (NumberFormatException v18) {
                                                                        throw ReflectionInterop.a("A", (Object)v18, (long)-462876331485263278L, (long)a);
                                                                    }
                                                                    var40_31.t(var11_7);
                                                                    if (var39_32 != null) break block72;
                                                                }
                                                                catch (NumberFormatException v19) {
                                                                    throw ReflectionInterop.a("A", (Object)v19, (long)-462876331485263278L, (long)a);
                                                                }
                                                                ReflectionInterop.a("A", (Object)new int[1], (long)-485580779059004679L, (long)a);
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw ReflectionInterop.a("A", (Object)v20, (long)-462876331485263278L, (long)a);
                                                            }
                                                        }
                                                        v10 = var41_30.y();
                                                    }
                                                    try {
                                                        block74: {
                                                            try {
                                                                try {
                                                                    v17 = var39_32;
lbl111:
                                                                    // WatermarkWidget sources

                                                                    if (a >= 0L) {
                                                                        if (v17 == null) break block73;
                                                                        if (!v10) break block74;
                                                                    }
                                                                    ** GOTO lbl134
                                                                }
                                                                catch (NumberFormatException v21) {
                                                                    throw ReflectionInterop.a("A", (Object)v21, (long)-462876331485263278L, (long)a);
                                                                }
                                                                EntityUtil17.K(var41_30.I(), Mc.f(var7_5).getInventory().getSelectedSlot() % ElytraTarget.c("a", (int)8291, (long)(7013460628732530561L ^ a)) + 1, SlotActionType.SWAP, true, var13_8, var14_9);
                                                                ItemUtil.I.W((byte)var22_15, Mc.f(var7_5).getInventory().getSelectedSlot() % ElytraTarget.c("a", (int)8291, (long)(7013460628732530561L ^ a)) + 1, var23_16, var24_17);
                                                                if (var39_32 != null) break block72;
                                                            }
                                                            catch (NumberFormatException v22) {
                                                                throw ReflectionInterop.a("A", (Object)v22, (long)-462876331485263278L, (long)a);
                                                            }
                                                        }
                                                        v10 = Intrinsics.areEqual(Mc.f(var7_5).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw ReflectionInterop.a("A", (Object)v23, (long)-462876331485263278L, (long)a);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (a <= 0L) break block75;
                                                        v17 = var39_32;
lbl134:
                                                        // WatermarkWidget sources

                                                        if (v17 == null) break block75;
                                                        if (v10) break block72;
                                                    }
                                                    catch (NumberFormatException v24) {
                                                        throw ReflectionInterop.a("A", (Object)v24, (long)-462876331485263278L, (long)a);
                                                    }
                                                    this.K(var30_22, (char)var31_23, (short)var32_24, ItemUtil07.P(this, (short)var25_18, (short)var26_19, var27_20, (String)ElytraTarget.b("f", (int)16096, (long)(3490981299026283247L ^ a)), new Object[0], true));
                                                    return;
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw ReflectionInterop.a("A", (Object)v25, (long)-462876331485263278L, (long)a);
                                                }
                                            }
                                            v10 = Intrinsics.areEqual(Mc.f(var7_5).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                                        }
                                        try {
                                            v26 = v10 != false ? Hand.OFF_HAND : Hand.MAIN_HAND;
                                        }
                                        catch (NumberFormatException v27) {
                                            throw ReflectionInterop.a("A", (Object)v27, (long)-462876331485263278L, (long)a);
                                        }
                                        try {
                                            try {
                                                EntityUtil17.f(v26, 0.0f, 0.0f, (char)var36_28, (int)ElytraTarget.c("a", (int)12626, (long)(83157193070206602L ^ a)), var37_29, null);
                                                ItemUtil.I.q(var28_21);
                                                v12 = var40_31.y();
                                                v28 = var39_32;
                                                if (a > 0L) {
                                                    if (v28 == null) break block76;
                                                    if (v12 != 0) break block77;
                                                }
                                                ** GOTO lbl173
                                            }
                                            catch (NumberFormatException v29) {
                                                throw ReflectionInterop.a("A", (Object)v29, (long)-462876331485263278L, (long)a);
                                            }
                                            v12 = var41_30.y();
                                        }
                                        catch (NumberFormatException v30) {
                                            throw ReflectionInterop.a("A", (Object)v30, (long)-462876331485263278L, (long)a);
                                        }
                                    }
                                    try {
                                        try {
                                            if (a < 0L) break block78;
                                            v28 = var39_32;
lbl173:
                                            // WatermarkWidget sources

                                            if (v28 == null) break block78;
                                            if (v12 == 0) break block77;
                                        }
                                        catch (NumberFormatException v31) {
                                            throw ReflectionInterop.a("A", (Object)v31, (long)-462876331485263278L, (long)a);
                                        }
                                        v12 = var41_30.I();
                                    }
                                    catch (NumberFormatException v32) {
                                        throw ReflectionInterop.a("A", (Object)v32, (long)-462876331485263278L, (long)a);
                                    }
                                }
                                try {
                                    if (a <= 0L) break block69;
                                    EntityUtil17.K(v12, Mc.f(var7_5).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var13_8, var14_9);
                                    if (var39_32 != null) break block77;
lbl187:
                                    // WatermarkWidget sources

                                    v12 = Intrinsics.areEqual(Mc.f(var7_5).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                                }
                                catch (NumberFormatException v33) {
                                    throw ReflectionInterop.a("A", (Object)v33, (long)-462876331485263278L, (long)a);
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (a < 0L) break block79;
                                            v13 = var39_32;
lbl198:
                                            // WatermarkWidget sources

                                            if (v13 == null) break block79;
                                            if (v12 == 0) {
                                            }
                                            ** GOTO lbl268
                                        }
                                        catch (NumberFormatException v34) {
                                            throw ReflectionInterop.a("A", (Object)v34, (long)-462876331485263278L, (long)a);
                                        }
                                        v35 = var41_30.y();
                                        v36 = var39_32;
                                        if (a >= 0L) {
                                            if (v36 == null) break block80;
                                        }
                                        ** GOTO lbl227
                                    }
                                    catch (NumberFormatException v37) {
                                        throw ReflectionInterop.a("A", (Object)v37, (long)-462876331485263278L, (long)a);
                                    }
                                    if (v35 != 0) {
                                    }
                                    ** GOTO lbl261
                                }
                                catch (NumberFormatException v38) {
                                    throw ReflectionInterop.a("A", (Object)v38, (long)-462876331485263278L, (long)a);
                                }
                                GuiMove.t.A(true);
                                v35 = (int)alt;
                            }
                            catch (NumberFormatException v39) {
                                throw ReflectionInterop.a("A", (Object)v39, (long)-462876331485263278L, (long)a);
                            }
                        }
                        try {
                            block82: {
                                try {
                                    try {
                                        v36 = var39_32;
lbl227:
                                        // WatermarkWidget sources

                                        if (v36 == null) break block81;
                                        if (v35 == 0) break block82;
                                    }
                                    catch (NumberFormatException v40) {
                                        throw ReflectionInterop.a("A", (Object)v40, (long)-462876331485263278L, (long)a);
                                    }
                                    EntityUtil17.G(var41_30.I(), 0, var16_10, null, false, (int)ElytraTarget.c("a", (int)8745, (long)(5511947532870733290L ^ a)), var17_11, null);
                                    EntityUtil17.G((int)ElytraTarget.c("a", (int)24240, (long)(7752305879795118415L ^ a)), 0, var16_10, null, false, (int)ElytraTarget.c("a", (int)8745, (long)(5511947532870733290L ^ a)), var17_11, null);
                                    EntityUtil17.G(var41_30.I(), 0, var16_10, null, false, (int)ElytraTarget.c("a", (int)8745, (long)(5511947532870733290L ^ a)), var17_11, null);
                                    if (a <= 0L || var39_32 != null) break block83;
                                }
                                catch (NumberFormatException v41) {
                                    throw ReflectionInterop.a("A", (Object)v41, (long)-462876331485263278L, (long)a);
                                }
                            }
                            v35 = var41_30.I();
                        }
                        catch (NumberFormatException v42) {
                            throw ReflectionInterop.a("A", (Object)v42, (long)-462876331485263278L, (long)a);
                        }
                    }
                    EntityUtil17.G(v35, (int)ElytraTarget.c("a", (int)14556, (long)(3929616886937835327L ^ a)), var16_10, SlotActionType.SWAP, false, (int)ElytraTarget.c("a", (int)8291, (long)(7013460628732530561L ^ a)), var17_11, null);
                }
                try {
                    v43 = Intrinsics.areEqual(Mc.f(var7_5).getOffHandStack().getItem(), Items.FIREWORK_ROCKET) != false ? Hand.OFF_HAND : Hand.MAIN_HAND;
                }
                catch (NumberFormatException v44) {
                    throw ReflectionInterop.a("A", (Object)v44, (long)-462876331485263278L, (long)a);
                }
                try {
                    try {
                        block84: {
                            EntityUtil17.f(v43, 0.0f, 0.0f, (char)var36_28, (int)ElytraTarget.c("a", (int)12626, (long)(83157193070206602L ^ a)), var37_29, null);
                            EntityUtil17.K(var41_30.I(), (int)ElytraTarget.c("a", (int)19158, (long)(7578399100489540883L ^ a)), SlotActionType.SWAP, true, var13_8, var14_9);
                            GuiMove.t.A(false);
                            v45 = var39_32;
                            if (a > 0L) {
                                if (v45 != null) break block77;
                            }
                            break block84;
lbl261:
                            // WatermarkWidget sources

                            this.K(var30_22, (char)var31_23, (short)var32_24, ItemUtil07.P(this, (short)var25_18, (short)var26_19, var27_20, (String)ElytraTarget.b("f", (int)16492, (long)(5929015033110115448L ^ a)), new Object[0], true));
                            v45 = var39_32;
                        }
                        if (v45 != null) break block77;
                    }
                    catch (NumberFormatException v46) {
                        throw ReflectionInterop.a("A", (Object)v46, (long)-462876331485263278L, (long)a);
                    }
lbl268:
                    // WatermarkWidget sources

                    v12 = Intrinsics.areEqual(Mc.f(var7_5).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                }
                catch (NumberFormatException v47) {
                    throw ReflectionInterop.a("A", (Object)v47, (long)-462876331485263278L, (long)a);
                }
            }
            try {
                v48 = v12 != 0 ? Hand.OFF_HAND : Hand.MAIN_HAND;
            }
            catch (NumberFormatException v49) {
                throw ReflectionInterop.a("A", (Object)v49, (long)-462876331485263278L, (long)a);
            }
            EntityUtil17.f(v48, 0.0f, 0.0f, (char)var36_28, (int)ElytraTarget.c("a", (int)12626, (long)(83157193070206602L ^ a)), var37_29, null);
        }
    }

    public final void P(long a10, @NotNull Box box) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ElytraTarget.b("f", (int)23234, (long)(0x76AA9DDA05B102D2L ^ a10))));
        e = V;
        V = box;
    }

    private final Rotation Up(long l10) {
        Rotation qq2;
        block7: {
            long l11 = l10 = CrystalDamageCalc ^ l10;
            long l12 = l11 ^ 0x5A90ECAD60D9L;
            int n10 = (int)(l12 >>> 48);
            int n11 = (int)(l12 << 16 >>> 32);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0xB869129645L;
            int n13 = (int)(l13 >>> 48);
            int n14 = (int)(l13 << 16 >>> 32);
            int n15 = (int)(l13 << 48 >>> 48);
            long l14 = l11 ^ 0x3A8B3E28256CL;
            long l15 = l11 ^ 0x4592D069E39DL;
            long l16 = l11 ^ 0x305CF27AA7EL;
            long l17 = l11 ^ 0x3229E3DCF8A6L;
            Iterator iterator2 = su.catlean.EnumHolder123.H.iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)2780780205891450933L, (long)l10);
            block4: while (iterator2.hasNext()) {
                Direction direction = (Direction)iterator2.next();
                Vector3f vector3f = direction.getUnitVector().mul(14.0f);
                qq2 = InteractUtil.j.U((char)n13, n14, n15, direction);
                while (callSite != null) {
                    HitResult.Type type;
                    HitResult.Type type2;
                    Rotation qq3;
                    block6: {
                        BlockHitResult blockHitResult;
                        qq3 = qq2;
                        try {
                            if (direction == q && callSite != null) continue block4;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2781982769725920602L, (long)l10);
                        }
                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)n10, n11, (short)n12).raycast(new RaycastContext(this.W(l16, (Entity)Mc.f(l14)), this.W(l16, (Entity)Mc.f(l14)).add((double)vector3f.x, (double)vector3f.y, (double)vector3f.z), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(l14))), (String)((Object)ElytraTarget.b("f", (int)2899, (long)(0x6EE19DD06FFDA032L ^ l10))));
                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)n10, n11, (short)n12).raycast(new RaycastContext(this.W(l16, (Entity)Mc.f(l14)).add(0.0, Mc.f(l14).getBoundingBox().getLengthY(), 0.0), this.W(l16, (Entity)Mc.f(l14)).add((double)vector3f.x, (double)vector3f.y + Mc.f(l14).getBoundingBox().getLengthY(), (double)vector3f.z), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(l14))), (String)((Object)ElytraTarget.b("f", (int)30623, (long)(0x3689678E6B5A5CB5L ^ l10))));
                        try {
                            BlockHitResult blockHitResult2;
                            type2 = blockHitResult2.getType();
                            type = HitResult.Type.MISS;
                            if (callSite == null) break block6;
                            if (type2 != type) continue block4;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2781982769725920602L, (long)l10);
                        }
                        type2 = blockHitResult.getType();
                        type = HitResult.Type.MISS;
                    }
                    if (type2 != type) continue block4;
                    q = direction;
                    m = qq3;
                    qq2 = qq3;
                    if (l10 < 0L) continue;
                    return qq2;
                }
                break block7;
            }
            qq2 = new Rotation(MovementEngine.v.V(l17), -88.0f, l15, false, null, (int)ElytraTarget.c("a", (int)32459, (long)(0xD82B8F6844C4E19L ^ l10)), null);
        }
        return qq2;
    }

    private final void UX(long l10) {
        long l11 = l10 = CrystalDamageCalc ^ l10;
        long l12 = l11 ^ 0xD698AD959F3L;
        long l13 = l11 ^ 0x17C256DBE063L;
        long l14 = l11 ^ 0x22CBF354D33CL;
        long l15 = l11 ^ 0x57E9D40CA585L;
        int n10 = (int)(l15 >>> 32);
        int n11 = (int)(l15 << 32 >>> 48);
        int n12 = (int)(l15 << 48 >>> 48);
        long l16 = l11 ^ 0x43C68EF783C1L;
        long l17 = l11 ^ 0x37ADF1EF452FL;
        long l18 = l11 ^ 0x3B0C44E93DE4L;
        long l19 = l11 ^ 0x590EA4CDC3A7L;
        long l20 = l11 ^ 0x7BD7EE0A1495L;
        long l21 = l11 ^ 0x167ECBCF3414L;
        long l22 = l11 ^ 0x65B0B9A44DE2L;
        long l23 = l11 ^ 0x4F77F519F7B0L;
        long l24 = l11 ^ 0x7DBED9614A3FL;
        long l25 = l11 ^ 0x6CE811C7BF86L;
        long l26 = l11 ^ 0x5A89E794ECCDL;
        long l27 = l11 ^ 0x4A82E1D2B86AL;
        long l28 = l11 ^ 0x5966B887106CL;
        int n13 = (int)(l28 >>> 48);
        int n14 = (int)(l28 << 16 >>> 32);
        int n15 = (int)(l28 << 48 >>> 48);
        long l29 = l11 ^ 0x356DCB788F6AL;
        long l30 = l11 ^ 0x65083B61472EL;
        int n16 = (int)(l30 >>> 48);
        int n17 = (int)(l30 << 16 >>> 48);
        int n18 = (int)(l30 << 32 >>> 32);
        Pair[] pairArray = new Pair[ElytraTarget.c("a", (int)11738, (long)(0x26435A3083282BC4L ^ l10))];
        pairArray[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(this.S(l19)));
        pairArray[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(this.h(l14)));
        pairArray[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(this.U5(n10, (char)n11, (short)n12)));
        pairArray[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(this.j(l18)));
        pairArray[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(this.I(l12)));
        pairArray[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(this.Y(l21)));
        pairArray[ElytraTarget.c("a", (int)12626, (long)(0x1271005DD1C375EL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(this.i(l27)));
        pairArray[ElytraTarget.c("a", (int)24554, (long)(0x64829BD91AF59E3L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(this.T(l23)));
        pairArray[ElytraTarget.c("a", (int)8291, (long)(0x6154AE4B79A1A655L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(this.Uc(l26)));
        pairArray[ElytraTarget.c("a", (int)25524, (long)(0x6D9123CD38A4E5BCL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(this.UD(l13)));
        pairArray[ElytraTarget.c("a", (int)26903, (long)(0x511FB9930BA36F3DL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(this.U7(l16)));
        pairArray[ElytraTarget.c("a", (int)6378, (long)(0x78553CE43A301EECL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(this.d(l29)));
        pairArray[ElytraTarget.c("a", (int)32459, (long)(0xD82D90EB60078C5L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(this.UV(l17)));
        pairArray[ElytraTarget.c("a", (int)8898, (long)(0x544325A3105D24D0L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(this.y(l22)));
        pairArray[ElytraTarget.c("a", (int)8745, (long)(0x4C7E2010C932243EL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(this.UL((char)n16, (short)n17, n18)));
        pairArray[ElytraTarget.c("a", (int)20160, (long)(0xD98DEFFD8C9C8FAL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(this.c(l20)));
        pairArray[ElytraTarget.c("a", (int)23389, (long)(0x627F0C1A1A64DD70L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(this.t(l25)));
        pairArray[ElytraTarget.c("a", (int)15396, (long)(0x48146481F6D5BA1DL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(this.k(l24)));
        pairArray[ElytraTarget.c("a", (int)5617, (long)(0x550188BB8E1693F4L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(this.H((char)n13, n14, (short)n15)));
        AC = MapsKt.hashMapOf(pairArray);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final float Uv(int var1Fixall, char var2_2, char var3_3) {
        block31: {
            block30: {
                block29: {
                    block27: {
                        block26: {
                            block25: {
                                EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ ElytraTarget.ab;
                                var6_5 = EnumHolder135 ^ 9627213138821L;
                                Proxy = EnumHolder135 ^ 28776532207667L;
                                var8_6 = (int)(Proxy >>> 32);
                                var9_7 = (int)(Proxy << 32 >>> 32);
                                var10_8 = EnumHolder135 ^ 98809966425675L;
                                var12_9 = EnumHolder135 ^ 131422067465463L;
                                var14_10 = ReflectionInterop.a("A", (long)8836636435467314176L, (long)var4_4);
                                try {
                                    try {
                                        if (var14_10 == null) break block25;
                                        ShaderManager = Aura.B.hL();
                                        if (ShaderManager != null) break block26;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw ReflectionInterop.a("A", (Object)Internal36, (long)8840227757629639023L, (long)var4_4);
                                    }
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)8840227757629639023L, (long)var4_4);
                                }
                            }
                            return 0.0f;
                        }
                        var15_11 = ShaderManager;
                        try {
                            block28: {
                                try {
                                    try {
                                        EnumHolder136 = ElytraTarget.t;
                                        if (var3_3 < '\u0000' || var14_10 == null) break block27;
                                        if (EnumHolder136 != null) break block28;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)8840227757629639023L, (long)var4_4);
                                    }
                                    ElytraTarget.t = this.W(var10_8, var15_11);
                                    if (var14_10 != null) break block29;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)8840227757629639023L, (long)var4_4);
                                }
                            }
                            RenderUtil08 = ElytraTarget.t;
                            EnumHolder136 = RenderUtil08;
                            Intrinsics.checkNotNull(RenderUtil08);
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)8840227757629639023L, (long)var4_4);
                        }
                    }
                    try {
                        try {
                            cfr_temp_0 = EnumHolder136.distanceTo(this.W(var10_8, var15_11)) - 0.10000000149011612;
                            v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                            v11 = var14_10;
                            if (var1Fixall >= 0) {
                                if (v11 == null) break block30;
                                if (v10 >= 0) break block29;
                            }
                            ** GOTO lbl70
                        }
                        catch (NumberFormatException v12) {
                            throw ReflectionInterop.a("A", (Object)v12, (long)8840227757629639023L, (long)var4_4);
                        }
                        ElytraTarget.t = this.W(var10_8, var15_11);
                        return 0.0f;
                    }
                    catch (NumberFormatException v13) {
                        throw ReflectionInterop.a("A", (Object)v13, (long)8840227757629639023L, (long)var4_4);
                    }
                }
                v10 = (double)ElytraTarget.B.s(var12_9, (int)ElytraTarget.c("a", (int)20160, (long)(979785668539490835L ^ var4_4)));
            }
            try {
                try {
                    try {
                        v11 = var14_10;
lbl70:
                        // WatermarkWidget sources

                        if (v11 == null) break block31;
                        if (v10 == false) {
                        }
                        ** GOTO lbl-1000
                    }
                    catch (NumberFormatException v14) {
                        throw ReflectionInterop.a("A", (Object)v14, (long)8840227757629639023L, (long)var4_4);
                    }
                    v15 = this;
                    if (var14_10 != null) {
                    }
                    ** GOTO lbl89
                }
                catch (NumberFormatException v16) {
                    throw ReflectionInterop.a("A", (Object)v16, (long)8840227757629639023L, (long)var4_4);
                }
                v10 = (double)v15.Ut(var8_6, var9_7);
            }
            catch (NumberFormatException v17) {
                throw ReflectionInterop.a("A", (Object)v17, (long)8840227757629639023L, (long)var4_4);
            }
        }
        if (v10 != false) lbl-1000:
        // WatermarkWidget sources

        {
            v15 = this;
lbl89:
            // WatermarkWidget sources

            v18 = v15.UE(var6_5);
        } else {
            v18 = 0.0f;
        }
        return v18;
    }

    @NotNull
    public final Vec3d t(@NotNull Entity player, long a10) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(player, (String)((Object)ElytraTarget.b("f", (int)10275, (long)(0x6CF774109B6FDF07L ^ a10))));
        return new Vec3d(player.getX() - player.lastX, player.getY() - player.lastY, player.getZ() - player.lastZ);
    }

    private static final boolean A() {
        long l10 = CrystalDamageCalc ^ 0x4BD3B7EE3E57L;
        long l11 = l10 ^ 0x2AE50CDC2673L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return S.e(l12, (byte)n10);
    }

    private static final boolean M() {
        long l10 = CrystalDamageCalc ^ 0x5C3ADFEC2540L;
        long l11 = l10 ^ 0x776D0994BEB3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return S.Ud((short)n10, (short)n11, n12);
    }

    private static final boolean Un() {
        long l10 = CrystalDamageCalc ^ 0x6B725339BB4FL;
        long l11 = l10 ^ 0x4025854120BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return S.Ud((short)n10, (short)n11, n12);
    }

    private static final boolean b() {
        long l10 = CrystalDamageCalc ^ 0x2CF7BA4C3007L;
        long l11 = l10 ^ 0x31A3C8E4660FL;
        return S.UY(l11);
    }

    private static final boolean s() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x410F1A08A7C8L;
                    long l12 = l11 ^ 0x5C5B68A0F1C0L;
                    long l13 = l11 ^ 0xD67A8DEC6FBL;
                    callSite = ReflectionInterop.a("A", (long)-4999784643238796225L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5002949358387082928L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5002949358387082928L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5002949358387082928L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean U0() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x397C2CA82D8AL;
                    long l12 = l11 ^ 0x24285E007B82L;
                    long l13 = l11 ^ 0x75149E7E4CB9L;
                    callSite = ReflectionInterop.a("A", (long)3521614970710978173L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3518310093130122002L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3518310093130122002L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3518310093130122002L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean w() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x8C363B6061CL;
                    long l12 = l11 ^ 0x1597111E5014L;
                    long l13 = l11 ^ 0x44ABD160672FL;
                    callSite = ReflectionInterop.a("A", (long)1966238601263105515L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1965185568257042564L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1965185568257042564L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1965185568257042564L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean U2() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0xF2F85C5F1AAL;
                    long l12 = l11 ^ 0x127BF76DA7A2L;
                    long l13 = l11 ^ 0x434737139099L;
                    callSite = ReflectionInterop.a("A", (long)-1369238889721417123L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1372548745427902670L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1372548745427902670L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1372548745427902670L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean f() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x355B625AF04CL;
                    long l12 = l11 ^ 0x280F10F2A644L;
                    long l13 = l11 ^ 0x7933D08C917FL;
                    callSite = ReflectionInterop.a("A", (long)-1361980381626223685L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1363042279437918508L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1363042279437918508L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1363042279437918508L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean UM() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x6B0048BB8313L;
                    long l12 = l11 ^ 0x76543A13D51BL;
                    long l13 = l11 ^ 0x2768FA6DE220L;
                    callSite = ReflectionInterop.a("A", (long)-7041914217468837660L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7040570838778450549L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7040570838778450549L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7040570838778450549L, (long)l10);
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
                    long l11 = l10 = CrystalDamageCalc ^ 0x38A94DCA358AL;
                    long l12 = l11 ^ 0x25FD3F626382L;
                    long l13 = l11 ^ 0x74C1FF1C54B9L;
                    callSite = ReflectionInterop.a("A", (long)2945156232220964477L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2941850798450236178L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2941850798450236178L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2941850798450236178L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean U() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x5E31E68DAF0DL;
                    long l12 = l11 ^ 0x43659425F905L;
                    long l13 = l11 ^ 0x1259545BCE3EL;
                    callSite = ReflectionInterop.a("A", (long)-5595672622528893702L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5596589852963061355L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5596589852963061355L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5596589852963061355L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean U_() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x5E7473C39711L;
                    long l12 = l11 ^ 0x4320016BC119L;
                    long l13 = l11 ^ 0x121CC115F622L;
                    callSite = ReflectionInterop.a("A", (long)-8483606182403549978L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8482271049837512311L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8482271049837512311L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8482271049837512311L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Uh() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x3427FA16B763L;
                    long l12 = l11 ^ 0x297388BEE16BL;
                    long l13 = l11 ^ 0x784F48C0D650L;
                    callSite = ReflectionInterop.a("A", (long)-6181674877086174060L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6180485459616998917L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6180485459616998917L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6180485459616998917L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean u() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x1680C9E4DDFBL;
                    long l12 = l11 ^ 0xBD4BB4C8BF3L;
                    long l13 = l11 ^ 0x5AE87B32BCC8L;
                    callSite = ReflectionInterop.a("A", (long)-4562597408292200948L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4565907167093345437L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4565907167093345437L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4565907167093345437L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Q() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x57747A96795FL;
                    long l12 = l11 ^ 0x4A20083E2F57L;
                    long l13 = l11 ^ 0x1B1CC840186CL;
                    callSite = ReflectionInterop.a("A", (long)7208613873464818344L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7207697206475691975L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7207697206475691975L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7207697206475691975L, (long)l10);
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
                    long l11 = l10 = CrystalDamageCalc ^ 0x77775B14F869L;
                    long l12 = l11 ^ 0x6A2329BCAE61L;
                    long l13 = l11 ^ 0x3B1FE9C2995AL;
                    callSite = ReflectionInterop.a("A", (long)-1928661991458587746L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1931830484031138063L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1931830484031138063L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1931830484031138063L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean W() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x6A3C1861074CL;
                    long l12 = l11 ^ 0x77686AC95144L;
                    long l13 = l11 ^ 0x2654AAB7667FL;
                    callSite = ReflectionInterop.a("A", (long)1880562255484273851L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1879653764042353108L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1879653764042353108L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1879653764042353108L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Uu() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x307F33D99419L;
                    long l12 = l11 ^ 0x2D2B4171C211L;
                    long l13 = l11 ^ 0x7C17810FF52AL;
                    callSite = ReflectionInterop.a("A", (long)-8553387739052156946L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8556692642195244415L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8556692642195244415L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-8556692642195244415L, (long)l10);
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
                    long l11 = l10 = CrystalDamageCalc ^ 0x6C9D3267F15FL;
                    long l12 = l11 ^ 0x71C940CFA757L;
                    long l13 = l11 ^ 0x20F580B1906CL;
                    callSite = ReflectionInterop.a("A", (long)-1438302181598743896L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1439223876105101369L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1439223876105101369L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1439223876105101369L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean r() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x27DFA806B3F3L;
                    long l12 = l11 ^ 0x3A8BDAAEE5FBL;
                    long l13 = l11 ^ 0x6BB71AD0D2C0L;
                    callSite = ReflectionInterop.a("A", (long)-5861904905504919548L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5860710611568042645L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5860710611568042645L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5860710611568042645L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean UH() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x4B518B9C44EBL;
                    long l12 = l11 ^ 0x5605F93412E3L;
                    long l13 = l11 ^ 0x739394A25D8L;
                    callSite = ReflectionInterop.a("A", (long)6466667713167656732L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6463508026887580275L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6463508026887580275L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6463508026887580275L, (long)l10);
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
                    long l11 = l10 = CrystalDamageCalc ^ 0x6C12420CC9D9L;
                    long l12 = l11 ^ 0x714630A49FD1L;
                    long l13 = l11 ^ 0x207AF0DAA8EAL;
                    callSite = ReflectionInterop.a("A", (long)-3131093254443365842L, (long)l10);
                    try {
                        try {
                            bl2 = S.UY(l12);
                            if (callSite == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3134266687032547519L, (long)l10);
                        }
                        bl2 = S.UA(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3134266687032547519L, (long)l10);
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3134266687032547519L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    public static final void M(boolean bl2) {
        R = bl2;
    }

    public static final void h(boolean bl2) {
        i = bl2;
    }

    public static final boolean K(long a10, ElytraTarget $this) {
        long l10 = (a10 = CrystalDamageCalc ^ a10) ^ 0x6FD84D8A1DB0L;
        return $this.UN(l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ElytraTarget.ab = KeyCombiner.a(6704799454719586454L, 7890492564932827460L, MethodHandles.lookup().lookupClass()).a(97084943326137L);
                        EnumHolder135 = var20 = ElytraTarget.ab ^ 86155696919950L;
                        var22Fixall = EnumHolder135 ^ 85871334516556L;
                        var24_2 = EnumHolder135 ^ 67493097395613L;
                        Proxy = EnumHolder135 ^ 127660099582030L;
                        var26_3 = (int)(Proxy >>> 48);
                        var27_4 = (int)(Proxy << 16 >>> 32);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 115868005591434L;
                        var31_7 = EnumHolder135 ^ 88632002416080L;
                        ElytraTarget.hb = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)false, (long)-4023703143251286508L, (long)var20);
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
                        var18_10 = new String[107];
                        var16_11 = 0;
                        var15_12 = "WatermarkWidget\u0089\u00d2n\\\u001b\u0082,\u0011\u00a7\u00ed\u00d7C\u00d8\u00a4\u00f3\u00efQ\u00e5\u0019UD\u001aZ 5\u00d7\u009a\u00ef\u00df\u00fce\u00fa\u00b4\u00f3+I\u00ce2%\u008c\u0007\u008f\u009bX{{u\u00e1\u00e2c%\u00fc~\u00ee\u0091~(\u00a6\u001e'%i\u00e9\u009f\u00c9\u00b0\u00e8\u00bd\u00b2\u00da\u00a7\u00ec\f\u0098\u00a11us` \u0012\u008e\u001b~Y\u00bc\u00adt\u00e4i\u0097(\u00cc\u009ft\u00c3\u00bd \\\u0094M\u0092y6\u00ff\u00ca\u00c0I\u00c31\u00aa\\\u00cb\u00c9\u00e1{y\u00da?\u000b\u00faB\u0084\u00a7,0d\u001b\u00b3\u001a \u0095\u00b1\u0019Mm(\u00e8u\u001a\u0003\u008ew\u00f8\u00ebBk\u00d0\Spammer\u00ba\u00e6}\u009f\u00131\u00a1B\u00fb\u0080\u00d9HY ^\u00f5\u009a0\u0016\u00ef\u00db{\nX\u00b3E\u00dc\u00c6h\u00c3\u001a\u0081\u00fd{).\u0090\u00854\u0086\u0006\u00a3\u0004\u00e4Y\u001f rP8\u00bf,E\u00be\u00f5\u0016\u0092H*\u000e\u0092.H\u00a1\u00faq\u00f6\u0016r\u0012\u001f\u00aax\u00afc\u0012t\u00fd,(\u00ba\u008ar\u0090\u000e\u00bd_\u001e\u00bcz\u0080z\u00e8\u00ed\u00a36s._'\f}\u00a4\u00e3\u0099\u00d44\u0007#\u0006\u008c\u00fc\u00f6\u00cf\u0001S\u0000lF\u009c\u0018tD\u001e\u00d8rn\u00a1\u00a6\u0002\u00df\u00d3\u00e9%\u00e1\u00d5\u00f2m\u0013\u007f\u0090\u00e4\u00ae\u0093\" I\u00dd\u00fb\u0095\u00be\u00c8;\u00aex\u00d6$V4~\u000e\u00bf\u008c\u0011\u00168\u00f61\u00c1Y\u00dcG\u000bL\u00f5\u00e1\u00f8J\u0018\u00a7G\obfMemberA\u0001\u0082R)*\u00c3nA\u0093N\u000e\u00b2\u00e4\u0088\u00daA\u001fy \u0016\u0018\u00f0\\{\u0080\u00db\u00a8r\u0000\u00d98.\u008f>\u00fd\u00cc\u00b9\u00d0\u0086\u00f5\u00f2\u0080\u00050\u00b1(\u00053u\u00de\u0086\u0086\u00d3lt\u00a4\u00f0\u001c\u0017N\u0000\u00ee\u00dc\u00da\u00a5Nt9k\u00f2A\u001cIB\u000e-sV\u001f\u00a4j\u0091WU\u0080\u00ed l\u00b8\u001a\u00de\u00cdT\u0005\u00d7g\u001f\u00d3\u00af\u00a6[\\jr\u001ef\u00a4A\u00c9\u0019\u0012b\u00ea%K}\u00cf\u008a\u00cf if\u00bb\u0006\u00d4\u00b2\u00fb\u00fal\u00df\u00c0f^\u00d6\u0086\u00e0\u00af\u0091\u000b\u00b4\u00fe\u0087\u00fe\u0091,\u00e2\u00fa\u00a7@\u00beM\u00f3 \f\u00b4\u00d4^\u009e(\u00da\u00d0\u00a4\u00a9\u0087\u009b\u00a1\u00cb9#\u001at\u008c\tG\u0087\u00ae]/\u0089\u00a7$\u0012\u00a4\u00bb\u00c6 a\u009e\u00d2>&\u00e69K\u00d1\u00e4\u0097\u00f6\u00c9\u00a7H\u0013\u0019\u008az\u0012O\u00bd#@\u00b3\u00b3\u009b\u00fc\u00ae\u001c ;\u0018X)\u00cfd\u001f*ukp\u0085\u00ea\u0088^H\u0097\u0014\u00db\fkF\u008c7\u00b3\u00ca \u0015\u0096\"\u00a3\u00e3\u00ec\u00d6\u0012>\u00f7\u00c5n\u008d{)\u008c\u00a3r\t\u00a4\u009c\u00f2q\u0092\u00d5\u0094\u001f\u00fe\u0092\u00d1F\u001d\u0018\u00ea\u00fe\u0081Wm\u009dP\u00bd\u00ba\u00af\u00a0\u00c5\AutoEz\u0011\u0012\u0010\u00869\u00ceK\u00035\u000f\u0080\u00f6\u00d0\u0086\u008d\u000f\u00b6\u0012\u00c2\u00ed\u00b3KV\u00a1\u00e4cb\u00eb\u0016\u00b8\u00a6\u00f2kt\u00c6o\u00af\u009f\u0098\u00d0\u0084\u001e{\u00d1'\u00a9\t\u0083u\u0001\u00cd\u00e0>\u00d3\u0017\u0006?}\u00da\u00fd\u00ff\u00a4\u00f9\u001aK\u00dfx\u008c(\u00ee|\u0012\u00a1FS\u0096\u00de+\u00f5GW\u00039\u00f7\u001e\u00f7\u00d8\u00e0\u0088\u00be?\u00bc]\u0080\u00d0Nxd\f\u00aaB\u00dc\u0095Z\u00f5\n/\u00eb\u00db\u00eb(@O\u00c2o\u00a3\u0096\u00ba\u009fb\u0016'#\u00dcKsD\u00f9nCG\u00e9\u00cb\u00bb\u0007\u008fV\u00c0\u00a8 |\u00fb\u0006\u00b5\u00fb\u00d8\u00e9ae\u000b\u00da\\\u00bc\u0086\u0081\u00f5\u00c8\r\b\u00fbp\u00bb\u0001(\u00132;j\nce\u0019\u0018\u001a\u0083\u00f4%\u00c2\\\u00c7\u008c\u008d\u0006h\u001a\u0098Y\u00d1;\u001e\u0019\u00d4\u00f8\u0081 \u0081\u0081\u0018\u00d0\u00df$`\\\u00e8\"\u00e3\u00b4V\u00d8uO\u00ef\u00c2\u00c0E\u00c3\u00fe\u00bc0\u0088\u001cQ\u0018\u00d9\u00be\r\u00a3U?J\u00a7N\u00d2\u00bb\u00c8^\nD\u00faM\u00a9\u00f0\u00df\u007f\u0004\u00a6f O\u00c9\u0092\u00ff\u0007H\u00d7s\u00ef\u0084\u00f6\u0098\u00fd\u00e5.e\u0089\u0016\u00a4C\u00d5\u00e4s\u009e\u000b\u00a0\u00d1S\u00bbq\u00bf\u0091(\u00aemy{*{\u00cd\u00ce\u009d,\u00bf\u0093A\u00c37\u00eaZ)~\u00a4t\u00ff\u00f7\u00c5\u00d0f\u0086<\u00aa\u0011\u00e7\u00e5Qu\u001bKqyt\u00cf(\u0019\u00a1L\u00fd\u00d5\u00af\u00ben\u00ba\u00f9=?\u00fe\u00f1+/\u00f0\u00b7\u00ee\u0007\u0094g\u0084y\u0082\u00bb\\\u00a0\u0011\u00d0\u0086]\u00198\u00a6\u001d\u00fb\u0089\u00db\u00bb \u00f1\u00eb\b\u00ae\u00a7,Oc\u00da\u00fd\u00b7\u00a3Ce \u00e8\u00f1@\u00a7\u00eb\u00fa\u00dc\u008a\u00b5\u00feS\u00c9\u0081C\u00bc`3 \u0001\u0005\u001bB\u00d4\u00cd.s\u0014\bX:$b\u00ca\u00e9\u00f3fp\u00e0\u00e62\u00b1\u00e0\u00d34A\u00e7z\u00a7D+ 2h`\u0088i\u00e3#m\n\u00e1\u00fe(\u00e0\u00a6\u00a9w\u00f6\u0017\u00cc\u0000\u00d1\u00dbu\u00e8\u00f9ho\u00a5\u00e5\u00d3\u0080Z \u007f8\u008a\u008b\u00a1\u00c3~k\u000fA\u0010(\u00df\u009e?6\u0017C\u00c4u\u0006\u00b7\u00ffUM\u00ee\u001b\u0098\u00b1S_\u0004 \u000b\u00b21\u00a7\u00cb+%\u000f\u00a9\u00c4\u00c6\u00eb\u0016\u00b9\u00f1]\u00f5l:<Q\u00dc\u00a9\u00ed\u00d9\u00f7\u0094\u0086\u00d1\u0011\u00c4\u0019\u0018\u00e8\u00e2\u0089\u008bHf\u00fbv\u00f7\u0094\u00de\u00bc\u0091\u0000\u001e\u009b\u0093\u00c5\u00c6\b:\u000f\u00d4\u000e\u0018$\u0083\u001e?\u00a6\u00e0\u0097w\u00a7\u008a\u001c*\u00ca\u00c3`/\u00fbj\u0094\u007f\u00a1\u0084\u0094\u0018(\u00d6\u001e\u00db\u00b07\u00b8\b!^[wL\u001cF\u0086\u00fe\u00fe\u00e3Y\u0080\u001a~\\\u00ff\u0012\u00bd\u0018\u00ba\u00fd\u0006D\u00036u\u0012\u0088w\u00837n\u0018-\u00e1\u00adpR\u008a-\u0098\u00d2\u0091\u00cc\u00ec\u008a\u009f\u00e5\u000e\u00eb\u00b3\u008b\tI\u00b3\u00b8\u0007 T\u009f\u00d3\u00c5F\u00c0?\u00fd\u001a\u00ca}\u001c\u0091< |\u00a9\u00bd\u00f3\u00f6>\u00a0\u00f3\u00d6\u00ce\fZv\u00bf\u00d9\u00c0.\u0018\u00d4\b\u00fa\u0085Y\u00a4<<P\u00a20^\u009ce\u00b8\u00c1O\u00ab:Z\u0090\u00c3?\r 6h^\u00ad`\u00bf1\u00fe?C\u00f8;\u009b\u0091?Q\u0010\u00bda\u00bf\u00cb6\u0086\u00ec\u00ca\u00a4\u00ee%8\u00cb\u008c\u0015\u0018*p\u001a\"\u00bf1\u00a7\u00f5q\u0083F\u0002D\t\u00e5\u0086[\u0007\u00cbY\u00c4\u0099QS\u0018\u00ca\u009a\u008b-\u00a8\u00b4\u00cd\u00f1c\t\u0017=\u00bc\u00da\u0093\u00a7\u008d\u00d2\u00fa\u00f5\u0099t\u00f6# \u00a3\u00ee\u009f\u00ba\u00c6\u00df\u00f4Z\r\u00a5\u00d3\u0013y\u0006\u0097\u00f6TgGjV\u00bb\u00df_H>\u0082\t \u00ef\u00d6A \u00db\r/\u00d5`>\u00e1*\u000f\u00a9\u00de}\u00cf\u00ab\u00ac\u00da\u00c3>\u00960\u00eedl\u00cc\u0086\u00ddv\u00f9\u00ddo\u0087\u0098 (\u0013\u00a9\u00f39\u00f3Z\u00a97\u00a3\u00c1\u00d9\u00b1?#n'\u00b5\u00e1\u00fc\u00c1e\u00fb\u00f1\u0006R\u0005\u0099U\u0084i\u0004 \u008dL\u00cdL\u00f12-\u0089R\u00eaq?\u0013\u00b7\u00c3\u00c6\u00f34x\u00b9\u00e5\u00f3sfG\u00db\u00e7\u00a6\u00ba\u0012\u00bb4 5c\u00a4\u009a\u0005\u00c2&\u001cH\u008a\u00eaT\u00c7\u00e6\u00cf\u00b4\u0018\u0019u\u001d\u00a9&\u00e2\u00f3\u0004\u009c/\rKHU\u0094 ^\r\u00c7\u0012y\u00af\u001e`a\u008b\u00db\t\u0018\u0003\u00b0\u00b2\u00f7_=\u00f9\u00a2\u00c1=YA{\u0090\u0011\u000fH\u00b0\u00dc \u00fc\u0093\u00c0\u0014g\u00f2\u0095\u00f87\u009a*\u00e2a\u00dc[\u009fht\u000f\"\u000f'97\u0017\u0018K\u00fe\u0011\u0001\u00b4\u00cc\u0018\u00b4\u0087W\u00ba\u0099\u0093Q\u008ff\u00f9>\u0084\u00a0a\u00aa\u00b2\u00c4\u0092i\u0003\u00ff\u00d3MB\u0018\u00e1\u00be\r\u00b3\u0012\u00d8\u00d1fJ\u00a3\u00901\u00d3\u0017\u00e8\u00ad+\u0086A\u00ebAx\u00cc\u0019\u0010g|u}\u0091t\u0092\u00a4\u00cf\u009d,|\u00b1\u009fz3\u0010-\u00da\u0095'\u00bc\u00a3\u00e5\u000f 0\u00f9\u00b2\u00f1-\"0\u0010'\u00ff;\u00dc`\u00e2\u0085\u00e8\u0014\n\u00f4\u00fa\u00c1i4\u00e4\u0010[\u0097q\u00b0\u00f1\u00c3\u008ci<oO\u00a0\u009c\u00d2\u00af\u0087\u0018\u00a9\u0015|\u00ee\u000f\u00ceC\u009d\u00d8\u00efBBL\u00e1_W\u0094\u001aS\u000ec#\\\" \u00c6D\u00a4w\u00f4U\u008b\u00c3-\u001b\u0091\u0099c\u00ab\u00d8\u009e\u0099>\u00c5sh<\u008dX\u00fe\u001c\u0082\u00ad%\u00f9\u00ec\u00ac (\u0096\u00ff7m%{\u0099\u0013/t\u00dc\u001ex\u00a3\u00fb\u0091\"]Z\u0099\u00eb\u009b\u00ce\u00ffk\u00fe68 \u0015\u0083 6?\u0080\u0007l\u0016'\u0082~\u0017\u00e8r\u000b\u00ff\u0018W\u00e0l5\u00c5`1Bf\u0004\u00e2?p*\u00a7\u00a8X \u0094>\u00a4\u00f4\u000e\u00b6J~\u0007s\u00f8\u00c8T\u0081\f\u00f4R\u00e5\u00ee\u00cd\u00fdt9\u00fb@\u0003x`\ro\u0088\u00d8\u0018'p\u00d8<3\u00b9fv\u00fa\u0004\u00e5\u0086\u00904\u00e5\u00cb\u0017\u0085A\u00f8\u00e3\u00a8}z \u00a2\u00cfI\u00af5\u0080p\u00fcD\u0093\u00f5&<I\u00d8\u0015\u00d1\u00ff\u0094\u008f\u00e7\u0092\u0098\u00c9\u0092\u001a{\u00c0\u0088T\u00be{(l\u00e1\u001f\u00beN|\u00a7\u0095v\u0081+uF\u0004\u009f%w\u008bj\u00b2;\u00adJ\u0082@|Fi4\u009ann\u00b1\u001f \u00f1\u00e7\u00a2\u00e0\u0016 \u00a2\u00ce\u00cb\u00d0;[&x\u00846{j\u00cd\u00f98P\u00ef)\u00f0|\u00b6\u0005I\n9{\u00a0\u0089\u00a9\u0004\u0087?\u0018\u00d0 \u0098n+P\u00de\u001b\u00afD\u0011\u0005\u001e\nZyFk\u0096N4\u008ciO\u0010d u\u00c7~\r<\u00fe\u00a5\u0087\u00f7\u00a0h\u00ceZz \u0007]\u00e7\u00df\u00fb\u0015\u00e2\u009ek\u00a1\r\u00ec\u0098\u00c6\u00ff\u00b6qi*}\f.\u00a9\u007f`\u00d031\u009b\u008a\u001c\u00a5 \u009b\u008e\u0083\u00f2\u00afpC5k\u00a2\u00a0k@~\u00dc\u00f4\u00ed\u0005\u00bd\u00fdFG\u00a4(4\u00cf'\u00bb^\u00b2\u009b=\u0010\u0094\u00db\u008e\u00d7!\u008aY\u00d3\u000fY[\u00e0\u0087(\u00bb\u00ba \u0012\u0096jU\u00a6e\u0006\u00fcL\u00ea\u00c3\u00ff\u00b2\u00ef\u0080\u0014\u0086\u00a8\u00ff\u00fdI\u0081]\u00f3\u00ffD\u00f74\u008c\u0015\u00b0\u0083 S\u0089h>\u00edD<\u00db\u00a2i1\u00a4\u00d4\u00f0\u00c7\u00e6\u0002z\u0013\u00e0\u0003\u0091\u00ceI\u00d9h\u0089#\u001a\u00ebjD \u00f4\u00d0X\u00f8b\u0087\n\u00b0\u00a1\u0090\u00d4Y\u00e8W%\t\u0091\u009d>y\u00ef\u00f9\u0012}u)@6\u00f7\u00181e\u0018\u0004:vp\u00eb\u0016\u00de\u00e0\u0089\u00d7\u0083\u0016o\u00f1#\u00f7\u00cf\u00a1s\u0091\u009c\u00d0\u00da+ M\u00ce\u00a8\u00c2\u00ba\u00bcvD\u00c3mj\u0094c|\u00cd\u00fc&\u001a\u00aa\u00bb\u008d\u0000x\u00c8Cl\u00f3\tR\u0086bQ \u00a8\u00e2*\u00aev\u00a8\u00e7\u00d6-\u00d0\u009a\u00fd\b\u0084\u00a9;\u00b3\u009c5\u008d\u00cbC\u0017\u0095\u001f\u00c9\u00ad\u0010\u008dSq\u00f9\u0018\u0081?\u000f\u00c3_.\u00ba\u00e4\u00e8|\u00c6\u001a\u0093\u00c3\u0010\u0000\u00c4:\u00f8\u0015\u00f3U\u00fd\u00f5 [\u0088\u0084f\u001d-iwtn\u00caNZ\u0003\u008c\u00ef\"\u00b5\u00ce\u0016\u00ad\u0010\\\u00a5\f\u00fe\u00da4\fp\u00e0z(\u000f\u00cd\u00e3S\u00a4.;\u000ew=(*+\u00b0\u0011\u00f1%\u00bc8\u0003Bg7~\u0015\u008d\u00c0\u00c8W#\u00fb0\u00de}k\u00e5\u00f2\u00c3\u00d5\u009f \u0011J`S\u00d7k\u00ed\u00b7\tH\u0096`\u0083\u00f4'\u0086f\u00d8\u0084\u00b8z\u00af\u00ee\u00f6\u00a9\u00a3kn\u00a2\u00db\u0011\u00fa\u0018\u0000F\u00d8\u00aa\u00bbz;\u00c0\u00a4\u000fLl<\u00da6\u00e4\u00aeh\u00a0\u00f7\u00bdK\u00e5h x\u008c\u0085i\u00c95\u000e\u00b6~\u00f3\u0099\u00d2\u00cc\u0080\u00a5\u00e5\u00cd\u00c1\u0003{b\u00a3\u00a24\u0017d\u00c1\u0099\u0007)ze \u00b8UUg\u0084\u0085\rDG\u0084\u0001A\u00f0!\u0088\u00ab\u00c1\u0080\u0016\u001a\u00de\u00d9\u00faHNO\u0006n\u00dakI\u00f5(\u0015\u008a\u00ed\u0083\r,\u001ahM\u00ba\u00d1G\u0098\u0092G\u00cd\u00870\u00e58\u00b7\u009e\u000e|\u00faV\u00e2\u009fyBM\u00f8\u00a1\u007fC\u00e0U\u00f7\u00b3{(J\u00c0\u0010\u00a6Omp{\u00af\u00d7\u00a6`\u00f7w\u00c42\u00c6!47\u00a8\u009bA\u00b8\u008c\u008f\u00da\u00c9n\u00ac\u008dg\u00fc\u0090\u000f\u00df\u00fd\u00df\r\u00d9 \u00f3\u00a1A\u00eb\u0098\u00e6S\u009e\u00a8Y\u00ab1\u0003:\u0089$\u00b1\u008a\u008a\u00bbt &\u001eP\u00fe\u00bc\u00c7-\u00b3\u0086\u001b\u0080\u00a5\u00ed\u00dd\u00bff\u001b8\u00b5\u009a\u00f1\u00d9\u0004\u00c7J\u00da]\u00ec\u00fdV\u001fE\u00a2h\u0005\u0096\u00ef\"\u0082\u00a9\u00e9\u00a4\u00c1\u0085#\u00b6\u00bf\u00e2V\u00f4&\u00c7\u00a4w\u00abq?\u0006\u0098\u00c7x0\u00b2\u00ed\u00c15qp\u00f5\u0095\u001a\u008b\u00ef;l\u0005Z\u0011\\\u00f3j\u0014\u00c5\u00efH%\u00c2e\u00f9\u001c\u00d3\u00c3\u00eeP\u0098\u001eZA\u00a9\u00d4\u008d=\u00c3\u00f6>>\u00de+\u009a[\u00ab\u0083\u0015\u000e\u00f7s\u00aaX\b\u00f9><]]7\u00f4H\u00c0nx\u00e6\u00f1\u008bM\u00e4Q\u00ceUm \u00ae\u0019\u00ba\u00d8\u0012\u009a\u00c8fr.\u0092P\u0000\u00ee\u00fb\u0089z>\u0016\u00df~={\u00ac-\u0099\u00fa*w\u000e\u00fb\u0011 \u00f3\\&\u0089\u00d55\u00bbD\u008a\u0091Hx\u00fd5n\u0081\u00d4\u0012cc\u00f8\u0095|A\u00f0\u0097\u00d91v\u0001\u00b7\u009a\u0018\u001b\u0006\u0086`E\u00d4\"\u00b4\u0088\u00b7\u0083\u0083Zz\u00d1\u00d7\u00c0~\u00fe^'\u00b7\u0015\u009f\u0018\u00c3e?\u00c8W\u00b8\u0083\f\u0017aN\u0012\u00d5f\u00dd\u00edcZqfXtPK :e\u00ab4 514\\\u00ddnj\u00ef\u0096\u00c9gsG*4\u00c21Z\u00d8[\u00b0U\u00d6\u00d4\u00af\u0093m \u00fbmz\u00cf_\u00f8\u00ec\u00e7\u0007\u00fe\u0095\u00c8\u00ef\u0005k\u0085\u00d7\f\u0017\u00ba9<\u0010\u00f3\u00ee\u0000:c\u00d5\u00b8T\u00ea q\u00c6\u00d1\u0083\u0089\u00a5\u0019!\u0007U\u00ce\u00e9\u0092\u00ba\u0014Q\u009f\u0013\u00ab\u00d5hN\u0091KO\u0018o\u00e0\u00c0-W\u009f 4\u0019\u00e5\u00f7\u001c\u0004\u00a8g\u00af\u00e2\u0007\u00b9\u00eeF\u00c0\u009c\u0000\u00b0sB\u00f6\u00fb\u00fe\u00a30\u0000\u00f3\u009b2\u00a8\u00b7\u00d6\u0010\u00d7\u0018\u00b4\u0018\u00ed\u00c20\u00e1\u00e57\"\u00a3+)\u00ea\u0015 \u0099R\u00022\u00b15)\u00d5\u00a0\u00ed\u0087$\u00c1F\u00cd\u00ed>Y\u0007\u00faD\u0083\u008c%{\u00c6\u00b4 -2K~ \u00b1\u00b8HS\u0084k\u00a3\u0099|\u00c9k\u000f2,\u00e1\\J\u00c2\u00da\u00d2\u009e\u0002\u0085\u0000\u0093\u0097|\u000f\u00a4\u00e5\u0085\u0095 \u009d\u00cceh\u00f86j\u00f0_m\u001b\u00a9N\u00a3!\u00a4k\u00f7\u00b2\u001b\u00a7\u00b2\u001d\u009e\u0086i\u00fb\u0016\u0086\u00bdA\u00e4 \u00e9\u00d5\u009b\u00a7A\u00ed5\u0000\u001372J\u008bA\u008dD{\u00dc\u00a2_\u00f7oEG\u00f2\u009e\u00f5_\u00ea\u00918\u0095 \u0090V\u00b8\u00c2\u00c2\u00c5P\r\u00cf\u009bGz\u009f\u00a7\u00a1\u009d\u0004\u00f8\u0002h8Z\u009bqR\u000b\u009ednQ\u0094\u00a6\u0018m*\u001d\u00c3FQ-\u00f5\u008b\u0018D\u00fe\u001foq\u00a6\u00e9\u00dd\u00b7`\bd|\u0013(\u00ab\u00ca\u0088\u00ec\u00c9\u00b5\u0095eC\u00da\u007fI\u00d9el\u00d6\u00a0:\u00ae\f=\u0095\u00bc\u00df\u0017\u00f2\u00b2\f\u00f8\u008eZ`d\u00c2\u00e9\u00f6\u00e53\u0095A \u0089D\u00e6\u009b\u00c66\u0093M\u00c8\u00c7|\u00adY\u00c9yj\u00b9\u000e\"\u0001\u0013J\u00e2j\u0004\u0088`w\u0095\f\u0081\u00f4 \u009a\u00a3\u00ea\u00ed\u00ff.\u000b\u00a6\u008c&\u0012\u00cdz#\u0003\u001d\u00a3\u00c7(\u00a1\u00e2\u00dd\u00fcg(n\u0081\u00d3\u00f6\u00c2\u00bc\u0084(\u009cfbDh\u0088\u00b4\u008f\u00e8\b\u00a4S\n\u00fd\u00b4\u0093\u00cad\u0002k\u001a\u0005V\u00b81\u009f\u00dd*\u00cbL*Zh\u00fe\u00f1=\u000eJ.f";
                        var17_13 = "WatermarkWidget\u0089\u00d2n\\\u001b\u0082,\u0011\u00a7\u00ed\u00d7C\u00d8\u00a4\u00f3\u00efQ\u00e5\u0019UD\u001aZ 5\u00d7\u009a\u00ef\u00df\u00fce\u00fa\u00b4\u00f3+I\u00ce2%\u008c\u0007\u008f\u009bX{{u\u00e1\u00e2c%\u00fc~\u00ee\u0091~(\u00a6\u001e'%i\u00e9\u009f\u00c9\u00b0\u00e8\u00bd\u00b2\u00da\u00a7\u00ec\f\u0098\u00a11us` \u0012\u008e\u001b~Y\u00bc\u00adt\u00e4i\u0097(\u00cc\u009ft\u00c3\u00bd \\\u0094M\u0092y6\u00ff\u00ca\u00c0I\u00c31\u00aa\\\u00cb\u00c9\u00e1{y\u00da?\u000b\u00faB\u0084\u00a7,0d\u001b\u00b3\u001a \u0095\u00b1\u0019Mm(\u00e8u\u001a\u0003\u008ew\u00f8\u00ebBk\u00d0\Spammer\u00ba\u00e6}\u009f\u00131\u00a1B\u00fb\u0080\u00d9HY ^\u00f5\u009a0\u0016\u00ef\u00db{\nX\u00b3E\u00dc\u00c6h\u00c3\u001a\u0081\u00fd{).\u0090\u00854\u0086\u0006\u00a3\u0004\u00e4Y\u001f rP8\u00bf,E\u00be\u00f5\u0016\u0092H*\u000e\u0092.H\u00a1\u00faq\u00f6\u0016r\u0012\u001f\u00aax\u00afc\u0012t\u00fd,(\u00ba\u008ar\u0090\u000e\u00bd_\u001e\u00bcz\u0080z\u00e8\u00ed\u00a36s._'\f}\u00a4\u00e3\u0099\u00d44\u0007#\u0006\u008c\u00fc\u00f6\u00cf\u0001S\u0000lF\u009c\u0018tD\u001e\u00d8rn\u00a1\u00a6\u0002\u00df\u00d3\u00e9%\u00e1\u00d5\u00f2m\u0013\u007f\u0090\u00e4\u00ae\u0093\" I\u00dd\u00fb\u0095\u00be\u00c8;\u00aex\u00d6$V4~\u000e\u00bf\u008c\u0011\u00168\u00f61\u00c1Y\u00dcG\u000bL\u00f5\u00e1\u00f8J\u0018\u00a7G\obfMemberA\u0001\u0082R)*\u00c3nA\u0093N\u000e\u00b2\u00e4\u0088\u00daA\u001fy \u0016\u0018\u00f0\\{\u0080\u00db\u00a8r\u0000\u00d98.\u008f>\u00fd\u00cc\u00b9\u00d0\u0086\u00f5\u00f2\u0080\u00050\u00b1(\u00053u\u00de\u0086\u0086\u00d3lt\u00a4\u00f0\u001c\u0017N\u0000\u00ee\u00dc\u00da\u00a5Nt9k\u00f2A\u001cIB\u000e-sV\u001f\u00a4j\u0091WU\u0080\u00ed l\u00b8\u001a\u00de\u00cdT\u0005\u00d7g\u001f\u00d3\u00af\u00a6[\\jr\u001ef\u00a4A\u00c9\u0019\u0012b\u00ea%K}\u00cf\u008a\u00cf if\u00bb\u0006\u00d4\u00b2\u00fb\u00fal\u00df\u00c0f^\u00d6\u0086\u00e0\u00af\u0091\u000b\u00b4\u00fe\u0087\u00fe\u0091,\u00e2\u00fa\u00a7@\u00beM\u00f3 \f\u00b4\u00d4^\u009e(\u00da\u00d0\u00a4\u00a9\u0087\u009b\u00a1\u00cb9#\u001at\u008c\tG\u0087\u00ae]/\u0089\u00a7$\u0012\u00a4\u00bb\u00c6 a\u009e\u00d2>&\u00e69K\u00d1\u00e4\u0097\u00f6\u00c9\u00a7H\u0013\u0019\u008az\u0012O\u00bd#@\u00b3\u00b3\u009b\u00fc\u00ae\u001c ;\u0018X)\u00cfd\u001f*ukp\u0085\u00ea\u0088^H\u0097\u0014\u00db\fkF\u008c7\u00b3\u00ca \u0015\u0096\"\u00a3\u00e3\u00ec\u00d6\u0012>\u00f7\u00c5n\u008d{)\u008c\u00a3r\t\u00a4\u009c\u00f2q\u0092\u00d5\u0094\u001f\u00fe\u0092\u00d1F\u001d\u0018\u00ea\u00fe\u0081Wm\u009dP\u00bd\u00ba\u00af\u00a0\u00c5\AutoEz\u0011\u0012\u0010\u00869\u00ceK\u00035\u000f\u0080\u00f6\u00d0\u0086\u008d\u000f\u00b6\u0012\u00c2\u00ed\u00b3KV\u00a1\u00e4cb\u00eb\u0016\u00b8\u00a6\u00f2kt\u00c6o\u00af\u009f\u0098\u00d0\u0084\u001e{\u00d1'\u00a9\t\u0083u\u0001\u00cd\u00e0>\u00d3\u0017\u0006?}\u00da\u00fd\u00ff\u00a4\u00f9\u001aK\u00dfx\u008c(\u00ee|\u0012\u00a1FS\u0096\u00de+\u00f5GW\u00039\u00f7\u001e\u00f7\u00d8\u00e0\u0088\u00be?\u00bc]\u0080\u00d0Nxd\f\u00aaB\u00dc\u0095Z\u00f5\n/\u00eb\u00db\u00eb(@O\u00c2o\u00a3\u0096\u00ba\u009fb\u0016'#\u00dcKsD\u00f9nCG\u00e9\u00cb\u00bb\u0007\u008fV\u00c0\u00a8 |\u00fb\u0006\u00b5\u00fb\u00d8\u00e9ae\u000b\u00da\\\u00bc\u0086\u0081\u00f5\u00c8\r\b\u00fbp\u00bb\u0001(\u00132;j\nce\u0019\u0018\u001a\u0083\u00f4%\u00c2\\\u00c7\u008c\u008d\u0006h\u001a\u0098Y\u00d1;\u001e\u0019\u00d4\u00f8\u0081 \u0081\u0081\u0018\u00d0\u00df$`\\\u00e8\"\u00e3\u00b4V\u00d8uO\u00ef\u00c2\u00c0E\u00c3\u00fe\u00bc0\u0088\u001cQ\u0018\u00d9\u00be\r\u00a3U?J\u00a7N\u00d2\u00bb\u00c8^\nD\u00faM\u00a9\u00f0\u00df\u007f\u0004\u00a6f O\u00c9\u0092\u00ff\u0007H\u00d7s\u00ef\u0084\u00f6\u0098\u00fd\u00e5.e\u0089\u0016\u00a4C\u00d5\u00e4s\u009e\u000b\u00a0\u00d1S\u00bbq\u00bf\u0091(\u00aemy{*{\u00cd\u00ce\u009d,\u00bf\u0093A\u00c37\u00eaZ)~\u00a4t\u00ff\u00f7\u00c5\u00d0f\u0086<\u00aa\u0011\u00e7\u00e5Qu\u001bKqyt\u00cf(\u0019\u00a1L\u00fd\u00d5\u00af\u00ben\u00ba\u00f9=?\u00fe\u00f1+/\u00f0\u00b7\u00ee\u0007\u0094g\u0084y\u0082\u00bb\\\u00a0\u0011\u00d0\u0086]\u00198\u00a6\u001d\u00fb\u0089\u00db\u00bb \u00f1\u00eb\b\u00ae\u00a7,Oc\u00da\u00fd\u00b7\u00a3Ce \u00e8\u00f1@\u00a7\u00eb\u00fa\u00dc\u008a\u00b5\u00feS\u00c9\u0081C\u00bc`3 \u0001\u0005\u001bB\u00d4\u00cd.s\u0014\bX:$b\u00ca\u00e9\u00f3fp\u00e0\u00e62\u00b1\u00e0\u00d34A\u00e7z\u00a7D+ 2h`\u0088i\u00e3#m\n\u00e1\u00fe(\u00e0\u00a6\u00a9w\u00f6\u0017\u00cc\u0000\u00d1\u00dbu\u00e8\u00f9ho\u00a5\u00e5\u00d3\u0080Z \u007f8\u008a\u008b\u00a1\u00c3~k\u000fA\u0010(\u00df\u009e?6\u0017C\u00c4u\u0006\u00b7\u00ffUM\u00ee\u001b\u0098\u00b1S_\u0004 \u000b\u00b21\u00a7\u00cb+%\u000f\u00a9\u00c4\u00c6\u00eb\u0016\u00b9\u00f1]\u00f5l:<Q\u00dc\u00a9\u00ed\u00d9\u00f7\u0094\u0086\u00d1\u0011\u00c4\u0019\u0018\u00e8\u00e2\u0089\u008bHf\u00fbv\u00f7\u0094\u00de\u00bc\u0091\u0000\u001e\u009b\u0093\u00c5\u00c6\b:\u000f\u00d4\u000e\u0018$\u0083\u001e?\u00a6\u00e0\u0097w\u00a7\u008a\u001c*\u00ca\u00c3`/\u00fbj\u0094\u007f\u00a1\u0084\u0094\u0018(\u00d6\u001e\u00db\u00b07\u00b8\b!^[wL\u001cF\u0086\u00fe\u00fe\u00e3Y\u0080\u001a~\\\u00ff\u0012\u00bd\u0018\u00ba\u00fd\u0006D\u00036u\u0012\u0088w\u00837n\u0018-\u00e1\u00adpR\u008a-\u0098\u00d2\u0091\u00cc\u00ec\u008a\u009f\u00e5\u000e\u00eb\u00b3\u008b\tI\u00b3\u00b8\u0007 T\u009f\u00d3\u00c5F\u00c0?\u00fd\u001a\u00ca}\u001c\u0091< |\u00a9\u00bd\u00f3\u00f6>\u00a0\u00f3\u00d6\u00ce\fZv\u00bf\u00d9\u00c0.\u0018\u00d4\b\u00fa\u0085Y\u00a4<<P\u00a20^\u009ce\u00b8\u00c1O\u00ab:Z\u0090\u00c3?\r 6h^\u00ad`\u00bf1\u00fe?C\u00f8;\u009b\u0091?Q\u0010\u00bda\u00bf\u00cb6\u0086\u00ec\u00ca\u00a4\u00ee%8\u00cb\u008c\u0015\u0018*p\u001a\"\u00bf1\u00a7\u00f5q\u0083F\u0002D\t\u00e5\u0086[\u0007\u00cbY\u00c4\u0099QS\u0018\u00ca\u009a\u008b-\u00a8\u00b4\u00cd\u00f1c\t\u0017=\u00bc\u00da\u0093\u00a7\u008d\u00d2\u00fa\u00f5\u0099t\u00f6# \u00a3\u00ee\u009f\u00ba\u00c6\u00df\u00f4Z\r\u00a5\u00d3\u0013y\u0006\u0097\u00f6TgGjV\u00bb\u00df_H>\u0082\t \u00ef\u00d6A \u00db\r/\u00d5`>\u00e1*\u000f\u00a9\u00de}\u00cf\u00ab\u00ac\u00da\u00c3>\u00960\u00eedl\u00cc\u0086\u00ddv\u00f9\u00ddo\u0087\u0098 (\u0013\u00a9\u00f39\u00f3Z\u00a97\u00a3\u00c1\u00d9\u00b1?#n'\u00b5\u00e1\u00fc\u00c1e\u00fb\u00f1\u0006R\u0005\u0099U\u0084i\u0004 \u008dL\u00cdL\u00f12-\u0089R\u00eaq?\u0013\u00b7\u00c3\u00c6\u00f34x\u00b9\u00e5\u00f3sfG\u00db\u00e7\u00a6\u00ba\u0012\u00bb4 5c\u00a4\u009a\u0005\u00c2&\u001cH\u008a\u00eaT\u00c7\u00e6\u00cf\u00b4\u0018\u0019u\u001d\u00a9&\u00e2\u00f3\u0004\u009c/\rKHU\u0094 ^\r\u00c7\u0012y\u00af\u001e`a\u008b\u00db\t\u0018\u0003\u00b0\u00b2\u00f7_=\u00f9\u00a2\u00c1=YA{\u0090\u0011\u000fH\u00b0\u00dc \u00fc\u0093\u00c0\u0014g\u00f2\u0095\u00f87\u009a*\u00e2a\u00dc[\u009fht\u000f\"\u000f'97\u0017\u0018K\u00fe\u0011\u0001\u00b4\u00cc\u0018\u00b4\u0087W\u00ba\u0099\u0093Q\u008ff\u00f9>\u0084\u00a0a\u00aa\u00b2\u00c4\u0092i\u0003\u00ff\u00d3MB\u0018\u00e1\u00be\r\u00b3\u0012\u00d8\u00d1fJ\u00a3\u00901\u00d3\u0017\u00e8\u00ad+\u0086A\u00ebAx\u00cc\u0019\u0010g|u}\u0091t\u0092\u00a4\u00cf\u009d,|\u00b1\u009fz3\u0010-\u00da\u0095'\u00bc\u00a3\u00e5\u000f 0\u00f9\u00b2\u00f1-\"0\u0010'\u00ff;\u00dc`\u00e2\u0085\u00e8\u0014\n\u00f4\u00fa\u00c1i4\u00e4\u0010[\u0097q\u00b0\u00f1\u00c3\u008ci<oO\u00a0\u009c\u00d2\u00af\u0087\u0018\u00a9\u0015|\u00ee\u000f\u00ceC\u009d\u00d8\u00efBBL\u00e1_W\u0094\u001aS\u000ec#\\\" \u00c6D\u00a4w\u00f4U\u008b\u00c3-\u001b\u0091\u0099c\u00ab\u00d8\u009e\u0099>\u00c5sh<\u008dX\u00fe\u001c\u0082\u00ad%\u00f9\u00ec\u00ac (\u0096\u00ff7m%{\u0099\u0013/t\u00dc\u001ex\u00a3\u00fb\u0091\"]Z\u0099\u00eb\u009b\u00ce\u00ffk\u00fe68 \u0015\u0083 6?\u0080\u0007l\u0016'\u0082~\u0017\u00e8r\u000b\u00ff\u0018W\u00e0l5\u00c5`1Bf\u0004\u00e2?p*\u00a7\u00a8X \u0094>\u00a4\u00f4\u000e\u00b6J~\u0007s\u00f8\u00c8T\u0081\f\u00f4R\u00e5\u00ee\u00cd\u00fdt9\u00fb@\u0003x`\ro\u0088\u00d8\u0018'p\u00d8<3\u00b9fv\u00fa\u0004\u00e5\u0086\u00904\u00e5\u00cb\u0017\u0085A\u00f8\u00e3\u00a8}z \u00a2\u00cfI\u00af5\u0080p\u00fcD\u0093\u00f5&<I\u00d8\u0015\u00d1\u00ff\u0094\u008f\u00e7\u0092\u0098\u00c9\u0092\u001a{\u00c0\u0088T\u00be{(l\u00e1\u001f\u00beN|\u00a7\u0095v\u0081+uF\u0004\u009f%w\u008bj\u00b2;\u00adJ\u0082@|Fi4\u009ann\u00b1\u001f \u00f1\u00e7\u00a2\u00e0\u0016 \u00a2\u00ce\u00cb\u00d0;[&x\u00846{j\u00cd\u00f98P\u00ef)\u00f0|\u00b6\u0005I\n9{\u00a0\u0089\u00a9\u0004\u0087?\u0018\u00d0 \u0098n+P\u00de\u001b\u00afD\u0011\u0005\u001e\nZyFk\u0096N4\u008ciO\u0010d u\u00c7~\r<\u00fe\u00a5\u0087\u00f7\u00a0h\u00ceZz \u0007]\u00e7\u00df\u00fb\u0015\u00e2\u009ek\u00a1\r\u00ec\u0098\u00c6\u00ff\u00b6qi*}\f.\u00a9\u007f`\u00d031\u009b\u008a\u001c\u00a5 \u009b\u008e\u0083\u00f2\u00afpC5k\u00a2\u00a0k@~\u00dc\u00f4\u00ed\u0005\u00bd\u00fdFG\u00a4(4\u00cf'\u00bb^\u00b2\u009b=\u0010\u0094\u00db\u008e\u00d7!\u008aY\u00d3\u000fY[\u00e0\u0087(\u00bb\u00ba \u0012\u0096jU\u00a6e\u0006\u00fcL\u00ea\u00c3\u00ff\u00b2\u00ef\u0080\u0014\u0086\u00a8\u00ff\u00fdI\u0081]\u00f3\u00ffD\u00f74\u008c\u0015\u00b0\u0083 S\u0089h>\u00edD<\u00db\u00a2i1\u00a4\u00d4\u00f0\u00c7\u00e6\u0002z\u0013\u00e0\u0003\u0091\u00ceI\u00d9h\u0089#\u001a\u00ebjD \u00f4\u00d0X\u00f8b\u0087\n\u00b0\u00a1\u0090\u00d4Y\u00e8W%\t\u0091\u009d>y\u00ef\u00f9\u0012}u)@6\u00f7\u00181e\u0018\u0004:vp\u00eb\u0016\u00de\u00e0\u0089\u00d7\u0083\u0016o\u00f1#\u00f7\u00cf\u00a1s\u0091\u009c\u00d0\u00da+ M\u00ce\u00a8\u00c2\u00ba\u00bcvD\u00c3mj\u0094c|\u00cd\u00fc&\u001a\u00aa\u00bb\u008d\u0000x\u00c8Cl\u00f3\tR\u0086bQ \u00a8\u00e2*\u00aev\u00a8\u00e7\u00d6-\u00d0\u009a\u00fd\b\u0084\u00a9;\u00b3\u009c5\u008d\u00cbC\u0017\u0095\u001f\u00c9\u00ad\u0010\u008dSq\u00f9\u0018\u0081?\u000f\u00c3_.\u00ba\u00e4\u00e8|\u00c6\u001a\u0093\u00c3\u0010\u0000\u00c4:\u00f8\u0015\u00f3U\u00fd\u00f5 [\u0088\u0084f\u001d-iwtn\u00caNZ\u0003\u008c\u00ef\"\u00b5\u00ce\u0016\u00ad\u0010\\\u00a5\f\u00fe\u00da4\fp\u00e0z(\u000f\u00cd\u00e3S\u00a4.;\u000ew=(*+\u00b0\u0011\u00f1%\u00bc8\u0003Bg7~\u0015\u008d\u00c0\u00c8W#\u00fb0\u00de}k\u00e5\u00f2\u00c3\u00d5\u009f \u0011J`S\u00d7k\u00ed\u00b7\tH\u0096`\u0083\u00f4'\u0086f\u00d8\u0084\u00b8z\u00af\u00ee\u00f6\u00a9\u00a3kn\u00a2\u00db\u0011\u00fa\u0018\u0000F\u00d8\u00aa\u00bbz;\u00c0\u00a4\u000fLl<\u00da6\u00e4\u00aeh\u00a0\u00f7\u00bdK\u00e5h x\u008c\u0085i\u00c95\u000e\u00b6~\u00f3\u0099\u00d2\u00cc\u0080\u00a5\u00e5\u00cd\u00c1\u0003{b\u00a3\u00a24\u0017d\u00c1\u0099\u0007)ze \u00b8UUg\u0084\u0085\rDG\u0084\u0001A\u00f0!\u0088\u00ab\u00c1\u0080\u0016\u001a\u00de\u00d9\u00faHNO\u0006n\u00dakI\u00f5(\u0015\u008a\u00ed\u0083\r,\u001ahM\u00ba\u00d1G\u0098\u0092G\u00cd\u00870\u00e58\u00b7\u009e\u000e|\u00faV\u00e2\u009fyBM\u00f8\u00a1\u007fC\u00e0U\u00f7\u00b3{(J\u00c0\u0010\u00a6Omp{\u00af\u00d7\u00a6`\u00f7w\u00c42\u00c6!47\u00a8\u009bA\u00b8\u008c\u008f\u00da\u00c9n\u00ac\u008dg\u00fc\u0090\u000f\u00df\u00fd\u00df\r\u00d9 \u00f3\u00a1A\u00eb\u0098\u00e6S\u009e\u00a8Y\u00ab1\u0003:\u0089$\u00b1\u008a\u008a\u00bbt &\u001eP\u00fe\u00bc\u00c7-\u00b3\u0086\u001b\u0080\u00a5\u00ed\u00dd\u00bff\u001b8\u00b5\u009a\u00f1\u00d9\u0004\u00c7J\u00da]\u00ec\u00fdV\u001fE\u00a2h\u0005\u0096\u00ef\"\u0082\u00a9\u00e9\u00a4\u00c1\u0085#\u00b6\u00bf\u00e2V\u00f4&\u00c7\u00a4w\u00abq?\u0006\u0098\u00c7x0\u00b2\u00ed\u00c15qp\u00f5\u0095\u001a\u008b\u00ef;l\u0005Z\u0011\\\u00f3j\u0014\u00c5\u00efH%\u00c2e\u00f9\u001c\u00d3\u00c3\u00eeP\u0098\u001eZA\u00a9\u00d4\u008d=\u00c3\u00f6>>\u00de+\u009a[\u00ab\u0083\u0015\u000e\u00f7s\u00aaX\b\u00f9><]]7\u00f4H\u00c0nx\u00e6\u00f1\u008bM\u00e4Q\u00ceUm \u00ae\u0019\u00ba\u00d8\u0012\u009a\u00c8fr.\u0092P\u0000\u00ee\u00fb\u0089z>\u0016\u00df~={\u00ac-\u0099\u00fa*w\u000e\u00fb\u0011 \u00f3\\&\u0089\u00d55\u00bbD\u008a\u0091Hx\u00fd5n\u0081\u00d4\u0012cc\u00f8\u0095|A\u00f0\u0097\u00d91v\u0001\u00b7\u009a\u0018\u001b\u0006\u0086`E\u00d4\"\u00b4\u0088\u00b7\u0083\u0083Zz\u00d1\u00d7\u00c0~\u00fe^'\u00b7\u0015\u009f\u0018\u00c3e?\u00c8W\u00b8\u0083\f\u0017aN\u0012\u00d5f\u00dd\u00edcZqfXtPK :e\u00ab4 514\\\u00ddnj\u00ef\u0096\u00c9gsG*4\u00c21Z\u00d8[\u00b0U\u00d6\u00d4\u00af\u0093m \u00fbmz\u00cf_\u00f8\u00ec\u00e7\u0007\u00fe\u0095\u00c8\u00ef\u0005k\u0085\u00d7\f\u0017\u00ba9<\u0010\u00f3\u00ee\u0000:c\u00d5\u00b8T\u00ea q\u00c6\u00d1\u0083\u0089\u00a5\u0019!\u0007U\u00ce\u00e9\u0092\u00ba\u0014Q\u009f\u0013\u00ab\u00d5hN\u0091KO\u0018o\u00e0\u00c0-W\u009f 4\u0019\u00e5\u00f7\u001c\u0004\u00a8g\u00af\u00e2\u0007\u00b9\u00eeF\u00c0\u009c\u0000\u00b0sB\u00f6\u00fb\u00fe\u00a30\u0000\u00f3\u009b2\u00a8\u00b7\u00d6\u0010\u00d7\u0018\u00b4\u0018\u00ed\u00c20\u00e1\u00e57\"\u00a3+)\u00ea\u0015 \u0099R\u00022\u00b15)\u00d5\u00a0\u00ed\u0087$\u00c1F\u00cd\u00ed>Y\u0007\u00faD\u0083\u008c%{\u00c6\u00b4 -2K~ \u00b1\u00b8HS\u0084k\u00a3\u0099|\u00c9k\u000f2,\u00e1\\J\u00c2\u00da\u00d2\u009e\u0002\u0085\u0000\u0093\u0097|\u000f\u00a4\u00e5\u0085\u0095 \u009d\u00cceh\u00f86j\u00f0_m\u001b\u00a9N\u00a3!\u00a4k\u00f7\u00b2\u001b\u00a7\u00b2\u001d\u009e\u0086i\u00fb\u0016\u0086\u00bdA\u00e4 \u00e9\u00d5\u009b\u00a7A\u00ed5\u0000\u001372J\u008bA\u008dD{\u00dc\u00a2_\u00f7oEG\u00f2\u009e\u00f5_\u00ea\u00918\u0095 \u0090V\u00b8\u00c2\u00c2\u00c5P\r\u00cf\u009bGz\u009f\u00a7\u00a1\u009d\u0004\u00f8\u0002h8Z\u009bqR\u000b\u009ednQ\u0094\u00a6\u0018m*\u001d\u00c3FQ-\u00f5\u008b\u0018D\u00fe\u001foq\u00a6\u00e9\u00dd\u00b7`\bd|\u0013(\u00ab\u00ca\u0088\u00ec\u00c9\u00b5\u0095eC\u00da\u007fI\u00d9el\u00d6\u00a0:\u00ae\f=\u0095\u00bc\u00df\u0017\u00f2\u00b2\f\u00f8\u008eZ`d\u00c2\u00e9\u00f6\u00e53\u0095A \u0089D\u00e6\u009b\u00c66\u0093M\u00c8\u00c7|\u00adY\u00c9yj\u00b9\u000e\"\u0001\u0013J\u00e2j\u0004\u0088`w\u0095\f\u0081\u00f4 \u009a\u00a3\u00ea\u00ed\u00ff.\u000b\u00a6\u008c&\u0012\u00cdz#\u0003\u001d\u00a3\u00c7(\u00a1\u00e2\u00dd\u00fcg(n\u0081\u00d3\u00f6\u00c2\u00bc\u0084(\u009cfbDh\u0088\u00b4\u008f\u00e8\b\u00a4S\n\u00fd\u00b4\u0093\u00cad\u0002k\u001a\u0005V\u00b81\u009f\u00dd*\u00cbL*Zh\u00fe\u00f1=\u000eJ.f".length();
                        var14_14 = 24;
                        var13_15 = -1;
lbl31:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl36:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = ElytraTarget.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "\u0087\"\u00d8\u00b5q\u0094\r_2S\u00110\u0093\u0085\u0085$(\u00a3o\u00c4\u0099k\u0012\u00eb\u00b9L\u00f8\u00e94\u00ec\u0085m_\u00df\u0012\u00be\u00a8&\u001e\u00f9[=\u00a9P\u00dc\u0080O\u0017\u00ab\u0011\u00f3\u00cf\u00c0p\u00c4x\u00bf";
                            var17_13 = "\u0087\"\u00d8\u00b5q\u0094\r_2S\u00110\u0093\u0085\u0085$(\u00a3o\u00c4\u0099k\u0012\u00eb\u00b9L\u00f8\u00e94\u00ec\u0085m_\u00df\u0012\u00be\u00a8&\u001e\u00f9[=\u00a9P\u00dc\u0080O\u0017\u00ab\u0011\u00f3\u00cf\u00c0p\u00c4x\u00bf".length();
                            var14_14 = 16;
                            var13_15 = -1;
lbl45:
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
lbl50:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = ElytraTarget.b(var19_16).intern();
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
lbl62:
                        // 1 sources

                        ** continue;
                    }
                }
                ElytraTarget.fb = var18_10;
                ElytraTarget.gb = new String[107];
                ElytraTarget.obfMemberA = new HashMap<K, V>(13);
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
                var6_19 = new long[59];
                var3_20 = 0;
                var4_21 = "\u00a5\u0017dU[\u00b2!eOO\u008bi6<\u0004\u00c4\u009b\u00f1\u0089d\u00b3-\u00d6\u00e3\u0082u\u00a5\u000f\u00db\u00b5L\u0083\u00c2\u00fa\u00eaj#e\u0017\u0082;V\u008f8]a\u00d4!^\u00c8\r\u00f9\u001bJ/Pb\u0019\u0004\u00d4\u00c7M\u00b5D*\u00cfs\u0091:\u00f8\u00ef\b\u00b7\u00d4\u00d4\u00ff\u0087c5\u0011fF\u00b3d\n\u00acN\u0083\u00c3_b\u00c2J_Q8Y\t-\u00ce\u00e8\u00b6\r^\u00fb\u00ec\u00baSM\u0098\u00f5~\u00c9\u00ef\u00b8Sb\u00db\u0095\u001b\u00c9\u0091\u00d2\u0094\u00d3\u00a7\u00fb\u00a3\u008c\u008b\u00bf\u00fa\u008a\u00de\u00b5\u001f\u00cfzK\u00aa\u00aae\u008d\u0006\u0019\u009bq\u007fW\u000fI\u00fdS\u00f1\u00a0\u009d\u007fP\u00c1\u000b\u00c3\u00fc\u00b6=\u00f0\u00e5<\u000boDXU\u009e\u00ee\u0098p\u000b\u0081E\u000e\u00fa\\\u00fel\u00e4\u00c3\u00da\u00f1\u00a7_\u00df\u00d5J{}\u0099Pi\u0004\u0086*wb\u0001R\u00fa\u00c0\u0096\u00e7\u00c35%\u008e\u00bcN/\u00d1\u00b1{=U\u00a6\u00a6\u00b8_[\u0082\u00820\"!\u00bav\u0083wG\u008d\u00f1\u00e7\u00b1\u00c2\u001bB0\u000f(\u0096d\u00a9\u00a3\u00ceC\u009f\u00cf\u0091\u00c3\u00be\u0019\u00c2\u0016\u000616\u0093\fi\u0010\u00e3\u00d5\u00f2\u00de\u008c\u00af\u00df\u008a\u00a6\u000b@\u00e5\u00c2\u0014e\u00c5a\u0087\u008b\u00e1\u00cb\u00f5\u0088i\u0011\u00e5\u00d0\u00c3\u00eb\u00d4 \u00d5+\u00f1U d<\u00bby\u00d6/QW*\u00cd\u00a6WR\u00b9\u00d6X\u00cbo\u0005\u0085\u00a0\u00ed\u00d3\u00b3q\u00a0x\u009e}\u00d5\u00a9#\u00ae\u00c7\u00a3U\u00cbQ\u00db\u00e0\u00da$\u0005#9'+\u0088\u00ff\u008c\u00d9\u00fci\u0089\u0002~{K\u00da$y\u00e0\u00d3\u00e4\u00b9A\u0015o\u00c1\u00a2\u00ed\u0089~\u0014&}\u00d8\u0084\u00f3\u00be\u0002\u0089e\u0014\u00ad\u00a2\u00f1\u00d4c\u00c7\u00fc\u001a\u00a1<\u00e8o\u007fOs6\u00c4;\u00e1}\rg(\u00fb\u008e#n\u0015O\u00ba\u00c6ZO\u0004\u00e2\u00aa\u00c5\u00a3\u00d20\u001a\u00c5\u0003\\MJ\u000b~\u00a8\u00c4;/\u00e0\u0006\u00fbA\u0091\u007f\u008c\u000b\u0006s\u00a2\u007f\u00c9\u0014\u0085<\u00b0";
                var5_22 = "\u00a5\u0017dU[\u00b2!eOO\u008bi6<\u0004\u00c4\u009b\u00f1\u0089d\u00b3-\u00d6\u00e3\u0082u\u00a5\u000f\u00db\u00b5L\u0083\u00c2\u00fa\u00eaj#e\u0017\u0082;V\u008f8]a\u00d4!^\u00c8\r\u00f9\u001bJ/Pb\u0019\u0004\u00d4\u00c7M\u00b5D*\u00cfs\u0091:\u00f8\u00ef\b\u00b7\u00d4\u00d4\u00ff\u0087c5\u0011fF\u00b3d\n\u00acN\u0083\u00c3_b\u00c2J_Q8Y\t-\u00ce\u00e8\u00b6\r^\u00fb\u00ec\u00baSM\u0098\u00f5~\u00c9\u00ef\u00b8Sb\u00db\u0095\u001b\u00c9\u0091\u00d2\u0094\u00d3\u00a7\u00fb\u00a3\u008c\u008b\u00bf\u00fa\u008a\u00de\u00b5\u001f\u00cfzK\u00aa\u00aae\u008d\u0006\u0019\u009bq\u007fW\u000fI\u00fdS\u00f1\u00a0\u009d\u007fP\u00c1\u000b\u00c3\u00fc\u00b6=\u00f0\u00e5<\u000boDXU\u009e\u00ee\u0098p\u000b\u0081E\u000e\u00fa\\\u00fel\u00e4\u00c3\u00da\u00f1\u00a7_\u00df\u00d5J{}\u0099Pi\u0004\u0086*wb\u0001R\u00fa\u00c0\u0096\u00e7\u00c35%\u008e\u00bcN/\u00d1\u00b1{=U\u00a6\u00a6\u00b8_[\u0082\u00820\"!\u00bav\u0083wG\u008d\u00f1\u00e7\u00b1\u00c2\u001bB0\u000f(\u0096d\u00a9\u00a3\u00ceC\u009f\u00cf\u0091\u00c3\u00be\u0019\u00c2\u0016\u000616\u0093\fi\u0010\u00e3\u00d5\u00f2\u00de\u008c\u00af\u00df\u008a\u00a6\u000b@\u00e5\u00c2\u0014e\u00c5a\u0087\u008b\u00e1\u00cb\u00f5\u0088i\u0011\u00e5\u00d0\u00c3\u00eb\u00d4 \u00d5+\u00f1U d<\u00bby\u00d6/QW*\u00cd\u00a6WR\u00b9\u00d6X\u00cbo\u0005\u0085\u00a0\u00ed\u00d3\u00b3q\u00a0x\u009e}\u00d5\u00a9#\u00ae\u00c7\u00a3U\u00cbQ\u00db\u00e0\u00da$\u0005#9'+\u0088\u00ff\u008c\u00d9\u00fci\u0089\u0002~{K\u00da$y\u00e0\u00d3\u00e4\u00b9A\u0015o\u00c1\u00a2\u00ed\u0089~\u0014&}\u00d8\u0084\u00f3\u00be\u0002\u0089e\u0014\u00ad\u00a2\u00f1\u00d4c\u00c7\u00fc\u001a\u00a1<\u00e8o\u007fOs6\u00c4;\u00e1}\rg(\u00fb\u008e#n\u0015O\u00ba\u00c6ZO\u0004\u00e2\u00aa\u00c5\u00a3\u00d20\u001a\u00c5\u0003\\MJ\u000b~\u00a8\u00c4;/\u00e0\u0006\u00fbA\u0091\u007f\u008c\u000b\u0006s\u00a2\u007f\u00c9\u0014\u0085<\u00b0".length();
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
lbl89:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "bA\u00ed\u00c0&\u0081\u00d0t\u009f.\u00b9L\u0095co\u0095";
                    var5_22 = "bA\u00ed\u00c0&\u0081\u00d0t\u009f.\u00b9L\u0095co\u0095".length();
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
lbl102:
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
lbl115:
                // 1 sources

                ** continue;
            }
        }
        ElytraTarget.ib = var6_19;
        ElytraTarget.jb = new Integer[59];
        var33_27 = new KProperty[ElytraTarget.c("a", (int)15963, (long)(5603890586919035111L ^ var20))];
        2301152817714433571L ^ var20;
        4381804445403855701L ^ var20;
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "predict", "getPredict()F", 0));
        2514924029510776490L ^ var20;
        6869535205896162637L ^ var20;
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "alwaysPredict", "getAlwaysPredict()Z", 0));
        1716746913449835523L ^ var20;
        4793303128368783117L ^ var20;
        var33_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "delay", "getDelay()I", 0));
        2096404288850236161L ^ var20;
        2431418177680722121L ^ var20;
        var33_27[3] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "offHandFirework", "getOffHandFirework()Z", 0));
        5611089956666690240L ^ var20;
        7802606852424670458L ^ var20;
        var33_27[4] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "bravoHvhSwap", "getBravoHvhSwap()Z", 0));
        7985408543615695512L ^ var20;
        5136715947680002678L ^ var20;
        var33_27[5] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "minSpeed", "getMinSpeed()I", 0));
        8496030027668323262L ^ var20;
        2848087099307503952L ^ var20;
        var33_27[ElytraTarget.c("a", (int)26822, (long)(444766887379678784L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "pauseWhileEating", "getPauseWhileEating()Z", 0));
        4829292091584232046L ^ var20;
        4806565585889009924L ^ var20;
        var33_27[ElytraTarget.c("a", (int)8911, (long)(5034330896434461819L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "peekAssist", "getPeekAssist()Z", 0));
        216017138976840438L ^ var20;
        1499694879563105503L ^ var20;
        var33_27[ElytraTarget.c("a", (int)19905, (long)(8300628328856982347L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "fakeLag", "getFakeLag()Z", 0));
        7824526063589999406L ^ var20;
        3712440735450101077L ^ var20;
        var33_27[ElytraTarget.c("a", (int)30549, (long)(3425716318132120001L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "onlyGroundPeek", "getOnlyGroundPeek()Z", 0));
        4500533190542864003L ^ var20;
        765992010432413714L ^ var20;
        var33_27[ElytraTarget.c("a", (int)23487, (long)(8985753934899971344L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "boost", "getBoost()Z", 0));
        7563692593060058124L ^ var20;
        5629903549298716275L ^ var20;
        var33_27[ElytraTarget.c("a", (int)7406, (long)(6709274797907690070L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "customSpeed", "getCustomSpeed()Z", 0));
        7529426784858200647L ^ var20;
        8898628304279466753L ^ var20;
        var33_27[ElytraTarget.c("a", (int)14504, (long)(9118681437390792209L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees0", "getDegrees0()F", 0));
        2778879283577905151L ^ var20;
        2908874704135751909L ^ var20;
        var33_27[ElytraTarget.c("a", (int)4196, (long)(3542904442842697428L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees5", "getDegrees5()F", 0));
        184148568968324505L ^ var20;
        3916213227898535430L ^ var20;
        var33_27[ElytraTarget.c("a", (int)193, (long)(7694078387380182593L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees10", "getDegrees10()F", 0));
        1082497886487887427L ^ var20;
        5000840452983152485L ^ var20;
        var33_27[ElytraTarget.c("a", (int)20160, (long)(979764731490078826L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees15", "getDegrees15()F", 0));
        1096393318811472823L ^ var20;
        4099414160881644436L ^ var20;
        var33_27[ElytraTarget.c("a", (int)8387, (long)(1137396377806044783L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees20", "getDegrees20()F", 0));
        5962804456553437057L ^ var20;
        6448821254845818158L ^ var20;
        var33_27[ElytraTarget.c("a", (int)4398, (long)(8818917077001916322L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees25", "getDegrees25()F", 0));
        3837743161758019084L ^ var20;
        1217402265018528647L ^ var20;
        var33_27[ElytraTarget.c("a", (int)8512, (long)(7214051804807036879L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees30", "getDegrees30()F", 0));
        2842704069477297305L ^ var20;
        4070561221508543436L ^ var20;
        var33_27[ElytraTarget.c("a", (int)5324, (long)(8104028090467011197L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees35", "getDegrees35()F", 0));
        2685279039787850361L ^ var20;
        4060272006884288690L ^ var20;
        var33_27[ElytraTarget.c("a", (int)6122, (long)(2998826714559826281L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees40", "getDegrees40()F", 0));
        5615175935570928699L ^ var20;
        2901295163018629043L ^ var20;
        var33_27[ElytraTarget.c("a", (int)10663, (long)(8807577320701884185L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees45", "getDegrees45()F", 0));
        4770342494200633841L ^ var20;
        1614551670256230675L ^ var20;
        var33_27[ElytraTarget.c("a", (int)19713, (long)(1549469658887525289L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees50", "getDegrees50()F", 0));
        3484595709683339187L ^ var20;
        8015517025433103946L ^ var20;
        var33_27[ElytraTarget.c("a", (int)499, (long)(505112524471983940L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees55", "getDegrees55()F", 0));
        5549893098439384460L ^ var20;
        287192443212368952L ^ var20;
        var33_27[ElytraTarget.c("a", (int)32396, (long)(5391122259348234241L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees60", "getDegrees60()F", 0));
        3567686380209797697L ^ var20;
        795283243277285209L ^ var20;
        var33_27[ElytraTarget.c("a", (int)12725, (long)(7318224241542590235L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees65", "getDegrees65()F", 0));
        2964771877937838056L ^ var20;
        955591936368084797L ^ var20;
        var33_27[ElytraTarget.c("a", (int)657, (long)(4899967338294336532L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees70", "getDegrees70()F", 0));
        889565777141148242L ^ var20;
        5252368026479390849L ^ var20;
        var33_27[ElytraTarget.c("a", (int)16795, (long)(3241463502051254020L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees75", "getDegrees75()F", 0));
        548688015235014911L ^ var20;
        7809478319361890071L ^ var20;
        var33_27[ElytraTarget.c("a", (int)3044, (long)(7541624467894097231L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees80", "getDegrees80()F", 0));
        5235999317602394060L ^ var20;
        1496863622708049602L ^ var20;
        var33_27[ElytraTarget.c("a", (int)22117, (long)(2410056246401468663L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees85", "getDegrees85()F", 0));
        1269070836763891632L ^ var20;
        7702895382095918056L ^ var20;
        var33_27[ElytraTarget.c("a", (int)13720, (long)(2138697577640946485L ^ var20))] = Reflection.property1(new PropertyReference1Impl(ElytraTarget.class, "degrees90", "getDegrees90()F", 0));
        ElytraTarget.O = var33_27;
        ElytraTarget.S = new ElytraTarget(var31_7);
        6234528058650919289L ^ var20;
        ElytraTarget.C = SettingFactory.g(ElytraTarget.S, "predict-ticks", 0.0f, RangesKt.rangeTo(0.0f, 5.0f), null, null, (int)ElytraTarget.c("a", (int)12025, (long)(1752006992664784996L ^ var20)), var24_2, null);
        7208100705748029677L ^ var20;
        ElytraTarget.T = SettingFactory.R(ElytraTarget.S, "always-predict", false, null, null, (int)ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20)), var29_6, null);
        9090104866572506506L ^ var20;
        ElytraTarget.P = SettingFactory.o(ElytraTarget.S, "delay", (int)ElytraTarget.c("a", (int)26903, (long)(5845590651223586733L ^ var20)), new IntRange(0, (int)ElytraTarget.c("a", (int)30182, (long)(2908299822232480579L ^ var20))), var22Fixall, null, null, (int)ElytraTarget.c("a", (int)12025, (long)(1752006992664784996L ^ var20)), null);
        9209326148084531238L ^ var20;
        ElytraTarget.W = SettingFactory.R(ElytraTarget.S, "offhand-firework", true, null, null, (int)ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20)), var29_6, null);
        391152896131580625L ^ var20;
        ElytraTarget.z = SettingFactory.R(ElytraTarget.S, "bravo-hvh-swap", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        2694583396360393118L ^ var20;
        ElytraTarget.u = SettingFactory.o(ElytraTarget.S, "min-speed", (int)ElytraTarget.c("a", (int)31642, (long)(2464261368073168129L ^ var20)), new IntRange(0, (int)ElytraTarget.c("a", (int)22029, (long)(9119685273255807154L ^ var20))), var22Fixall, null, null, (int)ElytraTarget.c("a", (int)12025, (long)(1752006992664784996L ^ var20)), null);
        4534771972187903214L ^ var20;
        ElytraTarget.L = SettingFactory.R(ElytraTarget.S, "pause-while-eating", true, null, null, (int)ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20)), var29_6, null);
        4190688996677553524L ^ var20;
        ElytraTarget.I = SettingFactory.R(ElytraTarget.S, "peek-assist", true, null, null, (int)ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20)), var29_6, null);
        113174795856494445L ^ var20;
        ElytraTarget.v = SettingFactory.R(ElytraTarget.S, "fake-lag", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        1685415699591617679L ^ var20;
        ElytraTarget.f = SettingFactory.R(ElytraTarget.S, "only-ground-peek", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Un(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        3568882066416099261L ^ var20;
        ElytraTarget.o = SettingFactory.R(ElytraTarget.S, "boost", true, null, null, (int)ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20)), var29_6, null);
        5334952812723589383L ^ var20;
        ElytraTarget.M = SettingFactory.R(ElytraTarget.S, "custom-speed", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        6572209087368006215L ^ var20;
        ElytraTarget.Y = SettingFactory.g(ElytraTarget.S, "0-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        8468959313153339262L ^ var20;
        ElytraTarget.Q = SettingFactory.g(ElytraTarget.S, "5-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U0(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        1280627209339944332L ^ var20;
        ElytraTarget.AF = SettingFactory.g(ElytraTarget.S, "10-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        8593684396263696035L ^ var20;
        ElytraTarget.c = SettingFactory.g(ElytraTarget.S, "15-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U2(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        8186811297020480673L ^ var20;
        ElytraTarget.s = SettingFactory.g(ElytraTarget.S, "20-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        5028602562034942556L ^ var20;
        ElytraTarget.w = SettingFactory.g(ElytraTarget.S, "25-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, UM(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        1229817585621291601L ^ var20;
        ElytraTarget.k = SettingFactory.g(ElytraTarget.S, "30-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        812075073350855846L ^ var20;
        ElytraTarget.A6 = SettingFactory.g(ElytraTarget.S, "35-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        4478784371595441413L ^ var20;
        ElytraTarget.U = SettingFactory.g(ElytraTarget.S, "40-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U_(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        4164493407040247878L ^ var20;
        ElytraTarget.x = SettingFactory.g(ElytraTarget.S, "45-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Uh(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        2101069054218280730L ^ var20;
        ElytraTarget.N = SettingFactory.g(ElytraTarget.S, "50-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        8002027981159235844L ^ var20;
        ElytraTarget.AQ = SettingFactory.g(ElytraTarget.S, "55-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        5578538058394694736L ^ var20;
        ElytraTarget.X = SettingFactory.g(ElytraTarget.S, "60-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        1416685557472711900L ^ var20;
        ElytraTarget.r = SettingFactory.g(ElytraTarget.S, "65-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        3470276551776726578L ^ var20;
        ElytraTarget.g = SettingFactory.g(ElytraTarget.S, "70-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Uu(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        6462871828561030800L ^ var20;
        ElytraTarget.y = SettingFactory.g(ElytraTarget.S, "75-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        4617777117769024703L ^ var20;
        ElytraTarget.l = SettingFactory.g(ElytraTarget.S, "80-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        3840816089036912869L ^ var20;
        ElytraTarget.AD = SettingFactory.g(ElytraTarget.S, "85-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, UH(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        1692487233110111307L ^ var20;
        ElytraTarget.A = SettingFactory.g(ElytraTarget.S, "90-degrees", 0.15f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), (int)ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20)), var24_2, null);
        ElytraTarget.b = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        ElytraTarget.K = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        ElytraTarget.d = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        ElytraTarget.B = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        var33_27 = new Pair[ElytraTarget.c("a", (int)11738, (long)(2757142067960214356L ^ var20))];
        var33_27[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(0.155f));
        var33_27[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(0.16f));
        var33_27[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(0.19f));
        var33_27[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(0.22f));
        var33_27[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(0.22f));
        var33_27[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(0.27f));
        var33_27[ElytraTarget.c("a", (int)12626, (long)(83066106490253262L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(0.28f));
        var33_27[ElytraTarget.c("a", (int)24554, (long)(452653094204506483L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(0.37f));
        var33_27[ElytraTarget.c("a", (int)25524, (long)(7895144294959365420L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(0.37f));
        var33_27[ElytraTarget.c("a", (int)26903, (long)(5845590651223586733L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)6378, (long)(8670890322870781564L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(0.2f));
        var33_27[ElytraTarget.c("a", (int)8898, (long)(6071742394359413824L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(0.18f));
        var33_27[ElytraTarget.c("a", (int)8745, (long)(5511891622072679598L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(0.16f));
        var33_27[ElytraTarget.c("a", (int)20160, (long)(979764731490078826L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(0.16f));
        var33_27[ElytraTarget.c("a", (int)23389, (long)(7097391747361211872L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(0.13f));
        var33_27[ElytraTarget.c("a", (int)15396, (long)(5193891354483122829L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(0.13f));
        var33_27[ElytraTarget.c("a", (int)5617, (long)(6125322728002243428L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(0.13f));
        ElytraTarget.J = MapsKt.hashMapOf(var33_27);
        var33_27 = new Pair[ElytraTarget.c("a", (int)11738, (long)(2757142067960214356L ^ var20))];
        var33_27[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(0.155f));
        var33_27[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(0.16f));
        var33_27[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(0.19f));
        var33_27[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(0.22f));
        var33_27[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(0.22f));
        var33_27[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(0.27f));
        var33_27[ElytraTarget.c("a", (int)12626, (long)(83066106490253262L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(0.28f));
        var33_27[ElytraTarget.c("a", (int)24554, (long)(452653094204506483L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)8291, (long)(7013409060146151109L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(0.37f));
        var33_27[ElytraTarget.c("a", (int)25524, (long)(7895144294959365420L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(0.37f));
        var33_27[ElytraTarget.c("a", (int)26903, (long)(5845590651223586733L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)6378, (long)(8670890322870781564L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(0.34f));
        var33_27[ElytraTarget.c("a", (int)32459, (long)(973574821690843221L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(0.2f));
        var33_27[ElytraTarget.c("a", (int)8898, (long)(6071742394359413824L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(0.18f));
        var33_27[ElytraTarget.c("a", (int)8745, (long)(5511891622072679598L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(0.16f));
        var33_27[ElytraTarget.c("a", (int)20160, (long)(979764731490078826L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(0.16f));
        var33_27[ElytraTarget.c("a", (int)23389, (long)(7097391747361211872L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(0.13f));
        var33_27[ElytraTarget.c("a", (int)15396, (long)(5193891354483122829L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(0.13f));
        var33_27[ElytraTarget.c("a", (int)5617, (long)(6125322728002243428L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(0.13f));
        ElytraTarget.AC = MapsKt.hashMapOf(var33_27);
    }

    public static void Q(boolean bl2) {
        n = bl2;
    }

    public static boolean x() {
        return n;
    }

    public static boolean K() {
        boolean bl2 = ElytraTarget.x();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ElytraTarget.a(numberFormatException);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xC65;
        if (EnumHolder53[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ODEWc.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ODEWc.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraTarget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = UniformBuffer[n11].getBytes("ISO-8859-1");
            ElytraTarget.gb[n11] = ElytraTarget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EnumHolder53[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraTarget.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraTarget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x17B5;
        if (jb[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = PolygonRenderPass[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])obfMemberA.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    obfMemberA.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraTarget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraTarget.jb[n11] = n12;
        }
        return jb[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraTarget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraTarget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraTarget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraTarget.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

