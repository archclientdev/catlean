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

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.FunctioPhaseWidget;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.Attempt;
import su.catlean.KeyCombiner;
import su.catlean.AutoCrystal;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.IClientService;

public final class TerrainCacheService
implements IClientService {
    @NotNull
    public static final TerrainCacheService J;
    @NotNull
    private static final ConcurrentHashMap o;
    @NotNull
    private static final ConcurrentHashMap Z;
    @NotNull
    private static final ConcurrentHashMap C;
    @NotNull
    private static final ConcurrentHashMap n;
    private static String[] R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Long[] f;
    private static final Map g;

    private TerrainCacheService() {
    }

    @NotNull
    public final ConcurrentHashMap w() {
        return n;
    }

    public final void p(long a10, @NotNull Pair crystal) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(crystal, (String)((Object)TerrainCacheService.a("p", (int)32437, (long)(0x1FBA9B6E3C093328L ^ a10))));
        this.R(((Number)crystal.getFirst()).intValue(), Mc.Z());
        this.h(crystal);
    }

    public final void S() {
        o.clear();
        Z.clear();
        C.clear();
    }

    public final void n(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x307A758A5766L;
        long l12 = Mc.Z();
        long l13 = (long)EntityUtil28.h(EntityUtil28.o, null, 1, l11, null) * TerrainCacheService.b("r", (int)13696, (long)(0x6F8F634C1C186D05L ^ l10));
        o.entrySet().removeIf(arg_0 -> TerrainCacheService.q(arg_0 -> TerrainCacheService.S(l12, l13, arg_0), arg_0));
        Z.entrySet().removeIf(arg_0 -> TerrainCacheService.Q(TerrainCacheService::u, arg_0));
        C.entrySet().removeIf(arg_0 -> TerrainCacheService.j(TerrainCacheService::m, arg_0));
        n.entrySet().removeIf(arg_0 -> TerrainCacheService.i(TerrainCacheService::X, arg_0));
    }

    public final boolean p(int id2) {
        return o.containsKey(id2);
    }

    public final long m(int id2, int a10, byte a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        Long l11 = o.getOrDefault(id2, (long)TerrainCacheService.b("r", (int)1200, (long)(0x2C4FE4551097C7B4L ^ l10)));
        Intrinsics.checkNotNullExpressionValue(l11, (String)((Object)TerrainCacheService.a("p", (int)14241, (long)(0x15224ED45577E245L ^ l10))));
        return ((Number)l11).longValue();
    }

    @Nullable
    public final Long R(int id2, long deathTime) {
        return o.putIfAbsent(id2, deathTime);
    }

    public final boolean z(int id2, long a10) {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10 = (a10 = a ^ a10) ^ 0x569937B09DD0L;
                    callSite = ReflectionInterop.a("A", (long)2310844877648009371L, (long)a10);
                    try {
                        try {
                            bl2 = Z.containsKey(id2);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Object v10 = Z.get(id2);
                        Intrinsics.checkNotNull(v10);
                        bl2 = ((Attempt)v10).r(l10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final void h(Pair pair) {
        Z.compute(pair.getFirst(), (arg_0, argFixall) -> TerrainCacheService.v((arg_0, argFixall) -> TerrainCacheService.D(pair, arg_0, argFixall), arg_0, argFixall));
    }

    public final void n(@NotNull BlockPos blockPos, long a10) {
        CallSite callSite;
        block8: {
            Box box;
            Map map;
            block7: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x7365B1C96BC7L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 32);
                int n12 = (int)(l11 << 48 >>> 48);
                long l12 = l10 ^ 0x7EAE6B8CF2ADL;
                CallSite callSite2 = ReflectionInterop.a("A", (long)3299883895054112065L, (long)a10);
                Intrinsics.checkNotNullParameter(blockPos, (String)((Object)TerrainCacheService.a("p", (int)23344, (long)(0x44B66BA334F48B8DL ^ a10))));
                callSite = callSite2;
                BlockPos blockPos2 = blockPos.up();
                Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)TerrainCacheService.a("p", (int)11212, (long)(0x14521AC25A6CFB73L ^ a10))));
                ArrayList arrayList = Lists.newArrayList((Iterable)Mc.i((char)n10, n11, (short)n12).getEntities());
                Intrinsics.checkNotNullExpressionValue(arrayList, (String)((Object)TerrainCacheService.a("p", (int)30913, (long)(0x5F4BBE29A4122871L ^ a10))));
                boolean bl2 = AutoCrystal.V.d(blockPos2, arrayList, l12);
                C.compute(blockPos, (arg_0, argFixall) -> TerrainCacheService.c((arg_0, argFixall) -> TerrainCacheService.r(blockPos, bl2, arg_0, argFixall), arg_0, argFixall));
                Box box2 = new Box((double)blockPos.getX() - 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() - 0.5, (double)blockPos.getX() + 1.5, (double)blockPos.getY() + 3.0, (double)blockPos.getZ() + 1.5);
                try {
                    try {
                        map = n;
                        box = box2;
                        if (callSite != null) break block7;
                        if (map.containsKey(box)) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    map = n;
                    box = box2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            map.put(box, Mc.Z());
        }
        try {
            if (a10 > 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)3266492730002239215L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean q(@NotNull BlockPos blockPos, int a, boolean ignoreMid, int a, short a) {
        block20: {
            block18: {
                block19: {
                    var6_6 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ TerrainCacheService.a;
                    EnumHolder135 = ReflectionInterop.a("A", (long)8109279093293500419L, (long)var6_6);
                    Intrinsics.checkNotNullParameter(blockPos, (String)TerrainCacheService.a("p", (int)31319, (long)(2235348759468963744L ^ var6_6)));
                    var8_7 = EnumHolder135;
                    var9_8 = new Box((double)blockPos.getX() - 0.5, (double)blockPos.getY() + 1.0, (double)blockPos.getZ() - 0.5, (double)blockPos.getX() + 1.5, (double)blockPos.getY() + 3.0, (double)blockPos.getZ() + 1.5);
                    var10_9 = TerrainCacheService.n;
                    var11_10 = false;
                    try {
                        try {
                            Proxy = var10_9;
                            if (var8_7 != null) break block18;
                            if (!Proxy.isEmpty()) break block19;
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                        Internal36 = false;
                        break block20;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                }
                Proxy = var10_9;
            }
            var12_11 = Proxy.entrySet().iterator();
            block12: while (var12_11.hasNext()) {
                var14_13 = var13_12 = var12_11.next();
                var15_14 = false;
                EnumHolder136 = ((Box)var14_13.getKey()).intersects(var9_8);
                do {
                    EnumHolder137 = var8_7;
                    do {
                        block21: {
                            if (EnumHolder137 != null) ** GOTO lbl38
                            if (EnumHolder136) {
                                block22: {
                                    EnumHolder136 = ignoreMid;
lbl38:
                                    // WatermarkWidget sources

                                    try {
                                        try {
                                            try {
                                                if (var8_7 != null) break block21;
                                                if (EnumHolder136) break block22;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder136 = Intrinsics.areEqual(((Box)var14_13.getKey()).getCenter(), var9_8.getCenter());
                                            if (var8_7 != null) break block21;
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        if (EnumHolder136) ** break block23
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                EnumHolder136 = true;
                            } else {
                                EnumHolder136 = false;
                            }
                        }
                        if (!EnumHolder136) continue block12;
                        v10 = true;
                        EnumHolder137 = var8_7;
                    } while (a <= 0);
                } while (EnumHolder137 != null);
                break block20;
            }
            Internal36 = false;
        }
        try {
            if (a <= 0 && ReflectionInterop.a("A", (long)8137408722168214919L, (long)var6_6) == null) {
                ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)8134671045152323868L, (long)var6_6);
            }
        }
        catch (NumberFormatException v11) {
            throw new NumberFormatException();
        }
        return Internal36;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Attempt G(long a, @NotNull Vec3d pos) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[DOLOOP]], but top level block is 10[WHILELOOP]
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

    public final boolean o(byte a10, @NotNull BlockPos bp2, long a11) {
        boolean bl2;
        block9: {
            block8: {
                block10: {
                    long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
                    long l11 = l10 ^ 0xFF2A46A30B9L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-8252674485498989070L, (long)l10);
                    Intrinsics.checkNotNullParameter(bp2, (String)((Object)TerrainCacheService.a("p", (int)6902, (long)(0x4E76CAB3AA966AF9L ^ l10))));
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                Attempt ck2;
                                try {
                                    if (callSite2 != null || (ck2 = (Attempt)C.get(bp2)) == null) break block8;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = ck2.r(l11);
                                if (callSite2 != null) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = true;
                        break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = false;
                break block9;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean S(long l10, long l11, Map.Entry entry) {
        long l12;
        block2: {
            block3: {
                long l13 = a ^ 0x455ADCF8E49FL;
                CallSite callSite = ReflectionInterop.a("A", (long)1059156886044653112L, (long)l13);
                long cfr_ignoredFixall = 0x22EBE4788F79D577L ^ l13;
                Intrinsics.checkNotNullParameter(entry, "it");
                CallSite callSite2 = callSite;
                try {
                    Object v10 = entry.getValue();
                    long cfr_ignored_2 = 0x2592755EC61127FDL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(v10, "<get-value>(...)");
                    long l14 = l10 - ((Number)v10).longValue() - l11;
                    l12 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                    if (callSite2 != null) break block2;
                    if (l12 <= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                l12 = 1;
                break block2;
            }
            l12 = 0;
        }
        return (boolean)l12;
    }

    private static final boolean q(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean u(Map.Entry entry) {
        long l10 = a ^ 0x3F1B588A030EL;
        long l11 = l10 ^ 0x4D2BBE859985L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x134C6813D2CAB2D0L ^ l10;
        Intrinsics.checkNotNullParameter(entry, "it");
        return ((Attempt)entry.getValue()).N((short)n10, (char)n11, n12);
    }

    private static final boolean Q(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean m(Map.Entry entry) {
        long l10 = a ^ 0x4277070CFC54L;
        long l11 = l10 ^ 0x3047E10366DFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x134C157F8D4C4D8AL ^ l10;
        Intrinsics.checkNotNullParameter(entry, "it");
        return ((Attempt)entry.getValue()).N((short)n10, (char)n11, n12);
    }

    private static final boolean j(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean X(Map.Entry entry) {
        double d10;
        block2: {
            block3: {
                long l10 = a ^ 0x24085C1D88F3L;
                long l11 = l10 ^ 0x30F9F80806A3L;
                CallSite callSite = ReflectionInterop.a("A", (long)7124273227013872212L, (long)l10);
                long cfr_ignoredFixall = 0x134C7300D65D392DL ^ l10;
                Intrinsics.checkNotNullParameter(entry, "it");
                CallSite callSite2 = callSite;
                try {
                    long l12 = Mc.Z();
                    Object v10 = entry.getValue();
                    long cfr_ignored_2 = 0x40CB5F12556FFFA0L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(v10, "<get-value>(...)");
                    double d11 = (double)(l12 - ((Number)v10).longValue()) - Math.max((double)EntityUtil28.h(EntityUtil28.o, null, 1, l11, null) * 1.5, 50.0);
                    d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                    if (callSite2 != null) break block2;
                    if (d10 <= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                d10 = 1.0;
                break block2;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    private static final boolean i(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final Attempt D(Pair pair, int n10, Attempt ck2) {
        Attempt ck3;
        block4: {
            long l10;
            block5: {
                long l11;
                long l12 = l11 = a ^ 0x2335549119CL;
                long l13 = l12 ^ 0x31F1873A3977L;
                l10 = l12 ^ 0x7AE6C26D6C03L;
                CallSite callSite = ReflectionInterop.a("A", (long)-310283306444242117L, (long)l11);
                try {
                    try {
                        ck3 = ck2;
                        if (callSite != null) break block4;
                        if (ck3 != null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return new Attempt(Mc.Z(), 1, (Vec3d)pair.getSecond(), l13, false);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ck2.d(l10);
            ck3 = ck2;
        }
        return ck3;
    }

    private static final Attempt v(FunctioPhaseWidget functioPhaseWidget, Object object, Object object2) {
        return (Attempt)functioPhaseWidget.invoke(object, object2);
    }

    private static final Attempt r(BlockPos blockPos, boolean bl2, BlockPos blockPos2, Attempt ck2) {
        long l10;
        block8: {
            Attempt ck3;
            block7: {
                long l11;
                long l12 = l11 = a ^ 0x616344A0D353L;
                long l13 = l12 ^ 0x52A196D3FBB8L;
                l10 = l12 ^ 0x19B6D384AECCL;
                CallSite callSite = ReflectionInterop.a("A", (long)4142966041603047924L, (long)l11);
                long cfr_ignored_0 = 0x1F079D97311E69CL ^ l11;
                Intrinsics.checkNotNullParameter(blockPos2, "<unused var>");
                CallSite callSite2 = callSite;
                try {
                    try {
                        ck3 = ck2;
                        if (callSite2 != null) break block7;
                        if (ck3 != null) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long l14 = Mc.Z();
                    Vec3d vec3d = blockPos.toCenterPos();
                    long cfr_ignoredFixall = 0x525AD9E7274AE109L ^ l11;
                    Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
                    ck3 = new Attempt(l14, 1, vec3d, l13, true);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            return ck3;
        }
        try {
            if (!bl2) {
                ck2.d(l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return ck2;
    }

    private static final Attempt c(FunctioPhaseWidget functioPhaseWidget, Object object, Object object2) {
        return (Attempt)functioPhaseWidget.invoke(object, object2);
    }

    private static final boolean L(Vec3d vec3d, BlockPos blockPos) {
        double d10;
        block2: {
            block3: {
                long l10 = a ^ 0x64998127B0B5L;
                CallSite callSite = ReflectionInterop.a("A", (long)6528179113457803794L, (long)l10);
                try {
                    double d11 = vec3d.squaredDistanceTo(blockPos.toCenterPos()) - 0.3;
                    d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    if (callSite != null) break block2;
                    if (d10 >= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                d10 = 1.0;
                break block2;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    private static final boolean X(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        TerrainCacheService.a = KeyCombiner.a(6870802513848285238L, 1639786611976697530L, MethodHandles.lookup().lookupClass()).a(99015446078237L);
                        var20 = TerrainCacheService.a ^ 61691623465551L;
                        TerrainCacheService.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-8642611389130915337L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[19];
                        var16_4 = 0;
                        var15_5 = "\u00bf\tN\u00bc]y\u00d1E\rmx\u00e1\u00e0.InventoryManager\u0018\Offhand@S\u00e8h7\u00ed_\u00f6Pu\u00f8\u0095_\u009dN,\u0005\u000f\u00cc8HL\u0018\u0019\u009e\u00b6b\u00c4\u0091\u00c0,\u0093Y\u00ec?:\u00f3UU4\u00d7(WatermarkWidget\u0016\u00a5`\u00ed \u000eD\u0099D\u000e\u00e9\u0099\u001dp\u00b2\u00d6\u0087xCO\u00aeF\u0082\u009f\u00d9\u00bc\u001fB\u00aaO\u00bb\u00be\u00ac\u0088\u00c97\u00e4(\u00c0W\f\u00f4\u00dbQ\u0089\u00a2frmZ\u00c4\u00897\u0001f%\u00ff%\u00bc\u009a\u00c37\u00f9mc\u0005\u00bb]\u0086`k(\u0098\u0098\u0014YQ\u001e V~a\u00c8\u00baV\u009e\u00f1%u\u0005\u0083%T\u00e6\u00b2\u00c6\u00eb;-\u00cc\u0080\u0089c\u0089s\u0086\f\u00abc\u00c5\u00ea '\u0017\u0003\u0004{\u00dbb\u00ba\u00fb\u00e0\u00dc:\u001f\u0099\u00c5\u00e1X}6f]\u00f60\u00e7\u0089x\u008f\u0090\u00e9\u00f2B{(!\u0081\tXI,\u001euC\u00b5\u00e0\u0011\u00e3\u0018(%\u00beT\u00c6\u008f\u00869\u0094\u00c6:\u00b2\u00c7\u00bdZ\u0004\u0092\u00dfh\u00ef\u009a\u00b1\u008e)\u00e2j(\u00a0\u00a6\u00c3\u0085\u00e4\u00c0\u0011\u00c0\b<,\u00fcE\b\u0017/\u008er\u00c8\u0095'\u00dc\u0015.d\u00b9+3C\u000f\u001d\u00ecg\u00ba\u001a?\u00170dB XT\u00a6HOj9+\u0012\u00eb\u0017\u00b8\u009a\u00aby\u0018\u00e7\u008f\u00a3Z\u00e3\u00ea\u00bf7{\u00fc\u00ee\u00ef\u0003\u00c0\u00b5\u00e1\u0010\u00fd\u008d\u00a2\u00d2\n|\u00bd\u00a2\u000fE\u00ec\u00c3hz(N \u00af\u00ca\u001f\u00a0E\u00da\u00e2\u0080f|\u00abv\u00ecI\u0015\u0098\u00ed\u0092n}\u00a4F\u00cd\u00a0\u0013f\u00ffkZ\u0088\u00968 \u009f\u0080\u00ad\u008d\u00a5\u00c0(J\u00a6\u001fA\u00cc\u00c7y\u00da\u0088Z\u000f\u00cd\r\u0006\u0095F]\u008d\u00aa\u00fa?}\u00ae\u00fa\f\u0010\u0019\u00d1\u00d5\u00b9!\u00b9,a\u00cc&\u00bb\u0091&\u009d\u00c32 \u00ff\u009f\u009b\u001d\u001eR\u008e\u00c7\u00185a\u0012\u001eg\u00f6\u00e1\u001cf\u0094\u00e7\u00c0\u0003Y`\u00e5\u0085\u00d16\u00dfH\u0086\u00e3\u0010\u0093\u00d3\u00ae.h\u00ff\u000b\"S\u00b7\u00b1\u00d1\u00cc\u0098\u00bb\u00bb\u0010O\u00eeU\fs\rH\u0096\u0093\u00a2\u0098\u00e6&\u00b5f8";
                        var17_6 = "\u00bf\tN\u00bc]y\u00d1E\rmx\u00e1\u00e0.InventoryManager\u0018\Offhand@S\u00e8h7\u00ed_\u00f6Pu\u00f8\u0095_\u009dN,\u0005\u000f\u00cc8HL\u0018\u0019\u009e\u00b6b\u00c4\u0091\u00c0,\u0093Y\u00ec?:\u00f3UU4\u00d7(WatermarkWidget\u0016\u00a5`\u00ed \u000eD\u0099D\u000e\u00e9\u0099\u001dp\u00b2\u00d6\u0087xCO\u00aeF\u0082\u009f\u00d9\u00bc\u001fB\u00aaO\u00bb\u00be\u00ac\u0088\u00c97\u00e4(\u00c0W\f\u00f4\u00dbQ\u0089\u00a2frmZ\u00c4\u00897\u0001f%\u00ff%\u00bc\u009a\u00c37\u00f9mc\u0005\u00bb]\u0086`k(\u0098\u0098\u0014YQ\u001e V~a\u00c8\u00baV\u009e\u00f1%u\u0005\u0083%T\u00e6\u00b2\u00c6\u00eb;-\u00cc\u0080\u0089c\u0089s\u0086\f\u00abc\u00c5\u00ea '\u0017\u0003\u0004{\u00dbb\u00ba\u00fb\u00e0\u00dc:\u001f\u0099\u00c5\u00e1X}6f]\u00f60\u00e7\u0089x\u008f\u0090\u00e9\u00f2B{(!\u0081\tXI,\u001euC\u00b5\u00e0\u0011\u00e3\u0018(%\u00beT\u00c6\u008f\u00869\u0094\u00c6:\u00b2\u00c7\u00bdZ\u0004\u0092\u00dfh\u00ef\u009a\u00b1\u008e)\u00e2j(\u00a0\u00a6\u00c3\u0085\u00e4\u00c0\u0011\u00c0\b<,\u00fcE\b\u0017/\u008er\u00c8\u0095'\u00dc\u0015.d\u00b9+3C\u000f\u001d\u00ecg\u00ba\u001a?\u00170dB XT\u00a6HOj9+\u0012\u00eb\u0017\u00b8\u009a\u00aby\u0018\u00e7\u008f\u00a3Z\u00e3\u00ea\u00bf7{\u00fc\u00ee\u00ef\u0003\u00c0\u00b5\u00e1\u0010\u00fd\u008d\u00a2\u00d2\n|\u00bd\u00a2\u000fE\u00ec\u00c3hz(N \u00af\u00ca\u001f\u00a0E\u00da\u00e2\u0080f|\u00abv\u00ecI\u0015\u0098\u00ed\u0092n}\u00a4F\u00cd\u00a0\u0013f\u00ffkZ\u0088\u00968 \u009f\u0080\u00ad\u008d\u00a5\u00c0(J\u00a6\u001fA\u00cc\u00c7y\u00da\u0088Z\u000f\u00cd\r\u0006\u0095F]\u008d\u00aa\u00fa?}\u00ae\u00fa\f\u0010\u0019\u00d1\u00d5\u00b9!\u00b9,a\u00cc&\u00bb\u0091&\u009d\u00c32 \u00ff\u009f\u009b\u001d\u001eR\u008e\u00c7\u00185a\u0012\u001eg\u00f6\u00e1\u001cf\u0094\u00e7\u00c0\u0003Y`\u00e5\u0085\u00d16\u00dfH\u0086\u00e3\u0010\u0093\u00d3\u00ae.h\u00ff\u000b\"S\u00b7\u00b1\u00d1\u00cc\u0098\u00bb\u00bb\u0010O\u00eeU\fs\rH\u0096\u0093\u00a2\u0098\u00e6&\u00b5f8".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = TerrainCacheService.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0003\u00e2$}\u00aa\u000b{Q-3\u00f2\u0018+\u00db'p\u00f4\u00b8zQX\u008f\u00e3\u009a4X\u00fb\u00bc\u009a\u009f\u00d3a\u0018\u001ble'\u001d\u00ec\u0081\u0087\u0017\u0013:\u00c5\u00d30\u00a3\u00e6I\u007ffC\u00baj\u0097\u00d9";
                            var17_6 = "\u0003\u00e2$}\u00aa\u000b{Q-3\u00f2\u0018+\u00db'p\u00f4\u00b8zQX\u008f\u00e3\u009a4X\u00fb\u00bc\u009a\u009f\u00d3a\u0018\u001ble'\u001d\u00ec\u0081\u0087\u0017\u0013:\u00c5\u00d30\u00a3\u00e6I\u007ffC\u00baj\u0097\u00d9".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = TerrainCacheService.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                TerrainCacheService.b = var18_3;
                TerrainCacheService.c = new String[19];
                TerrainCacheService.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00e7\n\u00bc\u00e4\u0005\u00e76|\u00ffO\u00e2\u007f\u00ad=L\u00bd";
                var5_15 = "\u00e7\n\u00bc\u00e4\u0005\u00e76|\u00ffO\u00e2\u007f\u00ad=L\u00bd".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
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
        TerrainCacheService.e = var6_12;
        TerrainCacheService.f = new Long[WatermarkWidget];
        TerrainCacheService.J = new TerrainCacheService();
        TerrainCacheService.o = new ConcurrentHashMap<K, V>();
        TerrainCacheService.Z = new ConcurrentHashMap<K, V>();
        TerrainCacheService.C = new ConcurrentHashMap<K, V>();
        TerrainCacheService.n = new ConcurrentHashMap<K, V>();
    }

    public static void A(String[] stringArray) {
        R = stringArray;
    }

    public static String[] k() {
        return R;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7CCB;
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
                throw new RuntimeException("su/catlean/TerrainCacheService", exception);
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
            TerrainCacheService.c[n11] = TerrainCacheService.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TerrainCacheService.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TerrainCacheService" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6A2C;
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
                throw new RuntimeException("su/catlean/TerrainCacheService", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            TerrainCacheService.f[n11] = l13;
        }
        return f[n11];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = TerrainCacheService.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/TerrainCacheService" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TerrainCacheService.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TerrainCacheService.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

