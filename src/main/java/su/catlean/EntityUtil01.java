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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EnumHolder77;
import su.catlean.KeyCombiner;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil27;

public final class EntityUtil01 {
    @NotNull
    public static final EntityUtil01 V;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private EntityUtil01() {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void U(@NotNull EnumHolder77 mode, @NotNull Color fillColor, int a, short a, @NotNull Color lineColor, short a, int vDistance, int hDistance) {
        block70: {
            block65: {
                block66: {
                    block62: {
                        block63: {
                            block61: {
                                EnumHolder135 = var9_9 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ EntityUtil01.a;
                                Proxy = EnumHolder135 ^ 49616954371426L;
                                var11_10 = (int)(Proxy >>> 48);
                                var12_11 = (int)(Proxy << 16 >>> 32);
                                var13_12 = (int)(Proxy << 48 >>> 48);
                                var14_13 = EnumHolder135 ^ 84918121392343L;
                                ShaderManager = EnumHolder135 ^ 122771649107972L;
                                var16_14 = (int)(ShaderManager >>> 48);
                                var17_15 = (int)(ShaderManager << 16 >>> 48);
                                var18_16 = (int)(ShaderManager << 32 >>> 32);
                                var19_17 = EnumHolder135 ^ 128697988460035L;
                                var21_18 = EnumHolder135 ^ 42400681722000L;
                                var23_19 = EnumHolder135 ^ 23273206570700L;
                                Internal36 = ReflectionInterop.a("A", (long)-1488050342143874427L, (long)var9_9);
                                Intrinsics.checkNotNullParameter((Object)mode, (String)EntityUtil01.a("h", (int)26245, (long)(6951104307525205326L ^ var9_9)));
                                Intrinsics.checkNotNullParameter(fillColor, (String)EntityUtil01.a("h", (int)23028, (long)(5483275439018377778L ^ var9_9)));
                                Intrinsics.checkNotNullParameter(lineColor, (String)EntityUtil01.a("h", (int)24251, (long)(7304956443303609722L ^ var9_9)));
                                var25_20 = Internal36;
                                try {
                                    block60: {
                                        try {
                                            try {
                                                ReflectionUtil156 = Mc.H((short)var16_14, (short)var17_15, var18_16).getCameraEntity();
                                                if (var25_20 == null) ** GOTO lbl48
                                                EnumHolder136 = ReflectionUtil156;
                                                if (ReflectionUtil156 != null) {
                                                }
                                                break block60;
                                            }
                                            catch (NumberFormatException EnumHolder137) {
                                                throw new NumberFormatException();
                                            }
                                            if ((EnumHolder136 = EntityUtil03.R(var21_18, EnumHolder136)) != null) break block61;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil156 = (Entity)Mc.f(var14_13);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
lbl48:
                                // WatermarkWidget sources

                                EnumHolder136 = EntityUtil03.R(var21_18, ReflectionUtil156);
                            }
                            var26_21 = EnumHolder136;
                            ItemUtil10 = Mc.i((char)var11_10, var12_11, (short)var13_12).getEntities();
                            Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)EntityUtil01.a("h", (int)31181, (long)(3006478114562155029L ^ var9_9)));
                            var27_22 = ItemUtil10;
                            var28_23 = 0;
                            var29_24 = var27_22;
                            var30_25 = new ArrayList<E>();
                            var31_26 = false;
                            var32_28 = var29_24.iterator();
                            while (var32_28.hasNext()) {
                                block64: {
                                    var33_30 = var32_28.next();
                                    try {
                                        try {
                                            if (a >= 0) break block62;
                                            v10 = var33_30 instanceof EndCrystalEntity;
                                            if (var25_20 == null) break block63;
                                            if (var25_20 == null) break block64;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        if (!v10) continue;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                    var30_25.add(var33_30);
                                }
                                if (var25_20 != null) continue;
                                break;
                            }
                            var27_22 = (List)var30_25;
                            var28_23 = 0;
                            var29_24 = var27_22;
                            var30_25 = new ArrayList<E>();
                            if (a < 0) break block62;
                            v10 = false;
                        }
                        var31_26 = v10;
                    }
                    var32_28 = var29_24.iterator();
                    while (var32_28.hasNext()) {
                        block69: {
                            block68: {
                                block67: {
                                    var33_30 = var32_28.next();
                                    var34_31 = (EndCrystalEntity)var33_30;
                                    var35_32 = false;
                                    try {
                                        try {
                                            try {
                                                if (a < 0) break block65;
                                                cfr_temp_0 = Math.hypot(var26_21.x - var34_31.getX(), var26_21.z - var34_31.getZ()) - (double)hDistance;
                                                v13 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var25_20 == null) break block66;
                                                v14 = var25_20;
                                                if (a <= 0) {
                                                    if (v14 == null) break block67;
                                                }
                                                ** GOTO lbl131
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                            if (v13 >= 0) break block68;
                                        }
                                        catch (NumberFormatException v16) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_tempFixall = Math.abs(var26_21.y - var34_31.getY()) - (double)vDistance;
                                        v17 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    v14 = var25_20;
lbl131:
                                    // WatermarkWidget sources

                                    if (v14 == null) break block69;
                                    if (v17 >= 0) break block68;
                                }
                                catch (NumberFormatException v19) {
                                    throw new NumberFormatException();
                                }
                                v17 = true;
                                break block69;
                            }
                            v17 = false;
                        }
                        if (!v17) continue;
                        var30_25.add(var33_30);
                        if (var25_20 != null) continue;
                        break;
                    }
                    var27_22 = (List)var30_25;
                    if (a > 0) break block65;
                    v13 = 0;
                }
                var28_23 = v13;
            }
            block38: for (Collection<T> var30_25 : var27_22) lbl-1000:
            // WatermarkWidget sources

            {
                while (true) {
                    block75: {
                        block74: {
                            block72: {
                                block73: {
                                    block71: {
                                        var31_27 = (EndCrystalEntity)var30_25;
                                        var32_29 = false;
                                        try {
                                            try {
                                                try {
                                                    if (a <= 0 || var25_20 == null) break block70;
                                                    v20 = mode;
                                                    v21 = EnumHolder77.BOTH;
                                                    v22 = var25_20;
                                                    if (a <= 0) {
                                                        if (v22 == null) break block71;
                                                    }
                                                    ** GOTO lbl193
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v20 != v21) {
                                                }
                                                ** GOTO lbl202
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            v20 = mode;
                                            v21 = EnumHolder77.FILL;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            v22 = var25_20;
lbl193:
                                            // WatermarkWidget sources

                                            if (a >= 0) {
                                                if (v22 == null) break block72;
                                                if (v20 != v21) break block73;
                                            }
                                            ** GOTO lbl219
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
lbl202:
                                        // WatermarkWidget sources

                                        v27 = var31_27.getBoundingBox();
                                        Intrinsics.checkNotNullExpressionValue(v27, (String)EntityUtil01.a("h", (int)32100, (long)(402992280907163307L ^ var9_9)));
                                        ProjectionUtil.Y(ProjectionUtil.A, v27, fillColor, null, 4, null, var19_17);
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v20 = mode;
                                v21 = EnumHolder77.BOTH;
                            }
                            try {
                                try {
                                    if (a >= 0) break block74;
                                    v22 = var25_20;
lbl219:
                                    // WatermarkWidget sources

                                    if (v22 == null) break block74;
                                    if (v20 != v21) {
                                    }
                                    ** GOTO lbl237
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                v20 = mode;
                                v21 = EnumHolder77.OUTLINE;
                            }
                            catch (NumberFormatException v30) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (v20 != v21) break block75;
lbl237:
                            // WatermarkWidget sources

                            v31 = var31_27.getBoundingBox();
                            Intrinsics.checkNotNullExpressionValue(v31, (String)EntityUtil01.a("h", (int)32100, (long)(402992280907163307L ^ var9_9)));
                            ProjectionUtil.B(ProjectionUtil.A, v31, lineColor, null, 4, null, var23_19);
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                    }
                    if (var25_20 != null) continue block38;
                    break;
                }
                break;
            }
            ** while (a > 0)
        }
        try {
            if (a <= 0 && ReflectionInterop.a("A", (long)-1510178198468366752L, (long)var9_9) == null) {
                ReflectionInterop.a("A", "ubxzqb", (long)-1508734459866227818L, (long)var9_9);
            }
        }
        catch (NumberFormatException v33) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void S(@NotNull EnumHolder77 mode, @NotNull Color fillColor, @NotNull Color lineColor, @NotNull Color friendFillColor, @NotNull Color friendLineColor, int vDistance, int hDistance, @NotNull Color sFillColor, long a, @NotNull Color sLineColor, @NotNull Color sFriendFillColor, @NotNull Color sFriendLineColor) {
        block75: {
            block67: {
                block68: {
                    block66: {
                        EnumHolder135 = a = EntityUtil01.a ^ a;
                        Proxy = EnumHolder135 ^ 133653221392594L;
                        var14_13 = (int)(Proxy >>> 48);
                        var15_14 = (int)(Proxy << 16 >>> 32);
                        var16_15 = (int)(Proxy << 48 >>> 48);
                        var17_16 = EnumHolder135 ^ 132464944056435L;
                        var19_17 = EnumHolder135 ^ 28128853198183L;
                        ShaderManager = EnumHolder135 ^ 125319060358833L;
                        var21_18 = (int)(ShaderManager >>> 32);
                        var22_19 = (int)(ShaderManager << 32 >>> 48);
                        var23_20 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 64904617850292L;
                        var24_21 = (int)(Internal36 >>> 48);
                        var25_22 = (int)(Internal36 << 16 >>> 48);
                        var26_23 = (int)(Internal36 << 32 >>> 32);
                        var27_24 = EnumHolder135 ^ 125614466723104L;
                        ReflectionUtil156 = EnumHolder135 ^ 44123379405386L;
                        var29_25 = (int)(ReflectionUtil156 >>> 32);
                        var30_26 = (int)(ReflectionUtil156 << 32 >>> 48);
                        var31_27 = (int)(ReflectionUtil156 << 48 >>> 48);
                        var32_28 = EnumHolder135 ^ 66056436356638L;
                        EnumHolder136 = ReflectionInterop.a("A", (long)-8725382640147511499L, (long)a);
                        Intrinsics.checkNotNullParameter((Object)mode, (String)EntityUtil01.a("h", (int)12292, (long)(5775767802276873849L ^ a)));
                        Intrinsics.checkNotNullParameter(fillColor, (String)EntityUtil01.a("h", (int)30193, (long)(8163892883080332175L ^ a)));
                        Intrinsics.checkNotNullParameter(lineColor, (String)EntityUtil01.a("h", (int)32655, (long)(3241267799575153125L ^ a)));
                        Intrinsics.checkNotNullParameter(friendFillColor, (String)EntityUtil01.a("h", (int)32421, (long)(8067235615406573785L ^ a)));
                        Intrinsics.checkNotNullParameter(friendLineColor, (String)EntityUtil01.a("h", (int)21316, (long)(1607541058736317748L ^ a)));
                        Intrinsics.checkNotNullParameter(sFillColor, (String)EntityUtil01.a("h", (int)16958, (long)(5105447919677895757L ^ a)));
                        Intrinsics.checkNotNullParameter(sLineColor, (String)EntityUtil01.a("h", (int)32409, (long)(3647262418157979873L ^ a)));
                        var37_29 = EnumHolder136;
                        try {
                            block65: {
                                try {
                                    try {
                                        Intrinsics.checkNotNullParameter(sFriendFillColor, (String)EntityUtil01.a("h", (int)25833, (long)(6278536559968866973L ^ a)));
                                        Intrinsics.checkNotNullParameter(sFriendLineColor, (String)EntityUtil01.a("h", (int)17726, (long)(7718568885770449739L ^ a)));
                                        EnumHolder137 = Mc.H((short)var24_21, (short)var25_22, var26_23).getCameraEntity();
                                        if (var37_29 == null) ** GOTO lbl64
                                        ReflectionUtil157 = EnumHolder137;
                                        if (EnumHolder137 != null) {
                                        }
                                        break block65;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                    if ((ReflectionUtil157 = EntityUtil03.R(var27_24, ReflectionUtil157)) != null) break block66;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder137 = (Entity)Mc.f(var19_17);
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
lbl64:
                        // WatermarkWidget sources

                        ReflectionUtil157 = EntityUtil03.R(var27_24, EnumHolder137);
                    }
                    var38_30 = ReflectionUtil157;
                    v11 = Mc.i((char)var14_13, var15_14, (short)var16_15).getEntities();
                    Intrinsics.checkNotNullExpressionValue(v11, (String)EntityUtil01.a("h", (int)25722, (long)(5608135856887648776L ^ a)));
                    var39_31 = v11;
                    var40_32 = false;
                    var41_33 = var39_31;
                    var42_34 = new ArrayList<E>();
                    var43_35 = false;
                    var44_37 = var41_33.iterator();
                    while (var44_37.hasNext()) {
                        block74: {
                            block70: {
                                block73: {
                                    block71: {
                                        block69: {
                                            var45_39 /* !! */  = var44_37.next();
                                            var46_40 = (Entity)var45_39 /* !! */ ;
                                            var47_41 = false;
                                            try {
                                                try {
                                                    try {
                                                        if (a < 0L) break block67;
                                                        v12 = var46_40 instanceof PlayerEntity;
                                                        if (var37_29 == null) break block68;
                                                        v13 = var37_29;
                                                        if (a >= 0L) {
                                                            if (v13 == null) break block69;
                                                        }
                                                        ** GOTO lbl111
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!v12) break block70;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                v16 = Intrinsics.areEqual(var46_40, Mc.f(var19_17));
                                            }
                                            catch (NumberFormatException v17) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            block72: {
                                                try {
                                                    try {
                                                        v13 = var37_29;
lbl111:
                                                        // WatermarkWidget sources

                                                        if (a > 0L) {
                                                            if (v13 == null) break block71;
                                                            if (v16 == 0) break block72;
                                                        }
                                                        ** GOTO lbl137
                                                    }
                                                    catch (NumberFormatException v18) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (Mc.H((short)((short)var24_21), (short)((short)var25_22), (int)var26_23).options.getPerspective() == Perspective.FIRST_PERSON) break block70;
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v16 = (cfr_temp_0 = Math.hypot(var38_30.x - ((PlayerEntity)var46_40).getX(), var38_30.z - ((PlayerEntity)var46_40).getZ()) - (double)hDistance) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            v13 = var37_29;
lbl137:
                                            // WatermarkWidget sources

                                            if (a > 0L) {
                                                if (v13 == null) break block73;
                                                if (v16 >= 0) break block70;
                                            }
                                            ** GOTO lbl156
                                        }
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_tempFixall = Math.abs(var38_30.y - ((PlayerEntity)var46_40).getY()) - (double)vDistance;
                                        v16 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    v13 = var37_29;
lbl156:
                                    // WatermarkWidget sources

                                    if (v13 == null) break block74;
                                    if (v16 >= 0) break block70;
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                                v16 = 1;
                                break block74;
                            }
                            v16 = 0;
                        }
                        if (v16 == 0) continue;
                        var42_34.add(var45_39 /* !! */ );
                        if (var37_29 != null) continue;
                        break;
                    }
                    var39_31 = (List)var42_34;
                    if (a <= 0L) break block67;
                    v12 = false;
                }
                var40_32 = v12;
            }
            block49: for (Collection<T> var42_34 : var39_31) lbl-1000:
            // WatermarkWidget sources

            {
                while (true) {
                    block82: {
                        block84: {
                            block83: {
                                block81: {
                                    block77: {
                                        block78: {
                                            block80: {
                                                block79: {
                                                    block76: {
                                                        var43_36 = (Entity)var42_34;
                                                        var44_38 = false;
                                                        v24 = var43_36.getBoundingBox();
                                                        Intrinsics.checkNotNullExpressionValue(v24, (String)EntityUtil01.a("h", (int)11477, (long)(6420058125493902014L ^ a)));
                                                        var45_39 /* !! */  = v24;
                                                        v25 = Mc.H((short)((short)var24_21), (short)((short)var25_22), (int)var26_23).getEntityRenderDispatcher().camera;
                                                        Intrinsics.checkNotNull(v25);
                                                        Intrinsics.checkNotNullExpressionValue(v25.getCameraPos(), (String)EntityUtil01.a("h", (int)3703, (long)(4376815615146145792L ^ a)));
                                                        Intrinsics.checkNotNull(var43_36, (String)EntityUtil01.a("h", (int)10103, (long)(6695771045545840909L ^ a)));
                                                        Intrinsics.checkNotNullExpressionValue(ProjectionUtil.r(var21_18, ProjectionUtil.A, (PlayerEntity)var43_36, 0.0f, (char)var22_19, WatermarkWidget, var23_20, null).add(var46_40.x, var46_40.y, var46_40.z), (String)EntityUtil01.a("h", (int)7303, (long)(6596755476109634286L ^ a)));
                                                        Intrinsics.checkNotNullExpressionValue(var47_42.add(-var45_39 /* !! */ .getLengthX() / WatermarkWidget.0, 0.0, -var45_39 /* !! */ .getLengthZ() / WatermarkWidget.0), (String)EntityUtil01.a("h", (int)2979, (long)(2342677689849331162L ^ a)));
                                                        Intrinsics.checkNotNullExpressionValue(var47_42.add(var45_39 /* !! */ .getLengthX() / WatermarkWidget.0, var45_39 /* !! */ .getLengthY(), var45_39 /* !! */ .getLengthZ() / WatermarkWidget.0), (String)EntityUtil01.a("h", (int)2979, (long)(2342677689849331162L ^ a)));
                                                        var45_39 /* !! */  = new Box(var48_46, var49_47);
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var37_29 == null) break block75;
                                                                    v26 = mode;
                                                                    v27 = EnumHolder77.BOTH;
                                                                    v28 = var37_29;
                                                                    if (a > 0L) {
                                                                        if (v28 == null) break block76;
                                                                    }
                                                                    ** GOTO lbl230
                                                                }
                                                                catch (NumberFormatException v29) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v26 != v27) {
                                                                }
                                                                ** GOTO lbl239
                                                            }
                                                            catch (NumberFormatException v30) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v26 = mode;
                                                            v27 = EnumHolder77.FILL;
                                                        }
                                                        catch (NumberFormatException v31) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                v28 = var37_29;
lbl230:
                                                                // WatermarkWidget sources

                                                                if (a > 0L) {
                                                                    if (v28 == null) break block77;
                                                                    if (v26 != v27) break block78;
                                                                }
                                                                ** GOTO lbl273
                                                            }
                                                            catch (NumberFormatException v32) {
                                                                throw new NumberFormatException();
                                                            }
lbl239:
                                                            // WatermarkWidget sources

                                                            v33 = ProjectionUtil.A;
                                                            v34 /* !! */  = var45_39 /* !! */ ;
                                                            if (!EntityUtil27.F(var29_25, (short)var30_26, (PlayerEntity)var43_36, var31_27)) break block79;
                                                        }
                                                        catch (NumberFormatException v35) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v36 = friendFillColor;
                                                        break block80;
                                                    }
                                                    catch (NumberFormatException v37) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v36 = fillColor;
                                            }
                                            try {
                                                v38 = EntityUtil27.F(var29_25, (short)var30_26, (PlayerEntity)var43_36, var31_27) != false ? sFriendFillColor : sFillColor;
                                            }
                                            catch (NumberFormatException v39) {
                                                throw new NumberFormatException();
                                            }
                                            v33.Z((Box)v34 /* !! */ , var17_16, v36, v38);
                                        }
                                        v26 = mode;
                                        v27 = EnumHolder77.BOTH;
                                    }
                                    try {
                                        try {
                                            if (a < 0L) break block81;
                                            v28 = var37_29;
lbl273:
                                            // WatermarkWidget sources

                                            if (v28 == null) break block81;
                                            if (v26 != v27) {
                                            }
                                            ** GOTO lbl292
                                        }
                                        catch (NumberFormatException v40) {
                                            throw new NumberFormatException();
                                        }
                                        v26 = mode;
                                        v27 = EnumHolder77.OUTLINE;
                                    }
                                    catch (NumberFormatException v41) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (v26 != v27) break block82;
lbl292:
                                        // WatermarkWidget sources

                                        v42 = ProjectionUtil.A;
                                        v43 /* !! */  = var45_39 /* !! */ ;
                                        if (!EntityUtil27.F(var29_25, (short)var30_26, (PlayerEntity)var43_36, var31_27)) break block83;
                                    }
                                    catch (NumberFormatException v44) {
                                        throw new NumberFormatException();
                                    }
                                    v45 = friendLineColor;
                                    break block84;
                                }
                                catch (NumberFormatException v46) {
                                    throw new NumberFormatException();
                                }
                            }
                            v45 = lineColor;
                        }
                        try {
                            v47 = EntityUtil27.F(var29_25, (short)var30_26, (PlayerEntity)var43_36, var31_27) != false ? sFriendLineColor : sLineColor;
                        }
                        catch (NumberFormatException v48) {
                            throw new NumberFormatException();
                        }
                        var34_43 = v47;
                        var35_44 = v45;
                        var36_45 /* !! */  = v43 /* !! */ ;
                        v42.K(var32_28, (Box)var36_45 /* !! */ , var35_44, var34_43);
                    }
                    if (var37_29 != null) continue block49;
                    break;
                }
                break;
            }
            ** while (a <= 0L)
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                EntityUtil01.a = KeyCombiner.a(7682942537280266820L, 3299189372562706234L, MethodHandles.lookup().lookupClass()).a(209726826187474L);
                EntityUtil01.d = new HashMap<K, V>(13);
                var0 = EntityUtil01.a ^ 38820873086414L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[20];
                var7_4 = 0;
                var6_5 = "\u0005w\u00f1%\u00ee;\u00bd\u008a\u0006\u0099\u00f7N8\u00c8\u00c2oK\u00bal\u00a9k\u00c8\u00dbx\u0015\u00e3q\u00e1\u00de\u00aa\u00d4ZGw\u00f4\u0081\u00ad\u0095/*]\u00dc\u00fb\u0095p\u00faiE\b\u0085q\u00ab\u00bb\u009dNh\u00d3es\u0080\u008e\u00f2L\u00d5\u00f1\u00e4s\u00f0\u009e\u00a4\u00b5_\u00f7\u00a0\u00aa\u00c8\u0092\u00ad!\\\u00d6\u00a6#\u009c\u001d\u00bd\u00db\u009ep:\u00b5\u000ew\u00f8e[\u00ab\u00f4c\u00dd\u0019t\u008b\u00f9\\\u00e4/0\u00e4NZ\u0018\u00b5\u00bb\u00b3\u008d\u00de\u0080[V\u0014\u00a6\u00a7\u001d\u00ea(\u00d3\u0091FdU\u00ea\u00ef\u00ac\u00eb\u00a5\u0010\u00bd`i\u00acK\u00d9\u00b0<\u00ae\t\u000f\u00f2\u00bc\u00d7M\u00e3 \u00ccBC=\u0084\u0013\u00bdvp^g\u00a5@\u00d6\u00eb4s\u00c5\u00fa\u00f2\u0010y.s\u001e\u00fd;1\u00df\u00a0q: Y\u00a7\u008f\u00fa\u00e5\u00c1\u00e8\u00dc\u00f6L\u001b(z _\u00f1z?\u00a5N\u00f6\u00f4n\u00bc_9G\u00d4\u0002\u00ee\u00f8(\u0018;\u00be\u00b4\u00c4\u00b5\bp\n8q\u00c1C\u00dc\u008f\u00870m\u00cdy\u008dE\u00fd\u00f0l(\u00e4\u007f\u00b9\u0089\u00f2\u00d6BN[\u0012?\u00d5I\u009f\u00fa\u00a7g\u00a7\u00c1#U\u00bdm\u00c3\u00d0\u0088\u00829P\u00aa\u0016D\u00cd\u0010\u00c8R\u00e9\u0002?\u00dd\u0018\u0094N\u009e\u0014\u00ec>\b\u001c\u00cf\u0092\u00d3\u00d1J\u00c2l\bs\f\u0093D\u00b1\u00d7\u00feP\u0010\u0098\u00feb2f\u00ab?:\u00a1]\u0006\u0099c\u00da\u00a6N0\u00df\u00ed\u0097\bZlO\u009d\u00f8\u0094A=\u00f0\u00af\u001c\u00c0,o\u0018\u00e8\u0006\u0088\u00a8\u0089\u00d7\u000f\u00e3^\u00bf\u00cd\u00bf\u00bbq^\u00cc\bP\u000e\u00c7\u008c\u00cc\u00a0\u00c1O\u0085\u00d8\n? \u00edJ\u0091Aa\u00b9\u00e8\u009f\u00d1\u00ae\u0004\u0018\u00b4\u00b6\u00aen\u00b0\u00d3\u008f\u00f1\u00a4\u00da\u00ba\u0099\u00a5\u00cd\u00e2\u00a09^\u009e\u008e\u0018S\u00e8\u00be\u00af\u00f0\u00cf\u0003\u00a79\u00d2\u0083\u00f2\u00dd(6\u0083G\u00b5H\u0017\u00c5\u000eZ\u008b\u0018\u00dex\u0000\u00d0]\u00ad\u00b1\u001fh\u00006\u00b2\u007f\u00fc`\u00d0\u00c1U\u001b+\u00b3\u00c1\u008bH\u0018/\u0005u\u00ad\tU\u00a8\u008c\u00a0\u0083\u00ea\u00c2\u00cbS\u00b8\u00f1\u0017-\u009a\u0092\u00eb\u0017Q\u0005 \u0086\u00bb\u001b$\u0006\u00e2\b^\u008d1r\u009f\u0001;\u0016p\u00ce\u00a0J\u0006\u0015\u00b3D\u00b3mXj\u0005[\u001e\u00d9\u0085(F3J$\u00dd\u0097\u007f\u0087a)6\u00a3\u00fb\u00b3\u00e6\u0002\u00d9\u0082M5\u0001.w\u0092\u00f4\u0003nP{o\u00fen{%a\u0097\u00d5\u00cb\u000e2(\u00c4\u00d9\u0099\u0015\u0000]\u0086=*\u00caXT\u00d6#9m\u00ce\u00ccM\u00d4\u0015\u0096A{\u00ac\u0018%d\u0096A%[\u00a93\u00b0\u00cd\u00dc\u0088\u000b\u00ed \u00a7\u0087\u00f7bB\u009f\u00db\u0016\u00caIi\u0003\u009d\u00a9D\u00e6l\u0099N\u0012M\u0018\u00cd2 \u00ca\u0096Z\u00cc|~\u00cd(Wr\u00e2j\u008d\u00c7Uy\u00e9\u00a7\u00c9\u00fb\u00cc}n\u00c1\u0010v\u00b3\u00e5\u0018)5\u008a\u0007?pFx<{|,\u0099\u0084\u00cd\u009a\u0010\u00c02";
                var8_6 = "\u0005w\u00f1%\u00ee;\u00bd\u008a\u0006\u0099\u00f7N8\u00c8\u00c2oK\u00bal\u00a9k\u00c8\u00dbx\u0015\u00e3q\u00e1\u00de\u00aa\u00d4ZGw\u00f4\u0081\u00ad\u0095/*]\u00dc\u00fb\u0095p\u00faiE\b\u0085q\u00ab\u00bb\u009dNh\u00d3es\u0080\u008e\u00f2L\u00d5\u00f1\u00e4s\u00f0\u009e\u00a4\u00b5_\u00f7\u00a0\u00aa\u00c8\u0092\u00ad!\\\u00d6\u00a6#\u009c\u001d\u00bd\u00db\u009ep:\u00b5\u000ew\u00f8e[\u00ab\u00f4c\u00dd\u0019t\u008b\u00f9\\\u00e4/0\u00e4NZ\u0018\u00b5\u00bb\u00b3\u008d\u00de\u0080[V\u0014\u00a6\u00a7\u001d\u00ea(\u00d3\u0091FdU\u00ea\u00ef\u00ac\u00eb\u00a5\u0010\u00bd`i\u00acK\u00d9\u00b0<\u00ae\t\u000f\u00f2\u00bc\u00d7M\u00e3 \u00ccBC=\u0084\u0013\u00bdvp^g\u00a5@\u00d6\u00eb4s\u00c5\u00fa\u00f2\u0010y.s\u001e\u00fd;1\u00df\u00a0q: Y\u00a7\u008f\u00fa\u00e5\u00c1\u00e8\u00dc\u00f6L\u001b(z _\u00f1z?\u00a5N\u00f6\u00f4n\u00bc_9G\u00d4\u0002\u00ee\u00f8(\u0018;\u00be\u00b4\u00c4\u00b5\bp\n8q\u00c1C\u00dc\u008f\u00870m\u00cdy\u008dE\u00fd\u00f0l(\u00e4\u007f\u00b9\u0089\u00f2\u00d6BN[\u0012?\u00d5I\u009f\u00fa\u00a7g\u00a7\u00c1#U\u00bdm\u00c3\u00d0\u0088\u00829P\u00aa\u0016D\u00cd\u0010\u00c8R\u00e9\u0002?\u00dd\u0018\u0094N\u009e\u0014\u00ec>\b\u001c\u00cf\u0092\u00d3\u00d1J\u00c2l\bs\f\u0093D\u00b1\u00d7\u00feP\u0010\u0098\u00feb2f\u00ab?:\u00a1]\u0006\u0099c\u00da\u00a6N0\u00df\u00ed\u0097\bZlO\u009d\u00f8\u0094A=\u00f0\u00af\u001c\u00c0,o\u0018\u00e8\u0006\u0088\u00a8\u0089\u00d7\u000f\u00e3^\u00bf\u00cd\u00bf\u00bbq^\u00cc\bP\u000e\u00c7\u008c\u00cc\u00a0\u00c1O\u0085\u00d8\n? \u00edJ\u0091Aa\u00b9\u00e8\u009f\u00d1\u00ae\u0004\u0018\u00b4\u00b6\u00aen\u00b0\u00d3\u008f\u00f1\u00a4\u00da\u00ba\u0099\u00a5\u00cd\u00e2\u00a09^\u009e\u008e\u0018S\u00e8\u00be\u00af\u00f0\u00cf\u0003\u00a79\u00d2\u0083\u00f2\u00dd(6\u0083G\u00b5H\u0017\u00c5\u000eZ\u008b\u0018\u00dex\u0000\u00d0]\u00ad\u00b1\u001fh\u00006\u00b2\u007f\u00fc`\u00d0\u00c1U\u001b+\u00b3\u00c1\u008bH\u0018/\u0005u\u00ad\tU\u00a8\u008c\u00a0\u0083\u00ea\u00c2\u00cbS\u00b8\u00f1\u0017-\u009a\u0092\u00eb\u0017Q\u0005 \u0086\u00bb\u001b$\u0006\u00e2\b^\u008d1r\u009f\u0001;\u0016p\u00ce\u00a0J\u0006\u0015\u00b3D\u00b3mXj\u0005[\u001e\u00d9\u0085(F3J$\u00dd\u0097\u007f\u0087a)6\u00a3\u00fb\u00b3\u00e6\u0002\u00d9\u0082M5\u0001.w\u0092\u00f4\u0003nP{o\u00fen{%a\u0097\u00d5\u00cb\u000e2(\u00c4\u00d9\u0099\u0015\u0000]\u0086=*\u00caXT\u00d6#9m\u00ce\u00ccM\u00d4\u0015\u0096A{\u00ac\u0018%d\u0096A%[\u00a93\u00b0\u00cd\u00dc\u0088\u000b\u00ed \u00a7\u0087\u00f7bB\u009f\u00db\u0016\u00caIi\u0003\u009d\u00a9D\u00e6l\u0099N\u0012M\u0018\u00cd2 \u00ca\u0096Z\u00cc|~\u00cd(Wr\u00e2j\u008d\u00c7Uy\u00e9\u00a7\u00c9\u00fb\u00cc}n\u00c1\u0010v\u00b3\u00e5\u0018)5\u008a\u0007?pFx<{|,\u0099\u0084\u00cd\u009a\u0010\u00c02".length();
                var5_7 = 136;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = EntityUtil01.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0093\u00a6\u00f27\u00c8\u00aa\u008eF\u009e\u0080\u00cb\u008a\u009bm\u0090\u009e\u00f4\u00f1\u0016\u001e\u00fa]\u00e4\u00b6\u00c2H\u0016CO\u00b1\u00d9[5\u00bc\f\u0097\u00c7\u0006\"\u0001L\u0004\u0096\u0019\f!\u00ef\u00d8\u009ec^&EG\u00a0\u00ca '\u009f\u00afs\u008eS&\u000e\u001f\u0096B\u00b1\u0011\u00fd-\u008e\u0010\u00f3\u00e3a\u00d3~+\u0015\u00991j\u00ba\u00b4\u0019\u00def";
                    var8_6 = "\u0093\u00a6\u00f27\u00c8\u00aa\u008eF\u009e\u0080\u00cb\u008a\u009bm\u0090\u009e\u00f4\u00f1\u0016\u001e\u00fa]\u00e4\u00b6\u00c2H\u0016CO\u00b1\u00d9[5\u00bc\f\u0097\u00c7\u0006\"\u0001L\u0004\u0096\u0019\f!\u00ef\u00d8\u009ec^&EG\u00a0\u00ca '\u009f\u00afs\u008eS&\u000e\u001f\u0096B\u00b1\u0011\u00fd-\u008e\u0010\u00f3\u00e3a\u00d3~+\u0015\u00991j\u00ba\u00b4\u0019\u00def".length();
                    var5_7 = 56;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = EntityUtil01.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl51:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil01.b = var9_3;
        EntityUtil01.c = new String[20];
        EntityUtil01.V = new EntityUtil01();
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3117;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil01", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            EntityUtil01.c[n11] = EntityUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil01.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

