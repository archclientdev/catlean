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
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.CrystalConfigState;
import su.catlean.KeyCombiner;
import su.catlean.AntiKnockBack;
import su.catlean.DamageComparatorResult;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.DamageData;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil31;

public final class EntityUtil30 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    /*
     * Exception decompiling
     */
    @Nullable
    public static final DamageData y(@NotNull CrystalConfigState configState, long a, @NotNull List clearedList) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [85[DOLOOP], 83[UNCONDITIONALDOLOOP]], but top level block is 19[TRYBLOCK]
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
     */
    private static final boolean s(float var0, int var1Fixall, char var2_2, float var3_3, int var4_4, CrystalConfigState var5_5) {
        block14: {
            block15: {
                block23: {
                    block21: {
                        block22: {
                            block20: {
                                block18: {
                                    block19: {
                                        block16: {
                                            block17: {
                                                var6_6 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var4_4 << 48 >>> 48) ^ EntityUtil30.a;
                                                var8_7 = var6_6 ^ 36031943646232L;
                                                var10_8 = ReflectionInterop.a("A", (long)-6963111996040585404L, (long)var6_6);
                                                try {
                                                    EnumHolder135 = var5_5.x();
                                                    if (var10_8 == false) break block14;
                                                    if (!EnumHolder135) break block15;
                                                }
                                                catch (NoSuchElementException Proxy) {
                                                    throw new NoSuchElementException();
                                                }
                                                var11_9 = var5_5.O().getHealth() + var5_5.O().getAbsorptionAmount();
                                                var12_10 = Mc.f(var8_7).getHealth() + Mc.f(var8_7).getAbsorptionAmount();
                                                try {
                                                    cfr_temp_0 = var0 * (float)var5_5.g() - var11_9;
                                                    ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    if (var10_8 == false) break block16;
                                                    if (ShaderManager <= 0) break block17;
                                                }
                                                catch (NoSuchElementException Internal36) {
                                                    throw new NoSuchElementException();
                                                }
                                                ShaderManager = (float)true;
                                                break block16;
                                            }
                                            ShaderManager = (float)false;
                                        }
                                        var13_11 = ShaderManager;
                                        try {
                                            ReflectionUtil156 = var3_3 == var12_10 ? 0 : (var3_3 < var12_10 ? -1 : 1);
                                            if (var10_8 == false) break block18;
                                            if (ReflectionUtil156 >= 0) break block19;
                                        }
                                        catch (NoSuchElementException EnumHolder136) {
                                            throw new NoSuchElementException();
                                        }
                                        ReflectionUtil156 = (float)true;
                                        break block18;
                                    }
                                    ReflectionUtil156 = (float)false;
                                }
                                var14_12 = ReflectionUtil156;
                                try {
                                    cfr_tempFixall = var3_3 - var5_5.J();
                                    EnumHolder137 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                    ReflectionUtil157 = var10_8;
                                    if (var2_2 >= '\u0000') {
                                        if (ReflectionUtil157 == false) break block20;
                                        if (EnumHolder137 <= 0) break block21;
                                    }
                                    ** GOTO lbl64
                                }
                                catch (NoSuchElementException RenderUtil08) {
                                    throw new NoSuchElementException();
                                }
                                EnumHolder137 = var13_11;
                            }
                            try {
                                ReflectionUtil157 = var10_8;
lbl64:
                                // WatermarkWidget sources

                                if (var2_2 > '\u0000') {
                                    if (ReflectionUtil157 == false) break block22;
                                    if (EnumHolder137 == false) break block21;
                                }
                                ** GOTO lbl77
                            }
                            catch (NoSuchElementException ItemUtil10) {
                                throw new NoSuchElementException();
                            }
                            EnumHolder137 = var14_12;
                        }
                        try {
                            ReflectionUtil157 = var10_8;
lbl77:
                            // WatermarkWidget sources

                            if (ReflectionUtil157 == false) break block23;
                            if (EnumHolder137 == false) break block21;
                        }
                        catch (NoSuchElementException v10) {
                            throw new NoSuchElementException();
                        }
                        EnumHolder137 = (float)true;
                        break block23;
                    }
                    EnumHolder137 = (float)false;
                }
                return (boolean)EnumHolder137;
            }
            EnumHolder135 = false;
        }
        return EnumHolder135;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final boolean k(float var0, char var1Fixall, long var2_2, CrystalConfigState var4_3) {
        block112: {
            block111: {
                block110: {
                    block100: {
                        block101: {
                            block106: {
                                block104: {
                                    block105: {
                                        block102: {
                                            block98: {
                                                block99: {
                                                    block96: {
                                                        block97: {
                                                            block93: {
                                                                block94: {
                                                                    block95: {
                                                                        block92: {
                                                                            block90: {
                                                                                block91: {
                                                                                    block88: {
                                                                                        block89: {
                                                                                            EnumHolder135 = var5_4 = ((long)var1Fixall << 48 | var2_2 << 16 >>> 16) ^ EntityUtil30.a;
                                                                                            var7_5 = EnumHolder135 ^ 137698569954383L;
                                                                                            Proxy = EnumHolder135 ^ 7663396021478L;
                                                                                            var9_6 = (int)(Proxy >>> 48);
                                                                                            var10_7 = (int)(Proxy << 16 >>> 32);
                                                                                            var11_8 = (int)(Proxy << 48 >>> 48);
                                                                                            ShaderManager = EnumHolder135 ^ 84670979627614L;
                                                                                            var12_9 = (int)(ShaderManager >>> 48);
                                                                                            var13_10 = (int)(ShaderManager << 16 >>> 48);
                                                                                            var14_11 = (int)(ShaderManager << 32 >>> 32);
                                                                                            var15_12 = EnumHolder135 ^ 104923475062337L;
                                                                                            var17_13 = EnumHolder135 ^ 21552186793370L;
                                                                                            var20_14 = var4_3.O().getHealth() + var4_3.O().getAbsorptionAmount();
                                                                                            var19_15 = ReflectionInterop.a("A", (long)2482922517365974000L, (long)var5_4);
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        cfr_temp_0 = (double)var0 - 0.6;
                                                                                                        Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                        if (var19_15 != false) break block88;
                                                                                                        if (Internal36 < 0) break block89;
                                                                                                    }
                                                                                                    catch (NoSuchElementException ReflectionUtil156) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    EnumHolder136 = var4_3.M();
                                                                                                    EnumHolder137 = var19_15;
                                                                                                    if (var1Fixall >= '\u0000') {
                                                                                                        if (EnumHolder137 != false) break block90;
                                                                                                    }
                                                                                                    ** GOTO lbl57
                                                                                                }
                                                                                                catch (NoSuchElementException ReflectionUtil157) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }
                                                                                                if (EnumHolder136) break block91;
                                                                                            }
                                                                                            catch (NoSuchElementException RenderUtil08) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                        }
                                                                                        Internal36 = (double)false;
                                                                                    }
                                                                                    return (boolean)Internal36;
                                                                                }
                                                                                cfr_tempFixall = var0 * (float)var4_3.g() - var20_14;
                                                                                EnumHolder136 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    EnumHolder137 = var19_15;
lbl57:
                                                                                    // WatermarkWidget sources

                                                                                    if (var1Fixall >= '\u0000') {
                                                                                        if (EnumHolder137 != false) break block92;
                                                                                        if (EnumHolder136 <= false) break block93;
                                                                                    }
                                                                                    ** GOTO lbl78
                                                                                }
                                                                                catch (NoSuchElementException ItemUtil10) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                cfr_temp_2 = var0 - 4.0f;
                                                                                EnumHolder136 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                                            }
                                                                            catch (NoSuchElementException v10) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    EnumHolder137 = var19_15;
lbl78:
                                                                                    // WatermarkWidget sources

                                                                                    if (EnumHolder137 != false) break block94;
                                                                                    if (EnumHolder136 > false) break block95;
                                                                                }
                                                                                catch (NoSuchElementException v11) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                EnumHolder136 = Aura.B.Y(var7_5);
                                                                                if (var19_15 != false) break block94;
                                                                            }
                                                                            catch (NoSuchElementException v12) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            if (EnumHolder136) break block93;
                                                                        }
                                                                        catch (NoSuchElementException v13) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                    }
                                                                    EnumHolder136 = true;
                                                                }
                                                                return EnumHolder136;
                                                            }
                                                            block66: for (ItemStack var22_17 : EntityUtil31.V(var4_3.O(), var17_13)) {
                                                                v14 = Intrinsics.areEqual(var22_17.getItem(), Items.AIR);
                                                                do {
                                                                    v15 = var19_15;
                                                                    do {
                                                                        if (v15 == false) {
                                                                            if (v14 != 0) continue block66;
                                                                            cfr_temp_3 = (float)(var22_17.getMaxDamage() - var22_17.getDamage()) / (float)var22_17.getMaxDamage() * (float)((int)EntityUtil30.e) - var4_3.K();
                                                                            v14 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                                        }
                                                                        if (v14 >= 0) continue block66;
                                                                        v16 = true;
                                                                        v15 = var19_15;
                                                                    } while (var1Fixall < '\u0000');
                                                                } while (v15 != false);
                                                                return v16;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v17 = var4_3.R();
                                                                            if (var19_15 != false) break block96;
                                                                            if (v17) {
                                                                            }
                                                                            break block97;
                                                                        }
                                                                        catch (NoSuchElementException v18) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        v17 = Intrinsics.areEqual(Mc.i((char)var9_6, var10_7, (short)var11_8).getBlockState(BlockPos.ofFloored((Position)((Position)AntiKnockBack.Y.W(var15_12, (Entity)var4_3.O())))).getBlock(), Blocks.NETHER_PORTAL);
                                                                        v19 = var19_15;
                                                                        if (var1Fixall >= '\u0000') {
                                                                            if (v19 != false) break block96;
                                                                        }
                                                                        ** GOTO lbl160
                                                                    }
                                                                    catch (NoSuchElementException v20) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    if (!v17) break block97;
                                                                }
                                                                catch (NoSuchElementException v21) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                return true;
                                                            }
                                                            catch (NoSuchElementException v22) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        v17 = var4_3.T();
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v19 = var19_15;
lbl160:
                                                                    // WatermarkWidget sources

                                                                    if (v19 != false) break block98;
                                                                    if (!v17) break block99;
                                                                }
                                                                catch (NoSuchElementException v23) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                v17 = AutoCrystal.V.AU((short)var12_9, (short)var13_10, var14_11);
                                                                v24 = var19_15;
                                                                if (var2_2 > 0L) {
                                                                    if (v24 != false) break block98;
                                                                }
                                                                ** GOTO lbl195
                                                            }
                                                            catch (NoSuchElementException v25) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            if (!v17) break block99;
                                                        }
                                                        catch (NoSuchElementException v26) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        return true;
                                                    }
                                                    catch (NoSuchElementException v27) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                v17 = var4_3.v();
                                            }
                                            try {
                                                try {
                                                    try {
                                                        v24 = var19_15;
lbl195:
                                                        // WatermarkWidget sources

                                                        if (v24 != false) break block100;
                                                        if (!v17) break block101;
                                                    }
                                                    catch (NoSuchElementException v28) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    v17 = var4_3.O().isHolding(Items.BOW);
                                                    v29 = var19_15;
                                                    if (var2_2 >= 0L) {
                                                        if (v29 != false) break block100;
                                                    }
                                                    ** GOTO lbl369
                                                }
                                                catch (NoSuchElementException v30) {
                                                    throw new NoSuchElementException();
                                                }
                                                if (!v17) break block101;
                                            }
                                            catch (NoSuchElementException v31) {
                                                throw new NoSuchElementException();
                                            }
                                            var21_16 = var4_3.V();
                                            var22_18 = false;
                                            var23_19 = var21_16;
                                            var24_20 /* !! */  = new ArrayList<E>();
                                            var25_21 = false;
                                            var26_23 = var23_19.iterator();
                                            block69: while (var26_23.hasNext()) {
                                                v32 /* !! */  = var26_23.next();
                                                while (true) {
                                                    block103: {
                                                        var27_25 = v32 /* !! */ ;
                                                        try {
                                                            try {
                                                                v33 = var27_25 instanceof ArrowEntity;
                                                                if (var1Fixall < '\u0000' || var19_15 != false) break block102;
                                                                if (var19_15 != false) break block103;
                                                            }
                                                            catch (NoSuchElementException v34) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            if (!v33) continue block69;
                                                        }
                                                        catch (NoSuchElementException v35) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        var24_20 /* !! */ .add(var27_25);
                                                    }
                                                    if (var19_15 == false) continue block69;
                                                    break;
                                                }
                                                break;
                                            }
                                            var21_16 = (List)var24_20 /* !! */ ;
                                            v33 = false;
                                            if (var2_2 >= 0L) {
                                                var22_18 = v33;
                                                try {
                                                    v32 /* !! */  = var21_16;
                                                    if (var1Fixall < '\u0000') ** continue;
                                                    if (var19_15 != false) break block104;
                                                    v33 = v32 /* !! */  instanceof Collection;
                                                }
                                                catch (NoSuchElementException v36) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (!v33) break block105;
                                                    v37 = (Collection)var21_16;
                                                    if (var19_15 != false) break block104;
                                                }
                                                catch (NoSuchElementException v38) {
                                                    throw new NoSuchElementException();
                                                }
                                                if (!v37.isEmpty()) break block105;
                                            }
                                            catch (NoSuchElementException v39) {
                                                throw new NoSuchElementException();
                                            }
                                            v40 = false;
                                            break block106;
                                        }
                                        catch (NoSuchElementException v41) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    v37 = var21_16;
                                }
                                var23_19 = v37.iterator();
                                block71: while (var23_19.hasNext()) {
                                    var24_20 /* !! */  = var23_19.next();
                                    var25_22 = (ArrowEntity)var24_20 /* !! */ ;
                                    var26_24 = false;
                                    v42 = var25_22.age;
                                    do {
                                        v43 = var19_15;
                                        do {
                                            block109: {
                                                block107: {
                                                    block108: {
                                                        if (v43 == false) {
                                                            try {
                                                                if (v42 >= 5) break block107;
                                                                cfr_temp_4 = AntiKnockBack.Y.W((long)var15_12, (Entity)((Entity)var25_22)).y - var4_3.O().getY();
                                                                v42 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                            }
                                                            catch (NoSuchElementException v44) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                v45 = var19_15;
                                                                if (var1Fixall >= '\u0000') {
                                                                    if (v45 != false) break block108;
                                                                    if (v42 <= 0) break block107;
                                                                }
                                                                ** GOTO lbl334
                                                            }
                                                            catch (NoSuchElementException v46) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            cfr_temp_5 = var4_3.O().getEyePos().squaredDistanceTo(AntiKnockBack.Y.W(var15_12, (Entity)var25_22)) - 9.0;
                                                            v42 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NoSuchElementException v47) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    try {
                                                        v45 = var19_15;
lbl334:
                                                        // WatermarkWidget sources

                                                        if (v45 != false) break block109;
                                                        if (v42 >= 0) break block107;
                                                    }
                                                    catch (NoSuchElementException v48) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    v42 = 1;
                                                    break block109;
                                                }
                                                v42 = 0;
                                            }
                                            if (v42 == 0) continue block71;
                                            v49 = true;
                                            v43 = var19_15;
                                        } while (var1Fixall < '\u0000');
                                    } while (v43 != false);
                                    break block106;
                                }
                                v40 = false;
                            }
                            try {
                                if (var2_2 >= 0L) {
                                    if (!v40) break block101;
                                    v40 = true;
                                }
                                return v40;
                            }
                            catch (NoSuchElementException v50) {
                                throw new NoSuchElementException();
                            }
                        }
                        v17 = (cfr_temp_6 = var20_14 - var4_3.s()) == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                    }
                    try {
                        try {
                            v29 = var19_15;
lbl369:
                            // WatermarkWidget sources

                            if (var2_2 > 0L) {
                                if (v29 != false) break block110;
                                if (v17 > false) break block111;
                            }
                            ** GOTO lbl387
                        }
                        catch (NoSuchElementException v51) {
                            throw new NoSuchElementException();
                        }
                        v17 = Aura.B.Y(var7_5);
                    }
                    catch (NoSuchElementException v52) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    v29 = var19_15;
lbl387:
                    // WatermarkWidget sources

                    if (v29 != false) break block112;
                    if (v17) break block111;
                }
                catch (NoSuchElementException v53) {
                    throw new NoSuchElementException();
                }
                v17 = true;
                break block112;
            }
            v17 = false;
        }
        return v17;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public static final DamageComparatorResult S(@NotNull AutoCrystal $this$compareDamages, @NotNull BlockPos pos, @NotNull CrystalConfigState configState, long a, boolean ignoreMinDamage, boolean place, boolean basePlace) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [57[DOLOOP]], but top level block is 19[TRYBLOCK]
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
    private static final boolean r(float var0, float var1Fixall, boolean var2_2, long var3_3, CrystalConfigState var5_4) {
        block15: {
            block16: {
                block13: {
                    block14: {
                        block11: {
                            block12: {
                                var6_5 = (var3_3 = EntityUtil30.a ^ var3_3) ^ 29797728896442L;
                                var8_6 = ReflectionInterop.a("A", (long)-4108350122415028506L, (long)var3_3);
                                try {
                                    try {
                                        EnumHolder135 = var2_2;
                                        if (var8_6 == false) break block11;
                                        if (!EnumHolder135) break block12;
                                    }
                                    catch (NoSuchElementException Proxy) {
                                        throw new NoSuchElementException();
                                    }
                                    return true;
                                }
                                catch (NoSuchElementException ShaderManager) {
                                    throw new NoSuchElementException();
                                }
                            }
                            cfr_temp_0 = var1Fixall - (Mc.f(var6_5).getHealth() + Mc.f(var6_5).getAbsorptionAmount());
                            EnumHolder135 = (boolean)(cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1));
                        }
                        try {
                            try {
                                Internal36 = var8_6;
                                if (var3_3 >= 0L) {
                                    if (Internal36 == false) break block13;
                                    if (EnumHolder135 <= false) break block14;
                                }
                                ** GOTO lbl46
                            }
                            catch (NoSuchElementException ReflectionUtil156) {
                                throw new NoSuchElementException();
                            }
                            return false;
                        }
                        catch (NoSuchElementException EnumHolder136) {
                            throw new NoSuchElementException();
                        }
                    }
                    cfr_tempFixall = var0 / var1Fixall - var5_4.o();
                    EnumHolder135 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                }
                try {
                    Internal36 = var8_6;
lbl46:
                    // WatermarkWidget sources

                    if (Internal36 == false) break block15;
                    if (EnumHolder135 < false) break block16;
                }
                catch (NoSuchElementException EnumHolder137) {
                    throw new NoSuchElementException();
                }
                EnumHolder135 = true;
                break block15;
            }
            EnumHolder135 = false;
        }
        return EnumHolder135;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil30.a = KeyCombiner.a(4719824559494631322L, 5221258630233665979L, MethodHandles.lookup().lookupClass()).a(244775554234947L);
                    EntityUtil30.d = new HashMap<K, V>(13);
                    var5 = EntityUtil30.a ^ 13122822216293L;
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
                    var11_5 = "\u0005\u0005\u00b22\nom\u00b8\u0099_\u00d1\u008b\u000f\u00f8\u00f6\u009d!sLN\u001a\u00b5\u00c7\t\u00af\u009dc\u00eb\u009d\u00e1\u00da\u00f8 \u0002\u00f3\u00c8\u001e\u00b4c\u0084\u00ad\u001d_\u0007G\u00a1\u00b7\u00fa\u00cd\u00c36`\u009e\u008ba\u00b1\u0091\u00cf\u00e4G\u00b5\u00c1#\u0003\u00bf\u0080_\u00a1\u00bc\u00a1v\u00a4h\u000f\u0004\u00ecet\u00dc\u00ff\u0000J\b\u0007\u0098m1\u00a4\u0093\u00f9K\u00d0M6\u00e2\u00a0\r\u00a6\u0013\fN\u00f2\u00ffX*\u00cf\u0094\u00e7\u001e\u00f3\u0004EI\u00dbH\u00c2*\u00ac~\u0091\u000f\u00f3\u00be\u00b4\u0019\u0094\u00c5\u0012\u00c2\u00ce\u0090\u00e5$\u000e\u00f8y\t\u000bW\u008aU\u009b\u0011r\u00e13\u00bbeta\u00ea\u0091\u0002\u00b0\u0017\u00be{\u00b9X|\u001e\u00ab\u00f04\u00c0\u00dd\"\u001a\u00f2\u00ffp\u00f4%\u00fd\u0095Qy\u00fdO\u0004\u00ea\u00d0_$Q\u00d01\u00f0\u00f9\u008b\u0087o\u0082\u00ce\u0010o\u00b3\u00b3\u0005\u0099Z]\u00a6\u008a\u00f8H[\u0081d\u00dd\u008c(\u00be\u0084\u00c7Z\b\u0096\u0095\u00cf\u0096\u001c\u00ccU(\u0012=\u0010C\u00f8\u00a4i1\u00d7dM!=P\u00022\u0017\u00c4\u0086ViT\u00d5\u00d3\"PS(\u0093\u001a\u0086JP|\u00a6C\u0082\u0094g\u00d7\\\u00e2\u000f\u0016+!\u008b\u0001\u00d9\u00ed\u00d2O\u00fa\u0013\u00ea\bOt\u00a2\u008f\u0099f\u008e\u009f=\u0095\u00f4\u00ad\u0018i=A\u0015Mt\u00f7\u00d5S\u00e6\u0089\u00d3C\u0013[\u0092\u0011\u0084\u00c9\u00d4\u00fa\u00dcWm";
                    var13_6 = "\u0005\u0005\u00b22\nom\u00b8\u0099_\u00d1\u008b\u000f\u00f8\u00f6\u009d!sLN\u001a\u00b5\u00c7\t\u00af\u009dc\u00eb\u009d\u00e1\u00da\u00f8 \u0002\u00f3\u00c8\u001e\u00b4c\u0084\u00ad\u001d_\u0007G\u00a1\u00b7\u00fa\u00cd\u00c36`\u009e\u008ba\u00b1\u0091\u00cf\u00e4G\u00b5\u00c1#\u0003\u00bf\u0080_\u00a1\u00bc\u00a1v\u00a4h\u000f\u0004\u00ecet\u00dc\u00ff\u0000J\b\u0007\u0098m1\u00a4\u0093\u00f9K\u00d0M6\u00e2\u00a0\r\u00a6\u0013\fN\u00f2\u00ffX*\u00cf\u0094\u00e7\u001e\u00f3\u0004EI\u00dbH\u00c2*\u00ac~\u0091\u000f\u00f3\u00be\u00b4\u0019\u0094\u00c5\u0012\u00c2\u00ce\u0090\u00e5$\u000e\u00f8y\t\u000bW\u008aU\u009b\u0011r\u00e13\u00bbeta\u00ea\u0091\u0002\u00b0\u0017\u00be{\u00b9X|\u001e\u00ab\u00f04\u00c0\u00dd\"\u001a\u00f2\u00ffp\u00f4%\u00fd\u0095Qy\u00fdO\u0004\u00ea\u00d0_$Q\u00d01\u00f0\u00f9\u008b\u0087o\u0082\u00ce\u0010o\u00b3\u00b3\u0005\u0099Z]\u00a6\u008a\u00f8H[\u0081d\u00dd\u008c(\u00be\u0084\u00c7Z\b\u0096\u0095\u00cf\u0096\u001c\u00ccU(\u0012=\u0010C\u00f8\u00a4i1\u00d7dM!=P\u00022\u0017\u00c4\u0086ViT\u00d5\u00d3\"PS(\u0093\u001a\u0086JP|\u00a6C\u0082\u0094g\u00d7\\\u00e2\u000f\u0016+!\u008b\u0001\u00d9\u00ed\u00d2O\u00fa\u0013\u00ea\bOt\u00a2\u008f\u0099f\u008e\u009f=\u0095\u00f4\u00ad\u0018i=A\u0015Mt\u00f7\u00d5S\u00e6\u0089\u00d3C\u0013[\u0092\u0011\u0084\u00c9\u00d4\u00fa\u00dcWm".length();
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
                        var14_3[var12_4++] = EntityUtil30.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "~\u00c8\u00e0\u009aCl\u0000\u00e8\u00f9Jl\u00fa\u00f4\u00eb.\u0012\u0018@\u00c8\u0019,\u00aa0\u0018\u0016\u00e9f\u00ec\u00fe\u0010\u001e\u00fd\u00ab\u00df{t\u00c84\u00b5b\u00b8";
                        var13_6 = "~\u00c8\u00e0\u009aCl\u0000\u00e8\u00f9Jl\u00fa\u00f4\u00eb.\u0012\u0018@\u00c8\u0019,\u00aa0\u0018\u0016\u00e9f\u00ec\u00fe\u0010\u001e\u00fd\u00ab\u00df{t\u00c84\u00b5b\u00b8".length();
                        var10_7 = 16;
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
                        var14_3[var12_4++] = EntityUtil30.a(var15_9).intern();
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
            EntityUtil30.b = var14_3;
            EntityUtil30.c = new String[9];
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
        var2_12 = 3750273654024568425L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityUtil30.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3DB;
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
                throw new RuntimeException("su/catlean/EntityUtil30", exception);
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
            EntityUtil30.c[n11] = EntityUtil30.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil30.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil30.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

