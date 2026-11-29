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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.EnumHolder135;
import su.catlean.AcGb7;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;

public final class AntiPhase
extends AutoActionBase {
    @NotNull
    public static final AntiPhase P;
    static final /* synthetic */ KProperty[] K;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final LambdaFn36 q;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting C;
    private static final long k;
    private static final String[] s;
    private static final String[] y;
    private static final Map z;
    private static final long[] A;
    private static final Integer[] B;
    private static final Map V;

    private AntiPhase(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0xA4151D315AEL;
        long cfr_ignored_0 = 0x653B691C78A990F7L ^ l10;
        long cfr_ignoredFixall = 0x68D85A1E75BABA7EL ^ l10;
        super("anti-phase", l11, CategoryRegistry.Q(), 0, false, 12, null);
    }

    private final boolean b(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x66EF5BDF8D97L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, K[0], (short)n11, n12);
    }

    private final SettingGroup T(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x52473FA58A48L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)q.k((short)n10, this, K[1], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x3E5F312BA724L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, K[WatermarkWidget], (short)n11, n12);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x5D9A0970AB3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, K[3], (short)n11, n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x182EB3DDEE31L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, K[4], (short)n11, n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = k ^ l10) ^ 0x7FF6D766F0F5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, K[5], (short)n11, n12);
    }

    @Flow
    private final void K(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11 = l10 = k ^ 0x733F536ED3A1L;
        long l12 = l11 ^ 0xAC484026231L;
        long l13 = l11 ^ 0x4BCEFA3E85A1L;
        long cfr_ignored_0 = 0x371026314EF0DB1AL ^ l10;
        AutoActionBase.J(this, this.J(l13), l12, false, false, null, false, 30, null);
    }

    private final List J(long l10) {
        Collection<Object> collection3;
        block15: {
            boolean bl2;
            AbstractClientPlayerEntity abstractClientPlayerEntity;
            Collection collectioPhaseWidget;
            Iterable iterable;
            int n10;
            long l11;
            block12: {
                boolean bl3;
                boolean bl4;
                block13: {
                    long l12 = l10 = k ^ l10;
                    long l13 = l12 ^ 0x2932815311BFL;
                    int n11 = (int)(l13 >>> 48);
                    int n12 = (int)(l13 << 16 >>> 32);
                    int n13 = (int)(l13 << 48 >>> 48);
                    l11 = l12 ^ 0x70A7A2D9DB18L;
                    long l14 = l12 ^ 0x3A896EB1EEC0L;
                    int n14 = (int)(l14 >>> 48);
                    long l15 = l14 << 16 >>> 16;
                    List list = Mc.i((char)n11, n12, (short)n13).getPlayers();
                    long cfr_ignored_0 = 0x4109D332DFC0B9E1L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(list, "players(...)");
                    Iterable iterable2 = list;
                    boolean bl5 = false;
                    n10 = 0;
                    iterable = iterable2;
                    collectioPhaseWidget = new ArrayList();
                    bl4 = false;
                    for (Object object : iterable) {
                        block14: {
                            abstractClientPlayerEntity = (AbstractClientPlayerEntity)object;
                            bl2 = false;
                            try {
                                try {
                                    if (l10 < 0L) break block12;
                                    Intrinsics.checkNotNull(abstractClientPlayerEntity);
                                    bl3 = P.J((char)n14, l15, (PlayerEntity)abstractClientPlayerEntity);
                                    if (n10 != 0) break block13;
                                    if (n10 != 0) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl3) continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            collectioPhaseWidget.add(object);
                        }
                        if (n10 == 0) continue;
                        break;
                    }
                    iterable2 = (List)collectioPhaseWidget;
                    bl5 = false;
                    iterable = iterable2;
                    long cfr_ignoredFixall = 0x523F3EE670D9C32FL ^ l10;
                    collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                    if (l10 <= 0L) break block12;
                    bl3 = false;
                }
                bl4 = bl3;
            }
            block5: for (Collection<Object> collection3 : iterable) {
                do {
                    Object object;
                    object = collection3;
                    collection3 = collectioPhaseWidget;
                    abstractClientPlayerEntity = (AbstractClientPlayerEntity)object;
                    if (n10 == 0) {
                        Collection<Object> collection4 = collection3;
                        bl2 = false;
                        Intrinsics.checkNotNull(abstractClientPlayerEntity);
                        collection4.add(BlockPos.ofFloored((Position)((Position)P.W(l11, (Entity)abstractClientPlayerEntity))));
                        if (n10 == 0) continue block5;
                    }
                    break block15;
                    collection3 = collectioPhaseWidget;
                } while (l10 <= 0L);
            }
        }
        return (List)collection3;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    @NotNull
    protected List h(long var1Fixall) {
        block29: {
            block28: {
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                block22: {
                                    block23: {
                                        EnumHolder135 = var1Fixall;
                                        var3_2 = EnumHolder135 ^ 36445664811433L;
                                        var5_3 = EnumHolder135 ^ 106155697950328L;
                                        var7_4 = EnumHolder135 ^ 29288377824318L;
                                        var9_5 = EnumHolder135 ^ 8058030903484L;
                                        var12_6 = new ArrayList<E>();
                                        var11_7 = ReflectionInterop.a("A", (long)-7972500306415356328L, (long)var1Fixall);
                                        try {
                                            try {
                                                Proxy = this.y(var5_3);
                                                if (var11_7 != false) break block22;
                                                if (!Proxy) break block23;
                                            }
                                            catch (NumberFormatException ShaderManager) {
                                                throw new NumberFormatException();
                                            }
                                            Internal36 = Blocks.SCAFFOLDING.asItem();
                                            Intrinsics.checkNotNullExpressionValue(Internal36, (String)AntiPhase.c("w", (int)9675, (long)(8201576750571369104L ^ var1Fixall)));
                                            var12_6.add(Internal36);
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Proxy = this.I(var3_2);
                                }
                                try {
                                    try {
                                        EnumHolder136 = var11_7;
                                        if (var1Fixall > 0L) {
                                            if (EnumHolder136 != false) break block24;
                                            if (!Proxy) break block25;
                                        }
                                        ** GOTO lbl58
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    ReflectionUtil157 = Blocks.LADDER.asItem();
                                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)AntiPhase.c("w", (int)6950, (long)(4629710685151464555L ^ var1Fixall)));
                                    var12_6.add(ReflectionUtil157);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                            }
                            Proxy = this.i(var7_4);
                        }
                        try {
                            try {
                                EnumHolder136 = var11_7;
lbl58:
                                // WatermarkWidget sources

                                if (var1Fixall >= 0L) {
                                    if (EnumHolder136 != false) break block26;
                                    if (!Proxy) break block27;
                                }
                                ** GOTO lbl82
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                            v10 = Blocks.VINE.asItem();
                            Intrinsics.checkNotNullExpressionValue(v10, (String)AntiPhase.c("w", (int)6950, (long)(4629710685151464555L ^ var1Fixall)));
                            var12_6.add(v10);
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = this.m(var9_5);
                }
                try {
                    try {
                        EnumHolder136 = var11_7;
lbl82:
                        // WatermarkWidget sources

                        if (EnumHolder136 != false || !Proxy) break block28;
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    v13 = Items.ITEM_FRAME;
                    Intrinsics.checkNotNullExpressionValue(v13, (String)AntiPhase.c("w", (int)2609, (long)(2979994243488161136L ^ var1Fixall)));
                    Proxy = var12_6.add(v13);
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            try {
                v15 = var12_6;
                v16 /* !! */  = var11_7;
                if (var1Fixall >= 0L) {
                    if (v16 /* !! */  == false) break block29;
                    v16 /* !! */  = (CallSite)4;
                }
                ReflectionInterop.a("A", (Object)new int[v16 /* !! */ ], (long)-7940156833636658571L, (long)var1Fixall);
            }
            catch (NumberFormatException v17) {
                throw new NumberFormatException();
            }
        }
        return v15;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean J(char var1Fixall, long var2_2, PlayerEntity var4_3) {
        block52: {
            block53: {
                block50: {
                    block51: {
                        block48: {
                            block49: {
                                block46: {
                                    block47: {
                                        block44: {
                                            block42: {
                                                block43: {
                                                    block40: {
                                                        block41: {
                                                            EnumHolder135 = var5_4 = ((long)var1Fixall << 48 | var2_2 << 16 >>> 16) ^ AntiPhase.k;
                                                            Proxy = EnumHolder135 ^ 88161313989581L;
                                                            var7_5 = (int)(Proxy >>> 48);
                                                            var8_6 = (int)(Proxy << 16 >>> 32);
                                                            var9_7 = (int)(Proxy << 48 >>> 48);
                                                            var10_8 = EnumHolder135 ^ 53006159111800L;
                                                            ShaderManager = EnumHolder135 ^ 1655464423765L;
                                                            var12_9 = (int)(ShaderManager >>> 32);
                                                            var13_10 = (int)(ShaderManager << 32 >>> 48);
                                                            var14_11 = (int)(ShaderManager << 48 >>> 48);
                                                            var15_12 = EnumHolder135 ^ 70271957209592L;
                                                            var17_13 = EnumHolder135 ^ 10700982806890L;
                                                            Internal36 = EnumHolder135 ^ 59467392324234L;
                                                            var19_14 = (int)(Internal36 >>> 32);
                                                            var20_15 = (int)(Internal36 << 32 >>> 32);
                                                            var21_16 = EnumHolder135 ^ 95003351762826L;
                                                            var23_17 = EnumHolder135 ^ 106122800378270L;
                                                            var26_18 = ReflectionInterop.a("A", (long)-1943101123184442816L, (long)var5_4);
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        ReflectionUtil156 = var4_3.isAlive();
                                                                                        if (var26_18 == false) break block40;
                                                                                        if (!ReflectionUtil156) break block41;
                                                                                    }
                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ReflectionUtil156 = Intrinsics.areEqual(Mc.f(var10_8), var4_3);
                                                                                    if (var26_18 == false) break block40;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (ReflectionUtil156) break block41;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ReflectionUtil156 = var4_3.isSwimming();
                                                                            if (var26_18 == false) break block40;
                                                                        }
                                                                        catch (NumberFormatException RenderUtil08) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (ReflectionUtil156) break block41;
                                                                    }
                                                                    catch (NumberFormatException ItemUtil10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v10 = EntityUtil27.F(var12_9, (short)var13_10, var4_3, var14_11);
                                                                    v11 = var26_18;
                                                                    if (var1Fixall >= '\u0000') {
                                                                        if (v11 == false) break block42;
                                                                    }
                                                                    ** GOTO lbl92
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!v10) break block43;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ReflectionUtil156 = false;
                                                    }
                                                    return ReflectionUtil156;
                                                }
                                                v10 = Mc.i((char)var7_5, var8_6, (short)var9_7).isBlockSpaceEmpty((Entity)var4_3, var4_3.getBoundingBox().offset(0.0, 0.1, 0.0).expand(1.0, 0.0, 1.0));
                                            }
                                            try {
                                                block45: {
                                                    try {
                                                        try {
                                                            try {
                                                                v11 = var26_18;
lbl92:
                                                                // WatermarkWidget sources

                                                                if (v11 == false) break block44;
                                                                if (v10) break block45;
                                                            }
                                                            catch (NumberFormatException v14) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v15 = AcGb7.EnumHolder114.O(var4_3, var15_12).size();
                                                            v16 = var26_18;
                                                            if (var1Fixall >= '\u0000') {
                                                                if (v16 == false) break block46;
                                                            }
                                                            ** GOTO lbl131
                                                        }
                                                        catch (NumberFormatException v17) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v15 <= true) break block47;
                                                    }
                                                    catch (NumberFormatException v18) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v10 = false;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        return v10;
                                    }
                                    var25_19 = new Box(BlockPos.ofFloored((Position)((Position)this.W(var17_13, (Entity)var4_3).add(0.0, 0.3, 0.0))));
                                    v15 = this.c(var19_14, var25_19, var20_15);
                                }
                                try {
                                    try {
                                        v16 = var26_18;
lbl131:
                                        // WatermarkWidget sources

                                        if (var2_2 > 0L) {
                                            if (v16 == false) break block48;
                                            if (!v15) break block49;
                                        }
                                        ** GOTO lbl153
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                            }
                            v15 = this.b(var21_16);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v16 = var26_18;
lbl153:
                                        // WatermarkWidget sources

                                        if (v16 == false) break block50;
                                        if (v15) break block51;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    v15 = var4_3.isCrawling();
                                    v23 = var26_18;
                                    if (var1Fixall >= '\u0000') {
                                        if (v23 == false) break block50;
                                    }
                                    ** GOTO lbl186
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                if (!v15) break block51;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    v15 = (cfr_temp_0 = Mc.f(var10_8).distanceTo((Entity)var4_3) - (this.G(var23_17) + 3.0f)) == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                }
                try {
                    v23 = var26_18;
lbl186:
                    // WatermarkWidget sources

                    if (v23 == false) break block52;
                    if (v15 > false) break block53;
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
                v15 = true;
                break block52;
            }
            v15 = false;
        }
        return v15;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean c(int var1Fixall, Box var2_2, int var3_3) {
        block21: {
            block19: {
                block20: {
                    block17: {
                        var4_4 = ((long)var1Fixall << 32 | (long)var3_3 << 32 >>> 32) ^ AntiPhase.k;
                        EnumHolder135 = var4_4 ^ 41430247108085L;
                        var6_5 = (int)(EnumHolder135 >>> 48);
                        var7_6 = (int)(EnumHolder135 << 16 >>> 32);
                        var8_7 = (int)(EnumHolder135 << 48 >>> 48);
                        Proxy = Mc.i((char)var6_5, var7_6, (short)var8_7).getEntities();
                        Intrinsics.checkNotNullExpressionValue(Proxy, (String)AntiPhase.c("w", (int)30528, (long)(4925636351017114292L ^ var4_4)));
                        var10_8 = Proxy;
                        var11_9 = false;
                        var12_10 = var10_8;
                        var13_11 /* !! */  = new ArrayList<E>();
                        var14_12 = false;
                        var15_14 = var12_10.iterator();
                        var9_16 = ReflectionInterop.a("A", (long)3167058876920286448L, (long)var4_4);
                        block12: while (var15_14.hasNext()) {
                            ShaderManager /* !! */  = var15_14.next();
                            while (true) {
                                block18: {
                                    var16_17 = ShaderManager /* !! */ ;
                                    try {
                                        try {
                                            Internal36 = var16_17 instanceof ItemFrameEntity;
                                            if (var1Fixall < 0 || var9_16 != false) break block17;
                                            if (var9_16 != false) break block18;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        if (!Internal36) continue block12;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new NumberFormatException();
                                    }
                                    var13_11 /* !! */ .add(var16_17);
                                }
                                if (var9_16 == false) continue block12;
                                break;
                            }
                            break;
                        }
                        var10_8 = (List)var13_11 /* !! */ ;
                        Internal36 = false;
                        if (var3_3 > 0) {
                            var11_9 = Internal36;
                            try {
                                ShaderManager /* !! */  = var10_8;
                                if (var3_3 < 0) ** continue;
                                if (var9_16 != false) break block19;
                                Internal36 = ShaderManager /* !! */  instanceof Collection;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                        }
                    }
                    try {
                        try {
                            try {
                                if (!Internal36) break block20;
                                ReflectionUtil157 = (Collection)var10_8;
                                if (var9_16 != false) break block19;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                            if (!ReflectionUtil157.isEmpty()) break block20;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        v10 = false;
                        break block21;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                }
                ReflectionUtil157 = var10_8;
            }
            for (Collection var13_11 : ReflectionUtil157) {
                var14_13 = (ItemFrameEntity)var13_11 /* !! */ ;
                var15_15 = false;
                v12 = var14_13.getBoundingBox().intersects(var2_2);
                while (v12) {
                    v12 = true;
                    if (var3_3 < 0 || var9_16 != false) continue;
                    break block21;
                }
            }
            v10 = false;
        }
        return v10;
    }

    @Override
    @NotNull
    protected EnumHolder135 c() {
        return EnumHolder135.NONE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AntiPhase.k = KeyCombiner.a(-6700014929265409796L, 2808573734568805154L, MethodHandles.lookup().lookupClass()).a(263518633728867L);
                        EnumHolder135 = var20 = AntiPhase.k ^ 93830901746127L;
                        var22Fixall = EnumHolder135 ^ 59243285852506L;
                        var24_2 = EnumHolder135 ^ 85202010074648L;
                        var26_3 = EnumHolder135 ^ 98007985534429L;
                        var28_4 = EnumHolder135 ^ 89165352884352L;
                        AntiPhase.z = new HashMap<K, V>(13);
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
                        var18_7 = new String[24];
                        var16_8 = 0;
                        var15_9 = "\u00dby^\u0011QII\u0015\u00d9o+p{\u00d4\u00ab\u00f16\u00bf\u00c6\u00a6R\u0018>!L]\u0097}\u00bd=\u0003\u00ae 2O\u00ea\u00d9\u00a3X}\u00ee\u00d4\u00e6\u00a1`\\\u00e9\u0012O\u00c2\u001a\u001d\u007fR\u001d\u0019U\u0019\u0012\u00c4\u0001\u00a7\u00e0\u00a3j\u0010jFB\u00b7\u00fa{\u0092Y\u00f8\u00b7J \u0086p\u00b3i\u0018\u00a6\u00d2\u00cc\u00a5\u008c\u0000\u00ff\u00da\u00a3\u00abt7\u0093\u008a\u0004X\u00d4\u0086\u00dc4\u00d9\u009b%\u00e6\u0018\u0013\u0094\u00f1.M\u00c2\u0081\u00a9`\u00e4\u0086\u00aa\u0017\u00c2\u0017\u00eb\t\u0019{\u0098\u0019J\u00e7}\u0010\u008fH|B}\u00ab\u00f0\u00cc(\u001a\\,O\u00ca\u0091\u00ca \u00dd\u00e8\u0099\u0084\u00ce)\u00d2\u00bd=\u000f\u0085\\\u008ec\u007f\u00b1\u00e4\u008e\u00ac\u00a3\u00c0!\u00c0--\u00b36\u00fc8\u00b2\u00c8\u00f1\u0010\u00a6^\u00e2\u008bI\u00fb\u0087R\u0018=\u00f6M\u0011 \u00b8\u00ca8\u00e4]o@\u00cc\u001b\u0092?\u00cec\u0010\u00e31y\u0095\u00bb\f.\u0085\u007f1\u00e3N-\u00da\u000eA\u00f3\u0087%t\u00a6\u009d1\u00edWj}\u00d0\u008b\u00d7`\u0018\u00be\u001auS\u008f\u00df\fSo!\u00f3\u00f8\u0017 \u00ee\u00bc\u00b8\u00a2\u0083\u0084K\u00e7\u00eb\u00c5KvP\u00ab*\u00b2n\u0006\u0003\u00c3\u00b7\u00b5&9m/3vy\u009c\u00e0>\u0018\u00b3\u0088\u00c1\u0018\u008cH\u00da&\u0087\u00dd\u008e-\u00b7xC\u0091\u00ed \u00c7k\u00b76~K\u0018y\u0002\u00c7-|\u0003\u009d\u00f6\u0088LC\u00bd$\u00f4\u00ec\u0096\u0081\u0012\u00cb\u00b6\u009f1\t\u00ad\u0010\u00a5\u00bb(QZQ\u00ed-N\u00e7\u00ab\u007f\u00c8\u000bD\u0002 \u00c5\u00a1\u00ff'[\u00fc\u00bc\u00d60\u0007\u0000=5\u0001\u00f7\u0002\u0014I\u00a4\u00d7@~\u0018\u00cdN\u00ff\u0080<g\u0013g#\u0010AH;P\u007f\u000e\f\u00baqR\u00ba\u00f3\u007f\u00118\u00e8\u0010\u00b0\u00cc\u0094\u00edc\u00e2\u00eb\u00ca\u00b7\u008d!_\u00f0\u0003\u00f3=\u0018?\u0080\u008e|i!&\u009e\u00ab\u008f^v=\u00aa\u00f7\u009fla*\u00c6\u00f4?\u00bc\u00dd\u0010G\u00d8\u0015\u0085\u00fc.\u0085\u00e7\u00ce\u00e0m\u00ceI*\u00a14\u0010\u00fc\u00f3(\u00f65\u00b8wq\u0085&171\u00f1\u00e6z \u00db\tSr>L\u000b\u00bf\r\"\u00b4\u00e0\u00f0Q\u001eg\u00e1A7v\u000e'X\u00f6\u00a4\u00ce\u00e3{4\u001d\u00eb;(R\u00e0z\u00b0~\u0081\u00d9\u00ed\u00a6j=\u001cCV\u001f\u0004,cG\u008d\u00cd]*;\u000e\u00c8\u001b\u008f\u00ae7\u00dfP\u00183\u00de\u00a9\u00c2\u00d8\u009f_([\u008c\u00e7\u00cd\u00eczb3\u0014$\u00cc\u00c8\u00ec\u0085?\n\u00fa\u0084\u001d\u00bd\u007f\u00ce.\u001b\u00dfk\u00d3\u0089oSq\u0013S\u00af,\u009f\u00ed\u00fc\u0016\u0087";
                        var17_10 = "\u00dby^\u0011QII\u0015\u00d9o+p{\u00d4\u00ab\u00f16\u00bf\u00c6\u00a6R\u0018>!L]\u0097}\u00bd=\u0003\u00ae 2O\u00ea\u00d9\u00a3X}\u00ee\u00d4\u00e6\u00a1`\\\u00e9\u0012O\u00c2\u001a\u001d\u007fR\u001d\u0019U\u0019\u0012\u00c4\u0001\u00a7\u00e0\u00a3j\u0010jFB\u00b7\u00fa{\u0092Y\u00f8\u00b7J \u0086p\u00b3i\u0018\u00a6\u00d2\u00cc\u00a5\u008c\u0000\u00ff\u00da\u00a3\u00abt7\u0093\u008a\u0004X\u00d4\u0086\u00dc4\u00d9\u009b%\u00e6\u0018\u0013\u0094\u00f1.M\u00c2\u0081\u00a9`\u00e4\u0086\u00aa\u0017\u00c2\u0017\u00eb\t\u0019{\u0098\u0019J\u00e7}\u0010\u008fH|B}\u00ab\u00f0\u00cc(\u001a\\,O\u00ca\u0091\u00ca \u00dd\u00e8\u0099\u0084\u00ce)\u00d2\u00bd=\u000f\u0085\\\u008ec\u007f\u00b1\u00e4\u008e\u00ac\u00a3\u00c0!\u00c0--\u00b36\u00fc8\u00b2\u00c8\u00f1\u0010\u00a6^\u00e2\u008bI\u00fb\u0087R\u0018=\u00f6M\u0011 \u00b8\u00ca8\u00e4]o@\u00cc\u001b\u0092?\u00cec\u0010\u00e31y\u0095\u00bb\f.\u0085\u007f1\u00e3N-\u00da\u000eA\u00f3\u0087%t\u00a6\u009d1\u00edWj}\u00d0\u008b\u00d7`\u0018\u00be\u001auS\u008f\u00df\fSo!\u00f3\u00f8\u0017 \u00ee\u00bc\u00b8\u00a2\u0083\u0084K\u00e7\u00eb\u00c5KvP\u00ab*\u00b2n\u0006\u0003\u00c3\u00b7\u00b5&9m/3vy\u009c\u00e0>\u0018\u00b3\u0088\u00c1\u0018\u008cH\u00da&\u0087\u00dd\u008e-\u00b7xC\u0091\u00ed \u00c7k\u00b76~K\u0018y\u0002\u00c7-|\u0003\u009d\u00f6\u0088LC\u00bd$\u00f4\u00ec\u0096\u0081\u0012\u00cb\u00b6\u009f1\t\u00ad\u0010\u00a5\u00bb(QZQ\u00ed-N\u00e7\u00ab\u007f\u00c8\u000bD\u0002 \u00c5\u00a1\u00ff'[\u00fc\u00bc\u00d60\u0007\u0000=5\u0001\u00f7\u0002\u0014I\u00a4\u00d7@~\u0018\u00cdN\u00ff\u0080<g\u0013g#\u0010AH;P\u007f\u000e\f\u00baqR\u00ba\u00f3\u007f\u00118\u00e8\u0010\u00b0\u00cc\u0094\u00edc\u00e2\u00eb\u00ca\u00b7\u008d!_\u00f0\u0003\u00f3=\u0018?\u0080\u008e|i!&\u009e\u00ab\u008f^v=\u00aa\u00f7\u009fla*\u00c6\u00f4?\u00bc\u00dd\u0010G\u00d8\u0015\u0085\u00fc.\u0085\u00e7\u00ce\u00e0m\u00ceI*\u00a14\u0010\u00fc\u00f3(\u00f65\u00b8wq\u0085&171\u00f1\u00e6z \u00db\tSr>L\u000b\u00bf\r\"\u00b4\u00e0\u00f0Q\u001eg\u00e1A7v\u000e'X\u00f6\u00a4\u00ce\u00e3{4\u001d\u00eb;(R\u00e0z\u00b0~\u0081\u00d9\u00ed\u00a6j=\u001cCV\u001f\u0004,cG\u008d\u00cd]*;\u000e\u00c8\u001b\u008f\u00ae7\u00dfP\u00183\u00de\u00a9\u00c2\u00d8\u009f_([\u008c\u00e7\u00cd\u00eczb3\u0014$\u00cc\u00c8\u00ec\u0085?\n\u00fa\u0084\u001d\u00bd\u007f\u00ce.\u001b\u00dfk\u00d3\u0089oSq\u0013S\u00af,\u009f\u00ed\u00fc\u0016\u0087".length();
                        var14_11 = 32;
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
                            var18_7[var16_8++] = AntiPhase.c(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00c0j\u00c1Q\u00ac\u0091\u00ab7\u00a6j\u0012\u0018B\u0096\u0093gb\u00f5\u00a4PG\u00be\u00ae\u0015Q\u00fdi\u0082\u00c9\u00e0\u0000D8\u00c2\u007f!\u00bf\u0089\u00f9g\u0010%\u00ba\u00b9z\u00a5\u00ebR\u00d7(r|\u009e\u0007\u00e1\u00fc\u001e\u0092A\u0015\u00c8]\u009c\u0016\b-\u0010\rs\u001eo\u00a3k\u00bb\u00adm\u00f4]\u00bb\u00c5b4\u00ba\u00af\u008f\u00e86\u00b7\u00d0";
                            var17_10 = "\u00c0j\u00c1Q\u00ac\u0091\u00ab7\u00a6j\u0012\u0018B\u0096\u0093gb\u00f5\u00a4PG\u00be\u00ae\u0015Q\u00fdi\u0082\u00c9\u00e0\u0000D8\u00c2\u007f!\u00bf\u0089\u00f9g\u0010%\u00ba\u00b9z\u00a5\u00ebR\u00d7(r|\u009e\u0007\u00e1\u00fc\u001e\u0092A\u0015\u00c8]\u009c\u0016\b-\u0010\rs\u001eo\u00a3k\u00bb\u00adm\u00f4]\u00bb\u00c5b4\u00ba\u00af\u008f\u00e86\u00b7\u00d0".length();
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
                            var18_7[var16_8++] = AntiPhase.c(var19_13).intern();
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
                AntiPhase.s = var18_7;
                AntiPhase.y = new String[24];
                AntiPhase.V = new HashMap<K, V>(13);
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
                var6_16 = new long[7];
                var3_17 = 0;
                var4_18 = "1D\u00c5\b\u0094\u0086\u00bcZ\u0015\u00f1R8\u00f2ZA\u0088Gp\u00ad1o}\u00df\"\u00fehy\u00ed\u00e6\u00e6()\u00a48\u00a7\u0003\u00aaq\u0094\u008e";
                var5_19 = "1D\u00c5\b\u0094\u0086\u00bcZ\u0015\u00f1R8\u00f2ZA\u0088Gp\u00ad1o}\u00df\"\u00fehy\u00ed\u00e6\u00e6()\u00a48\u00a7\u0003\u00aaq\u0094\u008e".length();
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
                    var4_18 = "p\u000f\u0084\u0087\u00e4\u0089w(\u00bc\u00e9\u00dcg\"\u0016\u00b0\u0091";
                    var5_19 = "p\u000f\u0084\u0087\u00e4\u0089w(\u00bc\u00e9\u00dcg\"\u0016\u00b0\u0091".length();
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
        AntiPhase.A = var6_16;
        AntiPhase.B = new Integer[7];
        7738305750763348197L ^ var20;
        var30_24 = new KProperty[6];
        8086075805452627548L ^ var20;
        786263949932912136L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "trapCrawlers", "getTrapCrawlers()Z", 0));
        2926015106363607955L ^ var20;
        4564907893066872808L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "group", "getGroup()Lsu/catlean/SettingGroup;", 0));
        5516786261465500209L ^ var20;
        2362987656011364883L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "ladders", "getLadders()Z", 0));
        8312167894500399004L ^ var20;
        2467196666294221630L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "vines", "getVines()Z", 0));
        9166015825840594946L ^ var20;
        5241812193245066563L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "frames", "getFrames()Z", 0));
        8179176416791543744L ^ var20;
        3964541716096404581L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(AntiPhase.class, "scaffoldings", "getScaffoldings()Z", 0));
        AntiPhase.K = var30_24;
        AntiPhase.P = new AntiPhase(var28_4);
        8560868440915678811L ^ var20;
        7656461370767516089L ^ var20;
        AntiPhase.e = SettingFactory.R(AntiPhase.P, "trap-crawlers", false, null, null, 12, var26_3, null);
        4150217578079075260L ^ var20;
        AntiPhase.q = SettingFactory.G(AntiPhase.P, "blocks", EnumHolder108.BOOLS, null, var24_2, 4, null);
        7871638336445783828L ^ var20;
        3179009138302808545L ^ var20;
        AntiPhase.c = SettingFactory.R(AntiPhase.P, "ladders", true, AntiPhase.P.T(var22Fixall), null, 8, var26_3, null);
        8903711200016048523L ^ var20;
        8471161570223369751L ^ var20;
        AntiPhase.m = SettingFactory.R(AntiPhase.P, "vines", true, AntiPhase.P.T(var22Fixall), null, 8, var26_3, null);
        1144755987219462707L ^ var20;
        8471161570223369751L ^ var20;
        AntiPhase.Q = SettingFactory.R(AntiPhase.P, "frames", true, AntiPhase.P.T(var22Fixall), null, 8, var26_3, null);
        5753970492680438967L ^ var20;
        8471161570223369751L ^ var20;
        AntiPhase.C = SettingFactory.R(AntiPhase.P, "scaffoldings", true, AntiPhase.P.T(var22Fixall), null, 8, var26_3, null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7A9;
        if (y[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])z.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    z.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiPhase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = s[n11].getBytes("ISO-8859-1");
            AntiPhase.y[n11] = AntiPhase.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return y[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiPhase.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AntiPhase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1499;
        if (B[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = A[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])V.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    V.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiPhase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiPhase.B[n11] = n12;
        }
        return B[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiPhase.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AntiPhase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiPhase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiPhase.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

