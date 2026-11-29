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

import com.google.common.collect.ImmutableList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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
import kotlin.jvm.internal.Ref;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.border.WorldBorder;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil18 {
    @NotNull
    private final PlayerEntity E;
    @NotNull
    private final ArrayList p;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public EntityUtil18(long a10, @NotNull PlayerEntity target) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil18.a("j", (int)11849, (long)(0x1EA60C3C5C83D048L ^ a10))));
        this.E = target;
        this.p = new ArrayList();
    }

    @NotNull
    public final PlayerEntity j() {
        return this.E;
    }

    @NotNull
    public final synchronized ArrayList l() {
        return this.p;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable AutoArmor fully structure code
     */
    public final void G(long var1Fixall) {
        EnumHolder135 = var1Fixall = EntityUtil18.a ^ var1Fixall;
        Proxy = EnumHolder135 ^ 20197795226999L;
        var3_2 = (int)(Proxy >>> 48);
        var4_3 = (int)(Proxy << 16 >>> 32);
        var5_4 = (int)(Proxy << 48 >>> 48);
        var6_5 = EnumHolder135 ^ 125642707148994L;
        var8_6 = EnumHolder135 ^ 120013499092624L;
        ShaderManager = EnumHolder135 ^ 66792745157770L;
        var10_7 = (int)(ShaderManager >>> 32);
        var11_8 = (int)(ShaderManager << 32 >>> 48);
        var12_9 = (int)(ShaderManager << 48 >>> 48);
        Internal36 = EnumHolder135 ^ 140492705084544L;
        var13_10 = (int)(Internal36 >>> 32);
        var14_11 = (int)(Internal36 << 32 >>> 56);
        var15_12 = (int)(Internal36 << 40 >>> 40);
        var17_13 = this.p;
        var16_14 = ReflectionInterop.a("A", (long)-6757028805784321041L, (long)var1Fixall);
        synchronized (var17_13) {
            block60: {
                block61: {
                    block70: {
                        block58: {
                            block59: {
                                block56: {
                                    block57: {
                                        block54: {
                                            block55: {
                                                block53: {
                                                    block66: {
                                                        block51: {
                                                            block52: {
                                                                block49: {
                                                                    block50: {
                                                                        var18_15 = false;
                                                                        this.p.clear();
                                                                        var19_17 = new Ref.DoubleRef();
                                                                        var19_17.element = this.E.getX() - this.E.lastX;
                                                                        var20_19 = new Ref.DoubleRef();
                                                                        var20_19.element = this.E.getY() - this.E.lastY;
                                                                        var21_20 = new Ref.DoubleRef();
                                                                        ReflectionUtil156 = var21_20;
                                                                        if (var16_14 == null) break block49;
                                                                        try {
                                                                            block65: {
                                                                                ReflectionUtil156.element = this.E.getZ() - this.E.lastZ;
                                                                                if (!Intrinsics.areEqual(this.E, Mc.f(var6_5))) break block50;
                                                                                break block65;
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            var19_17.element = Mc.f((long)var6_5).getVelocity().x;
                                                                            var20_19.element = Mc.f((long)var6_5).getVelocity().y;
                                                                            var21_20.element = Mc.f((long)var6_5).getVelocity().z;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    ReflectionUtil156 = var19_17;
                                                                }
                                                                var22_21 = Math.hypot(ReflectionUtil156.element, var21_20.element);
                                                                try {
                                                                    ReflectionUtil157 = var22_21;
                                                                    RenderUtil08 = this.E.isSneaking() != false ? 0.08511 : 0.2837;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var24_22 = MathHelper.clamp((double)ReflectionUtil157, (double)RenderUtil08, (double)0.45392000000000005);
                                                                try {
                                                                    cfr_temp_0 = var22_21 - 0.0;
                                                                    v10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                    if (var16_14 == null) break block51;
                                                                    if (v10 != false) break block52;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v10 = (double)true;
                                                                break block51;
                                                            }
                                                            v10 = (double)false;
                                                        }
                                                        try {
                                                            if (var1Fixall >= 0L) {
                                                                if (v10 == false) {
                                                                    var19_17.element = var19_17.element / var22_21 * var24_22;
                                                                    var21_20.element = var21_20.element / var22_21 * var24_22;
                                                                }
                                                            }
                                                            ** GOTO lbl92
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v10 = (double)Mc.i((char)var3_2, var4_3, (short)var5_4).isBlockSpaceEmpty((Entity)this.E, this.E.getBoundingBox().stretch(0.0, -0.1, 0.0));
lbl92:
                                                        // WatermarkWidget sources

                                                        if (var16_14 == null) break block53;
                                                        if (v10 == false) break block54;
                                                        break block66;
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        block67: {
                                                            v14 = var20_19;
                                                            if (var16_14 == null) break block55;
                                                            break block67;
                                                            catch (NumberFormatException v15) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        cfr_tempFixall = v14.element - 0.0;
                                                        v10 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                if (v10 <= 0) break block54;
                                                v14 = var20_19;
                                            }
                                            v14.element = -0.0784;
                                        }
                                        var26_23 = new Ref.ObjectRef<T>();
                                        var26_23.element = this.y(var8_6, this.E);
                                        cfr_temp_2 = var20_19.element - 0.0;
                                        v17 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        v18 = var16_14;
                                        if (var1Fixall < 0L) ** GOTO lbl151
                                        if (v18 == null) break block56;
                                        try {
                                            block68: {
                                                if (v17 <= 0) break block57;
                                                break block68;
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            var20_19.element = this.B(var20_19.element);
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v17 = (cfr_temp_3 = var22_21 - 0.056740000000000006) == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                }
                                v18 = var16_14;
lbl151:
                                // WatermarkWidget sources

                                if (var1Fixall < 0L) ** GOTO lbl173
                                if (v18 == null) break block58;
                                try {
                                    block69: {
                                        if (v17 >= 0) break block59;
                                        break block69;
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var19_17.element = 0.0;
                                    var21_20.element = 0.0;
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                            }
                            v17 = (cfr_temp_4 = var22_21 - 0.056740000000000006) == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                        }
                        v18 = var16_14;
lbl173:
                        // WatermarkWidget sources

                        if (v18 == null) break block60;
                        if (v17 >= 0) break block61;
                        break block70;
                        catch (NumberFormatException v23) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block71: {
                            cfr_temp_5 = Math.abs(var20_19.element) - 0.1;
                            v17 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                            if (var16_14 == null) break block60;
                            break block71;
                            catch (NumberFormatException v24) {
                                throw new NumberFormatException();
                            }
                        }
                        if (v17 >= 0) break block61;
                    }
                    catch (NumberFormatException v25) {
                        throw new NumberFormatException();
                    }
                    this.p.addAll((Collection)Collections.nCopies((int)EntityUtil18.b("z", (int)28099, (long)(8755420593984647455L ^ var1Fixall)), var26_23.element));
                    return;
                }
                v17 = (double)EntityUtil18.b("z", (int)14585, (long)(8038563791327519780L ^ var1Fixall));
            }
            var27_24 = v17;
            block39: for (var28_25 = 0; var28_25 < var27_24; ++var28_25) {
                var29_26 = var28_25;
                v26 = 0;
                do {
                    block64: {
                        block62: {
                            block63: {
                                block72: {
                                    var30_27 = v26;
                                    if (var16_14 == null) break block39;
                                    v27 = var20_19;
                                    v28 = this;
                                    if (var16_14 == null) break block62;
                                    break block72;
                                    catch (NumberFormatException v29) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    block73: {
                                        v30 = ((Box)var26_23.element).offset(0.0, -0.01, 0.0);
                                        Intrinsics.checkNotNullExpressionValue(v30, (String)EntityUtil18.a("j", (int)7396, (long)(4138733802190332625L ^ var1Fixall)));
                                        if (!v28.e(var13_10, (byte)var14_11, var15_12, this.E, v30)) break block63;
                                        break block73;
                                        catch (NumberFormatException v31) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v32 = -0.0784;
                                    break block64;
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                            }
                            v28 = this;
                        }
                        v32 = v28.B(var20_19.element);
                    }
                    v27.element = v32;
                    var26_23.element = this.q((Box)var26_23.element, var10_7, var19_17.element, var11_8, var20_19.element, var21_20.element, (short)var12_9);
                    this.p.add(var26_23.element);
                    if (var16_14 != null) continue block39;
                    v26 = 5;
                } while (var1Fixall < 0L);
                ReflectionInterop.a("A", (Object)new int[v26], (long)-6637029387360509857L, (long)var1Fixall);
                break;
            }
            var18_16 = Unit.INSTANCE;
        }
    }

    public final double B(double d10) {
        return (d10 - 0.08) * 0.98;
    }

    public final boolean e(int a10, byte a11, int a12, @NotNull PlayerEntity player, @NotNull Box box) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x6D00CAE2141FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(player, (String)((Object)EntityUtil18.a("j", (int)15024, (long)(0x7F22E18E973435E6L ^ l10))));
        Intrinsics.checkNotNullParameter(box, (String)((Object)EntityUtil18.a("j", (int)4724, (long)(0x1FAA350729129D23L ^ l10))));
        return Mc.i((char)n10, n11, (short)n12).getBlockCollisions((Entity)player, box).iterator().hasNext();
    }

    @NotNull
    public final Box y(long a10, @NotNull PlayerEntity entity) {
        double d10;
        Vec3d vec3d;
        Box box;
        block5: {
            block6: {
                a10 = a ^ a10;
                Intrinsics.checkNotNullParameter(entity, (String)((Object)EntityUtil18.a("j", (int)26343, (long)(0x78942A4F059D13ACL ^ a10))));
                Box box2 = entity.getBoundingBox();
                Intrinsics.checkNotNullExpressionValue(box2, (String)((Object)EntityUtil18.a("j", (int)18271, (long)(0x111AA50E0E4DB21DL ^ a10))));
                box = box2;
                vec3d = new Vec3d(entity.lastX, entity.lastY, entity.lastZ);
                CallSite callSite = ReflectionInterop.a("A", (long)-6250332563130103657L, (long)a10);
                try {
                    double d11 = vec3d.lengthSquared() - 0.0;
                    d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    if (callSite == null) break block5;
                    if (d10 != false) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                d10 = 1.0;
                break block5;
            }
            d10 = 0.0;
        }
        try {
            if (d10 != false) {
                Box box3 = entity.getBoundingBox();
                Intrinsics.checkNotNullExpressionValue(box3, (String)((Object)EntityUtil18.a("j", (int)19091, (long)(0x35906FC5944FBFD2L ^ a10))));
                return box3;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        double d12 = box.getLengthX() / WatermarkWidget.0;
        return new Box(-d12 + vec3d.x, vec3d.y, -d12 + vec3d.z, d12 + vec3d.x, box.getLengthY() + vec3d.y, d12 + vec3d.z);
    }

    private final List M(Entity entity, List list, long l10, Box box) {
        long l11 = (l10 = a ^ l10) ^ 0x42047AD89FD6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        ImmutableList.Builder builder = ImmutableList.builderWithExpectedSize((int)(list.size() + 1));
        Intrinsics.checkNotNullExpressionValue(builder, (String)((Object)EntityUtil18.a("j", (int)1404, (long)(0x20A01167AD8B81E6L ^ l10))));
        ImmutableList.Builder builder2 = builder;
        try {
            if (!list.isEmpty()) {
                builder2.addAll((Iterable)list);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        WorldBorder worldBorder = Mc.i((char)n10, n11, (short)n12).getWorldBorder();
        Intrinsics.checkNotNullExpressionValue(worldBorder, (String)((Object)EntityUtil18.a("j", (int)8807, (long)(0x14EBD89A7C69A6F6L ^ l10))));
        WorldBorder worldBorder2 = worldBorder;
        boolean bl2 = worldBorder2.canCollide(entity, box);
        try {
            if (l10 > 0L && bl2) {
                builder2.add((Object)worldBorder2.asVoxelShape());
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        ImmutableList immutableList = builder2.addAll(Mc.i((char)n10, n11, (short)n12).getBlockCollisions(entity, box)).build();
        Intrinsics.checkNotNullExpressionValue(immutableList, (String)((Object)EntityUtil18.a("j", (int)17859, (long)(0x38C2139736BD415AL ^ l10))));
        return (List)immutableList;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final Box q(@NotNull Box box, int a, double motionX, int a, double motionY, double motionZ, short a) {
        block57: {
            block58: {
                block59: {
                    block56: {
                        block52: {
                            block53: {
                                block54: {
                                    block55: {
                                        block50: {
                                            block51: {
                                                block44: {
                                                    block45: {
                                                        block48: {
                                                            block49: {
                                                                block46: {
                                                                    block47: {
                                                                        block42: {
                                                                            block43: {
                                                                                block60: {
                                                                                    block40: {
                                                                                        block41: {
                                                                                            block38: {
                                                                                                block39: {
                                                                                                    EnumHolder135 = var11_8 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ EntityUtil18.a;
                                                                                                    Proxy = EnumHolder135 ^ 51095866762261L;
                                                                                                    var13_9 = (int)(Proxy >>> 48);
                                                                                                    var14_10 = (int)(Proxy << 16 >>> 32);
                                                                                                    var15_11 = (int)(Proxy << 48 >>> 48);
                                                                                                    var16_12 = EnumHolder135 ^ 119733846883883L;
                                                                                                    Intrinsics.checkNotNullParameter(box, (String)EntityUtil18.a("j", (int)1353, (long)(5429169133535656477L ^ var11_8)));
                                                                                                    ShaderManager = ReflectionInterop.a("A", (long)-6676575177805872499L, (long)var11_8);
                                                                                                    Internal36 = box.stretch(motionX, motionY, motionZ);
                                                                                                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)EntityUtil18.a("j", (int)25736, (long)(8871420263244864472L ^ var11_8)));
                                                                                                    var19_13 = Internal36;
                                                                                                    ReflectionUtil156 = (Entity)this.E;
                                                                                                    EnumHolder136 = Mc.i((char)var13_9, var14_10, (short)var15_11).getEntityCollisions((Entity)this.E, var19_13);
                                                                                                    Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)EntityUtil18.a("j", (int)24413, (long)(6374275500113567758L ^ var11_8)));
                                                                                                    var20_14 = this.M(ReflectionUtil156, EnumHolder136, var16_12, var19_13);
                                                                                                    var21_15 = box;
                                                                                                    var22_16 = motionX;
                                                                                                    var32_17 = 0.0;
                                                                                                    var18_18 = ShaderManager;
                                                                                                    var32_17 = motionY;
                                                                                                    var34_19 = 0.0;
                                                                                                    var34_19 = motionZ;
                                                                                                    try {
                                                                                                        if (var20_14.isEmpty()) {
                                                                                                            EnumHolder137 = var21_15.offset(var22_16, var32_17, var34_19);
                                                                                                            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)EntityUtil18.a("j", (int)4255, (long)(5339817573191512009L ^ var11_8)));
                                                                                                            return EnumHolder137;
                                                                                                        }
                                                                                                    }
                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    var24_20 = var21_15;
                                                                                                    try {
                                                                                                        cfr_temp_0 = var32_17 - 0.0;
                                                                                                        RenderUtil08 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                        if (var18_18 == null) break block38;
                                                                                                        if (RenderUtil08 != false) break block39;
                                                                                                    }
                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    RenderUtil08 = (double)true;
                                                                                                    break block38;
                                                                                                }
                                                                                                RenderUtil08 = (double)false;
                                                                                            }
                                                                                            if (RenderUtil08 != false) break block60;
                                                                                            var27_23 = var25_21 = VoxelShapes.calculateMaxOffset((Direction.Axis)Direction.Axis.Y, (Box)var21_15, (Iterable)var20_14, (double)var32_17);
                                                                                            var30_24 = false;
                                                                                            var32_17 = var27_23;
                                                                                            try {
                                                                                                cfr_tempFixall = var25_21 - 0.0;
                                                                                                v10 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                if (var18_18 == null) break block40;
                                                                                                if (v10 != false) break block41;
                                                                                            }
                                                                                            catch (NumberFormatException v11) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v10 = (double)true;
                                                                                            break block40;
                                                                                        }
                                                                                        v10 = (double)false;
                                                                                    }
                                                                                    if (v10 == false) {
                                                                                        v12 = var21_15.offset(0.0, var32_17, 0.0);
                                                                                        Intrinsics.checkNotNullExpressionValue(v12, (String)EntityUtil18.a("j", (int)4255, (long)(5339817573191512009L ^ var11_8)));
                                                                                        var21_15 = v12;
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    cfr_temp_2 = Math.abs(var22_16) - Math.abs(var34_19);
                                                                                    v13 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                    if (var18_18 == null) break block42;
                                                                                    if (v13 >= 0) break block43;
                                                                                }
                                                                                catch (NumberFormatException v14) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v13 = (double)true;
                                                                                break block42;
                                                                            }
                                                                            v13 = (double)false;
                                                                        }
                                                                        var25_22 = v13;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v15 = var25_22;
                                                                                    v16 = var18_18;
                                                                                    if (a >= 0) {
                                                                                        if (v16 == null) break block44;
                                                                                        if (v15 == false) break block45;
                                                                                    }
                                                                                    ** GOTO lbl152
                                                                                }
                                                                                catch (NumberFormatException v17) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                cfr_temp_3 = var34_19 - 0.0;
                                                                                v18 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                if (var18_18 == null) break block46;
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (v18 != false) break block47;
                                                                        }
                                                                        catch (NumberFormatException v20) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v18 = (double)true;
                                                                        break block46;
                                                                    }
                                                                    v18 = (double)false;
                                                                }
                                                                if (v18 != false) break block45;
                                                                var29_25 = var27_23 = VoxelShapes.calculateMaxOffset((Direction.Axis)Direction.Axis.Z, (Box)var21_15, (Iterable)var20_14, (double)var34_19);
                                                                var31_26 = false;
                                                                var34_19 = var29_25;
                                                                try {
                                                                    cfr_temp_4 = var27_23 - 0.0;
                                                                    v21 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                    if (var18_18 == null) break block48;
                                                                    if (v21 != false) break block49;
                                                                }
                                                                catch (NumberFormatException v22) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v21 = (double)true;
                                                                break block48;
                                                            }
                                                            v21 = (double)false;
                                                        }
                                                        if (v21 == false) {
                                                            v23 = var21_15.offset(0.0, 0.0, var34_19);
                                                            Intrinsics.checkNotNullExpressionValue(v23, (String)EntityUtil18.a("j", (int)4255, (long)(5339817573191512009L ^ var11_8)));
                                                            var21_15 = v23;
                                                        }
                                                    }
                                                    v15 = (cfr_temp_5 = var22_16 - 0.0) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                }
                                                try {
                                                    v16 = var18_18;
lbl152:
                                                    // WatermarkWidget sources

                                                    if (v16 == null) break block50;
                                                    if (v15 != false) break block51;
                                                }
                                                catch (NumberFormatException v24) {
                                                    throw new NumberFormatException();
                                                }
                                                v15 = (double)true;
                                                break block50;
                                            }
                                            v15 = (double)false;
                                        }
                                        if (v15 != false) break block53;
                                        var22_16 = VoxelShapes.calculateMaxOffset((Direction.Axis)Direction.Axis.X, (Box)var21_15, (Iterable)var20_14, (double)var22_16);
                                        try {
                                            try {
                                                try {
                                                    v25 = var25_22;
                                                    v26 = var18_18;
                                                    if (a > 0) {
                                                        if (v26 == null) break block52;
                                                        if (v25 != false) break block53;
                                                    }
                                                    ** GOTO lbl209
                                                }
                                                catch (NumberFormatException v27) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_6 = var22_16 - 0.0;
                                                v28 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                if (var18_18 == null) break block54;
                                            }
                                            catch (NumberFormatException v29) {
                                                throw new NumberFormatException();
                                            }
                                            if (v28 != false) break block55;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                        v28 = (double)true;
                                        break block54;
                                    }
                                    v28 = (double)false;
                                }
                                if (v28 == false) {
                                    v31 = var21_15.offset(var22_16, 0.0, 0.0);
                                    Intrinsics.checkNotNullExpressionValue(v31, (String)EntityUtil18.a("j", (int)4255, (long)(5339817573191512009L ^ var11_8)));
                                    var21_15 = v31;
                                }
                            }
                            v25 = var25_22;
                        }
                        try {
                            try {
                                v26 = var18_18;
lbl209:
                                // WatermarkWidget sources

                                if (a > 0) {
                                    if (v26 == null) break block56;
                                    if (v25 != false) break block57;
                                }
                                ** GOTO lbl228
                            }
                            catch (NumberFormatException v32) {
                                throw new NumberFormatException();
                            }
                            cfr_temp_7 = var34_19 - 0.0;
                            v25 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                        }
                        catch (NumberFormatException v33) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        v26 = var18_18;
lbl228:
                        // WatermarkWidget sources

                        if (v26 == null) break block58;
                        if (v25 != false) break block59;
                    }
                    catch (NumberFormatException v34) {
                        throw new NumberFormatException();
                    }
                    v25 = (double)true;
                    break block58;
                }
                v25 = (double)false;
            }
            if (v25 == false) {
                var34_19 = VoxelShapes.calculateMaxOffset((Direction.Axis)Direction.Axis.Z, (Box)var21_15, (Iterable)var20_14, (double)var34_19);
            }
        }
        v35 = var24_20.offset(var22_16, var32_17, var34_19);
        Intrinsics.checkNotNullExpressionValue(v35, (String)EntityUtil18.a("j", (int)4255, (long)(5339817573191512009L ^ var11_8)));
        return v35;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EntityUtil18.a = KeyCombiner.a(6773491312526236062L, 7551346510836817755L, MethodHandles.lookup().lookupClass()).a(267096592747750L);
                        EntityUtil18.d = new HashMap<K, V>(13);
                        var11 = EntityUtil18.a ^ 130278888522774L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[14];
                        var18_4 = 0;
                        var17_5 = "\u00aeD\u00a1B7\u00a2\u00de)\u00b5\u00b5iC\u00c0w?;(\u008c\u00d6\u00b5\u0014_;\u00dd?\u0002\u0097\rl\u00e3\u00e8\u00adU@\u00d0\u00f7s\u00fe\u0093\u001b\u00dc\u00e5\u00ebH\u00cb\u009co9x\r\u00a2P$hS<\u00060\u0085\u001a$\u00cb\u00a0\u001d\u0010\u00c0\u00deD\u00dc\u0091q\u000e\u00ee\u0093q/b\u0086E\u0098\u0019\u00b7qL\u00a4\u001d;\u00ff\u009bg{\u00c2\u0004\u001e\u00b6\u00d1\u0019f\u0000\u00a2\u001d\u0088\u001bh%\u00bb(\u00a1\u00dcO\\UpF\u001fk\u00cc\u0085=.'D\u00a33\u009ap\u00fe<\u00a0b\u00b1\u00f4\u00b5\u001bF\u00111\u000e\u001e\u00e9|&.\u008b\u00db\u00c0\u0006\u0010\u0093\u00e9\u00eez\u00dcw/\u00b1[P\u009c\t\u00e7\u00d8\u00f0\u0085\u0010\u0010\u0013[\u0086\u00c9B;E5\u00f6V\u00fb\u00ccz\u00d8a \u0000\u000e\u00b5D\u001f\u00f1\u0082%\u009c\u0096\u00ba\u00ca\u008c\u0017e\u0084hg\u00f7\u0096\u00f9\u0012f\u00b4\u00b5v\u00cbcX\u00c3\u00b8\u00a1 \u00db\u00df\bs\u0005\u0007\u0088y\u0016\u00f95q\u00fc\u00ac\u00bb\u0094C\u00fe@5\u0095QM\u00fd\u0086\b\u009f\u009f8\u0014\f\u00b80\u0015\u009cG\u00d1\u0011\u0080\u00da]\u009d\u00b6NZi\u00a6\u00f6\u00ec\u00eb\u00e4\u001dWdl\u001c\u00f5\u0006\u008eZ\u0003\u00f3\u00f1c\u00c2\u0082\u00ee\u008c\u00a3\u00ed\r\u0006\u00d1)0\u00a6\u0084\u00da@\u0089\u008e(\u009d?V\u00c2\u00ca)x\t\u00943\u0094E\r7,*\u00e7\u00f1~/1'z\u00ba\u00a8\u00bc\u00df\u00c2\u00d8\u00a1\u0083\u001f\u009c\u00fc\u00bf\u00b9\u00cbv\u0095\u00f2(\u00b9I\ToolSaver\u008d\u001e\u000b\u0080a\u00a0\u00c1,).K\\\u0083\n\u00d8d\u008a\u00d1a)(\u00abv\u00dbqofo\u001f\u00b8\u00ff%\u00e1c\u00c9; ZH\u008e\u00b1+\u0092\u00c8\u0090kl\u008b5\u0088\u0099\u00f0V\u00cd\u00c1\f\u00acj\u00c1\u00a0\u00a8\u00b1xc\u00b8\u00a9\u00db\u00ce\u0091";
                        var19_6 = "\u00aeD\u00a1B7\u00a2\u00de)\u00b5\u00b5iC\u00c0w?;(\u008c\u00d6\u00b5\u0014_;\u00dd?\u0002\u0097\rl\u00e3\u00e8\u00adU@\u00d0\u00f7s\u00fe\u0093\u001b\u00dc\u00e5\u00ebH\u00cb\u009co9x\r\u00a2P$hS<\u00060\u0085\u001a$\u00cb\u00a0\u001d\u0010\u00c0\u00deD\u00dc\u0091q\u000e\u00ee\u0093q/b\u0086E\u0098\u0019\u00b7qL\u00a4\u001d;\u00ff\u009bg{\u00c2\u0004\u001e\u00b6\u00d1\u0019f\u0000\u00a2\u001d\u0088\u001bh%\u00bb(\u00a1\u00dcO\\UpF\u001fk\u00cc\u0085=.'D\u00a33\u009ap\u00fe<\u00a0b\u00b1\u00f4\u00b5\u001bF\u00111\u000e\u001e\u00e9|&.\u008b\u00db\u00c0\u0006\u0010\u0093\u00e9\u00eez\u00dcw/\u00b1[P\u009c\t\u00e7\u00d8\u00f0\u0085\u0010\u0010\u0013[\u0086\u00c9B;E5\u00f6V\u00fb\u00ccz\u00d8a \u0000\u000e\u00b5D\u001f\u00f1\u0082%\u009c\u0096\u00ba\u00ca\u008c\u0017e\u0084hg\u00f7\u0096\u00f9\u0012f\u00b4\u00b5v\u00cbcX\u00c3\u00b8\u00a1 \u00db\u00df\bs\u0005\u0007\u0088y\u0016\u00f95q\u00fc\u00ac\u00bb\u0094C\u00fe@5\u0095QM\u00fd\u0086\b\u009f\u009f8\u0014\f\u00b80\u0015\u009cG\u00d1\u0011\u0080\u00da]\u009d\u00b6NZi\u00a6\u00f6\u00ec\u00eb\u00e4\u001dWdl\u001c\u00f5\u0006\u008eZ\u0003\u00f3\u00f1c\u00c2\u0082\u00ee\u008c\u00a3\u00ed\r\u0006\u00d1)0\u00a6\u0084\u00da@\u0089\u008e(\u009d?V\u00c2\u00ca)x\t\u00943\u0094E\r7,*\u00e7\u00f1~/1'z\u00ba\u00a8\u00bc\u00df\u00c2\u00d8\u00a1\u0083\u001f\u009c\u00fc\u00bf\u00b9\u00cbv\u0095\u00f2(\u00b9I\ToolSaver\u008d\u001e\u000b\u0080a\u00a0\u00c1,).K\\\u0083\n\u00d8d\u008a\u00d1a)(\u00abv\u00dbqofo\u001f\u00b8\u00ff%\u00e1c\u00c9; ZH\u008e\u00b1+\u0092\u00c8\u0090kl\u008b5\u0088\u0099\u00f0V\u00cd\u00c1\f\u00acj\u00c1\u00a0\u00a8\u00b1xc\u00b8\u00a9\u00db\u00ce\u0091".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = EntityUtil18.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "q\u008a\u00d4\u00f0\u00e0\u00a1\u00ebf\u008f\u001ca\u00a6O1\u00a5\u00ed\u0010\u00b14H\u00c6)c\u00fd\u00d6<}\u00b5\u00d2b\u00e6\u0088\u0082";
                            var19_6 = "q\u008a\u00d4\u00f0\u00e0\u00a1\u00ebf\u008f\u001ca\u00a6O1\u00a5\u00ed\u0010\u00b14H\u00c6)c\u00fd\u00d6<}\u00b5\u00d2b\u00e6\u0088\u0082".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = EntityUtil18.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                EntityUtil18.b = var20_3;
                EntityUtil18.c = new String[14];
                EntityUtil18.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00a7\u00b5izE\u00d0D\u0002\u00a19\u00d9\u008a\u00f88\u00da\f";
                var5_15 = "\u00a7\u00b5izE\u00d0D\u0002\u00a19\u00d9\u008a\u00f88\u00da\f".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        EntityUtil18.e = var6_12;
        EntityUtil18.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5CFB;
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
                throw new RuntimeException("su/catlean/EntityUtil18", exception);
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
            EntityUtil18.c[n11] = EntityUtil18.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil18.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E15;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil18", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil18.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil18.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil18.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

