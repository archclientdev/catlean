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
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.GuiUtil21;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;

public final class MessageAppend
extends ModuleBase {
    @NotNull
    public static final MessageAppend I;
    static final /* synthetic */ KProperty[] q;
    @NotNull
    private static final LambdaFn37 C;
    @NotNull
    private static final LambdaFn37 T;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final String[] t;
    @Nullable
    private static String M;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map k;

    private MessageAppend(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2B22E18CCF5CL;
        long cfr_ignored_0 = 0x73F61BD44F1865F1L ^ l10;
        super(l11, "message-append", CategoryRegistry.V(), null, 4, null);
    }

    private final String R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x69C91F0362F0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)C.k((short)n10, this, q[0], (short)n11, n12);
    }

    private final String L(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x2C3B35E0D9F7L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (String)T.k((short)n12, this, q[1], (short)n13, n14);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x53B567A12669L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, q[WatermarkWidget], (short)n11, n12);
    }

    @NotNull
    public final String[] V() {
        return t;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void q(SendPacket sendPacket) {
        Object object;
        String string;
        String string2;
        String string3;
        String string4;
        long l10;
        block63: {
            block62: {
                Object object2;
                block61: {
                    int n10;
                    String string5;
                    CallSite callSite;
                    int n11;
                    int n12;
                    long l11;
                    long l12;
                    block59: {
                        int n13;
                        block60: {
                            int n14;
                            long l13;
                            block57: {
                                block58: {
                                    block56: {
                                        block51: {
                                            block52: {
                                                block54: {
                                                    block49: {
                                                        block50: {
                                                            block48: {
                                                                block46: {
                                                                    block47: {
                                                                        Packet<?> packet;
                                                                        block45: {
                                                                            MinecraftClient minecraftClient;
                                                                            block44: {
                                                                                long l14 = l13 = b ^ 0x336DBB770226L;
                                                                                l10 = l14 ^ 0x769A7622A43EL;
                                                                                l12 = l14 ^ 0x5228F1E0D692L;
                                                                                l11 = l14 ^ 0x68548942920BL;
                                                                                long l15 = l14 ^ 0x5408FCDFD4EDL;
                                                                                int n15 = (int)(l15 >>> 48);
                                                                                int n16 = (int)(l15 << 16 >>> 48);
                                                                                int n17 = (int)(l15 << 32 >>> 32);
                                                                                long l16 = l14 ^ 0x2DA6A3A1290CL;
                                                                                n12 = (int)(l16 >>> 32);
                                                                                n11 = (int)(l16 << 32 >>> 32);
                                                                                callSite = ReflectionInterop.a("A", (long)-6404365881651759538L, (long)l13);
                                                                                try {
                                                                                    try {
                                                                                        minecraftClient = Mc.H((short)n15, (short)n16, n17);
                                                                                        if (callSite != null) break block44;
                                                                                        if (minecraftClient.player == null) return;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    minecraftClient = Mc.H((short)n15, (short)n16, n17);
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (minecraftClient.world == null) {
                                                                                    return;
                                                                                }
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    packet = sendPacket.getPacket();
                                                                                    if (callSite != null) break block45;
                                                                                    if (!(packet instanceof ChatMessageC2SPacket)) return;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                packet = sendPacket.getPacket();
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        String string6 = ((ChatMessageC2SPacket)packet).chatMessage;
                                                                        long cfr_ignored_0 = 0x5EFC0F7F1BD4505CL ^ l13;
                                                                        Intrinsics.checkNotNullExpressionValue(string6, "message");
                                                                        string5 = string6;
                                                                        try {
                                                                            n14 = Intrinsics.areEqual(string5, M);
                                                                            if (callSite != null) break block46;
                                                                            if (n14 == 0) break block47;
                                                                            return;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    n14 = Intrinsics.areEqual(Mc.f(l10).getMainHandStack().getItem(), Items.FILLED_MAP);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite != null) break block48;
                                                                        if (n14 != 0) return;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    n14 = Intrinsics.areEqual(Mc.f(l10).getOffHandStack().getItem(), Items.FILLED_MAP) ? 1 : 0;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                if (callSite != null) break block49;
                                                                if (n14 == 0) break block50;
                                                                return;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        n14 = string5.length();
                                                    }
                                                    try {
                                                        if (callSite != null) break block51;
                                                        long cfr_ignoredFixall = 0x30D8C3899AFA59F8L ^ l13;
                                                        if (n14 >= 7) break block52;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    CharSequence charSequence = string5;
                                                    boolean bl2 = false;
                                                    int n18 = 0;
                                                    int n19 = 0;
                                                    while (n19 < charSequence.length()) {
                                                        block53: {
                                                            block55: {
                                                                char c10;
                                                                char c11 = c10 = charSequence.charAt(n19);
                                                                boolean bl3 = false;
                                                                try {
                                                                    try {
                                                                        if (callSite != null) break block53;
                                                                        n14 = Character.isDigit(c11) ? 1 : 0;
                                                                        if (callSite != null) break block54;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (n14 == 0) break block55;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ++n18;
                                                            }
                                                            ++n19;
                                                        }
                                                        if (callSite == null) continue;
                                                    }
                                                    n14 = n18;
                                                }
                                                try {
                                                    try {
                                                        if (callSite != null) break block51;
                                                        if (n14 < 3) break block52;
                                                        return;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            n14 = StringsKt.startsWith$default(string5, "/", false, WatermarkWidget, null) ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block56;
                                                if (n14 != 0) return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            n14 = StringsKt.startsWith$default(string5, GuiUtil21.A.j(), false, WatermarkWidget, null) ? 1 : 0;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (callSite != null) break block57;
                                        if (n14 == 0) break block58;
                                        return;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                n14 = 0;
                            }
                            n13 = n14;
                            try {
                                n10 = StringsKt.startsWith$default(string5, "!", false, WatermarkWidget, null);
                                if (callSite != null) break block59;
                                if (n10 == 0) break block60;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            String string7 = string5.substring(1);
                            long cfr_ignored_2 = 0x2AB7E3A1DE30FD49L ^ l13;
                            Intrinsics.checkNotNullExpressionValue(string7, "substring(...)");
                            string5 = string7;
                            n13 = 1;
                        }
                        n10 = n13;
                    }
                    try {
                        string4 = n10 != 0 ? "!" : "";
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            String string = this.R(l11);
                            string = string5;
                            string = this.L(n12, n11);
                            object2 = this;
                            if (callSite != null) break block61;
                            if (!((MessageAppend)object2).Q(l12)) break block62;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object2 = ArraysKt.random(t, (Random)Random.Default);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                object = " " + object2;
                break block63;
            }
            object = "";
        }
        M = string4 + string3 + string2 + string + (String)object;
        ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.f((long)l10).networkHandler;
        String string8 = M;
        Intrinsics.checkNotNull(string8);
        clientPlayNetworkHandler.sendChatMessage(string8);
        sendPacket.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MessageAppend.b = KeyCombiner.a(-3464192824377335299L, 9105245162286451976L, MethodHandles.lookup().lookupClass()).a(227485708153570L);
                        EnumHolder135 = var20 = MessageAppend.b ^ 51459961404934L;
                        var22Fixall = EnumHolder135 ^ 76589146341854L;
                        var24_2 = EnumHolder135 ^ 93471339461300L;
                        Proxy = EnumHolder135 ^ 91466650872358L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 48);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        MessageAppend.e = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[78];
                        var16_9 = 0;
                        var15_10 = "F\u0005\u001e$*\u0007\u0012tf\u00bf\u00a9\u00e9\u0094\u00c8\u00f9\u00e0 \u00f0\u00f8\u00fbK\u0000\u0007\u00c7\u00cb\u008c\u00d4mC\u007fm/\u00ca\u00c2\u00ee\u008a\u00da\f\u008ft\u001c\u00fd\u00de\bJ<[V\u008f\u0010O2$\u00e0n\u0080,\u00bd\u0015\u001d\u0082WG\u00a2\u00c5P\u0010\u00c0\u00de\u00d6D\u0001l\u00a9\u00e5|]HnK\u00a0+\u0090\u0010\u0010\u00c0ad\u00f2\u00e9\u0097Hu\u00c2A\u00e0!\u00c7O\u00e1\u0010\u00d2e\u0096\u0003\u000es\u00b9\u00af\u001ay\u00e8\"o%wt\u0010W;\u001d\u008e\u00ed\u00f2M\u0083\u00e13\u00b5\u00c7\u00b8<\u0011*\u0018\u0088\u00f7\u0005\u0089\u0092\u0088\u00b5=\u0092\u0080<\u00d7NDxV\u00ff\u00dc\u00d0\u00b7%[\u00da\u00fa\u0010\u009c\u00bf\u001d\u00acxS\u00063\u0099/j\u00c3\u0092v\u00f7\u000f\u0018\u000fB:\u00d5h\u001e%\u00c2\u008f\u00c2\u00bdM\u00ba\u0002Y\u00ce\u00e9U\u00c1T\u008c\u00cd\u00eci\u0010s\u00f0\u001b\u001doKmVz\u00ad\u00953R\u0005A\u00bd\u0010\r\u00e6Z\u00df\u008a\u008e9\u00f6\u0012\u00a2\u00a8:\u0080\u00d4?\u00b5\u0010\u00d7\u00fb\u008cKmq{5vI\u009f\n,\u0082`T\u0010\u00f7\u0014[\u00e5\u0081J_\u00cc\u00ab\u00f4\u00c1mq\u00d3\u0007_\u0010 \u0096PB\u00afk$\u00de\u009b\u0003\u00fd]\u009c\u00d3$[\u0010\u00fcLS\u00e5\u00cf~\u00a5}b4\u0085\u00b2\u00d3A\u0011A\u0010\u00f5w*\u001e:\u00bb7\u00d9\u00f1\u00e9\\NQ\u00061\u00c8\u0010zC\u00ebQ\u00ec5\u009e\u008d\u000e\u00a1\u00eb\u00f7\u0095m\f\u008f\u0010\u00bb\u00b0Z\u009f\u00c5>\u000b'\u00f6\u00a9\u00e3\u001alz`\u00de\u0010\u00a70@?\u0091\u00cc\u00f5\u0015z=\u0081\u000b\u00b6\u00ca=\u009c\u0010\u00da_\u00acV\u00a9\u0093ta\bNZ\u009a]}`\u00d5\u00104h\u001b\u00d9Fe\u00ec\u00ce\u001b\u00b6Wmw+\u0081\u00df\u0010.3\u00a3+g\u00b3\u00beD\u00ae\u00fd\u00b2u7\u00c7/f\u0010\u00e0e\u0013\u00f3\u00c0\u0094\u008a\u0012\u00a7\u00ce\u001e\u00af\u00a9~\u008b\u00e3\u0010\u0003qz\u0005\u00f6u\u00e9\u00f1\u009b\u00bcwh3~>\u00e7\u0010\u00e5\u0087M\u0081\u0098i\u00dfw\u00ac\u00f9$z\u00d4>Y\u00d7\u0010!\n\u00f6\u00e7\u00b4\u0000\u0019\u0099\u00fd\u001a'\u00efk\u008a\u00baW\u0010\u0085\u00a1\u00ac\"\u0088?\u00a8cn\u00a2O\u007f\u008a-\u00b1\u00ad\u0010\u00b9\u00f3\u00e0\u00be\u0015T\u00d4kuK\u0016\u00e3\u00a0T\u00a4(\u0010\u00f9\u00a92\u00a5v\u00ab\b\u00ae\u00ab\u00ed@\u00a1!\u0001\u001b\u00e7\u0010y\r\u00be>\u00ba0\u00dbrR\u0084.\u0088v\u00b1\u00e7\u00b4\u0010\u00d4$\n\u0003y&b\u0083RB\u00acS\u00fa\u00e0>P\u0010\u00fa\u00db\u00f1kw=\u001b\b\u0000\u0014v7k\u00f1\u0090\u0001\u0010x\u0002+S\u0099\u0089dCY\u00e4\u008a\u00ff\u001d\u00c3\u0090\u0014\u0010\u009a$\u00af\u00d0\u00c1\u00df\u00a1A\u001f\u009b[WatermarkWidget\u00d3\u00ca\u001c\u0090 \u00a5\u00d9i\u00cf\u00f7\u00a2&x\u00983\u00b0E\u00cd\u00c6VV\u00b2\u0016\u00e5E\u00a9\u00fe\u00ee|\u0017\u00ad^Z\u00a6\u00a7#\u0091\u0010\u00f6\f1\u00da\u00c1\u00f0\u00dc\u00fc*\u0092l\u00a6\u0019\u00f0q/\u0010\u00eee\u00caavQ\u0081\u001e\u00fb)#V\u0014to\u0006\u0010\u00b4\u00a9F\u0018Y\u00c9\u0083\u00c6\u0093\u00bfk\n'\u00d2\u008fh\u0018\u0091\u00c3\u0097\u008b\u00b2\u00bf\u00f1\u0096\u00bd\u0080\u00e6\u0096\u008e7\u0097p\u00f7L\u00fb\u0096\u00f1;\u00f2\u0088\u0010\b\u00f6c\u0012\u00df\u00b4|&\u0089<v\u00ce7\u0088bZ\u0010\u00ca\u00a0\\qM\u008a\u001f\u00c8\u00db\u00ef\u00b8\u00ce\u00c3\u00b2\u00a35\u0010[6\u00e0\u00eb\u0099%\u0094\u00d3 \u0007\u0001g\u00f2@0\u00d6\u0010\u00f8D1/\u00d9\u000f@\u00c0\\\u008e\u00a7A\u0015\u00f1\u00ce\u008b\u0010l\u00c3\u0097RO\u00ef7\u0006\u0096\u00ae\u009f+\n\u001f\u0003*\u0010\u00ec3\u00a2\u0092\u00d4\u00a1~L\u00c2o>\u00e5\u00e3\u00da\u00bf\b\u0010i\u00a2A\u00f5\u00c6\u00cb2\u00fa\u00f3D\u00c9=z \u009e\u00b8\u0010 \u00ae\u00b69\u00b0\u000e\u0099z'\u008e\u00adWz\u00b0\u007f\u00d2\u0010jJS\u00cc\u0002\u00ce\u00ad\u0097/\u00df\u00ef\u0000/\u00d5\u00fd\u00e6\u0010\u008c\u00aa(\u00bbd7\u00d2\u00a60Y\u00c3\u0093A\u00e5~\u0018\u0010\u00f4\u00ae\u00c5\u00ad\u0010\u0006\u0092*\u00d6\u00a4\u00e1#\u00dd\u0006K\u0017\u0010\u00eb\u00b2\u001bR\u009eM\u00d8\u008b\u00b3\u00cc\u0001.R5\u00ad\u0005\u0010\u00bb&0\u00b0\u00a3U4@Q\u00c7\u00a8\u00fe\u0089\u00ee\u0000H\u0010\u001bW\\\u00cfbXr\u0080.\u0089\u001d\u008e\u0090bS\u00b3\u0010\r\u00e8\u00bb\fM$I\u00f0\u00a8\u0091;\u0011\u00c1\u009c\u0018D\u0010\u0012G'\u0018\u0094\\6\u001d?\u0014\u0090\u0097\u00b3\u00e6_\u00ae\u0010\u00be\u00b1\u0093\fN\u0087\u00f8^\u00abU\u00d2\u00af\u0087\u0093}C\u0010\u00bd\u001d\u00da\u00a6wT\u00cfr\u001e\u0000\u00d5JF6\u00d3\u0081\u0010\u00fc\"W\u0012\u0084\u00f9b\u00a5\u00c0)\u00833\u00ee\r\u00c4<8\u00fc#b\u0089\u00d7\u00f6o\u0080\u00b9\u00e4g\u00fdU\u00d1L%\u00ae*F\u00e8>+\u008c,\u00aa\u00ae\u00e7\u008f\u00f4Rfn0\u00aa2\u00ad\u00b4\u00ce\u001c\u00ff\u0019\u00df\n)\"M\u0092\u00f8\u00ed\u0085\u0090\u0095\u009c\u0013Lv\u0010\u00c4FUv\u00a6\u00c4p6\u00a5\u00ec\u00c9\u00a4\u0080\u00dfe4\u0010>z<K\u00d0\u0093\u00f8dyM\u008c\u00b3\u009a\u00fc3\u00cb\u0010\u00cfR\u0092\u00e6x\u00d1\u00aa\u000f<[o\u0017igpG\u0010Ka\u00aa\u00ab\u009a\u00fe\u00dc\u00be w\u00dc\u001e\u00d5\u00d7\u0001q\u0010Y&FTY\\\u00f1`U\u00ae\u00d0\u00fd*YhD\u0010\u0016\u001cb@\u00b6\u009d\u00a8\u0003O\u00b2\u00fd\u00ca\u0001@\u0095\u00cb\u0010\u00cd\u00b0WW0\u00c0j\u009e:]\u00d3x]|\u0093u\u0010T\u00bb\u00ef\u00ca\u00992\u00ea\u00c7;\u0087\u00f4\u00f1\u00f7\u00d2Q\u00d3 \u0011\u00d6A\u00bcX\u00ae=\u00a8A\u001co\r\u00dd\u0088\\\u00c7N9\u00d0\u00b3=(A\u00b5^\u00b4\u00d2O\u009e>aj\u0010\u009dG\u0086\u0018\u008d\OBFSTR-\u0090\u000e\u000b\u00b2\u00e4\u00f3\u00e6\u00918\u0096\u00cdW\u00f2J=>O j\u00b7\u0080\u00b4\tX\u000b\u0019\u0018\u0081;\u0003\u00cd\u00d7\u00d7\u008b\u00a8b\u00ca\u0092F\u00b9Y$M6\u008d\\\u00eck\u00c4-\u00fb\u0000o\u009f^\u0013\u00bf\u0016g|\u0003\u00a3\u00ef\u00e7\u009e\u0010\"\u008e\u008a\u000bn\u00b4?\u008a\u0091AG\u00e2\u00ac\u00bf\u0080V\u0010\u00dbhe\u009aV\u00dc\u0019\u00c7C\u0080\u00d1\u00bd{R\u0017J\u0010\u00a7\u00ee\u00ca\u00d0\u00c3-=\u00ce\u00c6\u00a1e\u00ea\u0092\u0097`\u00ed\u0010z.\u00a0\u0081X\u0094t\u000b\u00b4\u000e2\u00bcY\u00a7]\u0096\u00100>\u0098&_\u00c2\u00ce\u00b7\u00d1l\u00f7\u009f\u00de\u00ae\u00ffj";
                        var17_11 = "F\u0005\u001e$*\u0007\u0012tf\u00bf\u00a9\u00e9\u0094\u00c8\u00f9\u00e0 \u00f0\u00f8\u00fbK\u0000\u0007\u00c7\u00cb\u008c\u00d4mC\u007fm/\u00ca\u00c2\u00ee\u008a\u00da\f\u008ft\u001c\u00fd\u00de\bJ<[V\u008f\u0010O2$\u00e0n\u0080,\u00bd\u0015\u001d\u0082WG\u00a2\u00c5P\u0010\u00c0\u00de\u00d6D\u0001l\u00a9\u00e5|]HnK\u00a0+\u0090\u0010\u0010\u00c0ad\u00f2\u00e9\u0097Hu\u00c2A\u00e0!\u00c7O\u00e1\u0010\u00d2e\u0096\u0003\u000es\u00b9\u00af\u001ay\u00e8\"o%wt\u0010W;\u001d\u008e\u00ed\u00f2M\u0083\u00e13\u00b5\u00c7\u00b8<\u0011*\u0018\u0088\u00f7\u0005\u0089\u0092\u0088\u00b5=\u0092\u0080<\u00d7NDxV\u00ff\u00dc\u00d0\u00b7%[\u00da\u00fa\u0010\u009c\u00bf\u001d\u00acxS\u00063\u0099/j\u00c3\u0092v\u00f7\u000f\u0018\u000fB:\u00d5h\u001e%\u00c2\u008f\u00c2\u00bdM\u00ba\u0002Y\u00ce\u00e9U\u00c1T\u008c\u00cd\u00eci\u0010s\u00f0\u001b\u001doKmVz\u00ad\u00953R\u0005A\u00bd\u0010\r\u00e6Z\u00df\u008a\u008e9\u00f6\u0012\u00a2\u00a8:\u0080\u00d4?\u00b5\u0010\u00d7\u00fb\u008cKmq{5vI\u009f\n,\u0082`T\u0010\u00f7\u0014[\u00e5\u0081J_\u00cc\u00ab\u00f4\u00c1mq\u00d3\u0007_\u0010 \u0096PB\u00afk$\u00de\u009b\u0003\u00fd]\u009c\u00d3$[\u0010\u00fcLS\u00e5\u00cf~\u00a5}b4\u0085\u00b2\u00d3A\u0011A\u0010\u00f5w*\u001e:\u00bb7\u00d9\u00f1\u00e9\\NQ\u00061\u00c8\u0010zC\u00ebQ\u00ec5\u009e\u008d\u000e\u00a1\u00eb\u00f7\u0095m\f\u008f\u0010\u00bb\u00b0Z\u009f\u00c5>\u000b'\u00f6\u00a9\u00e3\u001alz`\u00de\u0010\u00a70@?\u0091\u00cc\u00f5\u0015z=\u0081\u000b\u00b6\u00ca=\u009c\u0010\u00da_\u00acV\u00a9\u0093ta\bNZ\u009a]}`\u00d5\u00104h\u001b\u00d9Fe\u00ec\u00ce\u001b\u00b6Wmw+\u0081\u00df\u0010.3\u00a3+g\u00b3\u00beD\u00ae\u00fd\u00b2u7\u00c7/f\u0010\u00e0e\u0013\u00f3\u00c0\u0094\u008a\u0012\u00a7\u00ce\u001e\u00af\u00a9~\u008b\u00e3\u0010\u0003qz\u0005\u00f6u\u00e9\u00f1\u009b\u00bcwh3~>\u00e7\u0010\u00e5\u0087M\u0081\u0098i\u00dfw\u00ac\u00f9$z\u00d4>Y\u00d7\u0010!\n\u00f6\u00e7\u00b4\u0000\u0019\u0099\u00fd\u001a'\u00efk\u008a\u00baW\u0010\u0085\u00a1\u00ac\"\u0088?\u00a8cn\u00a2O\u007f\u008a-\u00b1\u00ad\u0010\u00b9\u00f3\u00e0\u00be\u0015T\u00d4kuK\u0016\u00e3\u00a0T\u00a4(\u0010\u00f9\u00a92\u00a5v\u00ab\b\u00ae\u00ab\u00ed@\u00a1!\u0001\u001b\u00e7\u0010y\r\u00be>\u00ba0\u00dbrR\u0084.\u0088v\u00b1\u00e7\u00b4\u0010\u00d4$\n\u0003y&b\u0083RB\u00acS\u00fa\u00e0>P\u0010\u00fa\u00db\u00f1kw=\u001b\b\u0000\u0014v7k\u00f1\u0090\u0001\u0010x\u0002+S\u0099\u0089dCY\u00e4\u008a\u00ff\u001d\u00c3\u0090\u0014\u0010\u009a$\u00af\u00d0\u00c1\u00df\u00a1A\u001f\u009b[WatermarkWidget\u00d3\u00ca\u001c\u0090 \u00a5\u00d9i\u00cf\u00f7\u00a2&x\u00983\u00b0E\u00cd\u00c6VV\u00b2\u0016\u00e5E\u00a9\u00fe\u00ee|\u0017\u00ad^Z\u00a6\u00a7#\u0091\u0010\u00f6\f1\u00da\u00c1\u00f0\u00dc\u00fc*\u0092l\u00a6\u0019\u00f0q/\u0010\u00eee\u00caavQ\u0081\u001e\u00fb)#V\u0014to\u0006\u0010\u00b4\u00a9F\u0018Y\u00c9\u0083\u00c6\u0093\u00bfk\n'\u00d2\u008fh\u0018\u0091\u00c3\u0097\u008b\u00b2\u00bf\u00f1\u0096\u00bd\u0080\u00e6\u0096\u008e7\u0097p\u00f7L\u00fb\u0096\u00f1;\u00f2\u0088\u0010\b\u00f6c\u0012\u00df\u00b4|&\u0089<v\u00ce7\u0088bZ\u0010\u00ca\u00a0\\qM\u008a\u001f\u00c8\u00db\u00ef\u00b8\u00ce\u00c3\u00b2\u00a35\u0010[6\u00e0\u00eb\u0099%\u0094\u00d3 \u0007\u0001g\u00f2@0\u00d6\u0010\u00f8D1/\u00d9\u000f@\u00c0\\\u008e\u00a7A\u0015\u00f1\u00ce\u008b\u0010l\u00c3\u0097RO\u00ef7\u0006\u0096\u00ae\u009f+\n\u001f\u0003*\u0010\u00ec3\u00a2\u0092\u00d4\u00a1~L\u00c2o>\u00e5\u00e3\u00da\u00bf\b\u0010i\u00a2A\u00f5\u00c6\u00cb2\u00fa\u00f3D\u00c9=z \u009e\u00b8\u0010 \u00ae\u00b69\u00b0\u000e\u0099z'\u008e\u00adWz\u00b0\u007f\u00d2\u0010jJS\u00cc\u0002\u00ce\u00ad\u0097/\u00df\u00ef\u0000/\u00d5\u00fd\u00e6\u0010\u008c\u00aa(\u00bbd7\u00d2\u00a60Y\u00c3\u0093A\u00e5~\u0018\u0010\u00f4\u00ae\u00c5\u00ad\u0010\u0006\u0092*\u00d6\u00a4\u00e1#\u00dd\u0006K\u0017\u0010\u00eb\u00b2\u001bR\u009eM\u00d8\u008b\u00b3\u00cc\u0001.R5\u00ad\u0005\u0010\u00bb&0\u00b0\u00a3U4@Q\u00c7\u00a8\u00fe\u0089\u00ee\u0000H\u0010\u001bW\\\u00cfbXr\u0080.\u0089\u001d\u008e\u0090bS\u00b3\u0010\r\u00e8\u00bb\fM$I\u00f0\u00a8\u0091;\u0011\u00c1\u009c\u0018D\u0010\u0012G'\u0018\u0094\\6\u001d?\u0014\u0090\u0097\u00b3\u00e6_\u00ae\u0010\u00be\u00b1\u0093\fN\u0087\u00f8^\u00abU\u00d2\u00af\u0087\u0093}C\u0010\u00bd\u001d\u00da\u00a6wT\u00cfr\u001e\u0000\u00d5JF6\u00d3\u0081\u0010\u00fc\"W\u0012\u0084\u00f9b\u00a5\u00c0)\u00833\u00ee\r\u00c4<8\u00fc#b\u0089\u00d7\u00f6o\u0080\u00b9\u00e4g\u00fdU\u00d1L%\u00ae*F\u00e8>+\u008c,\u00aa\u00ae\u00e7\u008f\u00f4Rfn0\u00aa2\u00ad\u00b4\u00ce\u001c\u00ff\u0019\u00df\n)\"M\u0092\u00f8\u00ed\u0085\u0090\u0095\u009c\u0013Lv\u0010\u00c4FUv\u00a6\u00c4p6\u00a5\u00ec\u00c9\u00a4\u0080\u00dfe4\u0010>z<K\u00d0\u0093\u00f8dyM\u008c\u00b3\u009a\u00fc3\u00cb\u0010\u00cfR\u0092\u00e6x\u00d1\u00aa\u000f<[o\u0017igpG\u0010Ka\u00aa\u00ab\u009a\u00fe\u00dc\u00be w\u00dc\u001e\u00d5\u00d7\u0001q\u0010Y&FTY\\\u00f1`U\u00ae\u00d0\u00fd*YhD\u0010\u0016\u001cb@\u00b6\u009d\u00a8\u0003O\u00b2\u00fd\u00ca\u0001@\u0095\u00cb\u0010\u00cd\u00b0WW0\u00c0j\u009e:]\u00d3x]|\u0093u\u0010T\u00bb\u00ef\u00ca\u00992\u00ea\u00c7;\u0087\u00f4\u00f1\u00f7\u00d2Q\u00d3 \u0011\u00d6A\u00bcX\u00ae=\u00a8A\u001co\r\u00dd\u0088\\\u00c7N9\u00d0\u00b3=(A\u00b5^\u00b4\u00d2O\u009e>aj\u0010\u009dG\u0086\u0018\u008d\OBFSTR-\u0090\u000e\u000b\u00b2\u00e4\u00f3\u00e6\u00918\u0096\u00cdW\u00f2J=>O j\u00b7\u0080\u00b4\tX\u000b\u0019\u0018\u0081;\u0003\u00cd\u00d7\u00d7\u008b\u00a8b\u00ca\u0092F\u00b9Y$M6\u008d\\\u00eck\u00c4-\u00fb\u0000o\u009f^\u0013\u00bf\u0016g|\u0003\u00a3\u00ef\u00e7\u009e\u0010\"\u008e\u008a\u000bn\u00b4?\u008a\u0091AG\u00e2\u00ac\u00bf\u0080V\u0010\u00dbhe\u009aV\u00dc\u0019\u00c7C\u0080\u00d1\u00bd{R\u0017J\u0010\u00a7\u00ee\u00ca\u00d0\u00c3-=\u00ce\u00c6\u00a1e\u00ea\u0092\u0097`\u00ed\u0010z.\u00a0\u0081X\u0094t\u000b\u00b4\u000e2\u00bcY\u00a7]\u0096\u00100>\u0098&_\u00c2\u00ce\u00b7\u00d1l\u00f7\u009f\u00de\u00ae\u00ffj".length();
                        var14_12 = 16;
                        var13_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = MessageAppend.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u0018\u00ff\u00e62\u009bH\u008d\u0090\f(k\u00a9^%\u009b'\u0010h\u0083\u00b2<\u00f3\u00ae\u00e6#a@\u007f'\u0085\u00a9\u008e]";
                            var17_11 = "\u0018\u00ff\u00e62\u009bH\u008d\u0090\f(k\u00a9^%\u009b'\u0010h\u0083\u00b2<\u00f3\u00ae\u00e6#a@\u007f'\u0085\u00a9\u008e]".length();
                            var14_12 = 16;
                            var13_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = MessageAppend.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                MessageAppend.c = var18_8;
                MessageAppend.d = new String[78];
                MessageAppend.k = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v11 = v11;
                    v11[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[61];
                var3_18 = 0;
                var4_19 = "\u0083\u0097\u00b95\u007f\u00b8\u00b8sD\u00f9z\u00b1\u0082p\u00b2\u00b9$\u00bc\u00d6\u00e3\u000e\u00cc\u0085J\u00d3\u00cbD5\u00e04\u00f8\u00d7,\u00bb\u0001\u00a0VY\u00d9$l\u008b\u00df\u00f2]\u00bcP>o!p\u00b8\u00f1\u00be%\u00de\ne1\u001b3\u00e4Q\u00a4\u00c5\u00b3\u00c2$\u00ce\u00b1\u00c8\u009a'^\u00c0\u00e9\u0001ZA\u0013\f\u00cecc\u008b\u00faq=\u0010\u00a2d[\u00c3X\u0017\u00f5\u00eb\u00f4\u0093\u00e5\u009e\u00d3\u00d2\u00b0\u00f5Q\u00dc\u0001\u00fcQuQ\u00c0?\u008bw\u00a4\u0007)\u0015~\u009dW\u00a6Ld\u00ee\u00f7\u00a9q\u00ef\u0003\u00d7\u00e8U\"\u00aaG\u00df)\u00d73\u0080\u00e4\u00929L\u00ad+\u00fc\u001e\u00efyF\u0002\u008f<\u0006\u0019r\u00d4a85A!\u00d4\u00fe\u008b\u00f9l\r\u00d6A\u0083\u0098\u0085\u0090F/MvS/\u0082\u00d2v\u00a0gl5\u00f8\u0014v\u00a7\u0014\u00f4\u00ec\u00ab\u0096\u0004\u00ae\u00be\u00df\u00a5\u00d4jb\u0002\u00ff\u00a1\u00ce\u0012K\u009b\u00d6p\u0086\u0090Ff\r)Z*\u00c2\u00d4\u00bb\u0083\u00f3x\u00c3\u008b\u00c0\u00d9z\u0013=\u00c7\u00132\u00c2\\\u0099\u00fa\u009b\u00f9\u00aes\u00b9y\u00b3\u00f5\u00c3\u001f\u00c0\u00c4Hk\u00e8(\u0003\u009c12\u00d6\u00b6\u00cd\u00f06\u001d\u00f8v\u00b7\u00c3\u00cay\u0092\u000f\u00eb_\u0002!\u00dd \u00b9_\u00cf1F\u00aaH\u0098\u0015#\u00c5w\u00c4\u0094\u00b1\u00b6>\u00b8\u00ad\u00c9$\u00f4\u0096\rk^\"\u00c1']\u0094]\u00db\u0094\u00b7\u00c0\u00bc.\u00afl\b\u00d1\tC\u00e8cn}\u0014\u0093\u0090\u000fB\u00cf]\u00122\u00d5\u00d0\u00a4\u00fe\u00c2\u001e\u0088\u00ae\u0082\u00bc\u00f5\u00c6OJ\u00ebEr\u001cuM\u00a6\t\u00ee_\u0098dY\fdvOj\u00a0\u00e8\u00e8\u00b9\u00ba\u00915\u00eahX\u009d\u000bBS\u0000\u00df\u00dc\u0002\u00db\u001b\u009999\u001b\u00906\u00d4]\u00c5\u00da[K\u00c0\u00dd\u00cc\u0001\r\u001a\u00f7Xu(\u00f4\u00a2\fSX!\u0003\u00ae\u00d4\u0005c\u0085\u0016)~:y\u00f4\u00bf\u000f\u0087\u009c2\u00f4\u00ec\u001e\u00b3\u0007\u009cJP\u0004\u0002%1\u00dd`\u0094\u00af\u00e9\u00e0\u009c\u009cx\u0080\rK4\u0016Xb \f\u0097C\u0017";
                var5_20 = "\u0083\u0097\u00b95\u007f\u00b8\u00b8sD\u00f9z\u00b1\u0082p\u00b2\u00b9$\u00bc\u00d6\u00e3\u000e\u00cc\u0085J\u00d3\u00cbD5\u00e04\u00f8\u00d7,\u00bb\u0001\u00a0VY\u00d9$l\u008b\u00df\u00f2]\u00bcP>o!p\u00b8\u00f1\u00be%\u00de\ne1\u001b3\u00e4Q\u00a4\u00c5\u00b3\u00c2$\u00ce\u00b1\u00c8\u009a'^\u00c0\u00e9\u0001ZA\u0013\f\u00cecc\u008b\u00faq=\u0010\u00a2d[\u00c3X\u0017\u00f5\u00eb\u00f4\u0093\u00e5\u009e\u00d3\u00d2\u00b0\u00f5Q\u00dc\u0001\u00fcQuQ\u00c0?\u008bw\u00a4\u0007)\u0015~\u009dW\u00a6Ld\u00ee\u00f7\u00a9q\u00ef\u0003\u00d7\u00e8U\"\u00aaG\u00df)\u00d73\u0080\u00e4\u00929L\u00ad+\u00fc\u001e\u00efyF\u0002\u008f<\u0006\u0019r\u00d4a85A!\u00d4\u00fe\u008b\u00f9l\r\u00d6A\u0083\u0098\u0085\u0090F/MvS/\u0082\u00d2v\u00a0gl5\u00f8\u0014v\u00a7\u0014\u00f4\u00ec\u00ab\u0096\u0004\u00ae\u00be\u00df\u00a5\u00d4jb\u0002\u00ff\u00a1\u00ce\u0012K\u009b\u00d6p\u0086\u0090Ff\r)Z*\u00c2\u00d4\u00bb\u0083\u00f3x\u00c3\u008b\u00c0\u00d9z\u0013=\u00c7\u00132\u00c2\\\u0099\u00fa\u009b\u00f9\u00aes\u00b9y\u00b3\u00f5\u00c3\u001f\u00c0\u00c4Hk\u00e8(\u0003\u009c12\u00d6\u00b6\u00cd\u00f06\u001d\u00f8v\u00b7\u00c3\u00cay\u0092\u000f\u00eb_\u0002!\u00dd \u00b9_\u00cf1F\u00aaH\u0098\u0015#\u00c5w\u00c4\u0094\u00b1\u00b6>\u00b8\u00ad\u00c9$\u00f4\u0096\rk^\"\u00c1']\u0094]\u00db\u0094\u00b7\u00c0\u00bc.\u00afl\b\u00d1\tC\u00e8cn}\u0014\u0093\u0090\u000fB\u00cf]\u00122\u00d5\u00d0\u00a4\u00fe\u00c2\u001e\u0088\u00ae\u0082\u00bc\u00f5\u00c6OJ\u00ebEr\u001cuM\u00a6\t\u00ee_\u0098dY\fdvOj\u00a0\u00e8\u00e8\u00b9\u00ba\u00915\u00eahX\u009d\u000bBS\u0000\u00df\u00dc\u0002\u00db\u001b\u009999\u001b\u00906\u00d4]\u00c5\u00da[K\u00c0\u00dd\u00cc\u0001\r\u001a\u00f7Xu(\u00f4\u00a2\fSX!\u0003\u00ae\u00d4\u0005c\u0085\u0016)~:y\u00f4\u00bf\u000f\u0087\u009c2\u00f4\u00ec\u001e\u00b3\u0007\u009cJP\u0004\u0002%1\u00dd`\u0094\u00af\u00e9\u00e0\u009c\u009cx\u0080\rK4\u0016Xb \f\u0097C\u0017".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v12 = var6_17;
                    v13 = var3_18++;
                    v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "3\u0003\u0090\u0004\u0004,?O*Z)\u001dk\u0091>\u00bf";
                    var5_20 = "3\u0003\u0090\u0004\u0004,?O*Z)\u001dk\u0091>\u00bf".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v12 = var6_17;
                        v13 = var3_18++;
                        v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v14;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v16 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        MessageAppend.f = var6_17;
        MessageAppend.i = new Integer[61];
        var29_25 = new KProperty[3];
        2997219415892098293L ^ var20;
        299976586481853287L ^ var20;
        var29_25[0] = Reflection.property1(new PropertyReference1Impl(MessageAppend.class, "prefix", "getPrefix()Ljava/lang/String;", 0));
        4898302982385252468L ^ var20;
        2172912902465524114L ^ var20;
        var29_25[1] = Reflection.property1(new PropertyReference1Impl(MessageAppend.class, "postfix", "getPostfix()Ljava/lang/String;", 0));
        6775698781475529639L ^ var20;
        4331020526737821875L ^ var20;
        var29_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(MessageAppend.class, "emoji", "getEmoji()Z", 0));
        MessageAppend.q = var29_25;
        MessageAppend.I = new MessageAppend(var26_3, (short)var27_4, (short)var28_5);
        7396351567891676876L ^ var20;
        2233883566564845156L ^ var20;
        2275792390222662987L ^ var20;
        MessageAppend.C = SettingFactory.P(MessageAppend.I, "prefix", var22Fixall, "> ", null, null, 12, null);
        5338479287165750349L ^ var20;
        5782397331671490374L ^ var20;
        1044684824065017305L ^ var20;
        MessageAppend.T = SettingFactory.P(MessageAppend.I, "postfix", var22Fixall, " [CatLean]", null, null, 12, null);
        1256508869938294634L ^ var20;
        1044684824065017305L ^ var20;
        MessageAppend.g = SettingFactory.R(MessageAppend.I, "emoji", true, null, null, 12, var24_2, null);
        3124577900048808665L ^ var20;
        var29_25 = new String[64];
        7565209156963383878L ^ var20;
        var29_25[0] = "^_^";
        4182865378047802020L ^ var20;
        var29_25[1] = "^-^";
        1783778758948440959L ^ var20;
        var29_25[WatermarkWidget] = "^o^";
        291337366568338463L ^ var20;
        var29_25[3] = "^O^";
        4045311252344142001L ^ var20;
        var29_25[4] = "o_o";
        8828761263968015018L ^ var20;
        var29_25[5] = "O_O";
        7327928249300413497L ^ var20;
        5918269569487006825L ^ var20;
        var29_25[6] = "0_0";
        1953779535255378386L ^ var20;
        1087839609595811906L ^ var20;
        var29_25[7] = "x_x";
        1662155459129047621L ^ var20;
        7387373706735787905L ^ var20;
        var29_25[8] = ">_<";
        3118638005978260555L ^ var20;
        7054669056742464658L ^ var20;
        var29_25[9] = "-_-";
        9106957750145997170L ^ var20;
        7649905842190206143L ^ var20;
        var29_25[10] = ";_;";
        3570573763468291051L ^ var20;
        1705819146086064730L ^ var20;
        var29_25[11] = "T_T";
        1044684824065017305L ^ var20;
        9017928827744689470L ^ var20;
        var29_25[12] = "=_=";
        5591726257667372372L ^ var20;
        7702137962851736018L ^ var20;
        var29_25[13] = "v_v";
        1881435262915069105L ^ var20;
        423778581348545212L ^ var20;
        var29_25[14] = "xD";
        4942088966896611313L ^ var20;
        1969571143304283106L ^ var20;
        var29_25[15] = "o.O";
        3807260838003591560L ^ var20;
        5543766106728433675L ^ var20;
        var29_25[16] = "O.o";
        9173967936224668780L ^ var20;
        6972675964506210790L ^ var20;
        var29_25[17] = "._.";
        8513342460105726848L ^ var20;
        2212268242615218237L ^ var20;
        var29_25[18] = "o_o;";
        7191351926181126767L ^ var20;
        5036395175110819578L ^ var20;
        var29_25[19] = "O_O;";
        1730060665810751520L ^ var20;
        4583244316918837385L ^ var20;
        var29_25[20] = ">:(";
        4574443453625441601L ^ var20;
        8205111644014652212L ^ var20;
        var29_25[21] = ":)";
        6157279020277204000L ^ var20;
        8566971479681435195L ^ var20;
        var29_25[22] = ":D";
        5540418588616828696L ^ var20;
        5232499052195956382L ^ var20;
        var29_25[23] = ":P";
        5333846121708441201L ^ var20;
        1929281319801068528L ^ var20;
        var29_25[24] = ":o";
        7868541508521335684L ^ var20;
        2449339407514812957L ^ var20;
        var29_25[25] = ":O";
        8494338840763543453L ^ var20;
        8792808013047183017L ^ var20;
        var29_25[26] = ":3";
        4558884919993541971L ^ var20;
        8878319667110605048L ^ var20;
        var29_25[27] = ":|";
        3348518458991478364L ^ var20;
        5096217933737856097L ^ var20;
        var29_25[28] = ":/";
        1304210685589438232L ^ var20;
        2979342145546529742L ^ var20;
        var29_25[29] = ":*";
        7088597406407744384L ^ var20;
        6732490978845868715L ^ var20;
        var29_25[30] = ";)";
        7457759964983610152L ^ var20;
        8372439989089824651L ^ var20;
        var29_25[31] = ">:D";
        8474344006125390477L ^ var20;
        7161484823968412193L ^ var20;
        var29_25[32] = ">:3c";
        579939854502476951L ^ var20;
        7426296393728302921L ^ var20;
        var29_25[33] = "XD";
        3037684181453699204L ^ var20;
        8615177720524660323L ^ var20;
        var29_25[34] = "xP";
        2866464823289657713L ^ var20;
        5350996433530818772L ^ var20;
        var29_25[35] = "^_^";
        8438400960407874139L ^ var20;
        4102591367951388876L ^ var20;
        var29_25[36] = "(^-^)";
        1069058763104267035L ^ var20;
        1986588347279489318L ^ var20;
        var29_25[37] = "(>_<)";
        5182186035465446119L ^ var20;
        8148481440585923137L ^ var20;
        var29_25[38] = "(T_T)";
        3352680290131780754L ^ var20;
        89479227721795940L ^ var20;
        var29_25[39] = "(U3O)";
        5921096151992501056L ^ var20;
        1648142643908011670L ^ var20;
        var29_25[40] = "o_o";
        6252017650827367282L ^ var20;
        4179565685528811587L ^ var20;
        var29_25[41] = "O_O";
        6827324299916511622L ^ var20;
        8892677318882172670L ^ var20;
        var29_25[42] = "0_0";
        7243101957786992974L ^ var20;
        8998504181209988362L ^ var20;
        var29_25[43] = "(v_v)";
        98191206330569686L ^ var20;
        2165905904728450526L ^ var20;
        var29_25[44] = "(x_x)";
        1681498783733774534L ^ var20;
        6918508493107928777L ^ var20;
        var29_25[45] = "(^o^)";
        694134689675724936L ^ var20;
        7217268621559803851L ^ var20;
        var29_25[46] = "(^O^)";
        1813915134443710038L ^ var20;
        4334884898632811151L ^ var20;
        var29_25[47] = "(;_;)";
        2932929544592372790L ^ var20;
        6827453529153719591L ^ var20;
        var29_25[48] = "(=_=)";
        6079551777976314366L ^ var20;
        5499757797637277256L ^ var20;
        var29_25[49] = "(^3^)";
        7387386370847533371L ^ var20;
        1025657533204203211L ^ var20;
        var29_25[50] = "(^w^)";
        6557464851835929865L ^ var20;
        2114593724467647265L ^ var20;
        var29_25[51] = "UwU";
        114041282356774266L ^ var20;
        3847407010501106749L ^ var20;
        var29_25[52] = "OwO";
        2267559391887923601L ^ var20;
        7857094014721741471L ^ var20;
        var29_25[53] = ">w<";
        5715951418631885341L ^ var20;
        3528953072783688765L ^ var20;
        var29_25[54] = "xD";
        8573834742145201271L ^ var20;
        1249748625420983615L ^ var20;
        var29_25[55] = ";D";
        192877713805474610L ^ var20;
        5633212116869065289L ^ var20;
        var29_25[56] = "(>o<)";
        7133239330966025104L ^ var20;
        1934019336670203254L ^ var20;
        var29_25[57] = "(._.)";
        2309355388759175122L ^ var20;
        7708439691876876690L ^ var20;
        var29_25[58] = "('~')";
        7345032627967169694L ^ var20;
        1188529346105639156L ^ var20;
        var29_25[59] = "(*_*)";
        6864124464580406503L ^ var20;
        6319909606183793180L ^ var20;
        var29_25[60] = "(\u00ac_\u00ac)";
        3845224465162793210L ^ var20;
        3277302294821004624L ^ var20;
        var29_25[61] = "(\u2022_\u2022)";
        5336131021152347703L ^ var20;
        1936164223545470657L ^ var20;
        var29_25[62] = "(\u00b0_\u00b0)";
        3868683601969904257L ^ var20;
        7499013257327456791L ^ var20;
        var29_25[63] = "(>_<)b";
        MessageAppend.t = var29_25;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD1A;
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
                throw new RuntimeException("su/catlean/MessageAppend", exception);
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
            MessageAppend.d[n11] = MessageAppend.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MessageAppend.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MessageAppend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD18;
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
                throw new RuntimeException("su/catlean/MessageAppend", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MessageAppend.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MessageAppend.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MessageAppend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MessageAppend.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MessageAppend.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

