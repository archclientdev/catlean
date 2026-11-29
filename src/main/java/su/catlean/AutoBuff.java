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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder87;
import su.catlean.ReflectionUtil98;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.EntityUtil28;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoBuff
extends ModuleBase {
    @NotNull
    public static final AutoBuff m;
    static final KProperty[] C;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final LambdaFn29 t;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final LambdaFn29 N;
    @NotNull
    private static final LambdaFn29 P;
    @NotNull
    private static final LambdaFn41 K;
    @NotNull
    private static final n R;
    private static int f;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map q;

    private AutoBuff(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6F79E480AD4EL;
        super(l11, (String)((Object)AutoBuff.b("i", (int)17916, (long)(0x19A5D74591782BB1L ^ l10))), CategoryRegistry.w(), null, 4, null);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x49B5D7AB33E4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, C[0], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2FF75EA02E57L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, C[1], (short)n11, n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x84184877A14L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, C[WatermarkWidget], (short)n11, n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xA4FB9E52964L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, C[3], (short)n11, n12);
    }

    private final int V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x66B67333766DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)t.k((short)n10, this, C[4], (short)n11, n12)).intValue();
    }

    private final boolean I(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1DEEE63B8D41L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n12, this, C[5], (short)n13, n14);
    }

    private final EnumHolder87 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x655BC5A44260L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder87)((Object)s.k((short)n10, this, C[AutoBuff.c("p", (int)32748, (long)(0x7DC18289DE7A7FB2L ^ l10))], (short)n11, n12));
    }

    private final int e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7CDA6CEC53C8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, C[AutoBuff.c("p", (int)4973, (long)(0x3A9E2917DF2B0298L ^ l10))], (short)n11, n12)).intValue();
    }

    private final int H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7B9AB8DA8C84L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, C[AutoBuff.c("p", (int)11772, (long)(0x537EE45E01DEE342L ^ l10))], (short)n11, n12)).intValue();
    }

    private final EnumHolder134 p(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x373089AFB03L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)K.k((short)n11, this, C[AutoBuff.c("p", (int)317, (long)(0x39A2C789FC9B80EL ^ l10))], (short)n12, n13));
    }

    private final void j(EnumHolder134 uw2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x61230B17A868L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, C[AutoBuff.c("p", (int)317, (long)(0x39A44400F7D5B7FL ^ l10))], (short)n11, (Object)uw2, (short)n12);
    }

    @Flow(priority=-10)
    private final void Y(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11 = l10 = b ^ 0x1DF0FB6D4DA7L;
        long l12 = l11 ^ 0x1C4137A200F0L;
        long l13 = l11 ^ 0x162DE0EEB15CL;
        long l14 = l11 ^ 0x4F1FF2A142E5L;
        long l15 = l11 ^ 0x3120D690025AL;
        long l16 = l11 ^ 0x38A4C11459DEL;
        f = 0;
        if (this.r(l15)) {
            Function0<Unit> function0 = AutoBuff::P;
            CallSite callSite = AutoBuff.c("p", (int)11574, (long)(0x47B2CD4E85E91BC6L ^ l10));
            Rotation qq2 = new Rotation(MovementEngine.v.V(l16), 90.0f, l14, false, null, (int)AutoBuff.c("p", (int)17783, (long)(0x40C7011EB2E5F383L ^ l10)), null);
            InputManager.Z.l(l12, new LambdaFn25(l13, qq2, (int)callSite, function0));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void W(long var1Fixall) {
        block83: {
            block84: {
                block82: {
                    block80: {
                        block78: {
                            block79: {
                                block76: {
                                    block77: {
                                        block74: {
                                            block75: {
                                                block72: {
                                                    block73: {
                                                        EnumHolder135 = var1Fixall = AutoBuff.b ^ var1Fixall;
                                                        var3_2 = EnumHolder135 ^ 65603820453652L;
                                                        var5_3 = EnumHolder135 ^ 124270842581795L;
                                                        var7_4 = EnumHolder135 ^ 638136887190L;
                                                        var9_5 = EnumHolder135 ^ 72531720963610L;
                                                        var11_6 = EnumHolder135 ^ 61878180956953L;
                                                        var13_7 = EnumHolder135 ^ 41145402339824L;
                                                        var15_8 = EnumHolder135 ^ 109230719658012L;
                                                        var17_9 = EnumHolder135 ^ 93178915492880L;
                                                        var19_10 = EnumHolder135 ^ 37569104572092L;
                                                        var21_11 = EnumHolder135 ^ 25583080083088L;
                                                        Proxy = EnumHolder135 ^ 73803509411893L;
                                                        var23_12 = (int)(Proxy >>> 48);
                                                        var24_13 = (int)(Proxy << 16 >>> 32);
                                                        var25_14 = (int)(Proxy << 48 >>> 48);
                                                        var26_15 = EnumHolder135 ^ 95317492680544L;
                                                        var29_16 = Mc.f(var9_5);
                                                        var30_17 = false;
                                                        var28_18 = ReflectionInterop.a("A", (long)-8859560813482450850L, (long)var1Fixall);
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                ShaderManager = var29_16.hasStatusEffect(StatusEffects.SPEED);
                                                                                if (var28_18 != null) break block72;
                                                                                if (ShaderManager != 0) break block73;
                                                                            }
                                                                            catch (NumberFormatException Internal36) {
                                                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)-8808062199623502295L, (long)var1Fixall);
                                                                            }
                                                                            ShaderManager = AutoBuff.m.c(var5_3);
                                                                            if (var28_18 != null) break block72;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-8808062199623502295L, (long)var1Fixall);
                                                                        }
                                                                        if (ShaderManager == 0) break block73;
                                                                    }
                                                                    catch (NumberFormatException EnumHolder136) {
                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-8808062199623502295L, (long)var1Fixall);
                                                                    }
                                                                    ShaderManager = AutoBuff.f;
                                                                    EnumHolder137 = var28_18;
                                                                    if (var1Fixall > 0L) {
                                                                        if (EnumHolder137 != null) break block72;
                                                                    }
                                                                    ** GOTO lbl72
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-8808062199623502295L, (long)var1Fixall);
                                                                }
                                                                if (ShaderManager >= AutoBuff.m.H(var13_7)) break block73;
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-8808062199623502295L, (long)var1Fixall);
                                                            }
                                                            ItemUtil10 = StatusEffects.SPEED;
                                                            Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)AutoBuff.b("i", (int)31831, (long)(4923858553440444458L ^ var1Fixall)));
                                                            AutoBuff.m.M(var7_4, ItemUtil10);
                                                        }
                                                        catch (NumberFormatException v10) {
                                                            throw ReflectionInterop.a("A", (Object)v10, (long)-8808062199623502295L, (long)var1Fixall);
                                                        }
                                                    }
                                                    ShaderManager = var29_16.hasStatusEffect(StatusEffects.STRENGTH);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        EnumHolder137 = var28_18;
lbl72:
                                                                        // WatermarkWidget sources

                                                                        if (EnumHolder137 != null) break block74;
                                                                        if (ShaderManager != 0) break block75;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw ReflectionInterop.a("A", (Object)v11, (long)-8808062199623502295L, (long)var1Fixall);
                                                                    }
                                                                    ShaderManager = (int)AutoBuff.m.K(var21_11);
                                                                    if (var28_18 != null) break block74;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw ReflectionInterop.a("A", (Object)v12, (long)-8808062199623502295L, (long)var1Fixall);
                                                                }
                                                                if (ShaderManager == 0) break block75;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw ReflectionInterop.a("A", (Object)v13, (long)-8808062199623502295L, (long)var1Fixall);
                                                            }
                                                            ShaderManager = AutoBuff.f;
                                                            v14 = var28_18;
                                                            if (var1Fixall > 0L) {
                                                                if (v14 != null) break block74;
                                                            }
                                                            ** GOTO lbl115
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw ReflectionInterop.a("A", (Object)v15, (long)-8808062199623502295L, (long)var1Fixall);
                                                        }
                                                        if (ShaderManager >= AutoBuff.m.H(var13_7)) break block75;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw ReflectionInterop.a("A", (Object)v16, (long)-8808062199623502295L, (long)var1Fixall);
                                                    }
                                                    v17 = StatusEffects.STRENGTH;
                                                    Intrinsics.checkNotNullExpressionValue(v17, (String)AutoBuff.b("i", (int)10592, (long)(1737055513084359950L ^ var1Fixall)));
                                                    AutoBuff.m.M(var7_4, v17);
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw ReflectionInterop.a("A", (Object)v18, (long)-8808062199623502295L, (long)var1Fixall);
                                                }
                                            }
                                            ShaderManager = (int)var29_16.hasStatusEffect(StatusEffects.FIRE_RESISTANCE);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v14 = var28_18;
lbl115:
                                                                // WatermarkWidget sources

                                                                if (v14 != null) break block76;
                                                                if (ShaderManager != 0) break block77;
                                                            }
                                                            catch (NumberFormatException v19) {
                                                                throw ReflectionInterop.a("A", (Object)v19, (long)-8808062199623502295L, (long)var1Fixall);
                                                            }
                                                            ShaderManager = (int)AutoBuff.m.t(var26_15);
                                                            if (var28_18 != null) break block76;
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw ReflectionInterop.a("A", (Object)v20, (long)-8808062199623502295L, (long)var1Fixall);
                                                        }
                                                        if (ShaderManager == 0) break block77;
                                                    }
                                                    catch (NumberFormatException v21) {
                                                        throw ReflectionInterop.a("A", (Object)v21, (long)-8808062199623502295L, (long)var1Fixall);
                                                    }
                                                    ShaderManager = AutoBuff.f;
                                                    v22 = var28_18;
                                                    if (var1Fixall > 0L) {
                                                        if (v22 != null) break block76;
                                                    }
                                                    ** GOTO lbl158
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw ReflectionInterop.a("A", (Object)v23, (long)-8808062199623502295L, (long)var1Fixall);
                                                }
                                                if (ShaderManager >= AutoBuff.m.H(var13_7)) break block77;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw ReflectionInterop.a("A", (Object)v24, (long)-8808062199623502295L, (long)var1Fixall);
                                            }
                                            v25 = StatusEffects.FIRE_RESISTANCE;
                                            Intrinsics.checkNotNullExpressionValue(v25, (String)AutoBuff.b("i", (int)11147, (long)(8624179809898657779L ^ var1Fixall)));
                                            AutoBuff.m.M(var7_4, v25);
                                        }
                                        catch (NumberFormatException v26) {
                                            throw ReflectionInterop.a("A", (Object)v26, (long)-8808062199623502295L, (long)var1Fixall);
                                        }
                                    }
                                    ShaderManager = (cfr_temp_0 = var29_16.getHealth() + var29_16.getAbsorptionAmount() - (float)AutoBuff.m.V(var11_6)) == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v22 = var28_18;
lbl158:
                                                        // WatermarkWidget sources

                                                        if (v22 != null) break block78;
                                                        if (ShaderManager >= 0) break block79;
                                                    }
                                                    catch (NumberFormatException v27) {
                                                        throw ReflectionInterop.a("A", (Object)v27, (long)-8808062199623502295L, (long)var1Fixall);
                                                    }
                                                    ShaderManager = (int)AutoBuff.m.u(var17_9);
                                                    if (var28_18 != null) break block78;
                                                }
                                                catch (NumberFormatException v28) {
                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-8808062199623502295L, (long)var1Fixall);
                                                }
                                                if (ShaderManager == 0) break block79;
                                            }
                                            catch (NumberFormatException v29) {
                                                throw ReflectionInterop.a("A", (Object)v29, (long)-8808062199623502295L, (long)var1Fixall);
                                            }
                                            ShaderManager = AutoBuff.f;
                                            v30 = var28_18;
                                            if (var1Fixall > 0L) {
                                                if (v30 != null) break block78;
                                            }
                                            ** GOTO lbl200
                                        }
                                        catch (NumberFormatException v31) {
                                            throw ReflectionInterop.a("A", (Object)v31, (long)-8808062199623502295L, (long)var1Fixall);
                                        }
                                        if (ShaderManager >= AutoBuff.m.H(var13_7)) break block79;
                                    }
                                    catch (NumberFormatException v32) {
                                        throw ReflectionInterop.a("A", (Object)v32, (long)-8808062199623502295L, (long)var1Fixall);
                                    }
                                    v33 = StatusEffects.INSTANT_HEALTH;
                                    Intrinsics.checkNotNullExpressionValue(v33, (String)AutoBuff.b("i", (int)14939, (long)(1897175886043866657L ^ var1Fixall)));
                                    AutoBuff.m.M(var7_4, v33);
                                }
                                catch (NumberFormatException v34) {
                                    throw ReflectionInterop.a("A", (Object)v34, (long)-8808062199623502295L, (long)var1Fixall);
                                }
                            }
                            ShaderManager = (int)var29_16.hasStatusEffect(StatusEffects.REGENERATION);
                        }
                        try {
                            block81: {
                                try {
                                    try {
                                        try {
                                            if (var1Fixall <= 0L) break block80;
                                            v30 = var28_18;
lbl200:
                                            // WatermarkWidget sources

                                            if (v30 != null) break block80;
                                            if (ShaderManager != 0) break block81;
                                        }
                                        catch (NumberFormatException v35) {
                                            throw ReflectionInterop.a("A", (Object)v35, (long)-8808062199623502295L, (long)var1Fixall);
                                        }
                                        v36 = AutoBuff.m;
                                        if (var28_18 != null) break block82;
                                    }
                                    catch (NumberFormatException v37) {
                                        throw ReflectionInterop.a("A", (Object)v37, (long)-8808062199623502295L, (long)var1Fixall);
                                    }
                                    if (var1Fixall < 0L) break block82;
                                    if (v36.i(var3_2) != EnumHolder87.LackOfRegen) {
                                    }
                                    ** GOTO lbl235
                                }
                                catch (NumberFormatException v38) {
                                    throw ReflectionInterop.a("A", (Object)v38, (long)-8808062199623502295L, (long)var1Fixall);
                                }
                            }
                            ShaderManager = (cfr_tempFixall = var29_16.getHealth() + var29_16.getAbsorptionAmount() - (float)AutoBuff.m.e(var19_10)) == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                        }
                        catch (NumberFormatException v39) {
                            throw ReflectionInterop.a("A", (Object)v39, (long)-8808062199623502295L, (long)var1Fixall);
                        }
                    }
                    try {
                        try {
                            try {
                                if (ShaderManager >= 0) break block83;
                                v36 = AutoBuff.m;
                                if (var1Fixall <= 0L || var28_18 != null) break block82;
                            }
                            catch (NumberFormatException v40) {
                                throw ReflectionInterop.a("A", (Object)v40, (long)-8808062199623502295L, (long)var1Fixall);
                            }
                            if (v36.i(var3_2) != EnumHolder87.Health) break block83;
                        }
                        catch (NumberFormatException v41) {
                            throw ReflectionInterop.a("A", (Object)v41, (long)-8808062199623502295L, (long)var1Fixall);
                        }
lbl235:
                        // WatermarkWidget sources

                        v36 = AutoBuff.m;
                    }
                    catch (NumberFormatException v42) {
                        throw ReflectionInterop.a("A", (Object)v42, (long)-8808062199623502295L, (long)var1Fixall);
                    }
                }
                try {
                    v43 = v36.I((char)var23_12, var24_13, var25_14);
                    if (var1Fixall < 0L || var28_18 != null) break block84;
                    if (v43 == 0) break block83;
                }
                catch (NumberFormatException v44) {
                    throw ReflectionInterop.a("A", (Object)v44, (long)-8808062199623502295L, (long)var1Fixall);
                }
                v43 = AutoBuff.f;
            }
            try {
                if (v43 < AutoBuff.m.H(var13_7)) {
                    v45 = StatusEffects.REGENERATION;
                    Intrinsics.checkNotNullExpressionValue(v45, (String)AutoBuff.b("i", (int)27262, (long)(3818669818617574936L ^ var1Fixall)));
                    AutoBuff.m.M(var7_4, v45);
                }
            }
            catch (NumberFormatException v46) {
                throw ReflectionInterop.a("A", (Object)v46, (long)-8808062199623502295L, (long)var1Fixall);
            }
        }
        AutoBuff.R.S(var15_8);
    }

    private final void M(long l10, RegistryEntry registryEntry) {
        block4: {
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            int n16;
            block5: {
                long l11 = l10 = b ^ l10;
                long l12 = l11 ^ 0x2FFAF7C02F5FL;
                long l13 = l11 ^ 0x50564E8E8067L;
                n16 = (int)(l13 >>> 32);
                n15 = (int)(l13 << 32 >>> 56);
                n14 = (int)(l13 << 40 >>> 40);
                long l14 = l11 ^ 0x138D7B0AA58L;
                n13 = (int)(l14 >>> 48);
                n12 = (int)(l14 << 16 >>> 48);
                n11 = (int)(l14 << 32 >>> 32);
                n10 = this.k(registryEntry, l12);
                CallSite callSite = ReflectionInterop.a("A", (long)7576137436507376753L, (long)l10);
                try {
                    try {
                        if (callSite != null) break block4;
                        if (n10 != -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7632517946669193734L, (long)l10);
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7632517946669193734L, (long)l10);
                }
            }
            ItemUtil.I.X(n10, n16, (byte)n15, n14, this.p((char)n13, (short)n12, n11), AutoBuff::d);
        }
    }

    private final int k(RegistryEntry registryEntry, long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x574757CF3C93L;
        long l13 = l11 ^ 0x72EC3D7B4EBEL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        return ItemUtil.I.M(arg_0 -> AutoBuff.V(registryEntry, arg_0), l12, this.p((char)n10, (short)n11, n12)).I();
    }

    private final boolean w(int n10, char c10, RegistryEntry registryEntry, char c11) {
        int n11;
        block10: {
            block9: {
                CallSite callSite;
                long l10;
                block8: {
                    long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ b;
                    long l12 = l11 ^ 0xB7D908FD3E7L;
                    long l13 = l11 ^ 0x39CA72DE968DL;
                    callSite = ReflectionInterop.a("A", (long)-3390701534553492061L, (long)l10);
                    try {
                        try {
                            n11 = Mc.f(l12).hasStatusEffect(registryEntry);
                            if (callSite != null) break block8;
                            if (n11 != 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3441259658485144620L, (long)l10);
                        }
                        n11 = this.k(registryEntry, l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3441259658485144620L, (long)l10);
                    }
                }
                try {
                    try {
                        if (callSite != null) break block10;
                        if (n11 == -1) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3441259658485144620L, (long)l10);
                    }
                    n11 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3441259658485144620L, (long)l10);
                }
            }
            n11 = 0;
        }
        return n11 != 0;
    }

    private final boolean E(long l10, ItemStack itemStack, RegistryEntry registryEntry) {
        boolean bl2;
        block22: {
            block23: {
                Item item;
                CallSite callSite;
                block18: {
                    block17: {
                        l10 = b ^ l10;
                        callSite = ReflectionInterop.a("A", (long)-6168306783575847113L, (long)l10);
                        try {
                            ItemStack itemStack2;
                            try {
                                if (callSite != null || (itemStack2 = itemStack) == null) break block17;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                            }
                            item = itemStack2.getItem();
                            break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                        }
                    }
                    item = null;
                }
                if (item instanceof SplashPotionItem) {
                    block21: {
                        Iterable iterable;
                        block19: {
                            Iterable iterable2;
                            block20: {
                                Iterable iterable3 = ((PotionContentsComponent)itemStack.getOrDefault(DataComponentTypes.POTION_CONTENTS, (Object)PotionContentsComponent.DEFAULT)).getEffects();
                                Intrinsics.checkNotNullExpressionValue(iterable3, (String)((Object)AutoBuff.b("i", (int)14041, (long)(0x223FCDB7CF9C5CEL ^ l10))));
                                iterable2 = iterable3;
                                boolean bl3 = false;
                                try {
                                    try {
                                        try {
                                            try {
                                                iterable = iterable2;
                                                if (callSite != null) break block19;
                                                if (!(iterable instanceof Collection)) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                                            }
                                            iterable = (Collection)iterable2;
                                            if (callSite != null) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                                        }
                                        if (!iterable.isEmpty()) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                                    }
                                    bl2 = false;
                                    break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                                }
                            }
                            iterable = iterable2;
                        }
                        for (Object t10 : iterable) {
                            StatusEffectInstance statusEffectInstance = (StatusEffectInstance)t10;
                            boolean bl4 = false;
                            boolean bl5 = Intrinsics.areEqual(statusEffectInstance.getEffectType(), registryEntry);
                            while (bl5) {
                                bl5 = true;
                                if (l10 <= 0L || callSite != null) continue;
                                break block21;
                            }
                        }
                        bl2 = false;
                    }
                    try {
                        if (l10 < 0L) break block22;
                        if (!bl2) break block23;
                        bl2 = true;
                        break block22;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6149036573815400128L, (long)l10);
                    }
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean r(long var1Fixall) {
        block94: {
            block106: {
                block95: {
                    block108: {
                        block107: {
                            block104: {
                                block103: {
                                    block102: {
                                        block101: {
                                            block100: {
                                                block98: {
                                                    block96: {
                                                        block97: {
                                                            block92: {
                                                                block93: {
                                                                    block90: {
                                                                        block91: {
                                                                            block88: {
                                                                                block89: {
                                                                                    block86: {
                                                                                        block87: {
                                                                                            block84: {
                                                                                                EnumHolder135 = var1Fixall = AutoBuff.b ^ var1Fixall;
                                                                                                var3_2 = EnumHolder135 ^ 43249656149241L;
                                                                                                var5_3 = EnumHolder135 ^ 102292556303863L;
                                                                                                var7_4 = EnumHolder135 ^ 59119773430570L;
                                                                                                var9_5 = EnumHolder135 ^ 12901182817661L;
                                                                                                Proxy = EnumHolder135 ^ 105419904908248L;
                                                                                                var11_6 = (int)(Proxy >>> 48);
                                                                                                var12_7 = (int)(Proxy << 16 >>> 32);
                                                                                                var13_8 = (int)(Proxy << 48 >>> 48);
                                                                                                var14_9 = EnumHolder135 ^ 81705734442125L;
                                                                                                var16_10 = EnumHolder135 ^ 120917344671950L;
                                                                                                ShaderManager = EnumHolder135 ^ 11387484984745L;
                                                                                                var18_11 = (int)(ShaderManager >>> 32);
                                                                                                var19_12 = (int)(ShaderManager << 32 >>> 48);
                                                                                                var20_13 = (int)(ShaderManager << 48 >>> 48);
                                                                                                var21_14 = EnumHolder135 ^ 40374554001652L;
                                                                                                var23_15 = EnumHolder135 ^ 79446763986941L;
                                                                                                var25_16 = EnumHolder135 ^ 69082152707409L;
                                                                                                var27_17 = EnumHolder135 ^ 128252194073139L;
                                                                                                var29_18 = EnumHolder135 ^ 82312228481113L;
                                                                                                var32_19 = ReflectionInterop.a("A", (long)5683992009130748851L, (long)var1Fixall);
                                                                                                try {
                                                                                                    block85: {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    Internal36 = AutoBuff.R.s(var29_18, (int)(AutoBuff.c("p", (int)11160, (long)(637827379207197838L ^ var1Fixall)) + (int)Math.floor((double)EntityUtil28.h(EntityUtil28.o, null, 1, var27_17, null) / 50.0)));
                                                                                                                    if (var32_19 != null) break block84;
                                                                                                                    if (!Internal36) break block85;
                                                                                                                }
                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                                }
                                                                                                                EnumHolder136 = Mc.f((long)var5_3).age;
                                                                                                                EnumHolder137 = var32_19;
                                                                                                                if (var1Fixall > 0L) {
                                                                                                                    if (EnumHolder137 != null) break block86;
                                                                                                                }
                                                                                                                ** GOTO lbl64
                                                                                                            }
                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                            }
                                                                                                            if (EnumHolder136 > AutoBuff.c("p", (int)14909, (long)(1624049954617771305L ^ var1Fixall))) break block87;
                                                                                                        }
                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                        }
                                                                                                    }
                                                                                                    Internal36 = false;
                                                                                                }
                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                }
                                                                                            }
                                                                                            return Internal36;
                                                                                        }
                                                                                        EnumHolder136 = (int)Aura.B.Z(var7_4);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        EnumHolder137 = var32_19;
lbl64:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (EnumHolder137 != null) break block88;
                                                                                                        if (EnumHolder136 == 0) break block89;
                                                                                                    }
                                                                                                    catch (NumberFormatException v10) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v10, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                    }
                                                                                                    if (Aura.B.hL() == null) break block89;
                                                                                                }
                                                                                                catch (NumberFormatException v11) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v11, (long)5633553330436898244L, (long)var1Fixall);
                                                                                                }
                                                                                                cfr_temp_0 = Mc.f(var5_3).getAttackCooldownProgress(1.0f) - 0.5f;
                                                                                                EnumHolder136 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                                v12 = var32_19;
                                                                                                if (var1Fixall > 0L) {
                                                                                                    if (v12 != null) break block88;
                                                                                                }
                                                                                                ** GOTO lbl95
                                                                                            }
                                                                                            catch (NumberFormatException v13) {
                                                                                                throw ReflectionInterop.a("A", (Object)v13, (long)5633553330436898244L, (long)var1Fixall);
                                                                                            }
                                                                                            if (EnumHolder136 <= 0) break block89;
                                                                                        }
                                                                                        catch (NumberFormatException v14) {
                                                                                            throw ReflectionInterop.a("A", (Object)v14, (long)5633553330436898244L, (long)var1Fixall);
                                                                                        }
                                                                                        return false;
                                                                                    }
                                                                                    catch (NumberFormatException v15) {
                                                                                        throw ReflectionInterop.a("A", (Object)v15, (long)5633553330436898244L, (long)var1Fixall);
                                                                                    }
                                                                                }
                                                                                EnumHolder136 = (int)Mc.f(var5_3).isGliding();
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v12 = var32_19;
lbl95:
                                                                                    // WatermarkWidget sources

                                                                                    if (var1Fixall >= 0L) {
                                                                                        if (v12 != null) break block90;
                                                                                        if (EnumHolder136 == 0) break block91;
                                                                                    }
                                                                                    ** GOTO lbl115
                                                                                }
                                                                                catch (NumberFormatException v16) {
                                                                                    throw ReflectionInterop.a("A", (Object)v16, (long)5633553330436898244L, (long)var1Fixall);
                                                                                }
                                                                                return false;
                                                                            }
                                                                            catch (NumberFormatException v17) {
                                                                                throw ReflectionInterop.a("A", (Object)v17, (long)5633553330436898244L, (long)var1Fixall);
                                                                            }
                                                                        }
                                                                        v18 = StatusEffects.SPEED;
                                                                        Intrinsics.checkNotNullExpressionValue(v18, (String)AutoBuff.b("i", (int)19451, (long)(4719842949148335227L ^ var1Fixall)));
                                                                        var31_20 = v18;
                                                                        EnumHolder136 = (int)this.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v12 = var32_19;
lbl115:
                                                                                // WatermarkWidget sources

                                                                                if (var1Fixall >= 0L) {
                                                                                    if (v12 != null) break block92;
                                                                                    if (EnumHolder136 == 0) break block93;
                                                                                }
                                                                                ** GOTO lbl141
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw ReflectionInterop.a("A", (Object)v19, (long)5633553330436898244L, (long)var1Fixall);
                                                                            }
                                                                            EnumHolder136 = (int)this.c(var16_10);
                                                                            if (var32_19 != null) break block94;
                                                                        }
                                                                        catch (NumberFormatException v20) {
                                                                            throw ReflectionInterop.a("A", (Object)v20, (long)5633553330436898244L, (long)var1Fixall);
                                                                        }
                                                                        if (EnumHolder136 != 0) break block95;
                                                                    }
                                                                    catch (NumberFormatException v21) {
                                                                        throw ReflectionInterop.a("A", (Object)v21, (long)5633553330436898244L, (long)var1Fixall);
                                                                    }
                                                                }
                                                                v22 = StatusEffects.STRENGTH;
                                                                Intrinsics.checkNotNullExpressionValue(v22, (String)AutoBuff.b("i", (int)13148, (long)(8706618303739405508L ^ var1Fixall)));
                                                                var31_20 = v22;
                                                                EnumHolder136 = (int)this.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        v12 = var32_19;
lbl141:
                                                                        // WatermarkWidget sources

                                                                        if (var1Fixall > 0L) {
                                                                            if (v12 != null) break block96;
                                                                            if (EnumHolder136 == 0) break block97;
                                                                        }
                                                                        ** GOTO lbl168
                                                                    }
                                                                    catch (NumberFormatException v23) {
                                                                        throw ReflectionInterop.a("A", (Object)v23, (long)5633553330436898244L, (long)var1Fixall);
                                                                    }
                                                                    EnumHolder136 = this.K(var9_5);
                                                                    if (var32_19 != null) break block94;
                                                                }
                                                                catch (NumberFormatException v24) {
                                                                    throw ReflectionInterop.a("A", (Object)v24, (long)5633553330436898244L, (long)var1Fixall);
                                                                }
                                                                if (EnumHolder136 != 0) break block95;
                                                            }
                                                            catch (NumberFormatException v25) {
                                                                throw ReflectionInterop.a("A", (Object)v25, (long)5633553330436898244L, (long)var1Fixall);
                                                            }
                                                        }
                                                        v26 = StatusEffects.FIRE_RESISTANCE;
                                                        Intrinsics.checkNotNullExpressionValue(v26, (String)AutoBuff.b("i", (int)13781, (long)(5949457645710418514L ^ var1Fixall)));
                                                        var31_20 = v26;
                                                        EnumHolder136 = (int)this.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                                    }
                                                    try {
                                                        block99: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v12 = var32_19;
lbl168:
                                                                        // WatermarkWidget sources

                                                                        if (var1Fixall > 0L) {
                                                                            if (v12 != null) break block98;
                                                                            if (EnumHolder136 == 0) break block99;
                                                                        }
                                                                        ** GOTO lbl194
                                                                    }
                                                                    catch (NumberFormatException v27) {
                                                                        throw ReflectionInterop.a("A", (Object)v27, (long)5633553330436898244L, (long)var1Fixall);
                                                                    }
                                                                    EnumHolder136 = (int)this.t(var14_9);
                                                                    if (var32_19 != null) break block94;
                                                                }
                                                                catch (NumberFormatException v28) {
                                                                    throw ReflectionInterop.a("A", (Object)v28, (long)5633553330436898244L, (long)var1Fixall);
                                                                }
                                                                if (EnumHolder136 != 0) break block95;
                                                            }
                                                            catch (NumberFormatException v29) {
                                                                throw ReflectionInterop.a("A", (Object)v29, (long)5633553330436898244L, (long)var1Fixall);
                                                            }
                                                        }
                                                        EnumHolder136 = (cfr_tempFixall = Mc.f(var5_3).getHealth() + Mc.f(var5_3).getAbsorptionAmount() - (float)this.V(var21_14)) == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v30) {
                                                        throw ReflectionInterop.a("A", (Object)v30, (long)5633553330436898244L, (long)var1Fixall);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var1Fixall <= 0L) break block100;
                                                        v12 = var32_19;
lbl194:
                                                        // WatermarkWidget sources

                                                        if (v12 != null) break block100;
                                                        if (EnumHolder136 >= 0) break block101;
                                                    }
                                                    catch (NumberFormatException v31) {
                                                        throw ReflectionInterop.a("A", (Object)v31, (long)5633553330436898244L, (long)var1Fixall);
                                                    }
                                                    v32 = this;
                                                    v33 = var32_19;
                                                    if (var1Fixall >= 0L) {
                                                        if (v33 != null) break block102;
                                                    }
                                                    ** GOTO lbl231
                                                }
                                                catch (NumberFormatException v34) {
                                                    throw ReflectionInterop.a("A", (Object)v34, (long)5633553330436898244L, (long)var1Fixall);
                                                }
                                                v35 = StatusEffects.INSTANT_HEALTH;
                                                Intrinsics.checkNotNullExpressionValue(v35, (String)AutoBuff.b("i", (int)1406, (long)(6948944310738129628L ^ var1Fixall)));
                                                var31_20 = v35;
                                                EnumHolder136 = (int)v32.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                            }
                                            try {
                                                try {
                                                    if (var1Fixall >= 0L) {
                                                        if (EnumHolder136 == 0) break block101;
                                                        EnumHolder136 = (int)this.u(var23_15);
                                                    }
                                                    if (var32_19 != null) break block94;
                                                }
                                                catch (NumberFormatException v36) {
                                                    throw ReflectionInterop.a("A", (Object)v36, (long)5633553330436898244L, (long)var1Fixall);
                                                }
                                                if (EnumHolder136 != 0) break block95;
                                            }
                                            catch (NumberFormatException v37) {
                                                throw ReflectionInterop.a("A", (Object)v37, (long)5633553330436898244L, (long)var1Fixall);
                                            }
                                        }
                                        v32 = this;
                                    }
                                    try {
                                        try {
                                            v33 = var32_19;
lbl231:
                                            // WatermarkWidget sources

                                            if (v33 != null) break block103;
                                            if (v32.i(var3_2) == EnumHolder87.LackOfRegen) {
                                            }
                                            ** GOTO lbl264
                                        }
                                        catch (NumberFormatException v38) {
                                            throw ReflectionInterop.a("A", (Object)v38, (long)5633553330436898244L, (long)var1Fixall);
                                        }
                                        v32 = this;
                                    }
                                    catch (NumberFormatException v39) {
                                        throw ReflectionInterop.a("A", (Object)v39, (long)5633553330436898244L, (long)var1Fixall);
                                    }
                                }
                                v40 = StatusEffects.REGENERATION;
                                Intrinsics.checkNotNullExpressionValue(v40, (String)AutoBuff.b("i", (int)20587, (long)(3736926906826508262L ^ var1Fixall)));
                                var31_20 = v40;
                                try {
                                    block105: {
                                        try {
                                            try {
                                                try {
                                                    v41 = (float)v32.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                                    if (var1Fixall < 0L || var32_19 != null) break block104;
                                                    if (v41 == false) break block105;
                                                }
                                                catch (NumberFormatException v42) {
                                                    throw ReflectionInterop.a("A", (Object)v42, (long)5633553330436898244L, (long)var1Fixall);
                                                }
                                                EnumHolder136 = (int)this.I((char)var11_6, var12_7, var13_8);
                                                if (var32_19 != null) break block94;
                                            }
                                            catch (NumberFormatException v43) {
                                                throw ReflectionInterop.a("A", (Object)v43, (long)5633553330436898244L, (long)var1Fixall);
                                            }
                                            if (EnumHolder136 != 0) break block95;
                                        }
                                        catch (NumberFormatException v44) {
                                            throw ReflectionInterop.a("A", (Object)v44, (long)5633553330436898244L, (long)var1Fixall);
                                        }
                                    }
                                    v41 = (cfr_temp_2 = Mc.f(var5_3).getHealth() + Mc.f(var5_3).getAbsorptionAmount() - (float)this.e(var25_16)) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                }
                                catch (NumberFormatException v45) {
                                    throw ReflectionInterop.a("A", (Object)v45, (long)5633553330436898244L, (long)var1Fixall);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (v41 >= 0) break block106;
                                        v46 = this;
                                        if (var32_19 != null) break block107;
                                    }
                                    catch (NumberFormatException v47) {
                                        throw ReflectionInterop.a("A", (Object)v47, (long)5633553330436898244L, (long)var1Fixall);
                                    }
                                    if (v46.i(var3_2) != EnumHolder87.Health) break block106;
                                }
                                catch (NumberFormatException v48) {
                                    throw ReflectionInterop.a("A", (Object)v48, (long)5633553330436898244L, (long)var1Fixall);
                                }
                                v46 = this;
                            }
                            catch (NumberFormatException v49) {
                                throw ReflectionInterop.a("A", (Object)v49, (long)5633553330436898244L, (long)var1Fixall);
                            }
                        }
                        v50 = StatusEffects.REGENERATION;
                        Intrinsics.checkNotNullExpressionValue(v50, (String)AutoBuff.b("i", (int)20587, (long)(3736926906826508262L ^ var1Fixall)));
                        var31_20 = v50;
                        try {
                            try {
                                EnumHolder136 = (int)v46.w(var18_11, (char)var19_12, var31_20, (char)var20_13);
                                v51 = var32_19;
                                if (var1Fixall > 0L) {
                                    if (v51 != null) break block108;
                                    if (EnumHolder136 == 0) break block106;
                                }
                                ** GOTO lbl309
                            }
                            catch (NumberFormatException v52) {
                                throw ReflectionInterop.a("A", (Object)v52, (long)5633553330436898244L, (long)var1Fixall);
                            }
                            EnumHolder136 = (int)this.I((char)var11_6, var12_7, var13_8);
                        }
                        catch (NumberFormatException v53) {
                            throw ReflectionInterop.a("A", (Object)v53, (long)5633553330436898244L, (long)var1Fixall);
                        }
                    }
                    try {
                        v51 = var32_19;
lbl309:
                        // WatermarkWidget sources

                        if (v51 != null) break block94;
                        if (EnumHolder136 == 0) break block106;
                    }
                    catch (NumberFormatException v54) {
                        throw ReflectionInterop.a("A", (Object)v54, (long)5633553330436898244L, (long)var1Fixall);
                    }
                }
                EnumHolder136 = 1;
                break block94;
            }
            EnumHolder136 = 0;
        }
        return (boolean)EnumHolder136;
    }

    private static final boolean s() {
        boolean bl2;
        long l10 = b ^ 0x17D4D09E2847L;
        long l11 = l10 ^ 0x407F380C98FAL;
        try {
            bl2 = m.i(l11) == EnumHolder87.Health;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2149059466744540729L, (long)l10);
        }
        return bl2;
    }

    private static final Unit P() {
        long l10 = b ^ 0x3BAACD4CDDA9L;
        long l11 = l10 ^ 0xB85ACBC59B9L;
        m.W(l11);
        return Unit.INSTANCE;
    }

    private static final Unit d() {
        long l10;
        long l11 = l10 = b ^ 0x2DDC0F02F81FL;
        long l12 = l11 ^ 0x8E0D3761032L;
        long l13 = l11 ^ 0x774D7DAA6D02L;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, (int)AutoBuff.c("p", (int)11160, (long)(0x8DA59BD025DA8D5L ^ l10)), l14, null);
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
        int n11 = f;
        f = n11 + 1;
        return Unit.INSTANCE;
    }

    private static final boolean V(RegistryEntry registryEntry, ItemStack itemStack) {
        long l10 = b ^ 0x2FC3780F13A5L;
        long l11 = l10 ^ 0x5E2404C3B8DCL;
        Intrinsics.checkNotNullParameter(itemStack, (String)((Object)AutoBuff.b("i", (int)11433, (long)(0x62898AFAA0ED2CC9L ^ l10))));
        return m.E(l11, itemStack, registryEntry);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoBuff.b = KeyCombiner.a(-12320789994661486L, 4687336940969258461L, MethodHandles.lookup().lookupClass()).a(246683002287909L);
                        EnumHolder135 = var20 = AutoBuff.b ^ 57391274546395L;
                        var22Fixall = EnumHolder135 ^ 567810699524L;
                        var24_2 = EnumHolder135 ^ 23975193475121L;
                        Proxy = EnumHolder135 ^ 64348821614086L;
                        var26_3 = (int)(Proxy >>> 48);
                        var27_4 = (int)(Proxy << 16 >>> 32);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 43966793007042L;
                        var31_7 = EnumHolder135 ^ 14930347025129L;
                        AutoBuff.e = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[43];
                        var16_11 = 0;
                        var15_12 = "\u00d1\u00ba\u001d\u00b1\u009bQk\u00d8\u00b4\\\u0005S\u00b1\u008d\u008e\u00b7X\u00fa\u00f8)\u00b1_jy\u00e7\u00f7\u00e1dI\u00e5\u00d1\u00a9G\u00f7:[\u00e4\u00aa\u00b5G C\u00c3\u00e3\u00d1\u00961.\u0081\u00c6P\u00bai\u009d\u0087C\u0004\u009b\u00a3v\u0090\u00dc\u00ca*{Z\u00d0{\u0089|Iln\u0010V\u00c8\u0083\u00f1x\u000e~\u00c3\u00f39\u0017x\u000f\u00e5\u00fa\u00f7\u0018\u00dfqH\u00d7\u0001\u00cb\u00c6b\u00b1\u00c9VU{\u00ab\u00af\u00b2\u00ba\u000b'\u00f1\u00e8\u00e9\u009c\u001f A0Xjt\u00f3`~e\u00a2V\u00c6\r_\u00ae\u00e7\u00ec-\u00b5\u00b5\u009b~\u008e\u00e4\u00f1\u00a5K\\\u00d7\u00aa\u00d7& \u00c6CP<#w\u00ef\u00de\u0001\"x;1zJ\u00fc\u000fK2P\u0081r\u00dcZn\u00c1C\u00ac\u000b'\u0001\u0016 \u00fe\u00f0\u00c4\u00be\u00b2/\u0014XhAUwa7k6\u00ba|\u00c6\u00dbu\u009a\u0092v\u0097\u00cc\u000e&\u0007\u00c7{\u00aa\u0018\u00c2$\u009f>\u00cdF[\u0081\u00e2\u009d\u0099\u008e\u008e\u00e1\u009d\u00d9e:<\u000bud\u00b0\u0086 #\u009e\u00c8\u0006&\u00e7G\u00af\u000e\u00d3v\u0091z\u00f6\u00abf\u0098Zy\u00bfes^^\u0007\u0085K\u0003\u00e8i\u00e5\u00fd\u0018\u0093L\u007fu-\u00b0\u00068\u00bc-\u00a2\u0095\u00f3U\u0019k\u00b3\u00ff\u00f1\u00c5\u00e9\u00cf\u00a1F\u0010f\u00fe\u009b\u00b4\u0007\u00f8\u008fE\u00d8`\u0004\u00c3\u00bb\u008b \u00d9\u0010\u00ba\u00c9/\u0091\u00d6(\u0019\u00b0\u00c3\u00ff\u00ea\u00f9\u008fh\u00dc\u00c8 .M\u00d0?\u0000=.\u00d0\u001a\u0088G\u00d68\u0005\u0084t\u00c1ilz#\u0080\u00850?s\u0096N\u00c3\u00e1\u0019\n >\u00afw\u00c5\u00ae\u001cg\u00aa\u00b2\u00a3\u00c7\u00e4\u009f)\u00dc\u0080\u00e6\u007f\u00eb\u0086\u00e08P\u00ce\u00ad\u00cd*;\u00b4\u008f\u00ad\u008c\u0010\u00aa\u00e0&Q\u0007\u00a8\u00a4\u00c93\u00d9\u00eb\u0081\u00d1z\u00b0\u00c8\u0018\u00fd\u00ce\u00a4`C\u00b32\u00f2\u0093\u0094\u0019|\u00a4\u00a7\u00d7v\u00e6\u0000\u009c\\\u00e2\u001e?\u009b\u0010\u00cf\u00ef6\u00142\u0092}\u00d0\u00fd\u00db\u00e0G\u00da\u00c7\u00c2)0\u00be(\u0011w\u008c\u001bP%c)\u00fb\u00e4\u00f06\u00a9\u00f8D\u00d9\u00ee\u00d3\u000b\u0002\u00f4\u00f0=L\u00c3 \u00b4L\u00e1\u00d1\u008d79 g3\u00f7T\u00d6c,\u00a6n\u0094\u00d2W +\u0086\nC\u00e2\u00a7\u008a\u00a8\u00fa\"!>\u00ed\u00b8\u00b4w\u0087\u00e7\u0007P/w\u00d2*0A\u001e\u00c1A\u0087\u0095\u0081\u00106\u00ec\u0002\u00bf\u00abL\f\u00d5V\u00d5\u00c3\u0099\f\u0081\u00f8\u00f30{\u0099=W\"4T\u00ef\u00f1H+\u0082\u00d1X\u00df\u00c4\u00a3\u009a\u00aa\u0002\u0086sc\u0094g\u00ac\u00aco+\u0003\u008agY\u00e5\u0093i/8\u0002\u0090#R\u008a\u00e9Q\u008c\u00ee\\\u0010\u0096c\u00bb\u0082\rd\u0018#\u00d6R\u0088X\u008b\u0003L\u00140\u00d7$\u00b9\u00c5V=K\u0088\u0097\u0006\u001c\u00f2\u001f\u0082\u00f6\u00d1f\u0003\u00e2t\u0095\u00b1c\u0080<\u00ca\u00f9F\u00d1\u0098+f\u00dbG=\u00de\u00a4\u008b\u000e\u0085<\u00cd\u0006\u00ac\u0083b\u00af|\u0018\u00a4e\u00bci)\u00f9\u00aec\u00f2)\u0083~6\u00a0C\u00fe\u00af\u00d5\u00b6\u00b8\u00d8\u009a\u0014a\u0010\u00e2\u00edPm\u0018\u00fb\u00db\u00f4\u0017\u00b1\u00b4fyL\u0098\u00d2(\t\u0082\u009f\u0015\u00f0\u001a\u001b\u00d3Y\b\u00f3\u0007\u009b\u00ef\u00aeU\u008f\u00dd\tB\u00c1\u00de\u008a\u00a8\u00e1\u0012\u00ee\u0014\u0083i\u00b1\u0086!\u00a5\u00c5.,\u00c4pL\u0010a\u0006\u00d8\u00cd\u00bf\u0095l\u00f3)\u00ebbo\u0003\u00f7\u0087\u008f\u0018%\u009a\u00d7\u008e\u0081v\u00be\u00b4\u00fbR4\u0087\u00a0\u001e>\u009co,`\u00bf&\b\u00e2\u007f\u0010\u00fe\u0017+\u0003\u0013\u00b3w\u0090\u00d6\u0003HO\u00ff}|\u00cc \u009f\u00f8\u00bf\u00c6\u00f4\u0012\u00fd\u00e7B\u00f5v\u00d4\u00d8\u00bd\u009e\u00b0\u0015\u00d3i\u008e&\u00e7\u00b6N\u00d8\r\u00a8!\u00a6\u00ba\u00fbz\u0010\u009b;<\u00e8>M\u001a\u00f0\u00c0\u00fd\u00c8\u001a:\u0084U\u00df\u0018\u0001-\u000f\u00c1\u0005OI\u00c2\u0099\u00c3\u00e6\u0014\u0088\u00ff\u00a3\u0005j\u00ab\u00fbd\u00dd\u0091Bj \u008b\u001fk\u0001\u0015\u0093K\u00adR\u00a1P\u00daV\u0092\u00ed\u00fb\u0001\u009fa!\u00bf^T\u00a7\u0084t#\u00b7\u00dfb\u00e1<\u0010\u00c0\u0018\u0007i\u00f5\u0001A\u00de\u008a\u00bd\u00cdx\u00bbx\u00ac_ \u00b3O\u00fb[&b\u00dcx\u0000\u008e\u00b3\u00c9\u0001.\u00ffSo\u00a3\u00bd\u0003\u00ae3j\u00ea4\u0013G\u0082]@\u00b6G\u0018v\u00fb\u00f4\u009f\u00a1\u0080s\u00c9\u00b0x\u00f8\u001c\u00d7\u0005>\u001dL\u00f2\u0014$\u0080\u00a3\u0006I8\u009bm\u00ba\u00f4A]/=N\u0084\u0016\u001c\u00b2\u009bu\u0088\u00fb\u0001\t\u0098\u00e0\u00f9}\u0082\u00cb\u00fb\u009b\u00bf0n\u0095+ 4\u00ad4\u00c9X\u00ca\u0007F\u0085$.\u00e10\u0013\u0017\u00c7\u009c\u0007\u001fh\u00ccm\u00b0\u0018\u0085\u00973\u0000@\u00ef>\u001e\u00bb.\u00ba\u0019{,\u00f8'\u00de(\u00ab\u0013`\u00a5\u00c4\u00c4 B@\u0092\u00f7Gn\u00bep\u00ddvP\u00d6\u00c6\u0088\u00eb\u0014l\u00aa\u001c4\t>\u00c1\u00dcK\u00f4\u00b9\u001b\n\u00c6\u0006P\u0010\u0007k\u00b90pk\u00ebd\u0082B\u00c7]\b\u00d5\u0006\u0096\u0018o\u00ec\u0010$\u009a\u0010\n\u00b1\u00f0\u00a0\u0082\u0083}\u00d8\u00ffClY\u00aat8\u008a#\u0005";
                        var17_13 = "\u00d1\u00ba\u001d\u00b1\u009bQk\u00d8\u00b4\\\u0005S\u00b1\u008d\u008e\u00b7X\u00fa\u00f8)\u00b1_jy\u00e7\u00f7\u00e1dI\u00e5\u00d1\u00a9G\u00f7:[\u00e4\u00aa\u00b5G C\u00c3\u00e3\u00d1\u00961.\u0081\u00c6P\u00bai\u009d\u0087C\u0004\u009b\u00a3v\u0090\u00dc\u00ca*{Z\u00d0{\u0089|Iln\u0010V\u00c8\u0083\u00f1x\u000e~\u00c3\u00f39\u0017x\u000f\u00e5\u00fa\u00f7\u0018\u00dfqH\u00d7\u0001\u00cb\u00c6b\u00b1\u00c9VU{\u00ab\u00af\u00b2\u00ba\u000b'\u00f1\u00e8\u00e9\u009c\u001f A0Xjt\u00f3`~e\u00a2V\u00c6\r_\u00ae\u00e7\u00ec-\u00b5\u00b5\u009b~\u008e\u00e4\u00f1\u00a5K\\\u00d7\u00aa\u00d7& \u00c6CP<#w\u00ef\u00de\u0001\"x;1zJ\u00fc\u000fK2P\u0081r\u00dcZn\u00c1C\u00ac\u000b'\u0001\u0016 \u00fe\u00f0\u00c4\u00be\u00b2/\u0014XhAUwa7k6\u00ba|\u00c6\u00dbu\u009a\u0092v\u0097\u00cc\u000e&\u0007\u00c7{\u00aa\u0018\u00c2$\u009f>\u00cdF[\u0081\u00e2\u009d\u0099\u008e\u008e\u00e1\u009d\u00d9e:<\u000bud\u00b0\u0086 #\u009e\u00c8\u0006&\u00e7G\u00af\u000e\u00d3v\u0091z\u00f6\u00abf\u0098Zy\u00bfes^^\u0007\u0085K\u0003\u00e8i\u00e5\u00fd\u0018\u0093L\u007fu-\u00b0\u00068\u00bc-\u00a2\u0095\u00f3U\u0019k\u00b3\u00ff\u00f1\u00c5\u00e9\u00cf\u00a1F\u0010f\u00fe\u009b\u00b4\u0007\u00f8\u008fE\u00d8`\u0004\u00c3\u00bb\u008b \u00d9\u0010\u00ba\u00c9/\u0091\u00d6(\u0019\u00b0\u00c3\u00ff\u00ea\u00f9\u008fh\u00dc\u00c8 .M\u00d0?\u0000=.\u00d0\u001a\u0088G\u00d68\u0005\u0084t\u00c1ilz#\u0080\u00850?s\u0096N\u00c3\u00e1\u0019\n >\u00afw\u00c5\u00ae\u001cg\u00aa\u00b2\u00a3\u00c7\u00e4\u009f)\u00dc\u0080\u00e6\u007f\u00eb\u0086\u00e08P\u00ce\u00ad\u00cd*;\u00b4\u008f\u00ad\u008c\u0010\u00aa\u00e0&Q\u0007\u00a8\u00a4\u00c93\u00d9\u00eb\u0081\u00d1z\u00b0\u00c8\u0018\u00fd\u00ce\u00a4`C\u00b32\u00f2\u0093\u0094\u0019|\u00a4\u00a7\u00d7v\u00e6\u0000\u009c\\\u00e2\u001e?\u009b\u0010\u00cf\u00ef6\u00142\u0092}\u00d0\u00fd\u00db\u00e0G\u00da\u00c7\u00c2)0\u00be(\u0011w\u008c\u001bP%c)\u00fb\u00e4\u00f06\u00a9\u00f8D\u00d9\u00ee\u00d3\u000b\u0002\u00f4\u00f0=L\u00c3 \u00b4L\u00e1\u00d1\u008d79 g3\u00f7T\u00d6c,\u00a6n\u0094\u00d2W +\u0086\nC\u00e2\u00a7\u008a\u00a8\u00fa\"!>\u00ed\u00b8\u00b4w\u0087\u00e7\u0007P/w\u00d2*0A\u001e\u00c1A\u0087\u0095\u0081\u00106\u00ec\u0002\u00bf\u00abL\f\u00d5V\u00d5\u00c3\u0099\f\u0081\u00f8\u00f30{\u0099=W\"4T\u00ef\u00f1H+\u0082\u00d1X\u00df\u00c4\u00a3\u009a\u00aa\u0002\u0086sc\u0094g\u00ac\u00aco+\u0003\u008agY\u00e5\u0093i/8\u0002\u0090#R\u008a\u00e9Q\u008c\u00ee\\\u0010\u0096c\u00bb\u0082\rd\u0018#\u00d6R\u0088X\u008b\u0003L\u00140\u00d7$\u00b9\u00c5V=K\u0088\u0097\u0006\u001c\u00f2\u001f\u0082\u00f6\u00d1f\u0003\u00e2t\u0095\u00b1c\u0080<\u00ca\u00f9F\u00d1\u0098+f\u00dbG=\u00de\u00a4\u008b\u000e\u0085<\u00cd\u0006\u00ac\u0083b\u00af|\u0018\u00a4e\u00bci)\u00f9\u00aec\u00f2)\u0083~6\u00a0C\u00fe\u00af\u00d5\u00b6\u00b8\u00d8\u009a\u0014a\u0010\u00e2\u00edPm\u0018\u00fb\u00db\u00f4\u0017\u00b1\u00b4fyL\u0098\u00d2(\t\u0082\u009f\u0015\u00f0\u001a\u001b\u00d3Y\b\u00f3\u0007\u009b\u00ef\u00aeU\u008f\u00dd\tB\u00c1\u00de\u008a\u00a8\u00e1\u0012\u00ee\u0014\u0083i\u00b1\u0086!\u00a5\u00c5.,\u00c4pL\u0010a\u0006\u00d8\u00cd\u00bf\u0095l\u00f3)\u00ebbo\u0003\u00f7\u0087\u008f\u0018%\u009a\u00d7\u008e\u0081v\u00be\u00b4\u00fbR4\u0087\u00a0\u001e>\u009co,`\u00bf&\b\u00e2\u007f\u0010\u00fe\u0017+\u0003\u0013\u00b3w\u0090\u00d6\u0003HO\u00ff}|\u00cc \u009f\u00f8\u00bf\u00c6\u00f4\u0012\u00fd\u00e7B\u00f5v\u00d4\u00d8\u00bd\u009e\u00b0\u0015\u00d3i\u008e&\u00e7\u00b6N\u00d8\r\u00a8!\u00a6\u00ba\u00fbz\u0010\u009b;<\u00e8>M\u001a\u00f0\u00c0\u00fd\u00c8\u001a:\u0084U\u00df\u0018\u0001-\u000f\u00c1\u0005OI\u00c2\u0099\u00c3\u00e6\u0014\u0088\u00ff\u00a3\u0005j\u00ab\u00fbd\u00dd\u0091Bj \u008b\u001fk\u0001\u0015\u0093K\u00adR\u00a1P\u00daV\u0092\u00ed\u00fb\u0001\u009fa!\u00bf^T\u00a7\u0084t#\u00b7\u00dfb\u00e1<\u0010\u00c0\u0018\u0007i\u00f5\u0001A\u00de\u008a\u00bd\u00cdx\u00bbx\u00ac_ \u00b3O\u00fb[&b\u00dcx\u0000\u008e\u00b3\u00c9\u0001.\u00ffSo\u00a3\u00bd\u0003\u00ae3j\u00ea4\u0013G\u0082]@\u00b6G\u0018v\u00fb\u00f4\u009f\u00a1\u0080s\u00c9\u00b0x\u00f8\u001c\u00d7\u0005>\u001dL\u00f2\u0014$\u0080\u00a3\u0006I8\u009bm\u00ba\u00f4A]/=N\u0084\u0016\u001c\u00b2\u009bu\u0088\u00fb\u0001\t\u0098\u00e0\u00f9}\u0082\u00cb\u00fb\u009b\u00bf0n\u0095+ 4\u00ad4\u00c9X\u00ca\u0007F\u0085$.\u00e10\u0013\u0017\u00c7\u009c\u0007\u001fh\u00ccm\u00b0\u0018\u0085\u00973\u0000@\u00ef>\u001e\u00bb.\u00ba\u0019{,\u00f8'\u00de(\u00ab\u0013`\u00a5\u00c4\u00c4 B@\u0092\u00f7Gn\u00bep\u00ddvP\u00d6\u00c6\u0088\u00eb\u0014l\u00aa\u001c4\t>\u00c1\u00dcK\u00f4\u00b9\u001b\n\u00c6\u0006P\u0010\u0007k\u00b90pk\u00ebd\u0082B\u00c7]\b\u00d5\u0006\u0096\u0018o\u00ec\u0010$\u009a\u0010\n\u00b1\u00f0\u00a0\u0082\u0083}\u00d8\u00ffClY\u00aat8\u008a#\u0005".length();
                        var14_14 = 40;
                        var13_15 = -1;
lbl30:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl35:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AutoBuff.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "|\u0096\u00c4s\u0001o\u00fb\u009bT\u00begq\u00eb\u0016\u001b]I\u00ce\u0014L\u0002\u00b7vn\u0018x'\u00c2\u0003B\u00f7Hw\u0081\u00838\u00e5V\u00b3\u00bd\u009b1 \u001c\u00aeP\b\"(";
                            var17_13 = "|\u0096\u00c4s\u0001o\u00fb\u009bT\u00begq\u00eb\u0016\u001b]I\u00ce\u0014L\u0002\u00b7vn\u0018x'\u00c2\u0003B\u00f7Hw\u0081\u00838\u00e5V\u00b3\u00bd\u009b1 \u001c\u00aeP\b\"(".length();
                            var14_14 = 24;
                            var13_15 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_15;
                                EnumHolder137 = var15_12.substring(RenderUtil08, RenderUtil08 + var14_14);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AutoBuff.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl61:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoBuff.c = var18_10;
                AutoBuff.d = new String[43];
                AutoBuff.q = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v11 = v11;
                    v11[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[17];
                var3_20 = 0;
                var4_21 = "\u0005\u00b3kNu7\u00d5\u00b9O\u00b4\u0014(\u00f6Ho\u00fd\u00b2\u00c6!WatermarkWidget\u0002\u0005?\r}\u0084:\u00cbD\u0000o'\u00d1\u00d9[0\u00edS\u00be\u00advb\u00d6\u0081\u00d0\u00cb\u00b0u\u00b3e\u001fDot@\u00cf\u00a6\u009f\u00d2\u00f5,V\u00ea\u0000\u00d2\u00c4\u00a8\u00a9\u00bd\\\u009b\u00fdl\u00c1\u0013\u00a2>\u008a\u0010\u00da=\u0083OLszp\u009d\u0082\u0083\u00c2\u0094\u0084\u0088\u00b4E\u00f4\u00e93\u00a4B\u0088E\u007f\u0086\u00a9\u00ac4I\u00fcK\u00ae\u00af\u000bh\u0013\u009c}\u0018|";
                var5_22 = "\u0005\u00b3kNu7\u00d5\u00b9O\u00b4\u0014(\u00f6Ho\u00fd\u00b2\u00c6!WatermarkWidget\u0002\u0005?\r}\u0084:\u00cbD\u0000o'\u00d1\u00d9[0\u00edS\u00be\u00advb\u00d6\u0081\u00d0\u00cb\u00b0u\u00b3e\u001fDot@\u00cf\u00a6\u009f\u00d2\u00f5,V\u00ea\u0000\u00d2\u00c4\u00a8\u00a9\u00bd\\\u009b\u00fdl\u00c1\u0013\u00a2>\u008a\u0010\u00da=\u0083OLszp\u009d\u0082\u0083\u00c2\u0094\u0084\u0088\u00b4E\u00f4\u00e93\u00a4B\u0088E\u007f\u0086\u00a9\u00ac4I\u00fcK\u00ae\u00af\u000bh\u0013\u009c}\u0018|".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v12 = var6_19;
                    v13 = var3_20++;
                    v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl88:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "\u00e7\u00c28\u0092\u008b\u00c9&9\u00cc\u00c0\u00c2_\u000b\u00b7\u00df\u00ce";
                    var5_22 = "\u00e7\u00c28\u0092\u008b\u00c9&9\u00cc\u00c0\u00c2_\u000b\u00b7\u00df\u00ce".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v12 = var6_19;
                        v13 = var3_20++;
                        v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl101:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v14;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v16 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl114:
                // 1 sources

                ** continue;
            }
        }
        AutoBuff.i = var6_19;
        AutoBuff.l = new Integer[17];
        var33_27 = new KProperty[AutoBuff.c("p", (int)21605, (long)(365840853816146914L ^ var20))];
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)13754, (long)(3061645983547224748L ^ var20)), (String)AutoBuff.b("i", (int)23589, (long)(79209363564108570L ^ var20)), 0));
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)14220, (long)(1310752257487597710L ^ var20)), (String)AutoBuff.b("i", (int)23014, (long)(6015767030368771815L ^ var20)), 0));
        var33_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)6002, (long)(239823384518316137L ^ var20)), (String)AutoBuff.b("i", (int)31685, (long)(8710444857630014707L ^ var20)), 0));
        var33_27[3] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)17480, (long)(2469161933641417544L ^ var20)), (String)AutoBuff.b("i", (int)17819, (long)(4715863755733959304L ^ var20)), 0));
        var33_27[4] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)20044, (long)(4308340010545547593L ^ var20)), (String)AutoBuff.b("i", (int)22315, (long)(1150321981824110641L ^ var20)), 0));
        var33_27[5] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)7506, (long)(5854539815337744998L ^ var20)), (String)AutoBuff.b("i", (int)12349, (long)(7920196813954053933L ^ var20)), 0));
        var33_27[AutoBuff.c("p", (int)11160, (long)(637893024597607441L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)28746, (long)(4131146640420321149L ^ var20)), (String)AutoBuff.b("i", (int)12543, (long)(7903614504249882619L ^ var20)), 0));
        var33_27[AutoBuff.c("p", (int)9271, (long)(699595306514058169L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)1199, (long)(5343250403456369574L ^ var20)), (String)AutoBuff.b("i", (int)21652, (long)(6383845686129857441L ^ var20)), 0));
        var33_27[AutoBuff.c("p", (int)31075, (long)(3573699835991512803L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)15610, (long)(3658122251619859398L ^ var20)), (String)AutoBuff.b("i", (int)4040, (long)(588903210262841565L ^ var20)), 0));
        var33_27[AutoBuff.c("p", (int)32564, (long)(3655982650196709559L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBuff.class, (String)AutoBuff.b("i", (int)11829, (long)(3718492168543070523L ^ var20)), (String)AutoBuff.b("i", (int)18369, (long)(3483898777300959472L ^ var20)), 0));
        AutoBuff.C = var33_27;
        AutoBuff.m = new AutoBuff(var31_7);
        AutoBuff.o = SettingFactory.R(AutoBuff.m, (String)AutoBuff.b("i", (int)2413, (long)(1980718199129394782L ^ var20)), true, null, null, (int)AutoBuff.c("p", (int)17536, (long)(8204931537060227844L ^ var20)), var29_6, null);
        AutoBuff.k = SettingFactory.R(AutoBuff.m, (String)AutoBuff.b("i", (int)972, (long)(7084219468297454811L ^ var20)), true, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), var29_6, null);
        AutoBuff.g = SettingFactory.R(AutoBuff.m, (String)AutoBuff.b("i", (int)3510, (long)(4164211275737320111L ^ var20)), true, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), var29_6, null);
        AutoBuff.n = SettingFactory.R(AutoBuff.m, (String)AutoBuff.b("i", (int)32011, (long)(4037566461270538811L ^ var20)), true, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), var29_6, null);
        AutoBuff.t = SettingFactory.o(AutoBuff.m, (String)AutoBuff.b("i", (int)427, (long)(4575171963698923174L ^ var20)), (int)AutoBuff.c("p", (int)11772, (long)(6016462932025606777L ^ var20)), new IntRange(0, (int)AutoBuff.c("p", (int)23996, (long)(7426831949534720547L ^ var20))), var22Fixall, null, null, (int)AutoBuff.c("p", (int)9730, (long)(2618733146309134735L ^ var20)), null);
        AutoBuff.T = SettingFactory.R(AutoBuff.m, (String)AutoBuff.b("i", (int)23392, (long)(13422591051668593L ^ var20)), true, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), var29_6, null);
        AutoBuff.s = SettingFactory.M((ModuleApi)AutoBuff.m, (String)AutoBuff.b("i", (int)32317, (long)(3442541833000204559L ^ var20)), EnumHolder87.LackOfRegen, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), null, var24_2);
        AutoBuff.N = SettingFactory.o(AutoBuff.m, (String)AutoBuff.b("i", (int)18065, (long)(3330122998510322074L ^ var20)), (int)AutoBuff.c("p", (int)11772, (long)(6016462932025606777L ^ var20)), new IntRange(0, (int)AutoBuff.c("p", (int)28296, (long)(6347761111569940750L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), (int)AutoBuff.c("p", (int)11772, (long)(6016462932025606777L ^ var20)), null);
        AutoBuff.P = SettingFactory.o(AutoBuff.m, (String)AutoBuff.b("i", (int)27327, (long)(8629456719775083964L ^ var20)), 3, new IntRange(1, 3), var22Fixall, null, null, (int)AutoBuff.c("p", (int)20770, (long)(8872136010575511208L ^ var20)), null);
        AutoBuff.K = SettingFactory.M((ModuleApi)AutoBuff.m, (String)AutoBuff.b("i", (int)29111, (long)(4969484283642459825L ^ var20)), EnumHolder134.SILENT_FULL, null, null, (int)AutoBuff.c("p", (int)17783, (long)(4667744465140640511L ^ var20)), null, var24_2);
        AutoBuff.R = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5877;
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
                throw new RuntimeException("su/catlean/AutoBuff", exception);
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
            AutoBuff.d[n11] = AutoBuff.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoBuff.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoBuff" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x30ED;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoBuff", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoBuff.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoBuff.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoBuff" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoBuff.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoBuff.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

