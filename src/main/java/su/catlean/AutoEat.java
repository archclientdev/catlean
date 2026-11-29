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
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.StopUsingItemEvent;
import su.catlean.api.event.events.player.UsingItemEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;

public final class AutoEat
extends ModuleBase {
    @NotNull
    public static final AutoEat s;
    static final /* synthetic */ KProperty[] T;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting d;
    private static boolean k;
    private static int u;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    private AutoEat(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ c;
        long l12 = l11 ^ 0x6A16614FF24BL;
        long cfr_ignored_0 = 0x12B94F9576582B0CL ^ l11;
        super(l12, "auto-eat", CategoryRegistry.V(), null, 4, null);
    }

    private final int W(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x38BCEAF7203DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, T[0], (short)n11, n12)).intValue();
    }

    private final boolean p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x76E8B35A09BFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, T[1], (short)n11, n12);
    }

    private final boolean I(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x6E90E4D60FF1L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n11, this, T[WatermarkWidget], (short)n12, n13);
    }

    private final boolean J(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xB105C6D04C0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, T[3], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x414582C9EBD5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, T[4], (short)n11, n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x393BFF3A6868L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, T[5], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2E94594D0132L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n10, this, T[AutoEat.c("i", (int)16358, (long)(0x2B9E21D7CE5EAC78L ^ l10))], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow(priority=-10)
    private final void O(PlayerUpdateEvent var1Fixall) {
        block32: {
            block34: {
                block33: {
                    block27: {
                        block31: {
                            block30: {
                                block29: {
                                    block28: {
                                        EnumHolder135 = var2_2 = AutoEat.c ^ 88420252049821L;
                                        var4_3 = EnumHolder135 ^ 55133927293450L;
                                        var6_4 = EnumHolder135 ^ 99120169038717L;
                                        Proxy = EnumHolder135 ^ 85943472016579L;
                                        var8_5 = (int)(Proxy >>> 56);
                                        var9_6 = (int)(Proxy << 8 >>> 32);
                                        var10_7 = (int)(Proxy << 40 >>> 40);
                                        ShaderManager = EnumHolder135 ^ 17020979621257L;
                                        var11_8 = (int)(ShaderManager >>> 48);
                                        var12_9 = (int)(ShaderManager << 16 >>> 32);
                                        var13_10 = (int)(ShaderManager << 48 >>> 48);
                                        var14_11 = EnumHolder135 ^ 133777448154502L;
                                        var16_12 = EnumHolder135 ^ 22481735391999L;
                                        Internal36 = EnumHolder135 ^ 38840282592032L;
                                        var18_13 = (int)(Internal36 >>> 56);
                                        var19_14 = (int)(Internal36 << 8 >>> 32);
                                        var20_15 = (int)(Internal36 << 40 >>> 40);
                                        AutoEat.k = false;
                                        var21_16 = "[Ljava.lang.String;@36551e97";
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        ReflectionUtil156 = Mc.f(var14_11).getHungerManager().getFoodLevel();
                                                        EnumHolder136 = this.W(var6_4);
                                                        if (var21_16 == null) break block27;
                                                        if (ReflectionUtil156 <= EnumHolder136) {
                                                        }
                                                        ** GOTO lbl98
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil157 = this.e((char)var11_8, var12_9, (short)var13_10, Hand.MAIN_HAND);
                                                    if (var21_16 == null) break block28;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ReflectionUtil157) break block29;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil157 = this.e((char)var11_8, var12_9, (short)var13_10, Hand.OFF_HAND);
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var21_16 == null) break block30;
                                            if (ReflectionUtil157) break block29;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = this.t(var4_3);
                                        break block30;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil157 = true;
                            }
                            var22_17 = ReflectionUtil157;
                            try {
                                try {
                                    if (var21_16 == null) break block31;
                                    if (!var22_17) break block32;
                                }
                                catch (NumberFormatException v13) {
                                    throw new NumberFormatException();
                                }
                                this.Y((byte)var8_5, var9_6, var10_7);
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var21_16 != null) break block32;
lbl98:
                                // WatermarkWidget sources

                                ReflectionUtil156 = AutoEat.u;
                                if (var21_16 == null) break block33;
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                            EnumHolder136 = -1;
                        }
                        catch (NumberFormatException v16) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (ReflectionUtil156 == EnumHolder136) break block32;
                        ReflectionUtil156 = (int)this.p(var16_12);
                    }
                    catch (NumberFormatException v17) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (var21_16 == null) break block34;
                        if (ReflectionUtil156 == 0) break block32;
                    }
                    catch (NumberFormatException v18) {
                        throw new NumberFormatException();
                    }
                    ItemUtil.I.W((byte)var18_13, AutoEat.u, var19_14, var20_15);
                    ReflectionUtil156 = -1;
                }
                catch (NumberFormatException v19) {
                    throw new NumberFormatException();
                }
            }
            AutoEat.u = ReflectionUtil156;
        }
    }

    private final void Y(byte by2, int n10, int n11) {
        boolean bl2;
        block6: {
            block7: {
                Hand hand;
                long l10;
                int n12;
                long l11;
                block9: {
                    block8: {
                        long l12 = l11 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ c;
                        long l13 = l12 ^ 0x19483119375BL;
                        int n13 = (int)(l13 >>> 48);
                        int n14 = (int)(l13 << 16 >>> 32);
                        int n15 = (int)(l13 << 48 >>> 48);
                        long l14 = l12 ^ 0x6F984D2E2F54L;
                        long l15 = l12 ^ 0x18FFD80B73FAL;
                        n12 = (int)(l15 >>> 48);
                        l10 = l15 << 16 >>> 16;
                        String string = "[Ljava.lang.String;@36551e97";
                        try {
                            try {
                                try {
                                    bl2 = Mc.f(l14).isUsingItem();
                                    if (string == null) break block6;
                                    if (bl2) break block7;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!this.e((char)n13, n14, (short)n15, Hand.OFF_HAND)) break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            hand = Hand.OFF_HAND;
                            break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    hand = Hand.MAIN_HAND;
                }
                long cfr_ignored_0 = 0x3F1EAE8B5E82BC5DL ^ l11;
                EntityUtil17.f(hand, 0.0f, 0.0f, (char)n12, 6, l10, null);
            }
            bl2 = true;
        }
        k = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean t(long var1Fixall) {
        block44: {
            EnumHolder135 = var1Fixall = AutoEat.c ^ var1Fixall;
            Proxy = EnumHolder135 ^ 112388825581738L;
            var3_2 = (int)(Proxy >>> 48);
            var4_3 = (int)(Proxy << 16 >>> 48);
            var5_4 = (int)(Proxy << 32 >>> 32);
            var6_5 = EnumHolder135 ^ 21538541019549L;
            var8_6 = EnumHolder135 ^ 54548432088883L;
            var10_7 = EnumHolder135 ^ 81239140297870L;
            ShaderManager = EnumHolder135 ^ 80739436570427L;
            var12_8 = (int)(ShaderManager >>> 56);
            var13_9 = (int)(ShaderManager << 8 >>> 32);
            var14_10 = (int)(ShaderManager << 40 >>> 40);
            var15_11 = EnumHolder135 ^ 4085197407131L;
            var17_12 = EnumHolder135 ^ 42001250485865L;
            var20_13 = 0;
            var19_14 = "[Ljava.lang.String;@36551e97";
            do {
                block43: {
                    block45: {
                        block55: {
                            block53: {
                                block51: {
                                    block49: {
                                        block46: {
                                            block47: {
                                                block48: {
                                                    730204913137236387L ^ var1Fixall;
                                                    if (var20_13 >= 9) break;
                                                    5403280462474524182L ^ var1Fixall;
                                                    Intrinsics.checkNotNullExpressionValue(Mc.f(var6_5).getInventory().getStack(var20_13), "getItem(...)");
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                Internal36 = var19_14;
                                                                                if (var1Fixall <= 0L) continue;
                                                                                if (Internal36 == null) break block43;
                                                                                ReflectionUtil156 = var21_15.getComponents().contains(DataComponentTypes.FOOD);
                                                                                if (var19_14 == null) break block44;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!ReflectionUtil156) break block45;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ReflectionUtil157 = this.I((char)var3_2, (short)var4_3, var5_4);
                                                                        RenderUtil08 = var19_14;
                                                                        if (var1Fixall >= 0L) {
                                                                            if (RenderUtil08 == null) break block46;
                                                                        }
                                                                        ** GOTO lbl100
                                                                    }
                                                                    catch (NumberFormatException ItemUtil10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (ReflectionUtil157) break block47;
                                                                }
                                                                catch (NumberFormatException v10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v11 = var21_15.getItem();
                                                                v12 = Items.GOLDEN_APPLE;
                                                                if (var19_14 == null) break block48;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v11 == v12) break block45;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v11 = var21_15.getItem();
                                                        v12 = Items.ENCHANTED_GOLDEN_APPLE;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                if (v11 == v12) break block45;
                                            }
                                            ReflectionUtil157 = this.J(var15_11);
                                        }
                                        try {
                                            block50: {
                                                try {
                                                    try {
                                                        RenderUtil08 = var19_14;
lbl100:
                                                        // WatermarkWidget sources

                                                        if (var1Fixall > 0L) {
                                                            if (RenderUtil08 == null) break block49;
                                                            if (ReflectionUtil157) break block50;
                                                        }
                                                        ** GOTO lbl127
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (var21_15.getItem() == Items.CHORUS_FRUIT) break block45;
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ReflectionUtil157 = this.k(var10_7);
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        block52: {
                                            try {
                                                try {
                                                    RenderUtil08 = var19_14;
lbl127:
                                                    // WatermarkWidget sources

                                                    if (var1Fixall > 0L) {
                                                        if (RenderUtil08 == null) break block51;
                                                        if (ReflectionUtil157) break block52;
                                                    }
                                                    ** GOTO lbl154
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                                if (var21_15.getItem() == Items.ROTTEN_FLESH) break block45;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        ReflectionUtil157 = this.y(var8_6);
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    block54: {
                                        try {
                                            try {
                                                RenderUtil08 = var19_14;
lbl154:
                                                // WatermarkWidget sources

                                                if (var1Fixall > 0L) {
                                                    if (RenderUtil08 == null) break block53;
                                                    if (ReflectionUtil157) break block54;
                                                }
                                                ** GOTO lbl181
                                            }
                                            catch (NumberFormatException v22) {
                                                throw new NumberFormatException();
                                            }
                                            if (var21_15.getItem() == Items.SPIDER_EYE) break block45;
                                        }
                                        catch (NumberFormatException v23) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil157 = this.c(var17_12);
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                block56: {
                                    try {
                                        try {
                                            RenderUtil08 = var19_14;
lbl181:
                                            // WatermarkWidget sources

                                            if (RenderUtil08 == null) break block55;
                                            if (ReflectionUtil157) break block56;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                        if (var21_15.getItem() == Items.PUFFERFISH) break block45;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                }
                                AutoEat.u = Mc.f(var6_5).getInventory().getSelectedSlot();
                                ItemUtil.I.W((byte)var12_8, var20_13, var13_9, var14_10);
                                ReflectionUtil157 = true;
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                        }
                        return ReflectionUtil157;
                    }
                    ++var20_13;
                }
                Internal36 = var19_14;
            } while (Internal36 != null);
            ReflectionUtil156 = false;
        }
        return ReflectionUtil156;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean e(char var1Fixall, int var2_2, short var3_3, Hand var4_4) {
        block55: {
            block46: {
                block53: {
                    block51: {
                        block49: {
                            block47: {
                                block48: {
                                    block45: {
                                        EnumHolder135 = var5_5 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var3_3 << 48 >>> 48) ^ AutoEat.c;
                                        Proxy = EnumHolder135 ^ 100503565494057L;
                                        var7_6 = (int)(Proxy >>> 48);
                                        var8_7 = (int)(Proxy << 16 >>> 48);
                                        var9_8 = (int)(Proxy << 32 >>> 32);
                                        var10_9 = EnumHolder135 ^ 51440995356190L;
                                        var12_10 = EnumHolder135 ^ 14033079861424L;
                                        var14_11 = EnumHolder135 ^ 128355790619405L;
                                        var16_12 = EnumHolder135 ^ 69170312703000L;
                                        var18_13 = EnumHolder135 ^ 30154743802346L;
                                        var20_14 = ReflectionInterop.a("A", (long)5567054066261865324L, (long)var5_5);
                                        try {
                                            ShaderManager = var4_4 == Hand.MAIN_HAND ? Mc.f(var10_9).getMainHandStack() : Mc.f(var10_9).getOffHandStack();
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var22_15 = ShaderManager;
                                        Intrinsics.checkNotNull(var22_15);
                                        var21_16 = var22_15;
                                        ReflectionUtil156 = var21_16.getItem();
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)AutoEat.b("j", (int)10948, (long)(529014973324767732L ^ var5_5)));
                                        var22_15 = ReflectionUtil156;
                                        try {
                                            try {
                                                EnumHolder136 = var21_16.getComponents().contains(DataComponentTypes.FOOD);
                                                EnumHolder137 = var20_14;
                                                if (var1Fixall >= '\u0000') {
                                                    if (EnumHolder137 == null) break block45;
                                                    if (!EnumHolder136) break block46;
                                                }
                                                ** GOTO lbl51
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder136 = this.I((char)var7_6, (short)var8_7, var9_8);
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    EnumHolder137 = var20_14;
lbl51:
                                                    // WatermarkWidget sources

                                                    if (var3_3 < 0) ** GOTO lbl95
                                                    if (EnumHolder137 == null) break block47;
                                                    if (!EnumHolder136) {
                                                    }
                                                    ** GOTO lbl84
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                v10 = var22_15;
                                                v11 = Items.GOLDEN_APPLE;
                                                if (var3_3 <= 0 || var20_14 == null) break block48;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                            if (v10 == v11) break block46;
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                        v10 = var22_15;
                                        v11 = Items.ENCHANTED_GOLDEN_APPLE;
                                    }
                                    catch (NumberFormatException v14) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (v10 == v11) break block46;
lbl84:
                                    // WatermarkWidget sources

                                    EnumHolder136 = this.J(var16_12);
                                }
                                catch (NumberFormatException v15) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                block50: {
                                    try {
                                        try {
                                            EnumHolder137 = var20_14;
lbl95:
                                            // WatermarkWidget sources

                                            if (var3_3 >= 0) {
                                                if (EnumHolder137 == null) break block49;
                                                if (EnumHolder136) break block50;
                                            }
                                            ** GOTO lbl122
                                        }
                                        catch (NumberFormatException v16) {
                                            throw new NumberFormatException();
                                        }
                                        if (var22_15 == Items.CHORUS_FRUIT) break block46;
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
                                }
                                EnumHolder136 = this.k(var14_11);
                            }
                            catch (NumberFormatException v18) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block52: {
                                try {
                                    try {
                                        EnumHolder137 = var20_14;
lbl122:
                                        // WatermarkWidget sources

                                        if (var1Fixall >= '\u0000') {
                                            if (EnumHolder137 == null) break block51;
                                            if (EnumHolder136) break block52;
                                        }
                                        ** GOTO lbl149
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    if (var22_15 == Items.ROTTEN_FLESH) break block46;
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder136 = this.y(var12_10);
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block54: {
                            try {
                                try {
                                    EnumHolder137 = var20_14;
lbl149:
                                    // WatermarkWidget sources

                                    if (var2_2 >= 0) {
                                        if (EnumHolder137 == null) break block53;
                                        if (EnumHolder136) break block54;
                                    }
                                    ** GOTO lbl176
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                                if (var22_15 == Items.SPIDER_EYE) break block46;
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                        }
                        EnumHolder136 = this.c(var18_13);
                    }
                    catch (NumberFormatException v24) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block56: {
                        try {
                            try {
                                EnumHolder137 = var20_14;
lbl176:
                                // WatermarkWidget sources

                                if (EnumHolder137 == null) break block55;
                                if (EnumHolder136) break block56;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            if (var22_15 == Items.PUFFERFISH) break block46;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder136 = true;
                    break block55;
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder136 = false;
        }
        return EnumHolder136;
    }

    @Flow
    private final void X(UsingItemEvent usingItemEvent) {
        long l10 = c ^ 0x25CC4EB5B1CEL;
        try {
            if (k) {
                usingItemEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void o(StopUsingItemEvent stopUsingItemEvent) {
        long l10 = c ^ 0x72C437543693L;
        try {
            if (k) {
                stopUsingItemEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoEat.c = KeyCombiner.a(4018597647358601149L, 6070362205600934483L, MethodHandles.lookup().lookupClass()).a(136856299190972L);
                        EnumHolder135 = var20 = AutoEat.c ^ 40364063906172L;
                        var22Fixall = EnumHolder135 ^ 22217066979595L;
                        Proxy = EnumHolder135 ^ 26921743167563L;
                        var24_2 = Proxy >>> 32;
                        var26_3 = (int)(Proxy << 32 >>> 32);
                        var27_4 = EnumHolder135 ^ 56402405044173L;
                        AutoEat.g = new HashMap<K, V>(13);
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
                        var18_7 = new String[24];
                        var16_8 = 0;
                        var15_9 = "\u00e1W\u000b\u00f3o\u00d5\u00e6\u00e4\u00cf\u00da&\u00af=\u00ce\u0001\u00f9 \u00cd\u0093\u00f6E\u00c1\u001bg\u0086mi\u00d7O\u00b6S<\u00050\u00ef\u00bb\u00c4w\u0097@\u00df2\u009c\u00a5\u0099G!\u00a9\u00a5\u0018\n\u001eV]\u00dfs^\u00dd-\u00bd_4W\u001a\u00df\u00c5\u008c\u00afr\u00f7\rZ\u0000N\u0018\u0083e\u00da\u00ef\u009fj\u00ff!X\u0086\u00afB\u00ea\u00daji\u00ac\u00c6\u0098\u0081\u0002\u0094T$\u0010ZK\u00b0uF \u00bb\u00f5qx\u000eV~\u00f7\u00b3\u00da\u0018\u00eb\u00b0\u00ec\u00ca\u00ec\u00a1\\\u00bf\u0016\u0000\u00a8\u001c\u0090\u00d8\u0096\u00c9\u00fb3j\u0094\u00ec\u00e1\u0088\u00fc\u0018\u0087\u0082\u008b\u000f\u00a0o#OT\u00c0NAd\u00f8\u00d5\u0080\u0090\u00d5\u0016s\u00b0zC\u00cc X\u00c1\u00ad\u0014%\u00f5A\u0013_\r\u00ddj\u0000\u00d2nfv1\u00f0mX\u00f2\u00dfP\u00a4\u00c1\u00d48\u00cd\u00fe\u00ff\u00fe\u0010\"\u001b,M\u008d+oBi\u009a\u0014V\u00e8?\u00a8\u00b3(\u00db\u00c6I\u00c3U\u00ad\u0017\u0091\u00cc\u000f!\u00a7\u00da\u0085\u0084/\u009f\u00df\u00ee\u00ba[[\u00fa\u0090\u000f\\\u00dc\u00cf\u00fa\u00eb7\u0088\u0015y&\u0097A\u0000]\u00a6 \u00cb\u00c0\u008e\u001b\u00e0\u00bd\u00a9A\u0010\u0086\u0084\u00baS\u00b1\u0081\u00e7\u00ef\u0090\u001b\u00a2\u00041x\u009c\u00d8t`\u001dB\u00aaD\u00fe\u0018\u0083\u00ceO\u00a4\u00f4\u009eZ\u00d0\u00d9\u00d9\u00ff{TQ\u00a7\u0019U\u00f8\u0086\u00fe\u00ea7\u00ef\u0017(\u0088\u0018q\u00c5\"\u00fc\u00d9\u00fd\u00d7\u00e9\u00bc\u009d\u00e9\u00e3'[\u00ec)\u001c\u00959\u00ba\u00139\u00f8]\u0086\r\u0098\u00cf},H\u001cX^\u00ff\u00f5(\u009d\u00184\u00c0^\u0093\u00f4H\u008c\u00d4\u0096\u00f2\u001ca&RS\u00b1\u00ac#y>\u0090\u00b4\u00a7\u001e\u0018\u00b7\u001c\u008b\u00bdj!r\u0006\u0085\u00d1\u00e7\u00bbG!\u00a0>-\u00c7*\u00fb\u0084L\u00be\u00b7 \u00bcrBw\u00d4/+\u00e5\u0097\u00c8t\u001f\u00db\u00ac\u0091\u00cbO\u00cc\u00c3\u00cd\u001d\u0005\u00ab\u00bc\u0094\u00d8\u00b3\u00be\u00a8\u008ao0\u0010\u00ac\u00a7\u0013\u008eLA\u00fbbV|8\u00e2\u0016\u00c0a\u0004 \u0015\u0015\u00fd\u009bOYa\u009c\u009d\u0017\u008f{\u0093\u00c7g}3\n\u001d\u009dA\u0015@\u00e1'\u001b\u00e2\u00af\u00d4(\u00c8n\u0010\u00b3\u00d4\u0090\n\u00db\u00fd\u00d8\u0015\u00faH\u008du\u00c9\u00ba\u00de\u0019\u0010\rO\u0084[\u00d6d\u0089\u00bb\u00f3\u00d7\u009b\u00aey\u000b\u0012_ A\u00e9\u00b9A\u00fcG\u0084\u00d0\u00b7\u0090\u0016F,1\u009a!\u00d4\u0088u0t\u00f2\u00d2@\u001c_\u0010#S\u00fb\u0082.\u0018V\u0087J^\u00a4\u00e7\u0086\u0017\u00c0\u00a8\u0006\u00a1t\u00d4\u0097\u00b2\u00cd\u00a8s\u001fi9\u00abD";
                        var17_10 = "\u00e1W\u000b\u00f3o\u00d5\u00e6\u00e4\u00cf\u00da&\u00af=\u00ce\u0001\u00f9 \u00cd\u0093\u00f6E\u00c1\u001bg\u0086mi\u00d7O\u00b6S<\u00050\u00ef\u00bb\u00c4w\u0097@\u00df2\u009c\u00a5\u0099G!\u00a9\u00a5\u0018\n\u001eV]\u00dfs^\u00dd-\u00bd_4W\u001a\u00df\u00c5\u008c\u00afr\u00f7\rZ\u0000N\u0018\u0083e\u00da\u00ef\u009fj\u00ff!X\u0086\u00afB\u00ea\u00daji\u00ac\u00c6\u0098\u0081\u0002\u0094T$\u0010ZK\u00b0uF \u00bb\u00f5qx\u000eV~\u00f7\u00b3\u00da\u0018\u00eb\u00b0\u00ec\u00ca\u00ec\u00a1\\\u00bf\u0016\u0000\u00a8\u001c\u0090\u00d8\u0096\u00c9\u00fb3j\u0094\u00ec\u00e1\u0088\u00fc\u0018\u0087\u0082\u008b\u000f\u00a0o#OT\u00c0NAd\u00f8\u00d5\u0080\u0090\u00d5\u0016s\u00b0zC\u00cc X\u00c1\u00ad\u0014%\u00f5A\u0013_\r\u00ddj\u0000\u00d2nfv1\u00f0mX\u00f2\u00dfP\u00a4\u00c1\u00d48\u00cd\u00fe\u00ff\u00fe\u0010\"\u001b,M\u008d+oBi\u009a\u0014V\u00e8?\u00a8\u00b3(\u00db\u00c6I\u00c3U\u00ad\u0017\u0091\u00cc\u000f!\u00a7\u00da\u0085\u0084/\u009f\u00df\u00ee\u00ba[[\u00fa\u0090\u000f\\\u00dc\u00cf\u00fa\u00eb7\u0088\u0015y&\u0097A\u0000]\u00a6 \u00cb\u00c0\u008e\u001b\u00e0\u00bd\u00a9A\u0010\u0086\u0084\u00baS\u00b1\u0081\u00e7\u00ef\u0090\u001b\u00a2\u00041x\u009c\u00d8t`\u001dB\u00aaD\u00fe\u0018\u0083\u00ceO\u00a4\u00f4\u009eZ\u00d0\u00d9\u00d9\u00ff{TQ\u00a7\u0019U\u00f8\u0086\u00fe\u00ea7\u00ef\u0017(\u0088\u0018q\u00c5\"\u00fc\u00d9\u00fd\u00d7\u00e9\u00bc\u009d\u00e9\u00e3'[\u00ec)\u001c\u00959\u00ba\u00139\u00f8]\u0086\r\u0098\u00cf},H\u001cX^\u00ff\u00f5(\u009d\u00184\u00c0^\u0093\u00f4H\u008c\u00d4\u0096\u00f2\u001ca&RS\u00b1\u00ac#y>\u0090\u00b4\u00a7\u001e\u0018\u00b7\u001c\u008b\u00bdj!r\u0006\u0085\u00d1\u00e7\u00bbG!\u00a0>-\u00c7*\u00fb\u0084L\u00be\u00b7 \u00bcrBw\u00d4/+\u00e5\u0097\u00c8t\u001f\u00db\u00ac\u0091\u00cbO\u00cc\u00c3\u00cd\u001d\u0005\u00ab\u00bc\u0094\u00d8\u00b3\u00be\u00a8\u008ao0\u0010\u00ac\u00a7\u0013\u008eLA\u00fbbV|8\u00e2\u0016\u00c0a\u0004 \u0015\u0015\u00fd\u009bOYa\u009c\u009d\u0017\u008f{\u0093\u00c7g}3\n\u001d\u009dA\u0015@\u00e1'\u001b\u00e2\u00af\u00d4(\u00c8n\u0010\u00b3\u00d4\u0090\n\u00db\u00fd\u00d8\u0015\u00faH\u008du\u00c9\u00ba\u00de\u0019\u0010\rO\u0084[\u00d6d\u0089\u00bb\u00f3\u00d7\u009b\u00aey\u000b\u0012_ A\u00e9\u00b9A\u00fcG\u0084\u00d0\u00b7\u0090\u0016F,1\u009a!\u00d4\u0088u0t\u00f2\u00d2@\u001c_\u0010#S\u00fb\u0082.\u0018V\u0087J^\u00a4\u00e7\u0086\u0017\u00c0\u00a8\u0006\u00a1t\u00d4\u0097\u00b2\u00cd\u00a8s\u001fi9\u00abD".length();
                        var14_11 = 16;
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
                            var18_7[var16_8++] = AutoEat.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00b8\u00f3\u0097\u00f0i\u00c3[\u0093\u0019\u00dc`\u0086\u0018\u00f8\u00cc.m\u00e1\u00der\u00b4H\u00bf.\u00db\u00a2+\u0081d\u00bf\u0017\u008c \u00a0\u00fd\u009d\u0083S\u00ccz\u00da\u00118\u00e0R\u00dab\u0011}\u00a2\u00fd\u00e4\u008e3\u009b\u00a2\u001e\u00ae\u00c8\u00f0#\u0082rP@";
                            var17_10 = "\u00b8\u00f3\u0097\u00f0i\u00c3[\u0093\u0019\u00dc`\u0086\u0018\u00f8\u00cc.m\u00e1\u00der\u00b4H\u00bf.\u00db\u00a2+\u0081d\u00bf\u0017\u008c \u00a0\u00fd\u009d\u0083S\u00ccz\u00da\u00118\u00e0R\u00dab\u0011}\u00a2\u00fd\u00e4\u008e3\u009b\u00a2\u001e\u00ae\u00c8\u00f0#\u0082rP@".length();
                            var14_11 = 32;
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
                            var18_7[var16_8++] = AutoEat.b(var19_13).intern();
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
                AutoEat.e = var18_7;
                AutoEat.f = new String[24];
                AutoEat.m = new HashMap<K, V>(13);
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
                var6_16 = new long[9];
                var3_17 = 0;
                var4_18 = "\u0019\u000f\u0093\u00b6\u00afY\u009b[\u00b1\u0012\u00c0\u00f2\u00ec\u009cn\u009a\u00cdR\u0080\u008fu\u0013\u00e1p\u001d\u000e\u008a\f\u00eb\u00d5\u00fd\u0089\u00dd\u009f\u00a7\u00d9\u00fe.q\u008d\u00d0\u00d8\u000f\u00db_\u001a<y\u009d\u00d9\u00c7\u009e\u00a0\u00b2\u00aaC";
                var5_19 = "\u0019\u000f\u0093\u00b6\u00afY\u009b[\u00b1\u0012\u00c0\u00f2\u00ec\u009cn\u009a\u00cdR\u0080\u008fu\u0013\u00e1p\u001d\u000e\u008a\f\u00eb\u00d5\u00fd\u0089\u00dd\u009f\u00a7\u00d9\u00fe.q\u008d\u00d0\u00d8\u000f\u00db_\u001a<y\u009d\u00d9\u00c7\u009e\u00a0\u00b2\u00aaC".length();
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
                    var4_18 = "\u00a8\u0095E\u000fW3B\u00d7k\u007fK2{WatermarkWidget\u00a6\u0083";
                    var5_19 = "\u00a8\u0095E\u000fW3B\u00d7k\u007fK2{WatermarkWidget\u00a6\u0083".length();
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
        AutoEat.i = var6_16;
        AutoEat.l = new Integer[9];
        670642681646161743L ^ var20;
        var29_24 = new KProperty[7];
        6734485322002765402L ^ var20;
        5790259959148463179L ^ var20;
        var29_24[0] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "hunger", "getHunger()I", 0));
        3442590729203425663L ^ var20;
        4496865235385593592L ^ var20;
        var29_24[1] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "swapBack", "getSwapBack()Z", 0));
        6653667040383081005L ^ var20;
        782422436129986986L ^ var20;
        var29_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "gapple", "getGapple()Z", 0));
        4797640917451652878L ^ var20;
        1915062607606884858L ^ var20;
        var29_24[3] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "chorus", "getChorus()Z", 0));
        2259389590624042537L ^ var20;
        4606651158330758354L ^ var20;
        var29_24[4] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "rottenFlesh", "getRottenFlesh()Z", 0));
        9117491962396606780L ^ var20;
        8561501839747403422L ^ var20;
        var29_24[5] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "spiderEye", "getSpiderEye()Z", 0));
        3143021192187990266L ^ var20;
        2226620093935887511L ^ var20;
        339378588061084797L ^ var20;
        var29_24[6] = Reflection.property1(new PropertyReference1Impl(AutoEat.class, "pufferfish", "getPufferfish()Z", 0));
        AutoEat.T = var29_24;
        AutoEat.s = new AutoEat(var24_2, var26_3);
        8462506386785224285L ^ var20;
        8246970256099974998L ^ var20;
        7932777036218205026L ^ var20;
        1642810999346859584L ^ var20;
        AutoEat.v = SettingFactory.o(AutoEat.s, "Hunger", 8, new IntRange(0, 20), var22Fixall, null, null, 24, null);
        3550716786131358477L ^ var20;
        1501664973411860937L ^ var20;
        AutoEat.q = SettingFactory.R(AutoEat.s, "swap-back", true, null, null, 12, var27_4, null);
        764216694711862069L ^ var20;
        3308848552654673595L ^ var20;
        AutoEat.W = SettingFactory.R(AutoEat.s, "gapple", true, null, null, 12, var27_4, null);
        1164644238656328420L ^ var20;
        3308848552654673595L ^ var20;
        AutoEat.V = SettingFactory.R(AutoEat.s, "chorus", false, null, null, 12, var27_4, null);
        2591059704944441469L ^ var20;
        3308848552654673595L ^ var20;
        AutoEat.P = SettingFactory.R(AutoEat.s, "rotten-flesh", false, null, null, 12, var27_4, null);
        6957421285109302550L ^ var20;
        3308848552654673595L ^ var20;
        AutoEat.b = SettingFactory.R(AutoEat.s, "spider-eye", false, null, null, 12, var27_4, null);
        6389615781859918024L ^ var20;
        3308848552654673595L ^ var20;
        AutoEat.d = SettingFactory.R(AutoEat.s, "puffer-fish", false, null, null, 12, var27_4, null);
        AutoEat.u = -1;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5730;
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
                throw new RuntimeException("su/catlean/AutoEat", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            AutoEat.f[n11] = AutoEat.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoEat.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoEat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6074;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoEat", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoEat.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoEat.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoEat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEat.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEat.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

