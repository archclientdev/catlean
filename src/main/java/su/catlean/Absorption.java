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
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.Internal07;
import su.catlean.ReflectionUtil39;
import su.catlean.MatrixUtil01;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionUtil107;
import su.catlean.EnumHolder105;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder115;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class Absorption
extends ModuleBase {
    @NotNull
    public static final Absorption O;
    static final KProperty[] l;
    @NotNull
    private static final LambdaFn41 M;
    @NotNull
    private static final LambdaFn43 w;
    private static final ThreadLocalRandom N;
    @NotNull
    private static final List k;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private Absorption(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x6A214597BAC1L;
        long cfr_ignored_0 = 0x4BC3EC4EED66993AL ^ l11;
        super(l12, "absorption", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder115 U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6254DA7BDC8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder115)((Object)M.k((short)n10, this, l[0], (short)n11, n12));
    }

    private final Color Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x16439B26E4B6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)w.k((short)n10, this, l[1], (short)n11, n12);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void w(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [20[DOLOOP]], but top level block is 21[WHILELOOP]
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
    @Flow
    private final void f(Render3DEvent var1Fixall) {
        block64: {
            block55: {
                block53: {
                    block52: {
                        EnumHolder135 = var2_2 = Absorption.b ^ 85056603715876L;
                        var4_3 = EnumHolder135 ^ 12533417593484L;
                        Proxy = EnumHolder135 ^ 5163623911616L;
                        var6_4 = (int)(Proxy >>> 48);
                        var7_5 = (int)(Proxy << 16 >>> 32);
                        var8_6 = (int)(Proxy << 48 >>> 48);
                        var9_7 = EnumHolder135 ^ 90338277914669L;
                        var11_8 = EnumHolder135 ^ 79445346595214L;
                        var13_9 = EnumHolder135 ^ 62952658331341L;
                        ShaderManager = EnumHolder135 ^ 77220953466278L;
                        var15_10 = (int)(ShaderManager >>> 48);
                        var16_11 = (int)(ShaderManager << 16 >>> 48);
                        var17_12 = (int)(ShaderManager << 32 >>> 32);
                        Internal36 = EnumHolder135 ^ 98558833479400L;
                        var18_13 = (int)(Internal36 >>> 48);
                        var19_14 = Internal36 << 16 >>> 16;
                        ReflectionUtil156 = EnumHolder135 ^ 129256639788075L;
                        var21_15 = (int)(ReflectionUtil156 >>> 32);
                        var22_16 = (int)(ReflectionUtil156 << 32 >>> 48);
                        var23_17 = (int)(ReflectionUtil156 << 48 >>> 48);
                        var24_18 = EnumHolder135 ^ 39131112035920L;
                        var26_19 = EnumHolder135 ^ 7211775201639L;
                        var28_20 = EnumHolder135 ^ 116447279214415L;
                        EnumHolder136 = EnumHolder135 ^ 130685602203382L;
                        var30_21 = (int)(EnumHolder136 >>> 32);
                        var31_22 = (int)(EnumHolder136 << 32 >>> 48);
                        var32_23 = (int)(EnumHolder136 << 48 >>> 48);
                        var33_24 = EnumHolder135 ^ 22092242394537L;
                        var35_25 = EnumHolder135 ^ 105361995302262L;
                        var37_26 = EnumHolder135 ^ 133653614507569L;
                        var39_27 = EnumHolder135 ^ 26461579035882L;
                        var41_28 = EnumHolder135 ^ 40279535237421L;
                        var43_29 = EnumHolder135 ^ 96368016714676L;
                        EnumHolder137 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).gameRenderer.getCamera();
                        4507457002648996516L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, "getMainCamera(...)");
                        var46_30 = EnumHolder137;
                        var45_31 = 0;
                        try {
                            try {
                                try {
                                    if (var45_31 != 0) break block52;
                                    ReflectionUtil157 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).world;
                                    if (ReflectionUtil157 == null) break block52;
                                }
                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if ((ReflectionUtil157 = ReflectionUtil157.getPlayers()) != null) break block53;
                            }
                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        catch (NoWhenBranchMatchedException v10) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    return;
                }
                var47_32 = ReflectionUtil157;
                var48_33 = var47_32.iterator();
                block39: while (true) {
                    v11 = var48_33.hasNext();
                    block40: while (v11 != 0) {
                        block62: {
                            block60: {
                                block61: {
                                    block58: {
                                        block59: {
                                            block57: {
                                                block54: {
                                                    block56: {
                                                        var49_35 = (AbstractClientPlayerEntity)var48_33.next();
                                                        try {
                                                            try {
                                                                try {
                                                                    v12 = var49_35;
                                                                    if (var45_31 != 0) break block54;
                                                                    v13 = Intrinsics.areEqual(v12, Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).player);
                                                                    if (var45_31 != 0) break block55;
                                                                }
                                                                catch (NoWhenBranchMatchedException v14) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (v13 == 0) break block56;
                                                            }
                                                            catch (NoWhenBranchMatchedException v15) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (var45_31 == 0) continue block39;
                                                        }
                                                        catch (NoWhenBranchMatchedException v16) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    v12 = var49_35;
                                                }
                                                var50_36 = RangesKt.coerceIn(v12.getAbsorptionAmount() / 16.0f, 0.0f, 1.0f);
                                                1792176604450271911L ^ var2_2;
                                                var51_39 = (int)((float)60 * var50_36);
                                                var53_42 = Absorption.k;
                                                var54_46 = 0;
                                                block41: for (T var56_52 : var53_42) {
                                                    v17 = var56_52;
                                                    do {
                                                        var57_55 = v17;
                                                        var58_58 = false;
                                                        v18 = var57_55.Q();
                                                        if (var45_31 == 0) {
                                                            try {
                                                                v18 = v18 == var49_35.getId() ? 1 : 0;
                                                            }
                                                            catch (NoWhenBranchMatchedException v19) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        if (v18 == 0) continue block41;
                                                        v17 = var56_52;
                                                    } while (var45_31 != 0);
                                                    break block57;
                                                }
                                                v17 = null;
                                            }
                                            var52_41 = v17;
                                            try {
                                                v20 = var52_41;
                                                if (var45_31 != 0) break block58;
                                                if (v20 != null) break block59;
                                            }
                                            catch (NoWhenBranchMatchedException v21) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            var53_42 = new ArrayList<E>();
                                            var54_46 = 0;
                                            while (var54_46 < var51_39) {
                                                var55_50 = var54_46++;
                                                var56_53 = false;
                                                6131482995842538477L ^ var2_2;
                                                ((Collection)var53_42).add(new ReflectionUtil39(Absorption.N.nextFloat() * 360.0f, 0.0f, Absorption.N.nextFloat() * 360.0f, 1.0f + Absorption.N.nextFloat() * 0.2f, 0.0f, 0.0f, var9_7, false, 0.0f, 0, 0, 1010, null));
                                                if (var45_31 != 0) continue block39;
                                                if (var45_31 == 0) continue;
                                            }
                                            var54_47 = Absorption.k;
                                            var54_47.add(new ReflectionUtil107(var49_35.getId(), (List)var53_42, (char)var18_13, var19_14));
                                            continue block39;
                                        }
                                        v20 = var52_41;
                                    }
                                    try {
                                        v22 = v20.O().size();
                                        v23 = var51_39;
                                        if (var45_31 != 0) break block60;
                                        if (v22 >= v23) break block61;
                                    }
                                    catch (NoWhenBranchMatchedException v24) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    var53_42 = var52_41.O();
                                    6575932539609479118L ^ var2_2;
                                    var53_42.add(new ReflectionUtil39(Absorption.N.nextFloat() * 360.0f, 0.0f, Absorption.N.nextFloat() * 360.0f, 1.0f + Absorption.N.nextFloat() * 0.2f, 0.0f, 0.0f, var9_7, false, 0.0f, 0, 0, 1010, null));
                                    if (var45_31 == 0) continue block39;
                                }
                                v22 = var52_41.O().size();
                                v23 = var51_39;
                            }
                            try {
                                if (var45_31 != 0) break block62;
                                if (v22 <= v23) continue block39;
                            }
                            catch (NoWhenBranchMatchedException v25) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v22 = var52_41.O().size();
                            v23 = var51_39;
                        }
                        var53_43 = v22 - v23;
                        var54_46 = 0;
                        var55_49 = var52_41.O();
                        var56_54 = false;
                        var57_55 = var55_49.iterator();
                        while (var57_55.hasNext()) {
                            block63: {
                                var58_59 = var57_55.next();
                                var59_60 = (ReflectionUtil39)var58_59;
                                var60_61 = false;
                                try {
                                    if (var45_31 != 0) break block63;
                                    v11 = var54_46++;
                                    if (var45_31 != 0) continue block40;
                                }
                                catch (NoWhenBranchMatchedException v26) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (v11 < var53_43) {
                                    var59_60.C(var59_60.p() + 5);
                                }
                            }
                            if (var45_31 == 0) continue;
                            break;
                        }
                        if (var45_31 != 0) break block39;
                        continue block39;
                    }
                    break;
                }
                var1Fixall.getStack().push();
                v27 = var1Fixall.getStack();
                v28 = RotationAxis.POSITIVE_Y.rotationDegrees(-var46_30.getYaw() + 180.0f);
                8327935518253983062L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v28, "rotationDegrees(...)");
                MatrixUtil01.A(v27, (Quaternionfc)v28, var33_24);
                v29 = var1Fixall.getStack();
                v30 = RotationAxis.POSITIVE_X.rotationDegrees(-var46_30.getPitch());
                356514602347406980L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v30, "rotationDegrees(...)");
                MatrixUtil01.A(v29, (Quaternionfc)v30, var33_24);
                v13 = 0;
            }
            var48_34 = v13;
            var49_35 = Absorption.k;
            var50_37 = false;
            var51_40 = var49_35.iterator();
            while (var51_40.hasNext()) {
                var52_41 = var51_40.next();
                var53_44 = (ReflectionUtil107)var52_41;
                var54_48 = false;
                var48_34 += var53_44.O().size();
                try {
                    if (var45_31 == 0 && var45_31 == 0) continue;
                    break;
                }
                catch (NoWhenBranchMatchedException v31) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            v32 = VertexFormats.POSITION_TEXTURE_COLOR;
            3651224754666279802L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(v32, "POSITION_TEX_COLOR");
            var49_35 = new PolygonRenderPass(v32, var48_34, false, 4, var35_25, null);
            var50_38 = Absorption.k.iterator();
            block46: while (true) {
                v33 = var50_38.hasNext();
                block47: while (v33 != 0) {
                    block65: {
                        var51_40 = (ReflectionUtil107)var50_38.next();
                        try {
                            try {
                                try {
                                    if (var45_31 != 0) break block64;
                                    if (var45_31 != 0) continue block46;
                                }
                                catch (NoWhenBranchMatchedException v34) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                v35 = Mc.i((char)var6_4, var7_5, (short)var8_6).getEntityById(var51_40.Q());
                                if (v35 != null) break block65;
                                continue block46;
                            }
                            catch (NoWhenBranchMatchedException v36) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        catch (NoWhenBranchMatchedException v37) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    var52_41 = v35;
                    var53_45 = RenderUtil.E.w(var52_41.lastX, var4_3, var52_41.getX());
                    var55_51 = RenderUtil.E.w(var52_41.lastY, var4_3, var52_41.getY()) + 1.0;
                    var57_57 = RenderUtil.E.w(var52_41.lastZ, var4_3, var52_41.getZ());
                    var59_60 = var51_40.O().iterator();
                    do {
                        if (var59_60.hasNext()) ** break;
                        continue block46;
                        var60_62 = (ReflectionUtil39)var59_60.next();
                        var61_63 = Math.toRadians(RenderUtil.E.j(var43_29, var60_62.B(), var60_62.G()));
                        var63_64 = Math.toRadians(var60_62.y());
                        var65_65 = var53_45 + Math.cos(var61_63) * (double)var60_62.X() * Math.cos(var63_64);
                        var67_66 = var55_51 + Math.sin(var63_64) * (double)var60_62.X();
                        var69_67 = var57_57 + Math.sin(var61_63) * (double)var60_62.X() * Math.cos(var63_64);
                        var71_68 = var65_65 - var53_45;
                        var73_69 = var67_66 - var55_51;
                        var75_70 = var69_67 - var57_57;
                        var77_71 = (float)(-Math.toDegrees(Math.atan2(var75_70, var71_68))) + 90.0f;
                        var79_73 = Math.sqrt(var71_68 * var71_68 + var75_70 * var75_70);
                        var78_72 = (float)Math.toDegrees(Math.atan2(var73_69, var79_73));
                        try {
                            v38 = this;
                            if (var45_31 == 0) {
                                v33 = Internal07.h[v38.U(var37_26).ordinal()];
                                if (var45_31 != 0) continue block47;
                            }
                            ** GOTO lbl328
                        }
                        catch (NoWhenBranchMatchedException v39) {
                            throw new NoWhenBranchMatchedException();
                        }
                        switch (v33) {
                            case 1: {
                                v38 = this;
lbl328:
                                // WatermarkWidget sources

                                v40 = v38.Y(var28_20);
                                break;
                            }
                            case WatermarkWidget: {
                                v40 = ColorPalette.I.Z(var41_28, var60_62.p());
                                break;
                            }
                            case 3: {
                                6019122437311989905L ^ var2_2;
                                v40 = RenderUtil.E.Y(18, var26_19, var60_62.p());
                                break;
                            }
                            case 4: {
                                5946375421050024653L ^ var2_2;
                                v40 = RenderUtil.E.y(18, var60_62.p(), 0.6f, 1.0f, var13_9);
                                break;
                            }
                            case 5: {
                                5946375421050024653L ^ var2_2;
                                v40 = RenderUtil.E.y(18, var60_62.p(), 1.0f, 1.0f, var13_9);
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var79_74 = v40;
                        var80_75 = RenderUtil.E.j(var43_29, var60_62.S(), var60_62.M());
                        var81_76 = 0.4f * var80_75;
                        var82_77 = RenderUtil.E.e(var39_27, var79_74, var80_75);
                        var83_78 = new MatrixStack();
                        var83_78.push();
                        v41 = RotationAxis.POSITIVE_X.rotationDegrees(var46_30.getPitch());
                        356514602347406980L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v41, "rotationDegrees(...)");
                        MatrixUtil01.A(var83_78, (Quaternionfc)v41, var33_24);
                        v42 = RotationAxis.POSITIVE_Y.rotationDegrees(var46_30.getYaw() + 180.0f);
                        356514602347406980L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v42, "rotationDegrees(...)");
                        MatrixUtil01.A(var83_78, (Quaternionfc)v42, var33_24);
                        var83_78.translate(var65_65 - var46_30.getCameraPos().x, var67_66 - var46_30.getCameraPos().y, var69_67 - var46_30.getCameraPos().z);
                        v43 = RotationAxis.POSITIVE_Y.rotationDegrees(var77_71);
                        356514602347406980L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v43, "rotationDegrees(...)");
                        MatrixUtil01.A(var83_78, (Quaternionfc)v43, var33_24);
                        v44 = RotationAxis.POSITIVE_X.rotationDegrees(-var78_72);
                        356514602347406980L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v44, "rotationDegrees(...)");
                        MatrixUtil01.A(var83_78, (Quaternionfc)v44, var33_24);
                        var84_79 = EnumHolder105.HEART;
                        var83_78.translate((double)(-var81_76) / WatermarkWidget.0, (double)(-var81_76) / WatermarkWidget.0, 0.0);
                        6159911661094121585L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(var83_78.peek().getPositionMatrix(), "pose(...)");
                        var49_35.A(var85_80, var30_21, 0.0f, (char)var31_22, var81_76, var32_23, 0.0f).k(var21_15, var84_79.n(), var84_79.q(), (short)var22_16, (char)var23_17).N(var82_77, var11_8);
                        var49_35.A(var85_80, var30_21, var81_76, (char)var31_22, var81_76, var32_23, 0.0f).k(var21_15, var84_79.Z(), var84_79.q(), (short)var22_16, (char)var23_17).N(var82_77, var11_8);
                        var49_35.A(var85_80, var30_21, var81_76, (char)var31_22, 0.0f, var32_23, 0.0f).k(var21_15, var84_79.Z(), var84_79.k(), (short)var22_16, (char)var23_17).N(var82_77, var11_8);
                        var49_35.A(var85_80, var30_21, 0.0f, (char)var31_22, 0.0f, var32_23, 0.0f).k(var21_15, var84_79.n(), var84_79.k(), (short)var22_16, (char)var23_17).N(var82_77, var11_8);
                        var83_78.pop();
                    } while (var45_31 == 0);
                }
                break;
            }
            2837552654323285345L ^ var2_2;
            5765961257860772042L ^ var2_2;
            PolygonRenderPass.j((PolygonRenderPass)var49_35, ShaderManager.S.H(), null, var24_18, null, var1Fixall.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", Mc.H((short)var15_10, (short)var16_11, var17_12).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView())), 22, null);
            var1Fixall.getStack().pop();
        }
    }

    private static final boolean G() {
        boolean bl2;
        long l10 = b ^ 0x784263FB0952L;
        long l11 = l10 ^ 0x4C97036A4647L;
        try {
            bl2 = O.U(l11) == EnumHolder115.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Absorption.b = KeyCombiner.a(539349358416902369L, 1472193888109723932L, MethodHandles.lookup().lookupClass()).a(237955776584519L);
                        EnumHolder135 = var20 = Absorption.b ^ 50128222639286L;
                        var22Fixall = EnumHolder135 ^ 9277042990526L;
                        var24_2 = EnumHolder135 ^ 13264237504367L;
                        Proxy = EnumHolder135 ^ 19145076765963L;
                        var26_3 = Proxy >>> 16;
                        var28_4 = (int)(Proxy << 48 >>> 48);
                        Absorption.e = new HashMap<K, V>(13);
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
                        var18_7 = new String[14];
                        var16_8 = 0;
                        var15_9 = "(y#\u0097\u00b6By\u0091ACn\u00cci5\u00a51<ps\u0016Z\u00a0\u00ce\u00ed\u00cfRU\u0099@7IyW\u00abn]:PT\u00ae{\u00e3:i\u008e\u009f\\$\u0010\u00f4\u0095]\u00a3\u00a4\u00c3\u000b\u00f7\u00fe\u00e7JZU\u00c1\u00cf\u00c5(}\u000e\u00a5\u00af\u00b1\u00d4\u0083\u00c8\u0016Z&\u0087\u00979\u00eeX\u0081@\u008c\u0087\u008d\u00a2\u0080\u00b6\u00cdL]\u00cb\u000f\u00f6\u00f9\u0081\u009e\u00a9#\u00b7\u008dN`\u00a8\u0018\u008c\u00a1\u00f3{8\u008b\u008c\u00c9\u001e#\u00e8jq\u00a2m!\u009a\u00e9\u00f2Y\u00f1\b\u00a0\u0005 \u00016\u009c\u00a5\u00d3|4\u0013q\u0016\u00f4+\u00fc\u00e64N\u00d0\u0017\u0094\u00a3\u00eem}\u00d7\u00d0\u00cb\u0017\u00d6\u00deH\u00fe\u0095\u0018\u008e\u00a3{U\u0002\u00c0\u00ad\u00fe-\u009f\u00c1\u0019\u00a6\u009c\u0019\rl*\u00e6g\u00e1\u00ba}\u00d5\u0090'dY.o\u0006m\u009c\u008f[\u00d8\u0099\n\u0018\u00f8\u00b2Ld](\u00f0KLQ\u00a6\u00cd\u0098y\u00d0M4\u001e\u00a4~5\u00bb\u00f2\u00e9\u0017\u00fb\u00b9\u000eeQ\r\u00ee\u00b4#\u0006\u009d*\u00edV\u0089GH\u00cd\u0018\u00b8nqa\u007f\u00c1+f\u00ea\u00de\u0007K\u001f6}\u0099h \u009a\u001fF[\u0080\u0084\u00a2~\u00dc-P.\u00f1$\u00eae\u00c0\u00e6yB|\u00aa\u00bd(\u0097W\u001f\u00c3\u001f\u008e\u0084\u00eb\u00a9\u00f2}\u00d5Jh0\u00d7\u00c5\u00bb\u00d9\u0084\u0093\u00d2\u00ab\u00f0\u00872\u00c1\u001d:M\rg\u00e3+\u00e1\u00b9\u00cfL\u000b\u00ef\u008b\u00195g\u0010\u00e5Z\u00f3\u00e1\u00b3\u00c1\u0011\u0005v\"9\u0088[\u00a4\u0090\u0018(]\u001f\u00a7\u00f9~\u00f6\u0084s\u0086wh\u00cdf\u0000\u0084%\u00a0\u00b2Z\u00e7JQ\u00c5\u00cd\u00e3\u00b0\u00c1p\u00b0\u00f2\u00a0\u00d5\u0086\u00a5\u0005\u008a\u00b6\u00d0\u00b4\u0094\u0010s\u00c2\u0018\u00ea\u001e\u0092\u00ae\u0013L\u00de\u00ca\u00cc\u00ab\u00eaN\u00c20\u00c1\u00a20\u00cb\u0094Ai\u0000\u00da\u00ed\u0089\u00a1\u00ec%\u008b\u00d9\u00aa\u00f9\u009b\u00b8}\u00d2_\u0001\u0099\u00af\u00be\u00fe\u00cdhw\u00ef9l\u00e0\u00cf\u0014\u0082V\u00f8_\u00baN\u00dez\u001a\u00ce\u0097(\u00c42\u00f6+\u00fc\u00e0\u00e6\u00f0\u00fb\u001e\u0003\u0096\u00e1\u0014!\u00c3L\u008c\u0082\u0014V\u001b;\u0085+M\u00cc6\u00ca\u0084\u00f88M\t\u009f\u00bd]\u008c\u00fa\u0016";
                        var17_10 = "(y#\u0097\u00b6By\u0091ACn\u00cci5\u00a51<ps\u0016Z\u00a0\u00ce\u00ed\u00cfRU\u0099@7IyW\u00abn]:PT\u00ae{\u00e3:i\u008e\u009f\\$\u0010\u00f4\u0095]\u00a3\u00a4\u00c3\u000b\u00f7\u00fe\u00e7JZU\u00c1\u00cf\u00c5(}\u000e\u00a5\u00af\u00b1\u00d4\u0083\u00c8\u0016Z&\u0087\u00979\u00eeX\u0081@\u008c\u0087\u008d\u00a2\u0080\u00b6\u00cdL]\u00cb\u000f\u00f6\u00f9\u0081\u009e\u00a9#\u00b7\u008dN`\u00a8\u0018\u008c\u00a1\u00f3{8\u008b\u008c\u00c9\u001e#\u00e8jq\u00a2m!\u009a\u00e9\u00f2Y\u00f1\b\u00a0\u0005 \u00016\u009c\u00a5\u00d3|4\u0013q\u0016\u00f4+\u00fc\u00e64N\u00d0\u0017\u0094\u00a3\u00eem}\u00d7\u00d0\u00cb\u0017\u00d6\u00deH\u00fe\u0095\u0018\u008e\u00a3{U\u0002\u00c0\u00ad\u00fe-\u009f\u00c1\u0019\u00a6\u009c\u0019\rl*\u00e6g\u00e1\u00ba}\u00d5\u0090'dY.o\u0006m\u009c\u008f[\u00d8\u0099\n\u0018\u00f8\u00b2Ld](\u00f0KLQ\u00a6\u00cd\u0098y\u00d0M4\u001e\u00a4~5\u00bb\u00f2\u00e9\u0017\u00fb\u00b9\u000eeQ\r\u00ee\u00b4#\u0006\u009d*\u00edV\u0089GH\u00cd\u0018\u00b8nqa\u007f\u00c1+f\u00ea\u00de\u0007K\u001f6}\u0099h \u009a\u001fF[\u0080\u0084\u00a2~\u00dc-P.\u00f1$\u00eae\u00c0\u00e6yB|\u00aa\u00bd(\u0097W\u001f\u00c3\u001f\u008e\u0084\u00eb\u00a9\u00f2}\u00d5Jh0\u00d7\u00c5\u00bb\u00d9\u0084\u0093\u00d2\u00ab\u00f0\u00872\u00c1\u001d:M\rg\u00e3+\u00e1\u00b9\u00cfL\u000b\u00ef\u008b\u00195g\u0010\u00e5Z\u00f3\u00e1\u00b3\u00c1\u0011\u0005v\"9\u0088[\u00a4\u0090\u0018(]\u001f\u00a7\u00f9~\u00f6\u0084s\u0086wh\u00cdf\u0000\u0084%\u00a0\u00b2Z\u00e7JQ\u00c5\u00cd\u00e3\u00b0\u00c1p\u00b0\u00f2\u00a0\u00d5\u0086\u00a5\u0005\u008a\u00b6\u00d0\u00b4\u0094\u0010s\u00c2\u0018\u00ea\u001e\u0092\u00ae\u0013L\u00de\u00ca\u00cc\u00ab\u00eaN\u00c20\u00c1\u00a20\u00cb\u0094Ai\u0000\u00da\u00ed\u0089\u00a1\u00ec%\u008b\u00d9\u00aa\u00f9\u009b\u00b8}\u00d2_\u0001\u0099\u00af\u00be\u00fe\u00cdhw\u00ef9l\u00e0\u00cf\u0014\u0082V\u00f8_\u00baN\u00dez\u001a\u00ce\u0097(\u00c42\u00f6+\u00fc\u00e0\u00e6\u00f0\u00fb\u001e\u0003\u0096\u00e1\u0014!\u00c3L\u008c\u0082\u0014V\u001b;\u0085+M\u00cc6\u00ca\u0084\u00f88M\t\u009f\u00bd]\u008c\u00fa\u0016".length();
                        var14_11 = 48;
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
                            var18_7[var16_8++] = Absorption.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u0085a\u00fe\u00bf!\u0083\u00adz\u00b2\u0015E\u00a0\u00caM\u00a2N \u00f03QP=\u000b\u0082\u0086\u0084\u00ab\u001a\u00a1\u00f0\u009c\u00e7\u00acm/\u00b0F\u00edI\u008f*\u0094\u001f\u00ff\u0012\u00ec\u001et\u00ff";
                            var17_10 = "\u0085a\u00fe\u00bf!\u0083\u00adz\u00b2\u0015E\u00a0\u00caM\u00a2N \u00f03QP=\u000b\u0082\u0086\u0084\u00ab\u001a\u00a1\u00f0\u009c\u00e7\u00acm/\u00b0F\u00edI\u008f*\u0094\u001f\u00ff\u0012\u00ec\u001et\u00ff".length();
                            var14_11 = 16;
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
                            var18_7[var16_8++] = Absorption.b(var19_13).intern();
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
                Absorption.c = var18_7;
                Absorption.d = new String[14];
                Absorption.i = new HashMap<K, V>(13);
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
                var6_16 = new long[8];
                var3_17 = 0;
                var4_18 = "z\u0089,\u0014\u0006\u00ca3\u00af\u00beQ\u00cck\u000e\u00f1'4(\u00a9\u00e1\u00f0Q\u0015\u00a3\u00f9-\u00eaj\u0092Z`m\u00c1\u009d_u\u00a9\u00c5I\u00ca\u0086\u00045\u00bb\u00a0\u00b69\u00eb\u0095";
                var5_19 = "z\u0089,\u0014\u0006\u00ca3\u00af\u00beQ\u00cck\u000e\u00f1'4(\u00a9\u00e1\u00f0Q\u0015\u00a3\u00f9-\u00eaj\u0092Z`m\u00c1\u009d_u\u00a9\u00c5I\u00ca\u0086\u00045\u00bb\u00a0\u00b69\u00eb\u0095".length();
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
                    var4_18 = "1c\u00ab\u00af>KQ\rA\u001eIS^\u0005\u00e7=";
                    var5_19 = "1c\u00ab\u00af>KQ\rA\u001eIS^\u0005\u00e7=".length();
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
        Absorption.f = var6_16;
        Absorption.g = new Integer[8];
        var29_24 = new KProperty[WatermarkWidget];
        4989789167619528397L ^ var20;
        8663972556875040101L ^ var20;
        var29_24[0] = Reflection.property1(new PropertyReference1Impl(Absorption.class, "lmode", "getLmode()Lsu/catlean/client/features/modules/visual/cosmetic/particles/Particles$ColorMode;", 0));
        5409569424842478640L ^ var20;
        2114917687122164462L ^ var20;
        var29_24[1] = Reflection.property1(new PropertyReference1Impl(Absorption.class, "color", "getColor()Ljava/awt/Color;", 0));
        Absorption.l = var29_24;
        Absorption.O = new Absorption(var26_3, (short)var28_4);
        9034395017954426865L ^ var20;
        5735100557771089105L ^ var20;
        Absorption.M = SettingFactory.M((ModuleApi)Absorption.O, "color-mode", EnumHolder115.CUSTOM, null, null, 12, null, var22Fixall);
        v17 = Absorption.O;
        7093765773773459331L ^ var20;
        v18 = Color.ORANGE;
        6522143238224001244L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v18, "ORANGE");
        Absorption.w = SettingFactory.F(v17, "color", v18, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        Absorption.N = ThreadLocalRandom.current();
        Absorption.k = new ArrayList<E>();
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x30F7;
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
                throw new RuntimeException("su/catlean/Absorption", exception);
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
            Absorption.d[n11] = Absorption.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Absorption.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Absorption" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B15;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Absorption", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Absorption.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Absorption.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Absorption" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Absorption.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Absorption.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

