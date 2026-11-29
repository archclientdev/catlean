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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SpongeBlock;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder03;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.AutoCrystal;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.HDhNpc;
import su.catlean.ReflectionUtil170;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;

public final class LambdaFn17
extends AutoActionBase {
    @NotNull
    public static final LambdaFn17 q;
    static final KProperty[] B;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final LambdaFn29 P;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final n C;
    @NotNull
    private static final n V;
    @Nullable
    private static BlockHitResult y;
    @Nullable
    private static BlockPos k;
    private static final long c;
    private static final String[] e;
    private static final String[] s;
    private static final Map z;
    private static final long[] A;
    private static final Integer[] K;
    private static final Map W;

    private LambdaFn17(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xF6227FE660BL;
        super((String)((Object)LambdaFn17.c("v", (int)31534, (long)(0x2D5DA9EC34D45836L ^ l10))), l11, CategoryRegistry.Q(), 0, false, (int)LambdaFn17.f("q", (int)19754, (long)(0x2D164EDF6328F520L ^ l10)), null);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4BAD4796ADC6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, B[0], (short)n11, n12);
    }

    private final int b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6DA988CEFAC1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, B[1], (short)n11, n12)).intValue();
    }

    private final boolean J(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6C2474A9BF1BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, B[WatermarkWidget], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void a(PlayerUpdateEvent var1Fixall) {
        block48: {
            block62: {
                block54: {
                    block57: {
                        block55: {
                            block56: {
                                block53: {
                                    block51: {
                                        block52: {
                                            block50: {
                                                block49: {
                                                    block47: {
                                                        EnumHolder135 = var2_2 = LambdaFn17.c ^ 5300508241882L;
                                                        var4_3 = EnumHolder135 ^ 138055084765377L;
                                                        Proxy = EnumHolder135 ^ 127406736194983L;
                                                        var6_4 = (int)(Proxy >>> 48);
                                                        var7_5 = Proxy << 16 >>> 16;
                                                        ShaderManager = EnumHolder135 ^ 129283498591152L;
                                                        var9_6 = (int)(ShaderManager >>> 48);
                                                        var10_7 = (int)(ShaderManager << 16 >>> 32);
                                                        var11_8 = (int)(ShaderManager << 48 >>> 48);
                                                        Internal36 = EnumHolder135 ^ 49217276856364L;
                                                        var12_9 = (int)(Internal36 >>> 48);
                                                        var13_10 = Internal36 << 16 >>> 16;
                                                        var15_11 = EnumHolder135 ^ 137725808507096L;
                                                        var17_12 = EnumHolder135 ^ 60615457499139L;
                                                        ReflectionUtil156 = EnumHolder135 ^ 64557847939631L;
                                                        var19_13 = (int)(ReflectionUtil156 >>> 32);
                                                        var20_14 = (int)(ReflectionUtil156 << 32 >>> 56);
                                                        var21_15 = (int)(ReflectionUtil156 << 40 >>> 40);
                                                        var22_16 = EnumHolder135 ^ 2589393413035L;
                                                        var24_17 = EnumHolder135 ^ 100655697045446L;
                                                        var26_18 = ReflectionInterop.a("A", (long)361538942944433348L, (long)var2_2);
                                                        try {
                                                            try {
                                                                EnumHolder136 = AutoCrystal.V;
                                                                if (var26_18 == null) break block47;
                                                                if (!EnumHolder136.Z(var15_11)) break block48;
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)428846244924670804L, (long)var2_2);
                                                            }
                                                            EnumHolder136 = AutoCrystal.V;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)428846244924670804L, (long)var2_2);
                                                        }
                                                    }
                                                    try {
                                                        if (EnumHolder136.A7() == null) break block48;
                                                        if (!this.t(var4_3)) break block49;
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)428846244924670804L, (long)var2_2);
                                                    }
                                                    var28_19 = new Block[1];
                                                    try {
                                                        Intrinsics.checkNotNullExpressionValue(Blocks.SPONGE, (String)LambdaFn17.c("v", (int)8776, (long)(427129020482480060L ^ var2_2)));
                                                        ItemUtil10 = ItemUtil.I.d((Block[])var28_19, (char)var6_4, var7_5).y();
                                                        if (var26_18 == null) break block50;
                                                        if (!ItemUtil10) break block49;
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw ReflectionInterop.a("A", (Object)v10, (long)428846244924670804L, (long)var2_2);
                                                    }
                                                    ItemUtil10 = true;
                                                    break block50;
                                                }
                                                ItemUtil10 = false;
                                            }
                                            var27_20 = ItemUtil10;
                                            var28_19 = HDhNpc.Z;
                                            var29_21 = 0;
                                            var30_23 = false;
                                            try {
                                                try {
                                                    var28_19.d().execute(new ReflectionUtil170(var29_21, var27_20));
                                                    v11 = LambdaFn17.C.s(var22_16, (int)LambdaFn17.f("q", (int)11784, (long)(8851179451397533920L ^ var2_2)));
                                                    if (var26_18 == null) break block51;
                                                    if (!v11) break block52;
                                                }
                                                catch (NumberFormatException v12) {
                                                    throw ReflectionInterop.a("A", (Object)v12, (long)428846244924670804L, (long)var2_2);
                                                }
                                                v13 = LambdaFn17.y;
                                                if (v13 == null) break block52;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw ReflectionInterop.a("A", (Object)v14, (long)428846244924670804L, (long)var2_2);
                                            }
                                            var30_24 = v13;
                                            var31_27 = false;
                                            AutoActionBase.X(LambdaFn17.q, CollectionsKt.listOf(var30_24.getBlockPos()), false, var19_13, (byte)var20_14, var21_15, false, null, false, (int)LambdaFn17.f("q", (int)28002, (long)(2547005354864227212L ^ var2_2)), null);
                                            LambdaFn17.k = var30_24.getBlockPos();
                                            LambdaFn17.C.S(var17_12);
                                        }
                                        v11 = var27_20;
                                    }
                                    try {
                                        try {
                                            if (v11 && LambdaFn17.k != null) {
                                            }
                                            break block48;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw ReflectionInterop.a("A", (Object)v15, (long)428846244924670804L, (long)var2_2);
                                        }
                                        if (!LambdaFn17.V.s(var22_16, this.b(var24_17))) break block48;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw ReflectionInterop.a("A", (Object)v16, (long)428846244924670804L, (long)var2_2);
                                    }
                                    v17 = Mc.i((char)var9_6, var10_7, (short)var11_8);
                                    v18 = LambdaFn17.k;
                                    Intrinsics.checkNotNull(v18);
                                    v19 = v17.getBlockState(v18.up());
                                    Intrinsics.checkNotNullExpressionValue(v19, (String)LambdaFn17.c("v", (int)3741, (long)(6756200038906383213L ^ var2_2)));
                                    var28_19 = v19;
                                    try {
                                        try {
                                            v20 = var28_19.isAir();
                                            if (var26_18 == null) break block53;
                                            if (v20) break block54;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)428846244924670804L, (long)var2_2);
                                        }
                                        v20 = var28_19.isReplaceable();
                                    }
                                    catch (NumberFormatException v22) {
                                        throw ReflectionInterop.a("A", (Object)v22, (long)428846244924670804L, (long)var2_2);
                                    }
                                }
                                if (!v20) break block54;
                                var29_22 = EnumHolder03.J;
                                var30_25 = false;
                                try {
                                    try {
                                        try {
                                            try {
                                                v23 = var29_22;
                                                if (var26_18 == null) break block55;
                                                if (!(v23 instanceof Collection)) break block56;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw ReflectionInterop.a("A", (Object)v24, (long)428846244924670804L, (long)var2_2);
                                            }
                                            v23 = (Collection)var29_22;
                                            if (var26_18 == null) break block55;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw ReflectionInterop.a("A", (Object)v25, (long)428846244924670804L, (long)var2_2);
                                        }
                                        if (!v23.isEmpty()) break block56;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw ReflectionInterop.a("A", (Object)v26, (long)428846244924670804L, (long)var2_2);
                                    }
                                    v27 = false;
                                    break block57;
                                }
                                catch (NumberFormatException v28) {
                                    throw ReflectionInterop.a("A", (Object)v28, (long)428846244924670804L, (long)var2_2);
                                }
                            }
                            v23 = var29_22;
                        }
                        block34: for (Object var32_31 : v23) {
                            var33_32 = (Direction)var32_31;
                            v29 = var34_33 = false;
                            do {
                                block58: {
                                    if (var33_32 != Direction.UP) {
                                        try {
                                            v30 = Mc.i((char)var9_6, var10_7, (short)var11_8);
                                            v31 = LambdaFn17.k;
                                            Intrinsics.checkNotNull(v31);
                                            v32 = v30.getBlockState(v31.offset((Direction)var33_32)).getBlock() instanceof SpongeBlock;
                                            if (var26_18 == null) break block58;
                                            if (!v32) ** break block59
                                        }
                                        catch (NumberFormatException v33) {
                                            throw ReflectionInterop.a("A", (Object)v33, (long)428846244924670804L, (long)var2_2);
                                        }
                                        v32 = true;
                                    } else {
                                        v32 = false;
                                    }
                                }
                                if (!v32) continue block34;
                                v29 = true;
                            } while (var26_18 == null);
                            break block57;
                        }
                        v27 = false;
                    }
                    if (!v27) break block62;
                }
                return;
            }
            var30_26 = EnumHolder03.J;
            var31_29 = false;
            var32_31 = var30_26;
            var33_32 = new ArrayList<E>();
            var34_33 = false;
            var35_34 = var32_31.iterator();
            while (var35_34.hasNext()) {
                block61: {
                    block60: {
                        var36_35 = var35_34.next();
                        var37_36 = (Direction)var36_35;
                        var38_37 = false;
                        try {
                            try {
                                if (var26_18 == null) break block48;
                                if (var37_36 == Direction.UP) break block60;
                            }
                            catch (NumberFormatException v34) {
                                throw ReflectionInterop.a("A", (Object)v34, (long)428846244924670804L, (long)var2_2);
                            }
                            v35 = true;
                            break block61;
                        }
                        catch (NumberFormatException v36) {
                            throw ReflectionInterop.a("A", (Object)v36, (long)428846244924670804L, (long)var2_2);
                        }
                    }
                    v35 = false;
                }
                if (!v35) continue;
                var33_32.add(var36_35);
                if (var26_18 != null) continue;
                break;
            }
            block37: for (Iterable var30_26 : (List)var33_32) {
                v37 = LambdaFn17.k;
                Intrinsics.checkNotNull(v37);
                Intrinsics.checkNotNullExpressionValue(v37.offset((Direction)var30_26), (String)LambdaFn17.c("v", (int)28140, (long)(5298402509097576464L ^ var2_2)));
                while (this.k((char)var12_9, var31_30, var13_10)) {
                    AutoActionBase.X(this, CollectionsKt.listOf(var31_30), false, var19_13, (byte)var20_14, var21_15, false, CollectionsKt.listOf(Blocks.SPONGE), false, (int)LambdaFn17.f("q", (int)17371, (long)(9085809340169035063L ^ var2_2)), null);
                    LambdaFn17.V.S(var17_12);
                    if (var26_18 == null) continue;
                    break block37;
                }
            }
        }
    }

    public final boolean k(char a10, @NotNull BlockPos pos, long a11) {
        boolean bl2;
        long l10;
        long l11 = l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x557C86141D8EL;
        long l13 = l11 ^ 0x48B378557D5FL;
        long l14 = l11 ^ 0x52A8A32134A9L;
        int n10 = (int)(l14 >>> 32);
        int n11 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x97878BBB21AL;
        CallSite callSite = ReflectionInterop.a("A", (long)-1802216623180236995L, (long)l10);
        Intrinsics.checkNotNullParameter(pos, (String)((Object)LambdaFn17.c("v", (int)24171, (long)(0x48689797D82CF863L ^ l10))));
        CallSite callSite2 = callSite;
        try {
            bl2 = InteractUtil.j.T(n10, pos, this.p(l13), this.c(), this.G(l15), n11, this.f(l12));
            if (ReflectionInterop.a("A", (long)-1863979951530187957L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-1820873717426075255L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-1870439546678992723L, (long)l10);
        }
        return bl2;
    }

    @Override
    @NotNull
    protected List W(long l10) {
        return CollectionsKt.listOf(Blocks.OBSIDIAN);
    }

    private static final boolean T() {
        long l10 = c ^ 0x78A19005FE8EL;
        long l11 = l10 ^ 0x1FCFAA5A195L;
        return q.t(l11);
    }

    public static final void r(BlockHitResult blockHitResult) {
        y = blockHitResult;
    }

    public static final boolean X(short a10, LambdaFn17 $this, int a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x4D8B93848DCDL;
        return $this.J(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LambdaFn17.c = KeyCombiner.a(-1305636061511218439L, 8671795945096384364L, MethodHandles.lookup().lookupClass()).a(190739564645009L);
                        EnumHolder135 = var20 = LambdaFn17.c ^ 89921224673202L;
                        var22Fixall = EnumHolder135 ^ 98767855124993L;
                        Proxy = EnumHolder135 ^ 109772828007683L;
                        var24_2 = (int)(Proxy >>> 48);
                        var25_3 = (int)(Proxy << 16 >>> 32);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 139280619408583L;
                        var29_6 = EnumHolder135 ^ 88672891626840L;
                        LambdaFn17.z = new HashMap<K, V>(13);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[14];
                        var16_10 = 0;
                        var15_11 = "\u00e7\u00ea~\u0097\u00da\u00dd\u00aa\u00a4X\u00e6\u00dd\u00f9\u00e4\u00af\u001b\u00f9G9\u00b1J\u0007\u0005\u00d0\u00cb:K\u00faY}\u0004\u00b0\u00cf\u00b2\u001a\u00cc\u001f\u00a5#\u00e0\u0003\u0010y\u0085\u0006Dl\u0017\u0088_\u00e2v\u00beH\u00d7D\u0081}(\u00e7\u00841\u00b6K\u00f4\u0097ip\u00f7\u0082\u008e\u00ec\u00e2.\u00dfI\u00b7\u00ad\u009d\u00c0N\f\u0006)X\u00dadM6\u0014\u0000\u00d4\u00fc\u00d1\u0006\u00af\u001e\u001a\u00d0\u0010\u009b\u00b0WAI1\t\u009av\u00cf\u00a9\u00aa\u00e6m\u0099&\u0018\u0081\u00fd2\u00af\u00dd\u00cbWS'\u00cfv\u00f1\u00f5P\u00c4\u00a6\u00e4\u00d9\u00ef\u00efs\u00a0\u00856\u0018\u00c8\u0084\u00f6_\u0086\u0016\u00a6P\u0087\u00c2\u00fe\\\u000e4o\u00e7\u00b1\u0012\u00c5\u00a7\u00dc\u00a4uu\u0018\u00c0\u007f\u00fd\u0005~\u00d7\u00b6\u00b7\u00fe<.\u00c1\u0099\u009cb\u00d0(\u0099\u00894\u00d6#\u00c4\u00b8 \u00e8\u00a0s\u00f9~%\u001e\u00ff\u00e7\\\u0084\u0013L\u008f\u00fa.\u0092Z\u00ea\rhO\u00a9\u001bu\u00bb\u00eexn\u00f8\u00f66\u0010q\f\u001b\u0081\u00f9\u00b7\u00a3\u00f0\u00ac\u00bcW5\u001fM\u0087u(\u00a1\u009a\u00a7i\u00e8\u0089\u00a4 \u0088\u000b\u00a2\u00ed\u00ab\u00c5m\u0098r2p\"\u00d8\u00cfG<\u00d1a,\u00d0\u001a\u00a9\u00d7\u009e\u001b\u00a3\u00b3\u001d\u0005c<\u0010 \u0087\u0087'#\u00a3\u0081k$D\u00aaQ\u00f0V\u00ef\u00db?\u00d9b\u00d5\u0090\u00b1\bN~%:\u00c9?\u00e6\u00ae\u0004x0\u0011\u001f%\u00b9^AL\u00e5m\u00d2\u0019\u000f.\u00aa\u00d8\u0094;\u00ba\u00cc\AutoArmor\u00b4\u00d4\u00ea\u0093BU\u00ad\u00f7\u0007\t\u00c3\u00cb\u00bb#\u00c4\u00b3\u00b1\u00b0\u00d4vg\u0096E4N?i";
                        var17_12 = "\u00e7\u00ea~\u0097\u00da\u00dd\u00aa\u00a4X\u00e6\u00dd\u00f9\u00e4\u00af\u001b\u00f9G9\u00b1J\u0007\u0005\u00d0\u00cb:K\u00faY}\u0004\u00b0\u00cf\u00b2\u001a\u00cc\u001f\u00a5#\u00e0\u0003\u0010y\u0085\u0006Dl\u0017\u0088_\u00e2v\u00beH\u00d7D\u0081}(\u00e7\u00841\u00b6K\u00f4\u0097ip\u00f7\u0082\u008e\u00ec\u00e2.\u00dfI\u00b7\u00ad\u009d\u00c0N\f\u0006)X\u00dadM6\u0014\u0000\u00d4\u00fc\u00d1\u0006\u00af\u001e\u001a\u00d0\u0010\u009b\u00b0WAI1\t\u009av\u00cf\u00a9\u00aa\u00e6m\u0099&\u0018\u0081\u00fd2\u00af\u00dd\u00cbWS'\u00cfv\u00f1\u00f5P\u00c4\u00a6\u00e4\u00d9\u00ef\u00efs\u00a0\u00856\u0018\u00c8\u0084\u00f6_\u0086\u0016\u00a6P\u0087\u00c2\u00fe\\\u000e4o\u00e7\u00b1\u0012\u00c5\u00a7\u00dc\u00a4uu\u0018\u00c0\u007f\u00fd\u0005~\u00d7\u00b6\u00b7\u00fe<.\u00c1\u0099\u009cb\u00d0(\u0099\u00894\u00d6#\u00c4\u00b8 \u00e8\u00a0s\u00f9~%\u001e\u00ff\u00e7\\\u0084\u0013L\u008f\u00fa.\u0092Z\u00ea\rhO\u00a9\u001bu\u00bb\u00eexn\u00f8\u00f66\u0010q\f\u001b\u0081\u00f9\u00b7\u00a3\u00f0\u00ac\u00bcW5\u001fM\u0087u(\u00a1\u009a\u00a7i\u00e8\u0089\u00a4 \u0088\u000b\u00a2\u00ed\u00ab\u00c5m\u0098r2p\"\u00d8\u00cfG<\u00d1a,\u00d0\u001a\u00a9\u00d7\u009e\u001b\u00a3\u00b3\u001d\u0005c<\u0010 \u0087\u0087'#\u00a3\u0081k$D\u00aaQ\u00f0V\u00ef\u00db?\u00d9b\u00d5\u0090\u00b1\bN~%:\u00c9?\u00e6\u00ae\u0004x0\u0011\u001f%\u00b9^AL\u00e5m\u00d2\u0019\u000f.\u00aa\u00d8\u0094;\u00ba\u00cc\AutoArmor\u00b4\u00d4\u00ea\u0093BU\u00ad\u00f7\u0007\t\u00c3\u00cb\u00bb#\u00c4\u00b3\u00b1\u00b0\u00d4vg\u0096E4N?i".length();
                        var14_13 = 40;
                        var13_14 = -1;
lbl29:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_14;
                            EnumHolder137 = var15_11.substring(EnumHolder136, EnumHolder136 + var14_13);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl34:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = LambdaFn17.c(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u0081~M?\u00ea\u00dan\u00aa>8 \u00fc\u00ce\u009b\u0017T.))7\u0090\u00cb\u00ed\u0012\u00b9\u00bee\u00f1\u00a6\u00b3\rQ\u0010N\u00d8\u00af\u00a1\u00b4\u0010u\u00b6$\u0087\u001f\u001a\u00b99\u008d ";
                            var17_12 = "\u0081~M?\u00ea\u00dan\u00aa>8 \u00fc\u00ce\u009b\u0017T.))7\u0090\u00cb\u00ed\u0012\u00b9\u00bee\u00f1\u00a6\u00b3\rQ\u0010N\u00d8\u00af\u00a1\u00b4\u0010u\u00b6$\u0087\u001f\u001a\u00b99\u008d ".length();
                            var14_13 = 32;
                            var13_14 = -1;
lbl43:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_14;
                                EnumHolder137 = var15_11.substring(RenderUtil08, RenderUtil08 + var14_13);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl48:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = LambdaFn17.c(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl60:
                        // 1 sources

                        ** continue;
                    }
                }
                LambdaFn17.e = var18_9;
                LambdaFn17.s = new String[14];
                LambdaFn17.W = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v11 = v11;
                    v11[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[8];
                var3_19 = 0;
                var4_20 = "\u00a6\u0086S.\u0013\u00df\u0012,\u00fd\u00b3\u008f\u00d0\u00b1 ({J\u00ce\u00ba\u00d5z)s\u0005\u001d\u00ae\u00e1\u009f\u00a3L\u00a3q\u001dC9%AutoEat\u00feQ\u0007\u00e5\u00e0\u00fc\u00b8c\u00b0X";
                var5_21 = "\u00a6\u0086S.\u0013\u00df\u0012,\u00fd\u00b3\u008f\u00d0\u00b1 ({J\u00ce\u00ba\u00d5z)s\u0005\u001d\u00ae\u00e1\u009f\u00a3L\u00a3q\u001dC9%AutoEat\u00feQ\u0007\u00e5\u00e0\u00fc\u00b8c\u00b0X".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v12 = var6_18;
                    v13 = var3_19++;
                    v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl87:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "\u00af(\u0093\\t~\u00ea\u00a9k\u001a\u00e7\u00ad\u00c8F\u00f9A";
                    var5_21 = "\u00af(\u0093\\t~\u00ea\u00a9k\u001a\u00e7\u00ad\u00c8F\u00f9A".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v12 = var6_18;
                        v13 = var3_19++;
                        v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v14;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v16 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl113:
                // 1 sources

                ** continue;
            }
        }
        LambdaFn17.A = var6_18;
        LambdaFn17.K = new Integer[8];
        var31_26 = new KProperty[]{Reflection.property1(new PropertyReference1Impl(LambdaFn17.class, (String)LambdaFn17.c("v", (int)6175, (long)(4362981012020262285L ^ var20)), (String)LambdaFn17.c("v", (int)28712, (long)(4333820897577901493L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(LambdaFn17.class, (String)LambdaFn17.c("v", (int)8016, (long)(2006639911456043718L ^ var20)), (String)LambdaFn17.c("v", (int)19374, (long)(8689730136577975871L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(LambdaFn17.class, (String)LambdaFn17.c("v", (int)28236, (long)(3257747477472805851L ^ var20)), (String)LambdaFn17.c("v", (int)28672, (long)(3351123023512771987L ^ var20)), 0))};
        LambdaFn17.B = var31_26;
        LambdaFn17.q = new LambdaFn17(var29_6);
        LambdaFn17.m = SettingFactory.R(LambdaFn17.q, (String)LambdaFn17.c("v", (int)29059, (long)(2852039778573982739L ^ var20)), false, null, null, (int)LambdaFn17.f("q", (int)13280, (long)(7615842228766328163L ^ var20)), var27_5, null);
        LambdaFn17.P = SettingFactory.o(LambdaFn17.q, (String)LambdaFn17.c("v", (int)1418, (long)(198588921275934737L ^ var20)), (int)LambdaFn17.f("q", (int)21872, (long)(223818861570532338L ^ var20)), new IntRange(0, (int)LambdaFn17.f("q", (int)11153, (long)(2720408092722617616L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), (int)LambdaFn17.f("q", (int)5449, (long)(2056889991874175948L ^ var20)), null);
        LambdaFn17.Q = SettingFactory.R(LambdaFn17.q, (String)LambdaFn17.c("v", (int)29325, (long)(6119972021553372951L ^ var20)), false, null, null, (int)LambdaFn17.f("q", (int)19754, (long)(3248923813684198317L ^ var20)), var27_5, null);
        LambdaFn17.C = new ReflectionUtil98((char)var24_2, var25_3, (char)var26_4);
        LambdaFn17.V = new ReflectionUtil98((char)var24_2, var25_3, (char)var26_4);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x41F6;
        if (s[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])z.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    z.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn17", exception);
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
            LambdaFn17.s[n11] = LambdaFn17.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return s[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn17.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AE0;
        if (K[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = A[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])W.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    W.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn17", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn17.K[n11] = n12;
        }
        return K[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn17.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn17.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn17.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

