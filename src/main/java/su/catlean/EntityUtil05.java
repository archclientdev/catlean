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

public final class EntityUtil05
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil05 S;
    private static double j;
    private static int Q;
    private static int k;
    private static double H;
    @NotNull
    private static ArrayList L;
    @NotNull
    private static ArrayList P;
    private static double x;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil05(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x67656366A065L;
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
                                                                                var6_5 = EnumHolder135 ^ 95428472334638L;
                                                                                var8_6 = EnumHolder135 ^ 124671924652000L;
                                                                                var10_7 = EnumHolder135 ^ 45987329486815L;
                                                                                var12_8 = EnumHolder135 ^ 95051353632738L;
                                                                                var14_9 = EnumHolder135 ^ 67487019729257L;
                                                                                Proxy = EnumHolder135 ^ 117715582965580L;
                                                                                var16_10 = (int)(Proxy >>> 48);
                                                                                var17_11 = (int)(Proxy << 16 >>> 48);
                                                                                var18_12 = (int)(Proxy << 32 >>> 32);
                                                                                var19_13 = EnumHolder135 ^ 82660963658824L;
                                                                                Intrinsics.checkNotNullParameter(target, (String)EntityUtil05.b("z", (int)2844, (long)(9176810210523761429L ^ a)));
                                                                                Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil05.b("z", (int)12196, (long)(6864392971957563308L ^ a)));
                                                                                var22_14 = (double)target.age / (double)4.0f;
                                                                                var24_15 = target.getBoundingBox().getLengthX() / WatermarkWidget.3 * Math.sin(Math.toRadians(var22_14));
                                                                                var21_16 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                                                                var26_17 = target.getBoundingBox().getLengthY() / 10.0 * Math.sin(Math.toRadians(var22_14 + 10.0));
                                                                                var28_18 = target.getBoundingBox().getLengthZ() / WatermarkWidget.3 * -Math.cos(Math.toRadians(var22_14));
                                                                                ShaderManager = EntityUtil03.R(var14_9, target).add(var24_15, (double)target.getHeight() / WatermarkWidget.0 + var26_17, var28_18);
                                                                                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)EntityUtil05.b("z", (int)5044, (long)(1679003457998377919L ^ a)));
                                                                                var30_19 = ShaderManager;
                                                                                var31_20 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var30_19.z - Mc.f(var6_5).getZ(), var30_19.x - Mc.f(var6_5).getX())) - (double)EntityUtil05.c("w", (int)1888, (long)(779737929204514100L ^ a)) - (double)currentRotation.M()));
                                                                                var33_21 = -Math.toDegrees(Math.atan2(var30_19.y - (EntityUtil03.R((long)var14_9, (Entity)((Entity)Mc.f((long)var6_5))).y + (double)Mc.f(var6_5).getEyeHeight(Mc.f(var6_5).getPose())), Math.hypot(var30_19.x - Mc.f(var6_5).getX(), var30_19.z - Mc.f(var6_5).getZ()))) - (double)currentRotation.C();
                                                                                try {
                                                                                    block44: {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    cfr_temp_0 = Math.abs(EntityUtil05.j) - 300.0;
                                                                                                    Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                    if (var21_16 != null) break block43;
                                                                                                    if (Internal36 > 0) break block44;
                                                                                                }
                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                cfr_tempFixall = EntityUtil05.x - 100.0;
                                                                                                EnumHolder136 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                                                                EnumHolder137 = var21_16;
                                                                                                if (a >= 0L) {
                                                                                                    if (EnumHolder137 != null) break block45;
                                                                                                }
                                                                                                ** GOTO lbl74
                                                                                            }
                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (EnumHolder136 <= 0) break block46;
                                                                                        }
                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    EntityUtil05.j = 0.0;
                                                                                    Internal36 = ReflectionUtil69.W(1, 3, false);
                                                                                }
                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            EntityUtil05.Q = (int)Internal36;
                                                                            EntityUtil05.H = 0.0;
                                                                            EntityUtil05.x = 0.0;
                                                                        }
                                                                        EnumHolder136 = EntityUtil05.Q;
                                                                    }
                                                                    try {
                                                                        EnumHolder137 = var21_16;
lbl74:
                                                                        // WatermarkWidget sources

                                                                        if (a > 0L) {
                                                                            if (EnumHolder137 != null) break block47;
                                                                            if (EnumHolder136 <= 0) break block48;
                                                                        }
                                                                        ** GOTO lbl94
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var35_22 = EntityUtil05.Q;
                                                                    EntityUtil05.Q = var35_22 + -1;
                                                                    EntityUtil05.H = 0.0;
                                                                    var35_23 = ReflectionUtil69.z(0.15f, 0.4f, false);
                                                                    return new Rotation(currentRotation.M() + var35_23, currentRotation.C() - var35_23 / WatermarkWidget.0f, var10_7, false, null, (int)EntityUtil05.c("w", (int)4700, (long)(64658071404914700L ^ a)), null);
                                                                }
                                                                EnumHolder136 = EntityUtil05.k;
                                                            }
                                                            try {
                                                                try {
                                                                    EnumHolder137 = var21_16;
lbl94:
                                                                    // WatermarkWidget sources

                                                                    if (a >= 0L) {
                                                                        if (EnumHolder137 != null) break block49;
                                                                        if (EnumHolder136 <= EntityUtil05.c("w", (int)28933, (long)(6269543535349615444L ^ a))) break block50;
                                                                    }
                                                                    ** GOTO lbl113
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_temp_2 = var31_20 - 60.0;
                                                                EnumHolder136 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                            }
                                                            catch (NumberFormatException v12) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            EnumHolder137 = var21_16;
lbl113:
                                                            // WatermarkWidget sources

                                                            if (EnumHolder137 != null) break block51;
                                                            if (EnumHolder136 <= 0) break block50;
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder136 = (double)true;
                                                        break block51;
                                                    }
                                                    EnumHolder136 = (double)false;
                                                }
                                                var35_24 = EnumHolder136;
                                                try {
                                                    v14 = var35_24;
                                                    if (var21_16 != null) break block52;
                                                    if (v14 == false) break block53;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                v14 = (double)false;
                                            }
                                            EntityUtil05.k = (int)v14;
                                        }
                                        var36_25 = RangesKt.rangeTo(25.0f, 35.0f);
                                        try {
                                            v16 = var35_24 != false ? 84.0 + (double)ReflectionUtil69.g(RangesKt.rangeTo(-1.0f, 1.0f), false, var19_13) : (double)ReflectionUtil69.g(var36_25, true, var19_13);
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        var37_26 = v16;
                                        var39_27 = Math.abs(ReflectionUtil69.t(RangesKt.rangeTo(-5.1, 5.1), (char)var16_10, (short)var17_11, var18_12, true));
                                        try {
                                            if (var21_16 != null) break block54;
                                            if (Mc.f((long)var6_5).age % ReflectionUtil69.W(WatermarkWidget, (int)EntityUtil05.c("w", (int)20733, (long)(1789495232279407265L ^ a)), false) != 0) break block55;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        var37_26 /= (double)10.0f;
                                    }
                                    var31_20 = RangesKt.coerceIn(var31_20, -var37_26, var37_26);
                                    var33_21 = RangesKt.coerceIn(var33_21, -var39_27, var39_27);
                                    var33_21 += var31_20 / (double)20.0f;
                                }
                                var41_28 = currentRotation.M() + (float)var31_20;
                                var42_29 = currentRotation.C() + (float)var33_21;
                                try {
                                    cfr_temp_3 = target.getEyePos().distanceTo(Mc.f(var6_5).getEyePos()) - 1.5;
                                    v19 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    if (var21_16 != null) break block56;
                                    if (v19 >= 0) break block57;
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
                                v19 = (double)true;
                                break block56;
                            }
                            v19 = (double)false;
                        }
                        var43_30 = v19;
                        try {
                            v21 = var43_30 != false ? -40.0f + (float)(Mc.f((long)var6_5).age % EntityUtil05.c("w", (int)9635, (long)(4597481429456363504L ^ a))) / 25.0f + ReflectionUtil69.z(-0.1f, 0.1f, false) : -90.0f;
                        }
                        catch (NumberFormatException v22) {
                            throw new NumberFormatException();
                        }
                        var44_31 = v21;
                        try {
                            v23 = var43_30 != false ? 60.0f + (float)(Mc.f((long)var6_5).age % EntityUtil05.c("w", (int)7285, (long)(8275764578753160739L ^ a))) / 25.0f + ReflectionUtil69.z(-0.1f, 0.1f, false) : 90.0f;
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                        var45_32 = v23;
                        try {
                            EntityUtil05.j += var31_20;
                            cfr_temp_4 = var31_20 - 20.0;
                            v25 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                            if (var21_16 != null) break block58;
                            if (v25 < 0) {
                            }
                            ** GOTO lbl213
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                        var46_33 = EntityUtil05.k;
                        try {
                            EntityUtil05.k = (int)(var46_33 + true);
                            v27 = var21_16;
                            if (a > 0L) {
                                if (v27 == null) break block59;
                            }
                            ** GOTO lbl231
lbl213:
                            // WatermarkWidget sources

                            v25 = EntityUtil05.k;
                        }
                        catch (NumberFormatException v28) {
                            throw new NumberFormatException();
                        }
                    }
                    var46_33 = v25;
                    EntityUtil05.k = (int)(var46_33 + -1);
                }
                var41_28 += ReflectionUtil69.g(RangesKt.rangeTo(-WatermarkWidget.0f, WatermarkWidget.0f), false, var19_13);
                var42_29 += ReflectionUtil69.g(RangesKt.rangeTo(-0.5f, 0.5f), false, var19_13);
                try {
                    block62: {
                        EntityUtil05.L.add(Float.valueOf(var41_28));
                        v29 = (int)EntityUtil05.P.add(Float.valueOf((float)var31_20));
                        if (a <= 0L) break block62;
                        v27 = var21_16;
lbl231:
                        // WatermarkWidget sources

                        if (v27 != null) break block60;
                        v29 = EntityUtil05.L.size();
                    }
                    if (v29 >= EntityUtil05.c("w", (int)3727, (long)(2946670724062033117L ^ a))) {
                    }
                    break block61;
                }
                catch (NumberFormatException v30) {
                    throw new NumberFormatException();
                }
                var46_34 = this.j(var12_8, this.y(var8_6, EntityUtil05.L));
                EntityUtil05.x += (double)var46_34;
                EntityUtil05.L.clear();
            }
            EntityUtil05.H += ReflectionUtil69.t(RangesKt.rangeTo(0.1, 0.3), (char)var16_10, (short)var17_11, var18_12, false);
        }
        return new Rotation(var41_28, RangesKt.coerceIn(var42_29, var44_31, var45_32), var10_7, false, null, (int)EntityUtil05.c("w", (int)22706, (long)(6019717252339491557L ^ a)), null);
    }

    /*
     * Exception decompiling
     */
    private final List y(long var1Fixall, List var3_2) {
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

    private final float j(long l10, List list) {
        float f10;
        block3: {
            l10 = a ^ l10;
            List list2 = list.stream().sorted().collect(Collectors.toList());
            int n10 = list2.size();
            float f11 = 0.0f;
            int n11 = 0;
            CallSite callSite = ReflectionInterop.a("A", (long)8166495189238637216L, (long)l10);
            while (n11 < n10) {
                float f12 = ((float)n11 + 1.0f) / (float)n10;
                Object t10 = list2.get(n11);
                Intrinsics.checkNotNullExpressionValue(t10, (String)((Object)EntityUtil05.b("z", (int)1565, (long)(0x1D5933BCC05E5DDEL ^ l10))));
                float f13 = Math.abs(f12 - ((Number)t10).floatValue());
                if (l10 > 0L) {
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
                        EntityUtil05.a = KeyCombiner.a(1044447649149469122L, 6358406556135272145L, MethodHandles.lookup().lookupClass()).a(237879710829862L);
                        var20 = EntityUtil05.a ^ 60451482901201L;
                        var22Fixall = var20 ^ 95523697773994L;
                        EntityUtil05.d = new HashMap<K, V>(13);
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
                        var15_6 = "\u0014\u0090\u0019\u00f6\u00fd\u00c0\u001f&\u00ad\u00f8\u00d9H\u000b\u00b5\u00e6q\u007f\u0019\u00ad\u00e9K\u00ba\u00cd\u00f0\u0018\u007f\u00e3\u0094\u00be\u00f4i\u0083\u00b0\t\u0087\u00cb\u00a8-\u008cv_=\"\u008e]\u00ca3\u00a8A";
                        var17_7 = "\u0014\u0090\u0019\u00f6\u00fd\u00c0\u001f&\u00ad\u00f8\u00d9H\u000b\u00b5\u00e6q\u007f\u0019\u00ad\u00e9K\u00ba\u00cd\u00f0\u0018\u007f\u00e3\u0094\u00be\u00f4i\u0083\u00b0\t\u0087\u00cb\u00a8-\u008cv_=\"\u008e]\u00ca3\u00a8A".length();
                        var14_8 = 24;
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
                            var18_4[var16_5++] = EntityUtil05.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\"\u001e\u00e3\u00bc\u00aa\u00e7\u00e3i\u00c8s>j\u0018\u00ff]\u00e6 \u0095'f\u00f8 \u0016@\u0097:\u00aaH~D#\u001c5-\u0018l\u0088\u0010[\u0016\u001eq\u00d6\b\u00f9\u00a8\u0081\u00a2,";
                            var17_7 = "\"\u001e\u00e3\u00bc\u00aa\u00e7\u00e3i\u00c8s>j\u0018\u00ff]\u00e6 \u0095'f\u00f8 \u0016@\u0097:\u00aaH~D#\u001c5-\u0018l\u0088\u0010[\u0016\u001eq\u00d6\b\u00f9\u00a8\u0081\u00a2,".length();
                            var14_8 = 16;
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
                            var18_4[var16_5++] = EntityUtil05.b(var19_10).intern();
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
                EntityUtil05.b = var18_4;
                EntityUtil05.c = new String[4];
                EntityUtil05.g = new HashMap<K, V>(13);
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
                var4_15 = "|=\u0095B\u00f2Cy\u00d8\u0019\u00c6\u00f7\u00c8\u008c\u00f6\u00fc\u0015\u0019a]R,\u00dfc\u00a0\u00e5Fx\u00e4z\u00b5o\u00f8\u00fa(\u0011\u00a3\u00dc\u0014Z\u00e6\n\u0088\u0089\u000b\u00c5\u0015\u00e5\u001f\u00ac\u00c0\u00e3\u009a\u00d66y\u00cd";
                var5_16 = "|=\u0095B\u00f2Cy\u00d8\u0019\u00c6\u00f7\u00c8\u008c\u00f6\u00fc\u0015\u0019a]R,\u00dfc\u00a0\u00e5Fx\u00e4z\u00b5o\u00f8\u00fa(\u0011\u00a3\u00dc\u0014Z\u00e6\n\u0088\u0089\u000b\u00c5\u0015\u00e5\u001f\u00ac\u00c0\u00e3\u009a\u00d66y\u00cd".length();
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
                    var4_15 = "O\u00a7\n\u00a0\u00a7\u00f0(35\u00d1\u00e1d\u00f9\u00c4c\u00f5";
                    var5_16 = "O\u00a7\n\u00a0\u00a7\u00f0(35\u00d1\u00e1d\u00f9\u00c4c\u00f5".length();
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
        EntityUtil05.e = var6_13;
        EntityUtil05.f = new Integer[9];
        EntityUtil05.S = new EntityUtil05(var22Fixall);
        EntityUtil05.L = new ArrayList<E>();
        EntityUtil05.P = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B2F;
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
                throw new RuntimeException("su/catlean/EntityUtil05", exception);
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
            EntityUtil05.c[n11] = EntityUtil05.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil05.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5170;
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
                throw new RuntimeException("su/catlean/EntityUtil05", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil05.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil05.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil05.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil05.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

