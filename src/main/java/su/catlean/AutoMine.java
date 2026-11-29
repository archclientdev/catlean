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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.Comparator04;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder73;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil98;
import su.catlean.WorldUtil06;
import su.catlean.Bind;
import su.catlean.AutoCrystal;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.Mc;
import su.catlean.ServerPlayers;
import su.catlean.SpeedMine;
import su.catlean.LambdaFn30;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;

public final class AutoMine
extends ModuleBase {
    @NotNull
    public static final AutoMine c;
    static final KProperty[] y;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn30 Y;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final LambdaFn36 L;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final n m;
    @NotNull
    private static List k;
    private static final long d;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] n;
    private static final Map o;

    private AutoMine(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x20A9C5C97142L;
        super(l11, (String)((Object)AutoMine.b("j", (int)11969, (long)(0xB39F3F42FC08266L ^ l10))), CategoryRegistry.Q(), null, 4, null);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x3A05D7899201L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, y[0], (short)n11, n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x10331256983AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, y[1], (short)n11, n12);
    }

    private final boolean m(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ d;
        long l11 = l10 ^ 0x335985CE66ABL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n12, this, y[WatermarkWidget], (short)n13, n14);
    }

    private final boolean J(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ d;
        long l12 = l11 ^ 0x141E8C0D13FBL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, y[3], (short)n11, n12);
    }

    private final boolean s(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x2CCC0CC607C1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n12, this, y[4], (short)n13, n14);
    }

    private final Bind Q(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x4AF9AE3626CBL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Bind)Y.k((short)n12, this, y[5], (short)n13, n14);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x53F489F82EE6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, y[AutoMine.c("y", (int)1137, (long)(0x27D47A93487F4D69L ^ l10))], (short)n11, n12);
    }

    private final boolean b(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x51EF6807ADDDL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n11, this, y[AutoMine.c("y", (int)9206, (long)(0x236DD5D8278B69D9L ^ l10))], (short)n12, n13);
    }

    private final SettingGroup I(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x6C48D45113DEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)L.k((short)n10, this, y[AutoMine.c("y", (int)8487, (long)(0x52474AD7EA2E5505L ^ l10))], (short)n11, n12);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x1AA83C2DE884L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, y[AutoMine.c("y", (int)21204, (long)(0x347E9DC33A39DDAAL ^ l10))], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x6D49C1EB5A40L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, y[AutoMine.c("y", (int)16337, (long)(0x69C9571E48378265L ^ l10))], (short)n11, n12);
    }

    private final boolean x(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x3C6E4FC85892L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, y[AutoMine.c("y", (int)26960, (long)(0x6FAC993A0FCD5632L ^ l10))], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void k(PlayerUpdateEvent var1Fixall) {
        block444: {
            block438: {
                block439: {
                    block440: {
                        block436: {
                            block437: {
                                block407: {
                                    block408: {
                                        block435: {
                                            block434: {
                                                block431: {
                                                    block432: {
                                                        block433: {
                                                            block429: {
                                                                block430: {
                                                                    block425: {
                                                                        block443: {
                                                                            block422: {
                                                                                block423: {
                                                                                    block424: {
                                                                                        block420: {
                                                                                            block421: {
                                                                                                block442: {
                                                                                                    block417: {
                                                                                                        block418: {
                                                                                                            block419: {
                                                                                                                block415: {
                                                                                                                    block416: {
                                                                                                                        block412: {
                                                                                                                            block411: {
                                                                                                                                block409: {
                                                                                                                                    block410: {
                                                                                                                                        block406: {
                                                                                                                                            block344: {
                                                                                                                                                block345: {
                                                                                                                                                    block346: {
                                                                                                                                                        block339: {
                                                                                                                                                            block337: {
                                                                                                                                                                block338: {
                                                                                                                                                                    block335: {
                                                                                                                                                                        block336: {
                                                                                                                                                                            block334: {
                                                                                                                                                                                block333: {
                                                                                                                                                                                    block331: {
                                                                                                                                                                                        block332: {
                                                                                                                                                                                            block441: {
                                                                                                                                                                                                block330: {
                                                                                                                                                                                                    block328: {
                                                                                                                                                                                                        block329: {
                                                                                                                                                                                                            block326: {
                                                                                                                                                                                                                block327: {
                                                                                                                                                                                                                    EnumHolder135 = var2_2 = AutoMine.d ^ 34871503788912L;
                                                                                                                                                                                                                    Proxy = EnumHolder135 ^ 1696619589228L;
                                                                                                                                                                                                                    var4_3 = (int)(Proxy >>> 32);
                                                                                                                                                                                                                    var5_4 = (int)(Proxy << 32 >>> 48);
                                                                                                                                                                                                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                                                                    ShaderManager = EnumHolder135 ^ 33116603289350L;
                                                                                                                                                                                                                    var7_6 = (int)(ShaderManager >>> 32);
                                                                                                                                                                                                                    var8_7 = (int)(ShaderManager << 32 >>> 56);
                                                                                                                                                                                                                    var9_8 = (int)(ShaderManager << 40 >>> 40);
                                                                                                                                                                                                                    var10_9 = EnumHolder135 ^ 94549660451110L;
                                                                                                                                                                                                                    Internal36 = EnumHolder135 ^ 114068502892390L;
                                                                                                                                                                                                                    var12_10 = (int)(Internal36 >>> 48);
                                                                                                                                                                                                                    var13_11 = (int)(Internal36 << 16 >>> 32);
                                                                                                                                                                                                                    var14_12 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                                                                                    ReflectionUtil156 = EnumHolder135 ^ 69221801393536L;
                                                                                                                                                                                                                    var15_13 = (int)(ReflectionUtil156 >>> 48);
                                                                                                                                                                                                                    var16_14 = (int)(ReflectionUtil156 << 16 >>> 48);
                                                                                                                                                                                                                    var17_15 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                                                                                                                                                                                    EnumHolder136 = EnumHolder135 ^ 11711087789728L;
                                                                                                                                                                                                                    var18_16 = (int)(EnumHolder136 >>> 32);
                                                                                                                                                                                                                    var19_17 = (int)(EnumHolder136 << 32 >>> 48);
                                                                                                                                                                                                                    var20_18 = (int)(EnumHolder136 << 48 >>> 48);
                                                                                                                                                                                                                    var21_19 = EnumHolder135 ^ 125942565024742L;
                                                                                                                                                                                                                    var23_20 = EnumHolder135 ^ 28894320839995L;
                                                                                                                                                                                                                    var25_21 = EnumHolder135 ^ 130097953364780L;
                                                                                                                                                                                                                    var27_22 = EnumHolder135 ^ 80451150810838L;
                                                                                                                                                                                                                    var29_23 = EnumHolder135 ^ 82933527087804L;
                                                                                                                                                                                                                    var31_24 = EnumHolder135 ^ 67568844468631L;
                                                                                                                                                                                                                    var33_25 = EnumHolder135 ^ 45259095609668L;
                                                                                                                                                                                                                    var35_26 = EnumHolder135 ^ 61302511144628L;
                                                                                                                                                                                                                    EnumHolder137 = EnumHolder135 ^ 101660268068741L;
                                                                                                                                                                                                                    var37_27 = EnumHolder137 >>> 8;
                                                                                                                                                                                                                    var39_28 = (int)(EnumHolder137 << 56 >>> 56);
                                                                                                                                                                                                                    ReflectionUtil157 = EnumHolder135 ^ 112764894106277L;
                                                                                                                                                                                                                    var40_29 = (int)(ReflectionUtil157 >>> 48);
                                                                                                                                                                                                                    var41_30 = (int)(ReflectionUtil157 << 16 >>> 32);
                                                                                                                                                                                                                    var42_31 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                                                                                    var43_32 = EnumHolder135 ^ 1119919655347L;
                                                                                                                                                                                                                    var45_33 = EnumHolder135 ^ 82487947967732L;
                                                                                                                                                                                                                    var47_34 = EnumHolder135 ^ 111460063729224L;
                                                                                                                                                                                                                    var49_35 = EnumHolder135 ^ 78538683466597L;
                                                                                                                                                                                                                    RenderUtil08 = ReflectionInterop.a("A", (long)-5717406028028789122L, (long)var2_2);
                                                                                                                                                                                                                    AutoMine.k.clear();
                                                                                                                                                                                                                    ItemUtil10 = BlockPos.ofFloored((Position)((Position)this.W(var45_33, (Entity)Mc.f(var21_19))));
                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)AutoMine.b("j", (int)25473, (long)(8575990128505492704L ^ var2_2)));
                                                                                                                                                                                                                    var59_36 = ItemUtil10;
                                                                                                                                                                                                                    var58_37 = RenderUtil08;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                v10 = this.s(var4_3, (short)var5_4, var6_5);
                                                                                                                                                                                                                                if (var58_37 != false) break block326;
                                                                                                                                                                                                                                if (!v10) break block327;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v11, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            v10 = this.C(var49_35);
                                                                                                                                                                                                                            if (var58_37 != false) break block326;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        if (!v10) break block327;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v13, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v10 = this.m(var7_6, (byte)var8_7, var9_8);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (var58_37 != false) break block328;
                                                                                                                                                                                                                        if (!v10) break block329;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v14) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v14, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    v10 = this.p(var25_21);
                                                                                                                                                                                                                    if (var58_37 != false) break block328;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v15) {
                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v15, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (!v10) break block329;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v16) {
                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v16, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            return;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v17 = this;
                                                                                                                                                                                                            if (var58_37 != false) break block330;
                                                                                                                                                                                                            v10 = RenderUtil01.O(v17.Q((short)var12_10, var13_11, var14_12).y(), var33_25);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v18, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (!v10) break block441;
                                                                                                                                                                                                    v17 = this;
                                                                                                                                                                                                }
                                                                                                                                                                                                v17.i((char)var40_29, var59_36.down(), var41_30, true, var42_31);
                                                                                                                                                                                                return;
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    v19 = AutoCrystal.V;
                                                                                                                                                                                                    if (var58_37 != false) break block331;
                                                                                                                                                                                                    if (v19.A7() != null) break block332;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v20) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v20, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                v21 = ServerPlayers.q(ServerPlayers.c, (float)Mc.f(var21_19).getBlockInteractionRange(), EnumHolder113.FOV, false, false, (int)AutoMine.c("y", (int)5559, (long)(2524000296919544191L ^ var2_2)), null, var27_22);
                                                                                                                                                                                                break block333;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v22) {
                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v22, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v19 = AutoCrystal.V;
                                                                                                                                                                                    }
                                                                                                                                                                                    v21 = v19.A7();
                                                                                                                                                                                }
                                                                                                                                                                                var60_38 = v21;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var60_38 == null) break block334;
                                                                                                                                                                                        v23 = AutoMine.m.s(var47_34, (int)AutoMine.c("y", (int)10264, (long)(2032851308604427482L ^ var2_2)));
                                                                                                                                                                                        if (var58_37 != false) break block335;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v24) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v24, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    if (v23) break block336;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v25) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v25, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            return;
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            v26 = this;
                                                                                                                                                                            if (var58_37 != false) break block337;
                                                                                                                                                                            v23 = v26.y(var31_24);
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v27) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v27, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                if (!v23) break block338;
                                                                                                                                                                                v26 = this;
                                                                                                                                                                                v28 = var60_38;
                                                                                                                                                                                if (var58_37 != false) break block339;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v29) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v29, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            if (!v26.D(v28, var43_32)) break block338;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v30) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v30, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v31) {
                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v31, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v26 = this;
                                                                                                                                                            }
                                                                                                                                                            v28 = (Entity)var60_38;
                                                                                                                                                        }
                                                                                                                                                        v32 = BlockPos.ofFloored((Position)((Position)v26.W(var45_33, (Entity)v28)));
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v32, (String)AutoMine.b("j", (int)29789, (long)(4399412776728691479L ^ var2_2)));
                                                                                                                                                        var61_39 = v32;
                                                                                                                                                        var62_40 = new ArrayList<E>();
                                                                                                                                                        var63_41 = new ArrayList<E>();
                                                                                                                                                        v33 = var60_38.getBoundingBox();
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v33, (String)AutoMine.b("j", (int)17853, (long)(877737976666436335L ^ var2_2)));
                                                                                                                                                        var64_42 = v33;
                                                                                                                                                        v34 = BlockPos.ofFloored((double)(var64_42.minX + 0.001), (double)var64_42.minY, (double)(var64_42.minZ + 0.001));
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v34, (String)AutoMine.b("j", (int)29789, (long)(4399412776728691479L ^ var2_2)));
                                                                                                                                                        var63_41.add(v34);
                                                                                                                                                        v35 = BlockPos.ofFloored((double)(var64_42.minX + 0.001), (double)var64_42.minY, (double)(var64_42.maxZ - 0.001));
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v35, (String)AutoMine.b("j", (int)29789, (long)(4399412776728691479L ^ var2_2)));
                                                                                                                                                        var63_41.add(v35);
                                                                                                                                                        v36 = BlockPos.ofFloored((double)(var64_42.maxX - 0.001), (double)var64_42.minY, (double)(var64_42.maxZ - 0.001));
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v36, (String)AutoMine.b("j", (int)29789, (long)(4399412776728691479L ^ var2_2)));
                                                                                                                                                        var63_41.add(v36);
                                                                                                                                                        v37 = BlockPos.ofFloored((double)(var64_42.maxX - 0.001), (double)var64_42.minY, (double)(var64_42.minZ + 0.001));
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v37, (String)AutoMine.b("j", (int)29789, (long)(4399412776728691479L ^ var2_2)));
                                                                                                                                                        var63_41.add(v37);
                                                                                                                                                        for (Object var66_44 : var63_41) {
                                                                                                                                                            block342: {
                                                                                                                                                                block343: {
                                                                                                                                                                    block341: {
                                                                                                                                                                        block340: {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    cfr_temp_0 = Mc.f(var21_19).getEyePos().distanceTo(var66_44.toCenterPos()) - Mc.f(var21_19).getBlockInteractionRange();
                                                                                                                                                                                    v38 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                                                                                    if (var58_37 != false) break block340;
                                                                                                                                                                                    if (v38 <= 0) {
                                                                                                                                                                                    }
                                                                                                                                                                                    ** GOTO lbl218
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v39) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v39, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                v38 = (double)Intrinsics.areEqual(var66_44, var59_36);
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v40) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v40, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (v38 == false) break block341;
lbl218:
                                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                                            if (var58_37 == false) continue;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v41) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v41, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    var67_45 = this.R(var10_9, (BlockPos)var66_44);
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                v42 = Intrinsics.areEqual(var67_45.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                if (var58_37 != false) break block342;
                                                                                                                                                                                if (v42) break block343;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v43) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v43, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            v42 = Intrinsics.areEqual(var67_45.getBlock(), Blocks.ENDER_CHEST);
                                                                                                                                                                            if (var58_37 != false) break block342;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v44) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v44, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        if (!v42) continue;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v45) {
                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v45, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v42 = var62_40.add(var66_44);
                                                                                                                                                            }
                                                                                                                                                            if (var58_37 == false) continue;
                                                                                                                                                        }
                                                                                                                                                        var65_43 = this.R(var10_9, var61_39);
                                                                                                                                                        var66_44 = new ArrayList<E>();
                                                                                                                                                        var67_46 = 0;
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v46 = Intrinsics.areEqual(var65_43.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                if (var58_37 != false) break block344;
                                                                                                                                                                if (v46 != 0) break block345;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v47) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v47, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            v48 = this;
                                                                                                                                                            v49 = var60_38;
                                                                                                                                                            v50 = var63_41;
                                                                                                                                                            if (var58_37 != false) break block346;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v51) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v51, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        var51_47 = v50;
                                                                                                                                                        try {
                                                                                                                                                            if (v48.W(v49, var18_16, var51_47, (short)var19_17, var20_18)) {
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v52) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v52, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        v48 = this;
                                                                                                                                                        v49 = var60_38;
                                                                                                                                                        v50 = var63_41;
                                                                                                                                                    }
                                                                                                                                                    var51_47 = null;
                                                                                                                                                    var52_48 = AutoMine.c("y", (int)27861, (long)(208763296430180358L ^ var2_2));
                                                                                                                                                    var53_49 = false;
                                                                                                                                                    var54_50 = (List)var66_44;
                                                                                                                                                    var55_51 = v50;
                                                                                                                                                    var56_52 = v49;
                                                                                                                                                    var57_53 = v48;
                                                                                                                                                    AutoMine.M((char)var15_13, var57_53, (short)var16_14, var56_52, var55_51, var54_50, var53_49, (int)var52_48, var51_47, var17_15);
                                                                                                                                                    var69_54 = EnumHolder73.e;
                                                                                                                                                    var70_55 = false;
                                                                                                                                                    var71_59 = var69_54;
                                                                                                                                                    var72_63 = new ArrayList<E>();
                                                                                                                                                    var73_65 = false;
                                                                                                                                                    var74_73 = var71_59.iterator();
                                                                                                                                                    while (var74_73.hasNext()) {
                                                                                                                                                        block349: {
                                                                                                                                                            block348: {
                                                                                                                                                                block347: {
                                                                                                                                                                    var75_84 = var74_73.next();
                                                                                                                                                                    var76_92 = (Direction)var75_84;
                                                                                                                                                                    var77_107 = false;
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                if (var58_37 != false) break block345;
                                                                                                                                                                                v53 = var76_92;
                                                                                                                                                                                v54 = Direction.UP;
                                                                                                                                                                                if (var58_37 != false) break block347;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v55) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v55, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            if (v53 == v54) break block348;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v56) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v56, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        v53 = var76_92;
                                                                                                                                                                        v54 = Direction.DOWN;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v57) {
                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v57, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    if (v53 == v54) break block348;
                                                                                                                                                                    v58 = true;
                                                                                                                                                                    break block349;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v59) {
                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v59, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            v58 = false;
                                                                                                                                                        }
                                                                                                                                                        if (!v58) continue;
                                                                                                                                                        var72_63.add(var75_84);
                                                                                                                                                        if (var58_37 == false) continue;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    var68_115 = ((List)var72_63).iterator();
                                                                                                                                                    while (var68_115.hasNext()) {
                                                                                                                                                        block374: {
                                                                                                                                                            block358: {
                                                                                                                                                                block359: {
                                                                                                                                                                    block357: {
                                                                                                                                                                        block356: {
                                                                                                                                                                            block355: {
                                                                                                                                                                                block354: {
                                                                                                                                                                                    block352: {
                                                                                                                                                                                        block350: {
                                                                                                                                                                                            block351: {
                                                                                                                                                                                                var69_54 = (Direction)var68_115.next();
                                                                                                                                                                                                var70_56 = 0.0f;
                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(var61_39.offset((Direction)var69_54), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                                var72_63 = this.R(var10_9, (BlockPos)var71_59);
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v46 = Intrinsics.areEqual(var72_63.getBlock(), Blocks.AIR);
                                                                                                                                                                                                            if (var58_37 != false) break block344;
                                                                                                                                                                                                            if (var58_37 != false) break block350;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v60) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v60, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (v46 == 0) break block351;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v61) {
                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v61, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ++var67_46;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v62) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v62, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            v63 = Intrinsics.areEqual(var72_63.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            block353: {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            if (var58_37 != false) break block352;
                                                                                                                                                                                                            if (v63 != 0) break block353;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v64) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v64, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v63 = (int)Intrinsics.areEqual(var72_63.getBlock(), Blocks.ENDER_CHEST);
                                                                                                                                                                                                        if (var58_37 != false) break block352;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v65) {
                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v65, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (v63 != 0) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl395
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v66) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v66, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            v63 = (cfr_tempFixall = var71_59.toCenterPos().distanceTo(Mc.f(var21_19).getEyePos()) - Mc.f(var21_19).getBlockInteractionRange()) == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v67) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v67, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (var58_37 != false) break block354;
                                                                                                                                                                                            if (v63 <= 0) {
                                                                                                                                                                                            }
                                                                                                                                                                                            ** GOTO lbl395
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v68) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v68, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        v63 = (int)Intrinsics.areEqual(var71_59, var59_36);
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v69) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v69, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    if (v63 == 0) break block355;
lbl395:
                                                                                                                                                                                    // 3 sources

                                                                                                                                                                                    if (var58_37 == false) continue;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v70) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v70, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v71 = var71_59.down();
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v71, (String)AutoMine.b("j", (int)17079, (long)(7048942212987762168L ^ var2_2)));
                                                                                                                                                                            var73_66 = this.R(var10_9, v71);
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v72 = Intrinsics.areEqual(var73_66.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                    if (var58_37 != false) break block356;
                                                                                                                                                                                    if (v72 != 0) break block357;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v73) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v73, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                v72 = Intrinsics.areEqual(var73_66.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v74) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v74, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (var58_37 != false) break block358;
                                                                                                                                                                            if (v72 == 0) break block359;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v75) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v75, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    var70_56 += 6.0f;
                                                                                                                                                                }
                                                                                                                                                                v72 = var74_74 = 1;
                                                                                                                                                            }
                                                                                                                                                            while (var74_74 < 3) {
                                                                                                                                                                block362: {
                                                                                                                                                                    block360: {
                                                                                                                                                                        v76 = var71_59.down().offset((Direction)var69_54, var74_74);
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v76, (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                        var75_84 = this.R(var10_9, v76);
                                                                                                                                                                        v77 = var71_59.offset((Direction)var69_54, var74_74);
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v77, (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                        var76_93 = this.R(var10_9, v77);
                                                                                                                                                                        try {
                                                                                                                                                                            block361: {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                v46 = (int)Intrinsics.areEqual(var75_84.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                if (var58_37 != false) break block344;
                                                                                                                                                                                                if (var58_37 != false) break block360;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v78) {
                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v78, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                            if (v46 != 0) break block361;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v79) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v79, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        v80 = Intrinsics.areEqual(var75_84.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                        if (var58_37 != false) break block360;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v81) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v81, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!v80) break block362;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v82) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v82, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v80 = var76_93.isAir();
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v83) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v83, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    if (v80) {
                                                                                                                                                                        var70_56 += 7.5f;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                ++var74_74;
                                                                                                                                                                if (var58_37 == false) continue;
                                                                                                                                                            }
                                                                                                                                                            var75_84 = EnumHolder73.e;
                                                                                                                                                            var76_94 = false;
                                                                                                                                                            var77_108 = var75_84;
                                                                                                                                                            var78_117 = new ArrayList<E>();
                                                                                                                                                            var79_122 = false;
                                                                                                                                                            var80_126 = var77_108.iterator();
                                                                                                                                                            while (var80_126.hasNext()) {
                                                                                                                                                                block366: {
                                                                                                                                                                    block364: {
                                                                                                                                                                        block365: {
                                                                                                                                                                            block363: {
                                                                                                                                                                                var81_127 = var80_126.next();
                                                                                                                                                                                var82_130 = (Direction)var81_127;
                                                                                                                                                                                var83_131 = false;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            v84 /* !! */  = var82_130;
                                                                                                                                                                                            if (var58_37 == false) {
                                                                                                                                                                                                v85 /* !! */  = Direction.DOWN;
                                                                                                                                                                                                if (var58_37 != false) break block363;
                                                                                                                                                                                            }
                                                                                                                                                                                            ** GOTO lbl-1000
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v86) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v86, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v84 /* !! */  == v85 /* !! */ ) break block364;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v87) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v87, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    v88 = var82_130;
                                                                                                                                                                                    v85 /* !! */  = Direction.UP;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v89) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v89, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (var58_37 != false) break block365;
                                                                                                                                                                                    if (v88 == v85 /* !! */ ) break block364;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v90) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v90, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                v88 = var82_130;
                                                                                                                                                                                v85 /* !! */  = var69_54;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v91) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v91, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (v88 == v85 /* !! */ ) break block364;
                                                                                                                                                                            v92 = true;
                                                                                                                                                                            break block366;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v93) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v93, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v92 = false;
                                                                                                                                                                }
                                                                                                                                                                if (!v92) continue;
                                                                                                                                                                var78_117.add(var81_127);
                                                                                                                                                                if (var58_37 == false) continue;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            var74_73 = ((List)var78_117).iterator();
                                                                                                                                                            block271: while (true) {
                                                                                                                                                                v94 = var74_73.hasNext();
                                                                                                                                                                while (v94) {
                                                                                                                                                                    block370: {
                                                                                                                                                                        block371: {
                                                                                                                                                                            block368: {
                                                                                                                                                                                block369: {
                                                                                                                                                                                    block367: {
                                                                                                                                                                                        var75_84 = (Direction)var74_73.next();
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(var71_59.offset((Direction)var69_54).offset((Direction)var75_84), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                        var77_108 = this.R(var10_9, var76_95);
                                                                                                                                                                                        v95 = var76_95.down();
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v95, (String)AutoMine.b("j", (int)17079, (long)(7048942212987762168L ^ var2_2)));
                                                                                                                                                                                        var78_117 = this.R(var10_9, v95);
                                                                                                                                                                                        v96 = var71_59.offset((Direction)var75_84);
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v96, (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                        var79_123 = this.R(var10_9, v96);
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    v97 = Intrinsics.areEqual(var79_123.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                    if (var58_37 == false) {
                                                                                                                                                                                                        if (var58_37 != false) break block367;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl641
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v98) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v98, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (!v97) {
                                                                                                                                                                                                }
                                                                                                                                                                                                ** GOTO lbl573
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v99) {
                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v99, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                            v94 = Intrinsics.areEqual(var79_123.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v100) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v100, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (var58_37 != false) break block368;
                                                                                                                                                                                            if (!v94) break block369;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v101) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v101, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
lbl573:
                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                        if (var58_37 == false) continue block271;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v102) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v102, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                v94 = Intrinsics.areEqual(var78_117.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var58_37 != false) break block370;
                                                                                                                                                                                        if (v94) break block371;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v103) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v103, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    v94 = Intrinsics.areEqual(var78_117.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                    if (var58_37 != false) break block370;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v104) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v104, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                if (!v94) continue block271;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v105) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v105, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v94 = var77_108.isAir();
                                                                                                                                                                    }
                                                                                                                                                                    if (var58_37 != false) continue;
                                                                                                                                                                    if (!v94) continue block271;
                                                                                                                                                                    var70_56 += 9.0f;
                                                                                                                                                                    if (var58_37 != false) break block271;
                                                                                                                                                                    continue block271;
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            var75_84 = EnumHolder73.e;
                                                                                                                                                            var76_96 = false;
                                                                                                                                                            var77_108 = var75_84;
                                                                                                                                                            var78_117 = new ArrayList<E>();
                                                                                                                                                            var79_122 = false;
                                                                                                                                                            var80_126 = var77_108.iterator();
                                                                                                                                                            while (var80_126.hasNext()) {
                                                                                                                                                                block373: {
                                                                                                                                                                    block372: {
                                                                                                                                                                        var81_127 = var80_126.next();
                                                                                                                                                                        var82_130 = (Direction)var81_127;
                                                                                                                                                                        var83_131 = false;
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                v84 /* !! */  = var82_130;
                                                                                                                                                                                if (var58_37 == false) {
                                                                                                                                                                                    if (v84 /* !! */  == Direction.DOWN) break block372;
                                                                                                                                                                                }
                                                                                                                                                                                ** GOTO lbl-1000
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v106) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v106, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            v107 = true;
                                                                                                                                                                            break block373;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v108) {
                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v108, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v107 = false;
                                                                                                                                                                }
                                                                                                                                                                if (!v107) continue;
                                                                                                                                                                var78_117.add(var81_127);
                                                                                                                                                                if (var58_37 == false) continue;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            var74_73 = ((List)var78_117).iterator();
                                                                                                                                                            block274: while (true) {
                                                                                                                                                                v97 = var74_73.hasNext();
                                                                                                                                                                block275: while (v97) {
                                                                                                                                                                    block385: {
                                                                                                                                                                        block386: {
                                                                                                                                                                            block378: {
                                                                                                                                                                                block379: {
                                                                                                                                                                                    block384: {
                                                                                                                                                                                        block383: {
                                                                                                                                                                                            block382: {
                                                                                                                                                                                                block381: {
                                                                                                                                                                                                    block380: {
                                                                                                                                                                                                        block377: {
                                                                                                                                                                                                            block376: {
                                                                                                                                                                                                                block375: {
                                                                                                                                                                                                                    var75_84 = (Direction)var74_73.next();
                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(var71_59.offset((Direction)var75_84), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                v109 = Intrinsics.areEqual(var76_97, var61_39);
                                                                                                                                                                                                                                if (var58_37 != false) break block374;
                                                                                                                                                                                                                                if (var58_37 != false) break block375;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v110) {
                                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v110, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            if (!v109) {
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ** GOTO lbl679
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v111) {
                                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v111, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        v112 = Intrinsics.areEqual(var76_97, var59_36);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v113) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v113, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (var58_37 != false) break block376;
                                                                                                                                                                                                                        if (v112 == 0) {
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        ** GOTO lbl679
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v114) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v114, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    cfr_temp_2 = var76_97.toCenterPos().distanceTo(Mc.f(var21_19).getEyePos()) - Mc.f(var21_19).getBlockInteractionRange();
                                                                                                                                                                                                                    v112 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v115) {
                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v115, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (v112 <= 0) break block377;
lbl679:
                                                                                                                                                                                                                // 3 sources

                                                                                                                                                                                                                if (var58_37 == false) continue block274;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v116) {
                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v116, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        var77_108 = this.R(var10_9, var76_97);
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v117 = var77_108.isAir();
                                                                                                                                                                                                            if (var58_37 != false) break block378;
                                                                                                                                                                                                            if (!v117) break block379;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v118) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v118, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v119 = var76_97.down();
                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v119, (String)AutoMine.b("j", (int)17079, (long)(7048942212987762168L ^ var2_2)));
                                                                                                                                                                                                        var78_117 = this.R(var10_9, v119);
                                                                                                                                                                                                        v120 = var76_97.down(WatermarkWidget);
                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v120, (String)AutoMine.b("j", (int)17079, (long)(7048942212987762168L ^ var2_2)));
                                                                                                                                                                                                        var79_124 = this.R(var10_9, v120);
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                v97 = Intrinsics.areEqual(var78_117.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                                if (var58_37 != false) break block380;
                                                                                                                                                                                                                if (v97) break block381;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v121) {
                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v121, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v97 = Intrinsics.areEqual(var78_117.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v122) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v122, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (var58_37 != false) continue;
                                                                                                                                                                                                    if (!v97) continue block274;
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        v123 = var70_56;
                                                                                                                                                                                                        v124 = Intrinsics.areEqual(var79_124.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                        if (var58_37 != false) break block382;
                                                                                                                                                                                                        if (!v124) {
                                                                                                                                                                                                        }
                                                                                                                                                                                                        ** GOTO lbl733
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v125) {
                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v125, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v124 = Intrinsics.areEqual(var79_124.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v126) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v126, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                if (!v124) break block383;
lbl733:
                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                v127 = 10.0f;
                                                                                                                                                                                                break block384;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException v128) {
                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v128, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v127 = 9.0f;
                                                                                                                                                                                    }
                                                                                                                                                                                    var70_56 = v123 + v127;
                                                                                                                                                                                    if (var58_37 == false) continue block274;
                                                                                                                                                                                }
                                                                                                                                                                                v117 = Intrinsics.areEqual(var77_108.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var58_37 != false) break block385;
                                                                                                                                                                                        if (v117) break block386;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v129) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v129, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    v117 = Intrinsics.areEqual(var77_108.getBlock(), Blocks.ENDER_CHEST);
                                                                                                                                                                                    if (var58_37 != false) break block385;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v130) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v130, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                if (!v117) continue block274;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v131) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v131, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v117 = true;
                                                                                                                                                                    }
                                                                                                                                                                    var78_118 = v117;
                                                                                                                                                                    var80_126 = EnumHolder73.e;
                                                                                                                                                                    var81_128 = false;
                                                                                                                                                                    var82_130 = var80_126;
                                                                                                                                                                    var83_132 = (List<Direction>)new ArrayList<E>();
                                                                                                                                                                    var84_133 = false;
                                                                                                                                                                    var85_135 = var82_130.iterator();
                                                                                                                                                                    while (var85_135.hasNext()) {
                                                                                                                                                                        block388: {
                                                                                                                                                                            block387: {
                                                                                                                                                                                var86_137 = var85_135.next();
                                                                                                                                                                                var87_138 /* !! */  = (Direction)var86_137;
                                                                                                                                                                                var88_139 = false;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        v84 /* !! */  = var87_138 /* !! */ ;
                                                                                                                                                                                        if (var58_37 == false) {
                                                                                                                                                                                            if (v84 /* !! */  == Direction.DOWN) break block387;
                                                                                                                                                                                        }
                                                                                                                                                                                        ** GOTO lbl-1000
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v132) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v132, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    v133 = true;
                                                                                                                                                                                    break block388;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v134) {
                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v134, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v133 = false;
                                                                                                                                                                        }
                                                                                                                                                                        if (!v133) continue;
                                                                                                                                                                        var83_132.add((Direction)var86_137);
                                                                                                                                                                        if (var58_37 == false) continue;
                                                                                                                                                                        break;
                                                                                                                                                                    }
                                                                                                                                                                    var79_125 = ((List)var83_132).iterator();
                                                                                                                                                                    while (true) {
                                                                                                                                                                        block400: {
                                                                                                                                                                            block405: {
                                                                                                                                                                                block399: {
                                                                                                                                                                                    block398: {
                                                                                                                                                                                        block396: {
                                                                                                                                                                                            block397: {
                                                                                                                                                                                                block395: {
                                                                                                                                                                                                    block393: {
                                                                                                                                                                                                        block394: {
                                                                                                                                                                                                            block392: {
                                                                                                                                                                                                                block391: {
                                                                                                                                                                                                                    block390: {
                                                                                                                                                                                                                        block389: {
                                                                                                                                                                                                                            if (var79_125.hasNext()) ** break;
                                                                                                                                                                                                                            continue block274;
                                                                                                                                                                                                                            var80_126 = (Direction)var79_125.next();
                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(var76_97.offset((Direction)var80_126), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                                                            v97 = Intrinsics.areEqual(var81_129, var61_39);
                                                                                                                                                                                                                            if (var58_37 != false) continue block275;
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    if (var58_37 != false) break block389;
                                                                                                                                                                                                                                    if (!v97) {
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    ** GOTO lbl866
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (NumberFormatException v135) {
                                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v135, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                v136 = Intrinsics.areEqual(var81_129, var76_97);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v137) {
                                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v137, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                if (var58_37 != false) break block390;
                                                                                                                                                                                                                                if (v136 == 0) {
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                ** GOTO lbl866
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException v138) {
                                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v138, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            v136 = Intrinsics.areEqual(var81_129, var71_59);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v139) {
                                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v139, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            if (var58_37 != false) break block391;
                                                                                                                                                                                                                            if (v136 == 0) {
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ** GOTO lbl866
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException v140) {
                                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v140, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        v136 = Intrinsics.areEqual(var81_129, var59_36);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v141) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v141, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (var58_37 != false) break block392;
                                                                                                                                                                                                                        if (v136 == 0) {
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        ** GOTO lbl866
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v142) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v142, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    cfr_temp_3 = var81_129.toCenterPos().distanceTo(Mc.f(var21_19).getEyePos()) - Mc.f(var21_19).getBlockInteractionRange();
                                                                                                                                                                                                                    v136 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v143) {
                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v143, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (var58_37 != false) break block393;
                                                                                                                                                                                                                    if (v136 <= 0) break block394;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v144) {
                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v144, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                }
lbl866:
                                                                                                                                                                                                                // 5 sources

                                                                                                                                                                                                                if (var58_37 == false) continue;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v145) {
                                                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v145, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v146 = this.R(var10_9, var81_129);
                                                                                                                                                                                                            if (var58_37 != false) break block395;
                                                                                                                                                                                                            v136 = v146.isAir();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v147) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v147, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (v136 == 0) continue;
                                                                                                                                                                                                    v148 = var81_129.down();
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(v148, (String)AutoMine.b("j", (int)17079, (long)(7048942212987762168L ^ var2_2)));
                                                                                                                                                                                                    v146 = this.R(var10_9, v148);
                                                                                                                                                                                                }
                                                                                                                                                                                                var82_130 = v146;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v149 = Intrinsics.areEqual(var82_130.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                            if (var58_37 != false) break block396;
                                                                                                                                                                                                            if (v149 != 0) break block397;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v150) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v150, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v149 = (int)Intrinsics.areEqual(var82_130.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                                        if (var58_37 != false) break block396;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v151) {
                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v151, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (v149 == 0) continue;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v152) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v152, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            var70_56 += 1.0f;
                                                                                                                                                                                            v149 = (int)var78_118;
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (var58_37 != false) break block398;
                                                                                                                                                                                            if (v149 == 0) continue;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v153) {
                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v153, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        v149 = 4;
                                                                                                                                                                                    }
                                                                                                                                                                                    var84_134 = new Direction[v149];
                                                                                                                                                                                    var84_134[0] = Direction.WEST;
                                                                                                                                                                                    var84_134[1] = Direction.EAST;
                                                                                                                                                                                    var84_134[WatermarkWidget] = Direction.NORTH;
                                                                                                                                                                                    var84_134[3] = Direction.SOUTH;
                                                                                                                                                                                    var83_132 = CollectionsKt.mutableListOf(var84_134);
                                                                                                                                                                                    try {
                                                                                                                                                                                        var83_132.remove(var75_84.getOpposite());
                                                                                                                                                                                        v154 = var66_44;
                                                                                                                                                                                        v155 = var76_97;
                                                                                                                                                                                        if (var75_84 != Direction.UP) break block399;
                                                                                                                                                                                        v156 = 11.0f;
                                                                                                                                                                                        break block400;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v157) {
                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v157, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                var84_134 = var83_132;
                                                                                                                                                                                var95_147 = v155;
                                                                                                                                                                                var94_146 = v154;
                                                                                                                                                                                var85_136 = false;
                                                                                                                                                                                var86_137 = var84_134.iterator();
                                                                                                                                                                                block278: while (var86_137.hasNext()) {
                                                                                                                                                                                    v158 /* !! */  = var87_138 /* !! */  = var86_137.next();
                                                                                                                                                                                    do {
                                                                                                                                                                                        block404: {
                                                                                                                                                                                            block403: {
                                                                                                                                                                                                block402: {
                                                                                                                                                                                                    var88_140 /* !! */  = v158 /* !! */ ;
                                                                                                                                                                                                    var89_141 = false;
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(var76_97.down().offset(var88_140 /* !! */ ), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                                    var91_143 = AutoMine.c.R(var10_9, var90_142);
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(var76_97.offset(var88_140 /* !! */ ), (String)AutoMine.b("j", (int)1017, (long)(2509280016837112997L ^ var2_2)));
                                                                                                                                                                                                    var93_145 = AutoMine.c.R(var10_9, var92_144);
                                                                                                                                                                                                    v159 = Intrinsics.areEqual(var91_143.getBlock(), Blocks.OBSIDIAN);
                                                                                                                                                                                                    if (var58_37 == false) {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            block401: {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (v159) break block401;
                                                                                                                                                                                                                        v159 = Intrinsics.areEqual(var91_143.getBlock(), Blocks.BEDROCK);
                                                                                                                                                                                                                        if (var58_37 != false) break block402;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException v160) {
                                                                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v160, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    if (!v159) break block403;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException v161) {
                                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v161, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v159 = var93_145.isAir();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v162) {
                                                                                                                                                                                                            throw ReflectionInterop.a("A", (Object)v162, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (var58_37 != false) break block404;
                                                                                                                                                                                                    if (!v159) break block403;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v163) {
                                                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v163, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                v159 = true;
                                                                                                                                                                                                break block404;
                                                                                                                                                                                            }
                                                                                                                                                                                            v159 = false;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (!v159) continue block278;
                                                                                                                                                                                        v158 /* !! */  = var87_138 /* !! */ ;
                                                                                                                                                                                    } while (var58_37 != false);
                                                                                                                                                                                    break block405;
                                                                                                                                                                                }
                                                                                                                                                                                v158 /* !! */  = null;
                                                                                                                                                                            }
                                                                                                                                                                            var96_148 = v158 /* !! */ ;
                                                                                                                                                                            try {
                                                                                                                                                                                v154 = var94_146;
                                                                                                                                                                                v155 = var95_147;
                                                                                                                                                                                v156 = var96_148 != null ? 16.0f : 11.0f;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v164) {
                                                                                                                                                                                throw ReflectionInterop.a("A", (Object)v164, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        var97_149 = v156;
                                                                                                                                                                        var98_150 = v155;
                                                                                                                                                                        v154.add(new WorldUtil06(var98_150, var29_23, var97_149));
                                                                                                                                                                        var78_118 = false;
                                                                                                                                                                        if (var58_37 != false) break block274;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                            v109 = var66_44.add(new WorldUtil06((BlockPos)var71_59, var29_23, var70_56));
                                                                                                                                                        }
                                                                                                                                                        if (var58_37 == false) continue;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v46 = var67_46;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                if (v46 > 1) {
                                                                                                                                                    var66_44.clear();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v165) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v165, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            for (E v84 : var62_40) lbl-1000:
                                                                                                                                            // 4 sources

                                                                                                                                            {
                                                                                                                                                var69_54 = (BlockPos)v84 /* !! */ ;
                                                                                                                                                try {
                                                                                                                                                    var66_44.add(new WorldUtil06((BlockPos)var69_54, var29_23, 300.0f));
                                                                                                                                                    if (var58_37 == false) {
                                                                                                                                                        if (var58_37 == false) continue;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    break block406;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v166) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v166, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                v167 /* !! */  = (List)var66_44;
                                                                                                                                                if (var58_37 != false) break block407;
                                                                                                                                                AutoMine.k = v167 /* !! */ ;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v168) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v168, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (!SpeedMine.m.Z(var23_20) || !SpeedMine.m.p(var35_26)) break block408;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v169) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v169, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        var69_54 = (Iterable)var66_44;
                                                                                                                                        var70_55 = false;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        v170 = var69_54;
                                                                                                                                                        if (var58_37 != false) break block409;
                                                                                                                                                        if (!(v170 instanceof Collection)) break block410;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v171) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v171, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    v170 = (Collection)var69_54;
                                                                                                                                                    if (var58_37 != false) break block409;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v172) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v172, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                                }
                                                                                                                                                if (!v170.isEmpty()) break block410;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v173) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v173, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            v174 = false;
                                                                                                                                            break block411;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v175) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v175, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v170 = var69_54;
                                                                                                                                }
                                                                                                                                var71_59 = v170.iterator();
                                                                                                                                block281: while (var71_59.hasNext()) {
                                                                                                                                    var72_63 = var71_59.next();
                                                                                                                                    var73_67 = (WorldUtil06)var72_63;
                                                                                                                                    var74_75 = false;
                                                                                                                                    cfr_temp_4 = var73_67.E() - 100.0f;
                                                                                                                                    v176 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                                                                                                                    do {
                                                                                                                                        if (var58_37 == false) {
                                                                                                                                            v176 = v176 == false ? (float)true : (float)false;
                                                                                                                                        }
                                                                                                                                        if (v176 == false) continue block281;
                                                                                                                                        v177 = true;
                                                                                                                                    } while (var58_37 != false);
                                                                                                                                    break block411;
                                                                                                                                }
                                                                                                                                v174 = var68_116 = false;
                                                                                                                            }
                                                                                                                            if (!var68_116) break block442;
                                                                                                                            var70_57 = (Iterable)var66_44;
                                                                                                                            var71_60 = false;
                                                                                                                            var72_63 = var70_57;
                                                                                                                            var73_68 = new ArrayList<E>();
                                                                                                                            var74_76 = false;
                                                                                                                            var75_84 = var72_63.iterator();
                                                                                                                            while (var75_84.hasNext()) {
                                                                                                                                block413: {
                                                                                                                                    block414: {
                                                                                                                                        var76_98 = var75_84.next();
                                                                                                                                        var77_109 = (WorldUtil06)var76_98;
                                                                                                                                        var78_119 = false;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                cfr_temp_5 = var77_109.E() - 100.0f;
                                                                                                                                                v178 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
                                                                                                                                                if (var58_37 != false) break block412;
                                                                                                                                                if (var58_37 != false) break block413;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v179) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v179, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            if (v178) break block414;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v180) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v180, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        v181 = true;
                                                                                                                                        break block413;
                                                                                                                                    }
                                                                                                                                    v181 = false;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    v182 = v181 == false;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v183) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v183, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                                }
                                                                                                                                if (!v182) continue;
                                                                                                                                var73_68.add(var76_98);
                                                                                                                                if (var58_37 == false) continue;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            var70_57 = (List)var73_68;
                                                                                                                            v178 = false;
                                                                                                                        }
                                                                                                                        var71_60 = v178;
                                                                                                                        var72_63 = var70_57.iterator();
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v184 = var72_63.hasNext();
                                                                                                                                if (var58_37 != false) break block415;
                                                                                                                                if (v184) break block416;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v185) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v185, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                            }
                                                                                                                            v186 = null;
                                                                                                                            break block417;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v187) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v187, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var73_68 = var72_63.next();
                                                                                                                    try {
                                                                                                                        v188 = var72_63;
                                                                                                                        if (var58_37 != false) break block418;
                                                                                                                        v184 = v188.hasNext();
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v189) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v189, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (v184) break block419;
                                                                                                                    v186 = var73_68;
                                                                                                                    break block417;
                                                                                                                }
                                                                                                                catch (NumberFormatException v190) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v190, (long)-5731352831828631588L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            v188 = var73_68;
                                                                                                        }
                                                                                                        var74_77 = (WorldUtil06)v188;
                                                                                                        var75_85 = false;
                                                                                                        var74_78 = var74_77.E();
                                                                                                        block284: while (true) {
                                                                                                            var75_84 = var72_63.next();
                                                                                                            var76_99 = (WorldUtil06)var75_84;
                                                                                                            var77_110 = false;
                                                                                                            var76_100 = var76_99.E();
                                                                                                            if (Float.compare(var74_78, var76_100) >= 0) ** GOTO lbl1168
                                                                                                            var73_68 = var75_84;
                                                                                                            do {
                                                                                                                var74_78 = var76_100;
lbl1168:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (var72_63.hasNext()) continue block284;
                                                                                                            } while (var58_37 != false);
                                                                                                            break;
                                                                                                        }
                                                                                                        v186 = var73_68;
                                                                                                    }
                                                                                                    v191 = (WorldUtil06)v186;
                                                                                                    break block443;
                                                                                                }
                                                                                                var70_57 = (Iterable)var66_44;
                                                                                                var71_60 = false;
                                                                                                var72_63 = var70_57.iterator();
                                                                                                try {
                                                                                                    try {
                                                                                                        v192 = var72_63;
                                                                                                        if (var58_37 != false) break block420;
                                                                                                        if (v192.hasNext()) break block421;
                                                                                                    }
                                                                                                    catch (NumberFormatException v193) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v193, (long)-5731352831828631588L, (long)var2_2);
                                                                                                    }
                                                                                                    v194 = null;
                                                                                                    break block422;
                                                                                                }
                                                                                                catch (NumberFormatException v195) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v195, (long)-5731352831828631588L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            v192 = var72_63.next();
                                                                                        }
                                                                                        var73_69 /* !! */  = v192;
                                                                                        try {
                                                                                            try {
                                                                                                v196 = var72_63;
                                                                                                if (var58_37 != false) break block423;
                                                                                                if (v196.hasNext()) break block424;
                                                                                            }
                                                                                            catch (NumberFormatException v197) {
                                                                                                throw ReflectionInterop.a("A", (Object)v197, (long)-5731352831828631588L, (long)var2_2);
                                                                                            }
                                                                                            v194 = var73_69 /* !! */ ;
                                                                                            break block422;
                                                                                        }
                                                                                        catch (NumberFormatException v198) {
                                                                                            throw ReflectionInterop.a("A", (Object)v198, (long)-5731352831828631588L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    v196 = var73_69 /* !! */ ;
                                                                                }
                                                                                var74_79 = (WorldUtil06)v196;
                                                                                var75_86 = false;
                                                                                var74_80 = var74_79.E();
                                                                                block286: while (true) {
                                                                                    var75_84 = var72_63.next();
                                                                                    var76_101 = (WorldUtil06)var75_84;
                                                                                    var77_111 = false;
                                                                                    var76_102 = var76_101.E();
                                                                                    if (Float.compare(var74_80, var76_102) >= 0) ** GOTO lbl1221
                                                                                    var73_69 /* !! */  = var75_84;
                                                                                    do {
                                                                                        var74_80 = var76_102;
lbl1221:
                                                                                        // WatermarkWidget sources

                                                                                        if (var72_63.hasNext()) continue block286;
                                                                                    } while (var58_37 != false);
                                                                                    break;
                                                                                }
                                                                                v194 = var73_69 /* !! */ ;
                                                                            }
                                                                            v191 = (WorldUtil06)v194;
                                                                        }
                                                                        var69_54 = v191;
                                                                        var71_61 = (Iterable)var66_44;
                                                                        var72_64 = false;
                                                                        var73_70 = var71_61;
                                                                        var74_81 /* !! */  = new ArrayList<E>();
                                                                        var75_87 = false;
                                                                        var76_103 = var73_70.iterator();
                                                                        while (var76_103.hasNext()) {
                                                                            block428: {
                                                                                block427: {
                                                                                    block426: {
                                                                                        var77_112 = var76_103.next();
                                                                                        var78_120 = (WorldUtil06)var77_112;
                                                                                        var79_122 = false;
                                                                                        try {
                                                                                            try {
                                                                                                if (var58_37 != false) break block425;
                                                                                                v199 = var69_54;
                                                                                                if (var58_37 != false) break block426;
                                                                                            }
                                                                                            catch (NumberFormatException v200) {
                                                                                                throw ReflectionInterop.a("A", (Object)v200, (long)-5731352831828631588L, (long)var2_2);
                                                                                            }
                                                                                            if (v199 == null) break block427;
                                                                                        }
                                                                                        catch (NumberFormatException v201) {
                                                                                            throw ReflectionInterop.a("A", (Object)v201, (long)-5731352831828631588L, (long)var2_2);
                                                                                        }
                                                                                        v199 = var78_120;
                                                                                    }
                                                                                    try {
                                                                                        v202 = Intrinsics.areEqual(v199, var69_54);
                                                                                        if (var58_37 != false) break block428;
                                                                                        if (v202) break block427;
                                                                                    }
                                                                                    catch (NumberFormatException v203) {
                                                                                        throw ReflectionInterop.a("A", (Object)v203, (long)-5731352831828631588L, (long)var2_2);
                                                                                    }
                                                                                    v202 = true;
                                                                                    break block428;
                                                                                }
                                                                                v202 = false;
                                                                            }
                                                                            if (!v202) continue;
                                                                            var74_81 /* !! */ .add(var77_112);
                                                                            if (var58_37 == false) continue;
                                                                            break;
                                                                        }
                                                                        var71_61 = (List)var74_81 /* !! */ ;
                                                                        var72_64 = false;
                                                                    }
                                                                    var73_70 = var71_61.iterator();
                                                                    try {
                                                                        try {
                                                                            v204 = var73_70.hasNext();
                                                                            if (var58_37 != false) break block429;
                                                                            if (v204) break block430;
                                                                        }
                                                                        catch (NumberFormatException v205) {
                                                                            throw ReflectionInterop.a("A", (Object)v205, (long)-5731352831828631588L, (long)var2_2);
                                                                        }
                                                                        v206 = null;
                                                                        break block431;
                                                                    }
                                                                    catch (NumberFormatException v207) {
                                                                        throw ReflectionInterop.a("A", (Object)v207, (long)-5731352831828631588L, (long)var2_2);
                                                                    }
                                                                }
                                                                var74_81 /* !! */  = var73_70.next();
                                                                try {
                                                                    v208 = var73_70;
                                                                    if (var58_37 != false) break block432;
                                                                    v204 = v208.hasNext();
                                                                }
                                                                catch (NumberFormatException v209) {
                                                                    throw ReflectionInterop.a("A", (Object)v209, (long)-5731352831828631588L, (long)var2_2);
                                                                }
                                                            }
                                                            try {
                                                                if (v204) break block433;
                                                                v206 = var74_81 /* !! */ ;
                                                                break block431;
                                                            }
                                                            catch (NumberFormatException v210) {
                                                                throw ReflectionInterop.a("A", (Object)v210, (long)-5731352831828631588L, (long)var2_2);
                                                            }
                                                        }
                                                        v208 = var74_81 /* !! */ ;
                                                    }
                                                    var75_88 = (WorldUtil06)v208;
                                                    var76_104 = false;
                                                    var75_89 = var75_88.E();
                                                    block289: while (true) {
                                                        var76_105 = var73_70.next();
                                                        var77_113 = (WorldUtil06)var76_105;
                                                        var78_121 = false;
                                                        var77_114 = var77_113.E();
                                                        if (Float.compare(var75_89, var77_114) >= 0) ** GOTO lbl1318
                                                        var74_81 /* !! */  = var76_105;
                                                        do {
                                                            var75_89 = var77_114;
lbl1318:
                                                            // WatermarkWidget sources

                                                            if (var73_70.hasNext()) continue block289;
                                                        } while (var58_37 != false);
                                                        break;
                                                    }
                                                    v206 = var74_81 /* !! */ ;
                                                }
                                                var70_57 = (WorldUtil06)v206;
                                                try {
                                                    if (var69_54 == null) {
                                                        return;
                                                    }
                                                }
                                                catch (NumberFormatException v211) {
                                                    throw ReflectionInterop.a("A", (Object)v211, (long)-5731352831828631588L, (long)var2_2);
                                                }
                                                try {
                                                    try {
                                                        if (!SpeedMine.m.s(var37_27, var69_54.h(), (byte)var39_28)) break block434;
                                                        v212 = var70_57;
                                                        if (v212 != null) break block435;
                                                    }
                                                    catch (NumberFormatException v213) {
                                                        throw ReflectionInterop.a("A", (Object)v213, (long)-5731352831828631588L, (long)var2_2);
                                                    }
                                                }
                                                catch (NumberFormatException v214) {
                                                    throw ReflectionInterop.a("A", (Object)v214, (long)-5731352831828631588L, (long)var2_2);
                                                }
                                            }
                                            v212 = var69_54;
                                        }
                                        var71_61 = v212;
                                        this.i((char)var40_29, var71_61.h(), var41_30, false, var42_31);
                                        v215 = Unit.INSTANCE;
                                        break block444;
                                    }
                                    v167 /* !! */  = (Iterable)var66_44;
                                }
                                var69_54 = v167 /* !! */ ;
                                var70_55 = false;
                                var71_59 = var69_54.iterator();
                                try {
                                    try {
                                        v216 = var71_59;
                                        if (var58_37 != false) break block436;
                                        if (v216.hasNext()) break block437;
                                    }
                                    catch (NumberFormatException v217) {
                                        throw ReflectionInterop.a("A", (Object)v217, (long)-5731352831828631588L, (long)var2_2);
                                    }
                                    v218 = null;
                                    break block438;
                                }
                                catch (NumberFormatException v219) {
                                    throw ReflectionInterop.a("A", (Object)v219, (long)-5731352831828631588L, (long)var2_2);
                                }
                            }
                            v216 = var71_59.next();
                        }
                        var72_63 = v216;
                        try {
                            try {
                                v220 = var71_59;
                                if (var58_37 != false) break block439;
                                if (v220.hasNext()) break block440;
                            }
                            catch (NumberFormatException v221) {
                                throw ReflectionInterop.a("A", (Object)v221, (long)-5731352831828631588L, (long)var2_2);
                            }
                            v218 = var72_63;
                            break block438;
                        }
                        catch (NumberFormatException v222) {
                            throw ReflectionInterop.a("A", (Object)v222, (long)-5731352831828631588L, (long)var2_2);
                        }
                    }
                    v220 = var72_63;
                }
                var73_71 = (WorldUtil06)v220;
                var74_82 = false;
                var73_72 = var73_71.E();
                block291: while (true) {
                    var74_83 = var71_59.next();
                    var75_90 = (WorldUtil06)var74_83;
                    var76_106 = false;
                    var75_91 = var75_90.E();
                    if (Float.compare(var73_72, var75_91) >= 0) ** GOTO lbl1396
                    var72_63 = var74_83;
                    do {
                        var73_72 = var75_91;
lbl1396:
                        // WatermarkWidget sources

                        if (var71_59.hasNext()) continue block291;
                    } while (var58_37 != false);
                    break;
                }
                v218 = var72_63;
            }
            v223 = (WorldUtil06)v218;
            if (v223 != null) {
                var70_58 = v223;
                var71_62 = false;
                AutoMine.c.i((char)var40_29, var70_58.h(), var41_30, false, var42_31);
                v215 = Unit.INSTANCE;
            } else {
                v215 = null;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void i(long var1Fixall, PlayerEntity var3_2, List var4_3, List var5_4, boolean var6_5) {
        block56: {
            block43: {
                block42: {
                    EnumHolder135 = var1Fixall = AutoMine.d ^ var1Fixall;
                    var7_6 = EnumHolder135 ^ 128670067518804L;
                    var9_7 = EnumHolder135 ^ 61274258003934L;
                    var11_8 = EnumHolder135 ^ 90654187167636L;
                    var13_9 = EnumHolder135 ^ 25534673232582L;
                    var15_10 = EnumHolder135 ^ 64592566608201L;
                    var17_11 = EnumHolder135 ^ 118288435259086L;
                    var19_12 = EnumHolder135 ^ 103679840512825L;
                    var21_13 = ReflectionInterop.a("A", (long)-7145645279810907636L, (long)var1Fixall);
                    try {
                        try {
                            Proxy = var3_2.isCrawling();
                            if (var21_13 != false) break block42;
                            if (!Proxy) break block43;
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-7204629039482735698L, (long)var1Fixall);
                        }
                        Proxy = this.k(var19_12);
                    }
                    catch (NumberFormatException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-7204629039482735698L, (long)var1Fixall);
                    }
                }
                if (!Proxy) break block56;
            }
            var23_14 = var4_3;
            var24_15 = false;
            var22_17 = CollectionsKt.sortedWith(var23_14, new Comparator04(var3_2)).iterator();
            block36: while (true) {
                ReflectionUtil156 = var22_17.hasNext();
                block37: while (ReflectionUtil156 != 0) {
                    var23_14 = (BlockPos)var22_17.next();
                    Intrinsics.checkNotNullExpressionValue(var23_14.up(WatermarkWidget), (String)AutoMine.b("j", (int)25130, (long)(5014053177453230339L ^ var1Fixall)));
                    EnumHolder136 = var25_18 = 0;
                    while (true) {
                        block44: {
                            block45: {
                                block46: {
                                    block57: {
                                        block54: {
                                            block55: {
                                                block53: {
                                                    block52: {
                                                        block51: {
                                                            block49: {
                                                                block50: {
                                                                    block47: {
                                                                        if (var25_18 >= 4) continue block36;
                                                                        Intrinsics.checkNotNullExpressionValue(var24_16.up(var25_18), (String)AutoMine.b("j", (int)7954, (long)(2065226201522422846L ^ var1Fixall)));
                                                                        try {
                                                                            EnumHolder137 = var21_13;
                                                                            if (var1Fixall < 0L) break block44;
                                                                            if (EnumHolder137 != false) break block45;
                                                                            cfr_temp_0 = Mc.f(var11_8).getEyePos().distanceTo(var26_19.toCenterPos()) - Mc.f(var11_8).getBlockInteractionRange();
                                                                            ReflectionUtil156 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                            if (var21_13 != false) continue block37;
                                                                            if (var1Fixall <= 0L) continue;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-7204629039482735698L, (long)var1Fixall);
                                                                        }
                                                                        try {
                                                                            block48: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var1Fixall > 0L) {
                                                                                                    if (ReflectionUtil156 > 0) break block46;
                                                                                                    RenderUtil08 = var6_5;
                                                                                                }
                                                                                                if (var21_13 != false) break block47;
                                                                                            }
                                                                                            catch (NumberFormatException ItemUtil10) {
                                                                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-7204629039482735698L, (long)var1Fixall);
                                                                                            }
                                                                                            if (var1Fixall <= 0L) break block47;
                                                                                            if (RenderUtil08 != 0) break block48;
                                                                                        }
                                                                                        catch (NumberFormatException v10) {
                                                                                            throw ReflectionInterop.a("A", (Object)v10, (long)-7204629039482735698L, (long)var1Fixall);
                                                                                        }
                                                                                        RenderUtil08 = Intrinsics.areEqual(this.R(var7_6, var26_19).getBlock(), Blocks.OBSIDIAN);
                                                                                        if (var21_13 != false) break block47;
                                                                                    }
                                                                                    catch (NumberFormatException v11) {
                                                                                        throw ReflectionInterop.a("A", (Object)v11, (long)-7204629039482735698L, (long)var1Fixall);
                                                                                    }
                                                                                    if (RenderUtil08 == 0) break block46;
                                                                                }
                                                                                catch (NumberFormatException v12) {
                                                                                    throw ReflectionInterop.a("A", (Object)v12, (long)-7204629039482735698L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            v13 = var26_19.up();
                                                                            Intrinsics.checkNotNullExpressionValue(v13, (String)AutoMine.b("j", (int)7954, (long)(2065226201522422846L ^ var1Fixall)));
                                                                            RenderUtil08 = this.R(var7_6, v13).isAir();
                                                                        }
                                                                        catch (NumberFormatException v14) {
                                                                            throw ReflectionInterop.a("A", (Object)v14, (long)-7204629039482735698L, (long)var1Fixall);
                                                                        }
                                                                    }
                                                                    var27_20 = RenderUtil08;
                                                                    v15 = var26_19.down();
                                                                    Intrinsics.checkNotNullExpressionValue(v15, (String)AutoMine.b("j", (int)897, (long)(1137140001091999882L ^ var1Fixall)));
                                                                    var28_21 = this.R(var7_6, v15).isAir();
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v16 = var27_20;
                                                                                    if (var21_13 != false) break block49;
                                                                                    if (v16 != 0) break block50;
                                                                                }
                                                                                catch (NumberFormatException v17) {
                                                                                    throw ReflectionInterop.a("A", (Object)v17, (long)-7204629039482735698L, (long)var1Fixall);
                                                                                }
                                                                                v16 = var25_18;
                                                                                v18 = var21_13;
                                                                                if (var1Fixall > 0L) {
                                                                                    if (v18 != false) break block49;
                                                                                }
                                                                                ** GOTO lbl123
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw ReflectionInterop.a("A", (Object)v19, (long)-7204629039482735698L, (long)var1Fixall);
                                                                            }
                                                                            if (v16 != 3) break block50;
                                                                        }
                                                                        catch (NumberFormatException v20) {
                                                                            throw ReflectionInterop.a("A", (Object)v20, (long)-7204629039482735698L, (long)var1Fixall);
                                                                        }
                                                                        if (var21_13 != false) ** break;
                                                                        continue block36;
                                                                        if (var1Fixall <= 0L) break block36;
                                                                    }
                                                                    catch (NumberFormatException v21) {
                                                                        throw ReflectionInterop.a("A", (Object)v21, (long)-7204629039482735698L, (long)var1Fixall);
                                                                    }
                                                                }
                                                                v16 = (int)SpeedMine.m.Z(var15_10);
                                                            }
                                                            try {
                                                                try {
                                                                    v18 = var21_13;
lbl123:
                                                                    // WatermarkWidget sources

                                                                    if (var1Fixall >= 0L) {
                                                                        if (v18 != false) break block51;
                                                                        if (v16 == 0) break block52;
                                                                    }
                                                                    ** GOTO lbl137
                                                                }
                                                                catch (NumberFormatException v22) {
                                                                    throw ReflectionInterop.a("A", (Object)v22, (long)-7204629039482735698L, (long)var1Fixall);
                                                                }
                                                                v16 = (int)SpeedMine.m.p(var13_9);
                                                            }
                                                            catch (NumberFormatException v23) {
                                                                throw ReflectionInterop.a("A", (Object)v23, (long)-7204629039482735698L, (long)var1Fixall);
                                                            }
                                                        }
                                                        try {
                                                            v18 = var21_13;
lbl137:
                                                            // WatermarkWidget sources

                                                            if (v18 != false) break block53;
                                                            if (v16 == 0) break block52;
                                                        }
                                                        catch (NumberFormatException v24) {
                                                            throw ReflectionInterop.a("A", (Object)v24, (long)-7204629039482735698L, (long)var1Fixall);
                                                        }
                                                        v16 = 1;
                                                        break block53;
                                                    }
                                                    v16 = 0;
                                                }
                                                var29_22 = v16;
                                                try {
                                                    v25 = var29_22 != 0 ? 100.0f : 99.0f;
                                                }
                                                catch (NumberFormatException v26) {
                                                    throw ReflectionInterop.a("A", (Object)v26, (long)-7204629039482735698L, (long)var1Fixall);
                                                }
                                                var30_23 = v25;
                                                try {
                                                    v27 = var29_22 != 0 ? 99.0f : 100.0f;
                                                }
                                                catch (NumberFormatException v28) {
                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-7204629039482735698L, (long)var1Fixall);
                                                }
                                                var31_24 = v27;
                                                try {
                                                    v29 = var5_4;
                                                    v30 = v31;
                                                    v32 = v31;
                                                    v33 = var26_19;
                                                    if (!this.i(var9_7)) break block54;
                                                    if (!var28_21) break block55;
                                                }
                                                catch (NumberFormatException v34) {
                                                    throw ReflectionInterop.a("A", (Object)v34, (long)-7204629039482735698L, (long)var1Fixall);
                                                }
                                                v35 = var30_23;
                                                break block57;
                                            }
                                            v35 = var31_24;
                                            break block57;
                                        }
                                        v35 = 0.5f;
                                    }
                                    v30(v33, var17_11, v35);
                                    v29.add(v32);
                                }
                                ++var25_18;
                            }
                            EnumHolder137 = var21_13;
                        }
                        if (EnumHolder137 != false) break block36;
                    }
                }
                break;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    static void M(char c10, AutoMine oi2, short s10, PlayerEntity playerEntity, List list, List list2, boolean bl2, int n10, Object object, int n11) {
        boolean bl3;
        long l10;
        block3: {
            boolean bl4;
            block2: {
                void var9_10;
                long l11 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)var9_10 << 32 >>> 32) ^ d;
                l10 = l11 ^ 0x1E0CAFA7D1F2L;
                CallSite callSite = ReflectionInterop.a("A", (long)7474730262204279138L, (long)l11);
                try {
                    void var7_8;
                    bl4 = var7_8 & AutoMine.c("y", (int)8487, (long)(0x5247352CC030D2F6L ^ l11));
                    if (callSite != false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7451776123857930432L, (long)l11);
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        oi2.i(l10, playerEntity, list, list2, bl3);
    }

    private final BlockState R(long l10, BlockPos blockPos) {
        long l11 = (l10 = d ^ l10) ^ 0x5B8A01771DE9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        BlockState blockState = Mc.i((char)n10, n11, (short)n12).getBlockState(blockPos);
        Intrinsics.checkNotNullExpressionValue(blockState, (String)((Object)AutoMine.b("j", (int)4434, (long)(0x1C38BB16F4298DBCL ^ l10))));
        return blockState;
    }

    /*
     * Exception decompiling
     */
    private final boolean W(PlayerEntity var1Fixall, int var2_2, List var3_3, short var4_4, int var5_5) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [64[UNCONDITIONALDOLOOP]], but top level block is 66[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Flow
    private final void E(Render3DEvent render3DEvent) {
        block7: {
            long l10;
            long l11 = l10 = d ^ 0x3EA1A43F13E4L;
            long l12 = l11 ^ 0x184F0504F2C2L;
            long l13 = l12 >>> 8;
            int n10 = (int)(l12 << 56 >>> 56);
            long l14 = l11 ^ 0x4C5CC35434L;
            long l15 = l11 ^ 0x2F253607AAEDL;
            long l16 = l11 ^ 0x6D084AA59E80L;
            int n11 = (int)(l16 >>> 32);
            int n12 = (int)(l16 << 32 >>> 48);
            int n13 = (int)(l16 << 48 >>> 48);
            long l17 = l11 ^ 0xB8CF73E0D69L;
            CallSite callSite = ReflectionInterop.a("A", (long)4089984362024384103L, (long)l10);
            if (!this.J(l13, (byte)n10)) break block7;
            for (WorldUtil06 n02 : k) {
                int n14;
                int n15;
                block8: {
                    block6: {
                        Object object;
                        Object object2;
                        block5: {
                            n15 = (int)((double)Mc.Z() / WatermarkWidget.0 % (double)AutoMine.c("y", (int)16720, (long)(0x61EFF72832B3ED15L ^ l10)));
                            try {
                                try {
                                    object2 = n15;
                                    object = AutoMine.c("y", (int)28673, (long)(0x375CD19147BF5C55L ^ l10));
                                    if (callSite == false) break block5;
                                    if (object2 < object) break block6;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4098845077668583240L, (long)l10);
                                }
                                object2 = AutoMine.c("y", (int)9025, (long)(0x3F311E874CAA0F1FL ^ l10));
                                object = n15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)4098845077668583240L, (long)l10);
                            }
                        }
                        n14 = object2 - object;
                        break block8;
                    }
                    n14 = n15;
                }
                n15 = n14;
                Color color = RenderUtil.E.c(l14, RenderUtil.E.e(l15, ColorPalette.I.O(), 0.5f), RenderUtil.E.e(l15, ColorPalette.I.O(), 0.0f), (float)n15 / 360.0f);
                ProjectionUtil.B(ProjectionUtil.A, new Box(n02.h()), color, null, 4, null, l17);
                String string = String.valueOf(n02.E());
                Vec3d vec3d = n02.h().toCenterPos();
                Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)AutoMine.b("j", (int)527, (long)(0x2AD65CD159F8FDD2L ^ l10))));
                ProjectionUtil.Q(ProjectionUtil.A, string, vec3d, n11, color, 0.0f, (char)n12, 0.0f, (short)n13, false, null, (int)AutoMine.c("y", (int)28973, (long)(0x2175D3B0897C5D77L ^ l10)), null);
                if (callSite != false) continue;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean C(long var1Fixall) {
        block53: {
            block52: {
                block54: {
                    block55: {
                        block51: {
                            EnumHolder135 = var1Fixall = AutoMine.d ^ var1Fixall;
                            Proxy = EnumHolder135 ^ 80376987885482L;
                            var3_2 = (int)(Proxy >>> 48);
                            var4_3 = (int)(Proxy << 16 >>> 32);
                            var5_4 = (int)(Proxy << 48 >>> 48);
                            var6_5 = EnumHolder135 ^ 45088219257375L;
                            ShaderManager = EnumHolder135 ^ 67094870211420L;
                            var8_6 = (int)(ShaderManager >>> 48);
                            var9_7 = (int)(ShaderManager << 16 >>> 32);
                            var10_8 = (int)(ShaderManager << 48 >>> 48);
                            var11_9 = EnumHolder135 ^ 18206807119117L;
                            Internal36 = ReflectionInterop.a("A", (long)-2760722481572915446L, (long)var1Fixall);
                            ReflectionUtil156 = BlockPos.ofFloored((Position)((Position)this.W(var11_9, (Entity)Mc.f(var6_5))));
                            Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)AutoMine.b("j", (int)29789, (long)(4399314343098444526L ^ var1Fixall)));
                            var14_10 = ReflectionUtil156;
                            var13_11 = Internal36;
                            try {
                                try {
                                    EnumHolder136 = Mc.f(var6_5);
                                    if (var13_11 == false) break block51;
                                    if (EnumHolder136.getPose() != EntityPose.SWIMMING) break block52;
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-2769855068629912027L, (long)var1Fixall);
                                }
                                EnumHolder136 = Mc.f(var6_5);
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-2769855068629912027L, (long)var1Fixall);
                            }
                        }
                        try {
                            try {
                                try {
                                    RenderUtil08 = EnumHolder136.isTouchingWater();
                                    if (var13_11 == false) break block53;
                                    if (RenderUtil08 != 0) break block52;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2769855068629912027L, (long)var1Fixall);
                                }
                                RenderUtil08 = Mc.f(var6_5).isSubmergedInWater();
                                if (var13_11 == false) break block53;
                            }
                            catch (NumberFormatException v10) {
                                throw ReflectionInterop.a("A", (Object)v10, (long)-2769855068629912027L, (long)var1Fixall);
                            }
                            if (RenderUtil08 != 0) break block52;
                        }
                        catch (NumberFormatException v11) {
                            throw ReflectionInterop.a("A", (Object)v11, (long)-2769855068629912027L, (long)var1Fixall);
                        }
                        v12 = var14_10.up();
                        Intrinsics.checkNotNullExpressionValue(v12, (String)AutoMine.b("j", (int)7954, (long)(2065273417854583221L ^ var1Fixall)));
                        var15_12 = v12;
                        v13 = Mc.i((char)var3_2, var4_3, (short)var5_4).getBlockState(var15_12);
                        Intrinsics.checkNotNullExpressionValue(v13, (String)AutoMine.b("j", (int)7019, (long)(7765586949107058148L ^ var1Fixall)));
                        var16_13 = v13;
                        v14 = var14_10.down();
                        Intrinsics.checkNotNullExpressionValue(v14, (String)AutoMine.b("j", (int)17079, (long)(7048841580269493249L ^ var1Fixall)));
                        var17_14 = v14;
                        v15 = Mc.i((char)var3_2, var4_3, (short)var5_4).getBlockState(var17_14);
                        Intrinsics.checkNotNullExpressionValue(v15, (String)AutoMine.b("j", (int)7019, (long)(7765586949107058148L ^ var1Fixall)));
                        var18_15 = v15;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                RenderUtil08 = Intrinsics.areEqual(var16_13.getBlock(), Blocks.BEDROCK);
                                                                if (var13_11 == false) break block54;
                                                                if (RenderUtil08 != 0) break block55;
                                                            }
                                                            catch (NumberFormatException v16) {
                                                                throw ReflectionInterop.a("A", (Object)v16, (long)-2769855068629912027L, (long)var1Fixall);
                                                            }
                                                            cfr_temp_0 = var16_13.getHardness((BlockView)Mc.i((char)var3_2, var4_3, (short)var5_4), var15_12) - 0.0f;
                                                            RenderUtil08 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                            if (var13_11 == false) break block54;
                                                        }
                                                        catch (NumberFormatException v17) {
                                                            throw ReflectionInterop.a("A", (Object)v17, (long)-2769855068629912027L, (long)var1Fixall);
                                                        }
                                                        if (RenderUtil08 <= 0) break block55;
                                                    }
                                                    catch (NumberFormatException v18) {
                                                        throw ReflectionInterop.a("A", (Object)v18, (long)-2769855068629912027L, (long)var1Fixall);
                                                    }
                                                    RenderUtil08 = (int)Intrinsics.areEqual(var16_13.getBlock(), Blocks.AIR);
                                                    if (var13_11 == false) break block54;
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw ReflectionInterop.a("A", (Object)v19, (long)-2769855068629912027L, (long)var1Fixall);
                                                }
                                                if (RenderUtil08 != 0) break block55;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw ReflectionInterop.a("A", (Object)v20, (long)-2769855068629912027L, (long)var1Fixall);
                                            }
                                            RenderUtil08 = (int)Intrinsics.areEqual(var16_13.getBlock(), Blocks.CAVE_AIR);
                                            if (var13_11 == false) break block54;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)-2769855068629912027L, (long)var1Fixall);
                                        }
                                        if (RenderUtil08 != 0) break block55;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw ReflectionInterop.a("A", (Object)v22, (long)-2769855068629912027L, (long)var1Fixall);
                                    }
                                    RenderUtil08 = (int)var16_13.isReplaceable();
                                    v23 = var13_11;
                                    if (var1Fixall > 0L) {
                                        if (v23 == false) break block54;
                                    }
                                    ** GOTO lbl138
                                }
                                catch (NumberFormatException v24) {
                                    throw ReflectionInterop.a("A", (Object)v24, (long)-2769855068629912027L, (long)var1Fixall);
                                }
                                if (RenderUtil08 != 0) break block55;
                            }
                            catch (NumberFormatException v25) {
                                throw ReflectionInterop.a("A", (Object)v25, (long)-2769855068629912027L, (long)var1Fixall);
                            }
                            this.i((char)var8_6, var15_12, var9_7, true, var10_8);
                            return true;
                        }
                        catch (NumberFormatException v26) {
                            throw ReflectionInterop.a("A", (Object)v26, (long)-2769855068629912027L, (long)var1Fixall);
                        }
                    }
                    RenderUtil08 = Intrinsics.areEqual(var18_15.getBlock(), Blocks.BEDROCK);
                }
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v23 = var13_11;
lbl138:
                                                        // WatermarkWidget sources

                                                        if (v23 == false) break block53;
                                                        if (RenderUtil08 != 0) break block52;
                                                    }
                                                    catch (NumberFormatException v27) {
                                                        throw ReflectionInterop.a("A", (Object)v27, (long)-2769855068629912027L, (long)var1Fixall);
                                                    }
                                                    cfr_tempFixall = var18_15.getHardness((BlockView)Mc.i((char)var3_2, var4_3, (short)var5_4), var17_14) - 0.0f;
                                                    RenderUtil08 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                    if (var13_11 == false) break block53;
                                                }
                                                catch (NumberFormatException v28) {
                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-2769855068629912027L, (long)var1Fixall);
                                                }
                                                if (RenderUtil08 <= 0) break block52;
                                            }
                                            catch (NumberFormatException v29) {
                                                throw ReflectionInterop.a("A", (Object)v29, (long)-2769855068629912027L, (long)var1Fixall);
                                            }
                                            RenderUtil08 = (int)Intrinsics.areEqual(var18_15.getBlock(), Blocks.AIR);
                                            if (var13_11 == false) break block53;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw ReflectionInterop.a("A", (Object)v30, (long)-2769855068629912027L, (long)var1Fixall);
                                        }
                                        if (RenderUtil08 != 0) break block52;
                                    }
                                    catch (NumberFormatException v31) {
                                        throw ReflectionInterop.a("A", (Object)v31, (long)-2769855068629912027L, (long)var1Fixall);
                                    }
                                    RenderUtil08 = (int)Intrinsics.areEqual(var18_15.getBlock(), Blocks.CAVE_AIR);
                                    if (var13_11 == false) break block53;
                                }
                                catch (NumberFormatException v32) {
                                    throw ReflectionInterop.a("A", (Object)v32, (long)-2769855068629912027L, (long)var1Fixall);
                                }
                                if (RenderUtil08 != 0) break block52;
                            }
                            catch (NumberFormatException v33) {
                                throw ReflectionInterop.a("A", (Object)v33, (long)-2769855068629912027L, (long)var1Fixall);
                            }
                            RenderUtil08 = (int)var18_15.isReplaceable();
                            if (var13_11 == false) break block53;
                        }
                        catch (NumberFormatException v34) {
                            throw ReflectionInterop.a("A", (Object)v34, (long)-2769855068629912027L, (long)var1Fixall);
                        }
                        if (RenderUtil08 != 0) break block52;
                    }
                    catch (NumberFormatException v35) {
                        throw ReflectionInterop.a("A", (Object)v35, (long)-2769855068629912027L, (long)var1Fixall);
                    }
                    this.i((char)var8_6, var17_14, var9_7, true, var10_8);
                    return true;
                }
                catch (NumberFormatException v36) {
                    throw ReflectionInterop.a("A", (Object)v36, (long)-2769855068629912027L, (long)var1Fixall);
                }
            }
            RenderUtil08 = 0;
        }
        return (boolean)RenderUtil08;
    }

    /*
     * Exception decompiling
     */
    private final boolean p(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[DOLOOP]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private final boolean D(PlayerEntity var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[DOLOOP]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void i(char var1Fixall, BlockPos var2_2, int var3_3, boolean var4_4, int var5_5) {
        block34: {
            block30: {
                block32: {
                    block33: {
                        block31: {
                            block28: {
                                block29: {
                                    EnumHolder135 = var6_6 = ((long)var1Fixall << 48 | (long)var3_3 << 32 >>> 16 | (long)var5_5 << 48 >>> 48) ^ AutoMine.d;
                                    var8_7 = EnumHolder135 ^ 85394986464909L;
                                    var10_8 = EnumHolder135 ^ 112511613544063L;
                                    var12_9 = EnumHolder135 ^ 9761427442655L;
                                    var14_10 = EnumHolder135 ^ 74764308924267L;
                                    var16_11 = EnumHolder135 ^ 105746121962754L;
                                    var18_12 = EnumHolder135 ^ 129940545136584L;
                                    Proxy = EnumHolder135 ^ 177700923944L;
                                    var20_13 = (int)(Proxy >>> 32);
                                    var21_14 = (int)(Proxy << 32 >>> 48);
                                    var22_15 = (int)(Proxy << 48 >>> 48);
                                    var23_16 = ReflectionInterop.a("A", (long)5219619631853586122L, (long)var6_6);
                                    try {
                                        if (var2_2 == null) {
                                            return;
                                        }
                                    }
                                    catch (NumberFormatException ShaderManager) {
                                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)5210487320748173285L, (long)var6_6);
                                    }
                                    try {
                                        try {
                                            try {
                                                Internal36 /* !! */  = SpeedMine.m.V(var14_10);
                                                if (var23_16 == false) break block28;
                                                if (!Internal36 /* !! */ ) break block29;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5210487320748173285L, (long)var6_6);
                                            }
                                            Internal36 /* !! */  = var4_4;
                                            EnumHolder136 = var23_16;
                                            if (var1Fixall >= '\u0000') {
                                                if (EnumHolder136 == false) break block28;
                                            }
                                            ** GOTO lbl52
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)5210487320748173285L, (long)var6_6);
                                        }
                                        if (Internal36 /* !! */ ) break block29;
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)5210487320748173285L, (long)var6_6);
                                    }
                                    return;
                                }
                                Internal36 /* !! */  = SpeedMine.m.Z(var16_11);
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                EnumHolder136 = var23_16;
lbl52:
                                                // WatermarkWidget sources

                                                if (EnumHolder136 == false) break block30;
                                                if (Internal36 /* !! */ ) {
                                                }
                                                ** GOTO lbl96
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5210487320748173285L, (long)var6_6);
                                            }
                                            ItemUtil10 = SpeedMine.m.p(var8_7);
                                            v10 /* !! */  = var23_16;
                                            if (var1Fixall >= '\u0000') {
                                                if (v10 /* !! */  == false) break block31;
                                            }
                                            ** GOTO lbl83
                                        }
                                        catch (NumberFormatException v11) {
                                            throw ReflectionInterop.a("A", (Object)v11, (long)5210487320748173285L, (long)var6_6);
                                        }
                                        if (ItemUtil10 != 0) {
                                        }
                                        ** GOTO lbl84
                                    }
                                    catch (NumberFormatException v12) {
                                        throw ReflectionInterop.a("A", (Object)v12, (long)5210487320748173285L, (long)var6_6);
                                    }
                                    v13 = SpeedMine.m;
                                    if (var5_5 < 0 || var23_16 == false) break block32;
                                }
                                catch (NumberFormatException v14) {
                                    throw ReflectionInterop.a("A", (Object)v14, (long)5210487320748173285L, (long)var6_6);
                                }
                                ItemUtil10 = v13.k().size();
                            }
                            catch (NumberFormatException v15) {
                                throw ReflectionInterop.a("A", (Object)v15, (long)5210487320748173285L, (long)var6_6);
                            }
                        }
                        try {
                            v10 /* !! */  = (CallSite)true;
lbl83:
                            // WatermarkWidget sources

                            if (ItemUtil10 != v10 /* !! */ ) break block33;
lbl84:
                            // WatermarkWidget sources

                            this.e(var20_13, var21_14, (char)var22_15);
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)5210487320748173285L, (long)var6_6);
                        }
                    }
                    v13 = SpeedMine.m;
                }
                try {
                    v13.a(var18_12, var2_2, Direction.UP);
                    Internal36 /* !! */  = var23_16;
                    if (var1Fixall < '\u0000') break block30;
                    if (Internal36 /* !! */ ) break block34;
lbl96:
                    // WatermarkWidget sources

                    Internal36 /* !! */  = Mc.r(var10_8).updateBlockBreakingProgress(var2_2, Direction.UP);
                }
                catch (NumberFormatException v17) {
                    throw ReflectionInterop.a("A", (Object)v17, (long)5210487320748173285L, (long)var6_6);
                }
            }
            Mc.f(var12_9).swingHand(Hand.MAIN_HAND);
        }
    }

    public final void e(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x3682D029656DL;
        m.S(l11);
    }

    private static final boolean t() {
        long l10 = d ^ 0x722EAFD401CFL;
        long l11 = l10 ^ 0x1131EAE55ECFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return EnumHolder20.b((short)n10, (short)n11, n12);
    }

    private static final boolean M() {
        long l10 = d ^ 0x130B00488822L;
        long l11 = l10 ^ 0x70144579D722L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return EnumHolder20.b((short)n10, (short)n11, n12);
    }

    private static final boolean d() {
        long l10 = d ^ 0x1BD7481A7DC7L;
        long l11 = l10 ^ 0x78C80D2B22C7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return EnumHolder20.b((short)n10, (short)n11, n12);
    }

    private static final boolean U() {
        long l10 = d ^ 0x5434FC02857AL;
        long l11 = l10 ^ 0x372BB933DA7AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return EnumHolder20.b((short)n10, (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoMine.d = KeyCombiner.a(5475386069347215108L, 939021110060973111L, MethodHandles.lookup().lookupClass()).a(154807648803941L);
                        EnumHolder135 = var20 = AutoMine.d ^ 1187751872280L;
                        Proxy = EnumHolder135 ^ 47102567630777L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 131978934048723L;
                        var25_4 = (int)(ShaderManager >>> 32);
                        var26_5 = (int)(ShaderManager << 32 >>> 48);
                        var27_6 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 102139270937392L;
                        var28_7 = (int)(Internal36 >>> 32);
                        var29_8 = (int)(Internal36 << 32 >>> 48);
                        var30_9 = (int)(Internal36 << 48 >>> 48);
                        ReflectionUtil156 = EnumHolder135 ^ 87316960156896L;
                        var31_10 = (int)(ReflectionUtil156 >>> 48);
                        var32_11 = (int)(ReflectionUtil156 << 16 >>> 32);
                        var33_12 = (int)(ReflectionUtil156 << 48 >>> 48);
                        var34_13 = EnumHolder135 ^ 90231388228900L;
                        var36_14 = EnumHolder135 ^ 131266653531430L;
                        var38_15 = EnumHolder135 ^ 105194266338843L;
                        var40_16 = EnumHolder135 ^ 70415005352336L;
                        AutoMine.g = new HashMap<K, V>(13);
                        var11_17 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder136 = SecretKeyFactory.getInstance("DES");
                        EnumHolder137 = new byte[8];
                        ReflectionUtil157 = EnumHolder137;
                        EnumHolder137[0] = (byte)(var20 >>> 56);
                        for (var12_18 = 1; var12_18 < 8; ++var12_18) {
                            ReflectionUtil157 = ReflectionUtil157;
                            ReflectionUtil157[var12_18] = (byte)(var20 << var12_18 * 8 >>> 56);
                        }
                        var11_17.init(WatermarkWidget, (Key)EnumHolder136.generateSecret(new DESKeySpec(ReflectionUtil157)), new IvParameterSpec(new byte[8]));
                        var18_19 = new String[49];
                        var16_20 = 0;
                        var15_21 = "\u001fv\u00b6\u008f\u00d1`\u0086\u00e1r\u007f\u0010h*J\u00aa\u001b \u00a2\u001ay\u008b\u00e1\u00f2\u0016H\u00cf!\u00f4\u00a6\u00aa\u0095\u00bb\u00ef\u00c3V\r\u0017\u0011\u00e2}\u00eds\u00ce\u008c\b\u00def\u0093_(~\u00f7\u00fcYqZ+\u0007\u0097\u00eb\u00b4=\u00c1I\u00db\u0012N\u00db\RPC\u00a6\u00ff8\u00c3P\u000b\r\u0087\u0089\u00bb\u00ad\u008c=\u00d5\u00fc\u0001\u0003\u009d4\u0086([p\u0087HS\u00ea\u0097\u00d2\u00de\u00d7&p\u00df\u0006\u00ba\u0004\u0016\u00d2<\u00c7\u0086\u00e13\u00f2lRU\u00f4\u00d7G\u00f7\u0006'\u00cb;[F\b\u00f7\u008f\u0018\u0011\u00f0\u0085\u00bdF\u009f\u001a\u0004\u009e\u00801\u009c\u00c5\u00fe\u000f\u008a:\u00e0vzV\u0010\u0089\u0005( \u00a6>\u009a$\u00fe\u00fb\u00da\u00f2\u001e mo\u00eb\u00bfd\u00c4\u00dc\u00ca\u00bd\u0085x\u00cf\b\u00beor.\u00b0q\u00a9v`\u0097GY'\u00f7\u0006\u00e9 +\u00e0&\u0010\u00b2=\u00e2\u001c\u0091\u00a9\u00f2ywv\u00f1$\u00ed\u00bf.\u00bc\u00c3E\u00beM\u0098\u00d8\u00d9j\u00e3\u009b\u0080\u00bb\u0018\u00db\u0002\u00ae\u00a0]\u00b1XSqb\u001f\u00fe\u00bb\u00de\u00cb\u00e6\u00d4sz\u00b9\"\u0011\u00c2\u00a2(\u00a2l\u00a1\u0092V\u0096\u00ef\u00f0\u00b6\u001c\u00cc\u00ec\u00c3\u00a3*\u00e4\u00cal>\u008d\u0089\u001eD$?o,]*A\u00d6\u007f\u0007\u0092\u00b1\u00f9\u0087\u007f\u00d7\u000e \u00c41\b\u00d1\u00c6\u00adgps\u00a5\u008e\\\u00cb\u0006IA`\u008d\u00c2\u009c\u00c5\u000fv\u00f9\u0093i\u00b2l\u009e\u009d\u00ea\u0085 \u00c1C^\u00e39\u00f7\u00f0\u00ec\f\u009e\u00d3\u001f\u00c23\u0082\u00b0z\u008fAx)12\u00c6\\Speed\u00f6\u00fc7\u00bb\u0004 \u0096\u000f\u0001\u001e\u00d5,XCarry\u00fac`\u00c7\u00f7\u00b5\u009b\u0082\u00d4\u00a7\u0088\u00be\u008d }QW\u009a\u0081\u0095a_\u00ad*\u0018\u00d1\r\u00a4\u0002\u00a1]u\u000b\u00dcH\u001d#\u00fb)\u00ed\u00ed\u0004\u0082A+\u0090\u0005\u00c2\n\u0018\u00eb\u00dfr\u00b0\u00c8+\u00d3\u00d6Yf\u001c\u008eJx\u009e\u00c4EY\u00aaV\u00fa?uK\u0018\u0003<|\u00fd\u00df\u00b5\u009aM\u00ae\u00e1-\u00d5\u00dd$\u0089\u0001O\u00a4\u0097\u00c0\u00ad\u00deZ\u00d6 =\u00ee\u0097\u00c6\u00ed\u009fx\u00c4\u00d5\u00f1\u00c9\u00b4=y<P\u00e7u\u0086\u00bc?\u009f\u00fe\u00b9(\u00b8\u008b\u00c0\u0011=\u00d0\u00c1(\u0095\u00a6\u0098\u00a5l\u00a4)D\n\u008cIC\u008f\u0082\u00b3\u00fc/\u00acC\u00af\u00f5\u00c9!28\u00baU\u00f6\u00ff\u00eb\b\u0089\u00cd&ofn\u00fd\u000b\f(\u00c3.\u00df\u0014\r\u00c2\u00dd\u00db\u00e2\u0096&#\u0001\u00db\u0006\u008f*R\u00b2\u001e\u0098`\u0086-\u0089vE>\u00bcA\u00b4\u0001P\u0085D8\u00e2\u00c7K\u001e \u009a\u0004Yl\u00f5\u00af\u00ba}\u0086Z\u00c0p\u009bG?\u00d4\u00a5\u00dfL&\u00fdy%\u00b1Ko\u00e2\u0082\u00f0\u00f6nG \u0091\u00ba7\u0083\u00abdgVcd\u00d95\u00e9\u00e6<\u00cdN-\u00e4\u00dcu\u00c9\u0097\u008aX{\u00ec7\u00b1\u001b?\u00f4 \u00a1\u0005\u00e2\u00a8\u00f0X\u0017Q\u00fa<\u00ac\u00be\u00e8~b\u00e2z\u001a^\u0000j|\u00a7\u0003|\u007f\u00b6&Q\u0019~\u00df \u00e3:\u00dc\\|\u001f\u00a4p2\u00d9\u00dd\u00c8h\u00f4\u00cb\u00a0\u00bc\u00e1y\u00d7\u00b8d\u0098\u008f0z\u00eb\u00f4\u001a\n\u00f6\u00a3 6c\u0096\u00ba\u00eb\u00ab\u001e\u008c\u0014~\u008b|ei\u00cf\u00eb ~\u0098\u00be2\u00a64\u0099M.Zb{\u00d8\u00f1l j\u00fd\u00d8%\u00a9\u00be\u00ae\u0083\u00ba\u00d5\u00dc\u0090Z@\u00ba5\u00b5\u008c\u00ab\u0096u\u00fd\u00ef\u00ce\u00f8\u00f5\u00b0J\u00eayz\u00c2\u0018\u00ea\u00a4t\u0015\u0095\u00c3\u0005\u00b4G\u0085%z/AutoSign\u0018\u00ab\u00ba\u00fe\u00bf\u0006L@\u0010\u0010U/\u009f\u00f4\u0088\u0002\u0004y\u00a0~\u0018)\u001f9\u007f_ \u00d4\u00f6\u00bbp\u00ac`\u00d9y\u00f8\u00f0\u00d8\u0017\u0013\u00fe\u00c1Y\u00f9\u00bd\u009e\u00b61Bcg\u00d8\u0004I\u0004\u00d6\u0004\u00a0\u00cc P(\u0011\u009ab\u0091[\u00a8AEC\u0015\u0092,\u00bb\u000fF\u00fffhP9\u001ex?\u00e9\u00d9F\u00da9\u00d4\u00b4 \u00f0\u00b8\u009b\u00b7z\u008f\u00a8\u0015_b,\u00cb\u00f5\u0017\u00e6\u0014IJ\u00d8\u00b4r\u0091\u00e8\u00d4\u00ab*\u0088\u0010\u0085k\u00ae\u00ea\u0018\u00f0c\u008cW~\u0082\u00f8b}Z;\u00eb7\u00ea`\u0005g_\u007f\u009efh\u00dd\u00cf\u00186c\u001a\u00f4\u00f7<\u00bdC\u00dc\u0090fn_\u00bee\u00dc\u0096Z,\u00f7\u0014ZL& \u00b7jx2\u00c3\u001dCT\u00ce\u00ed\u008d\u0080\u00f1Bs\u00ee\u00dd%\u00ec\u00bc:\u00af\u0010>\u00ad\u0013\u00d9\u00a9\u00e08H8 \u001e\u007f&%\u000b\u00d2\u00b5\u00b6\u00a6\u0006\u0012SYZxBF\u00ff\u00c4\u009c\u00b8w\u0081<hu\u00dccP\u00bd\u00ef\u00e0\u0018\u0094-\u001d\u00a9\u008fT\u0017\u00a4\u00e8\u0013\u00b8\u00a4<\u00e2L\u00f5\u00a7\u0092*P\u0001F\u0089P\u0010\u0091St\u000f\u0011\u00f6\u00ab\u0085\u00e5\u00f9kc\u00c0\u000em\u0097\u0010\u00e9#\u001d\u0082\u00e2\u0084\u00ee\u008b\u00e5\u00e9\u00fbx\u00d1\u00e2\u0080X\u0018x}\u00c4.\u00f9v\u00f9\u00ad)Yx\u009b\u0007\u00b6<#\u00ba\u00bfpZ\u00fa2\u00ce\u00e8(\u0018{G\u00fc{e\u00f7\u009b\u00d5-\u0004\u00b4\u008c\u00f7\u0000#\u00d8\u00ad\u00f3\u00ac\u00e9}<\u00ae^\u009eB+-\u00far%\u00b6\u00c6\u00a0\u000e\u00f5\u00bf\u001b!\u0018\u00c1\u00d7\u00da\u0006\u00ad\u0018\u001dG\u00f9OJ\u00b5yT\u00eb\u009c\u009f\u0006E\u00fe\u00d2k\u00ed\u00cb({\u00a84\u00d4\u00e0\u0086\u00a4^&\u00c4\u00b1\u00c6\u00caju\u00a8\u00e5\u00d5\u0091#=b\u0084\u00f5JE\u0083\u00cb\u00ce\f\u00b0e\u00d1\u00b6\u001f5\u0007\u0005\u001f\u00f4\u0018 \u0099\u00dcN\u00bb\u0086\u00ab$\u0085\u0094\u0010\u0004\u0090\u0000\u00c9G\u00e7'\u0018\u00a5\u00a8`\u00810 :\u0094\u00ef\u00d5x\u009e\u00d9\u0019\u00ee\u001a\u00af?\u00c8\u00b3\u00f6O\u00afB\u009c0\u0089\u009d\u00d9\u0003\u008e\u00acNb\u00c8\u00ea\u0085\u00a2\u0018\u00c6M=S2!\u009e\u0018\u00978\u00a7a:]\u0003}\u00b0\u00a6\u00e1:I\u00a7\u0096' e(\u008c\u00ed\u0019\u00cb\u00d2?\u009e\u00bf\u0083sD\u00ea\u001d\u0095\u00d1\u00b2\u00f1\u00a3\u00d9\u00b5\u00bbTQc\u008d)\u00fcZ\u0088\u00b48\u00c8\r,k\u00bb8F)4\u007f\u000b\u00edvT)\u007f\u00efzt-\u00e2W\u00ae\u00b3y\u00bfM-\u00bd\u00fc\u00f4a\u00ac\u00f3\u00f4\u00f4\u00e1-\u007f\t\u00c2;\u00fbc`\u009424\u00dd&\u00e7fN\u0095\u00c7\u00f7X\u0095 \u001b\u00d1\u00d8\u00e7\u00bf\u00fdP\u00c2\u0091Z\u0081\u0018@\u00a9\u00d2\u00db\u00ec\u00b8\u0096nG\u0097-1\u00ce\u0081\u00cf\u00df\u00d8\u00a2\u0093\u00e6\u0093Nm\u0091R\u008dH\u00a5ovx\u000bZ\u00e1\u00edB\u00ab\u00cc:\u0017\u008d\u000bNL\u0003\u0093b\u00d3\u0080$H\u0088Q\u00b5c\u00dfz{-\n#\u00a5V\u00ab\u00eb\u00d7\u00cb4\u0092\u009f\u00ff\u0082c\u00f0 \u0086\u009egNv$\u00ba\u00c9i\u00de\u00c4\u00d0\u001e\u00fd\u00d3\"[F)^\u001a\u00a5>\u0016\u00c0^\u009b\u00a16\u008f\u00f1#";
                        var17_22 = "\u001fv\u00b6\u008f\u00d1`\u0086\u00e1r\u007f\u0010h*J\u00aa\u001b \u00a2\u001ay\u008b\u00e1\u00f2\u0016H\u00cf!\u00f4\u00a6\u00aa\u0095\u00bb\u00ef\u00c3V\r\u0017\u0011\u00e2}\u00eds\u00ce\u008c\b\u00def\u0093_(~\u00f7\u00fcYqZ+\u0007\u0097\u00eb\u00b4=\u00c1I\u00db\u0012N\u00db\RPC\u00a6\u00ff8\u00c3P\u000b\r\u0087\u0089\u00bb\u00ad\u008c=\u00d5\u00fc\u0001\u0003\u009d4\u0086([p\u0087HS\u00ea\u0097\u00d2\u00de\u00d7&p\u00df\u0006\u00ba\u0004\u0016\u00d2<\u00c7\u0086\u00e13\u00f2lRU\u00f4\u00d7G\u00f7\u0006'\u00cb;[F\b\u00f7\u008f\u0018\u0011\u00f0\u0085\u00bdF\u009f\u001a\u0004\u009e\u00801\u009c\u00c5\u00fe\u000f\u008a:\u00e0vzV\u0010\u0089\u0005( \u00a6>\u009a$\u00fe\u00fb\u00da\u00f2\u001e mo\u00eb\u00bfd\u00c4\u00dc\u00ca\u00bd\u0085x\u00cf\b\u00beor.\u00b0q\u00a9v`\u0097GY'\u00f7\u0006\u00e9 +\u00e0&\u0010\u00b2=\u00e2\u001c\u0091\u00a9\u00f2ywv\u00f1$\u00ed\u00bf.\u00bc\u00c3E\u00beM\u0098\u00d8\u00d9j\u00e3\u009b\u0080\u00bb\u0018\u00db\u0002\u00ae\u00a0]\u00b1XSqb\u001f\u00fe\u00bb\u00de\u00cb\u00e6\u00d4sz\u00b9\"\u0011\u00c2\u00a2(\u00a2l\u00a1\u0092V\u0096\u00ef\u00f0\u00b6\u001c\u00cc\u00ec\u00c3\u00a3*\u00e4\u00cal>\u008d\u0089\u001eD$?o,]*A\u00d6\u007f\u0007\u0092\u00b1\u00f9\u0087\u007f\u00d7\u000e \u00c41\b\u00d1\u00c6\u00adgps\u00a5\u008e\\\u00cb\u0006IA`\u008d\u00c2\u009c\u00c5\u000fv\u00f9\u0093i\u00b2l\u009e\u009d\u00ea\u0085 \u00c1C^\u00e39\u00f7\u00f0\u00ec\f\u009e\u00d3\u001f\u00c23\u0082\u00b0z\u008fAx)12\u00c6\\Speed\u00f6\u00fc7\u00bb\u0004 \u0096\u000f\u0001\u001e\u00d5,XCarry\u00fac`\u00c7\u00f7\u00b5\u009b\u0082\u00d4\u00a7\u0088\u00be\u008d }QW\u009a\u0081\u0095a_\u00ad*\u0018\u00d1\r\u00a4\u0002\u00a1]u\u000b\u00dcH\u001d#\u00fb)\u00ed\u00ed\u0004\u0082A+\u0090\u0005\u00c2\n\u0018\u00eb\u00dfr\u00b0\u00c8+\u00d3\u00d6Yf\u001c\u008eJx\u009e\u00c4EY\u00aaV\u00fa?uK\u0018\u0003<|\u00fd\u00df\u00b5\u009aM\u00ae\u00e1-\u00d5\u00dd$\u0089\u0001O\u00a4\u0097\u00c0\u00ad\u00deZ\u00d6 =\u00ee\u0097\u00c6\u00ed\u009fx\u00c4\u00d5\u00f1\u00c9\u00b4=y<P\u00e7u\u0086\u00bc?\u009f\u00fe\u00b9(\u00b8\u008b\u00c0\u0011=\u00d0\u00c1(\u0095\u00a6\u0098\u00a5l\u00a4)D\n\u008cIC\u008f\u0082\u00b3\u00fc/\u00acC\u00af\u00f5\u00c9!28\u00baU\u00f6\u00ff\u00eb\b\u0089\u00cd&ofn\u00fd\u000b\f(\u00c3.\u00df\u0014\r\u00c2\u00dd\u00db\u00e2\u0096&#\u0001\u00db\u0006\u008f*R\u00b2\u001e\u0098`\u0086-\u0089vE>\u00bcA\u00b4\u0001P\u0085D8\u00e2\u00c7K\u001e \u009a\u0004Yl\u00f5\u00af\u00ba}\u0086Z\u00c0p\u009bG?\u00d4\u00a5\u00dfL&\u00fdy%\u00b1Ko\u00e2\u0082\u00f0\u00f6nG \u0091\u00ba7\u0083\u00abdgVcd\u00d95\u00e9\u00e6<\u00cdN-\u00e4\u00dcu\u00c9\u0097\u008aX{\u00ec7\u00b1\u001b?\u00f4 \u00a1\u0005\u00e2\u00a8\u00f0X\u0017Q\u00fa<\u00ac\u00be\u00e8~b\u00e2z\u001a^\u0000j|\u00a7\u0003|\u007f\u00b6&Q\u0019~\u00df \u00e3:\u00dc\\|\u001f\u00a4p2\u00d9\u00dd\u00c8h\u00f4\u00cb\u00a0\u00bc\u00e1y\u00d7\u00b8d\u0098\u008f0z\u00eb\u00f4\u001a\n\u00f6\u00a3 6c\u0096\u00ba\u00eb\u00ab\u001e\u008c\u0014~\u008b|ei\u00cf\u00eb ~\u0098\u00be2\u00a64\u0099M.Zb{\u00d8\u00f1l j\u00fd\u00d8%\u00a9\u00be\u00ae\u0083\u00ba\u00d5\u00dc\u0090Z@\u00ba5\u00b5\u008c\u00ab\u0096u\u00fd\u00ef\u00ce\u00f8\u00f5\u00b0J\u00eayz\u00c2\u0018\u00ea\u00a4t\u0015\u0095\u00c3\u0005\u00b4G\u0085%z/AutoSign\u0018\u00ab\u00ba\u00fe\u00bf\u0006L@\u0010\u0010U/\u009f\u00f4\u0088\u0002\u0004y\u00a0~\u0018)\u001f9\u007f_ \u00d4\u00f6\u00bbp\u00ac`\u00d9y\u00f8\u00f0\u00d8\u0017\u0013\u00fe\u00c1Y\u00f9\u00bd\u009e\u00b61Bcg\u00d8\u0004I\u0004\u00d6\u0004\u00a0\u00cc P(\u0011\u009ab\u0091[\u00a8AEC\u0015\u0092,\u00bb\u000fF\u00fffhP9\u001ex?\u00e9\u00d9F\u00da9\u00d4\u00b4 \u00f0\u00b8\u009b\u00b7z\u008f\u00a8\u0015_b,\u00cb\u00f5\u0017\u00e6\u0014IJ\u00d8\u00b4r\u0091\u00e8\u00d4\u00ab*\u0088\u0010\u0085k\u00ae\u00ea\u0018\u00f0c\u008cW~\u0082\u00f8b}Z;\u00eb7\u00ea`\u0005g_\u007f\u009efh\u00dd\u00cf\u00186c\u001a\u00f4\u00f7<\u00bdC\u00dc\u0090fn_\u00bee\u00dc\u0096Z,\u00f7\u0014ZL& \u00b7jx2\u00c3\u001dCT\u00ce\u00ed\u008d\u0080\u00f1Bs\u00ee\u00dd%\u00ec\u00bc:\u00af\u0010>\u00ad\u0013\u00d9\u00a9\u00e08H8 \u001e\u007f&%\u000b\u00d2\u00b5\u00b6\u00a6\u0006\u0012SYZxBF\u00ff\u00c4\u009c\u00b8w\u0081<hu\u00dccP\u00bd\u00ef\u00e0\u0018\u0094-\u001d\u00a9\u008fT\u0017\u00a4\u00e8\u0013\u00b8\u00a4<\u00e2L\u00f5\u00a7\u0092*P\u0001F\u0089P\u0010\u0091St\u000f\u0011\u00f6\u00ab\u0085\u00e5\u00f9kc\u00c0\u000em\u0097\u0010\u00e9#\u001d\u0082\u00e2\u0084\u00ee\u008b\u00e5\u00e9\u00fbx\u00d1\u00e2\u0080X\u0018x}\u00c4.\u00f9v\u00f9\u00ad)Yx\u009b\u0007\u00b6<#\u00ba\u00bfpZ\u00fa2\u00ce\u00e8(\u0018{G\u00fc{e\u00f7\u009b\u00d5-\u0004\u00b4\u008c\u00f7\u0000#\u00d8\u00ad\u00f3\u00ac\u00e9}<\u00ae^\u009eB+-\u00far%\u00b6\u00c6\u00a0\u000e\u00f5\u00bf\u001b!\u0018\u00c1\u00d7\u00da\u0006\u00ad\u0018\u001dG\u00f9OJ\u00b5yT\u00eb\u009c\u009f\u0006E\u00fe\u00d2k\u00ed\u00cb({\u00a84\u00d4\u00e0\u0086\u00a4^&\u00c4\u00b1\u00c6\u00caju\u00a8\u00e5\u00d5\u0091#=b\u0084\u00f5JE\u0083\u00cb\u00ce\f\u00b0e\u00d1\u00b6\u001f5\u0007\u0005\u001f\u00f4\u0018 \u0099\u00dcN\u00bb\u0086\u00ab$\u0085\u0094\u0010\u0004\u0090\u0000\u00c9G\u00e7'\u0018\u00a5\u00a8`\u00810 :\u0094\u00ef\u00d5x\u009e\u00d9\u0019\u00ee\u001a\u00af?\u00c8\u00b3\u00f6O\u00afB\u009c0\u0089\u009d\u00d9\u0003\u008e\u00acNb\u00c8\u00ea\u0085\u00a2\u0018\u00c6M=S2!\u009e\u0018\u00978\u00a7a:]\u0003}\u00b0\u00a6\u00e1:I\u00a7\u0096' e(\u008c\u00ed\u0019\u00cb\u00d2?\u009e\u00bf\u0083sD\u00ea\u001d\u0095\u00d1\u00b2\u00f1\u00a3\u00d9\u00b5\u00bbTQc\u008d)\u00fcZ\u0088\u00b48\u00c8\r,k\u00bb8F)4\u007f\u000b\u00edvT)\u007f\u00efzt-\u00e2W\u00ae\u00b3y\u00bfM-\u00bd\u00fc\u00f4a\u00ac\u00f3\u00f4\u00f4\u00e1-\u007f\t\u00c2;\u00fbc`\u009424\u00dd&\u00e7fN\u0095\u00c7\u00f7X\u0095 \u001b\u00d1\u00d8\u00e7\u00bf\u00fdP\u00c2\u0091Z\u0081\u0018@\u00a9\u00d2\u00db\u00ec\u00b8\u0096nG\u0097-1\u00ce\u0081\u00cf\u00df\u00d8\u00a2\u0093\u00e6\u0093Nm\u0091R\u008dH\u00a5ovx\u000bZ\u00e1\u00edB\u00ab\u00cc:\u0017\u008d\u000bNL\u0003\u0093b\u00d3\u0080$H\u0088Q\u00b5c\u00dfz{-\n#\u00a5V\u00ab\u00eb\u00d7\u00cb4\u0092\u009f\u00ff\u0082c\u00f0 \u0086\u009egNv$\u00ba\u00c9i\u00de\u00c4\u00d0\u001e\u00fd\u00d3\"[F)^\u001a\u00a5>\u0016\u00c0^\u009b\u00a16\u008f\u00f1#".length();
                        var14_23 = 16;
                        var13_24 = -1;
lbl45:
                        // WatermarkWidget sources

                        while (true) {
                            RenderUtil08 = ++var13_24;
                            ItemUtil10 = var15_21.substring(RenderUtil08, RenderUtil08 + var14_23);
                            v10 = -1;
                            break block18;
                            break;
                        }
lbl50:
                        // 1 sources

                        while (true) {
                            var18_19[var16_20++] = AutoMine.b(var19_25).intern();
                            if ((var13_24 += var14_23) < var17_22) {
                                var14_23 = var15_21.charAt(var13_24);
                                ** continue;
                            }
                            var15_21 = "\u001d9Y\u0083\u00f0\u0015;S\u00f6\u00d1c%\u0016\u00b3\u0019\"\u00d2\u0010\u00c9D\u0093\u0095\u00e2&\u00cf\u0082\u00a1\u001e\u00c8O\u00d6\u00eb\u00dd\u00dc\u00d81\u001d\u000e[Q\u00be\u00a2\u0018\u0000\u0006z)\u00bc x\u00e4|[\u00ae\u001c\u00caZ\u0018Z\u0097\r\u00b3)-\u00f1I\u00b6\u00a4\u00b3(\u00d6\u00b2\u00e3oE\u0097\u00b19\u0000\u00dc\u0095";
                            var17_22 = "\u001d9Y\u0083\u00f0\u0015;S\u00f6\u00d1c%\u0016\u00b3\u0019\"\u00d2\u0010\u00c9D\u0093\u0095\u00e2&\u00cf\u0082\u00a1\u001e\u00c8O\u00d6\u00eb\u00dd\u00dc\u00d81\u001d\u000e[Q\u00be\u00a2\u0018\u0000\u0006z)\u00bc x\u00e4|[\u00ae\u001c\u00caZ\u0018Z\u0097\r\u00b3)-\u00f1I\u00b6\u00a4\u00b3(\u00d6\u00b2\u00e3oE\u0097\u00b19\u0000\u00dc\u0095".length();
                            var14_23 = 48;
                            var13_24 = -1;
lbl59:
                            // WatermarkWidget sources

                            while (true) {
                                v11 = ++var13_24;
                                ItemUtil10 = var15_21.substring(v11, v11 + var14_23);
                                v10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl64:
                        // 1 sources

                        while (true) {
                            var18_19[var16_20++] = AutoMine.b(var19_25).intern();
                            if ((var13_24 += var14_23) < var17_22) {
                                var14_23 = var15_21.charAt(var13_24);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_25 = var11_17.doFinal(ItemUtil10.getBytes("ISO-8859-1"));
                    switch (v10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl76:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoMine.e = var18_19;
                AutoMine.f = new String[49];
                AutoMine.o = new HashMap<K, V>(13);
                var0_26 = Cipher.getInstance("DES/CBC/NoPadding");
                v12 = SecretKeyFactory.getInstance("DES");
                v13 = new byte[8];
                v14 = v13;
                v13[0] = (byte)(var20 >>> 56);
                for (var1_27 = 1; var1_27 < 8; ++var1_27) {
                    v14 = v14;
                    v14[var1_27] = (byte)(var20 << var1_27 * 8 >>> 56);
                }
                var0_26.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
                var6_28 = new long[19];
                var3_29 = 0;
                var4_30 = "\u00cf\u00e9\u00be\u009b\u00c2ri\u00e5\u00898r!\u000e\u0086\u00f5Ty\u00ce:\u007fC\u00a7!\u0002\u0085\u00d9\u0095\u0088C\u00a4\u00f4\u00ad\u009f\u0003\u00bf\u00f7\u00bb\u00f8\u0092W\u008e\u00b3\u0090\u00ce\u0000\u00aee\u00b7a[i\"WatermarkWidget\u00bb[\u001f\u00e8ck9\u00d3\u0096\u0000\u00ad\u001e\u00ca\u00d6\u00dd\u00dc\u00d5},\u0006[\u00a4<\u00e9*d\u00daZ2\u0082\u00d1v\u00f4,\u00a2\u00f9\u00ffJL\u007fI\u001e!\u00fe\u00f1Z\u0014\u0011\u00a8\u0084\u00c8\rY\u009dq[\u0013Jw\u00e4A?\u00e9/\u00b5I\u007f\u00e0.\u00ff'\u0013j\u00f6\u00a6\u00b2%\u008a@c\u00b3\u00df;";
                var5_31 = "\u00cf\u00e9\u00be\u009b\u00c2ri\u00e5\u00898r!\u000e\u0086\u00f5Ty\u00ce:\u007fC\u00a7!\u0002\u0085\u00d9\u0095\u0088C\u00a4\u00f4\u00ad\u009f\u0003\u00bf\u00f7\u00bb\u00f8\u0092W\u008e\u00b3\u0090\u00ce\u0000\u00aee\u00b7a[i\"WatermarkWidget\u00bb[\u001f\u00e8ck9\u00d3\u0096\u0000\u00ad\u001e\u00ca\u00d6\u00dd\u00dc\u00d5},\u0006[\u00a4<\u00e9*d\u00daZ2\u0082\u00d1v\u00f4,\u00a2\u00f9\u00ffJL\u007fI\u001e!\u00fe\u00f1Z\u0014\u0011\u00a8\u0084\u00c8\rY\u009dq[\u0013Jw\u00e4A?\u00e9/\u00b5I\u007f\u00e0.\u00ff'\u0013j\u00f6\u00a6\u00b2%\u008a@c\u00b3\u00df;".length();
                var2_32 = 0;
                while (true) {
                    var7_33 = var4_30.substring(var2_32, var2_32 += 8).getBytes("ISO-8859-1");
                    v15 = var6_28;
                    v16 = var3_29++;
                    v17 = ((long)var7_33[0] & 255L) << 56 | ((long)var7_33[1] & 255L) << 48 | ((long)var7_33[WatermarkWidget] & 255L) << 40 | ((long)var7_33[3] & 255L) << 32 | ((long)var7_33[4] & 255L) << 24 | ((long)var7_33[5] & 255L) << 16 | ((long)var7_33[6] & 255L) << 8 | (long)var7_33[7] & 255L;
                    v18 = -1;
                    break block20;
                    break;
                }
lbl103:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_32 < var5_31) ** continue;
                    var4_30 = "GC}\u00ffI\u0003'E\u00c0\u008a\u0091G$\u00b7q8";
                    var5_31 = "GC}\u00ffI\u0003'E\u00c0\u008a\u0091G$\u00b7q8".length();
                    var2_32 = 0;
                    while (true) {
                        var7_33 = var4_30.substring(var2_32, var2_32 += 8).getBytes("ISO-8859-1");
                        v15 = var6_28;
                        v16 = var3_29++;
                        v17 = ((long)var7_33[0] & 255L) << 56 | ((long)var7_33[1] & 255L) << 48 | ((long)var7_33[WatermarkWidget] & 255L) << 40 | ((long)var7_33[3] & 255L) << 32 | ((long)var7_33[4] & 255L) << 24 | ((long)var7_33[5] & 255L) << 16 | ((long)var7_33[6] & 255L) << 8 | (long)var7_33[7] & 255L;
                        v18 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl116:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_32 < var5_31) ** continue;
                    break block21;
                    break;
                }
            }
            var8_34 = v17;
            var10_35 = var0_26.doFinal(new byte[]{(byte)(var8_34 >>> 56), (byte)(var8_34 >>> 48), (byte)(var8_34 >>> 40), (byte)(var8_34 >>> 32), (byte)(var8_34 >>> 24), (byte)(var8_34 >>> 16), (byte)(var8_34 >>> 8), (byte)var8_34});
            v19 = ((long)var10_35[0] & 255L) << 56 | ((long)var10_35[1] & 255L) << 48 | ((long)var10_35[WatermarkWidget] & 255L) << 40 | ((long)var10_35[3] & 255L) << 32 | ((long)var10_35[4] & 255L) << 24 | ((long)var10_35[5] & 255L) << 16 | ((long)var10_35[6] & 255L) << 8 | (long)var10_35[7] & 255L;
            switch (v18) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl129:
                // 1 sources

                ** continue;
            }
        }
        AutoMine.i = var6_28;
        AutoMine.n = new Integer[19];
        var49_36 = new KProperty[AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20))];
        var49_36[0] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)19206, (long)(5811972618137133096L ^ var20)), (String)AutoMine.b("j", (int)28007, (long)(5952854683494729294L ^ var20)), 0));
        var49_36[1] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)1302, (long)(8516910411057311237L ^ var20)), (String)AutoMine.b("j", (int)18951, (long)(6569459045030781244L ^ var20)), 0));
        var49_36[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)12896, (long)(6024159729821653336L ^ var20)), (String)AutoMine.b("j", (int)21396, (long)(2334529156023023746L ^ var20)), 0));
        var49_36[3] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)15514, (long)(227507978061354915L ^ var20)), (String)AutoMine.b("j", (int)2915, (long)(5650359648816701519L ^ var20)), 0));
        var49_36[4] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)1209, (long)(2737445594017148811L ^ var20)), (String)AutoMine.b("j", (int)551, (long)(8443212153091139848L ^ var20)), 0));
        var49_36[5] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)6590, (long)(2779513609646879381L ^ var20)), (String)AutoMine.b("j", (int)13819, (long)(4793453712597491439L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)13194, (long)(6556257781133200164L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)8525, (long)(473919837913025119L ^ var20)), (String)AutoMine.b("j", (int)14257, (long)(2643144070139976832L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)2240, (long)(1295950175555711098L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)11530, (long)(7803367635182716462L ^ var20)), (String)AutoMine.b("j", (int)298, (long)(7497504341288102402L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)8487, (long)(5928718013162969474L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)8755, (long)(3788328852853065997L ^ var20)), (String)AutoMine.b("j", (int)21957, (long)(8429126128924589776L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)11631, (long)(3739091857261745603L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)7405, (long)(3859712823245617142L ^ var20)), (String)AutoMine.b("j", (int)15965, (long)(4502761347553858939L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)13884, (long)(1121792522898460317L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)3928, (long)(1364276668790547576L ^ var20)), (String)AutoMine.b("j", (int)24486, (long)(402822042352186515L ^ var20)), 0));
        var49_36[AutoMine.c("y", (int)11489, (long)(3706551810282565L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoMine.class, (String)AutoMine.b("j", (int)20296, (long)(4009831096424621137L ^ var20)), (String)AutoMine.b("j", (int)965, (long)(3812629875837937877L ^ var20)), 0));
        AutoMine.y = var49_36;
        AutoMine.c = new AutoMine(var36_14);
        AutoMine.V = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)12241, (long)(384209731412690164L ^ var20)), true, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.r = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)12242, (long)(464292288370279663L ^ var20)), true, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.l = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)27325, (long)(1272528518124257687L ^ var20)), true, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.w = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)20912, (long)(2178525927210252970L ^ var20)), false, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.b = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)852, (long)(5383593073556596835L ^ var20)), true, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        var42_37 = null;
        var43_38 = AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20));
        var44_39 = null;
        var45_40 = null;
        var46_41 = new Bind(0, var28_7, (char)var29_8, false, (char)var30_9, false, (int)AutoMine.c("y", (int)9206, (long)(2552884818614049629L ^ var20)), null);
        var47_42 = AutoMine.b("j", (int)6309, (long)(1222758669059371930L ^ var20));
        var48_43 = AutoMine.c;
        AutoMine.Y = SettingFactory.b(var22Fixall, var48_43, (String)var47_42, (char)var23_2, var46_41, var45_40, var44_39, (int)var43_38, var42_37, (short)var24_3);
        AutoMine.P = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)15193, (long)(5077965349777150068L ^ var20)), false, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.x = SettingFactory.R(AutoMine.c, (String)AutoMine.b("j", (int)21723, (long)(5938040758620323783L ^ var20)), true, null, null, (int)AutoMine.c("y", (int)13655, (long)(3601109349145529848L ^ var20)), var34_13, null);
        AutoMine.L = SettingFactory.a(AutoMine.c, (String)AutoMine.b("j", (int)6616, (long)(1081821465513210560L ^ var20)), EnumHolder108.BOOLS, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), var40_16);
        AutoMine.O = SettingFactory.j(var25_4, (char)var26_5, AutoMine.c, (String)AutoMine.b("j", (int)31351, (long)(8020391925404455264L ^ var20)), true, AutoMine.c.I(var38_15), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), (char)var27_6);
        AutoMine.T = SettingFactory.j(var25_4, (char)var26_5, AutoMine.c, (String)AutoMine.b("j", (int)23609, (long)(3177496377542768410L ^ var20)), true, AutoMine.c.I(var38_15), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), (char)var27_6);
        AutoMine.t = SettingFactory.j(var25_4, (char)var26_5, AutoMine.c, (String)AutoMine.b("j", (int)3751, (long)(1654276779055326648L ^ var20)), true, AutoMine.c.I(var38_15), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), (char)var27_6);
        AutoMine.m = new ReflectionUtil98((char)var31_10, var32_11, (char)var33_12);
        AutoMine.k = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x46BD;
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
                throw new RuntimeException("su/catlean/AutoMine", exception);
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
            AutoMine.f[n11] = AutoMine.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoMine.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoMine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x152F;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoMine", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoMine.n[n11] = n12;
        }
        return n[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoMine.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoMine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoMine.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoMine.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

