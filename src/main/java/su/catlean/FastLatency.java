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
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.EnumHolder70;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.EnumHolder137;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class FastLatency
extends ModuleBase {
    @NotNull
    public static final FastLatency K;
    static final KProperty[] U;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final ArrayDeque m;
    @NotNull
    private static final ReflectionUtil84 T;
    @NotNull
    private static final ReflectionUtil84 Q;
    @NotNull
    private static final ReflectionUtil84 x;
    private static long e;
    private static int r;
    private static final long b;
    private static final String[] c;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;
    private static final long o;

    private FastLatency(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x4B0039FCF4FCL;
        long cfr_ignored_0 = 0x3B5D39F7D777F005L ^ l11;
        super(l12, "fast-latency", CategoryRegistry.V(), null, 4, null);
    }

    private final int x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2079178E56B3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, U[0], (short)n11, n12)).intValue();
    }

    private final EnumHolder70 M(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x74C7A4B54F0DL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder70)((Object)d.k((short)n10, this, U[1], (short)n11, n12));
    }

    private final int w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x28DBB1CFF25BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, U[WatermarkWidget], (short)n11, n12)).intValue();
    }

    public final int A() {
        return r;
    }

    public final void r(int n10) {
        r = n10;
    }

    @Flow
    private final void J(PostTasksProcessEvent postTasksProcessEvent) {
        block16: {
            ReflectionUtil84 iv2;
            block18: {
                boolean bl2;
                long l10;
                long l11;
                block17: {
                    MinecraftClient minecraftClient;
                    String string;
                    long l12;
                    long l13;
                    long l14;
                    block15: {
                        long l15 = l11 = b ^ 0x2469C448DB54L;
                        long l16 = l15 ^ 0x63C432C30222L;
                        int n10 = (int)(l16 >>> 48);
                        int n11 = (int)(l16 << 16 >>> 48);
                        int n12 = (int)(l16 << 32 >>> 32);
                        l14 = l15 ^ 0x11A24693D36FL;
                        l10 = l15 ^ 0x499C83C7536FL;
                        l13 = l15 ^ 0x2FA2FCE4C713L;
                        l12 = l15 ^ 0x36E0FEF07F3AL;
                        string = "[I@64942607";
                        try {
                            try {
                                minecraftClient = Mc.H((short)n10, (short)n11, n12);
                                if (string == null) break block15;
                                if (minecraftClient.player == null) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            minecraftClient = Mc.H((short)n10, (short)n11, n12);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (minecraftClient.world == null) break block16;
                                    long cfr_ignored_0 = 0x39430967BF6AD324L ^ l11;
                                    bl2 = T.C(5000, l13);
                                    if (string == null) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl2) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            iv2 = Q;
                            if (string != null) {
                            }
                            break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = iv2.a(l14, this.x(l12));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl2) break block16;
                    long cfr_ignoredFixall = 0x14F093CAFAB7BAF7L ^ l11;
                    long cfr_ignored_2 = 0x2105EB18FAA86994L ^ l11;
                    VN0csc.G((Packet)new RequestCommandCompletionsC2SPacket(1337, "w "), l10);
                    e = System.currentTimeMillis();
                    iv2 = T;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            iv2.a();
        }
    }

    @Flow
    private final void S(ReceivePacket receivePacket) {
        block42: {
            int n10;
            ReflectionUtil84 iv2;
            block48: {
                long l10;
                block46: {
                    int n11;
                    String string;
                    long l11;
                    int n12;
                    int n13;
                    int n14;
                    long l12;
                    int n15;
                    long l13;
                    block47: {
                        long l14;
                        long l15;
                        block45: {
                            block44: {
                                int n16;
                                block43: {
                                    block41: {
                                        long l16 = l10 = b ^ 0xA2ABF963D82L;
                                        l15 = l16 ^ 0x1001236F3D04L;
                                        l13 = l16 ^ 0x59F81507A139L;
                                        long l17 = l16 ^ 0x4C1D36158052L;
                                        n15 = (int)(l17 >>> 48);
                                        l12 = l17 << 16 >>> 16;
                                        l14 = l16 ^ 0x3FE13D4D35B9L;
                                        long l18 = l16 ^ 0xEAC4EC540C1L;
                                        n14 = (int)(l18 >>> 32);
                                        n13 = (int)(l18 << 32 >>> 48);
                                        n12 = (int)(l18 << 48 >>> 48);
                                        l11 = l16 ^ 0x486A099AF402L;
                                        string = "[I@64942607";
                                        try {
                                            try {
                                                n11 = receivePacket.getPacket() instanceof CommandSuggestionsS2CPacket;
                                                if (string == null) break block41;
                                                if (n11 == 0) break block42;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            Packet<?> packet = receivePacket.getPacket();
                                            long cfr_ignoredFixall = 0x6FB8459D40C021F1L ^ l10;
                                            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundCommandSuggestionsPacket");
                                            n11 = ((CommandSuggestionsS2CPacket)packet).id();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                long cfr_ignored_2 = 0x52635A1D0D329802L ^ l10;
                                                n16 = 1337;
                                                if (string == null) break block43;
                                                if (n11 != n16) break block42;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            r = (int)RangesKt.coerceIn(System.currentTimeMillis() - e, new LongRange(0L, o));
                                            n11 = m.size();
                                            if (string == null) break block44;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        long cfr_ignored_3 = 0x38B850A16EDA4585L ^ l10;
                                        n16 = 20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (n11 >= n16) {
                                        m.removeFirst();
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                m.add(r);
                                float f10 = (float)r - (float)CollectionsKt.averageOfInt(m) * 1.15f;
                                n11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                            }
                            try {
                                try {
                                    if (string == null) break block45;
                                    if (n11 <= 0) break block46;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n11 = m.size();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (string == null) break block47;
                                    long cfr_ignored_4 = 0x38B850A16EDA4585L ^ l10;
                                    if (n11 < 20) break block46;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                iv2 = x;
                                n10 = this.w(l15);
                                if (string != null) {
                                }
                                break block48;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n11 = iv2.a(l14, n10) ? 1 : 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    if (n11 != 0) {
                        ModuleBase k92;
                        String string2;
                        block53: {
                            EnumHolder70 hz2;
                            EnumHolder70 hz3;
                            block51: {
                                block52: {
                                    ModuleBase k93;
                                    block49: {
                                        long cfr_ignored_5 = 0x51183B5448AB4C68L ^ l10;
                                        Object[] objectArray = new Object[]{(int)CollectionsKt.averageOfInt(m), r};
                                        string2 = ItemUtil07.r(this, "spike", objectArray, false, 4, l13, null);
                                        try {
                                            block50: {
                                                try {
                                                    try {
                                                        try {
                                                            k93 = this;
                                                            if (string == null) break block49;
                                                            if (k93.M((char)n15, l12) == EnumHolder70.BOTH) break block50;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        hz3 = this.M((char)n15, l12);
                                                        hz2 = EnumHolder70.NOTIFICATION;
                                                        if (string == null) break block51;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (hz3 != hz2) break block52;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            k93 = this;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    long cfr_ignored_6 = 0x899C5853F14557AL ^ l10;
                                    ItemUtil07.i(k93, string2, EnumHolder137.WARNING, 0, null, 12, l11, null);
                                }
                                try {
                                    k92 = this;
                                    if (string == null) break block53;
                                    hz3 = ((FastLatency)k92).M((char)n15, l12);
                                    hz2 = EnumHolder70.BOTH;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                block54: {
                                    try {
                                        try {
                                            if (hz3 == hz2) break block54;
                                            k92 = this;
                                            if (string == null) break block53;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (super.M((char)n15, l12) != EnumHolder70.CHAT) break block46;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                k92 = this;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        ItemUtil07.F(k92, n14, n13, string2, false, WatermarkWidget, null, n12);
                    }
                }
                iv2 = T;
                long cfr_ignored_7 = 0x10D29750B4C656E0L ^ l10;
                n10 = 5000;
            }
            iv2.H(n10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            FastLatency.b = KeyCombiner.a(5571783161537875871L, 4583450596071187594L, MethodHandles.lookup().lookupClass()).a(59927002997504L);
                            EnumHolder135 = var25 = FastLatency.b ^ 88176474401424L;
                            Proxy = EnumHolder135 ^ 85683500533008L;
                            var27Fixall = Proxy >>> 16;
                            var29_2 = (int)(Proxy << 48 >>> 48);
                            var30_3 = EnumHolder135 ^ 48713288101721L;
                            var32_4 = EnumHolder135 ^ 62706237302380L;
                            FastLatency.g = new HashMap<K, V>(13);
                            var16_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var25 >>> 56);
                            for (var17_6 = 1; var17_6 < 8; ++var17_6) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var17_6] = (byte)(var25 << var17_6 * 8 >>> 56);
                            }
                            var16_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var23_7 = new String[13];
                            var21_8 = 0;
                            var20_9 = "\u0017\u0012\u0084\u00f52>:*\u0088j\u00fd\u0085\u00a0\u0087t\u0019\u00fa6\u00f6\u00dd\u0007\"\u00ec\u00a1;\u00c6p\u00f9\u0089\u00efK\u00b4\u0010\u00e5\u00d4\u008f]n\u00cccE\u00c0\u00ce\f\u0085\u00cf\u00b6K\u00c2 \u00b7\u00f4\u00f6\u00d0\u008d\u00b7\u00bd\u00a3\u00e33Y%\u0007\u00e7\u0083\u007f\u00bf\u00ad\u0083\u00c2%\u00cd\u00a1\u0012\u0097\u00c8\u00cd\t\r\u008ff\u00f0\u0010~ \u0011\u00b1\u00ab\u00eb\u0010\u00d1Q\u000f4\u00ca\u0094l\u00ed\u00ff\u0010\u00a9\u00d4\u0084\u00c92\u007f\u00ed\u00aeV\u00f6\u00ac5X\u0081[O\u00b0\u0099\u00ecg}\u00d4\u00f9\u00aa\u0010\u00ec\u00d7\u0081>?\u00b4wJ\u00e5\u0005eD\u0087\u00f3P\u00c4)\u001a<\u00f0Y\u00bb \u00ec\\\u008d\u0084l\u00b02\u00aa<\u0094\u0092\u0081E\u00e7\u00ea\u0003\u00a4\u00e2:m\u009d\u00a5{'\u00d8m\u0019<H\OBFSTR\u00fd1\u00f2k\u00a6\u00e3&a\u0003\u00a2\u00b8\u00ffY\u00b9\u0092\u0016\u00efkH\u00a17\u00ab\u00c9R\u00f3}\u00e1\u00ac\u0082\u0099@/G\u00adZ\u0007\u0011\u00927c$\u00da\u00a9\u0093\u0097\u00bf\u00e9?xr\u00ca\u00d1\u00c2\u008bY\u00afw\u0087\u00c5{\u00a3p\u00d5Q\u0011\u0003?W\u00124@>\u001f\u0093\u00f7\u00c1\u007f\u00f8B!<$9\u00bc\u00c3\u00be\u00a20\u00a7r[1\u000b\u0003_m\u00ae\u00af\u00ff\u0096\u00c8?\b`\u00b5m\u00a3\u00f4Um}\u00f9\u00a1y@\u00d3me\fM\u00f5\u00db\u0006_z,\u00fb\u0018kJ\u008a\u0089R\u00be\u001bv\u00ec\u0007\u0091\u0096\u00e2\u00cf\u0092\u00b6\u001e\u00cdo=\u001b\u00bc\u00d5\u0088\u00d8\u00aaY\u0087;\u000f\u00f6w\u00cfID\u00f4\u00e3W\u00b67\u00b1\u0088zUP\u00f0\u000bC\u00b9\u00b2\u00bc ^\u00ebx\u00c1)hA\u0010o\u0099\u00eb\u00b5\u00b1\u008f\u0093e)w\u00b3\u0006\u008d\u000e\u00e9\u008e\u009b[>\u00c4\u0098\u00b5\u00f85 \u00e7\u001e\u00ae\u00b9BT\u001e\u00f9\u00fd\u00fc,\u00ad\u0083\u0089\u00b2\u00f9\u00f6\f\u00be\u009e\u0088\u0089\u00f0\u008f\u0000]gF\u00ed\u00c6R\u00e8\u0018\u00c3\u00cd\u0098\u00f7/\u00fe\u00ee^\\\u0081\u00fa_F\u00e5]\"'\u00a2&\u00e1[S\u00a7;(\u00e3\u0018'\"\u0086z)\u00bf\u00e3\u001a\\\u0006\u0007\u0094{]X\u00cd5f\u00f2\u009eX\u00f8\u00dd>\u00fc\u0004\u00e6`f\u0007\u00c9w\u00c2\AutoTrader~\u008e\u00fb";
                            var22_10 = "\u0017\u0012\u0084\u00f52>:*\u0088j\u00fd\u0085\u00a0\u0087t\u0019\u00fa6\u00f6\u00dd\u0007\"\u00ec\u00a1;\u00c6p\u00f9\u0089\u00efK\u00b4\u0010\u00e5\u00d4\u008f]n\u00cccE\u00c0\u00ce\f\u0085\u00cf\u00b6K\u00c2 \u00b7\u00f4\u00f6\u00d0\u008d\u00b7\u00bd\u00a3\u00e33Y%\u0007\u00e7\u0083\u007f\u00bf\u00ad\u0083\u00c2%\u00cd\u00a1\u0012\u0097\u00c8\u00cd\t\r\u008ff\u00f0\u0010~ \u0011\u00b1\u00ab\u00eb\u0010\u00d1Q\u000f4\u00ca\u0094l\u00ed\u00ff\u0010\u00a9\u00d4\u0084\u00c92\u007f\u00ed\u00aeV\u00f6\u00ac5X\u0081[O\u00b0\u0099\u00ecg}\u00d4\u00f9\u00aa\u0010\u00ec\u00d7\u0081>?\u00b4wJ\u00e5\u0005eD\u0087\u00f3P\u00c4)\u001a<\u00f0Y\u00bb \u00ec\\\u008d\u0084l\u00b02\u00aa<\u0094\u0092\u0081E\u00e7\u00ea\u0003\u00a4\u00e2:m\u009d\u00a5{'\u00d8m\u0019<H\OBFSTR\u00fd1\u00f2k\u00a6\u00e3&a\u0003\u00a2\u00b8\u00ffY\u00b9\u0092\u0016\u00efkH\u00a17\u00ab\u00c9R\u00f3}\u00e1\u00ac\u0082\u0099@/G\u00adZ\u0007\u0011\u00927c$\u00da\u00a9\u0093\u0097\u00bf\u00e9?xr\u00ca\u00d1\u00c2\u008bY\u00afw\u0087\u00c5{\u00a3p\u00d5Q\u0011\u0003?W\u00124@>\u001f\u0093\u00f7\u00c1\u007f\u00f8B!<$9\u00bc\u00c3\u00be\u00a20\u00a7r[1\u000b\u0003_m\u00ae\u00af\u00ff\u0096\u00c8?\b`\u00b5m\u00a3\u00f4Um}\u00f9\u00a1y@\u00d3me\fM\u00f5\u00db\u0006_z,\u00fb\u0018kJ\u008a\u0089R\u00be\u001bv\u00ec\u0007\u0091\u0096\u00e2\u00cf\u0092\u00b6\u001e\u00cdo=\u001b\u00bc\u00d5\u0088\u00d8\u00aaY\u0087;\u000f\u00f6w\u00cfID\u00f4\u00e3W\u00b67\u00b1\u0088zUP\u00f0\u000bC\u00b9\u00b2\u00bc ^\u00ebx\u00c1)hA\u0010o\u0099\u00eb\u00b5\u00b1\u008f\u0093e)w\u00b3\u0006\u008d\u000e\u00e9\u008e\u009b[>\u00c4\u0098\u00b5\u00f85 \u00e7\u001e\u00ae\u00b9BT\u001e\u00f9\u00fd\u00fc,\u00ad\u0083\u0089\u00b2\u00f9\u00f6\f\u00be\u009e\u0088\u0089\u00f0\u008f\u0000]gF\u00ed\u00c6R\u00e8\u0018\u00c3\u00cd\u0098\u00f7/\u00fe\u00ee^\\\u0081\u00fa_F\u00e5]\"'\u00a2&\u00e1[S\u00a7;(\u00e3\u0018'\"\u0086z)\u00bf\u00e3\u001a\\\u0006\u0007\u0094{]X\u00cd5f\u00f2\u009eX\u00f8\u00dd>\u00fc\u0004\u00e6`f\u0007\u00c9w\u00c2\AutoTrader~\u008e\u00fb".length();
                            var19_11 = 32;
                            var18_12 = -1;
lbl27:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var18_12;
                                EnumHolder137 = var20_9.substring(EnumHolder136, EnumHolder136 + var19_11);
                                ReflectionUtil157 = -1;
                                break block20;
                                break;
                            }
lbl32:
                            // 1 sources

                            while (true) {
                                var23_7[var21_8++] = FastLatency.b(var24_13).intern();
                                if ((var18_12 += var19_11) < var22_10) {
                                    var19_11 = var20_9.charAt(var18_12);
                                    ** continue;
                                }
                                var20_9 = "\u00ccPd\u00cck7\u00db\u009b\u00b8\u00ce\u00b0T\u00d8\u000f\u0003\u00ceLW\"&T7\"N\u00d85\u009bd@\u00fcF\u001a\u0010\u00f7\u00b4B\u00eb\u00ef|\u0096Pb&$\u00a7*\u00e0\u0092,";
                                var22_10 = "\u00ccPd\u00cck7\u00db\u009b\u00b8\u00ce\u00b0T\u00d8\u000f\u0003\u00ceLW\"&T7\"N\u00d85\u009bd@\u00fcF\u001a\u0010\u00f7\u00b4B\u00eb\u00ef|\u0096Pb&$\u00a7*\u00e0\u0092,".length();
                                var19_11 = 32;
                                var18_12 = -1;
lbl41:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var18_12;
                                    EnumHolder137 = var20_9.substring(RenderUtil08, RenderUtil08 + var19_11);
                                    ReflectionUtil157 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl46:
                            // 1 sources

                            while (true) {
                                var23_7[var21_8++] = FastLatency.b(var24_13).intern();
                                if ((var18_12 += var19_11) < var22_10) {
                                    var19_11 = var20_9.charAt(var18_12);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_13 = var16_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                        switch (ReflectionUtil157) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl58:
                            // 1 sources

                            ** continue;
                        }
                    }
                    FastLatency.c = var23_7;
                    FastLatency.f = new String[13];
                    FastLatency.l = new HashMap<K, V>(13);
                    var5_14 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var25 >>> 56);
                    for (var6_15 = 1; var6_15 < 8; ++var6_15) {
                        v11 = v11;
                        v11[var6_15] = (byte)(var25 << var6_15 * 8 >>> 56);
                    }
                    var5_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var11_16 = new long[14];
                    var8_17 = 0;
                    var9_18 = "\u00fe\u00b6\u00b6\u00b7\u0001\u001c\u0006|\u00cd\u0019T\u00d2\u00c8\u00f8`@F\u00db\u00d8\u00d7\u00a6cK\u009b\bBJ\u0097\u00e1\u00f5\u00b3\u00e4\u00b3G\u00b1\u0094\u009c\u00b7q\u0092\u00aa\u0088\u00f4V2e\u0016\u00f4j\u00e0\u00b6\u00e94\u00d4\u00eex\u00fb\u00fc\u0005l\u0005\u009frY\nO\u00b7|]\u00c5sq\u009cG\u0083\u00a8\u008d\u0090\u0090U\u007f\t\u00a7}\u00f5\u0085\u00059\u00eb\u001e\u00a1\u00a6\u00d2\u0018\u0001\u00bd";
                    var10_19 = "\u00fe\u00b6\u00b6\u00b7\u0001\u001c\u0006|\u00cd\u0019T\u00d2\u00c8\u00f8`@F\u00db\u00d8\u00d7\u00a6cK\u009b\bBJ\u0097\u00e1\u00f5\u00b3\u00e4\u00b3G\u00b1\u0094\u009c\u00b7q\u0092\u00aa\u0088\u00f4V2e\u0016\u00f4j\u00e0\u00b6\u00e94\u00d4\u00eex\u00fb\u00fc\u0005l\u0005\u009frY\nO\u00b7|]\u00c5sq\u009cG\u0083\u00a8\u008d\u0090\u0090U\u007f\t\u00a7}\u00f5\u0085\u00059\u00eb\u001e\u00a1\u00a6\u00d2\u0018\u0001\u00bd".length();
                    var7_20 = 0;
                    while (true) {
                        var12_21 = var9_18.substring(var7_20, var7_20 += 8).getBytes("ISO-8859-1");
                        v12 = var11_16;
                        v13 = var8_17++;
                        v14 = ((long)var12_21[0] & 255L) << 56 | ((long)var12_21[1] & 255L) << 48 | ((long)var12_21[WatermarkWidget] & 255L) << 40 | ((long)var12_21[3] & 255L) << 32 | ((long)var12_21[4] & 255L) << 24 | ((long)var12_21[5] & 255L) << 16 | ((long)var12_21[6] & 255L) << 8 | (long)var12_21[7] & 255L;
                        v15 = -1;
                        break block22;
                        break;
                    }
lbl85:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var7_20 < var10_19) ** continue;
                        var9_18 = "\u00bcp\u0096\u0083A\u00a2\u00c5wcT\u0082,\u00ddSk\u0087";
                        var10_19 = "\u00bcp\u0096\u0083A\u00a2\u00c5wcT\u0082,\u00ddSk\u0087".length();
                        var7_20 = 0;
                        while (true) {
                            var12_21 = var9_18.substring(var7_20, var7_20 += 8).getBytes("ISO-8859-1");
                            v12 = var11_16;
                            v13 = var8_17++;
                            v14 = ((long)var12_21[0] & 255L) << 56 | ((long)var12_21[1] & 255L) << 48 | ((long)var12_21[WatermarkWidget] & 255L) << 40 | ((long)var12_21[3] & 255L) << 32 | ((long)var12_21[4] & 255L) << 24 | ((long)var12_21[5] & 255L) << 16 | ((long)var12_21[6] & 255L) << 8 | (long)var12_21[7] & 255L;
                            v15 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl98:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var7_20 < var10_19) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_22 = v14;
                var15_23 = var5_14.doFinal(new byte[]{(byte)(var13_22 >>> 56), (byte)(var13_22 >>> 48), (byte)(var13_22 >>> 40), (byte)(var13_22 >>> 32), (byte)(var13_22 >>> 24), (byte)(var13_22 >>> 16), (byte)(var13_22 >>> 8), (byte)var13_22});
                v16 = ((long)var15_23[0] & 255L) << 56 | ((long)var15_23[1] & 255L) << 48 | ((long)var15_23[WatermarkWidget] & 255L) << 40 | ((long)var15_23[3] & 255L) << 32 | ((long)var15_23[4] & 255L) << 24 | ((long)var15_23[5] & 255L) << 16 | ((long)var15_23[6] & 255L) << 8 | (long)var15_23[7] & 255L;
                switch (v15) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl111:
                    // 1 sources

                    ** continue;
                }
            }
            FastLatency.i = var11_16;
            FastLatency.k = new Integer[14];
            var0_24 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var25 >>> 56);
            for (var1_25 = 1; var1_25 < 8; ++var1_25) {
                v19 = v19;
                v19[var1_25] = (byte)(var25 << var1_25 * 8 >>> 56);
            }
            break block24;
lbl125:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_24.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var2_26 = 660696222292938753L;
        var4_27 = var0_24.doFinal(new byte[]{(byte)(var2_26 >>> 56), (byte)(var2_26 >>> 48), (byte)(var2_26 >>> 40), (byte)(var2_26 >>> 32), (byte)(var2_26 >>> 24), (byte)(var2_26 >>> 16), (byte)(var2_26 >>> 8), (byte)var2_26});
        ** while (true)
        FastLatency.o = ((long)var4_27[0] & 255L) << 56 | ((long)var4_27[1] & 255L) << 48 | ((long)var4_27[WatermarkWidget] & 255L) << 40 | ((long)var4_27[3] & 255L) << 32 | ((long)var4_27[4] & 255L) << 24 | ((long)var4_27[5] & 255L) << 16 | ((long)var4_27[6] & 255L) << 8 | (long)var4_27[7] & 255L;
        var34_28 = new KProperty[3];
        4087218785710786047L ^ var25;
        358031745452764086L ^ var25;
        var34_28[0] = Reflection.property1(new PropertyReference1Impl(FastLatency.class, "delay", "getDelay()I", 0));
        6309140362619466972L ^ var25;
        54160573987825161L ^ var25;
        var34_28[1] = Reflection.property1(new PropertyReference1Impl(FastLatency.class, "spikeDetector", "getSpikeDetector()Lsu/catlean/EnumHolder70;", 0));
        1315466905925488136L ^ var25;
        228908058962485761L ^ var25;
        var34_28[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(FastLatency.class, "messageDelay", "getMessageDelay()I", 0));
        FastLatency.U = var34_28;
        FastLatency.K = new FastLatency(var27Fixall, (char)var29_2);
        3685582626738612063L ^ var25;
        7209670735165647067L ^ var25;
        9095055673469428753L ^ var25;
        6729806863234857791L ^ var25;
        FastLatency.n = SettingFactory.o(FastLatency.K, "delay", 80, new IntRange(0, 1000), var30_3, null, null, 24, null);
        2123374786241531012L ^ var25;
        8817094060685041626L ^ var25;
        FastLatency.d = SettingFactory.M((ModuleApi)FastLatency.K, "spike-detector", EnumHolder70.CHAT, null, null, 12, null, var32_4);
        6132879508626700986L ^ var25;
        1524861578802093701L ^ var25;
        8096463515387779777L ^ var25;
        2462379839395433450L ^ var25;
        FastLatency.v = SettingFactory.o(FastLatency.K, "message-delay", 500, new IntRange(0, 10000), var30_3, null, null, 24, null);
        4706705060814617602L ^ var25;
        FastLatency.m = new ArrayDeque<E>(20);
        FastLatency.T = new ReflectionUtil84();
        FastLatency.Q = new ReflectionUtil84();
        FastLatency.x = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x57DE;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/FastLatency", exception);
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
            FastLatency.f[n11] = FastLatency.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FastLatency.a(n10, l10);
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
            throw new RuntimeException("su/catlean/FastLatency" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6F45;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/FastLatency", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FastLatency.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FastLatency.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FastLatency" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FastLatency.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FastLatency.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

