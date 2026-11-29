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
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.GuiUtil21;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;

public final class TeamCommunication
extends ModuleBase {
    @NotNull
    public static final TeamCommunication f;
    static final KProperty[] g;
    @NotNull
    private static final LambdaFn37 W;
    @NotNull
    private static final LambdaFn30 Q;
    @NotNull
    private static final LambdaFn30 e;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final AtomicBoolean i;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;

    private TeamCommunication(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7EC0EE19FA7CL;
        super(l11, (String)((Object)TeamCommunication.b("l", (int)184, (long)(0x21220164BE8E3A9DL ^ l10))), CategoryRegistry.V(), null, 4, null);
    }

    private final String y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2F2FD2FF27A4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)W.k((short)n10, this, g[0], (short)n11, n12);
    }

    private final Bind J(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x49F97A08A2CBL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Bind)Q.k((short)n11, this, g[1], (short)n12, n13);
    }

    private final Bind I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x108BF69D95EFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)e.k((short)n10, this, g[WatermarkWidget], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x75CEA6F559CDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, g[3], (short)n11, n12);
    }

    @NotNull
    public final AtomicBoolean h() {
        return i;
    }

    @Flow
    private final void J(SendPacket sendPacket) {
        block6: {
            boolean bl2;
            long l10;
            long l11;
            long l12;
            block5: {
                long l13 = l12 = b ^ 0x32EF79F47725L;
                l11 = l13 ^ 0x1538F9EF34D8L;
                l10 = l13 ^ 0x96F8040B69DL;
                String string = "[Ljava.lang.String;@5b88b8e";
                try {
                    try {
                        bl2 = sendPacket.getPacket() instanceof ChatMessageC2SPacket;
                        if (string == null) break block5;
                        if (!bl2) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = i.get();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            if (bl2) {
                return;
            }
            Packet<?> packet = sendPacket.getPacket();
            long cfr_ignored_0 = 0x2D98FC69B4AF6D97L ^ l12;
            Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ServerboundChatPacket");
            ChatMessageC2SPacket chatMessageC2SPacket = (ChatMessageC2SPacket)packet;
            i.set(true);
            ModuleBase k92 = this;
            String string = chatMessageC2SPacket.chatMessage;
            long cfr_ignoredFixall = 0x6DB90268A1BB201L ^ l12;
            Intrinsics.checkNotNullExpressionValue(string, "message");
            ItemUtil07.O(k92, l10, this.M(string, l11), true);
            i.set(false);
            sendPacket.cancel();
        }
    }

    @Flow
    private final void s(InputEvent inputEvent) {
        block14: {
            int n10;
            int n11;
            long l10;
            long l11;
            long l12;
            block15: {
                int n12;
                int n13;
                int n14;
                block16: {
                    String string;
                    ModuleBase k92;
                    block18: {
                        block17: {
                            InputEvent inputEvent2;
                            String string2;
                            long l13;
                            long l14;
                            block13: {
                                long l15 = l12 = b ^ 0x3DC100DA316BL;
                                long l16 = l15 ^ 0x46C857E4617DL;
                                n14 = (int)(l16 >>> 32);
                                n13 = (int)(l16 << 32 >>> 48);
                                n12 = (int)(l16 << 48 >>> 48);
                                l14 = l15 ^ 0x7AFF8B199A7BL;
                                l11 = l15 ^ 0x7480212D6676L;
                                l10 = l15 ^ 0x641F96EF0D3L;
                                l13 = l15 ^ 0x1FBADB715659L;
                                string2 = "[Ljava.lang.String;@5b88b8e";
                                try {
                                    try {
                                        inputEvent2 = inputEvent;
                                        if (string2 == null) break block13;
                                        if (inputEvent2.getAction() != InputEvent.Action.Press) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    inputEvent2 = inputEvent;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    try {
                                        n11 = inputEvent2.getKey();
                                        n10 = this.I(l13).y();
                                        if (string2 == null) break block15;
                                        if (n11 != n10) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    k92 = this;
                                    if (!this.L(l14)) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                long cfr_ignored_0 = 0x35877D65B6745C3FL ^ l12;
                                string = "action_marry_tp";
                                break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        long cfr_ignoredFixall = 0x25BEDE421630D568L ^ l12;
                        string = "action_tp";
                    }
                    ItemUtil07.O(k92, l10, string, true);
                }
                n11 = inputEvent.getKey();
                n10 = this.J(n14, (short)n13, (short)n12).y();
            }
            try {
                if (n11 == n10) {
                    long cfr_ignored_2 = 0x79D95453644E8AE2L ^ l12;
                    long cfr_ignored_3 = 0x65C1FFDF28155C39L ^ l12;
                    long cfr_ignored_4 = 0x7B0AF48E35F942EL ^ l12;
                    ItemUtil07.O(this, l10, "xCoord" + (int)Mc.f(l11).getX() + "zCoord" + (int)Mc.f(l11).getZ() + "end", true);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    /*
     * Loose catch block
     */
    @Flow
    private final void L(ReceivePacket receivePacket) {
        block30: {
            boolean bl2;
            block39: {
                String string;
                String string2;
                long l10;
                int n10;
                int n11;
                int n12;
                long l11;
                block40: {
                    String string3;
                    long l12;
                    block37: {
                        block38: {
                            block35: {
                                block36: {
                                    block33: {
                                        block34: {
                                            String string4;
                                            String string5;
                                            long l13;
                                            long l14;
                                            block32: {
                                                boolean bl3;
                                                int n13;
                                                long l15;
                                                block31: {
                                                    block42: {
                                                        Packet<?> packet;
                                                        block29: {
                                                            long l16 = l11 = b ^ 0x30CF08E092EFL;
                                                            long l17 = l16 ^ 0x6A8B0B89DFFL;
                                                            l15 = l17 >>> 32;
                                                            n13 = (int)(l17 << 32 >>> 32);
                                                            l14 = l16 ^ 0x798E2917C5F2L;
                                                            long l18 = l16 ^ 0x1837A4321114L;
                                                            n12 = (int)(l18 >>> 32);
                                                            n11 = (int)(l18 << 32 >>> 48);
                                                            n10 = (int)(l18 << 48 >>> 48);
                                                            l13 = l16 ^ 0x38A5B26386D0L;
                                                            l10 = l16 ^ 0x4E847FABA44BL;
                                                            l12 = l16 ^ 0x7310393C5B8BL;
                                                            string3 = "[Ljava.lang.String;@5b88b8e";
                                                            packet = receivePacket.getPacket();
                                                            if (string3 == null) break block29;
                                                            try {
                                                                block41: {
                                                                    if (!(packet instanceof GameMessageS2CPacket)) break block30;
                                                                    break block41;
                                                                    catch (Exception exception) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                Packet<?> packet2 = receivePacket.getPacket();
                                                                packet = packet2;
                                                                long cfr_ignored_0 = 0x2C367320186FF0A0L ^ l11;
                                                                Intrinsics.checkNotNull(packet2, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundSystemChatPacket");
                                                            }
                                                            catch (Exception exception) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        GameMessageS2CPacket gameMessageS2CPacket = (GameMessageS2CPacket)packet;
                                                        String string6 = gameMessageS2CPacket.content().getString();
                                                        long cfr_ignoredFixall = 0x14F1A090D4C2C0B4L ^ l11;
                                                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                                        string5 = string6;
                                                        long cfr_ignored_2 = 0x34A31866D661F2B3L ^ l11;
                                                        bl3 = StringsKt.contains$default((CharSequence)string5, "cat_", false, WatermarkWidget, null);
                                                        if (string3 == null) break block31;
                                                        if (!bl3) break block30;
                                                        break block42;
                                                        catch (Exception exception) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    try {
                                                        block43: {
                                                            string4 = string5;
                                                            if (string3 == null) break block32;
                                                            break block43;
                                                            catch (Exception exception) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        long cfr_ignored_3 = 0x498A3217EC7D4A0L ^ l11;
                                                        bl3 = StringsKt.contains$default((CharSequence)string4, "_lean", false, WatermarkWidget, null);
                                                    }
                                                    catch (Exception exception) {
                                                        throw new Exception();
                                                    }
                                                }
                                                try {
                                                    if (!bl3) break block30;
                                                    long cfr_ignored_4 = 0x662A2548F42AD2D9L ^ l11;
                                                    long cfr_ignored_5 = 0x6349ADA674BFA054L ^ l11;
                                                    string4 = this.z(l15, n13, StringsKt.substringBefore$default(StringsKt.substringAfter$default(string5, "cat_", null, WatermarkWidget, null), "_lean", null, WatermarkWidget, null));
                                                }
                                                catch (Exception exception) {
                                                    throw new Exception();
                                                }
                                            }
                                            string2 = string4;
                                            string = this.W(string5, l13);
                                            try {
                                                bl2 = Intrinsics.areEqual(string, Mc.f(l14).getGameProfile().name());
                                                if (string3 == null) break block33;
                                                if (!bl2) break block34;
                                            }
                                            catch (Exception exception) {
                                                throw new Exception();
                                            }
                                            return;
                                        }
                                        long cfr_ignored_6 = 0x125E80F140CB03F1L ^ l11;
                                        bl2 = StringsKt.contains$default((CharSequence)string2, "xCoord", false, WatermarkWidget, null);
                                    }
                                    try {
                                        if (string3 == null) break block35;
                                        if (!bl2) break block36;
                                    }
                                    catch (Exception exception) {
                                        throw new Exception();
                                    }
                                    try {
                                        long cfr_ignored_7 = 0x79D9595D6C742966L ^ l11;
                                        long cfr_ignored_8 = 0x550E3B6FC0B17878L ^ l11;
                                        int n14 = Integer.parseInt(StringsKt.substringBefore$default(StringsKt.substringAfter$default(string2, "xCoord", null, WatermarkWidget, null), "zCoord", null, WatermarkWidget, null));
                                        long cfr_ignored_9 = 0x65C1F2D1202FFFBDL ^ l11;
                                        long cfr_ignored_10 = 0x3D3B723A87F7E9ADL ^ l11;
                                        int n15 = Integer.parseInt(StringsKt.substringBefore$default(StringsKt.substringAfter$default(string2, "zCoord", null, WatermarkWidget, null), "end", null, WatermarkWidget, null));
                                        GuiUtil21.A.J(new BlockPos(n14, 0, n15));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    return;
                                }
                                long cfr_ignored_11 = 0xE9B8670199F5835L ^ l11;
                                bl2 = StringsKt.contains$default((CharSequence)string2, "action_marry_tp", false, WatermarkWidget, null);
                            }
                            try {
                                try {
                                    if (string3 == null) break block37;
                                    if (!bl2) break block38;
                                }
                                catch (Exception exception) {
                                    throw new Exception();
                                }
                                long cfr_ignored_12 = 0x586335182EEAF5FDL ^ l11;
                                VN0csc.I(l12, "marry TeamCommunication " + string);
                                return;
                            }
                            catch (Exception exception) {
                                throw new Exception();
                            }
                        }
                        long cfr_ignored_13 = 0x66A94394ABC4FCC3L ^ l11;
                        bl2 = StringsKt.contains$default((CharSequence)string2, "action_tp", false, WatermarkWidget, null);
                    }
                    try {
                        try {
                            if (string3 == null) break block39;
                            if (!bl2) break block40;
                        }
                        catch (Exception exception) {
                            throw new Exception();
                        }
                        long cfr_ignored_14 = 0x637174918A450D29L ^ l11;
                        VN0csc.I(l12, "tpa " + string);
                        return;
                    }
                    catch (Exception exception) {
                        throw new Exception();
                    }
                }
                long cfr_ignored_15 = 0x64CBFDEF3343F48FL ^ l11;
                ItemUtil07.F(this, n12, n11, string + ": " + string2, false, WatermarkWidget, null, n10);
                bl2 = EntityUtil02.n.p(l10, string);
            }
            try {
                if (bl2) {
                    receivePacket.cancel();
                }
            }
            catch (Exception exception) {
                throw new Exception();
            }
        }
    }

    @NotNull
    public final String M(@NotNull String input, long a10) {
        long l10 = a10 = b ^ a10;
        long l11 = l10 ^ 0x7ACD9214733FL;
        long l12 = l10 ^ 0x291A4A3C393L;
        Intrinsics.checkNotNullParameter(input, (String)((Object)TeamCommunication.b("l", (int)23736, (long)(0x71EF223275B7444EL ^ a10))));
        Object object = input;
        byte[] byArray = ((String)object).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(byArray, (String)((Object)TeamCommunication.b("l", (int)31730, (long)(0x166F792E531BE305L ^ a10))));
        byte[] byArray2 = byArray;
        Object object2 = this.y(l12);
        byte[] byArray3 = ((String)object2).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(byArray3, (String)((Object)TeamCommunication.b("l", (int)9524, (long)(0x37CF3E76E3BBDFBL ^ a10))));
        object = byArray3;
        object2 = new byte[byArray2.length];
        int n10 = byArray2.length;
        CallSite callSite = ReflectionInterop.a("A", (long)4814856816138259786L, (long)a10);
        for (int i10 = 0; i10 < n10; ++i10) {
            object2[i10] = (byte)(byArray2[i10] ^ object[i10 % ((Object)object).length]);
            if (callSite != null) continue;
            ReflectionInterop.a("A", (Object)new int[3], (long)4814819304677343594L, (long)a10);
            break;
        }
        return (String)((Object)TeamCommunication.b("l", (int)176, (long)(0x1D2D1B31FA23187CL ^ a10))) + this.g(l11, (byte[])object2) + (String)((Object)TeamCommunication.b("l", (int)15507, (long)(0x6349822727352451L ^ a10)));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final String z(long a, int a, @NotNull String input) {
        EnumHolder135 = var5_4 = (a << 32 | (long)a << 32 >>> 32) ^ TeamCommunication.b;
        var7_5 = EnumHolder135 ^ 21035086811006L;
        var9_6 = EnumHolder135 ^ 120922142536822L;
        Intrinsics.checkNotNullParameter(input, (String)TeamCommunication.b("l", (int)3766, (long)(8888237524542610066L ^ var5_4)));
        var12_7 = this.A(input, var9_6);
        var14_8 = this.y(var7_5);
        var11_9 = ReflectionInterop.a("A", (long)1025940502866379175L, (long)var5_4);
        Proxy = var14_8.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(Proxy, (String)TeamCommunication.b("l", (int)9524, (long)(251324543966703894L ^ var5_4)));
        var13_10 = Proxy;
        var14_8 = new byte[var12_7.length];
        var15_11 = 0;
        var16_12 = var12_7.length;
        while (var15_11 < var16_12) {
            var14_8[var15_11] = (byte)(var12_7[var15_11] ^ var13_10[var15_11 % var13_10.length]);
            ++var15_11;
lbl18:
            // WatermarkWidget sources

            ** while (var11_9 == null)
lbl19:
            // 1 sources

        }
lbl20:
        // WatermarkWidget sources

        try {
            if (a <= 0L) ** GOTO lbl18
            ShaderManager = new String((byte[])var14_8, Charsets.UTF_8);
            if (a > 0 && ReflectionInterop.a("A", (long)1065046794987834285L, (long)var5_4) == null) {
                ReflectionInterop.a("A", (Object)new String[5], (long)1038671123601237314L, (long)var5_4);
            }
        }
        catch (NumberFormatException Internal36) {
            throw new Exception();
        }
        return ShaderManager;
    }

    @NotNull
    public final String g(long a10, @NotNull byte[] bytes) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(bytes, (String)((Object)TeamCommunication.b("l", (int)31941, (long)(0x50C4E276B398C213L ^ a10))));
        String string = Base64.getEncoder().encodeToString(bytes);
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)TeamCommunication.b("l", (int)31284, (long)(0xEC91E8D04FD44C5L ^ a10))));
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, (char)TeamCommunication.c("d", (int)6202, (long)(0x3FA3A99FED7ECAE4L ^ a10)), (char)TeamCommunication.c("d", (int)21454, (long)(0x65E8167351370115L ^ a10)), false, 4, null), (char)TeamCommunication.c("d", (int)2739, (long)(0xBD476466887D86FL ^ a10)), (char)TeamCommunication.c("d", (int)7960, (long)(0x4FA796C58EFC4DCEL ^ a10)), false, 4, null), (char)TeamCommunication.c("d", (int)31023, (long)(0x606A670307A7ABF8L ^ a10)), (char)TeamCommunication.c("d", (int)14597, (long)(0x372C890B317B6BD8L ^ a10)), false, 4, null);
    }

    @NotNull
    public final byte[] A(@NotNull String string, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)TeamCommunication.b("l", (int)5524, (long)(0x30E4199CA565E0E1L ^ a10))));
        byte[] byArray = Base64.getDecoder().decode(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, (char)TeamCommunication.c("d", (int)29766, (long)(0xD6D2AA0B1CD6D32L ^ a10)), (char)TeamCommunication.c("d", (int)7409, (long)(0xBEC9C65AF920586L ^ a10)), false, 4, null), (char)TeamCommunication.c("d", (int)32080, (long)(0x2C0F5B2AC00EE425L ^ a10)), (char)TeamCommunication.c("d", (int)32730, (long)(0x480D2A0B9AA4E6A1L ^ a10)), false, 4, null), (char)TeamCommunication.c("d", (int)23390, (long)(0x3B82954ED9CFC22FL ^ a10)), (char)TeamCommunication.c("d", (int)20618, (long)(0x2C869F52B6C249FAL ^ a10)), false, 4, null));
        Intrinsics.checkNotNullExpressionValue(byArray, (String)((Object)TeamCommunication.b("l", (int)24768, (long)(0x3904A478559F95BEL ^ a10))));
        return byArray;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final String W(@NotNull String notSolved, long a) {
        block10: {
            block11: {
                var4_3 = (a = TeamCommunication.b ^ a) ^ 28277850414018L;
                Intrinsics.checkNotNullParameter(notSolved, (String)TeamCommunication.b("l", (int)640, (long)(4548638150920850850L ^ a)));
                var7_4 = new AtomicReference<CallSite>(TeamCommunication.b("l", (int)9855, (long)(723612606177372533L ^ a)));
                var6_5 = ReflectionInterop.a("A", (long)1518805433334258312L, (long)a);
                EnumHolder135 = Mc.Y(var4_3).getListedPlayerListEntries();
                Intrinsics.checkNotNullExpressionValue(EnumHolder135, (String)TeamCommunication.b("l", (int)2001, (long)(4763799789735561442L ^ a)));
                var8_6 = EnumHolder135;
                var9_7 = false;
                block6: for (T Proxy : var8_6) lbl-1000:
                // WatermarkWidget sources

                {
                    while (true) {
                        block8: {
                            block9: {
                                var11_9 = Proxy /* !! */ ;
                                var12_10 = (PlayerListEntry)var11_9;
                                var13_11 = false;
                                try {
                                    try {
                                        try {
                                            ShaderManager = var6_5;
                                            if (a <= 0L) break block8;
                                            if (ShaderManager == null) break block9;
                                            Internal36 /* !! */  = notSolved;
                                            ReflectionUtil156 = var12_10.getProfile().name();
                                            EnumHolder136 = ReflectionUtil156;
                                            EnumHolder137 /* !! */  = ReflectionUtil156;
                                            if (a <= 0L) break block10;
                                            Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)TeamCommunication.b("l", (int)15592, (long)(8719484771815486421L ^ a)));
                                            EnumHolder137 /* !! */  = (CharSequence)EnumHolder137 /* !! */ ;
                                            if (var6_5 == null) break block11;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new Exception();
                                        }
                                        if (!StringsKt.contains$default(Internal36 /* !! */ , EnumHolder137 /* !! */ , false, WatermarkWidget, null)) break block9;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new Exception();
                                    }
                                    var7_4.set((CallSite)var12_10.getProfile().name());
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new Exception();
                                }
                            }
                            ShaderManager = var6_5;
                        }
                        if (ShaderManager != null) continue block6;
                        break;
                    }
                    break;
                }
                Proxy /* !! */  = var7_4.get();
                ** while (a < 0L)
lbl54:
                // 1 sources

                EnumHolder137 /* !! */  = Proxy /* !! */ ;
                Internal36 /* !! */  = Proxy /* !! */ ;
            }
            EnumHolder136 = TeamCommunication.b("l", (int)7827, (long)(1303632959155917195L ^ a));
        }
        Intrinsics.checkNotNullExpressionValue(EnumHolder137 /* !! */ , (String)EnumHolder136);
        return (String)Internal36 /* !! */ ;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TeamCommunication.b = KeyCombiner.a(8612786127732654409L, 2750781337177442977L, MethodHandles.lookup().lookupClass()).a(50737390229881L);
                        EnumHolder135 = var20 = TeamCommunication.b ^ 56500736448502L;
                        Proxy = EnumHolder135 ^ 66916491045084L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 82394528109653L;
                        var25_4 = (int)(ShaderManager >>> 32);
                        var26_5 = (int)(ShaderManager << 32 >>> 48);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        var28_7 = EnumHolder135 ^ 93118356855083L;
                        var30_8 = EnumHolder135 ^ 74880602448449L;
                        var32_9 = EnumHolder135 ^ 30220937967350L;
                        TeamCommunication.k = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[49];
                        var16_13 = 0;
                        var15_14 = "\u00e1\u00f3X\u00d2E\u00b6\u00e81\u00a3\u0015?\u00bfvw%\u0011\u0010\u00c4\u00ed\u0001$\u00acF\u00b0\u00c7GS\u008b\u00bd\u0012<\u00d6\u00bc\u0010\u008a\u00f1\u009c\u00bav`\u00e1\u009a\u00ae\u0007\u000f\u00d6F\u00ca\u00cfM\u0010Cq\u00d2}z\u00a4\u00f2\u0083/1\\ \u00d7o\u0098\u00dd\u0010\u00177\u0083?\u00c0\u0014\u00a5\u00cb\u000e!Y\u00ac\u0087U\u00f99\u0010\u00ce F\u00e5\u00ae}]\u00f2[\u00ce\u00d5; \u0018I\u00e0\u0010\u00a1\u00a0R>\u00f6\u00ca\u00b0\u00ce\u00c3\u00ee$}]^\u00a0m\u0018\u00b4\u00dc\u001c\u00e3\u00c6\u00f9xa\u00b2a\u009e\u00c7\u00010\u009f\u008f\u00b2\u00bex}4\u008bRc(\u0003\u0084S\u00cd\u0084\u00d4\u00c7yS\u001eUL\u00ddV\u008d\u00e6[\u00ca\u00fd5\u00d4\u00cb\t\u00c6\u00c8\u00e5\u00cb\u00ce\u00f1]\u00cej\u00a4\u0087+\u009f\u00ac\u00b8\u0001\u00b7(\u00b6\u007f\u00db\u00d0\u009fU{.\u00ec\u00b7\n\u00bb\u0099\u00ca\u00cc\u0003\u00a6V]\u00aa\u00907\u009a\u0002S\u009b\u0006\u00c9VS\u00f4\u0086+o\u00afT\u00ab3\u00cd_\u0018A\u00aa\u008c\u0097Q\u00ce\u00e4\u008b\u00915S$\u00d0\u009f\u00a4\u008c7\u00b2\u00be\u0006\u00a0\u0080\u0003\u00cc \u00f5\u00e9\u00bd\u009b\u0091z\u0004\u000ex\u0013'\u0010\n\u0091\u00d5\u008b\u009e\u000e\u0016\u00bc\u00c6a\u009ai\u00fb\u008f\u008a\u00a5\u0013.,;\u0010\u001fu\u00fd\u009a\u00aa1\u00956\u00f8Qi\u00d2\u00c4\u00d9\u001eW0\u0012\u00caw\u0087d\u00ac\u000f\u00bb\u00ca\u00d6\u00f4\u0012\u00e7\u00b9\r\u00a5\u001a\u0095\u0001\u0094\u00f8z\u00ef\u008e\"GT\u008a\u00ef1\u0099\u00eck\t\u00b1\u00b4\u00cd\u00ce\u00ab\r\f\u00f1\u007f\tI\u001c`\u00b2\u0010\u00c8\u00f1\u00ef$U|\u00c1\u00c5\u0011\u00f0\u009f\u0000\u008dy\u009c\u00f6\u0018\u00aa\u00e6\u000f\u000f\u00db\u00a2.\u008c\\I\u00f0\u00b0m\u00b7T\u001e\u00bf\u00d1\u00ab\u00f2\b\u0012\u00e5o \u00f1qbi \u009e|t\u00f8\u00fd\u00c6{\u000f'\u00f3\u008f\u0007\n\u0093\\x\u00c8i`X\u0094\u00e2n!\u0001\u00efm\u00a0^\u0086~\u00e9\u00b4\u00d4\u00c3\u000f\u0084P\u001di\u00da\u00a2\u009bL\u0005 dV\u0083\u00d5t\u0016\u00bf\u0011\u009dkL\u009d\u0002\u00ff\u000f\u008a\u00e0t\u00b7\u00fa\u0089\u00c4`\u00ed\u00bd\u00f4\u00fdsyou\u00fd\u0096>\u00a0\u0093\u00d3\u00a0[\u00cbS\u00fa\u00df\u00b09\u00b0w\u00d9\u00e2\u0006\u00114\u00ea-\u00d7)W\u0011i2\u000b=0\u0000\u00c0\u000b\u00e9\u00b69\u0015\u00a9\u00b78E\u00e3\u001b\u00a5\u0086R\u0016\u00a1\u00ee_;\u00f6\u00df\u00dd\u00a9\u00f3\u0097\u00d6\u00c9b\u00d1\u009b\u00af\u0092\u001c\u00a7\u00ea?\u00e6\u00ac\u0005\" *\u001b;\u009b\u00c3\u008c\u00d4\u001cL\u0002\u00e2\u00bd\u00bb\u00d1\u00b4\u00aa\u00c2\u00b1\u00d7o_\u001d\u00cct\u0095cX\u00e6\u00f7\u0015\u00cc>TH\u0087\t\u0010\u0005\u00e6\u00fa\u00b6\b\u00a9K\UI\u00a3\u00fc\u00a7\u001b\u00d9u\r\u0098\u00f8F\u00a5\u009f\u00a6\u00f2\u00a5\u00d3\u000e\u0099\"*\u0095\u00ea\"\u00bf\u00a8\u0096\u0083R\u0016\u00b4\u00e1W\u001b\u0082,q\u00e8\u008b\u0019;\r\u009f\u0017\u009b\u001a-R\u00056\u00a8Fw\u0016\u00d1\t\u00f1*7\u00f1\u001f\u0080P\u00a3A\u00d3@\u0080\u00a7\u00e0X\u00df\u009c(\u0004\u00dd\u0015\u00bc\u0099\u00ed\u00db\u00e0\u0002\u00b4\u00f5&L\u00d5\u0007\u001f\u00cd\u0089\u001cS\u00bek(:5\u00b7\u00ef\u00b9\u00dd[]+\u00f9\u00be\u0010\u000b\u00f5\u00bc\u0097A\u000b^\u0089H\u00e6\u00b7c\u00e5z>\u00aa\u00daP\u000b\u0080\u00ff l\u00a8\u00e3\u00fdC\u0086'\u0007\u00fa\u0018y\u009b\u00adc\u000eq\u00e1p\u0098\u00ce\u00beQ\u00f4\u0089\u00ba\u00de\u008b\u00fe3n\u0010D\u00dbeea\u00fd\u00c3\u008a\u00ee\u0005D\u00e3u\u00b6\u00e6S \u00eb]\u00ca\u00c4V$D\u00c6\u0090\u0001.in\u00a75\u007f\u00ab\u00bbZ\u00e6\u00cb\u00c5\u0086e\u008c\u00d2\u00e0#\u008e\u00ec\u00ac\u00a1\u0010^\u00c2W\u001f,\ngBu\u00c916=\u00ebl\u0081\u0010w\u00e4+[~AntiAttack\u001fa\u00fb\u00eb\u0015Z[\u00f1\u00e9\u0018$W\u0011\u000e\u0001\u00fe<\u00a8\u00fa\u00a2\u00a1H\u00b8\u00d70j\u00c6;\u0003\u007fXC\u00c0\u007f\u0010'\u00c4\u00861W\u00036x{z*Q\u009bH&/\u0010\u00b0Lc\u00d1\u00d8\u00d2\u00f5_\u00a4\u00cd\u00b9H\u00a0\u00d5\u0096\u001b0\u00b1\u00cf}\u000b]\u00ba\u00d6\u00143\u00f1\u00f2\u00c8\u00d9\"\u00e3\u008eB7\u00ca\u00ee\u0016i\u00d1\u0095\u0010\u00e9\u00bf]l\u00a7\u009a\u00ee\u00b1\u0092O\u0094~\u00ce8\u00b4\u00f1$bjBl^3\u0010.\u00c5\u00d2\u00cd\u00db\u00b6\u001f\u00cf\u00b6njtA\u00d0\u00b0\u00cf \\\u00d7\u00f5\u0087x\u00a2{\u000b\u0006\u00a5H?\u00c1\u00acDPxR\u00cd\u00f0\u0016\u00b6\u00a2\u00ca\u00b4\u00af:\u001ad\u00ed\u00c2v \u0007\"\u00d4\u00abP\u0015b38\u00fa\u000e\u00d7P\u0012\u001d\u00bc\u0002\u000bd\u00a9[c\u00a7v\u00e5\u00b2\u00176i\u00aa)5\u00187+\u001f\u00ea\u00e9@\u00dbu\u00d3\n\u00bc\u00efG\u00eb\u008e\u0013\u008f\u0014\bA\u00a7\u00f3\u00f9T \u00ef^$\u00df\u00e3\u0011\u00f3\u001b\u001a\"\u001ev\u00db\u00ef\u00c8\u009fjRJ\u00dc/\u00bf\u00fe\u00c4\u00c3\u00ce\u0007\u00b6P\u0019O~0\u001d\rw\u00eb\u008e\u00eb%\u00bb\u00cf\u00e9o\u0094\u00ab\u00d7\"\u009aw\u00af\u00d2\u001c\u00bb\u00fd\u00e7\u00ce\u00de\u0002\u00d8\u00b5NL\u0000\u0002\u00feh\u00d3\u00ae\u00f9\u00dc\u0013\u00a6g_\u00b2k\u00d8\u00c2%\u001e #6\u00e3\u00fc\u00a5\u00a6q\u00ff\u00e7\u00cb\u0013E\u001b\u00a4\u00af\u001ereJ\u00fcU\u00eay\u00a8\u00f7\u0095\u00bf\u00e8X\u00a2)|\u0010\u00db<V\u00d9\u00b5\u0083\u00e9\u00f3&\u00e0\u00e6y\u00d0\u0019>\u00d2\u0010\u00b83\u00c1\u008b \u001fM@\u00db\u0088r\u00b1R\u00bb\u0091\u00d5 wZZ,\u00f6\u0091^\u00d7n9~{\u00a9\u0083U\u0094 \u00b20F:\u00a3C\u00ff\u00fc\u00cd>\u008e\u0004n\u0004\u00e6\u0010\u00c4\u00c5?\r\u00a3{8\u00eaQ\u001b,\u00f6\u001fNE\u0095\u0018?K\u00e7\u0087W?JAV\u00c5\u00cc\u008a\u0097\u00c6\u00e2a$\u00c4\u0015\u0015\u00e6\u0085\r\u0092\u0018\n\u001d\u00d9V\u00db\u00fd\u009e\u00a2{\u009a\u00d0jg\u00be+\u00e1\u00a4:\u0093\u00e9\n\u00adp\u009b\u0010;T\u00ee\b\u000b@\u0081\u00d6\u001e\u00ca\"&\u00c0k\u0085\u0005\u0010@K\u0016\u00fb\u0000,3\u00b5\u00cb\u00bd*w\u0087\u00b2&\u0095\u0010\u00abB\u00c7\u0013\u0088T]7\u00f5\u00d7\u0092\u00db\u00dbl\u00ae,\u0010\u00c7\u0090\u00e7\u00c3\u007fc\u00da5\u0000uz be\u00a4\u00e28\u001fG\u0006\u00ab\u00e2yh\u008dJz\u0086B\u00d3\b\u00d4Cq` \u00e6)mvZ\u0004\u00d4\u0004\u00db\u00b8~\u00d4`\u0016\u00c4\u00abm\u00e0=\u0093P\b\u0013\u00f2\u009bAz\u00e8\u00c58\u0005\u008a\u0016U\u00a9\u0094\u00e7\u0010\u007f\u0090\u009c\u00fdM\u00c7Q\u00a6\u00006:P\u00f6t.\u0018";
                        var17_15 = "\u00e1\u00f3X\u00d2E\u00b6\u00e81\u00a3\u0015?\u00bfvw%\u0011\u0010\u00c4\u00ed\u0001$\u00acF\u00b0\u00c7GS\u008b\u00bd\u0012<\u00d6\u00bc\u0010\u008a\u00f1\u009c\u00bav`\u00e1\u009a\u00ae\u0007\u000f\u00d6F\u00ca\u00cfM\u0010Cq\u00d2}z\u00a4\u00f2\u0083/1\\ \u00d7o\u0098\u00dd\u0010\u00177\u0083?\u00c0\u0014\u00a5\u00cb\u000e!Y\u00ac\u0087U\u00f99\u0010\u00ce F\u00e5\u00ae}]\u00f2[\u00ce\u00d5; \u0018I\u00e0\u0010\u00a1\u00a0R>\u00f6\u00ca\u00b0\u00ce\u00c3\u00ee$}]^\u00a0m\u0018\u00b4\u00dc\u001c\u00e3\u00c6\u00f9xa\u00b2a\u009e\u00c7\u00010\u009f\u008f\u00b2\u00bex}4\u008bRc(\u0003\u0084S\u00cd\u0084\u00d4\u00c7yS\u001eUL\u00ddV\u008d\u00e6[\u00ca\u00fd5\u00d4\u00cb\t\u00c6\u00c8\u00e5\u00cb\u00ce\u00f1]\u00cej\u00a4\u0087+\u009f\u00ac\u00b8\u0001\u00b7(\u00b6\u007f\u00db\u00d0\u009fU{.\u00ec\u00b7\n\u00bb\u0099\u00ca\u00cc\u0003\u00a6V]\u00aa\u00907\u009a\u0002S\u009b\u0006\u00c9VS\u00f4\u0086+o\u00afT\u00ab3\u00cd_\u0018A\u00aa\u008c\u0097Q\u00ce\u00e4\u008b\u00915S$\u00d0\u009f\u00a4\u008c7\u00b2\u00be\u0006\u00a0\u0080\u0003\u00cc \u00f5\u00e9\u00bd\u009b\u0091z\u0004\u000ex\u0013'\u0010\n\u0091\u00d5\u008b\u009e\u000e\u0016\u00bc\u00c6a\u009ai\u00fb\u008f\u008a\u00a5\u0013.,;\u0010\u001fu\u00fd\u009a\u00aa1\u00956\u00f8Qi\u00d2\u00c4\u00d9\u001eW0\u0012\u00caw\u0087d\u00ac\u000f\u00bb\u00ca\u00d6\u00f4\u0012\u00e7\u00b9\r\u00a5\u001a\u0095\u0001\u0094\u00f8z\u00ef\u008e\"GT\u008a\u00ef1\u0099\u00eck\t\u00b1\u00b4\u00cd\u00ce\u00ab\r\f\u00f1\u007f\tI\u001c`\u00b2\u0010\u00c8\u00f1\u00ef$U|\u00c1\u00c5\u0011\u00f0\u009f\u0000\u008dy\u009c\u00f6\u0018\u00aa\u00e6\u000f\u000f\u00db\u00a2.\u008c\\I\u00f0\u00b0m\u00b7T\u001e\u00bf\u00d1\u00ab\u00f2\b\u0012\u00e5o \u00f1qbi \u009e|t\u00f8\u00fd\u00c6{\u000f'\u00f3\u008f\u0007\n\u0093\\x\u00c8i`X\u0094\u00e2n!\u0001\u00efm\u00a0^\u0086~\u00e9\u00b4\u00d4\u00c3\u000f\u0084P\u001di\u00da\u00a2\u009bL\u0005 dV\u0083\u00d5t\u0016\u00bf\u0011\u009dkL\u009d\u0002\u00ff\u000f\u008a\u00e0t\u00b7\u00fa\u0089\u00c4`\u00ed\u00bd\u00f4\u00fdsyou\u00fd\u0096>\u00a0\u0093\u00d3\u00a0[\u00cbS\u00fa\u00df\u00b09\u00b0w\u00d9\u00e2\u0006\u00114\u00ea-\u00d7)W\u0011i2\u000b=0\u0000\u00c0\u000b\u00e9\u00b69\u0015\u00a9\u00b78E\u00e3\u001b\u00a5\u0086R\u0016\u00a1\u00ee_;\u00f6\u00df\u00dd\u00a9\u00f3\u0097\u00d6\u00c9b\u00d1\u009b\u00af\u0092\u001c\u00a7\u00ea?\u00e6\u00ac\u0005\" *\u001b;\u009b\u00c3\u008c\u00d4\u001cL\u0002\u00e2\u00bd\u00bb\u00d1\u00b4\u00aa\u00c2\u00b1\u00d7o_\u001d\u00cct\u0095cX\u00e6\u00f7\u0015\u00cc>TH\u0087\t\u0010\u0005\u00e6\u00fa\u00b6\b\u00a9K\UI\u00a3\u00fc\u00a7\u001b\u00d9u\r\u0098\u00f8F\u00a5\u009f\u00a6\u00f2\u00a5\u00d3\u000e\u0099\"*\u0095\u00ea\"\u00bf\u00a8\u0096\u0083R\u0016\u00b4\u00e1W\u001b\u0082,q\u00e8\u008b\u0019;\r\u009f\u0017\u009b\u001a-R\u00056\u00a8Fw\u0016\u00d1\t\u00f1*7\u00f1\u001f\u0080P\u00a3A\u00d3@\u0080\u00a7\u00e0X\u00df\u009c(\u0004\u00dd\u0015\u00bc\u0099\u00ed\u00db\u00e0\u0002\u00b4\u00f5&L\u00d5\u0007\u001f\u00cd\u0089\u001cS\u00bek(:5\u00b7\u00ef\u00b9\u00dd[]+\u00f9\u00be\u0010\u000b\u00f5\u00bc\u0097A\u000b^\u0089H\u00e6\u00b7c\u00e5z>\u00aa\u00daP\u000b\u0080\u00ff l\u00a8\u00e3\u00fdC\u0086'\u0007\u00fa\u0018y\u009b\u00adc\u000eq\u00e1p\u0098\u00ce\u00beQ\u00f4\u0089\u00ba\u00de\u008b\u00fe3n\u0010D\u00dbeea\u00fd\u00c3\u008a\u00ee\u0005D\u00e3u\u00b6\u00e6S \u00eb]\u00ca\u00c4V$D\u00c6\u0090\u0001.in\u00a75\u007f\u00ab\u00bbZ\u00e6\u00cb\u00c5\u0086e\u008c\u00d2\u00e0#\u008e\u00ec\u00ac\u00a1\u0010^\u00c2W\u001f,\ngBu\u00c916=\u00ebl\u0081\u0010w\u00e4+[~AntiAttack\u001fa\u00fb\u00eb\u0015Z[\u00f1\u00e9\u0018$W\u0011\u000e\u0001\u00fe<\u00a8\u00fa\u00a2\u00a1H\u00b8\u00d70j\u00c6;\u0003\u007fXC\u00c0\u007f\u0010'\u00c4\u00861W\u00036x{z*Q\u009bH&/\u0010\u00b0Lc\u00d1\u00d8\u00d2\u00f5_\u00a4\u00cd\u00b9H\u00a0\u00d5\u0096\u001b0\u00b1\u00cf}\u000b]\u00ba\u00d6\u00143\u00f1\u00f2\u00c8\u00d9\"\u00e3\u008eB7\u00ca\u00ee\u0016i\u00d1\u0095\u0010\u00e9\u00bf]l\u00a7\u009a\u00ee\u00b1\u0092O\u0094~\u00ce8\u00b4\u00f1$bjBl^3\u0010.\u00c5\u00d2\u00cd\u00db\u00b6\u001f\u00cf\u00b6njtA\u00d0\u00b0\u00cf \\\u00d7\u00f5\u0087x\u00a2{\u000b\u0006\u00a5H?\u00c1\u00acDPxR\u00cd\u00f0\u0016\u00b6\u00a2\u00ca\u00b4\u00af:\u001ad\u00ed\u00c2v \u0007\"\u00d4\u00abP\u0015b38\u00fa\u000e\u00d7P\u0012\u001d\u00bc\u0002\u000bd\u00a9[c\u00a7v\u00e5\u00b2\u00176i\u00aa)5\u00187+\u001f\u00ea\u00e9@\u00dbu\u00d3\n\u00bc\u00efG\u00eb\u008e\u0013\u008f\u0014\bA\u00a7\u00f3\u00f9T \u00ef^$\u00df\u00e3\u0011\u00f3\u001b\u001a\"\u001ev\u00db\u00ef\u00c8\u009fjRJ\u00dc/\u00bf\u00fe\u00c4\u00c3\u00ce\u0007\u00b6P\u0019O~0\u001d\rw\u00eb\u008e\u00eb%\u00bb\u00cf\u00e9o\u0094\u00ab\u00d7\"\u009aw\u00af\u00d2\u001c\u00bb\u00fd\u00e7\u00ce\u00de\u0002\u00d8\u00b5NL\u0000\u0002\u00feh\u00d3\u00ae\u00f9\u00dc\u0013\u00a6g_\u00b2k\u00d8\u00c2%\u001e #6\u00e3\u00fc\u00a5\u00a6q\u00ff\u00e7\u00cb\u0013E\u001b\u00a4\u00af\u001ereJ\u00fcU\u00eay\u00a8\u00f7\u0095\u00bf\u00e8X\u00a2)|\u0010\u00db<V\u00d9\u00b5\u0083\u00e9\u00f3&\u00e0\u00e6y\u00d0\u0019>\u00d2\u0010\u00b83\u00c1\u008b \u001fM@\u00db\u0088r\u00b1R\u00bb\u0091\u00d5 wZZ,\u00f6\u0091^\u00d7n9~{\u00a9\u0083U\u0094 \u00b20F:\u00a3C\u00ff\u00fc\u00cd>\u008e\u0004n\u0004\u00e6\u0010\u00c4\u00c5?\r\u00a3{8\u00eaQ\u001b,\u00f6\u001fNE\u0095\u0018?K\u00e7\u0087W?JAV\u00c5\u00cc\u008a\u0097\u00c6\u00e2a$\u00c4\u0015\u0015\u00e6\u0085\r\u0092\u0018\n\u001d\u00d9V\u00db\u00fd\u009e\u00a2{\u009a\u00d0jg\u00be+\u00e1\u00a4:\u0093\u00e9\n\u00adp\u009b\u0010;T\u00ee\b\u000b@\u0081\u00d6\u001e\u00ca\"&\u00c0k\u0085\u0005\u0010@K\u0016\u00fb\u0000,3\u00b5\u00cb\u00bd*w\u0087\u00b2&\u0095\u0010\u00abB\u00c7\u0013\u0088T]7\u00f5\u00d7\u0092\u00db\u00dbl\u00ae,\u0010\u00c7\u0090\u00e7\u00c3\u007fc\u00da5\u0000uz be\u00a4\u00e28\u001fG\u0006\u00ab\u00e2yh\u008dJz\u0086B\u00d3\b\u00d4Cq` \u00e6)mvZ\u0004\u00d4\u0004\u00db\u00b8~\u00d4`\u0016\u00c4\u00abm\u00e0=\u0093P\b\u0013\u00f2\u009bAz\u00e8\u00c58\u0005\u008a\u0016U\u00a9\u0094\u00e7\u0010\u007f\u0090\u009c\u00fdM\u00c7Q\u00a6\u00006:P\u00f6t.\u0018".length();
                        var14_16 = 16;
                        var13_17 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_17;
                            ReflectionUtil157 = var15_14.substring(EnumHolder137, EnumHolder137 + var14_16);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = TeamCommunication.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "6\u00fbW-\u0000]niL\u000b[\u0098\u00fb6\u00e1\u0010D\u009c0\u00c4R6`0 \u00fd\u0004\u009ef\u00ee\u00a0hl\u00ce6e\u00e3\u008dt\u0093_\u00bb\u00de\u00a6\u0018\u0094\u00f9\u0092\u00d4&\u00fc\u0094\u0081t\u00fc[\u0097";
                            var17_15 = "6\u00fbW-\u0000]niL\u000b[\u0098\u00fb6\u00e1\u0010D\u009c0\u00c4R6`0 \u00fd\u0004\u009ef\u00ee\u00a0hl\u00ce6e\u00e3\u008dt\u0093_\u00bb\u00de\u00a6\u0018\u0094\u00f9\u0092\u00d4&\u00fc\u0094\u0081t\u00fc[\u0097".length();
                            var14_16 = 24;
                            var13_17 = -1;
lbl48:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_17;
                                ReflectionUtil157 = var15_14.substring(ItemUtil10, ItemUtil10 + var14_16);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl53:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = TeamCommunication.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl65:
                        // 1 sources

                        ** continue;
                    }
                }
                TeamCommunication.c = var18_12;
                TeamCommunication.d = new String[49];
                TeamCommunication.n = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v12 = v12;
                    v12[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[16];
                var3_22 = 0;
                var4_23 = "p\u0003\u00f249\u001a\u00a8\u009d\u00aa\u001d\u00d6\u00ac\u00e2\u00d5\u001d\u0016\u00b5D\u0011lT\u00a2H\u00f9\u0090-\u0087\u00bcy7\u0089)MJ\u00f9M\u00f6\u00b6G\u0097\u00d8\u008bcu\u00997\u00b8\u00c99\u00c3\u0086\u0006\u008f>\u00a2K*\\$\u0012:\u0086\u001di\u008b\u00e5\u00d6+\u00fc\u008c\u00104\u0097\u0084'\u00a3F\u00a3\u00c8\u00afN\u00a2Ac\u00e12i\u00c5ul\u000b\f\u008bF\u00bfjd~\u0011\u000f\u001eGF\u00cd\u00b4\u00cf\u0090@\u0015\u00a3\u008b\u00cf";
                var5_24 = "p\u0003\u00f249\u001a\u00a8\u009d\u00aa\u001d\u00d6\u00ac\u00e2\u00d5\u001d\u0016\u00b5D\u0011lT\u00a2H\u00f9\u0090-\u0087\u00bcy7\u0089)MJ\u00f9M\u00f6\u00b6G\u0097\u00d8\u008bcu\u00997\u00b8\u00c99\u00c3\u0086\u0006\u008f>\u00a2K*\\$\u0012:\u0086\u001di\u008b\u00e5\u00d6+\u00fc\u008c\u00104\u0097\u0084'\u00a3F\u00a3\u00c8\u00afN\u00a2Ac\u00e12i\u00c5ul\u000b\f\u008bF\u00bfjd~\u0011\u000f\u001eGF\u00cd\u00b4\u00cf\u0090@\u0015\u00a3\u008b\u00cf".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v13 = var6_21;
                    v14 = var3_22++;
                    v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "<#\u0092\u001d\u009e}\u00c6\u0088\u001b\u00ea\u00b1*\u00dd$\u00d6\u00c6";
                    var5_24 = "<#\u0092\u001d\u009e}\u00c6\u0088\u001b\u00ea\u00b1*\u00dd$\u00d6\u00c6".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v13 = var6_21;
                        v14 = var3_22++;
                        v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl105:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v15;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v17 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl118:
                // 1 sources

                ** continue;
            }
        }
        TeamCommunication.l = var6_21;
        TeamCommunication.m = new Integer[16];
        var41_29 = new KProperty[4];
        5340260288511849058L ^ var20;
        4798237003601513034L ^ var20;
        var41_29[0] = Reflection.property1(new PropertyReference1Impl(TeamCommunication.class, "xorKey", "getXorKey()Ljava/lang/String;", 0));
        2107056550088816470L ^ var20;
        7083623524162713615L ^ var20;
        var41_29[1] = Reflection.property1(new PropertyReference1Impl(TeamCommunication.class, "sendCoords", "getSendCoords()Lsu/catlean/Bind;", 0));
        484883692299796180L ^ var20;
        614958630038514597L ^ var20;
        var41_29[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(TeamCommunication.class, "tpHere", "getTpHere()Lsu/catlean/Bind;", 0));
        7536764775941734454L ^ var20;
        8678988855622710574L ^ var20;
        var41_29[3] = Reflection.property1(new PropertyReference1Impl(TeamCommunication.class, "marryTp", "getMarryTp()Z", 0));
        TeamCommunication.g = var41_29;
        TeamCommunication.f = new TeamCommunication(var32_9);
        8598451012913840372L ^ var20;
        7022059566740221629L ^ var20;
        3017300515624887222L ^ var20;
        TeamCommunication.W = SettingFactory.P(TeamCommunication.f, "key", var28_7, "catlean", null, null, 12, null);
        1783399984609058717L ^ var20;
        6511074766431039514L ^ var20;
        7748572404466354613L ^ var20;
        var34_30 = null;
        var35_31 = 12;
        var36_32 = null;
        var37_33 = null;
        var38_34 = new Bind(0, var25_4, (char)var26_5, false, (char)var27_6, false, 7, null);
        var39_35 = "send-coords";
        var40_36 = TeamCommunication.f;
        TeamCommunication.Q = SettingFactory.b(var22Fixall, var40_36, var39_35, (char)var23_2, var38_34, var37_33, var36_32, var35_31, var34_30, (short)var24_3);
        4484767070694177487L ^ var20;
        7689615715890369135L ^ var20;
        7748572404466354613L ^ var20;
        var34_30 = null;
        var35_31 = 12;
        var36_32 = null;
        var37_33 = null;
        var38_34 = new Bind(0, var25_4, (char)var26_5, false, (char)var27_6, false, 7, null);
        var39_35 = "TeamCommunication-here";
        var40_36 = TeamCommunication.f;
        TeamCommunication.e = SettingFactory.b(var22Fixall, var40_36, var39_35, (char)var23_2, var38_34, var37_33, var36_32, var35_31, var34_30, (short)var24_3);
        2760436628944380812L ^ var20;
        7748572404466354613L ^ var20;
        TeamCommunication.Y = SettingFactory.R(TeamCommunication.f, "marry-TeamCommunication", false, null, null, 12, var30_8, null);
        TeamCommunication.i = new AtomicBoolean(false);
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B2D;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TeamCommunication", exception);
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
            TeamCommunication.d[n11] = TeamCommunication.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TeamCommunication.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TeamCommunication" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x370A;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TeamCommunication", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TeamCommunication.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TeamCommunication.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TeamCommunication" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TeamCommunication.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TeamCommunication.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

