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
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.ClearColorEvent;
import su.catlean.api.event.events.world.ApplyFogEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn43;

public final class WorldRenderer
extends ModuleBase {
    @NotNull
    public static final WorldRenderer Q;
    static final /* synthetic */ KProperty[] A;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final LambdaFn43 P;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn29 n;
    private static long t;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private WorldRenderer(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x640435F5883BL;
        long cfr_ignored_0 = 0x2A0EB05EE333F67DL ^ l10;
        super(l11, "world-renderer", CategoryRegistry.g(), null, 4, null);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x79FB106259E8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, A[0], (short)n11, n12);
    }

    private final int U(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x4C7D61EA7E32L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, A[1], (short)n11, n12)).intValue();
    }

    private final int x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4A27A61E55CEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, A[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final Color A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x19041E22CBF0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)P.k((short)n10, this, A[3], (short)n11, n12);
    }

    private final boolean y(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x4B307A09AA42L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n11, this, A[4], (short)n12, n13);
    }

    private final boolean b(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x49C46D0D8C3EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, A[5], (short)n11, n12);
    }

    private final int w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4A9AFCD5977CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, A[WorldRenderer.c("w", (int)3052, (long)(0x56881CBB0D482C89L ^ l10))], (short)n11, n12)).intValue();
    }

    private final void x(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5034300F0194L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        n.P(this, n11, A[WorldRenderer.c("w", (int)3052, (long)(0x56880C7D52AB0A7BL ^ l10))], (short)n12, n10, (short)n13);
    }

    @Override
    public void n(long l10) {
        block5: {
            ClientWorld clientWorld;
            block4: {
                long l11 = l10;
                long l12 = l11 ^ 0x3D90515DE425L;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 32);
                int n12 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x7F190925D143L;
                int n13 = (int)(l13 >>> 48);
                int n14 = (int)(l13 << 16 >>> 48);
                int n15 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-6732693483536169178L, (long)l10);
                try {
                    try {
                        clientWorld = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).world;
                        if (callSite == false) break block4;
                        if (clientWorld == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    clientWorld = Mc.i((char)n10, n11, (short)n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            t = clientWorld.getTimeOfDay();
        }
    }

    @Override
    public void a(long l10) {
        block5: {
            ClientWorld clientWorld;
            block4: {
                long l11 = l10;
                long l12 = l11 ^ 0x6EEB77587D0FL;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 32);
                int n12 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x2C622F204869L;
                int n13 = (int)(l13 >>> 48);
                int n14 = (int)(l13 << 16 >>> 48);
                int n15 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)4286497033349306916L, (long)l10);
                try {
                    try {
                        clientWorld = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).world;
                        if (callSite != false) break block4;
                        if (clientWorld == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    clientWorld = Mc.i((char)n10, n11, (short)n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientWorld.setTime(t, t, true);
        }
    }

    @Flow
    private final void I(ReceivePacket receivePacket) {
        block8: {
            boolean bl2;
            Packet<?> packet;
            block7: {
                long l10 = b ^ 0x1A3C53B20D2EL;
                long l11 = l10 ^ 0x63FC048D55B1L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 32);
                int n12 = (int)(l11 << 48 >>> 48);
                packet = receivePacket.getPacket();
                boolean bl3 = true;
                try {
                    try {
                        bl2 = packet instanceof WorldTimeUpdateS2CPacket;
                        if (!bl3) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.y((short)n10, n11, (short)n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    t = ((WorldTimeUpdateS2CPacket)packet).time();
                    receivePacket.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    public final void z(@NotNull PlayerUpdateEvent e10) {
        block15: {
            boolean bl2;
            long l10;
            block17: {
                block16: {
                    boolean bl3;
                    block13: {
                        long l11;
                        int n10;
                        int n11;
                        int n12;
                        block18: {
                            WorldRenderer ld2;
                            long l12;
                            long l13;
                            block14: {
                                boolean bl4;
                                block12: {
                                    long l14 = l10 = b ^ 0x5543D22DB265L;
                                    long l15 = l14 ^ 0x2E779216CC86L;
                                    long l16 = l14 ^ 0x1F11AF54BFAL;
                                    n12 = (int)(l16 >>> 48);
                                    n11 = (int)(l16 << 16 >>> 32);
                                    n10 = (int)(l16 << 48 >>> 48);
                                    l13 = l14 ^ 0x74C44E62A94DL;
                                    l11 = l14 ^ 0x2D2903CED7C4L;
                                    long l17 = l14 ^ 0x2C838512EAFAL;
                                    int n13 = (int)(l17 >>> 48);
                                    int n14 = (int)(l17 << 16 >>> 32);
                                    int n15 = (int)(l17 << 48 >>> 48);
                                    l12 = l14 ^ 0x3DEF5C2DF136L;
                                    Intrinsics.checkNotNullParameter(e10, "e");
                                    bl3 = true;
                                    try {
                                        try {
                                            try {
                                                bl4 = this.y((short)n13, n14, (short)n15);
                                                if (!bl3) break block12;
                                                if (!bl4) break block13;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            ld2 = this;
                                            if (!bl3) break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl4 = ld2.b(l15);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                if (!bl4) break block18;
                                ld2 = this;
                            }
                            ld2.x(this.d(l13), l12);
                        }
                        Mc.i((char)n12, n11, (short)n10).setTime((long)this.w(l11), (long)this.w(l11), false);
                    }
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block15;
                            if (!bl3) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)990309746851572574L, (long)l10);
        }
    }

    @Flow
    private final void X(ApplyFogEvent applyFogEvent) {
        block8: {
            boolean bl2;
            long l10;
            long l11;
            long l12;
            long l13;
            int n10;
            long l14;
            long l15;
            long l16;
            block7: {
                long l17;
                long l18 = l17 = b ^ 0x240A0E8FFF3DL;
                l16 = l18 ^ 0x5CDD85A7582EL;
                l15 = l18 ^ 0xFFE3D9BC610L;
                long l19 = l18 ^ 0x5A87425373D2L;
                l14 = l19 >>> 16;
                n10 = (int)(l19 << 48 >>> 48);
                long l20 = l18 ^ 0x60CB2513CA30L;
                l13 = l18 ^ 0x326533C43BA4L;
                long l21 = l18 ^ 0x6F0133DB5408L;
                l12 = l18 ^ 0x4157389C4724L;
                l11 = l18 ^ 0x4BE83FBCB10FL;
                l10 = l18 ^ 0x415868D12BB6L;
                boolean bl3 = true;
                try {
                    try {
                        bl2 = this.R(l21);
                        if (!bl3) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.O(l20);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    applyFogEvent.setColorVec(new Vector4f(RenderUtil.E.H(this.A(l15), l11), RenderUtil.E.L(l10, this.A(l15)), RenderUtil.E.M(l13, this.A(l15)), RenderUtil.E.D(l12, this.A(l15))));
                    applyFogEvent.setEStart(this.U(l14, (short)n10));
                    applyFogEvent.setEEnd(this.x(l16));
                    applyFogEvent.setRStart(this.U(l14, (short)n10));
                    applyFogEvent.setREnd(this.x(l16));
                    applyFogEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void F(ClearColorEvent clearColorEvent) {
        block8: {
            block7: {
                int n10;
                block6: {
                    long l10;
                    long l11 = l10 = b ^ 0x2969A7BB3C19L;
                    long l12 = l11 ^ 0x29D94AF0534L;
                    long l13 = l11 ^ 0x62629AEF972CL;
                    boolean bl2 = true;
                    try {
                        try {
                            n10 = this.A(l12).getAlpha();
                            if (!bl2) break block6;
                            if (n10 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = this.R(l13) ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (n10 != 0) break block8;
            }
            return;
        }
        clearColorEvent.cancel();
    }

    public final int d(long l10) {
        int n10;
        l10 = b ^ l10;
        double d10 = ZonedDateTime.now().toLocalTime().toSecondOfDay();
        double d11 = d10 / 86400.0 * 24000.0;
        CallSite callSite = ReflectionInterop.a("A", (long)1883251377206787988L, (long)l10);
        try {
            n10 = (int)((d11 - (double)WorldRenderer.c("w", (int)2486, (long)(0x5DB3D3DAAEEE5051L ^ l10)) + (double)WorldRenderer.c("w", (int)2646, (long)(0x3E1BC14CC714D3B5L ^ l10))) % (double)WorldRenderer.c("w", (int)13217, (long)(0x351C0278832C6A4BL ^ l10)));
            if (callSite == false) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)1874811317704513983L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    private static final boolean H() {
        long l10 = b ^ 0x7C8989E3BC33L;
        long l11 = l10 ^ 0x3782B4B71706L;
        return Q.R(l11);
    }

    private static final boolean c() {
        long l10 = b ^ 0x15236FE98D7FL;
        long l11 = l10 ^ 0x5E2852BD264AL;
        return Q.R(l11);
    }

    private static final boolean t() {
        long l10 = b ^ 0x493E19C51A7EL;
        long l11 = l10 ^ 0x2352491B14BL;
        return Q.R(l11);
    }

    private static final boolean V() {
        long l10 = b ^ 0x5660542CE8F3L;
        long l11 = l10 ^ 0x2FA00313B06CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return Q.y((short)n10, n11, (short)n12);
    }

    private static final boolean W() {
        long l10 = b ^ 0x67826B524A92L;
        long l11 = l10 ^ 0x1E423C6D120DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return Q.y((short)n10, n11, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WorldRenderer.b = KeyCombiner.a(-3952543749605911358L, 6599490302225663691L, MethodHandles.lookup().lookupClass()).a(106816104969518L);
                        EnumHolder135 = var20 = WorldRenderer.b ^ 33983697987148L;
                        var22Fixall = EnumHolder135 ^ 56082764445194L;
                        var24_2 = EnumHolder135 ^ 48601577665803L;
                        var26_3 = EnumHolder135 ^ 22510669347020L;
                        var28_4 = EnumHolder135 ^ 37608838448622L;
                        WorldRenderer.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[22];
                        var16_8 = 0;
                        var15_9 = "\u00ce9\u00c4\u00c9j\u00dc@\u0087\u00a2:\u0013V\u00be\u0000\u00f3Z \"\u00d9\b\u0017\u0015\u0097K\"(_@\b\u001d\u009dzb\u00d4l\u0091\u00fd\u00a3\u009ey\u0092C\u0014%\u00c4k\u00f0\u00ff\t\u0018a\u009b\u0094\u00ef\u001d\u008e\u00e8\u008d`o`\b9\u0090\u00f2\u00bcjF\u00c7\u00baB]f\u0003\u0018\u00a1:\u00a5(\u00f7\u00be\u00e0#\u00aex%d/Y\u00f1A\u0013\u0015B\u00ac]\u00ed\u00e6F\u0018\u00c8\u00fa\u0011\u007f!\u00adE!\u00f3\t\u001d^\u0096\\\u00bf\u0011Pe\u00ef\u00bcd\u00eb\u00d7\u00a9\u0018\u00a7_^\u0091\u0089;g\u00e5?\u0012\u00d2\u00be\u007f\u00dd\u0088\u00bf\u00bf\u00a5T\u0004\u0007J\u0094\r\u0010\u00c1\u00c6\u00c0\u00c4\u00ad\u00de\u00fd\u009a\u009b!\u008b\u0017k=\f\u0004\u0018c\u00c1\u0092f\u0090\u00f8\u00b9N\u00d7\u00bfYI\u00fc\u00b2\u00d8\u00c4cq\u00edS\u00af\u0095A\u00c0\u0018\u00a4a\n\t\u00d9&\u00a7\u00e50~O\u00b3\u00c1\u00ea\u0093mx\u00a0\u00c8\u00e2?\u001b\u00aas \u00c7\u00a6\u00e9\u00dfg\u001a\u00e7\u00f7^\u00eca\u0082`\u00e4\u00b6\u0017\b'\u00bd\u00ca\u00e5Q\u00d4*@\u0001@4\u001a\u00eb:\u00fc X\u00ca\u00fa*\u00f3e\u0085\u00c5c/\u0014\u00d8\u00ee\u0018\u00bf\u009b\u00bf\u0001\u00cc/\u00ce\u00af\t\u00e4J\u0006\u00c0M\u0092\u0002n\u00a5\u0018`m\r'%\u00af\u00ad\u00fb\u00e1\u008dcy\u001a\u00e1\u00e1q\u0087\u00ce@%\u00b0\u00a0`\u00b0 \u009b6\u00e7P\u00fc`\u00a9\u0010xDU\u000f{C\u0001\n\u00e3L\u00ce\u001f\u00b5\u008e\u0090\u00c8\u009a\u0014\u00b9:\u009d\u00b4^\u00908g\rQ\u00cb8\u00a1\u001b\u00a9\u0090\u0085Oz{\u00b8#t\u00e3\n(\u00c3d.\u0019\u00ea\u00ed{S\u001d\u00b6\u00b5\u0002\u00fb\u00ba8\u009c\f\rum#p\u00db\u000f\u00a1\u0083dJ\u00c9\u00b7\u00b8|\u00d0\f\u00db\u00b7v\u0018\u00d7\u008c=\u0005\u00b8?;#\u00dc\u00bc\u008c\u00d0\u00eb\u0019Q1\u00c6\u0091\u0088\u00bf\u00a6\u00fe\u00f5\u00de\u0018\u00d2A[\u0007\u00b5s\u00a7\u00aa\u00f1\u00b6E \u0018\u00ca\u00f4\u0006\f\u00b0&CHl\u0080\u00ae\u0018a\u00b9\u001c\u00df\u008av\r\u00a9\u00cdba\u0002\u00d1\u00fb\u0006\\\u0011\u00e2\n \u00df\u0097\u0019\u00b6 \u0099\u00f9\u00d5\u001dlIBD:\u009a\u009f\u00e7\u00df\u009e#\u009a\u00b1S\u00cf\u00a3\u0018+'qxo\u00c5\u0083\t\u0005B\u00af J\u008a\u0099\u0088\u001c\u00db\u0007 \u0097\u0083\u00b9G\u00aa\u0001#\u008a\u0097\u009du\u00cbj\u00d2\u0081:\u00a8\u00c0\t\u00ed\u00ca:\u00e2A\u0018\u00da\u00d0\f\u00c0t\fd4\u0089t\u00aeu\u00e1\u009f\u00c9\u0001\u0082\u00d0q\u00bc\u00cf\u0001E\u0088";
                        var17_10 = "\u00ce9\u00c4\u00c9j\u00dc@\u0087\u00a2:\u0013V\u00be\u0000\u00f3Z \"\u00d9\b\u0017\u0015\u0097K\"(_@\b\u001d\u009dzb\u00d4l\u0091\u00fd\u00a3\u009ey\u0092C\u0014%\u00c4k\u00f0\u00ff\t\u0018a\u009b\u0094\u00ef\u001d\u008e\u00e8\u008d`o`\b9\u0090\u00f2\u00bcjF\u00c7\u00baB]f\u0003\u0018\u00a1:\u00a5(\u00f7\u00be\u00e0#\u00aex%d/Y\u00f1A\u0013\u0015B\u00ac]\u00ed\u00e6F\u0018\u00c8\u00fa\u0011\u007f!\u00adE!\u00f3\t\u001d^\u0096\\\u00bf\u0011Pe\u00ef\u00bcd\u00eb\u00d7\u00a9\u0018\u00a7_^\u0091\u0089;g\u00e5?\u0012\u00d2\u00be\u007f\u00dd\u0088\u00bf\u00bf\u00a5T\u0004\u0007J\u0094\r\u0010\u00c1\u00c6\u00c0\u00c4\u00ad\u00de\u00fd\u009a\u009b!\u008b\u0017k=\f\u0004\u0018c\u00c1\u0092f\u0090\u00f8\u00b9N\u00d7\u00bfYI\u00fc\u00b2\u00d8\u00c4cq\u00edS\u00af\u0095A\u00c0\u0018\u00a4a\n\t\u00d9&\u00a7\u00e50~O\u00b3\u00c1\u00ea\u0093mx\u00a0\u00c8\u00e2?\u001b\u00aas \u00c7\u00a6\u00e9\u00dfg\u001a\u00e7\u00f7^\u00eca\u0082`\u00e4\u00b6\u0017\b'\u00bd\u00ca\u00e5Q\u00d4*@\u0001@4\u001a\u00eb:\u00fc X\u00ca\u00fa*\u00f3e\u0085\u00c5c/\u0014\u00d8\u00ee\u0018\u00bf\u009b\u00bf\u0001\u00cc/\u00ce\u00af\t\u00e4J\u0006\u00c0M\u0092\u0002n\u00a5\u0018`m\r'%\u00af\u00ad\u00fb\u00e1\u008dcy\u001a\u00e1\u00e1q\u0087\u00ce@%\u00b0\u00a0`\u00b0 \u009b6\u00e7P\u00fc`\u00a9\u0010xDU\u000f{C\u0001\n\u00e3L\u00ce\u001f\u00b5\u008e\u0090\u00c8\u009a\u0014\u00b9:\u009d\u00b4^\u00908g\rQ\u00cb8\u00a1\u001b\u00a9\u0090\u0085Oz{\u00b8#t\u00e3\n(\u00c3d.\u0019\u00ea\u00ed{S\u001d\u00b6\u00b5\u0002\u00fb\u00ba8\u009c\f\rum#p\u00db\u000f\u00a1\u0083dJ\u00c9\u00b7\u00b8|\u00d0\f\u00db\u00b7v\u0018\u00d7\u008c=\u0005\u00b8?;#\u00dc\u00bc\u008c\u00d0\u00eb\u0019Q1\u00c6\u0091\u0088\u00bf\u00a6\u00fe\u00f5\u00de\u0018\u00d2A[\u0007\u00b5s\u00a7\u00aa\u00f1\u00b6E \u0018\u00ca\u00f4\u0006\f\u00b0&CHl\u0080\u00ae\u0018a\u00b9\u001c\u00df\u008av\r\u00a9\u00cdba\u0002\u00d1\u00fb\u0006\\\u0011\u00e2\n \u00df\u0097\u0019\u00b6 \u0099\u00f9\u00d5\u001dlIBD:\u009a\u009f\u00e7\u00df\u009e#\u009a\u00b1S\u00cf\u00a3\u0018+'qxo\u00c5\u0083\t\u0005B\u00af J\u008a\u0099\u0088\u001c\u00db\u0007 \u0097\u0083\u00b9G\u00aa\u0001#\u008a\u0097\u009du\u00cbj\u00d2\u0081:\u00a8\u00c0\t\u00ed\u00ca:\u00e2A\u0018\u00da\u00d0\f\u00c0t\fd4\u0089t\u00aeu\u00e1\u009f\u00c9\u0001\u0082\u00d0q\u00bc\u00cf\u0001E\u0088".length();
                        var14_11 = 16;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = WorldRenderer.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00bb\u0085]\u00be\u00ba\u00ce\u00bf:\u0095a\u007f\u00d1\u001b\u0000\u00cb;\u0011\u00a9\u00ea\u00af\u0097\u00c1\u00b0\u00aa\u0015V\u0092\u00a7\u0083T#\u00a0\u0010\u009ei7#\u00be\u00b7't\u00a0sT\u00ee\u00d7\u0087\u00f3\u0083";
                            var17_10 = "\u00bb\u0085]\u00be\u00ba\u00ce\u00bf:\u0095a\u007f\u00d1\u001b\u0000\u00cb;\u0011\u00a9\u00ea\u00af\u0097\u00c1\u00b0\u00aa\u0015V\u0092\u00a7\u0083T#\u00a0\u0010\u009ei7#\u00be\u00b7't\u00a0sT\u00ee\u00d7\u0087\u00f3\u0083".length();
                            var14_11 = 32;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = WorldRenderer.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                WorldRenderer.c = var18_7;
                WorldRenderer.d = new String[22];
                WorldRenderer.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[17];
                var3_17 = 0;
                var4_18 = "n\u0006\u00e8]\u00d6\u0001\u00b6\u00c0Gp\u0002\u00bb\u00d4\u0018\u00fc8\u00a3@\u0004\u0017\u0017\u00dd<`\u0091\u00f9\u00cb\u00b2\u0005{J\u0018K-\u00a4~\u0011\u0087@\u0006<H\u00dad\u00d1\u00c0\u00eel\u0000\u0095\\^\u0017b\u00c6\u00b8\u0088\u00ec\u00b3\u00ac\u0086\u00d8\u00a2\u00f0l\u00c3t?\u00de\u00ea-\u0080\u00af\u0000\u00ac\u00c7\bo\u001b\u00d9\u00c9J\u009ca\n\u00d1wU\u0081,\\cr\u009c\u0012\OBFSTR\t 7\u00a6\u00a6\u00cb\u00bf\u0001\u001a-\u00a1=.\u008c\u00b8\u001e\u0084y\u0001\u00ba\u00fdu\u00de";
                var5_19 = "n\u0006\u00e8]\u00d6\u0001\u00b6\u00c0Gp\u0002\u00bb\u00d4\u0018\u00fc8\u00a3@\u0004\u0017\u0017\u00dd<`\u0091\u00f9\u00cb\u00b2\u0005{J\u0018K-\u00a4~\u0011\u0087@\u0006<H\u00dad\u00d1\u00c0\u00eel\u0000\u0095\\^\u0017b\u00c6\u00b8\u0088\u00ec\u00b3\u00ac\u0086\u00d8\u00a2\u00f0l\u00c3t?\u00de\u00ea-\u0080\u00af\u0000\u00ac\u00c7\bo\u001b\u00d9\u00c9J\u009ca\n\u00d1wU\u0081,\\cr\u009c\u0012\OBFSTR\t 7\u00a6\u00a6\u00cb\u00bf\u0001\u001a-\u00a1=.\u008c\u00b8\u001e\u0084y\u0001\u00ba\u00fdu\u00de".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u001b\u009cS\u001c\u00ea\n\u00f3m\u0015i\u00ae5\u000f\u0007\u0003\"";
                    var5_19 = "\u001b\u009cS\u001c\u00ea\n\u00f3m\u0015i\u00ae5\u000f\u0007\u0003\"".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        WorldRenderer.f = var6_16;
        WorldRenderer.g = new Integer[17];
        917825129502897945L ^ var20;
        var30_24 = new KProperty[7];
        7607232739333282996L ^ var20;
        511249231718212601L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "fogModify", "getFogModify()Z", 0));
        200498723147366704L ^ var20;
        7730964027092039695L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "fogStart", "getFogStart()I", 0));
        195884289533805195L ^ var20;
        1927075348649044548L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "fogEnd", "getFogEnd()I", 0));
        2590597341311981404L ^ var20;
        8781985897703245481L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "fogColor", "getFogColor()Ljava/awt/Color;", 0));
        1529611768087166763L ^ var20;
        7581555976337274243L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "timeChanger", "getTimeChanger()Z", 0));
        4654860770119186716L ^ var20;
        2553646145444101106L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(WorldRenderer.class, "realTime", "getRealTime()Z", 0));
        2468035858760376222L ^ var20;
        6471202642852462030L ^ var20;
        1984011098588292094L ^ var20;
        var30_24[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(WorldRenderer.class, "ctimeVal", "getCtimeVal()I", 0));
        WorldRenderer.A = var30_24;
        WorldRenderer.Q = new WorldRenderer(var24_2);
        2722636237736467597L ^ var20;
        2570541198979527463L ^ var20;
        WorldRenderer.N = SettingFactory.R(WorldRenderer.Q, "fog-modify", true, null, null, 12, var26_3, null);
        5322393258541957264L ^ var20;
        2951817428655128350L ^ var20;
        5790155749604008370L ^ var20;
        WorldRenderer.O = SettingFactory.o(WorldRenderer.Q, "fog-start", 0, new IntRange(0, 256), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 8, null);
        2074520492772704496L ^ var20;
        1385974806508704000L ^ var20;
        1252389104783604303L ^ var20;
        1741331948143590519L ^ var20;
        8878919460594553210L ^ var20;
        WorldRenderer.v = SettingFactory.o(WorldRenderer.Q, "fog-end", 64, new IntRange(10, 256), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, c(), ()Ljava/lang/Boolean;)(), 8, null);
        6153459877190931838L ^ var20;
        1775955329423023327L ^ var20;
        WorldRenderer.P = SettingFactory.F(WorldRenderer.Q, "fog-color", new Color(11075839), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        8476208419281038618L ^ var20;
        2606610464826209648L ^ var20;
        WorldRenderer.X = SettingFactory.R(WorldRenderer.Q, "time-changer", false, null, null, 12, var26_3, null);
        586994587890456615L ^ var20;
        WorldRenderer.T = SettingFactory.R(WorldRenderer.Q, "real-time", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        7365779018516436565L ^ var20;
        7849979726039529586L ^ var20;
        5521356490951473927L ^ var20;
        8878919460594553210L ^ var20;
        WorldRenderer.n = SettingFactory.o(WorldRenderer.Q, "time", 21000, new IntRange(0, 23000), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 8, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x620B;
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
                throw new RuntimeException("su/catlean/WorldRenderer", exception);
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
            WorldRenderer.d[n11] = WorldRenderer.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WorldRenderer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x42CB;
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
                throw new RuntimeException("su/catlean/WorldRenderer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WorldRenderer.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WorldRenderer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WorldRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WorldRenderer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WorldRenderer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

