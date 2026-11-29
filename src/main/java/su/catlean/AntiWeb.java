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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CobwebBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.CobWebEvent;
import su.catlean.api.event.events.player.CollisionEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder130;
import su.catlean.ReflectionUtil165;
import su.catlean.AcGb7;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AntiWeb
extends ModuleBase {
    @NotNull
    public static final AntiWeb R;
    static final KProperty[] x;
    @NotNull
    private static final LambdaFn41 U;
    @NotNull
    private static final LambdaFn33 v;
    @NotNull
    private static final LambdaFn33 q;
    @NotNull
    private static final BooleanSetting z;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AntiWeb(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x459015FF6A2L;
        long cfr_ignored_0 = 0x6BCFAA8A26F8A399L ^ l10;
        super(l11, "anti-web", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder130 u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7CAAFB0FAC84L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder130)((Object)U.k((short)n10, this, x[0], (short)n11, n12));
    }

    private final void F(EnumHolder130 ul2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5A6BD1086B9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        U.P(this, n10, x[0], (short)n11, (Object)ul2, (short)n12);
    }

    private final float c(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x386662EE1216L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n11, this, x[1], (short)n12, n13)).floatValue();
    }

    private final void o(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x4054BA22CED0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        v.P(this, n10, x[1], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x363AEC7F79FEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)q.k((short)n10, this, x[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final void F(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x3A716CE491C0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        q.P(this, n10, x[WatermarkWidget], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3261A2925454L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, x[3], (short)n11, n12);
    }

    private final void w(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3FAFD2C4A6CCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        z.P(this, n10, x[3], (short)n11, bl2, (short)n12);
    }

    @Flow
    public final void A(@Nullable PlayerUpdateEvent e10) {
        block16: {
            EnumHolder130 ul2;
            EnumHolder130 ul3;
            int n10;
            long l10;
            int n11;
            int n12;
            int n13;
            long l11;
            long l12;
            long l13;
            block17: {
                long l14;
                block18: {
                    long l15 = l13 = b ^ 0xF5EFC2FD70EL;
                    l12 = l15 ^ 0xB943D665C2DL;
                    l11 = l15 ^ 0x11DBD880BC5CL;
                    long l16 = l15 ^ 0x3349527DCC8FL;
                    n13 = (int)(l16 >>> 48);
                    n12 = (int)(l16 << 16 >>> 48);
                    n11 = (int)(l16 << 32 >>> 32);
                    l10 = l15 ^ 0xBD1CC0641F0L;
                    l14 = l15 ^ 0x41042A168957L;
                    long l17 = l15 ^ 0x5C8B3F737C5L;
                    int n14 = (int)(l17 >>> 32);
                    int n15 = (int)(l17 << 32 >>> 48);
                    int n16 = (int)(l17 << 48 >>> 48);
                    long l18 = l15 ^ 0x67E69A3D8673L;
                    n10 = 0;
                    try {
                        try {
                            try {
                                try {
                                    if (!AcGb7.s.M((PlayerEntity)Mc.f(l11), l18)) break block16;
                                    ul3 = this.u(l14);
                                    ul2 = EnumHolder130.TIMER;
                                    if (n10 != 0) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (ul3 != ul2) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).player;
                            Intrinsics.checkNotNull(clientPlayerEntity);
                            if (clientPlayerEntity.isOnGround()) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil165.E.a(this.c(n14, (char)n15, (short)n16));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                ul3 = this.u(l14);
                ul2 = EnumHolder130.FLY;
            }
            if (ul3 == ul2) {
                boolean bl2;
                block19: {
                    block20: {
                        long cfr_ignored_0 = 0x6F38E56BE8355F37L ^ l13;
                        double[] dArray = MovementEngine.H(MovementEngine.v, this.S(l12), false, 0.0f, 0.0f, 0.0f, 30, l10, null);
                        try {
                            try {
                                Mc.f(l11).setVelocity(dArray[0], 0.0, dArray[1]);
                                bl2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.jumpKey.isPressed();
                                if (n10 != 0) break block19;
                                if (!bl2) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.f(l11).setVelocity(Mc.f(l11).getVelocity().add(0.0, (double)this.S(l12), 0.0));
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.sneakKey.isPressed();
                }
                try {
                    if (bl2) {
                        Mc.f(l11).setVelocity(Mc.f(l11).getVelocity().add(0.0, -((double)this.S(l12)), 0.0));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    @Flow
    public final void t(@NotNull CollisionEvent e10) {
        int n10;
        long l10;
        block7: {
            l10 = b ^ 0x3675373ED9BDL;
            long l11 = l10 ^ 0x782FE10787E4L;
            Intrinsics.checkNotNullParameter(e10, "e");
            n10 = 0;
            try {
                try {
                    if (!(e10.getState().getBlock() instanceof CobwebBlock) || this.u(l11) != EnumHolder130.SOLID) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                BlockState blockState = Blocks.DIRT.getDefaultState();
                long cfr_ignored_0 = 0x69CC16D5F2C7DBDL ^ l10;
                Intrinsics.checkNotNullExpressionValue(blockState, "defaultBlockState(...)");
                e10.setState(blockState);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (n10 != 0) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-5635742171971685774L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void x(@NotNull CobWebEvent e10) {
        int n10;
        long l10;
        block12: {
            CobWebEvent cobWebEvent;
            long l11;
            block13: {
                AntiWeb ku2;
                long l12;
                block11: {
                    long l13 = l10 = b ^ 0x6BDF66C794E9L;
                    l12 = l13 ^ 0x6B4EE9633260L;
                    l11 = l13 ^ 0x13907EB0C708L;
                    long l14 = l13 ^ 0x2585B0FECAB0L;
                    Intrinsics.checkNotNullParameter(e10, "e");
                    n10 = 0;
                    try {
                        try {
                            try {
                                ku2 = this;
                                if (n10 != 0) break block11;
                                if (ku2.u(l14) != EnumHolder130.IGNORE) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            cobWebEvent = e10;
                            if (n10 != 0) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        cobWebEvent.setCancelled(true);
                        ku2 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!ku2.V(l12)) break block12;
                    cobWebEvent = e10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            VN0csc.n(arg_0 -> AntiWeb.q(cobWebEvent, arg_0), l11);
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (int)(++n10), (long)-244786293120659020L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean k() {
        boolean bl2;
        long l10 = b ^ 0x4F5D868FFB57L;
        long l11 = l10 ^ 0x10750B6A50EL;
        try {
            bl2 = R.u(l11) == EnumHolder130.TIMER;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean T() {
        boolean bl2;
        long l10 = b ^ 0x3C6960DD3A9DL;
        long l11 = l10 ^ 0x7233B6E464C4L;
        try {
            bl2 = R.u(l11) == EnumHolder130.FLY;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean h() {
        boolean bl2;
        long l10 = b ^ 0x7B3787BB6743L;
        long l11 = l10 ^ 0x356D5182391AL;
        try {
            bl2 = R.u(l11) == EnumHolder130.IGNORE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final Packet q(CobWebEvent cobWebEvent, int n10) {
        return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, cobWebEvent.getPos(), Direction.UP, n10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AntiWeb.b = KeyCombiner.a(-452773870724862629L, 7217444345606096819L, MethodHandles.lookup().lookupClass()).a(186514956219297L);
                        EnumHolder135 = var20 = AntiWeb.b ^ 136058111432382L;
                        var22Fixall = EnumHolder135 ^ 45324088802144L;
                        var24_2 = EnumHolder135 ^ 115663036192949L;
                        var26_3 = EnumHolder135 ^ 16496811074385L;
                        var28_4 = EnumHolder135 ^ 100068977303366L;
                        AntiWeb.e = new HashMap<K, V>(13);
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
                        var18_7 = new String[14];
                        var16_8 = 0;
                        var15_9 = "\u00f7B\u00ef\u0012\u00b1\u0082\u008b\u00e2E\u00a9\u008a>\u008b\u000b\u00e7W8\u009a\u00ec\u00f2\u00e1\u00f7\u0092\u008f\u00c99\u0085x,\u00d9\u000f7\u00deS^\u0011\u00c6%\u00c9\u0001\u000f8\u00cb\u0085\u0017\u00a1\u000bf\u00f1E\u00da\u001c\u00a9\u0095j\u00b0\u00f4<\u001d\u008c\u00a0\u00982\u00fe\u00c3\u00ed\u00cf\u00b7\u0019\u00c6d\u00a1 \u0010B\u0012\u00e1;\u00fc\u00ea\u00be\u00e4\u00a2\u0003H\b\u0098\u00dc\u008b\u00f2\u0010\u00e4\u00d0\u00f9\u00959$\u001e\u00ef\u0093\u009a\u000f\u0096~\u001c\u00ed\u00c0\u0018Ln\u00b5\u00f2E^\u0088\u00a7`\u00c3N\u00bek\f:\u001e\u00a4\u00ba\u00a4yTp\u00c1\u0093 \u0016\u00da\u00f6\u001f\u00d7<\u00b3\u009e\u00ed\u0013\u00a8\u00ab\u00a6k\u00e0F\u0090\u0005\u00ab\u00a6\u009c;\u0011\u00df\u0099+6\u0084\u00c8X\u00de\u00b4 \u00a5>[\u00d3c\u001d\u000b\u00f1e\u00c8vr>\u00a0\r\u00aeS\u0006\u0089x\u00c4\u00d4\u00a3M\u0019.M\u00e7\u00e6S\u009d\u0017\u0010\u00e7\u00dc\u00cc[\u0092s\u00ce\u0003\u0094$(\u00a6vO\u00fe.(\u009b\u0003\u0089D\u00e9F)\u00d0\u001b\u00f7\u00e9=\u00c0u\u00df\u00f3\u00d4!\u00b1\u00f1\u0088\u0098\u009a\u001cz.N]\u00fd,\u00f8\u001a\u00ebh\u00b52\u00f8\u009c0J\u0010\u000e8\u00d34\u0086)\u00c0\u00d2\u0000\t\u00de3\u00d3\u0095l\u00b3\u0010\u00e9UWZ\u00c2=\u00a55y\u00a4\u00e8y{\u0004[\u00ca\u0018\u00a2\u00b1{\u008a\u00bd\u00bb\u00e5)Rx\u000eG\u00ca\b\u00a9\u00d0\u00d5W\u00fadP\u0015\u00ec\u00b8";
                        var17_10 = "\u00f7B\u00ef\u0012\u00b1\u0082\u008b\u00e2E\u00a9\u008a>\u008b\u000b\u00e7W8\u009a\u00ec\u00f2\u00e1\u00f7\u0092\u008f\u00c99\u0085x,\u00d9\u000f7\u00deS^\u0011\u00c6%\u00c9\u0001\u000f8\u00cb\u0085\u0017\u00a1\u000bf\u00f1E\u00da\u001c\u00a9\u0095j\u00b0\u00f4<\u001d\u008c\u00a0\u00982\u00fe\u00c3\u00ed\u00cf\u00b7\u0019\u00c6d\u00a1 \u0010B\u0012\u00e1;\u00fc\u00ea\u00be\u00e4\u00a2\u0003H\b\u0098\u00dc\u008b\u00f2\u0010\u00e4\u00d0\u00f9\u00959$\u001e\u00ef\u0093\u009a\u000f\u0096~\u001c\u00ed\u00c0\u0018Ln\u00b5\u00f2E^\u0088\u00a7`\u00c3N\u00bek\f:\u001e\u00a4\u00ba\u00a4yTp\u00c1\u0093 \u0016\u00da\u00f6\u001f\u00d7<\u00b3\u009e\u00ed\u0013\u00a8\u00ab\u00a6k\u00e0F\u0090\u0005\u00ab\u00a6\u009c;\u0011\u00df\u0099+6\u0084\u00c8X\u00de\u00b4 \u00a5>[\u00d3c\u001d\u000b\u00f1e\u00c8vr>\u00a0\r\u00aeS\u0006\u0089x\u00c4\u00d4\u00a3M\u0019.M\u00e7\u00e6S\u009d\u0017\u0010\u00e7\u00dc\u00cc[\u0092s\u00ce\u0003\u0094$(\u00a6vO\u00fe.(\u009b\u0003\u0089D\u00e9F)\u00d0\u001b\u00f7\u00e9=\u00c0u\u00df\u00f3\u00d4!\u00b1\u00f1\u0088\u0098\u009a\u001cz.N]\u00fd,\u00f8\u001a\u00ebh\u00b52\u00f8\u009c0J\u0010\u000e8\u00d34\u0086)\u00c0\u00d2\u0000\t\u00de3\u00d3\u0095l\u00b3\u0010\u00e9UWZ\u00c2=\u00a55y\u00a4\u00e8y{\u0004[\u00ca\u0018\u00a2\u00b1{\u008a\u00bd\u00bb\u00e5)Rx\u000eG\u00ca\b\u00a9\u00d0\u00d5W\u00fadP\u0015\u00ec\u00b8".length();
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
                            var18_7[var16_8++] = AntiWeb.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u008e\u00f4\u009adt\u0088\u00f8\u0090h\u00e0\u00a1?\u00cf\u0019\u00cbu\u0010UMYp\u00e5 b\u009e4.\u00cbwi\u00e9k\u000b";
                            var17_10 = "\u008e\u00f4\u009adt\u0088\u00f8\u0090h\u00e0\u00a1?\u00cf\u0019\u00cbu\u0010UMYp\u00e5 b\u009e4.\u00cbwi\u00e9k\u000b".length();
                            var14_11 = 16;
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
                            var18_7[var16_8++] = AntiWeb.b(var19_13).intern();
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
                AntiWeb.c = var18_7;
                AntiWeb.d = new String[14];
                AntiWeb.i = new HashMap<K, V>(13);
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
                var6_16 = new long[4];
                var3_17 = 0;
                var4_18 = "9\u00ba\u00b6\u00ba'P$\u00c4\u00a0\u009c\u00e6c\u00e3\u001c\u00aa\u00f7";
                var5_19 = "9\u00ba\u00b6\u00ba'P$\u00c4\u00a0\u009c\u00e6c\u00e3\u001c\u00aa\u00f7".length();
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
                    var4_18 = "l\u00b7\u0093Y\u0012\u0010\u0019\u009b\u0004\u00e5\u00da\u00da\u00fd\r\u00b7\u001f";
                    var5_19 = "l\u00b7\u0093Y\u0012\u0010\u0019\u009b\u0004\u00e5\u00da\u00da\u00fd\r\u00b7\u001f".length();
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
        AntiWeb.f = var6_16;
        AntiWeb.g = new Integer[4];
        var30_24 = new KProperty[4];
        4946666582906401985L ^ var20;
        5155833103986884096L ^ var20;
        var30_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiWeb.class, "mode", "getMode()Lsu/catlean/EnumHolder130;", 0));
        6610057281427239371L ^ var20;
        6666308328474711247L ^ var20;
        var30_24[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiWeb.class, "timer", "getTimer()F", 0));
        3088829909936092930L ^ var20;
        6822733324675563175L ^ var20;
        var30_24[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiWeb.class, "speed", "getSpeed()F", 0));
        8900390098689068590L ^ var20;
        2405695420759712629L ^ var20;
        var30_24[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiWeb.class, "grim", "getGrim()Z", 0));
        AntiWeb.x = var30_24;
        AntiWeb.R = new AntiWeb(var22Fixall);
        2652778433343958231L ^ var20;
        4374450352668960370L ^ var20;
        AntiWeb.U = SettingFactory.M((ModuleApi)AntiWeb.R, "mode", EnumHolder130.SOLID, null, null, 12, null, var24_2);
        158085170199714531L ^ var20;
        7750654761627368093L ^ var20;
        AntiWeb.v = SettingFactory.g(AntiWeb.R, "timer", 20.0f, RangesKt.rangeTo(1.0f, 50.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        1128989663916574072L ^ var20;
        1997014005027397143L ^ var20;
        AntiWeb.q = SettingFactory.g(AntiWeb.R, "speed", 0.3f, RangesKt.rangeTo(0.0f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        4260083812876910559L ^ var20;
        AntiWeb.z = SettingFactory.R(AntiWeb.R, "grim", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6491;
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
                throw new RuntimeException("su/catlean/AntiWeb", exception);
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
            AntiWeb.d[n11] = AntiWeb.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiWeb.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1A94;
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
                throw new RuntimeException("su/catlean/AntiWeb", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiWeb.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiWeb.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiWeb.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiWeb.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

