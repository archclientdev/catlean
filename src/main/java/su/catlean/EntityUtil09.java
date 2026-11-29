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
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EntityUtil08;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil09
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil09 A;
    private static double x;
    private static int W;
    private static int I;
    private static double P;
    @NotNull
    private static ArrayList c;
    @NotNull
    private static ArrayList m;
    private static double S;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private EntityUtil09(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x44FB6C9180A9L;
        super(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block60: {
            block61: {
                block59: {
                    block58: {
                        block56: {
                            block57: {
                                block54: {
                                    block55: {
                                        block53: {
                                            block52: {
                                                block51: {
                                                    block50: {
                                                        block49: {
                                                            block47: {
                                                                block48: {
                                                                    block45: {
                                                                        block46: {
                                                                            block43: {
                                                                                EnumHolder135 = a;
                                                                                Proxy = EnumHolder135 ^ 1307678037613L;
                                                                                var6_5 = (int)(Proxy >>> 48);
                                                                                var7_6 = (int)(Proxy << 16 >>> 32);
                                                                                var8_7 = (int)(Proxy << 48 >>> 48);
                                                                                var9_8 = EnumHolder135 ^ 95428472334638L;
                                                                                var11_9 = EnumHolder135 ^ 45987329486815L;
                                                                                var13_10 = EnumHolder135 ^ 67487019729257L;
                                                                                ShaderManager = EnumHolder135 ^ 117715582965580L;
                                                                                var15_11 = (int)(ShaderManager >>> 48);
                                                                                var16_12 = (int)(ShaderManager << 16 >>> 48);
                                                                                var17_13 = (int)(ShaderManager << 32 >>> 32);
                                                                                var18_14 = EnumHolder135 ^ 82660963658824L;
                                                                                var20_15 = EnumHolder135 ^ 19608514045325L;
                                                                                Intrinsics.checkNotNullParameter(target, (String)EntityUtil09.b("j", (int)5474, (long)(495178040613759121L ^ a)));
                                                                                Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil09.b("j", (int)15685, (long)(1829545911120871605L ^ a)));
                                                                                var23_16 = (double)target.age / (double)4.0f;
                                                                                var25_17 = target.getBoundingBox().getLengthX() / WatermarkWidget.3 * Math.sin(Math.toRadians(var23_16));
                                                                                Internal36 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                                                                var27_18 = target.getBoundingBox().getLengthY() / 10.0 * Math.sin(Math.toRadians(var23_16 + 10.0));
                                                                                var29_19 = target.getBoundingBox().getLengthZ() / WatermarkWidget.3 * -Math.cos(Math.toRadians(var23_16));
                                                                                ReflectionUtil156 = EntityUtil03.R(var13_10, target).add(var25_17, (double)target.getHeight() / WatermarkWidget.0 + var27_18, var29_19);
                                                                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)EntityUtil09.b("j", (int)30712, (long)(2940489285659986442L ^ a)));
                                                                                var31_20 = ReflectionUtil156;
                                                                                var32_21 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var31_20.z - Mc.f(var9_8).getZ(), var31_20.x - Mc.f(var9_8).getX())) - (double)EntityUtil09.c("v", (int)18264, (long)(2277417147568957784L ^ a)) - (double)currentRotation.M()));
                                                                                var22_22 = Internal36;
                                                                                var34_23 = -Math.toDegrees(Math.atan2(var31_20.y - (EntityUtil03.R((long)var13_10, (Entity)((Entity)Mc.f((long)var9_8))).y + (double)Mc.f(var9_8).getEyeHeight(Mc.f(var9_8).getPose())), Math.hypot(var31_20.x - Mc.f(var9_8).getX(), var31_20.z - Mc.f(var9_8).getZ()))) - (double)currentRotation.C();
                                                                                try {
                                                                                    block44: {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    cfr_temp_0 = Math.abs(EntityUtil09.x) - 300.0;
                                                                                                    EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                    if (var22_22 != null) break block43;
                                                                                                    if (EnumHolder136 > 0) break block44;
                                                                                                }
                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                cfr_tempFixall = EntityUtil09.S - 100.0;
                                                                                                ReflectionUtil157 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                                                                RenderUtil08 = var22_22;
                                                                                                if (a > 0L) {
                                                                                                    if (RenderUtil08 != null) break block45;
                                                                                                }
                                                                                                ** GOTO lbl79
                                                                                            }
                                                                                            catch (NumberFormatException ItemUtil10) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (ReflectionUtil157 <= 0) break block46;
                                                                                        }
                                                                                        catch (NumberFormatException v10) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    EntityUtil09.x = 0.0;
                                                                                    EnumHolder136 = ReflectionUtil69.W(1, 3, false);
                                                                                }
                                                                                catch (NumberFormatException v11) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            EntityUtil09.W = (int)EnumHolder136;
                                                                            EntityUtil09.P = 0.0;
                                                                            EntityUtil09.S = 0.0;
                                                                        }
                                                                        ReflectionUtil157 = EntityUtil09.W;
                                                                    }
                                                                    try {
                                                                        RenderUtil08 = var22_22;
lbl79:
                                                                        // WatermarkWidget sources

                                                                        if (a >= 0L) {
                                                                            if (RenderUtil08 != null) break block47;
                                                                            if (ReflectionUtil157 <= 0) break block48;
                                                                        }
                                                                        ** GOTO lbl99
                                                                    }
                                                                    catch (NumberFormatException v12) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var36_24 = EntityUtil09.W;
                                                                    EntityUtil09.W = var36_24 + -1;
                                                                    EntityUtil09.P = 0.0;
                                                                    var36_25 = ReflectionUtil69.z(0.15f, 0.4f, false);
                                                                    return new Rotation(currentRotation.M() + var36_25, currentRotation.C() - var36_25 / WatermarkWidget.0f, var11_9, false, null, (int)EntityUtil09.c("v", (int)22136, (long)(5614888066498508914L ^ a)), null);
                                                                }
                                                                ReflectionUtil157 = EntityUtil09.I;
                                                            }
                                                            try {
                                                                try {
                                                                    RenderUtil08 = var22_22;
lbl99:
                                                                    // WatermarkWidget sources

                                                                    if (a >= 0L) {
                                                                        if (RenderUtil08 != null) break block49;
                                                                        if (ReflectionUtil157 <= EntityUtil09.c("v", (int)23681, (long)(903962403581538947L ^ a))) break block50;
                                                                    }
                                                                    ** GOTO lbl118
                                                                }
                                                                catch (NumberFormatException v13) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_temp_2 = var32_21 - 60.0;
                                                                ReflectionUtil157 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                            }
                                                            catch (NumberFormatException v14) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            RenderUtil08 = var22_22;
lbl118:
                                                            // WatermarkWidget sources

                                                            if (RenderUtil08 != null) break block51;
                                                            if (ReflectionUtil157 <= 0) break block50;
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ReflectionUtil157 = (double)true;
                                                        break block51;
                                                    }
                                                    ReflectionUtil157 = (double)false;
                                                }
                                                var36_26 = ReflectionUtil157;
                                                try {
                                                    v16 = var36_26;
                                                    if (var22_22 != null) break block52;
                                                    if (v16 == false) break block53;
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                                v16 = (double)false;
                                            }
                                            EntityUtil09.I = (int)v16;
                                        }
                                        var37_27 = RangesKt.rangeTo(25.0f, 35.0f);
                                        try {
                                            v18 = var36_26 != false ? 84.0 + (double)ReflectionUtil69.g(RangesKt.rangeTo(-1.0f, 1.0f), false, var18_14) : (double)ReflectionUtil69.g(var37_27, true, var18_14);
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                        var38_28 = v18;
                                        var40_29 = Math.abs(ReflectionUtil69.t(RangesKt.rangeTo(-5.1, 5.1), (char)var15_11, (short)var16_12, var17_13, true));
                                        try {
                                            if (var22_22 != null) break block54;
                                            if (Mc.f((long)var9_8).age % ReflectionUtil69.W(WatermarkWidget, (int)EntityUtil09.c("v", (int)29579, (long)(5049950473171508616L ^ a)), false) != 0) break block55;
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                        var38_28 /= (double)10.0f;
                                    }
                                    var32_21 = RangesKt.coerceIn(var32_21, -var38_28, var38_28);
                                    var34_23 = RangesKt.coerceIn(var34_23, -var40_29, var40_29);
                                    var34_23 += var32_21 / (double)20.0f;
                                }
                                var42_30 = currentRotation.M() + (float)var32_21;
                                var43_31 = currentRotation.C() + (float)var34_23;
                                try {
                                    cfr_temp_3 = target.getEyePos().distanceTo(Mc.f(var9_8).getEyePos()) - 1.5;
                                    v21 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    if (var22_22 != null) break block56;
                                    if (v21 >= 0) break block57;
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                                v21 = (double)true;
                                break block56;
                            }
                            v21 = (double)false;
                        }
                        var44_32 = v21;
                        try {
                            v23 = var44_32 != false ? -40.0f + (float)(Mc.f((long)var9_8).age % EntityUtil09.c("v", (int)690, (long)(6877193388699643062L ^ a))) / 25.0f + ReflectionUtil69.z(-0.1f, 0.1f, false) : -90.0f;
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                        var45_33 = v23;
                        try {
                            v25 = var44_32 != false ? 60.0f + (float)(Mc.f((long)var9_8).age % EntityUtil09.c("v", (int)17831, (long)(1656579141099891622L ^ a))) / 25.0f + ReflectionUtil69.z(-0.1f, 0.1f, false) : 90.0f;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                        var46_34 = v25;
                        try {
                            EntityUtil09.x += var32_21;
                            cfr_temp_4 = var32_21 - 20.0;
                            v27 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                            if (var22_22 != null) break block58;
                            if (v27 < 0) {
                            }
                            ** GOTO lbl218
                        }
                        catch (NumberFormatException v28) {
                            throw new NumberFormatException();
                        }
                        var47_35 = EntityUtil09.I;
                        try {
                            EntityUtil09.I = (int)(var47_35 + true);
                            v29 = var22_22;
                            if (a >= 0L) {
                                if (v29 == null) break block59;
                            }
                            ** GOTO lbl236
lbl218:
                            // WatermarkWidget sources

                            v27 = EntityUtil09.I;
                        }
                        catch (NumberFormatException v30) {
                            throw new NumberFormatException();
                        }
                    }
                    var47_35 = v27;
                    EntityUtil09.I = (int)(var47_35 + -1);
                }
                var42_30 += ReflectionUtil69.g(RangesKt.rangeTo(-WatermarkWidget.0f, WatermarkWidget.0f), false, var18_14);
                var43_31 += ReflectionUtil69.g(RangesKt.rangeTo(-0.5f, 0.5f), false, var18_14);
                try {
                    block62: {
                        EntityUtil09.c.add(Float.valueOf(var42_30));
                        v31 = (int)EntityUtil09.m.add(Float.valueOf((float)var32_21));
                        if (a <= 0L) break block62;
                        v29 = var22_22;
lbl236:
                        // WatermarkWidget sources

                        if (v29 != null) break block60;
                        v31 = EntityUtil09.c.size();
                    }
                    if (v31 >= EntityUtil09.c("v", (int)25725, (long)(2805579613945105016L ^ a))) {
                    }
                    break block61;
                }
                catch (NumberFormatException v32) {
                    throw new NumberFormatException();
                }
                var47_36 = this.Z(var20_15, this.b(EntityUtil09.c, (short)var6_5, var7_6, (short)var8_7));
                EntityUtil09.S += (double)var47_36;
                EntityUtil09.c.clear();
            }
            EntityUtil09.P += ReflectionUtil69.t(RangesKt.rangeTo(0.1, 0.3), (char)var15_11, (short)var16_12, var17_13, false);
        }
        return new Rotation(var42_30, RangesKt.coerceIn(var43_31, var45_33, var46_34), var11_9, false, null, (int)EntityUtil09.c("v", (int)11473, (long)(8242084371110970071L ^ a)), null);
    }

    /*
     * Exception decompiling
     */
    private final List b(List var1Fixall, short var2_2, int var3_3, short var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private final float Z(long l10, List list) {
        float f10;
        block3: {
            l10 = a ^ l10;
            List list2 = list.stream().sorted().collect(Collectors.toList());
            int n10 = list2.size();
            float f11 = 0.0f;
            CallSite callSite = ReflectionInterop.a("A", (long)-4838729466613813460L, (long)l10);
            int n11 = 0;
            while (n11 < n10) {
                float f12 = ((float)n11 + 1.0f) / (float)n10;
                Object t10 = list2.get(n11);
                Intrinsics.checkNotNullExpressionValue(t10, (String)((Object)EntityUtil09.b("j", (int)1790, (long)(0x7E238542DDC22D4AL ^ l10))));
                float f13 = Math.abs(f12 - ((Number)t10).floatValue());
                if (l10 >= 0L) {
                    f10 = Math.max(f11, f13);
                    if (callSite != null) break block3;
                    f11 = f10;
                    ++n11;
                }
                if (callSite == null) continue;
            }
            f10 = f11;
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil09.a = KeyCombiner.a(924416402939729828L, 7597646412299978317L, MethodHandles.lookup().lookupClass()).a(276770983722685L);
                        var20 = EntityUtil09.a ^ 105017538481281L;
                        var22Fixall = var20 ^ 30818267069238L;
                        EntityUtil09.e = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[4];
                        var16_5 = 0;
                        var15_6 = "\u00a0\u0005\u00bfR-\u00b1w\u00f4\u0003\u0087\u00bb#x\u00ef,\u00e2\u00c1{<d,\u00cb\u00a6_\f\b\u00fc\u0016\u001dY$\u009d 8\u0087s\u009bl\\%\u00e3\u00c4\u00e9\u00c8\u00be\u0087X\u00cf\t64t5v\u0081\u00a4\u00a9\u00d8\u0087Eg\u000e:\u0080\u009a";
                        var17_7 = "\u00a0\u0005\u00bfR-\u00b1w\u00f4\u0003\u0087\u00bb#x\u00ef,\u00e2\u00c1{<d,\u00cb\u00a6_\f\b\u00fc\u0016\u001dY$\u009d 8\u0087s\u009bl\\%\u00e3\u00c4\u00e9\u00c8\u00be\u0087X\u00cf\t64t5v\u0081\u00a4\u00a9\u00d8\u0087Eg\u000e:\u0080\u009a".length();
                        var14_8 = 32;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil09.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u00c6\u0092'\u00da A\u0016#\u000f\u00a1\u00b2\u008f\u0004\u0083L\u00d0\u00ed\u0084\u00ac\u0097\u000e\u0096\u00c6;\u0010)-\"\u00a7\u007f\u00bf\u00d0Q\u00ce;\u009a\u0010M\u00b0K\u008f";
                            var17_7 = "\u00c6\u0092'\u00da A\u0016#\u000f\u00a1\u00b2\u008f\u0004\u0083L\u00d0\u00ed\u0084\u00ac\u0097\u000e\u0096\u00c6;\u0010)-\"\u00a7\u007f\u00bf\u00d0Q\u00ce;\u009a\u0010M\u00b0K\u008f".length();
                            var14_8 = 24;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil09.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityUtil09.b = var18_4;
                EntityUtil09.d = new String[4];
                EntityUtil09.i = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[9];
                var3_14 = 0;
                var4_15 = "z\b\u00b4\u007fPg[wDR\u00ae\u0017d6l\u008cb\rVE\u00f4\u00e7\u00bf>\u00a0\u007f5\u0094\u009b\u00c3T\u00d1+:q>J\u00e0\u008e2\u00dbR\u00b8/D0\EcExploit\u00ee0\u00eb\u009c\u00f74\u0093\u00f2";
                var5_16 = "z\b\u00b4\u007fPg[wDR\u00ae\u0017d6l\u008cb\rVE\u00f4\u00e7\u00bf>\u00a0\u007f5\u0094\u009b\u00c3T\u00d1+:q>J\u00e0\u008e2\u00dbR\u00b8/D0\EcExploit\u00ee0\u00eb\u009c\u00f74\u0093\u00f2".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00b80\u00ad{\t\u00b9P\u00c5\u0014\u008a\u0093\u0015\u00c2Y*A";
                    var5_16 = "\u00b80\u00ad{\t\u00b9P\u00c5\u0014\u008a\u0093\u0015\u00c2Y*A".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil09.f = var6_13;
        EntityUtil09.g = new Integer[9];
        EntityUtil09.A = new EntityUtil09(var22Fixall);
        EntityUtil09.c = new ArrayList<E>();
        EntityUtil09.m = new ArrayList<E>();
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x16D4;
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
                throw new RuntimeException("su/catlean/EntityUtil09", exception);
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
            EntityUtil09.d[n11] = EntityUtil09.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil09.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x526;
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
                throw new RuntimeException("su/catlean/EntityUtil09", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil09.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil09.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil09.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil09.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

