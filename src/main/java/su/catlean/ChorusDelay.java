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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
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
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.FinishUsingItemEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn43;

public final class ChorusDelay
extends ModuleBase {
    @NotNull
    public static final ChorusDelay o;
    static final KProperty[] N;
    @NotNull
    private static final LambdaFn30 K;
    @NotNull
    private static final LambdaFn43 Q;
    private static boolean s;
    @NotNull
    private static final LinkedList O;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private ChorusDelay(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x7FFC374D72A8L;
        super(l12, (String)((Object)ChorusDelay.b("g", (int)18713, (long)(0x3D2C0AFB627D9C72L ^ l11))), CategoryRegistry.e(), null, 4, null);
    }

    private final Bind T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7AFD7AE8466EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)K.k((short)n10, this, N[0], (short)n11, n12);
    }

    private final Color L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x21F99AE6ECE1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)Q.k((short)n10, this, N[1], (short)n11, n12);
    }

    @Override
    public void n(long l10) {
        O.clear();
        s = false;
    }

    @Override
    public void a(long l10) {
        long l11 = l10 ^ 0x495407B10DEAL;
        try {
            if (s) {
                this.m(l11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void J(@NotNull Render3DEvent e10) {
        boolean bl2;
        CallSite callSite;
        long l10;
        long l11;
        long l12;
        block8: {
            block9: {
                long l13 = l12 = b ^ 0x4B0E5E848940L;
                l11 = l13 ^ 0x2F4711A0308AL;
                l10 = l13 ^ 0x5807E954977CL;
                CallSite callSite2 = ReflectionInterop.a("A", (long)371394280716586114L, (long)l12);
                Intrinsics.checkNotNullParameter(e10, "e");
                callSite = callSite2;
                try {
                    bl2 = ((Collection)O).isEmpty();
                    if (callSite == null) break block8;
                    if (bl2) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                Vec3d vec3d = ((PlayerPositionLookS2CPacket)CollectionsKt.first(O)).change().position();
                Intrinsics.checkNotNull(vec3d);
                Vec3d vec3d2 = vec3d.add(-0.27, 0.0, -0.27);
                Vec3d vec3d3 = ((PlayerPositionLookS2CPacket)CollectionsKt.first(O)).change().position();
                Intrinsics.checkNotNull(vec3d3);
                ProjectionUtil.B(ProjectionUtil.A, new Box(vec3d2, vec3d3.add(0.27, 1.8, 0.27)), this.L(l10), null, 4, null, l11);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)411954007058269708L, (long)l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void l(@NotNull InputEvent e10) {
        long l10;
        block11: {
            InputEvent inputEvent;
            long l11;
            block10: {
                long l12 = l10 = b ^ 0x7A6475E2205CL;
                long l13 = l12 ^ 0x3269223C94EFL;
                l11 = l12 ^ 0x198A5EA9ADDL;
                CallSite callSite = ReflectionInterop.a("A", (long)-6036155785457703522L, (long)l10);
                Intrinsics.checkNotNullParameter(e10, "e");
                CallSite callSite2 = callSite;
                try {
                    try {
                        inputEvent = e10;
                        if (callSite2 == null) break block10;
                        if (inputEvent.getKey() != this.T(l13).y()) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    inputEvent = e10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (inputEvent.getAction() == InputEvent.Action.Release) {
                    this.m(l11);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-5798807134875269370L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void z(@NotNull ReceivePacket e10) {
        block11: {
            block12: {
                boolean bl2;
                CallSite callSite;
                long l10;
                long l11;
                block10: {
                    l11 = b ^ 0x46C333D57E8DL;
                    l10 = l11 ^ 0x7A9B41B1F15CL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-942808216957830321L, (long)l11);
                    Intrinsics.checkNotNullParameter(e10, "e");
                    callSite = callSite2;
                    try {
                        bl2 = e10.getPacket() instanceof PlayerPositionLookS2CPacket;
                        if (callSite == null) break block10;
                        if (!bl2) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = s;
                }
                try {
                    block13: {
                        try {
                            try {
                                try {
                                    if (callSite == null) break block12;
                                    if (bl2) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = Intrinsics.areEqual(Mc.f(l10).getActiveItem().getItem(), Items.CHORUS_FRUIT);
                                if (callSite == null) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    Packet<?> packet = e10.getPacket();
                    long cfr_ignored_0 = 0x62493727D9FB6EF6L ^ l11;
                    Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket");
                    bl2 = O.add((PlayerPositionLookS2CPacket)packet);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            e10.cancel();
        }
    }

    @Flow
    private final void W(FinishUsingItemEvent finishUsingItemEvent) {
        block7: {
            boolean bl2;
            block8: {
                ItemStack itemStack;
                CallSite callSite;
                block6: {
                    long l10 = b ^ 0x6833444305ADL;
                    callSite = ReflectionInterop.a("A", (long)-8517901064954003345L, (long)l10);
                    try {
                        try {
                            itemStack = finishUsingItemEvent.getItem();
                            if (callSite == null) break block6;
                            if (itemStack == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ItemStack itemStack2 = finishUsingItemEvent.getItem();
                        itemStack = itemStack2;
                        Intrinsics.checkNotNull(itemStack2);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = Intrinsics.areEqual(itemStack.getItem(), Items.CHORUS_FRUIT);
                    if (callSite == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
            }
            s = bl2;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void m(long var1Fixall) {
        var3_2 = (var1Fixall = ChorusDelay.b ^ var1Fixall) ^ 116692544992636L;
        ChorusDelay.s = false;
        var5_3 = ReflectionInterop.a("A", (long)-4954794860653055336L, (long)var1Fixall);
        while (!ChorusDelay.O.isEmpty()) {
            ((PlayerPositionLookS2CPacket)ChorusDelay.O.poll()).apply((ClientPlayPacketListener)Mc.Y(var3_2));
lbl7:
            // WatermarkWidget sources

            ** while (var5_3 == null)
lbl8:
            // 1 sources

        }
lbl9:
        // WatermarkWidget sources

        if (var1Fixall <= 0L) ** GOTO lbl7
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ChorusDelay.b = KeyCombiner.a(140911335386691468L, 7108376965961474955L, MethodHandles.lookup().lookupClass()).a(281452093482757L);
                        EnumHolder135 = var20 = ChorusDelay.b ^ 63042529593777L;
                        Proxy = EnumHolder135 ^ 74699278659159L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 59113962853086L;
                        var25_4 = (int)(ShaderManager >>> 32);
                        var26_5 = (int)(ShaderManager << 32 >>> 48);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        var28_7 = EnumHolder135 ^ 14823490836968L;
                        Internal36 = EnumHolder135 ^ 18097462796389L;
                        var30_8 = Internal36 >>> 8;
                        var32_9 = (int)(Internal36 << 56 >>> 56);
                        ChorusDelay.e = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[8];
                        var16_13 = 0;
                        var15_14 = "\u0010\u001a\u0001\u0013\u00f7j\u0010l,\u00db>\u00ef+\f\u00eeh\u00039aq'\u0014\u0001\u00b9\u008a\u00d8\u000b\u00e9\u00e2\u0015\u00a1i\u0010<\u00d5$d]}\u00bf\u00b7\u00ff?\u0098V%\u0081y\u00b4\u0010$\u00cf\u008fq\u00c9\u0012\u0099\u00e7iiu\u0000\u00c9H\"d0\u00cc\u0019\u00f4Z2\u00e4\u00fe\u00bf\u0014W\"\u001b\u00b3*\u00d6\u0003W\u00c2\u00fcb:!\u0097\u00da\u000fL h\u00c01\u00cc\u00984\u00a8pM\u00b8xJ\u0086Gw7\u0006\u00ec\u00d70\u00fa\u0010\u00b6\u00eeg\u00d4\u0017f{\u00f3\u00e6\u00f9\u00c7\u00f3\u0002\u00b3\u00fe<8\u00f4\r\u008b&\u0081\u00bf\u00b9\u00a6\u00ca\t\u0096\u00da\u00f8y\u00e6\u009b%\u00e0)\u00a3\u00ac\u0091BR\u0086v\u00c0\u00b8\u00a5\u0084\u007f\u00d0\u00e4\u00d7\u00e3j\b\u00ec\u00aa\u00d6\u00b0\u00837\u00adz\f\u0010@b\u00fe\u000bo\u00b1\b\b\u00e3";
                        var17_15 = "\u0010\u001a\u0001\u0013\u00f7j\u0010l,\u00db>\u00ef+\f\u00eeh\u00039aq'\u0014\u0001\u00b9\u008a\u00d8\u000b\u00e9\u00e2\u0015\u00a1i\u0010<\u00d5$d]}\u00bf\u00b7\u00ff?\u0098V%\u0081y\u00b4\u0010$\u00cf\u008fq\u00c9\u0012\u0099\u00e7iiu\u0000\u00c9H\"d0\u00cc\u0019\u00f4Z2\u00e4\u00fe\u00bf\u0014W\"\u001b\u00b3*\u00d6\u0003W\u00c2\u00fcb:!\u0097\u00da\u000fL h\u00c01\u00cc\u00984\u00a8pM\u00b8xJ\u0086Gw7\u0006\u00ec\u00d70\u00fa\u0010\u00b6\u00eeg\u00d4\u0017f{\u00f3\u00e6\u00f9\u00c7\u00f3\u0002\u00b3\u00fe<8\u00f4\r\u008b&\u0081\u00bf\u00b9\u00a6\u00ca\t\u0096\u00da\u00f8y\u00e6\u009b%\u00e0)\u00a3\u00ac\u0091BR\u0086v\u00c0\u00b8\u00a5\u0084\u007f\u00d0\u00e4\u00d7\u00e3j\b\u00ec\u00aa\u00d6\u00b0\u00837\u00adz\f\u0010@b\u00fe\u000bo\u00b1\b\b\u00e3".length();
                        var14_16 = 32;
                        var13_17 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_17;
                            RenderUtil08 = var15_14.substring(ReflectionUtil157, ReflectionUtil157 + var14_16);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = ChorusDelay.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u0081a\u00e7\u00ee\u00f2>|DI\u0082^\u0081\u00f7\t:/\u00c9\u0081UHIr\u000e6\u00bc\u00d5a\u0095\u00b8\u009bP\u00afl\u0082z\u00ac\u0007\bn\u0090\u0007|G8\u00f6+\u0087\u008cG\u00e3\u00fd\u0000n\u00c7\u00c9 \u00f6h\r\u00a9\u00da\u00a4\u00b1\u000f(\u00f0NM<\u009a\u0093\u00fa\u001dB\u00a5\u0003A\u00ea\b\u00ee\u00d7\u008d\u0011\u0014\u00d4'\u00afm\u00825f\u009b\u00ad\u00af\u008e\u0013\u00c5\u00b9\u00de\OBFSTR\u00f8\u009aE\u0010\u00b4\u00d0Az\u00e1t}M\u0091\u0086\u0011\u00ad\u00e1\u0096\u00af!|\u00fb\u00ac\u0017\u00c3*\u0092\u00cd\u00f6]c\u00c1\u00cc\u00ec\u00eb\u0014\u00a5*l\u00f6t\u00baN#\u0002\u00cc\u0001lN!\u00867Y\u00ed\u00bd\u00e9\u009fj#@\u00104\u0017\u00bcHn7\u00fc\u00e3\u000b\u009b\u00eb\u00db\u00b4\u00c6\u0010 {\u00961\u00b3\u00b9\u00feZ\u001b\u00be\u00cad\u00ce\b\u00e6Y";
                            var17_15 = "\u0081a\u00e7\u00ee\u00f2>|DI\u0082^\u0081\u00f7\t:/\u00c9\u0081UHIr\u000e6\u00bc\u00d5a\u0095\u00b8\u009bP\u00afl\u0082z\u00ac\u0007\bn\u0090\u0007|G8\u00f6+\u0087\u008cG\u00e3\u00fd\u0000n\u00c7\u00c9 \u00f6h\r\u00a9\u00da\u00a4\u00b1\u000f(\u00f0NM<\u009a\u0093\u00fa\u001dB\u00a5\u0003A\u00ea\b\u00ee\u00d7\u008d\u0011\u0014\u00d4'\u00afm\u00825f\u009b\u00ad\u00af\u008e\u0013\u00c5\u00b9\u00de\OBFSTR\u00f8\u009aE\u0010\u00b4\u00d0Az\u00e1t}M\u0091\u0086\u0011\u00ad\u00e1\u0096\u00af!|\u00fb\u00ac\u0017\u00c3*\u0092\u00cd\u00f6]c\u00c1\u00cc\u00ec\u00eb\u0014\u00a5*l\u00f6t\u00baN#\u0002\u00cc\u0001lN!\u00867Y\u00ed\u00bd\u00e9\u009fj#@\u00104\u0017\u00bcHn7\u00fc\u00e3\u000b\u009b\u00eb\u00db\u00b4\u00c6\u0010 {\u00961\u00b3\u00b9\u00feZ\u001b\u00be\u00cad\u00ce\b\u00e6Y".length();
                            var14_16 = 176;
                            var13_17 = -1;
lbl50:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_17;
                                RenderUtil08 = var15_14.substring(v10, v10 + var14_16);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl55:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = ChorusDelay.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl67:
                        // 1 sources

                        ** continue;
                    }
                }
                ChorusDelay.c = var18_12;
                ChorusDelay.d = new String[8];
                var1_19 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var2_20 = 1; var2_20 < 8; ++var2_20) {
                    v13 = v13;
                    v13[var2_20] = (byte)(var20 << var2_20 * 8 >>> 56);
                }
                var1_19.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var0_21 = new long[5];
                var4_22 = 0;
                var5_23 = "\u0002R\u00d6\u00a2*\u00b03iEC&!\u0012\u00ed\u00c5O\u0010\u00c4u\u001e\u00b9\u00cf\u009d~";
                var6_24 = "\u0002R\u00d6\u00a2*\u00b03iEC&!\u0012\u00ed\u00c5O\u0010\u00c4u\u001e\u00b9\u00cf\u009d~".length();
                var3_25 = 0;
                while (true) {
                    var7_26 = var5_23.substring(var3_25, var3_25 += 8).getBytes("ISO-8859-1");
                    v14 = var0_21;
                    v15 = var4_22++;
                    v16 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var3_25 < var6_24) ** continue;
                    var5_23 = "\u0091\u00e0\u00d6\u001f\u00d5\u00b9\u001e\u00d4\u00b1Z\u00dah\u0003\u008f\u0088x";
                    var6_24 = "\u0091\u00e0\u00d6\u001f\u00d5\u00b9\u001e\u00d4\u00b1Z\u00dah\u0003\u008f\u0088x".length();
                    var3_25 = 0;
                    while (true) {
                        var7_26 = var5_23.substring(var3_25, var3_25 += 8).getBytes("ISO-8859-1");
                        v14 = var0_21;
                        v15 = var4_22++;
                        v16 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl106:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var3_25 < var6_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v16;
            var10_28 = var1_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v18 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl119:
                // 1 sources

                ** continue;
            }
        }
        var40_29 = new KProperty[WatermarkWidget];
        6500597329637403976L ^ var20;
        4705749290097842408L ^ var20;
        var40_29[0] = Reflection.property1(new PropertyReference1Impl(ChorusDelay.class, "confirm", "getConfirm()Lsu/catlean/Bind;", 0));
        8805165530951954303L ^ var20;
        4178327157326200523L ^ var20;
        var40_29[1] = Reflection.property1(new PropertyReference1Impl(ChorusDelay.class, "color", "getColor()Ljava/awt/Color;", 0));
        ChorusDelay.N = var40_29;
        ChorusDelay.o = new ChorusDelay(var30_8, (byte)var32_9);
        1498983188508545941L ^ var20;
        var33_30 = null;
        var34_31 = (int)var0_21[0];
        var35_32 = null;
        var36_33 = null;
        var37_34 = new Bind((int)var0_21[1], var25_4, (char)var26_5, false, (char)var27_6, false, (int)var0_21[3], null);
        var38_35 = "confirm";
        var39_36 = ChorusDelay.o;
        ChorusDelay.K = SettingFactory.b(var22Fixall, var39_36, var38_35, (char)var23_2, var37_34, var36_33, var35_32, var34_31, var33_30, (short)var24_3);
        6035143051692324652L ^ var20;
        ChorusDelay.Q = SettingFactory.F(ChorusDelay.o, "color", new Color((int)var0_21[WatermarkWidget]), null, null, (int)var0_21[4], var28_7, null);
        ChorusDelay.O = new LinkedList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3CBF;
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
                throw new RuntimeException("su/catlean/ChorusDelay", exception);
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
            ChorusDelay.d[n11] = ChorusDelay.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ChorusDelay.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ChorusDelay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChorusDelay.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

