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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.TerrainCacheService;
import su.catlean.CrystalConfigState;
import su.catlean.CrystalWrapper;
import su.catlean.ReflectionUtil69;
import su.catlean.MovementEngine;
import su.catlean.RayTraceUtil;
import su.catlean.KeyCombiner;
import su.catlean.MoveFix;
import su.catlean.DamageComparatorResult;
import su.catlean.InteractUtil;
import su.catlean.AutoCrystal;
import su.catlean.DamageData;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil140;
import su.catlean.EntityUtil30;

public final class EntityUtil16 {
    @NotNull
    public static final EntityUtil16 X;
    @Nullable
    private static EndCrystalEntity v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    private EntityUtil16() {
    }

    @Nullable
    public final EndCrystalEntity L() {
        return v;
    }

    public final void E(@Nullable EndCrystalEntity endCrystalEntity) {
        v = endCrystalEntity;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Nullable
    public final CrystalWrapper y(@NotNull AutoCrystal $this$getCrystalToExplode, short a10, int a11, @NotNull CrystalConfigState configState, int a12) {
        Object object;
        Object object2;
        CallSite callSite;
        long l10;
        block13: {
            CrystalConfigState ej2;
            long l11;
            long l12;
            block11: {
                block12: {
                    long l13;
                    long l14 = l13 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                    long l15 = l14 ^ 0x49437085E921L;
                    l12 = l14 ^ 0x3A8C0EF3154EL;
                    l10 = l14 ^ 0x3B4F159628DCL;
                    long l16 = l14 ^ 0x13CF695F4E29L;
                    l11 = l14 ^ 0x7B3EAE4914D5L;
                    long l17 = l14 ^ 0x4EFDB4146C8EL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-4458209911084218054L, (long)l13);
                    Intrinsics.checkNotNullParameter($this$getCrystalToExplode, (String)((Object)EntityUtil16.a("a", (int)30031, (long)(0x7EB472C100CE7A4CL ^ l13))));
                    callSite = callSite2;
                    try {
                        ej2 = configState;
                        if (callSite != null) break block11;
                        Intrinsics.checkNotNullParameter(ej2, (String)((Object)EntityUtil16.a("a", (int)26369, (long)(0x17B325544C736801L ^ l13))));
                        if (v == null) break block12;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                    EndCrystalEntity endCrystalEntity = v;
                    try {
                        v = null;
                        EndCrystalEntity endCrystalEntity2 = endCrystalEntity;
                        Intrinsics.checkNotNull(endCrystalEntity2);
                        if (this.c($this$getCrystalToExplode, $this$getCrystalToExplode.W(l16, (Entity)endCrystalEntity2), configState, true, l17, endCrystalEntity.age) != null) {
                            return new CrystalWrapper(l15, endCrystalEntity, true);
                        }
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                ej2 = configState;
            }
            try {
                try {
                    object2 = EntityUtil30.y(ej2, l12, this.M($this$getCrystalToExplode, l11, configState));
                    if (callSite != null) break block13;
                    object = object2;
                    if (object2 == null) return null;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                object2 = ((DamageData)object).C();
            }
            catch (NoSuchElementException noSuchElementException) {
                throw new NoSuchElementException();
            }
        }
        EndCrystalEntity endCrystalEntity = (EndCrystalEntity)object2;
        object = endCrystalEntity;
        if (endCrystalEntity == null) return null;
        DamageData pk2 = object;
        boolean bl2 = false;
        try {
            if (a11 <= 0) return null;
            object = new CrystalWrapper((EndCrystalEntity)pk2, l10, false, WatermarkWidget, null);
            if (callSite == null) return object;
            return null;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final List M(AutoCrystal var1Fixall, long var2_2, CrystalConfigState var4_3) {
        block57: {
            block50: {
                block51: {
                    block47: {
                        block48: {
                            EnumHolder135 = var2_2 = EntityUtil16.a ^ var2_2;
                            var5_4 = EnumHolder135 ^ 132369593954041L;
                            var7_5 = EnumHolder135 ^ 114753640507087L;
                            var9_6 = EnumHolder135 ^ 105578606714450L;
                            var11_7 = EnumHolder135 ^ 89957434993117L;
                            var13_8 = EnumHolder135 ^ 14164898483066L;
                            var16_9 = var4_3.V();
                            var15_10 = ReflectionInterop.a("A", (long)-6497282852657729842L, (long)var2_2);
                            var17_11 = false;
                            var18_12 = var16_9;
                            var19_13 = new ArrayList<E>();
                            var20_14 = false;
                            for (T var22_16 : var18_12) {
                                block49: {
                                    try {
                                        try {
                                            if (var2_2 < 0L) break block47;
                                            Proxy = var22_16 instanceof EndCrystalEntity;
                                            if (var15_10 != null) break block48;
                                            if (var15_10 != null) break block49;
                                        }
                                        catch (NoSuchElementException ShaderManager) {
                                            throw new NoSuchElementException();
                                        }
                                        if (!Proxy) continue;
                                    }
                                    catch (NoSuchElementException Internal36) {
                                        throw new NoSuchElementException();
                                    }
                                    var19_13.add(var22_16);
                                }
                                if (var15_10 == null) continue;
                                break;
                            }
                            var16_9 = (List)var19_13;
                            var17_11 = false;
                            var18_12 = var16_9;
                            var19_13 = new ArrayList<E>();
                            if (var2_2 <= 0L) break block47;
                            Proxy = false;
                        }
                        var20_14 = Proxy;
                    }
                    for (T var22_16 : var18_12) {
                        block56: {
                            block53: {
                                block55: {
                                    block54: {
                                        block52: {
                                            var23_18 = (EndCrystalEntity)var22_16;
                                            var24_19 = false;
                                            try {
                                                try {
                                                    try {
                                                        if (var2_2 < 0L) break block50;
                                                        ReflectionUtil156 = var23_18.isRemoved();
                                                        if (var15_10 != null) break block51;
                                                        EnumHolder136 = var15_10;
                                                        if (var2_2 > 0L) {
                                                            if (EnumHolder136 != null) break block52;
                                                        }
                                                        ** GOTO lbl83
                                                    }
                                                    catch (NoSuchElementException EnumHolder137) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    if (ReflectionUtil156) break block53;
                                                }
                                                catch (NoSuchElementException ReflectionUtil157) {
                                                    throw new NoSuchElementException();
                                                }
                                                RenderUtil08 = TerrainCacheService.J.z(var23_18.getId(), var5_4);
                                            }
                                            catch (NoSuchElementException ItemUtil10) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        try {
                                            try {
                                                EnumHolder136 = var15_10;
lbl83:
                                                // WatermarkWidget sources

                                                if (var2_2 > 0L) {
                                                    if (EnumHolder136 != null) break block54;
                                                    if (RenderUtil08 != 0) break block53;
                                                }
                                                ** GOTO lbl102
                                            }
                                            catch (NoSuchElementException v10) {
                                                throw new NoSuchElementException();
                                            }
                                            RenderUtil08 = (int)TerrainCacheService.J.p(var23_18.getId());
                                        }
                                        catch (NoSuchElementException v11) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    try {
                                        try {
                                            EnumHolder136 = var15_10;
lbl102:
                                            // WatermarkWidget sources

                                            if (var2_2 > 0L) {
                                                if (EnumHolder136 != null) break block55;
                                                if (RenderUtil08 == 0) {
                                                }
                                                break block53;
                                            }
                                            ** GOTO lbl122
                                        }
                                        catch (NoSuchElementException v12) {
                                            throw new NoSuchElementException();
                                        }
                                        cfr_temp_0 = var1Fixall.W(var11_7, (Entity)Mc.f(var7_5)).squaredDistanceTo(var1Fixall.W(var11_7, (Entity)var23_18)) - 49.0;
                                        RenderUtil08 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    }
                                    catch (NoSuchElementException v13) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                try {
                                    EnumHolder136 = var15_10;
lbl122:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 != null) break block56;
                                    if (RenderUtil08 > 0) break block53;
                                }
                                catch (NoSuchElementException v14) {
                                    throw new NoSuchElementException();
                                }
                                RenderUtil08 = 1;
                                break block56;
                            }
                            RenderUtil08 = 0;
                        }
                        if (RenderUtil08 == 0) continue;
                        var19_13.add(var22_16);
                        if (var15_10 == null) continue;
                        break;
                    }
                    var16_9 = (List)var19_13;
                    var17_11 = false;
                    var18_12 = var16_9;
                    var19_13 = new ArrayList<E>();
                    if (var2_2 < 0L) break block50;
                    ReflectionUtil156 = false;
                }
                var20_14 = ReflectionUtil156;
            }
            var21_15 = var18_12;
            var22_17 = false;
            var23_18 = var21_15.iterator();
            while (var23_18.hasNext()) {
                block59: {
                    block58: {
                        var25_21 = var24_20 = var23_18.next();
                        var26_22 = false;
                        var27_23 = (EndCrystalEntity)var25_21;
                        var28_24 = false;
                        try {
                            try {
                                v15 = var15_10;
                                if (var2_2 > 0L) {
                                    if (v15 != null) break block57;
                                    v15 = var15_10;
                                }
                                if (v15 == null) {
                                }
                                break block58;
                            }
                            catch (NoSuchElementException v16) {
                                throw new NoSuchElementException();
                            }
                            v17 = EntityUtil16.X.c(var1Fixall, var1Fixall.W(var11_7, (Entity)var27_23), var4_3, false, var13_8, var27_23.age);
                            if (v17 == null) break block58;
                        }
                        catch (NoSuchElementException v18) {
                            throw new NoSuchElementException();
                        }
                        var29_25 = v17;
                        var30_26 = false;
                        v19 = new DamageData(var9_6, var27_23, var29_25);
                        break block59;
                    }
                    v19 = null;
                }
                if (v19 != null) {
                    var31_27 = v19;
                    var32_28 = false;
                    var19_13.add(var31_27);
                }
                if (var15_10 == null) continue;
                break;
            }
            if (var2_2 > 0L) {
                // empty if block
            }
        }
        return (List)var19_13;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Vec3d K(@NotNull Vec3d vec, @NotNull CrystalConfigState configState, long a, @NotNull Vec3d eyes) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [22[DOLOOP]], but top level block is 30[SIMPLE_IF_TAKEN]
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

    public static /* synthetic */ Vec3d a(long l10, EntityUtil16 el2, Vec3d vec3d, CrystalConfigState ej2, Vec3d vec3d2, int n10, Object object) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0xB4C2E3951D3L;
        long l13 = l11 ^ 0x6B0245851B82L;
        long l14 = l11 ^ 0x36AE62BE90B6L;
        if ((n10 & 4) != 0) {
            vec3d2 = InteractUtil.j.d(l14, (Entity)Mc.f(l12));
        }
        return el2.K(vec3d, ej2, l13, vec3d2);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final DamageComparatorResult c(@NotNull AutoCrystal $this$canAttackCrystal, @NotNull Vec3d pos, @NotNull CrystalConfigState configState, boolean secondaryCrystal, long a, int age) {
        block65: {
            block53: {
                block63: {
                    block64: {
                        block56: {
                            block57: {
                                block62: {
                                    block60: {
                                        block61: {
                                            block58: {
                                                block59: {
                                                    block54: {
                                                        block55: {
                                                            block52: {
                                                                block46: {
                                                                    block47: {
                                                                        block51: {
                                                                            block48: {
                                                                                block49: {
                                                                                    block50: {
                                                                                        EnumHolder135 = a = EntityUtil16.a ^ a;
                                                                                        var8_7 = EnumHolder135 ^ 123076624645222L;
                                                                                        var10_8 = EnumHolder135 ^ 111144921038996L;
                                                                                        var12_9 = EnumHolder135 ^ 102929757888148L;
                                                                                        var14_10 = EnumHolder135 ^ 103415353894144L;
                                                                                        var16_11 = EnumHolder135 ^ 76231945146371L;
                                                                                        var18_12 = EnumHolder135 ^ 58622038286409L;
                                                                                        var20_13 = EnumHolder135 ^ 106100709924849L;
                                                                                        var22_14 = EnumHolder135 ^ 98246819842928L;
                                                                                        Proxy = EnumHolder135 ^ 15581404832355L;
                                                                                        var24_15 = (int)(Proxy >>> 48);
                                                                                        var25_16 = (int)(Proxy << 16 >>> 48);
                                                                                        var26_17 = (int)(Proxy << 32 >>> 32);
                                                                                        Intrinsics.checkNotNullParameter($this$canAttackCrystal, (String)EntityUtil16.a("a", (int)12552, (long)(1121966487342260646L ^ a)));
                                                                                        Intrinsics.checkNotNullParameter(pos, (String)EntityUtil16.a("a", (int)27789, (long)(8829164598496951334L ^ a)));
                                                                                        ShaderManager = ReflectionInterop.a("A", (long)-2481986522446555499L, (long)a);
                                                                                        Intrinsics.checkNotNullParameter(configState, (String)EntityUtil16.a("a", (int)32295, (long)(6486211229392334474L ^ a)));
                                                                                        var32_18 = ShaderManager;
                                                                                        Internal36 = BlockPos.ofFloored((Position)((Position)pos.add(0.0, -0.1, 0.0)));
                                                                                        Intrinsics.checkNotNullExpressionValue(Internal36, (String)EntityUtil16.a("a", (int)3811, (long)(6778059383598161478L ^ a)));
                                                                                        var33_19 = Internal36;
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        ReflectionUtil156 = $this$canAttackCrystal.AZ(var10_8);
                                                                                                        if (var32_18 != null) break block46;
                                                                                                        if (ReflectionUtil156 == 0) break block47;
                                                                                                    }
                                                                                                    catch (NoSuchElementException EnumHolder136) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    EnumHolder137 = age;
                                                                                                    ReflectionUtil157 = $this$canAttackCrystal.AE();
                                                                                                    RenderUtil08 = 4;
                                                                                                    if (a < 0L) break block48;
                                                                                                    ReflectionUtil157 = ReflectionUtil157 % RenderUtil08;
                                                                                                    if (var32_18 != null) break block49;
                                                                                                }
                                                                                                catch (NoSuchElementException ItemUtil10) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }
                                                                                                if (ReflectionUtil157 != 0) break block50;
                                                                                            }
                                                                                            catch (NoSuchElementException v10) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                            v11 = WatermarkWidget;
                                                                                            break block51;
                                                                                        }
                                                                                        catch (NoSuchElementException v12) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                    }
                                                                                    ReflectionUtil157 = 0;
                                                                                }
                                                                                RenderUtil08 = 1;
                                                                            }
                                                                            var27_20 = null;
                                                                            var28_21 = 4;
                                                                            var29_22 = false;
                                                                            var30_23 = RenderUtil08;
                                                                            var31_24 = ReflectionUtil157;
                                                                            v11 = ReflectionUtil69.R(var22_14, var31_24, var30_23, var29_22, var28_21, var27_20);
                                                                        }
                                                                        try {
                                                                            if (EnumHolder137 < v11) {
                                                                                return null;
                                                                            }
                                                                        }
                                                                        catch (NoSuchElementException v13) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                    }
                                                                    ReflectionUtil156 = configState.I();
                                                                }
                                                                try {
                                                                    try {
                                                                        v14 = var32_18;
                                                                        if (a >= 0L) {
                                                                            if (v14 != null) break block52;
                                                                            if (ReflectionUtil156 != 0) break block53;
                                                                        }
                                                                        ** GOTO lbl104
                                                                    }
                                                                    catch (NoSuchElementException v15) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    ReflectionUtil156 = (int)MoveFix.J.Z(var18_12);
                                                                }
                                                                catch (NoSuchElementException v16) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    v14 = var32_18;
lbl104:
                                                                    // WatermarkWidget sources

                                                                    if (v14 != null) break block54;
                                                                    if (ReflectionUtil156 == 0) break block55;
                                                                }
                                                                catch (NoSuchElementException v17) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                ReflectionUtil156 = var33_19.up().getY();
                                                                break block54;
                                                            }
                                                            catch (NoSuchElementException v18) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        ReflectionUtil156 = var33_19.getY();
                                                    }
                                                    var34_25 = ReflectionUtil156;
                                                    var35_26 = pos;
                                                    try {
                                                        cfr_temp_0 = Mc.f((long)var12_9).getEyePos().y - (double)var34_25;
                                                        v19 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        v20 = var32_18;
                                                        if (a >= 0L) {
                                                            if (v20 != null) break block56;
                                                            if (v19 <= 0) break block57;
                                                        }
                                                        ** GOTO lbl208
                                                    }
                                                    catch (NoSuchElementException v21) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    var37_27 = RayTraceUtil.i();
                                                    var38_28 = false;
                                                    var39_29 = var37_27.iterator();
                                                    try {
                                                        try {
                                                            v22 = var39_29;
                                                            if (var32_18 != null) break block58;
                                                            if (v22.hasNext()) break block59;
                                                        }
                                                        catch (NoSuchElementException v23) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        throw new NoSuchElementException();
                                                    }
                                                    catch (NoSuchElementException v24) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                v22 = var39_29.next();
                                            }
                                            var40_30 /* !! */  = v22;
                                            try {
                                                try {
                                                    v25 = var39_29;
                                                    if (var32_18 != null) break block60;
                                                    if (v25.hasNext()) break block61;
                                                }
                                                catch (NoSuchElementException v26) {
                                                    throw new NoSuchElementException();
                                                }
                                                v27 = var40_30 /* !! */ ;
                                                break block62;
                                            }
                                            catch (NoSuchElementException v28) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        v25 = var40_30 /* !! */ ;
                                    }
                                    var41_31 = (Vec3d)v25;
                                    var42_33 = false;
                                    var41_32 = MovementEngine.v.y(new Vec3d((double)var33_19.getX() + var41_31.x, (double)var33_19.getY() + var41_31.y + 1.0, (double)var33_19.getZ() + var41_31.z), var14_10);
                                    block38: while (true) {
                                        var42_34 = var39_29.next();
                                        var43_36 = (Vec3d)var42_34;
                                        var44_37 = false;
                                        var43_35 = MovementEngine.v.y(new Vec3d((double)var33_19.getX() + var43_36.x, (double)var33_19.getY() + var43_36.y + 1.0, (double)var33_19.getZ() + var43_36.z), var14_10);
                                        if (Float.compare(var41_32, var43_35) <= 0) ** GOTO lbl192
                                        v29 /* !! */  = var42_34;
                                        block39: while (true) {
                                            var40_30 /* !! */  = v29 /* !! */ ;
                                            do {
                                                var41_32 = var43_35;
lbl192:
                                                // WatermarkWidget sources

                                                if (var39_29.hasNext()) continue block38;
                                                v29 /* !! */  = var32_18;
                                                if (a <= 0L) continue block39;
                                            } while (v29 /* !! */  != null);
                                            break;
                                        }
                                        break;
                                    }
                                    v27 = var40_30 /* !! */ ;
                                }
                                var36_38 = (Vec3d)v27;
                                var35_26 = new Vec3d((double)var33_19.getX() + var36_38.x, (double)var33_19.getY() + 1.0, (double)var33_19.getZ() + var36_38.z);
                            }
                            v19 = (double)configState.U();
                        }
                        try {
                            try {
                                try {
                                    if (a < 0L) break block63;
                                    v20 = var32_18;
lbl208:
                                    // WatermarkWidget sources

                                    if (v20 != null) break block63;
                                    if (v19 == false) break block64;
                                }
                                catch (NoSuchElementException v30) {
                                    throw new NoSuchElementException();
                                }
                                if (ReflectionUtil140.j.m((short)var24_15, pos, (short)var25_16, var26_17, var35_26)) break block65;
                            }
                            catch (NoSuchElementException v31) {
                                throw new NoSuchElementException();
                            }
                            return null;
                        }
                        catch (NoSuchElementException v32) {
                            throw new NoSuchElementException();
                        }
                    }
                    cfr_tempFixall = var35_26.squaredDistanceTo(InteractUtil.j.d(var20_13, (Entity)Mc.f(var12_9))) - (double)(configState.F() * configState.F());
                    v19 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                }
                try {
                    if (v19 > 0) {
                        return null;
                    }
                    break block65;
                }
                catch (NoSuchElementException v33) {
                    throw new NoSuchElementException();
                }
            }
            try {
                if (EntityUtil16.a(var8_7, this, pos, configState, null, 4, null) == null) {
                    return null;
                }
            }
            catch (NoSuchElementException v34) {
                throw new NoSuchElementException();
            }
        }
        return EntityUtil30.S($this$canAttackCrystal, var33_19, configState, var16_11, secondaryCrystal, false, false);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil16.a = KeyCombiner.a(5180412481439873617L, 3537777363816415350L, MethodHandles.lookup().lookupClass()).a(236133681257782L);
                    EntityUtil16.d = new HashMap<K, V>(13);
                    var5 = EntityUtil16.a ^ 119463471158546L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[9];
                    var12_4 = 0;
                    var11_5 = "y\u0092\u00ac\u001a,\u00fc\u0018\u009d\u00b2\u009c\u00f9\u0011\u00d7\u0013\u001e&;\u00b7\u00f0\u00ec:\u0089\u0095\u00a5\u0002\u00b9\n\u0089\u00a2*\u00915\u0010\u00e9Q\u00a0\u0001N~1z\\\u001b~ \"i\u00de\u00eb \u00d5C\u00bbWJ\u0092xE*\u00e4\u001e9`n/\" \"\u00d7!\u0087\u00ad!\u0004M)OBFSTR\u00ac\u0006\u00daz\u0010\u00d9\u00c3\u009e;^\u00e7\u009eP\u00b01U\u00b0\u00d6:\u00e1\u001a\u0010\u00baM\u00dc\u0003=\u00fd\u0084\u00e5\u00ff\u00c6>2O\u00cf\u00c98\u0010\u00b3\u0006\u0096\u00d9T\f\u00bb\u008c\u0089s\u00bb\u00de\u0002\u0010\\\u00fc\u0010\u0006z\u00e9|\u0013\u00a1\u00e8\u0003l\u00f8{H\u00f0T\u0007\u00af";
                    var13_6 = "y\u0092\u00ac\u001a,\u00fc\u0018\u009d\u00b2\u009c\u00f9\u0011\u00d7\u0013\u001e&;\u00b7\u00f0\u00ec:\u0089\u0095\u00a5\u0002\u00b9\n\u0089\u00a2*\u00915\u0010\u00e9Q\u00a0\u0001N~1z\\\u001b~ \"i\u00de\u00eb \u00d5C\u00bbWJ\u0092xE*\u00e4\u001e9`n/\" \"\u00d7!\u0087\u00ad!\u0004M)OBFSTR\u00ac\u0006\u00daz\u0010\u00d9\u00c3\u009e;^\u00e7\u009eP\u00b01U\u00b0\u00d6:\u00e1\u001a\u0010\u00baM\u00dc\u0003=\u00fd\u0084\u00e5\u00ff\u00c6>2O\u00cf\u00c98\u0010\u00b3\u0006\u0096\u00d9T\f\u00bb\u008c\u0089s\u00bb\u00de\u0002\u0010\\\u00fc\u0010\u0006z\u00e9|\u0013\u00a1\u00e8\u0003l\u00f8{H\u00f0T\u0007\u00af".length();
                    var10_7 = 32;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = EntityUtil16.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00f8\u00e4\u00d6J\u00d0\u00ee\u00ff\u00a3\u00e4q1\u000f\u00e6^\u008e\u00b4\u00bf\u00c1n\u0083\u00a3\u00d5\u00c4\u00c1 \f\u0081\u0007\"~K:\u00da\u00df\u00a2\u0088'~\u00f46\u00d1)\u0089\u00e2\u009f\u00d0\u009d\u00a0`9\u00a1\u0086Ak\u00ech\u0013";
                        var13_6 = "\u00f8\u00e4\u00d6J\u00d0\u00ee\u00ff\u00a3\u00e4q1\u000f\u00e6^\u008e\u00b4\u00bf\u00c1n\u0083\u00a3\u00d5\u00c4\u00c1 \f\u0081\u0007\"~K:\u00da\u00df\u00a2\u0088'~\u00f46\u00d1)\u0089\u00e2\u009f\u00d0\u009d\u00a0`9\u00a1\u0086Ak\u00ech\u0013".length();
                        var10_7 = 24;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = EntityUtil16.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            EntityUtil16.b = var14_3;
            EntityUtil16.c = new String[9];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -7223504422347960298L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityUtil16.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        EntityUtil16.X = new EntityUtil16();
    }

    private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
        return noSuchElementException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4C33;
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
                throw new RuntimeException("su/catlean/EntityUtil16", exception);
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
            EntityUtil16.c[n11] = EntityUtil16.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil16.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil16.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

