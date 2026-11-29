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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.ScreenEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.PacketUtil01;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.SignEditScreenAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;

public final class AutoSign
extends ModuleBase {
    @NotNull
    public static final AutoSign M;
    static final /* synthetic */ KProperty[] S;
    @NotNull
    private static final LambdaFn37 e;
    @NotNull
    private static final LambdaFn37 Y;
    @NotNull
    private static final LambdaFn37 x;
    @NotNull
    private static final LambdaFn37 Q;
    @NotNull
    private static final LambdaFn37 N;
    @NotNull
    private static final BooleanSetting m;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;

    private AutoSign(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x67D8A0929387L;
        long cfr_ignored_0 = 0x6EE6D261055E9780L ^ l10;
        super(l11, "auto-sign", CategoryRegistry.m(), null, 4, null);
    }

    private final String y(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x18D5BBE38DFEL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (String)e.k((short)n10, this, S[0], (short)n11, n12);
    }

    private final String V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x556F61A664DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)Y.k((short)n10, this, S[1], (short)n11, n12);
    }

    private final String G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x36D1B285D066L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)x.k((short)n10, this, S[WatermarkWidget], (short)n11, n12);
    }

    private final String j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x655D77DF5D23L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)Q.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final String H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xF692AB202C9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)N.k((short)n10, this, S[4], (short)n11, n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2DE61481C589L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, S[5], (short)n11, n12);
    }

    @Flow
    public final void H(@NotNull ScreenEvent e10) {
        int n10;
        long l10;
        block33: {
            boolean bl2;
            SignEditScreenAccessor signEditScreenAccessor;
            long l11;
            int n11;
            int n12;
            int n13;
            long l12;
            long l13;
            long l14;
            int n14;
            int n15;
            int n16;
            long l15;
            long l16;
            long l17;
            block34: {
                Screen screen;
                long l18;
                int n17;
                long l19;
                long l20;
                long l21;
                long l22;
                int n18;
                int n19;
                int n20;
                block32: {
                    long l23 = l10 = b ^ 0x39EB955D4EAFL;
                    l17 = l23 ^ 0x26910551A74L;
                    l16 = l23 ^ 0x53F9EB12CF10L;
                    l15 = l23 ^ 0x3D4D0FBAA2B0L;
                    long l24 = l23 ^ 0x1FDF8547D263L;
                    n16 = (int)(l24 >>> 48);
                    n15 = (int)(l24 << 16 >>> 48);
                    n14 = (int)(l24 << 32 >>> 32);
                    l14 = l23 ^ 0x3FFDF0DAA20AL;
                    long l25 = l23 ^ 0x1317E62B5EC8L;
                    n20 = (int)(l25 >>> 48);
                    n19 = (int)(l25 << 16 >>> 32);
                    n18 = (int)(l25 << 48 >>> 48);
                    l22 = l23 ^ 0x6E46CFB4E151L;
                    l13 = l23 ^ 0x7EDEFD82158AL;
                    l21 = l23 ^ 0xE4D4E71DA3FL;
                    l20 = l23 ^ 0x3DCA0AEE6C14L;
                    l19 = l23 ^ 0x26FDACEA79FBL;
                    long l26 = l23 ^ 0x13CE0388318CL;
                    n17 = (int)(l26 >>> 48);
                    l18 = l26 << 16 >>> 16;
                    l12 = l23 ^ 0x35873443832EL;
                    long l27 = l23 ^ 0x76FBD45A40BFL;
                    n13 = (int)(l27 >>> 32);
                    n12 = (int)(l27 << 32 >>> 40);
                    n11 = (int)(l27 << 56 >>> 56);
                    l11 = l23 ^ 0x537A6C0B746FL;
                    Intrinsics.checkNotNullParameter(e10, "e");
                    n10 = 101;
                    try {
                        try {
                            screen = e10.getScreen();
                            if (n10 == 0) break block32;
                            if (!(screen instanceof SignEditScreen)) break block33;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Screen screePhaseWidget = e10.getScreen();
                        screen = screePhaseWidget;
                        long cfr_ignored_0 = 0x8DF658FA5F5D815L ^ l10;
                        Intrinsics.checkNotNull(screePhaseWidget, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.SignEditScreenAccessor");
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                signEditScreenAccessor = (SignEditScreenAccessor)screen;
                try {
                    try {
                        e10.cancel();
                        VN0csc.G((Packet)new UpdateSignC2SPacket(signEditScreenAccessor.getSign().getPos(), signEditScreenAccessor.isIsFrontText(), this.O((char)n20, n19, this.y((char)n17, l18), n18), this.O((char)n20, n19, this.V(l21), n18), this.O((char)n20, n19, this.G(l20), n18), this.O((char)n20, n19, this.j(l22), n18)), l12);
                        bl2 = this.f(l19);
                        if (n10 == 0) break block34;
                        if (!bl2) break block33;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = signEditScreenAccessor.getSign().getText(true).isGlowing();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (!bl2) {
                Hand hand;
                HandSwingC2SPacket handSwingC2SPacket;
                HandSwingC2SPacket handSwingC2SPacket2;
                Hand hand2;
                ClientPlayerEntity clientPlayerEntity;
                ClientPlayerInteractionManager clientPlayerInteractionManager;
                boolean bl3;
                boolean bl4;
                boolean bl5;
                block35: {
                    boolean bl6;
                    Item[] itemArray = new Item[1];
                    long cfr_ignoredFixall = 0x2AA10B45F31E5F1BL ^ l10;
                    Intrinsics.checkNotNullExpressionValue(Items.GLOW_INK_SAC, "GLOW_INK_SAC");
                    SearchInvResult s12 = ItemUtil.I.b(itemArray, l17);
                    try {
                        ClientPlayerEntity clientPlayerEntity2 = Mc.H((short)((short)n16), (short)((short)n15), (int)n14).player;
                        Intrinsics.checkNotNull(clientPlayerEntity2);
                        bl6 = clientPlayerEntity2.getOffHandStack().getItem() == Items.GLOW_INK_SAC;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl5 = bl6;
                    ClientPlayerEntity clientPlayerEntity3 = Mc.H((short)((short)n16), (short)((short)n15), (int)n14).player;
                    Intrinsics.checkNotNull(clientPlayerEntity3);
                    bl4 = clientPlayerEntity3.isSneaking();
                    try {
                        block36: {
                            try {
                                try {
                                    try {
                                        bl3 = s12.y();
                                        if (n10 == 0) break block35;
                                        if (bl3) break block36;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = bl5;
                                    if (n10 == 0) break block35;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl3) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        ItemUtil.I.f(n13, n12, (byte)n11);
                        s12.t(l14);
                        bl3 = bl4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl3) {
                        PacketUtil01.W.x(l11, false);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                try {
                    clientPlayerInteractionManager = Mc.r(l16);
                    clientPlayerEntity = Mc.f(l15);
                    hand2 = bl5 ? Hand.OFF_HAND : Hand.MAIN_HAND;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                try {
                    clientPlayerInteractionManager.interactBlock(clientPlayerEntity, hand2, new BlockHitResult(signEditScreenAccessor.getSign().getPos().toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, signEditScreenAccessor.getSign().getPos(), false));
                    if (bl4) {
                        PacketUtil01.W.x(l11, true);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                try {
                    HandSwingC2SPacket handSwingC2SPacket3;
                    handSwingC2SPacket2 = handSwingC2SPacket3;
                    handSwingC2SPacket = handSwingC2SPacket3;
                    hand = bl5 ? Hand.OFF_HAND : Hand.MAIN_HAND;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                handSwingC2SPacket2(hand);
                VN0csc.G((Packet)handSwingC2SPacket, l12);
                ItemUtil.I.q(l13);
            }
        }
        try {
            if (n10 == 0) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-6803030388959911379L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final String O(char c10, int n10, String string, int n11) {
        long l10;
        long l11 = l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x79B6030D62BEL;
        int n12 = (int)(l12 >>> 48);
        int n13 = (int)(l12 << 16 >>> 48);
        int n14 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x621B14930E66L;
        long l14 = l11 ^ 0x3A9D04D5C68BL;
        int n15 = (int)(l14 >>> 32);
        int n16 = (int)(l14 << 32 >>> 48);
        int n17 = (int)(l14 << 48 >>> 48);
        Object object = AutoSign.b("z", (int)10617, (long)(0x37871250A8FBDFDBL ^ l10));
        try {
            String string2 = new SimpleDateFormat(this.H(l13)).format(new Date());
            Intrinsics.checkNotNullExpressionValue(string2, (String)((Object)AutoSign.b("z", (int)3304, (long)(0x577F6C610B197A56L ^ l10))));
            object = string2;
        }
        catch (Exception exception) {
            ItemUtil07.F(this, n15, n16, Formatting.RED + (String)((Object)AutoSign.b("z", (int)7885, (long)(0x1F2F79A68785E87EL ^ l10))), false, WatermarkWidget, null, n17);
        }
        CallSite callSite = AutoSign.b("z", (int)4158, (long)(0x7097BEB242D66688L ^ l10));
        String string3 = Mc.H((short)n12, (short)n13, n14).getSession().getUsername();
        Intrinsics.checkNotNullExpressionValue(string3, (String)((Object)AutoSign.b("z", (int)5152, (long)(0x20241720012DE29AL ^ l10))));
        return StringsKt.replace$default(StringsKt.replace$default(string, (String)((Object)callSite), string3, false, 4, null), (String)((Object)AutoSign.b("z", (int)3230, (long)(0x32790A71A065FA3AL ^ l10))), (String)object, false, 4, null);
    }

    private final boolean u(long l10) {
        boolean bl2;
        block14: {
            block16: {
                block15: {
                    long l11 = l10 = b ^ l10;
                    long l12 = l11 ^ 0xD9563CE8D6EL;
                    long l13 = l11 ^ 0x3E1227513B45L;
                    long l14 = l11 ^ 0x10162E3766DDL;
                    int n10 = (int)(l14 >>> 48);
                    long l15 = l14 << 16 >>> 16;
                    long l16 = l11 ^ 0x6D9EE20BB600L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-695425043354799499L, (long)l10);
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl2 = StringsKt.contains$default((CharSequence)this.y((char)n10, l15), (CharSequence)((Object)AutoSign.b("z", (int)30753, (long)(0x7855BEFB399BE916L ^ l10))), false, WatermarkWidget, null);
                                                if (callSite != false) break block14;
                                                if (bl2) break block15;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = StringsKt.contains$default((CharSequence)this.V(l12), (CharSequence)((Object)AutoSign.b("z", (int)3230, (long)(0x32796FC00B901DB6L ^ l10))), false, WatermarkWidget, null);
                                            if (callSite != false) break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (bl2) break block15;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl2 = StringsKt.contains$default((CharSequence)this.G(l13), (CharSequence)((Object)AutoSign.b("z", (int)3230, (long)(0x32796FC00B901DB6L ^ l10))), false, WatermarkWidget, null);
                                    if (callSite != false) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (bl2) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = StringsKt.contains$default((CharSequence)this.j(l16), (CharSequence)((Object)AutoSign.b("z", (int)3230, (long)(0x32796FC00B901DB6L ^ l10))), false, WatermarkWidget, null);
                            if (callSite != false) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block14;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Q() {
        long l10 = b ^ 0x60019FFF0CA1L;
        long l11 = l10 ^ 0x2F4C477CFB4AL;
        return M.u(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoSign.b = KeyCombiner.a(-7551820279198574366L, 7486190491675120994L, MethodHandles.lookup().lookupClass()).a(182603102473544L);
                        EnumHolder135 = var20 = AutoSign.b ^ 24219300862721L;
                        var22Fixall = EnumHolder135 ^ 42889380795386L;
                        var24_2 = EnumHolder135 ^ 66187879116510L;
                        var26_3 = EnumHolder135 ^ 49031885968820L;
                        AutoSign.f = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[32];
                        var16_7 = 0;
                        var15_8 = "6\u00bd\u00beR\t\u00d3'\u00b1 CIG\u00ba\u0017\u00d4\u00c1 \u0093\u0098\u00db\u00c7\u00d5\u00f8\u00f5+\u00e3\u00ca\u00d86\u00cfv\u00f06\b@\u00cc \u00f4e{E\u00e8\u0017\u0011\u00a4\u008b\\\rn\u0010\u00d5\u00f6\u00c5\u00e5\u00bc\u00a2\AutoGapple\u00c8a\u00d1\u00fd\u00be3B\u00d2 m\u00bf\u0018\u00cck\u009c^x\u00a0Ox\u00f6=f\u00b7\u00f8\u009be\u00dd\u00cbz\u00fa`\u0088hW\u00e7\u00aa\u0019>\u00fct\u0010\u0086\u00b0\u00eaR\u0010\u00f3Sl\u0011\u009a\u00ccADk\u00b2*83p\u00f1]\u0081\u00da\u00ba\u00f4\u0005H\u0010\u00b5\u008b0\u00c5\u00b6\u00a8\u000f.\u00ff\u00cc:\u00d5}PkX\u0017OV\u00ed\u0005\b%\u00f5\u00e2\u00fd&U\u0017\u00a8gm\u0017^\u00e8\b\u000b9\u00ed\u0004\u008d\u0003\u00d6\"\u0012\u0010\u0015:\u0010\u0016\u008b\u00bf\u00ee\u00e2\u00fbYe\u0081\u0088\u00ac\u00c4\u0096\u0018H~|^4\u00bb<\u00ddt\u00bf\u008b\u0013\u00e1\u00c3<K\u00f4\u0096y\u00d3(dS\u0096\u0088\u0017\u00e0\u00af(iTYcs_X\u000fb\u00b1\u007f\u00f6*\u00a5v\u00ea+%%\u00fb\u00fb\u0095\u000e\u0016.\u00d3\u00f2\u0013<y<\u0004x?\u0084/\u00c4\u00a5\u0015\u000f#*#\u0006n\u00d2\n\u0086\u0016t]\u00e6>p(\u00bf\u0099\u00de\u0002t\u00f5\u00e4y\u0085#R\u009f\u00ee}\u00c252\u00d3\u00ad\u00cf\u0002\u0092\u0012J;\u0088\u00cc\u00daw\u00f4\u00f0_\u00b4g^\u001d\u00a5\u00c7\u00e7\u00d2\u00b9f\u0085WF\u008e0\r+w\u00ec\u0007\u008aG\u00bf\u00b6\u00e8Q\u00b7@T#\u0010\u001c\u00d07\\\u00d5q\u00d5\b\u008f\u00a7\u00bct\u0094\u00e1\u0010\u0012O\u001f\u0082A\u00a8b\u00d7\u00b7\u00b1b\u001e.\u00db\u00fb\u00d604\u00be[cy:DG[9\u00dd\u00e7\u001f\u0018\u0089\u001a)6\u00cf\u00aa\u00b9\u009d2p\u0089\u00f8&K}\u00b0\u00f3\rA\u00f3\u00af\u009f/t\u001cM\u0092]\u0019)\t\u00dc_C\u0018\u00fcR\u00acI\u0097P\u0018n\u00cb\u00b6\u000f\u00a1\u00a0D\u0093\u00d4^\u0006o%\u009dZ\u00cdW j\u00f9\u00e3\u0097|t \u0011\u00faJ\u00a7\u00fc\u00ee\u00a8\u00d2\u00a8\r\u00a4\u0085\u00bb\u009f\u0000\u00c7\u00ea\u0098#e\t$\u00fa\u0094\u00f10\u000b\u00811\u00c9RZ\u00c3p\u00e5\u00d6\u00f9\u00c7UrE\u00b8\u00e9l\u00f9\u0087\u0096\u000e\u00bd\u00e3acw|\u00f9\u00dfMa\u0010\u00ef3\u00ca\u009e\u00a9\u0016\u000b{<\u001d\u00d5\u00e0\u00e9\u0085\u00f98\u00b5\u00e3\u00af`\n\u0091y\u00a9\u00cf\u009b\u0094\u00aa\u000b/xW\u00c2\f7\u00a0M\n#\u00eb\u00c5\u008d>\u00d0Kw\r\u00faOB-E\u0085\u00d6\u0085Q\u0089I\u00f3\u00a7\u00e8P\u008c.\u00e1\u00a7`\u00caNO\u00a5g\u0010):c\u0087\u00e8\u00d1\u00051d\u0085-\u00a1t\u00b4\u001b\" u\u00c6&@\u008b\u0018\u00bc%\u001d\u009c\u00e6^l\u00b4\u0086\u00ccv\u007f\u0001H\u00e4\u00fc\u00aa\u00bc!\u008c\u00ca\u00cd\f\u00af\u000fw\u0018\u001b\u00b9\u00ec\u009b\u00045\u00e73\u00dd9I\u001c\u00f7\u00f9w\u00b5J\u0007\u00c2\u00a7\u00e6\u001b\u0086\u00008b\u001e\u008a\u00b9\u00ed\u00d0v2\u0095r3\u00da\u00f4y\u00daW\u008d\u00851\u00a8\u001e\u0085\u00d2_\u000ea\u00ad\u00f4^`\u0015k8BG\u00f1\u0011\u00ef\u00bb\u00cf\u0094\u00e2>\u00ce\u00cfn\u008b\u0082.\u00f4\u00ee\u00e2\u00ca\u0097\u00c9\u00a18\u001d4*\u0006\\\u00c8\u00cf\u008d\u00cc\u008e9\u0013\u00da#\u00a0\u0017@SoilRipper\u00d3(j{'\u00f9\u00ed\u008a\u00c6\u00aaF\u00c4\u00fbB\u00b4\u00a0\u0091\u00c9+J\u00a5\u00dd\u008d\u00f7\u00b4\u00f2\u0018\u00c1\u000f\u00f8+\u00c7T7\u00f7\u008aJ \u00b0-N\u00bb\u0081\u0081\u007fF#\u00aa0\u00ac+\u008e\u00f6yAC#\u008dM<\b\u0089M\u00f3\u00a2\u00d2\n\u0015\u000e\u0085\u0018t&\u00aeg\u00bb\u007f\u0003\u00ed\u00d2\u00d3\u0016\u0095\u0014\u00bc\u008f2\u00d4\u00f8\u00fb\u009ecd\u00c6\u001b\u0010\u00d6\u001e\u0085\u00e8\u00da\u00b7\u00b6\u00df&\\v\u00a8]\u0015\u00b6\u00a6\u0010\u0017\u001f\u0000z\u0094\u00b6u\u001f\u00cf\u001c,\u0004J6\u001ap \u00ab\u00bf\u00d7\u009cd\u00ab\b\u0017N\u00c7\u0013\u00a7{\u0014\u00e6I\u00e3\u00d0w\u00f8\u009e\u0090\u00f52\u000f\u00fbyU\u00d7o\u0012\u00a3\u0010|\u00ba<d\u0085Z\u0000\u00df\u0012?*\u009c\u00feN\u00e3\u0081\u0018%,V5:\t}\u001a\u0006\u001e?L\u00dfl\u0096%\u00a8\u0091\u009c\u0080\u0010\u0015\u0098\u00b3\u0018G\u00df\u0080\u00f3\u009d\u0018v\u00b6\u00af\u009dq\u00bf\u0013Z~e\u00d5\u00c6\u00cc\u0093^\u008f\u0084^\u0010\u0014vBy\u008b:\u00a90\u0017\u00eaV\u00e6X\u0093\u00fa\u000f\u0010\u0002<\u00d3\u0086\u00f4\u0095\u00d4\u00ff\u0092\u0082\u00fa\u00f4\nN\u00b2\u000b";
                        var17_9 = "6\u00bd\u00beR\t\u00d3'\u00b1 CIG\u00ba\u0017\u00d4\u00c1 \u0093\u0098\u00db\u00c7\u00d5\u00f8\u00f5+\u00e3\u00ca\u00d86\u00cfv\u00f06\b@\u00cc \u00f4e{E\u00e8\u0017\u0011\u00a4\u008b\\\rn\u0010\u00d5\u00f6\u00c5\u00e5\u00bc\u00a2\AutoGapple\u00c8a\u00d1\u00fd\u00be3B\u00d2 m\u00bf\u0018\u00cck\u009c^x\u00a0Ox\u00f6=f\u00b7\u00f8\u009be\u00dd\u00cbz\u00fa`\u0088hW\u00e7\u00aa\u0019>\u00fct\u0010\u0086\u00b0\u00eaR\u0010\u00f3Sl\u0011\u009a\u00ccADk\u00b2*83p\u00f1]\u0081\u00da\u00ba\u00f4\u0005H\u0010\u00b5\u008b0\u00c5\u00b6\u00a8\u000f.\u00ff\u00cc:\u00d5}PkX\u0017OV\u00ed\u0005\b%\u00f5\u00e2\u00fd&U\u0017\u00a8gm\u0017^\u00e8\b\u000b9\u00ed\u0004\u008d\u0003\u00d6\"\u0012\u0010\u0015:\u0010\u0016\u008b\u00bf\u00ee\u00e2\u00fbYe\u0081\u0088\u00ac\u00c4\u0096\u0018H~|^4\u00bb<\u00ddt\u00bf\u008b\u0013\u00e1\u00c3<K\u00f4\u0096y\u00d3(dS\u0096\u0088\u0017\u00e0\u00af(iTYcs_X\u000fb\u00b1\u007f\u00f6*\u00a5v\u00ea+%%\u00fb\u00fb\u0095\u000e\u0016.\u00d3\u00f2\u0013<y<\u0004x?\u0084/\u00c4\u00a5\u0015\u000f#*#\u0006n\u00d2\n\u0086\u0016t]\u00e6>p(\u00bf\u0099\u00de\u0002t\u00f5\u00e4y\u0085#R\u009f\u00ee}\u00c252\u00d3\u00ad\u00cf\u0002\u0092\u0012J;\u0088\u00cc\u00daw\u00f4\u00f0_\u00b4g^\u001d\u00a5\u00c7\u00e7\u00d2\u00b9f\u0085WF\u008e0\r+w\u00ec\u0007\u008aG\u00bf\u00b6\u00e8Q\u00b7@T#\u0010\u001c\u00d07\\\u00d5q\u00d5\b\u008f\u00a7\u00bct\u0094\u00e1\u0010\u0012O\u001f\u0082A\u00a8b\u00d7\u00b7\u00b1b\u001e.\u00db\u00fb\u00d604\u00be[cy:DG[9\u00dd\u00e7\u001f\u0018\u0089\u001a)6\u00cf\u00aa\u00b9\u009d2p\u0089\u00f8&K}\u00b0\u00f3\rA\u00f3\u00af\u009f/t\u001cM\u0092]\u0019)\t\u00dc_C\u0018\u00fcR\u00acI\u0097P\u0018n\u00cb\u00b6\u000f\u00a1\u00a0D\u0093\u00d4^\u0006o%\u009dZ\u00cdW j\u00f9\u00e3\u0097|t \u0011\u00faJ\u00a7\u00fc\u00ee\u00a8\u00d2\u00a8\r\u00a4\u0085\u00bb\u009f\u0000\u00c7\u00ea\u0098#e\t$\u00fa\u0094\u00f10\u000b\u00811\u00c9RZ\u00c3p\u00e5\u00d6\u00f9\u00c7UrE\u00b8\u00e9l\u00f9\u0087\u0096\u000e\u00bd\u00e3acw|\u00f9\u00dfMa\u0010\u00ef3\u00ca\u009e\u00a9\u0016\u000b{<\u001d\u00d5\u00e0\u00e9\u0085\u00f98\u00b5\u00e3\u00af`\n\u0091y\u00a9\u00cf\u009b\u0094\u00aa\u000b/xW\u00c2\f7\u00a0M\n#\u00eb\u00c5\u008d>\u00d0Kw\r\u00faOB-E\u0085\u00d6\u0085Q\u0089I\u00f3\u00a7\u00e8P\u008c.\u00e1\u00a7`\u00caNO\u00a5g\u0010):c\u0087\u00e8\u00d1\u00051d\u0085-\u00a1t\u00b4\u001b\" u\u00c6&@\u008b\u0018\u00bc%\u001d\u009c\u00e6^l\u00b4\u0086\u00ccv\u007f\u0001H\u00e4\u00fc\u00aa\u00bc!\u008c\u00ca\u00cd\f\u00af\u000fw\u0018\u001b\u00b9\u00ec\u009b\u00045\u00e73\u00dd9I\u001c\u00f7\u00f9w\u00b5J\u0007\u00c2\u00a7\u00e6\u001b\u0086\u00008b\u001e\u008a\u00b9\u00ed\u00d0v2\u0095r3\u00da\u00f4y\u00daW\u008d\u00851\u00a8\u001e\u0085\u00d2_\u000ea\u00ad\u00f4^`\u0015k8BG\u00f1\u0011\u00ef\u00bb\u00cf\u0094\u00e2>\u00ce\u00cfn\u008b\u0082.\u00f4\u00ee\u00e2\u00ca\u0097\u00c9\u00a18\u001d4*\u0006\\\u00c8\u00cf\u008d\u00cc\u008e9\u0013\u00da#\u00a0\u0017@SoilRipper\u00d3(j{'\u00f9\u00ed\u008a\u00c6\u00aaF\u00c4\u00fbB\u00b4\u00a0\u0091\u00c9+J\u00a5\u00dd\u008d\u00f7\u00b4\u00f2\u0018\u00c1\u000f\u00f8+\u00c7T7\u00f7\u008aJ \u00b0-N\u00bb\u0081\u0081\u007fF#\u00aa0\u00ac+\u008e\u00f6yAC#\u008dM<\b\u0089M\u00f3\u00a2\u00d2\n\u0015\u000e\u0085\u0018t&\u00aeg\u00bb\u007f\u0003\u00ed\u00d2\u00d3\u0016\u0095\u0014\u00bc\u008f2\u00d4\u00f8\u00fb\u009ecd\u00c6\u001b\u0010\u00d6\u001e\u0085\u00e8\u00da\u00b7\u00b6\u00df&\\v\u00a8]\u0015\u00b6\u00a6\u0010\u0017\u001f\u0000z\u0094\u00b6u\u001f\u00cf\u001c,\u0004J6\u001ap \u00ab\u00bf\u00d7\u009cd\u00ab\b\u0017N\u00c7\u0013\u00a7{\u0014\u00e6I\u00e3\u00d0w\u00f8\u009e\u0090\u00f52\u000f\u00fbyU\u00d7o\u0012\u00a3\u0010|\u00ba<d\u0085Z\u0000\u00df\u0012?*\u009c\u00feN\u00e3\u0081\u0018%,V5:\t}\u001a\u0006\u001e?L\u00dfl\u0096%\u00a8\u0091\u009c\u0080\u0010\u0015\u0098\u00b3\u0018G\u00df\u0080\u00f3\u009d\u0018v\u00b6\u00af\u009dq\u00bf\u0013Z~e\u00d5\u00c6\u00cc\u0093^\u008f\u0084^\u0010\u0014vBy\u008b:\u00a90\u0017\u00eaV\u00e6X\u0093\u00fa\u000f\u0010\u0002<\u00d3\u0086\u00f4\u0095\u00d4\u00ff\u0092\u0082\u00fa\u00f4\nN\u00b2\u000b".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSign.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00ce\u0083\"\u00d6\u000b\u00d5\u00de\u0001\u00d7^\u00d7\u00ba\u0081\u0095\u0082\u00d4 3\u00ee\u00a3\u00e81\u00f03\u00ac\u00a0\u00ca\u0093\u008e\u00f3\u000e\u00e4\u00ecs\u001c\n\u008c\u0084\u00b5}\u0002\u0089\u00e4\u00e0\u00f7\u00ad\u00b0\u0094\u009b";
                            var17_9 = "\u00ce\u0083\"\u00d6\u000b\u00d5\u00de\u0001\u00d7^\u00d7\u00ba\u0081\u0095\u0082\u00d4 3\u00ee\u00a3\u00e81\u00f03\u00ac\u00a0\u00ca\u0093\u008e\u00f3\u000e\u00e4\u00ecs\u001c\n\u008c\u0084\u00b5}\u0002\u0089\u00e4\u00e0\u00f7\u00ad\u00b0\u0094\u009b".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSign.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoSign.c = var18_6;
                AutoSign.d = new String[32];
                var1_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_14 = 1; var2_14 < 8; ++var2_14) {
                    v10 = v10;
                    v10[var2_14] = (byte)(var20 << var2_14 * 8 >>> 56);
                }
                var1_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_15 = new long[3];
                var4_16 = 0;
                var5_17 = "/\u00c54\u00e8\u0091\u0018\u0016\u00fa\u00a3\u00cd\u009e\u00f0\u00ee\u00a5\u00caK\u00af\u0011'\u0091\u009b\u0086Z\u0013";
                var6_18 = "/\u00c54\u00e8\u0091\u0018\u0016\u00fa\u00a3\u00cd\u009e\u00f0\u00ee\u00a5\u00caK\u00af\u0011'\u0091\u009b\u0086Z\u0013".length();
                var3_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var0_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var3_19 < var6_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
            v11 = var4_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        var28_23 = new KProperty[(int)var0_15[0]];
        8631158873585632252L ^ var20;
        8808685087231121925L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "line1", "getLine1()Ljava/lang/String;", 0));
        7251147532775989793L ^ var20;
        5212242851108948633L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "line2", "getLine2()Ljava/lang/String;", 0));
        7547309486632289957L ^ var20;
        2782749150751095476L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "line3", "getLine3()Ljava/lang/String;", 0));
        4440799355203047695L ^ var20;
        8929276608851027100L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "line4", "getLine4()Ljava/lang/String;", 0));
        8532856282134779048L ^ var20;
        4437806024803662786L ^ var20;
        var28_23[4] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "dateFormat", "getDateFormat()Ljava/lang/String;", 0));
        3022209613719550894L ^ var20;
        3686992565157002800L ^ var20;
        var28_23[5] = Reflection.property1(new PropertyReference1Impl(AutoSign.class, "glow", "getGlow()Z", 0));
        AutoSign.S = var28_23;
        AutoSign.M = new AutoSign(var22Fixall);
        5267686154238918590L ^ var20;
        4660636577932702810L ^ var20;
        AutoSign.e = SettingFactory.P(AutoSign.M, "line1", var24_2, "<player>", null, null, (int)var0_15[1], null);
        931990640597351635L ^ var20;
        8076031359788866523L ^ var20;
        AutoSign.Y = SettingFactory.P(AutoSign.M, "line2", var24_2, "was here", null, null, (int)var0_15[WatermarkWidget], null);
        4167733017665288883L ^ var20;
        2853723344795127385L ^ var20;
        AutoSign.x = SettingFactory.P(AutoSign.M, "line3", var24_2, "<------------->", null, null, (int)var0_15[WatermarkWidget], null);
        8238427571070527793L ^ var20;
        3637012894926839625L ^ var20;
        AutoSign.Q = SettingFactory.P(AutoSign.M, "line4", var24_2, "<date>", null, null, (int)var0_15[WatermarkWidget], null);
        8809234360974670353L ^ var20;
        1378577035378469032L ^ var20;
        AutoSign.N = SettingFactory.P(AutoSign.M, "date-format", var24_2, "dd/MM/yyyy", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 4, null);
        6951080354058802568L ^ var20;
        AutoSign.m = SettingFactory.R(AutoSign.M, "glowing", false, null, null, (int)var0_15[WatermarkWidget], var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x66DA;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoSign", exception);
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
            AutoSign.d[n11] = AutoSign.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoSign.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoSign" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSign.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

