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
import net.minecraft.block.Blocks;
import net.minecraft.block.PressurePlateBlock;
import net.minecraft.block.TripwireBlock;
import net.minecraft.block.TripwireHookBlock;
import net.minecraft.block.TurtleEggBlock;
import net.minecraft.entity.Entity;
import net.minecraft.state.property.Property;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.CollisionEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class Avoid
extends ModuleBase {
    @NotNull
    public static final Avoid C;
    static final /* synthetic */ KProperty[] l;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting s;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting q;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private Avoid(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6F1045841F32L;
        long cfr_ignored_0 = 0x3815E4A65CDC84CL ^ l10;
        super(l11, "avoid", CategoryRegistry.E(), null, 4, null);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x73F6D6DA614EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, l[0], (short)n11, n12);
    }

    private final boolean j(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x39BC194C4379L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)s.k((short)n12, this, l[1], (short)n13, n14);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1C7DB10618L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, l[WatermarkWidget], (short)n11, n12);
    }

    private final boolean h(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x413A710D2047L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n12, this, l[3], (short)n13, n14);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x37D90EC43E3CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, l[4], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x74D74CDEC2F7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, l[5], (short)n11, n12);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3E036F5A5AA0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, l[Avoid.c("w", (int)18639, (long)(0x5A5A67CA2C3A02E0L ^ l10))], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x52FB5D3980A7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, l[Avoid.c("w", (int)11303, (long)(0x71120D0583A73C04L ^ l10))], (short)n11, n12);
    }

    private final boolean r(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x51D44996C862L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, l[Avoid.c("w", (int)929, (long)(0x2E56C5EC430CDB4DL ^ l11))], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xA1CD4CE51L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, l[Avoid.c("w", (int)28729, (long)(0x2D9381EC85842EEAL ^ l10))], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void o(CollisionEvent var1Fixall) {
        block148: {
            block147: {
                block146: {
                    block145: {
                        block144: {
                            block143: {
                                block142: {
                                    block141: {
                                        block140: {
                                            block139: {
                                                block138: {
                                                    block137: {
                                                        block136: {
                                                            block135: {
                                                                block133: {
                                                                    block134: {
                                                                        block132: {
                                                                            block131: {
                                                                                block130: {
                                                                                    block128: {
                                                                                        block127: {
                                                                                            block126: {
                                                                                                block125: {
                                                                                                    block124: {
                                                                                                        block123: {
                                                                                                            block122: {
                                                                                                                block121: {
                                                                                                                    block120: {
                                                                                                                        block119: {
                                                                                                                            block118: {
                                                                                                                                block117: {
                                                                                                                                    block115: {
                                                                                                                                        block114: {
                                                                                                                                            block113: {
                                                                                                                                                block112: {
                                                                                                                                                    block111: {
                                                                                                                                                        block110: {
                                                                                                                                                            block109: {
                                                                                                                                                                block108: {
                                                                                                                                                                    block107: {
                                                                                                                                                                        block106: {
                                                                                                                                                                            EnumHolder135 = var2_2 = Avoid.b ^ 72714043496225L;
                                                                                                                                                                            Proxy = EnumHolder135 ^ 48679433631206L;
                                                                                                                                                                            var4_3 = (int)(Proxy >>> 48);
                                                                                                                                                                            var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                                            var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                            var7_6 = EnumHolder135 ^ 83965584879699L;
                                                                                                                                                                            var9_7 = EnumHolder135 ^ 86660844306268L;
                                                                                                                                                                            ShaderManager = EnumHolder135 ^ 80737780967045L;
                                                                                                                                                                            var11_8 = (int)(ShaderManager >>> 32);
                                                                                                                                                                            var12_9 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                                                                            var13_10 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                            var14_11 = EnumHolder135 ^ 78113329994688L;
                                                                                                                                                                            var16_12 = EnumHolder135 ^ 124031646589924L;
                                                                                                                                                                            var18_13 = EnumHolder135 ^ 124074078088109L;
                                                                                                                                                                            var20_14 = EnumHolder135 ^ 3457269826738L;
                                                                                                                                                                            Internal36 = EnumHolder135 ^ 54873886311867L;
                                                                                                                                                                            var22_15 = (int)(Internal36 >>> 32);
                                                                                                                                                                            var23_16 = (int)(Internal36 << 32 >>> 48);
                                                                                                                                                                            var24_17 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                                            var25_18 = EnumHolder135 ^ 37561614787931L;
                                                                                                                                                                            var27_19 = EnumHolder135 ^ 129549968064321L;
                                                                                                                                                                            var29_20 = EnumHolder135 ^ 4421389100811L;
                                                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 36311433719198L;
                                                                                                                                                                            var31_21 = ReflectionUtil156 >>> 16;
                                                                                                                                                                            var33_22 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                                            var35_23 = var1Fixall.getState();
                                                                                                                                                                            var34_24 = "[Ljava.lang.String;@6ed691fd";
                                                                                                                                                                            var36_25 = false;
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    EnumHolder136 = Mc.i((char)var4_3, var5_4, (short)var6_5).isChunkLoaded((int)Avoid.C.W(var27_19, (Entity)Mc.f(var7_6)).getX() >> 4, (int)Avoid.C.W(var27_19, (Entity)Mc.f(var7_6)).getZ() >> 4);
                                                                                                                                                                                    if (var34_24 == null) break block106;
                                                                                                                                                                                    if (EnumHolder136 != 0) break block107;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                EnumHolder136 = Avoid.C.K(var20_14);
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (var34_24 == null) break block108;
                                                                                                                                                                            if (EnumHolder136 == 0) break block107;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        EnumHolder136 = 1;
                                                                                                                                                                        break block108;
                                                                                                                                                                    }
                                                                                                                                                                    EnumHolder136 = 0;
                                                                                                                                                                }
                                                                                                                                                                var37_26 = EnumHolder136;
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        ItemUtil10 = var1Fixall.getPos().getY();
                                                                                                                                                                        if (var34_24 == null) break block109;
                                                                                                                                                                        if (ItemUtil10 >= Mc.i((char)var4_3, var5_4, (short)var6_5).getBottomY()) break block110;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                    ItemUtil10 = (int)Avoid.C.j(var11_8, (char)var12_9, var13_10);
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                if (var34_24 == null) break block111;
                                                                                                                                                                if (ItemUtil10 == 0) break block110;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v12) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            ItemUtil10 = 1;
                                                                                                                                                            break block111;
                                                                                                                                                        }
                                                                                                                                                        ItemUtil10 = 0;
                                                                                                                                                    }
                                                                                                                                                    var38_27 = ItemUtil10;
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v13 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.CACTUS);
                                                                                                                                                            if (var34_24 == null) break block112;
                                                                                                                                                            if (v13 == 0) break block113;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v14) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v13 = Avoid.C.p(var16_12);
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v15) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    if (var34_24 == null) break block114;
                                                                                                                                                    if (v13 == 0) break block113;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v16) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                v13 = 1;
                                                                                                                                                break block114;
                                                                                                                                            }
                                                                                                                                            v13 = 0;
                                                                                                                                        }
                                                                                                                                        var39_28 = v13;
                                                                                                                                        try {
                                                                                                                                            block116: {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v17 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.FIRE);
                                                                                                                                                            if (var34_24 == null) break block115;
                                                                                                                                                            if (v17 != 0) break block116;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v17 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.SOUL_FIRE);
                                                                                                                                                        if (var34_24 == null) break block115;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    if (v17 == 0) break block117;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v20) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v17 = Avoid.C.h(var22_15, (short)var23_16, var24_17);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v21) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (var34_24 == null) break block118;
                                                                                                                                        if (v17 == 0) break block117;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v22) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    v17 = 1;
                                                                                                                                    break block118;
                                                                                                                                }
                                                                                                                                v17 = 0;
                                                                                                                            }
                                                                                                                            var40_29 = v17;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v23 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.SWEET_BERRY_BUSH);
                                                                                                                                    if (var34_24 == null) break block119;
                                                                                                                                    if (v23 == 0) break block120;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v24) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                v23 = Avoid.C.U(var14_11);
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v25) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (var34_24 == null) break block121;
                                                                                                                            if (v23 == 0) break block120;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v26) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v23 = 1;
                                                                                                                        break block121;
                                                                                                                    }
                                                                                                                    v23 = 0;
                                                                                                                }
                                                                                                                var41_30 = v23;
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v27 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.POWDER_SNOW);
                                                                                                                        if (var34_24 == null) break block122;
                                                                                                                        if (v27 == 0) break block123;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v28) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    v27 = Avoid.C.I(var29_20);
                                                                                                                }
                                                                                                                catch (NumberFormatException v29) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                if (var34_24 == null) break block124;
                                                                                                                if (v27 == 0) break block123;
                                                                                                            }
                                                                                                            catch (NumberFormatException v30) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v27 = 1;
                                                                                                            break block124;
                                                                                                        }
                                                                                                        v27 = 0;
                                                                                                    }
                                                                                                    var42_31 = v27;
                                                                                                    try {
                                                                                                        try {
                                                                                                            v31 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.LAVA);
                                                                                                            if (var34_24 == null) break block125;
                                                                                                            if (v31 == 0) break block126;
                                                                                                        }
                                                                                                        catch (NumberFormatException v32) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v31 = Avoid.C.H(var9_7);
                                                                                                    }
                                                                                                    catch (NumberFormatException v33) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    if (var34_24 == null) break block127;
                                                                                                    if (v31 == 0) break block126;
                                                                                                }
                                                                                                catch (NumberFormatException v34) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v31 = 1;
                                                                                                break block127;
                                                                                            }
                                                                                            v31 = 0;
                                                                                        }
                                                                                        var43_32 = v31;
                                                                                        try {
                                                                                            block129: {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v35 = var35_23.getBlock() instanceof PressurePlateBlock;
                                                                                                                    if (var34_24 == null) break block128;
                                                                                                                    if (v35 != 0) break block129;
                                                                                                                }
                                                                                                                catch (NumberFormatException v36) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v35 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE);
                                                                                                                if (var34_24 == null) break block128;
                                                                                                            }
                                                                                                            catch (NumberFormatException v37) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            if (v35 != 0) break block129;
                                                                                                        }
                                                                                                        catch (NumberFormatException v38) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v35 = Intrinsics.areEqual(var35_23.getBlock(), Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE);
                                                                                                        if (var34_24 == null) break block128;
                                                                                                    }
                                                                                                    catch (NumberFormatException v39) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (v35 == 0) break block130;
                                                                                                }
                                                                                                catch (NumberFormatException v40) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            v35 = Avoid.C.r(var31_21, (char)var33_22);
                                                                                        }
                                                                                        catch (NumberFormatException v41) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (var34_24 == null) break block131;
                                                                                        if (v35 == 0) break block130;
                                                                                    }
                                                                                    catch (NumberFormatException v42) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v35 = 1;
                                                                                    break block131;
                                                                                }
                                                                                v35 = 0;
                                                                            }
                                                                            var44_33 = v35;
                                                                            try {
                                                                                try {
                                                                                    v43 = var35_23.getBlock() instanceof TripwireBlock;
                                                                                    if (var34_24 == null) break block132;
                                                                                    if (v43 == 0) break block133;
                                                                                }
                                                                                catch (NumberFormatException v44) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v43 = ((Boolean)var35_23.get((Property)TripwireHookBlock.ATTACHED)).booleanValue();
                                                                            }
                                                                            catch (NumberFormatException v45) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var34_24 == null) break block134;
                                                                                if (v43 == 0) break block133;
                                                                            }
                                                                            catch (NumberFormatException v46) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v43 = Avoid.C.L(var25_18);
                                                                        }
                                                                        catch (NumberFormatException v47) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (var34_24 == null) break block135;
                                                                        if (v43 == 0) break block133;
                                                                    }
                                                                    catch (NumberFormatException v48) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v43 = 1;
                                                                    break block135;
                                                                }
                                                                v43 = 0;
                                                            }
                                                            var45_34 = v43;
                                                            try {
                                                                try {
                                                                    v49 = var35_23.getBlock() instanceof TurtleEggBlock;
                                                                    if (var34_24 == null) break block136;
                                                                    if (v49 == 0) break block137;
                                                                }
                                                                catch (NumberFormatException v50) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v49 = Avoid.C.P(var18_13);
                                                            }
                                                            catch (NumberFormatException v51) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            if (var34_24 == null) break block138;
                                                            if (v49 == 0) break block137;
                                                        }
                                                        catch (NumberFormatException v52) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v49 = 1;
                                                        break block138;
                                                    }
                                                    v49 = 0;
                                                }
                                                var46_35 = v49;
                                                try {
                                                    v53 = var37_26;
                                                    if (var34_24 == null) break block139;
                                                    if (v53 == 0) {
                                                    }
                                                    ** GOTO lbl513
                                                }
                                                catch (NumberFormatException v54) {
                                                    throw new NumberFormatException();
                                                }
                                                v53 = var40_29;
                                            }
                                            try {
                                                if (var34_24 == null) break block140;
                                                if (v53 == 0) {
                                                }
                                                ** GOTO lbl513
                                            }
                                            catch (NumberFormatException v55) {
                                                throw new NumberFormatException();
                                            }
                                            v53 = var39_28;
                                        }
                                        try {
                                            if (var34_24 == null) break block141;
                                            if (v53 == 0) {
                                            }
                                            ** GOTO lbl513
                                        }
                                        catch (NumberFormatException v56) {
                                            throw new NumberFormatException();
                                        }
                                        v53 = var43_32;
                                    }
                                    try {
                                        if (var34_24 == null) break block142;
                                        if (v53 == 0) {
                                        }
                                        ** GOTO lbl513
                                    }
                                    catch (NumberFormatException v57) {
                                        throw new NumberFormatException();
                                    }
                                    v53 = var41_30;
                                }
                                try {
                                    if (var34_24 == null) break block143;
                                    if (v53 == 0) {
                                    }
                                    ** GOTO lbl513
                                }
                                catch (NumberFormatException v58) {
                                    throw new NumberFormatException();
                                }
                                v53 = var42_31;
                            }
                            try {
                                if (var34_24 == null) break block144;
                                if (v53 == 0) {
                                }
                                ** GOTO lbl513
                            }
                            catch (NumberFormatException v59) {
                                throw new NumberFormatException();
                            }
                            v53 = var44_33;
                        }
                        try {
                            if (var34_24 == null) break block145;
                            if (v53 == 0) {
                            }
                            ** GOTO lbl513
                        }
                        catch (NumberFormatException v60) {
                            throw new NumberFormatException();
                        }
                        v53 = var45_34;
                    }
                    try {
                        if (var34_24 == null) break block146;
                        if (v53 == 0) {
                        }
                        ** GOTO lbl513
                    }
                    catch (NumberFormatException v61) {
                        throw new NumberFormatException();
                    }
                    v53 = var38_27;
                }
                try {
                    if (var34_24 == null) break block147;
                    if (v53 == 0) {
                    }
                    ** GOTO lbl513
                }
                catch (NumberFormatException v62) {
                    throw new NumberFormatException();
                }
                v53 = var46_35;
            }
            try {
                if (v53 == 0) break block148;
lbl513:
                // 10 sources

                v63 = Blocks.DIRT.getDefaultState();
                464042738923926437L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v63, "defaultBlockState(...)");
                var1Fixall.setState(v63);
            }
            catch (NumberFormatException v64) {
                throw new NumberFormatException();
            }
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
                        Avoid.b = KeyCombiner.a(1046908473528795894L, 2916096695319085248L, MethodHandles.lookup().lookupClass()).a(248288375506491L);
                        EnumHolder135 = var20 = Avoid.b ^ 126811500580106L;
                        var22Fixall = EnumHolder135 ^ 73744890726610L;
                        var24_2 = EnumHolder135 ^ 82027298228548L;
                        Avoid.f = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[32];
                        var16_6 = 0;
                        var15_7 = "\u008c\u00cb\u00fc\u00a1\u00ce\u000b\u00db\u0087*>\u0000`\u001f\u00b0-a\u00bf\u0005{\u00e1r\u00a5Xt\u0089\u00fb!\u001d\u00dc\u0097\u0000sM\u00b5\u009d\u000b\u0086\u00abM^(\u00ee\u0017\u00cbCO\u00fc\u0091_\u0098\u00aa\tZ( H\u00ba|\u00ea\u0006\u000e\u00a7\u00b4h\u00b2[\u00c9*\u0089F\u008b\u00c7\u00ea\u00e5\u00fb\u00a8\u00dd\u0092\u009b\u001f_(\u00d5;\u00b4|\u0010\u0085y\u009a\u00f8\u00ac\t\u008bi%\u009b\u00bb\u00b9\u0019\u00c4\u00b4\u0003\u0011\u00e0t\u00f8\u00d5\u008d~C\u00b7\u0003\u0017!%(M\u00f8i\u0090\u00c5 1|\u00b1\u0014\r\f\u0014\u0087\u00f48\u00f6\u0013\u00db\u00d8\u0087\u00cc\f\u009f\u00efNLi5\u00e4\u008ccFP\u0082A\u009f\r \u00ef\u0002k\nm\u00ad9\u00d1\u00a0\u0097\u00da\u00b1\u0084\u00ac\u0086\u0016;\u00ddr\u00bf\u00c8\u000b\u0000{\u00be\u00d6dh\u00a5\u00981\u00f6\u0010\u00d8\u00ed\u001e\u00d5$R\u00cf\u0000\u0010\u0095\u00cf#sY\u00fa\u00e7 \u00cb\u00df:\u00c3L&\t\u00bfg\r\u0094\u00c6\u00d5;\u00c0\u00deHv\u008cT\u0083\u00e8\u009a1#}\u0003\u00fat\u00f3t\u00c7\u0010\u00a1\u0015\u008a\u00b0\"J\u00b1O'\u0084\u0080O\u008c\u0018\u00d4\u0007\u0010!\u001d\f\u001a%\u00e9\fr\u0084\u0013yf\u00d9\u0089\u00d2v \u00c9^@Bb\u0085c\u00c3\u00f2NB\u00dea\u00b2i@;\u00dc\r\u008b)bG\u00c1l\u0085\u0082\u0088\u001de\u00b2\u00bd d\u00b0H\u009fo\u00cbTu\u000ewN_\u0012\u00fc\u00a6\u00b9B\u00dd\u00d8\u00c5\u00de+\u0084\u00d3?\u00fac\u00c8\u00a1\u0016u\u0099\u0018N9\u00c5@\u0088\u00a4\u00e9(\u008fR\u008e;W\u0099\\:\u00cf\u00fa|\u00b9\u00d5r\u00a3\u0017\u0018\u00ed\u00a2s\u00ee9-\u00ec\u00d1$\u000fw\u008aa\u000b\u001f\"\u0004}\u00e6\u001b@\u00b6\u00deQ\u0018\u009cA]\u00159\u00da\u001f\u00d4\u0086\u00a3@\u00c0\u0083\u0018R\u000es\u00ae\u00e0\u00fd\u00d5\u00cb`\u008a \u00b6\u00a0l\u00df=\u00ad9\u00bf\u00bf\u00b4\u00f6\u00b7:\u00ac\u00ebyp\u00b9\u00a9\u00b6\u001e\u0006w.\u0092i\u00ff\u00fbq*/P\u0018\u00d4\u00ad\u00b9\r\u00b9]\u0083-.d\u00b9\u00d5\u00b4K\u0013\u00eej\u00a6(E\u00ab\u0096\u0017;\u0010it\u00c7Kc\u00b1\u00c5\u00ce4\u00cd\u00ef\u00d6\u00cf0\u00eac\u0010Cj\u00da+\u00ed\u0089\u00a5\u00aa\u0089\u00f9}\u0096\u00ce\u0094.\u0099\u0010\u009cs\u000e6\u001a\u0017\u00e9\u0002\u00d0\u00f5_\u00e3\n \u0005\u00f1\u0018\u00a1s\u000e\u00dbpz\u00c68'{\u00e6\u0098\u00bb\u00beju4\u00ca\u0003\u001a\u00ef\u00bd\u00df\u008b\u0018\u009d\u0013 \u0092\u00d5\u00ceD\u00f8\u00e7c\n\u00d1\u009f\u00c5\u00ba[\u008a\u00f5\u00da\u00d9\u00ff\u000e\u008a, \u0090_\u00bc\u00d5\u0082~\u00db\u00e1\u00a07r[\u009f\u00f7\u00ce\u00c6\u0007B\u0087\u00a5tu(\u0080\u00c6\u00ecO7\u00ee\u00b8\u0082#(XQ\u00b1J\u0090w\u00f1\u00d6\u00d8\u00de\u008e5\u00b2\u00d9\u00ad\u000b\u00be\u00a9>\u00ce\u00d4G\u00df\u00881\u00c2\u008aP\u0080\u00c4\u00e1E`D\u00f0\u0005\u00c0\u00ea\u00f7w \u00cc\u0011!4\u00d9\u00f5m\u001co|Pf-\u00d7\u00fc\u00ac\u0003|E\u008a\u00ea\u00f9KfF\u00beD;}\u00e7s= \u008eD\u00cd\u0006\u0094<\u00d7\u0006\\\u00cf|\u00f6~\u0011Y\u0002ae\u0005\u00b6\u0098\u00a3\u00b6\u000f&\u00d4\u00da\u00f2\u008e@\u00b4\u0092\u0018x\u00d7\u00e7\u00d3GT_\u0003nyx\u00c3\u00c30\u00ba\u000b\u00c1\u001c\ItemScroller\u0092\u00ff\u0095\u001e\u0010I\u00f2\u00e9YA\u0086\u00de3\u00cdU\\J\u00bc\b\u00ac\u0089 ]131V\u00b9\u00ce\u00b3\u0099\\\u009b\u00f4\u00c3e;G\u001f\u009d\u00ef\u0088\u00f5-\u00f2?\u000b\u0000\u00f1\u009f\u00e9\u00a4D\u00be\u0018Y\u00feyN\u00e6\u00a3\u0086Nw\u00cb:\u008e8@T\u00b5L\u00be\u00aeV\r\u00ba\u00d5Y\u0010\u00d6t\u00f6ix<\u00ae\u0096\u00d1+\u0086-\u00c2\u009c\u00db\\";
                        var17_8 = "\u008c\u00cb\u00fc\u00a1\u00ce\u000b\u00db\u0087*>\u0000`\u001f\u00b0-a\u00bf\u0005{\u00e1r\u00a5Xt\u0089\u00fb!\u001d\u00dc\u0097\u0000sM\u00b5\u009d\u000b\u0086\u00abM^(\u00ee\u0017\u00cbCO\u00fc\u0091_\u0098\u00aa\tZ( H\u00ba|\u00ea\u0006\u000e\u00a7\u00b4h\u00b2[\u00c9*\u0089F\u008b\u00c7\u00ea\u00e5\u00fb\u00a8\u00dd\u0092\u009b\u001f_(\u00d5;\u00b4|\u0010\u0085y\u009a\u00f8\u00ac\t\u008bi%\u009b\u00bb\u00b9\u0019\u00c4\u00b4\u0003\u0011\u00e0t\u00f8\u00d5\u008d~C\u00b7\u0003\u0017!%(M\u00f8i\u0090\u00c5 1|\u00b1\u0014\r\f\u0014\u0087\u00f48\u00f6\u0013\u00db\u00d8\u0087\u00cc\f\u009f\u00efNLi5\u00e4\u008ccFP\u0082A\u009f\r \u00ef\u0002k\nm\u00ad9\u00d1\u00a0\u0097\u00da\u00b1\u0084\u00ac\u0086\u0016;\u00ddr\u00bf\u00c8\u000b\u0000{\u00be\u00d6dh\u00a5\u00981\u00f6\u0010\u00d8\u00ed\u001e\u00d5$R\u00cf\u0000\u0010\u0095\u00cf#sY\u00fa\u00e7 \u00cb\u00df:\u00c3L&\t\u00bfg\r\u0094\u00c6\u00d5;\u00c0\u00deHv\u008cT\u0083\u00e8\u009a1#}\u0003\u00fat\u00f3t\u00c7\u0010\u00a1\u0015\u008a\u00b0\"J\u00b1O'\u0084\u0080O\u008c\u0018\u00d4\u0007\u0010!\u001d\f\u001a%\u00e9\fr\u0084\u0013yf\u00d9\u0089\u00d2v \u00c9^@Bb\u0085c\u00c3\u00f2NB\u00dea\u00b2i@;\u00dc\r\u008b)bG\u00c1l\u0085\u0082\u0088\u001de\u00b2\u00bd d\u00b0H\u009fo\u00cbTu\u000ewN_\u0012\u00fc\u00a6\u00b9B\u00dd\u00d8\u00c5\u00de+\u0084\u00d3?\u00fac\u00c8\u00a1\u0016u\u0099\u0018N9\u00c5@\u0088\u00a4\u00e9(\u008fR\u008e;W\u0099\\:\u00cf\u00fa|\u00b9\u00d5r\u00a3\u0017\u0018\u00ed\u00a2s\u00ee9-\u00ec\u00d1$\u000fw\u008aa\u000b\u001f\"\u0004}\u00e6\u001b@\u00b6\u00deQ\u0018\u009cA]\u00159\u00da\u001f\u00d4\u0086\u00a3@\u00c0\u0083\u0018R\u000es\u00ae\u00e0\u00fd\u00d5\u00cb`\u008a \u00b6\u00a0l\u00df=\u00ad9\u00bf\u00bf\u00b4\u00f6\u00b7:\u00ac\u00ebyp\u00b9\u00a9\u00b6\u001e\u0006w.\u0092i\u00ff\u00fbq*/P\u0018\u00d4\u00ad\u00b9\r\u00b9]\u0083-.d\u00b9\u00d5\u00b4K\u0013\u00eej\u00a6(E\u00ab\u0096\u0017;\u0010it\u00c7Kc\u00b1\u00c5\u00ce4\u00cd\u00ef\u00d6\u00cf0\u00eac\u0010Cj\u00da+\u00ed\u0089\u00a5\u00aa\u0089\u00f9}\u0096\u00ce\u0094.\u0099\u0010\u009cs\u000e6\u001a\u0017\u00e9\u0002\u00d0\u00f5_\u00e3\n \u0005\u00f1\u0018\u00a1s\u000e\u00dbpz\u00c68'{\u00e6\u0098\u00bb\u00beju4\u00ca\u0003\u001a\u00ef\u00bd\u00df\u008b\u0018\u009d\u0013 \u0092\u00d5\u00ceD\u00f8\u00e7c\n\u00d1\u009f\u00c5\u00ba[\u008a\u00f5\u00da\u00d9\u00ff\u000e\u008a, \u0090_\u00bc\u00d5\u0082~\u00db\u00e1\u00a07r[\u009f\u00f7\u00ce\u00c6\u0007B\u0087\u00a5tu(\u0080\u00c6\u00ecO7\u00ee\u00b8\u0082#(XQ\u00b1J\u0090w\u00f1\u00d6\u00d8\u00de\u008e5\u00b2\u00d9\u00ad\u000b\u00be\u00a9>\u00ce\u00d4G\u00df\u00881\u00c2\u008aP\u0080\u00c4\u00e1E`D\u00f0\u0005\u00c0\u00ea\u00f7w \u00cc\u0011!4\u00d9\u00f5m\u001co|Pf-\u00d7\u00fc\u00ac\u0003|E\u008a\u00ea\u00f9KfF\u00beD;}\u00e7s= \u008eD\u00cd\u0006\u0094<\u00d7\u0006\\\u00cf|\u00f6~\u0011Y\u0002ae\u0005\u00b6\u0098\u00a3\u00b6\u000f&\u00d4\u00da\u00f2\u008e@\u00b4\u0092\u0018x\u00d7\u00e7\u00d3GT_\u0003nyx\u00c3\u00c30\u00ba\u000b\u00c1\u001c\ItemScroller\u0092\u00ff\u0095\u001e\u0010I\u00f2\u00e9YA\u0086\u00de3\u00cdU\\J\u00bc\b\u00ac\u0089 ]131V\u00b9\u00ce\u00b3\u0099\\\u009b\u00f4\u00c3e;G\u001f\u009d\u00ef\u0088\u00f5-\u00f2?\u000b\u0000\u00f1\u009f\u00e9\u00a4D\u00be\u0018Y\u00feyN\u00e6\u00a3\u0086Nw\u00cb:\u008e8@T\u00b5L\u00be\u00aeV\r\u00ba\u00d5Y\u0010\u00d6t\u00f6ix<\u00ae\u0096\u00d1+\u0086-\u00c2\u009c\u00db\\".length();
                        var14_9 = 40;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = Avoid.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "6\u00d2\u00b7\u00a3\u00d5\u00d9\u00e5\u00bc\u009az\u0002|\u00fc\u00af\u0099\u00a1\u00101\u001bG\u00ac\u00e0nj\u0082R|\u0094\u00c9\u0099\u00f4w\u00ea";
                            var17_8 = "6\u00d2\u00b7\u00a3\u00d5\u00d9\u00e5\u00bc\u009az\u0002|\u00fc\u00af\u0099\u00a1\u00101\u001bG\u00ac\u00e0nj\u0082R|\u0094\u00c9\u0099\u00f4w\u00ea".length();
                            var14_9 = 16;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = Avoid.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                Avoid.d = var18_5;
                Avoid.e = new String[32];
                Avoid.k = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[11];
                var3_15 = 0;
                var4_16 = "\b\u00be\u00f9\u0006d\u00e1\u00ce\u00d5*M0;cE\u00df\u00b8|\u00d1,\u00cf\u0085\u009c\u00c5\u00ad\u00ee@\u00b7\u00976\u001e\u00fb1\f\u0018x\u001f\u00ed\u001c\\\u00a7\u00ac\u00ff\u0084\u00d8\u0010D\u0002\u00b00\u00c9\u009f\u00c0\u00e2A\u00e2\"\u00f7\u001bX\u00c2\u001f\u00ca.z\u0010*\u00e8\u009e\u00a7\u007f\u0003a";
                var5_17 = "\b\u00be\u00f9\u0006d\u00e1\u00ce\u00d5*M0;cE\u00df\u00b8|\u00d1,\u00cf\u0085\u009c\u00c5\u00ad\u00ee@\u00b7\u00976\u001e\u00fb1\f\u0018x\u001f\u00ed\u001c\\\u00a7\u00ac\u00ff\u0084\u00d8\u0010D\u0002\u00b00\u00c9\u009f\u00c0\u00e2A\u00e2\"\u00f7\u001bX\u00c2\u001f\u00ca.z\u0010*\u00e8\u009e\u00a7\u007f\u0003a".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00a9\u0093i\u00ea\u00d1\u00c6\u00968\u00d7\u0005z\u0005\u00a5\u00c2\u00ba\u00cd";
                    var5_17 = "\u00a9\u0093i\u00ea\u00d1\u00c6\u00968\u00d7\u0005z\u0005\u00a5\u00c2\u00ba\u00cd".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        Avoid.g = var6_14;
        Avoid.i = new Integer[11];
        5487517850674097194L ^ var20;
        var26_22 = new KProperty[10];
        5170956309173763892L ^ var20;
        3977632347879670231L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "unloaded", "getUnloaded()Z", 0));
        3043303056776793112L ^ var20;
        3174435796476525174L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "voidAir", "getVoidAir()Z", 0));
        8587598040342155240L ^ var20;
        3000222304317817257L ^ var20;
        var26_22[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "cactus", "getCactus()Z", 0));
        7953823151985597343L ^ var20;
        5984858226327803121L ^ var20;
        var26_22[3] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "fire", "getFire()Z", 0));
        4671888555358194580L ^ var20;
        1625334131767312002L ^ var20;
        var26_22[4] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "berryBush", "getBerryBush()Z", 0));
        2394123293800710861L ^ var20;
        1713357925140436921L ^ var20;
        var26_22[5] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "powderSnow", "getPowderSnow()Z", 0));
        1471443425582008223L ^ var20;
        5901899747159404022L ^ var20;
        3634573246521802572L ^ var20;
        var26_22[6] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "lava", "getLava()Z", 0));
        1662022021668058688L ^ var20;
        3296276033926990158L ^ var20;
        4532780571330705169L ^ var20;
        var26_22[7] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "trapString", "getTrapString()Z", 0));
        5345675742556233889L ^ var20;
        7953682750608537596L ^ var20;
        7046362950202552976L ^ var20;
        var26_22[8] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "plate", "getPlate()Z", 0));
        7643241840669242296L ^ var20;
        5526481315018353925L ^ var20;
        1788908153250276352L ^ var20;
        var26_22[9] = Reflection.property1(new PropertyReference1Impl(Avoid.class, "turtleEggs", "getTurtleEggs()Z", 0));
        Avoid.l = var26_22;
        Avoid.C = new Avoid(var24_2);
        8139845389314724537L ^ var20;
        7423214774706555620L ^ var20;
        Avoid.w = SettingFactory.R(Avoid.C, "unloaded", false, null, null, 12, var22Fixall, null);
        1933077842863411352L ^ var20;
        228521695662034658L ^ var20;
        Avoid.s = SettingFactory.R(Avoid.C, "void-air", false, null, null, 12, var22Fixall, null);
        4855098152547433664L ^ var20;
        228521695662034658L ^ var20;
        Avoid.Q = SettingFactory.R(Avoid.C, "cactus", false, null, null, 12, var22Fixall, null);
        4942800758357218305L ^ var20;
        228521695662034658L ^ var20;
        Avoid.T = SettingFactory.R(Avoid.C, "fire", false, null, null, 12, var22Fixall, null);
        888432366784764136L ^ var20;
        228521695662034658L ^ var20;
        Avoid.r = SettingFactory.R(Avoid.C, "berry-bush", false, null, null, 12, var22Fixall, null);
        1128807870945278904L ^ var20;
        228521695662034658L ^ var20;
        Avoid.X = SettingFactory.R(Avoid.C, "powder-snow", false, null, null, 12, var22Fixall, null);
        915459863091749846L ^ var20;
        228521695662034658L ^ var20;
        Avoid.c = SettingFactory.R(Avoid.C, "lava", false, null, null, 12, var22Fixall, null);
        5554754071339748059L ^ var20;
        228521695662034658L ^ var20;
        Avoid.n = SettingFactory.R(Avoid.C, "trap-string", false, null, null, 12, var22Fixall, null);
        5179998080435276093L ^ var20;
        228521695662034658L ^ var20;
        Avoid.N = SettingFactory.R(Avoid.C, "plate", false, null, null, 12, var22Fixall, null);
        6023417504453470052L ^ var20;
        228521695662034658L ^ var20;
        Avoid.q = SettingFactory.R(Avoid.C, "turtle-eggs", false, null, null, 12, var22Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x72EA;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/Avoid", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            Avoid.e[n11] = Avoid.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Avoid.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Avoid" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x625B;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/Avoid", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Avoid.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Avoid.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Avoid" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Avoid.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Avoid.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

