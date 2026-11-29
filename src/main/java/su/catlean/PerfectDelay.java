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
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder38;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.LocalPlayerAccessor;
import su.catlean.TridentBoost;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class PerfectDelay
extends ModuleBase {
    @NotNull
    public static final PerfectDelay g;
    static final KProperty[] u;
    @NotNull
    private static final LambdaFn41 B;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting C;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map k;

    private PerfectDelay(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x65012D2256A1L;
        long cfr_ignored_0 = 0xDF14D7ED609379AL ^ l10;
        super(l11, "perfect-delay", CategoryRegistry.e(), null, 4, null);
    }

    private final EnumHolder38 M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6A291F8F8952L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder38)((Object)B.k((short)n10, this, u[0], (short)n11, n12));
    }

    private final boolean I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x34FD62CD32AAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, u[1], (short)n11, n12);
    }

    private final boolean h(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x1AA59E1C108CL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n11, this, u[WatermarkWidget], (short)n12, n13);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xAF9A8C01DF1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, u[3], (short)n11, n12);
    }

    @Flow
    private final void U(PlayerUpdateEvent playerUpdateEvent) {
        block64: {
            EnumHolder38 ee2;
            EnumHolder38 ee3;
            int n10;
            int n11;
            int n12;
            long l10;
            block65: {
                long l11;
                block66: {
                    ClientPlayerEntity clientPlayerEntity;
                    boolean bl2;
                    long l12;
                    block63: {
                        block60: {
                            block61: {
                                int n13;
                                long l13;
                                block62: {
                                    int n14;
                                    long l14;
                                    block58: {
                                        block59: {
                                            long l15;
                                            int n15;
                                            int n16;
                                            int n17;
                                            block54: {
                                                block55: {
                                                    int n18;
                                                    int n19;
                                                    block56: {
                                                        block57: {
                                                            long l16 = l12 = b ^ 0x4E3AB643D47BL;
                                                            long l17 = l16 ^ 0x763333B53B57L;
                                                            l11 = l16 ^ 0x16E384FAAFF4L;
                                                            long l18 = l16 ^ 0x5C3F691A0DBAL;
                                                            int n20 = (int)(l18 >>> 32);
                                                            int n21 = (int)(l18 << 32 >>> 48);
                                                            int n22 = (int)(l18 << 48 >>> 48);
                                                            l10 = l16 ^ 0x50EF94154324L;
                                                            l13 = l16 ^ 0x3E5B70BD2E84L;
                                                            long l19 = l16 ^ 0x3823A6763DF9L;
                                                            long l20 = l16 ^ 0x727D1EE833F7L;
                                                            n12 = (int)(l20 >>> 48);
                                                            n11 = (int)(l20 << 16 >>> 48);
                                                            n10 = (int)(l20 << 32 >>> 32);
                                                            long l21 = l16 ^ 0x666F0569362AL;
                                                            n17 = (int)(l21 >>> 48);
                                                            n16 = (int)(l21 << 16 >>> 48);
                                                            n15 = (int)(l21 << 32 >>> 32);
                                                            l14 = l16 ^ 0x4837F9B8140CL;
                                                            l15 = l16 ^ 0x77E1DCE64A9AL;
                                                            bl2 = true;
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n14 = this.V(l17);
                                                                                    if (!bl2) break block54;
                                                                                    if (n14 == 0) break block55;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                n14 = Mc.f(l10).getActiveItem().getItem() instanceof TridentItem;
                                                                                if (!bl2) break block54;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (n14 == 0) break block55;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        int n18 = Mc.f(l10).getItemUseTime();
                                                                        n18 = TridentBoost.I.Z(l19);
                                                                        if (!bl2) break block56;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (n18 == 0) break block57;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                n18 = TridentBoost.I.w(n20, n21, n22);
                                                                break block56;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        long cfr_ignoredFixall = 0x518023AEE00133F6L ^ l12;
                                                        n18 = 9;
                                                    }
                                                    try {
                                                        if (n19 > n18) {
                                                            Mc.r(l13).stopUsingItem((PlayerEntity)Mc.f(l10));
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                n14 = Mc.f(l10).getActiveItem().getItem() instanceof CrossbowItem;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (!bl2) break block58;
                                                                    if (n14 == 0) break block59;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                n14 = this.h((char)n17, (char)n16, n15);
                                                                if (!bl2) break block58;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (n14 == 0) break block59;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        double d10 = Mc.f(l10).getItemUseTime();
                                                        long cfr_ignored_2 = 0x4F666CED33688DE0L ^ l12;
                                                        double d11 = 25;
                                                        ItemStack itemStack = Mc.f(l10).getActiveItem();
                                                        long cfr_ignored_3 = 0x6BDC4037D1E18727L ^ l12;
                                                        Intrinsics.checkNotNullExpressionValue(itemStack, "getUseItem(...)");
                                                        long cfr_ignored_4 = 0x62C5570B15381F60L ^ l12;
                                                        double d12 = d10 - (d11 - 0.25 * (double)this.u(l15, itemStack) * (double)20);
                                                        n14 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                                        if (!bl2) break block58;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (n14 < 0) break block59;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                Mc.r(l13).stopUsingItem((PlayerEntity)Mc.f(l10));
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            clientPlayerEntity = Mc.f(l10);
                                            if (!bl2) break block60;
                                            n14 = clientPlayerEntity.getActiveItem().getItem() instanceof BowItem;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (n14 == 0) break block61;
                                                    n13 = this.I(l14);
                                                    if (!bl2) break block62;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n13 == 0) break block61;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            clientPlayerEntity = Mc.f(l10);
                                            if (!bl2) break block60;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n13 = clientPlayerEntity.getItemUseTime();
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    long cfr_ignored_5 = 0x7F2FFFB55FC5E478L ^ l12;
                                    if (n13 > 19) {
                                        Mc.r(l13).stopUsingItem((PlayerEntity)Mc.f(l10));
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            clientPlayerEntity = Mc.f(l10).getControllingVehicle();
                        }
                        try {
                            try {
                                if (!bl2) break block63;
                                if (clientPlayerEntity == null) break block64;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            clientPlayerEntity = Mc.f(l10).getControllingVehicle();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (!(clientPlayerEntity instanceof HorseEntity)) break block64;
                                EnumHolder38 ee2 = this.M(l11);
                                ee2 = EnumHolder38.Rage;
                                if (!bl2) break block65;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (ee3 != ee2) break block66;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ClientPlayerEntity clientPlayerEntity2 = Mc.f(l10);
                        long cfr_ignored_6 = 0x483564A49CD0D978L ^ l12;
                        Intrinsics.checkNotNull(clientPlayerEntity2, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.LocalPlayerAccessor");
                        ((LocalPlayerAccessor)clientPlayerEntity2).setJumpRidingScale(1.0f);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                EnumHolder38 ee2 = this.M(l11);
                ee2 = EnumHolder38.Legit;
            }
            try {
                try {
                    if (ee3 != ee2 || !(Mc.f(l10).getMountJumpStrength() >= 1.0f)) break block64;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.setPressed(false);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private final float u(long l10, ItemStack itemStack) {
        long l11 = (l10 = b ^ l10) ^ 0x281842A6D95EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return EnchantmentHelper.getLevel((RegistryEntry)((RegistryEntry)((Registry)Mc.i((char)n10, n11, (short)n12).getRegistryManager().getOptional(Enchantments.QUICK_CHARGE.getRegistryRef()).get()).getEntry(Enchantments.QUICK_CHARGE.getValue()).get()), (ItemStack)itemStack);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PerfectDelay.b = KeyCombiner.a(5195353513213493273L, 6367053079179792620L, MethodHandles.lookup().lookupClass()).a(114980113845293L);
                        EnumHolder135 = var20 = PerfectDelay.b ^ 68957635825856L;
                        var22Fixall = EnumHolder135 ^ 48829161513670L;
                        var24_2 = EnumHolder135 ^ 33372250596661L;
                        var26_3 = EnumHolder135 ^ 14748755041565L;
                        PerfectDelay.e = new HashMap<K, V>(13);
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
                        var18_6 = new String[15];
                        var16_7 = 0;
                        var15_8 = "\u0019@}\u009c,\u0097\u0091\u00c5\u0091\u00d4j\u008c\u009e+\u0098\u00edX\u00a8p\u0092^\u00b2\u009f\\8\u009fk\u00e6\u007f\u0099`\u0013\u00c5\u00b8~\u00bb}\u00ad\u0081\u001bY\u008f\u0094?W\u008bc\u0002=\u00a3\u00b3\u00a8Y\u0088\u00a8 \u00a3qI\u00e6\u00ca\u00b2\u00cb\u00b4\u0014\u00af\u00c6\u00eb\u00995\u001c\u0094\u0091\u00a7\u00f8\u008f\u00e9\u00eb\u00b0\u00ff\u00c7 G\u0000\u0095|\u0080\u00dcat\u0092\u0016%\u0016\"m=\u00a4wV\u0019\u00a8\u00a5\"!\b\u0099\u00ff%\u0099\u00cb\u0002\u0080r\u0010\u0001\u008ah\u00c7\u0088\u00cd\u0097\\\"`}\u0000\u00d0G\u009f\u008b\u0010.\u0088\u00de\u0095\u0017\u00fe\u00e0\u000e\u0004\u0094\u00ba\u00c2=\u00d8b\u007f\u0010\u00e2\u00f3\u00d2\u00f2~WatermarkWidget\u00bf\u0019\u00b2;7\u000f\u0094\u00ca\u0092I\u0088JK\u0099D\u00c8\u000f\u00e0\u00b9\u00f0\u0092\ElytraSwap\u00ee\u00deN\u00ce]I&\u008fA\u00c4Q\u00e1\u00c9\u001f;X\u00126{5i\r\u00cfE\u0011\u001d\u00c19\u0082u\u0093\u0003\u0091G\u00ea\u0081>\u00e9\u00120R\u00f2r\u0094\u00c5\u00f2\u0002\u00d1\u00b9\u00ee\u00f3\u0018\u0090\u0093\u0007\u00bf\u0080\u0015\u0001\u009eW\u00e1h\u00c4IdDD\u00c3\u008eb\u00c9A\u00b7|d\u00b2\u00023_\u00d5\u00c4{\u00e6guz\u00af#k\u00aa\u00ee9\u0098\u00e0h\u00cd\u00de:\u00c4\u00d4\u0091\u00af\u00e5\u0017I\"\u0085k\u00e1F\n \u001a\u00c0\u008eS\u00b0\u00b9\u00a8Ch\u009e\u00e1\u0010\u0083d\u001eXpG'\u00f8kD\u00845\u00fe\u00cb\u009a\u00aa\u0010-\u0004n\u00da\u00d5\r\u00dc\u00b0H\u00e7CQ\f \u00cc\u00c1\u0018YWaY\u001dE\u0085\u00d0@\u00a9\u0095'\u00c3\u00fd\u00e6h\u00a5\u00bcBr\u00e8E\u0015\u00b8\u0010\u00cb\u0090zAK\u00adEo\u00059M\u00e9\u00ec\u0094\u0083\u0087\u0018\u00c9\u00b3\u0017\u00e8d\u00cf\u0098aI\u00dd \u0082\u00e4'\u00ba\u00e8\u0016\u00e3\u00a2\u00dd=f\u000e\u0007 \u001c\u00e7M\u001f\u00df6\u0092\u00d5N\u00d3\u00bfd\u0082K\u00f6)\f\u00e7\u0004\u00a2\u0080\u00aa\u00c7\u00d3\u0001\u00a5\u0081\u001b\u0091\u0087\u0007u";
                        var17_9 = "\u0019@}\u009c,\u0097\u0091\u00c5\u0091\u00d4j\u008c\u009e+\u0098\u00edX\u00a8p\u0092^\u00b2\u009f\\8\u009fk\u00e6\u007f\u0099`\u0013\u00c5\u00b8~\u00bb}\u00ad\u0081\u001bY\u008f\u0094?W\u008bc\u0002=\u00a3\u00b3\u00a8Y\u0088\u00a8 \u00a3qI\u00e6\u00ca\u00b2\u00cb\u00b4\u0014\u00af\u00c6\u00eb\u00995\u001c\u0094\u0091\u00a7\u00f8\u008f\u00e9\u00eb\u00b0\u00ff\u00c7 G\u0000\u0095|\u0080\u00dcat\u0092\u0016%\u0016\"m=\u00a4wV\u0019\u00a8\u00a5\"!\b\u0099\u00ff%\u0099\u00cb\u0002\u0080r\u0010\u0001\u008ah\u00c7\u0088\u00cd\u0097\\\"`}\u0000\u00d0G\u009f\u008b\u0010.\u0088\u00de\u0095\u0017\u00fe\u00e0\u000e\u0004\u0094\u00ba\u00c2=\u00d8b\u007f\u0010\u00e2\u00f3\u00d2\u00f2~WatermarkWidget\u00bf\u0019\u00b2;7\u000f\u0094\u00ca\u0092I\u0088JK\u0099D\u00c8\u000f\u00e0\u00b9\u00f0\u0092\ElytraSwap\u00ee\u00deN\u00ce]I&\u008fA\u00c4Q\u00e1\u00c9\u001f;X\u00126{5i\r\u00cfE\u0011\u001d\u00c19\u0082u\u0093\u0003\u0091G\u00ea\u0081>\u00e9\u00120R\u00f2r\u0094\u00c5\u00f2\u0002\u00d1\u00b9\u00ee\u00f3\u0018\u0090\u0093\u0007\u00bf\u0080\u0015\u0001\u009eW\u00e1h\u00c4IdDD\u00c3\u008eb\u00c9A\u00b7|d\u00b2\u00023_\u00d5\u00c4{\u00e6guz\u00af#k\u00aa\u00ee9\u0098\u00e0h\u00cd\u00de:\u00c4\u00d4\u0091\u00af\u00e5\u0017I\"\u0085k\u00e1F\n \u001a\u00c0\u008eS\u00b0\u00b9\u00a8Ch\u009e\u00e1\u0010\u0083d\u001eXpG'\u00f8kD\u00845\u00fe\u00cb\u009a\u00aa\u0010-\u0004n\u00da\u00d5\r\u00dc\u00b0H\u00e7CQ\f \u00cc\u00c1\u0018YWaY\u001dE\u0085\u00d0@\u00a9\u0095'\u00c3\u00fd\u00e6h\u00a5\u00bcBr\u00e8E\u0015\u00b8\u0010\u00cb\u0090zAK\u00adEo\u00059M\u00e9\u00ec\u0094\u0083\u0087\u0018\u00c9\u00b3\u0017\u00e8d\u00cf\u0098aI\u00dd \u0082\u00e4'\u00ba\u00e8\u0016\u00e3\u00a2\u00dd=f\u000e\u0007 \u001c\u00e7M\u001f\u00df6\u0092\u00d5N\u00d3\u00bfd\u0082K\u00f6)\f\u00e7\u0004\u00a2\u0080\u00aa\u00c7\u00d3\u0001\u00a5\u0081\u001b\u0091\u0087\u0007u".length();
                        var14_10 = 24;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = PerfectDelay.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00fb\u00ed\u00cff\u00fe\u00f4\u00d5|N$\u00ee\u00f3\u0089\u0088\u00dfY>\u00d7e\u00d1o\u00eaE\u00f3\u009f\u00b7\u00aa>\u00b9\u00be\u00a1j\u0018\u008b\u009bT\u00fd\u007f,\u008b\u008d|,p6\u0001\u00c0\\\u0003[G\u00c6Irz\u00de\u00d9";
                            var17_9 = "\u00fb\u00ed\u00cff\u00fe\u00f4\u00d5|N$\u00ee\u00f3\u0089\u0088\u00dfY>\u00d7e\u00d1o\u00eaE\u00f3\u009f\u00b7\u00aa>\u00b9\u00be\u00a1j\u0018\u008b\u009bT\u00fd\u007f,\u008b\u008d|,p6\u0001\u00c0\\\u0003[G\u00c6Irz\u00de\u00d9".length();
                            var14_10 = 32;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = PerfectDelay.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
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
                PerfectDelay.c = var18_6;
                PerfectDelay.d = new String[15];
                PerfectDelay.k = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[6];
                var3_16 = 0;
                var4_17 = "\u000bg\u00ab\u0084A\u0081\u0010;=\u00c9\u00b9\u00b3V\u00d7\u00dd\u00d8\u001d\u001f\u0095\u00ce]9T\u0010\u00a4\u00f3zEE\u00d5\u00aa\u00f1";
                var5_18 = "\u000bg\u00ab\u0084A\u0081\u0010;=\u00c9\u00b9\u00b3V\u00d7\u00dd\u00d8\u001d\u001f\u0095\u00ce]9T\u0010\u00a4\u00f3zEE\u00d5\u00aa\u00f1".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "G\u001dL\u00f9>Sw\u00a6U\u00ec\u00c75\u000e5\u00a7\u0094";
                    var5_18 = "G\u001dL\u00f9>Sw\u00a6U\u00ec\u00c75\u000e5\u00a7\u0094".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        PerfectDelay.f = var6_15;
        PerfectDelay.i = new Integer[6];
        var28_23 = new KProperty[4];
        3443189916826740963L ^ var20;
        2393345846507258720L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(PerfectDelay.class, "horse", "getHorse()Lsu/catlean/EnumHolder38;", 0));
        3370192692783930762L ^ var20;
        4298873944037037875L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(PerfectDelay.class, "bow", "getBow()Z", 0));
        1631639322533853469L ^ var20;
        3179896325566716384L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(PerfectDelay.class, "crossbow", "getCrossbow()Z", 0));
        7165654180955512332L ^ var20;
        1184844190785566307L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(PerfectDelay.class, "trident", "getTrident()Z", 0));
        PerfectDelay.u = var28_23;
        PerfectDelay.g = new PerfectDelay(var26_3);
        1142324390064212469L ^ var20;
        2660614508396158565L ^ var20;
        PerfectDelay.B = SettingFactory.M((ModuleApi)PerfectDelay.g, "horse", EnumHolder38.Legit, null, null, 12, null, var22Fixall);
        7494153512195278137L ^ var20;
        156193724121818384L ^ var20;
        PerfectDelay.z = SettingFactory.R(PerfectDelay.g, "bow", true, null, null, 12, var24_2, null);
        1267987654716890673L ^ var20;
        156193724121818384L ^ var20;
        PerfectDelay.T = SettingFactory.R(PerfectDelay.g, "crossbow", true, null, null, 12, var24_2, null);
        1116219533949516409L ^ var20;
        156193724121818384L ^ var20;
        PerfectDelay.C = SettingFactory.R(PerfectDelay.g, "trident", true, null, null, 12, var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5D41;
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
                throw new RuntimeException("su/catlean/PerfectDelay", exception);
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
            PerfectDelay.d[n11] = PerfectDelay.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PerfectDelay.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PerfectDelay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6358;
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
                throw new RuntimeException("su/catlean/PerfectDelay", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PerfectDelay.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PerfectDelay.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PerfectDelay" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PerfectDelay.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PerfectDelay.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

