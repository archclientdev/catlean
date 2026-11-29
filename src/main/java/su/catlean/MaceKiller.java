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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Criticals;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.LambdaFn29;

public final class MaceKiller
extends ModuleBase {
    @NotNull
    public static final MaceKiller K;
    static final KProperty[] M;
    @NotNull
    private static final LambdaFn29 g;
    private static int X;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map k;

    private MaceKiller(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x66286DFCF435L;
        long cfr_ignored_0 = 0x65B3A682C424B131L ^ l10;
        super(l11, "mace-killer", CategoryRegistry.Q(), null, 4, null);
    }

    private final int j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x30607A4AF872L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)g.k((short)n10, this, M[0], (short)n11, n12)).intValue();
    }

    @Flow
    private final void Q(SendPacket sendPacket) {
        block35: {
            long l10;
            long l11;
            block44: {
                Vec3d vec3d;
                block45: {
                    CallSite callSite;
                    long l12;
                    long l13;
                    block43: {
                        int n10;
                        block42: {
                            SearchInvResult s12;
                            long l14;
                            block41: {
                                long l15;
                                block40: {
                                    boolean bl2;
                                    block39: {
                                        Entity entity;
                                        block37: {
                                            block38: {
                                                PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket;
                                                Criticals o12;
                                                long l16;
                                                block36: {
                                                    boolean bl3;
                                                    Packet<?> packet;
                                                    block34: {
                                                        Packet<?> packet2;
                                                        long l17;
                                                        long l18 = l17 = b ^ 0x1E4A44AC7D9L;
                                                        l15 = l18 ^ 0x308265985ED8L;
                                                        l11 = l18 ^ 0x506949DC7DDEL;
                                                        long l19 = l18 ^ 0x43E82EA2E0FBL;
                                                        l14 = l18 ^ 0x52D9B6BC7D64L;
                                                        l10 = l18 ^ 0x58A372255C40L;
                                                        l16 = l18 ^ 0x12F47F581EA6L;
                                                        l13 = l18 ^ 0x1D9AF23B542L;
                                                        l12 = l18 ^ 0x69E7B8D3F2CCL;
                                                        packet = packet2 = sendPacket.getPacket();
                                                        boolean bl4 = false;
                                                        callSite = ReflectionInterop.a("A", (long)9162697165566528329L, (long)l17);
                                                        try {
                                                            try {
                                                                try {
                                                                    bl3 = packet instanceof PlayerInteractEntityC2SPacket;
                                                                    if (callSite != null) break block34;
                                                                    if (!bl3) break block35;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                o12 = Criticals.B;
                                                                playerInteractEntityC2SPacket = (PlayerInteractEntityC2SPacket)packet;
                                                                if (callSite == null) {
                                                                }
                                                                break block36;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            bl3 = o12.o(l19, playerInteractEntityC2SPacket);
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        if (!bl3) break block35;
                                                        o12 = Criticals.B;
                                                        playerInteractEntityC2SPacket = (PlayerInteractEntityC2SPacket)packet;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                entity = o12.n(playerInteractEntityC2SPacket, l16);
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite != null || entity == null) break block35;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        bl2 = entity instanceof EndCrystalEntity;
                                                        if (callSite != null) break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!bl2) break block38;
                                                    break block35;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            bl2 = entity instanceof PlayerEntity;
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block39;
                                                if (!bl2) break block40;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = ((PlayerEntity)entity).isBlocking();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    if (bl2) {
                                        return;
                                    }
                                }
                                s12 = ItemUtil.I.J(l15, MaceKiller::A);
                                try {
                                    try {
                                        n10 = s12.y();
                                        if (callSite != null) break block41;
                                        if (n10 == 0) break block35;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = Mc.f(l11).getInventory().getSelectedSlot();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (callSite != null) break block42;
                                    if (n10 == s12.I()) break block43;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                s12.t(l14);
                                n10 = Mc.f(l11).getInventory().getSelectedSlot();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        X = n10;
                    }
                    vec3d = K.T(l13);
                    double d10 = K.W(l12, (Entity)Mc.f(l11)).distanceTo(vec3d);
                    try {
                        if (callSite != null) break block44;
                        long l20 = l12;
                        if (!(K.W(l20, (Entity)Mc.f(l11)).distanceTo(vec3d) > 10.0)) break block45;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    int n11 = (int)Math.ceil(Math.abs(d10 / 10.0));
                    int n12 = 0;
                    while (n12 < n11) {
                        int n13 = n12++;
                        boolean bl5 = false;
                        try {
                            VN0csc.G((Packet)new PlayerMoveC2SPacket.OnGroundOnly(false, Mc.f((long)l11).horizontalCollision), l10);
                            if (callSite == null) {
                                if (callSite == null) continue;
                                break;
                            }
                            break block44;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                }
                VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(vec3d.x, vec3d.y, vec3d.z, false, Mc.f((long)l11).horizontalCollision), l10);
            }
            VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f(l11).getX(), Mc.f(l11).getY(), Mc.f(l11).getZ(), false, Mc.f((long)l11).horizontalCollision), l10);
        }
    }

    @Flow
    private final void b(AfterSendPacket afterSendPacket) {
        block10: {
            int n10;
            block11: {
                long l10;
                long l11 = l10 = b ^ 0x1BFB54A20E2L;
                long l12 = l11 ^ 0x6A66D95266E1L;
                long l13 = l11 ^ 0xACA10A51C43L;
                int n11 = (int)(l13 >>> 56);
                int n12 = (int)(l13 << 8 >>> 32);
                int n13 = (int)(l13 << 40 >>> 40);
                Packet<?> packet = afterSendPacket.getPacket();
                CallSite callSite = ReflectionInterop.a("A", (long)-7488517657758356366L, (long)l10);
                Packet<?> packet2 = packet;
                boolean bl2 = false;
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (callSite != null || !(packet2 instanceof PlayerInteractEntityC2SPacket)) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (Criticals.B.p(l12, (PlayerInteractEntityC2SPacket)packet2) != PlayerInteractEntityC2SPacket.InteractType.ATTACK) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = X;
                            if (callSite != null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (n10 == -1) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ItemUtil.I.W((byte)n11, X, n12, n13);
                    n10 = -1;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            X = n10;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Vec3d T(long var1Fixall) {
        block15: {
            block13: {
                EnumHolder135 = var1Fixall = MaceKiller.b ^ var1Fixall;
                Proxy = EnumHolder135 ^ 27443960192395L;
                var3_2 = (int)(Proxy >>> 32);
                var4_3 = (int)(Proxy << 32 >>> 48);
                var5_4 = (int)(Proxy << 48 >>> 48);
                var6_5 = EnumHolder135 ^ 125232420450449L;
                var8_6 = EnumHolder135 ^ 79624413446019L;
                var10_7 = EnumHolder135 ^ 38449805901881L;
                var13_8 = this.W(var8_6, (Entity)Mc.f(var6_5));
                var12_9 = ReflectionInterop.a("A", (long)8243646746620675590L, (long)var1Fixall);
                var14_10 = WatermarkWidget;
                var15_11 = this.j(var10_7) / WatermarkWidget;
                try {
                    if (var14_10 > var15_11) break block13;
                    while (true) {
                        ShaderManager = this.W(var8_6, (Entity)Mc.f(var6_5)).add(0.0, (double)var14_10 * 1.8, 0.0);
                        1162743267190963213L ^ var1Fixall;
                        Intrinsics.checkNotNullExpressionValue(ShaderManager, "add(...)");
                        282110057895925595L ^ var1Fixall;
                        if (CrystalDamageCalc.S(CrystalDamageCalc.O, var3_2, this.W(var8_6, (Entity)Mc.f(var6_5)), ShaderManager, false, null, false, (short)var4_3, 28, var5_4, null) == null) {
                        }
                        ** GOTO lbl56
                        break;
                    }
                }
                catch (NumberFormatException Internal36) {
                    throw new NumberFormatException();
                }
                ReflectionUtil156 = this.W(var8_6, (Entity)Mc.f(var6_5)).add(0.0, (double)(var14_10 - 1) * 1.8, 0.0);
                EnumHolder136 = ReflectionUtil156;
                6227960781238255110L ^ var1Fixall;
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, "add(...)");
                if (var1Fixall <= 0L) break block15;
                var13_8 = EnumHolder136;
                try {
                    do {
                        try {
                            block14: {
                                try {
                                    try {
                                        if (var12_9 != null) break block13;
                                        if (var12_9 == null) break block14;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
lbl56:
                                    // WatermarkWidget sources

                                    if (var12_9 == null) break block13;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (var14_10 == var15_11) break;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        ++var14_10;
                        if (var12_9 == null) ** continue;
                    } while (var1Fixall <= 0L);
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder136 = var13_8;
        }
        return EnumHolder136;
    }

    private static final boolean A(ItemStack itemStack) {
        long l10 = b ^ 0x62FA3FADD281L;
        long cfr_ignored_0 = 0x79A52CA28973F8C2L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.MACE);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MaceKiller.b = KeyCombiner.a(7750192220734222010L, 6210598524609841248L, MethodHandles.lookup().lookupClass()).a(49234141704144L);
                        EnumHolder135 = var20 = MaceKiller.b ^ 92646010969009L;
                        var22Fixall = EnumHolder135 ^ 31403058548186L;
                        var24_2 = EnumHolder135 ^ 110728843441400L;
                        MaceKiller.e = new HashMap<K, V>(13);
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
                        var18_5 = new String[7];
                        var16_6 = 0;
                        var15_7 = "Z\u009d=\u0097\b\u00a7\u0016\r\u00c15\b\u00db9\u00da\u0000\n\u0018\\\u008e\u00c8?\u00ad[;I\u00ee@\u0005\u00b8\u00fc\u00d1\u00ce\u0007\u00c1\u00a3\u00cb\f\u0003\u0098/[\u0010\u00c0g\u00df\u0011\u00cfrf\u00fe)\u009b\u00ae\u0084\u009de6\u0097\u0010\u00f82\u0080x\u00fb\u00cb\u00f1\u001c8r\u00c7\u0096\u0006\u00f2#R \u00ee]\u00d1\u0086\u0002\u0087\u0097\u00cf\u00c1\u00a0\u00c5\u00b6A\u00a2T\u00b2h^\u009fe\u00ef`t\u00ed2\"\u0087\u00e5\u00a2\u000eH\u00da";
                        var17_8 = "Z\u009d=\u0097\b\u00a7\u0016\r\u00c15\b\u00db9\u00da\u0000\n\u0018\\\u008e\u00c8?\u00ad[;I\u00ee@\u0005\u00b8\u00fc\u00d1\u00ce\u0007\u00c1\u00a3\u00cb\f\u0003\u0098/[\u0010\u00c0g\u00df\u0011\u00cfrf\u00fe)\u009b\u00ae\u0084\u009de6\u0097\u0010\u00f82\u0080x\u00fb\u00cb\u00f1\u001c8r\u00c7\u0096\u0006\u00f2#R \u00ee]\u00d1\u0086\u0002\u0087\u0097\u00cf\u00c1\u00a0\u00c5\u00b6A\u00a2T\u00b2h^\u009fe\u00ef`t\u00ed2\"\u0087\u00e5\u00a2\u000eH\u00da".length();
                        var14_9 = 16;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = MaceKiller.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00fe}jb\u00ec6\u00ab\u00cb<\u0005\u00a6e\u00de\u00b4\u00a3\u00f9\\\u00f89\u0090\ry\u000f\u009a \u0097zak\u00b5\u00c3y\r\u00e8\u0014\u00f8\u00b2\u0016\u0007\u000f\u00cb\u00c4&f\u00c2\u00b4h\u009e2\u0011\u00d6\u0097q\t<\u00cb\u009a";
                            var17_8 = "\u00fe}jb\u00ec6\u00ab\u00cb<\u0005\u00a6e\u00de\u00b4\u00a3\u00f9\\\u00f89\u0090\ry\u000f\u009a \u0097zak\u00b5\u00c3y\r\u00e8\u0014\u00f8\u00b2\u0016\u0007\u000f\u00cb\u00c4&f\u00c2\u00b4h\u009e2\u0011\u00d6\u0097q\t<\u00cb\u009a".length();
                            var14_9 = 24;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = MaceKiller.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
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
                MaceKiller.c = var18_5;
                MaceKiller.d = new String[7];
                MaceKiller.k = new HashMap<K, V>(13);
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
                var6_14 = new long[4];
                var3_15 = 0;
                var4_16 = "a\u00dbw\u00b0\u009f\u00e4\u00ac\u0011\u0014\u00ea#\u0002\u00d0P\u00ec!";
                var5_17 = "a\u00dbw\u00b0\u009f\u00e4\u00ac\u0011\u0014\u00ea#\u0002\u00d0P\u00ec!".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "jj\u00edb\u00db\u00b1\u00b76q\u0019$ue\u00bc0u";
                    var5_17 = "jj\u00edb\u00db\u00b1\u00b76q\u0019$ue\u00bc0u".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        MaceKiller.f = var6_14;
        MaceKiller.i = new Integer[4];
        var26_22 = new KProperty[1];
        8306439212950302473L ^ var20;
        1214616218611567123L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(MaceKiller.class, "height", "getHeight()I", 0));
        MaceKiller.M = var26_22;
        MaceKiller.K = new MaceKiller(var24_2);
        6182866985035133802L ^ var20;
        503730143111349948L ^ var20;
        4591018733632157894L ^ var20;
        5508948780839103349L ^ var20;
        MaceKiller.g = SettingFactory.o(MaceKiller.K, "height", 20, new IntRange(0, 200), var22Fixall, null, null, 24, null);
        MaceKiller.X = -1;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x297D;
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
                throw new RuntimeException("su/catlean/MaceKiller", exception);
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
            MaceKiller.d[n11] = MaceKiller.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MaceKiller.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MaceKiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x65E0;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/MaceKiller", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MaceKiller.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MaceKiller.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MaceKiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MaceKiller.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MaceKiller.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

