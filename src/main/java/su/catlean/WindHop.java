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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.KeyMappingAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder106;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.LambdaFn41;

public final class WindHop
extends ModuleBase {
    @NotNull
    public static final WindHop N;
    static final KProperty[] t;
    @NotNull
    private static final LambdaFn41 Q;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private WindHop(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x4FA8D8AC58C3L;
        long cfr_ignored_0 = 0x1138F371AA42F203L ^ l10;
        super(l11, "wind-hop", CategoryRegistry.E(), null, 4, null);
    }

    private final EnumHolder134 J(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x190FC34A72FEL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder134)((Object)Q.k((short)n10, this, t[0], (short)n11, n12));
    }

    private final void t(long l10, EnumHolder134 uw2) {
        long l11 = (l10 = b ^ l10) ^ 0x40BE24962626L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Q.P(this, n10, t[0], (short)n11, (Object)uw2, (short)n12);
    }

    @Override
    public void a(long l10) {
        block10: {
            CallSite callSite;
            block9: {
                KeyBinding keyBinding;
                block8: {
                    long l11 = l10;
                    long l12 = l11 ^ 0x555258559A18L;
                    long l13 = l11 ^ 0x2C622F204869L;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 48);
                    int n12 = (int)(l13 << 32 >>> 32);
                    callSite = ReflectionInterop.a("A", (long)4286850691137800553L, (long)l10);
                    try {
                        try {
                            KeyBinding keyBinding2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey;
                            keyBinding = keyBinding2;
                            Intrinsics.checkNotNull(keyBinding2, (String)((Object)WindHop.b("q", (int)29455, (long)(0x28A8518B6E9ED99FL ^ l10))));
                            if (callSite != null) break block8;
                            if (RenderUtil01.O(((KeyMappingAccessor)keyBinding).getKey().getCode(), l12)) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        keyBinding = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                keyBinding.setPressed(false);
            }
            try {
                Object object = callSite;
                if (l10 >= 0L) {
                    if (object == null) break block10;
                    object = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)object, (long)4295576812387104807L, (long)l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow(priority=-10)
    private final void I(PlayerUpdateEvent playerUpdateEvent) {
        block29: {
            boolean bl2;
            CallSite callSite;
            long l10;
            int n10;
            long l11;
            long l12;
            long l13;
            int n11;
            int n12;
            int n13;
            long l14;
            block27: {
                long l15;
                block25: {
                    block26: {
                        long l16 = l14 = b ^ 0x12AEC49E3E1EL;
                        long l17 = l16 ^ 0x67771511FC13L;
                        n13 = (int)(l17 >>> 48);
                        n12 = (int)(l17 << 16 >>> 32);
                        n11 = (int)(l17 << 48 >>> 48);
                        l13 = l16 ^ 0x76CC794B9A6L;
                        long l18 = l16 ^ 0x25FE4D69C975L;
                        int n14 = (int)(l18 >>> 48);
                        int n15 = (int)(l18 << 16 >>> 48);
                        int n16 = (int)(l18 << 32 >>> 32);
                        l15 = l16 ^ 0x787529D57F57L;
                        l12 = l16 ^ 0x3EE2369B36B4L;
                        l11 = l16 ^ 0x5BAE7D1726A3L;
                        long l19 = l16 ^ 0x7211F214A8A7L;
                        n10 = (int)(l19 >>> 56);
                        l10 = l19 << 8 >>> 8;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-5016453212037609355L, (long)l14);
                        Mc.H((short)((short)n14), (short)((short)n15), (int)n16).options.jumpKey.setPressed(true);
                        callSite = callSite2;
                        try {
                            bl2 = Mc.f(l13).getItemCooldownManager().isCoolingDown(Items.WIND_CHARGE.getDefaultStack());
                            if (callSite != null) break block25;
                            if (!bl2) break block26;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    bl2 = Mc.f(l13).isOnGround();
                }
                try {
                    block28: {
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite != null) break block27;
                                        if (bl2) break block28;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl2 = Mc.i((char)n13, n12, (short)n11).getBlockCollisions((Entity)Mc.f(l13), Mc.f(l13).getBoundingBox().offset(0.0, -1.0, 0.0)).iterator().hasNext();
                                    if (callSite != null) break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl2) break block28;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            long cfr_ignored_0 = 0x4DE25E8A707B2C96L ^ l14;
                            this.s(l11, new Rotation(Mc.f(l13).getYaw(), 90.0f, l15, false, null, 12, null));
                            if (callSite == null) break block29;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Mc.f((long)l13).horizontalCollision;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (bl2) {
                BlockPos blockPos = BlockPos.ofFloored((Position)((Position)this.W(l12, (Entity)Mc.f(l13))));
                long cfr_ignoredFixall = 0xEED3E6AADEDD7A3L ^ l14;
                Intrinsics.checkNotNullExpressionValue(blockPos, "containing(...)");
                BlockPos blockPos2 = blockPos;
                Iterable iterable3 = EnumHolder106.H;
                boolean bl3 = false;
                Iterable iterable2 = iterable3;
                Collection collection = new ArrayList();
                boolean bl4 = false;
                for (Object t10 : iterable2) {
                    boolean bl5;
                    block32: {
                        block31: {
                            Direction direction;
                            Direction directioPhaseWidget;
                            block30: {
                                Direction direction3 = (Direction)t10;
                                boolean bl6 = false;
                                try {
                                    try {
                                        try {
                                            if (callSite != null) break block29;
                                            directioPhaseWidget = direction3;
                                            direction = Direction.UP;
                                            if (callSite != null) break block30;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (directioPhaseWidget == direction) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    directioPhaseWidget = direction3;
                                    direction = Direction.DOWN;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (directioPhaseWidget == direction) break block31;
                                bl5 = true;
                                break block32;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl5 = false;
                    }
                    if (!bl5) continue;
                    collection.add(t10);
                    if (callSite == null) continue;
                    break;
                }
                for (Iterable iterable3 : (List)collection) {
                    block33: {
                        Vec3d vec3d;
                        BlockPos blockPos3;
                        long cfr_ignored_2 = 0x5338952722E895FCL ^ l14;
                        Intrinsics.checkNotNullExpressionValue(blockPos2.offset((Direction)iterable3), "relative(...)");
                        try {
                            if (callSite != null) break block33;
                            if (Mc.i((char)n13, n12, (short)n11).getBlockState(blockPos3).isReplaceable()) continue;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_3 = 0x2307E29E1BEFF186L ^ l14;
                        Intrinsics.checkNotNullExpressionValue(blockPos3.toCenterPos().add(0.0, -0.5, 0.0), "add(...)");
                        this.s(l11, Rotation.g.Q((byte)n10, l10, vec3d));
                    }
                    if (callSite == null) continue;
                }
            }
        }
    }

    private final void s(long l10, Rotation qq2) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x106EB9AA8F7L;
        long l13 = l11 ^ 0x149F684D9E53L;
        long l14 = l11 ^ 0x1EF3BF012FFFL;
        long l15 = l11 ^ 0x6E5AE791D2CL;
        long l16 = l15 >>> 16;
        int n10 = (int)(l15 << 48 >>> 48);
        SearchInvResult s12 = ItemUtil.I.M(WindHop::k, l12, this.J(l16, (short)n10));
        try {
            if (s12.y()) {
                InputManager.Z.l(l13, new LambdaFn25(l14, qq2, (int)WindHop.c("w", (int)14912, (long)(0x7A591C754DD12CC4L ^ l10)), () -> WindHop.B(s12)));
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean k(ItemStack itemStack) {
        long l10 = b ^ 0x7B30324EAD67L;
        long cfr_ignored_0 = 0x2609C74F592175F7L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.WIND_CHARGE);
    }

    private static final Unit V() {
        long l10;
        long l11 = l10 = b ^ 0x4B5F59615B02L;
        long l12 = l11 ^ 0x56576192FD24L;
        long l13 = l11 ^ 0x29FACF4E8014L;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        long cfr_ignored_0 = 0x7D4799EE68FFEB0FL ^ l10;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, 6, l14, null);
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
        return Unit.INSTANCE;
    }

    private static final Unit B(SearchInvResult s12) {
        long l10;
        long l11 = l10 = b ^ 0x5B6D9F6DBA0AL;
        long l12 = l11 ^ 0x709271113A29L;
        long l13 = l12 >>> 16;
        int n10 = (int)(l12 << 48 >>> 48);
        long l14 = l11 ^ 0x3B4C778D7E0L;
        int n11 = (int)(l14 >>> 32);
        int n12 = (int)(l14 << 32 >>> 56);
        int n13 = (int)(l14 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n11, (byte)n12, n13, N.J(l13, (short)n10), WindHop::V);
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WindHop.b = KeyCombiner.a(-4036970355149271538L, 7195675000949351925L, MethodHandles.lookup().lookupClass()).a(40570037733364L);
                        EnumHolder135 = var20 = WindHop.b ^ 117896930015913L;
                        var22Fixall = EnumHolder135 ^ 126386833381448L;
                        Proxy = EnumHolder135 ^ 125676984301846L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = (int)(Proxy << 32 >>> 48);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        WindHop.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[9];
                        var16_8 = 0;
                        var15_9 = "\u00dey\u00d1\u00c3\u00e5\u00cf4%z\u00fd\u008e\b\\\u00d8\u00bf\u001b\u0081L\u00cf\u008f\u00dd>\u0087E\t\u00d9\u00b9]\u00a6\u00de#\u00bd \u0019\u00a6l\u00fe@\u0017\t\u008e\u0087\u00f4\u00fe\u00c3\u00f5b+]_^\u0087\u0019\u0096\u00dal\u00d3|!\u00ac\u00f6\u008d\u00a4n\u00af \u00e4\u00ea}zrHY\u007f\u00f9q\u00a3\u0097S\u00aej7g\u00cd\u00d6\u00a3\u007fxW\u009c\u00d4\u00d7t\u00ff\u00b5%\u001a\u00fe8\u0081\u0098^\u009f,\u0007\u00e5\u009euw\u00be\u00f9\u0010\u00f2\u00b7c\u00a5E\u00ae2\u00b2\u00d4\u0015\u00a4c[\u00ec\u00e4p\u00e3cN/\u0012\u00df0\u00a6\u00b8^g\u0086e\u0099\u00dc3q\u0095\u00cf-\u00aa\u000e\u009c\u00d0/\u00e7[ \u0001\u00fbp\u00f0\u00c4\u001e\u00b2J\u0092\u0018J\u0088\u00c3 \u00cc\u00a2\u0017\u00e59\u00b7\u00e9)7\u00ba\u00cf\u009e\b@\u0013\u0019\u00d4M\u0088\u00d5\u00adz*@\u00dc\u0085y\u00d7\u0002\u00f9@!\u0081\u0080\u0096A\u008cu\u00ef\u00a1\u009e'e\u00ffy*Q\u00e8-\u00c4B5\u0005\u00d4\u0089Z H\u000fp\u00fd\u0015No\u00bf'\u000b\u00d3\u00b4tt\u0085\u00bfj\r\u00909\u00ee\u0091/\u00ef\u00babO\u00d6\u00daqm\u00b9\u00a0\u0085\u0006Qq\u00d8I^\u00a0\u00da\u00cbJ\u009b\u00a3\u001ff^\u0087\u001ed#h\u0003o\u00cf;\u0085\u000f\u00c1\u00cd\u00f3K\u00cd\u008cg\u00b7\u009b\u00ec\f\u009c\u00fa\u00d9B=z\u001e)\u00d7\u00d1\u00a4\u00b3\u00d1\u0001\u00ceq\u00e5\u0002\u00a2\u00c4Z\u00a6B\u00f8\u00eeH\u001c F\u00d0\u0097\u0015\u0016\u00df$\b\u00c9\u0015\u00a7\u00a9\u00cc\u0093\u00d5\u00e4\u00be?\u00e3\u009f\u00fa'\u00dc\u00f9 3\u0093\u0019\u0004t\u000b\u00b4";
                        var17_10 = "\u00dey\u00d1\u00c3\u00e5\u00cf4%z\u00fd\u008e\b\\\u00d8\u00bf\u001b\u0081L\u00cf\u008f\u00dd>\u0087E\t\u00d9\u00b9]\u00a6\u00de#\u00bd \u0019\u00a6l\u00fe@\u0017\t\u008e\u0087\u00f4\u00fe\u00c3\u00f5b+]_^\u0087\u0019\u0096\u00dal\u00d3|!\u00ac\u00f6\u008d\u00a4n\u00af \u00e4\u00ea}zrHY\u007f\u00f9q\u00a3\u0097S\u00aej7g\u00cd\u00d6\u00a3\u007fxW\u009c\u00d4\u00d7t\u00ff\u00b5%\u001a\u00fe8\u0081\u0098^\u009f,\u0007\u00e5\u009euw\u00be\u00f9\u0010\u00f2\u00b7c\u00a5E\u00ae2\u00b2\u00d4\u0015\u00a4c[\u00ec\u00e4p\u00e3cN/\u0012\u00df0\u00a6\u00b8^g\u0086e\u0099\u00dc3q\u0095\u00cf-\u00aa\u000e\u009c\u00d0/\u00e7[ \u0001\u00fbp\u00f0\u00c4\u001e\u00b2J\u0092\u0018J\u0088\u00c3 \u00cc\u00a2\u0017\u00e59\u00b7\u00e9)7\u00ba\u00cf\u009e\b@\u0013\u0019\u00d4M\u0088\u00d5\u00adz*@\u00dc\u0085y\u00d7\u0002\u00f9@!\u0081\u0080\u0096A\u008cu\u00ef\u00a1\u009e'e\u00ffy*Q\u00e8-\u00c4B5\u0005\u00d4\u0089Z H\u000fp\u00fd\u0015No\u00bf'\u000b\u00d3\u00b4tt\u0085\u00bfj\r\u00909\u00ee\u0091/\u00ef\u00babO\u00d6\u00daqm\u00b9\u00a0\u0085\u0006Qq\u00d8I^\u00a0\u00da\u00cbJ\u009b\u00a3\u001ff^\u0087\u001ed#h\u0003o\u00cf;\u0085\u000f\u00c1\u00cd\u00f3K\u00cd\u008cg\u00b7\u009b\u00ec\f\u009c\u00fa\u00d9B=z\u001e)\u00d7\u00d1\u00a4\u00b3\u00d1\u0001\u00ceq\u00e5\u0002\u00a2\u00c4Z\u00a6B\u00f8\u00eeH\u001c F\u00d0\u0097\u0015\u0016\u00df$\b\u00c9\u0015\u00a7\u00a9\u00cc\u0093\u00d5\u00e4\u00be?\u00e3\u009f\u00fa'\u00dc\u00f9 3\u0093\u0019\u0004t\u000b\u00b4".length();
                        var14_11 = 32;
                        var13_12 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_12;
                            EnumHolder137 = var15_9.substring(EnumHolder136, EnumHolder136 + var14_11);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = WindHop.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "x\u001d\u000e\u008f\u00e1!`\f\u001b\u00e6{*e\u00e7\u00c6\u00fb\u0010\u00fc\u00a8w\u00ddl\u0010\u00fcvp\u00e4\u0092\u00d7\u008a\u00fdU\u0004";
                            var17_10 = "x\u001d\u000e\u008f\u00e1!`\f\u001b\u00e6{*e\u00e7\u00c6\u00fb\u0010\u00fc\u00a8w\u00ddl\u0010\u00fcvp\u00e4\u0092\u00d7\u008a\u00fdU\u0004".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_12;
                                EnumHolder137 = var15_9.substring(RenderUtil08, RenderUtil08 + var14_11);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = WindHop.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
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
                WindHop.c = var18_7;
                WindHop.d = new String[9];
                WindHop.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v11 = v11;
                    v11[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[4];
                var3_17 = 0;
                var4_18 = "y!\u00c6\u0091@\u00f4\u001a}\u009d;\u008e/u\u0088\t\u00de";
                var5_19 = "y!\u00c6\u0091@\u00f4\u001a}\u009d;\u008e/u\u0088\t\u00de".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v12 = var6_16;
                    v13 = var3_17++;
                    v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\fd<;\u00edQ\u00b8\u0084\u009cJ\r\u000e\u00c6\u001dE\u00d7";
                    var5_19 = "\fd<;\u00edQ\u00b8\u0084\u009cJ\r\u000e\u00c6\u001dE\u00d7".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v12 = var6_16;
                        v13 = var3_17++;
                        v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v14;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v16 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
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
        WindHop.f = var6_16;
        WindHop.g = new Integer[4];
        var27_24 = new KProperty[1];
        5260682713696916023L ^ var20;
        281074022945345970L ^ var20;
        var27_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(WindHop.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        WindHop.t = var27_24;
        WindHop.N = new WindHop(var24_2, (short)var25_3, (short)var26_4);
        8534415232375589672L ^ var20;
        5984484742699152442L ^ var20;
        WindHop.Q = SettingFactory.M((ModuleApi)WindHop.N, "switch", EnumHolder134.SILENT_FULL, null, null, 12, null, var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1025;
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
                throw new RuntimeException("su/catlean/WindHop", exception);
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
            WindHop.d[n11] = WindHop.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WindHop.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WindHop" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xE38;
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
                throw new RuntimeException("su/catlean/WindHop", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WindHop.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WindHop.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WindHop" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindHop.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindHop.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

